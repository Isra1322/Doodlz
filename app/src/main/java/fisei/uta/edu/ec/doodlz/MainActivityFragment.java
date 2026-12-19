package fisei.uta.edu.ec.doodlz;

import android.content.Context;
import android.content.res.Configuration;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MainActivityFragment extends Fragment implements SensorEventListener {

    private DoodleView doodleView;

    private SensorManager sensorManager;
    private float acceleration;
    private float currentAcceleration;
    private float lastAcceleration;

    // Sensibilidad alta: al bajar el número a 6, se activará con un movimiento leve
    private static final int ACCELERATION_THRESHOLD = 4;

    public MainActivityFragment() {
        super(R.layout.fragment_main);
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_main,
                container,
                false
        );

        doodleView = view.findViewById(R.id.doodleView);
        setHasOptionsMenu(true);

        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        acceleration = 0.0f;
        currentAcceleration = SensorManager.GRAVITY_EARTH;
        lastAcceleration = SensorManager.GRAVITY_EARTH;

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (sensorManager != null) {
            Sensor accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            if (accelerometer != null) {
                sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
            }
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        Fragment existingDialog = getParentFragmentManager().findFragmentByTag("erase dialog");

        if (existingDialog == null) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            lastAcceleration = currentAcceleration;
            currentAcceleration = (float) Math.sqrt((double) (x * x + y * y + z * z));
            float delta = currentAcceleration - lastAcceleration;
            acceleration = acceleration * 0.9f + delta;

            if (acceleration > ACCELERATION_THRESHOLD) {
                acceleration = 0.0f;
                EraseImageDialogFragment dialog = new EraseImageDialogFragment();
                dialog.show(getParentFragmentManager(), "erase dialog");
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override
    public void onCreateOptionsMenu(
            @NonNull Menu menu,
            @NonNull MenuInflater inflater) {

        menu.clear();
        inflater.inflate(R.menu.doodle_fragment_menu, menu);

        int orientation = getResources().getConfiguration().orientation;

        if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            for (int i = 0; i < menu.size(); i++) {
                menu.getItem(i).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
            }
        } else {
            menu.findItem(R.id.color).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
            menu.findItem(R.id.line_width).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
            menu.findItem(R.id.delete_drawing).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
            menu.findItem(R.id.save).setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
            menu.findItem(R.id.print).setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
        }

        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.color) {
            ColorDialogFragment dialog = new ColorDialogFragment();
            dialog.show(getParentFragmentManager(), "color dialog");
            return true;
        } else if (id == R.id.line_width) {
            LineWidthDialogFragment dialog = new LineWidthDialogFragment();
            dialog.show(getParentFragmentManager(), "line width dialog");
            return true;
        } else if (id == R.id.delete_drawing) {
            EraseImageDialogFragment dialog = new EraseImageDialogFragment();
            dialog.show(getParentFragmentManager(), "erase dialog");
            return true;
        } else if (id == R.id.save) {
            doodleView.saveImage();
            return true;
        } else if (id == R.id.print) {
            doodleView.printImage();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public DoodleView getDoodleView() {

        return doodleView;
    }
}