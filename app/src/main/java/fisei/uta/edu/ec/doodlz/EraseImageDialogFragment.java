package fisei.uta.edu.ec.doodlz;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class EraseImageDialogFragment
        extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(
            Bundle savedInstanceState) {

        AlertDialog.Builder builder =
                new AlertDialog.Builder(
                        requireActivity()
                );

        builder.setMessage(
                R.string.message_erase
        );

        builder.setPositiveButton(
                R.string.button_erase,
                (dialog, which) -> {

                    MainActivityFragment fragment =
                            (MainActivityFragment)
                                    requireActivity()
                                            .getSupportFragmentManager()
                                            .findFragmentById(
                                                    R.id.doodleFragment
                                            );

                    fragment
                            .getDoodleView()
                            .clear();
                }
        );

        builder.setNegativeButton(
                android.R.string.cancel,
                null
        );

        return builder.create();
    }
}