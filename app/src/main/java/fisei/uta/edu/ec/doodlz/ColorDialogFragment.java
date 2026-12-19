package fisei.uta.edu.ec.doodlz;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class ColorDialogFragment
        extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(
            Bundle savedInstanceState) {

        View view =
                requireActivity()
                        .getLayoutInflater()
                        .inflate(
                                R.layout.fragment_color,
                                null
                        );

        AlertDialog.Builder builder =
                new AlertDialog.Builder(
                        requireActivity()
                );

        builder.setTitle(
                R.string.title_color_dialog
        );

        builder.setView(view);

        SeekBar alpha =
                view.findViewById(
                        R.id.alphaSeekBar
                );

        SeekBar red =
                view.findViewById(
                        R.id.redSeekBar
                );

        SeekBar green =
                view.findViewById(
                        R.id.greenSeekBar
                );

        SeekBar blue =
                view.findViewById(
                        R.id.blueSeekBar
                );

        View colorView =
                view.findViewById(
                        R.id.colorView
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

        int currentColor =
                doodleView.getDrawingColor();

        alpha.setProgress(
                Color.alpha(currentColor)
        );

        red.setProgress(
                Color.red(currentColor)
        );

        green.setProgress(
                Color.green(currentColor)
        );

        blue.setProgress(
                Color.blue(currentColor)
        );

        colorView.setBackgroundColor(
                currentColor
        );

        SeekBar.OnSeekBarChangeListener listener =
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        int newColor =
                                Color.argb(
                                        alpha.getProgress(),
                                        red.getProgress(),
                                        green.getProgress(),
                                        blue.getProgress()
                                );

                        colorView.setBackgroundColor(
                                newColor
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
                };

        alpha.setOnSeekBarChangeListener(listener);
        red.setOnSeekBarChangeListener(listener);
        green.setOnSeekBarChangeListener(listener);
        blue.setOnSeekBarChangeListener(listener);

        builder.setPositiveButton(
                R.string.button_set_color,
                (dialog, which) -> {

                    int newColor =
                            Color.argb(
                                    alpha.getProgress(),
                                    red.getProgress(),
                                    green.getProgress(),
                                    blue.getProgress()
                            );

                    doodleView.setDrawingColor(
                            newColor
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