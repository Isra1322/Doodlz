package fisei.uta.edu.ec.doodlz;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class LineWidthDialogFragment
        extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(
            Bundle savedInstanceState) {

        View view =
                requireActivity()
                        .getLayoutInflater()
                        .inflate(
                                R.layout.fragment_line_width,
                                null
                        );

        AlertDialog.Builder builder =
                new AlertDialog.Builder(
                        requireActivity()
                );

        builder.setTitle(
                R.string.title_line_width_dialog
        );

        builder.setView(view);

        ImageView imageView =
                view.findViewById(
                        R.id.widthImageView
                );

        SeekBar seekBar =
                view.findViewById(
                        R.id.widthSeekBar
                );

        MainActivityFragment fragment =
                (MainActivityFragment)
                        requireActivity()
                                .getSupportFragmentManager()
                                .findFragmentById(
                                        R.id.doodleFragment
                                );

        DoodleView doodleView =
                fragment.getDoodleView();

        // Obtenemos el grosor actual de la línea
        int currentWidth = doodleView.getLineWidth();
        if (currentWidth < 1) {
            currentWidth = 1;
        }

        // Asignamos el progreso inicial al SeekBar
        seekBar.setProgress(currentWidth);

        // Dibujamos la vista previa inicial al abrir el diálogo
        Bitmap initialBitmap =
                Bitmap.createBitmap(
                        400,
                        100,
                        Bitmap.Config.ARGB_8888
                );
        Canvas initialCanvas = new Canvas(initialBitmap);
        Paint initialPaint = new Paint();
        initialPaint.setColor(doodleView.getDrawingColor());
        initialPaint.setStrokeWidth(currentWidth);
        initialPaint.setStrokeCap(Paint.Cap.ROUND);
        initialBitmap.eraseColor(Color.TRANSPARENT);
        initialCanvas.drawLine(30, 50, 370, 50, initialPaint);
        imageView.setImageBitmap(initialBitmap);

        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        if (progress < 1) {
                            progress = 1;
                        }

                        Bitmap bitmap =
                                Bitmap.createBitmap(
                                        400,
                                        100,
                                        Bitmap.Config.ARGB_8888
                                );

                        Canvas canvas =
                                new Canvas(bitmap);

                        Paint paint =
                                new Paint();

                        paint.setColor(
                                doodleView
                                        .getDrawingColor()
                        );

                        paint.setStrokeWidth(
                                progress
                        );

                        paint.setStrokeCap(
                                Paint.Cap.ROUND
                        );

                        bitmap.eraseColor(
                                Color.TRANSPARENT
                        );

                        canvas.drawLine(
                                30,
                                50,
                                370,
                                50,
                                paint
                        );

                        imageView.setImageBitmap(
                                bitmap
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                }
        );

        builder.setPositiveButton(
                R.string.button_set_line_width,
                (dialog, which) -> {

                    int width =
                            seekBar.getProgress();

                    if (width < 1) {
                        width = 1;
                    }

                    doodleView.setLineWidth(
                            width
                    );
                }
        );

        builder.setNegativeButton(
                android.R.string.cancel,
                null
        );

        return builder.create();
    }
}