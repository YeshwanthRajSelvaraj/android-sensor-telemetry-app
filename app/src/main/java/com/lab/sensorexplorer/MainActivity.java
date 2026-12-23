package com.lab.sensorexplorer;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import java.util.Locale;


public class MainActivity extends AppCompatActivity implements SensorEventListener {
    private Sensor accelerometer;
    private MaterialButton btnStart;
    private MaterialButton btnStop;
    private Sensor gyroscope;
    private boolean isMonitoring = false;
    private LinearLayout layoutGyroReadings;
    private RecyclerView rvSensors;
    private SensorManager sensorManager;
    private TextView tvAccelMag;
    private TextView tvAccelX;
    private TextView tvAccelY;
    private TextView tvAccelZ;
    private TextView tvGyroStatus;
    private TextView tvGyroX;
    private TextView tvGyroY;
    private TextView tvGyroZ;
    private TextView tvMovementStatus;
    private TextView tvSensorCount;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initializeViews();
        setupSensorSystem();
        setupControls();
    }

    private void initializeViews() {
        this.tvMovementStatus = (TextView) findViewById(R.id.tvMovementStatus);
        this.tvAccelX = (TextView) findViewById(R.id.tvAccelX);
        this.tvAccelY = (TextView) findViewById(R.id.tvAccelY);
        this.tvAccelZ = (TextView) findViewById(R.id.tvAccelZ);
        this.tvAccelMag = (TextView) findViewById(R.id.tvAccelMag);
        this.tvGyroStatus = (TextView) findViewById(R.id.tvGyroStatus);
        this.layoutGyroReadings = (LinearLayout) findViewById(R.id.layoutGyroReadings);
        this.tvGyroX = (TextView) findViewById(R.id.tvGyroX);
        this.tvGyroY = (TextView) findViewById(R.id.tvGyroY);
        this.tvGyroZ = (TextView) findViewById(R.id.tvGyroZ);
        this.tvSensorCount = (TextView) findViewById(R.id.tvSensorCount);
        this.rvSensors = findViewById(R.id.rvSensors);
        this.btnStart = findViewById(R.id.btnStart);
        this.btnStop = findViewById(R.id.btnStop);
    }

    
    private void setupSensorSystem() {
        this.sensorManager = (SensorManager) getSystemService("sensor");
        if (this.sensorManager == null) {
            Toast.makeText((Context) this, (CharSequence) "SensorManager unavailable on this device", 1).show();
            return;
        }
        List<Sensor> allSensors = this.sensorManager.getSensorList(-1);
        this.tvSensorCount.setText("Hardware Sensors Detected (" + allSensors.size() + ")");
        this.rvSensors.setLayoutManager(new LinearLayoutManager(this));
        this.rvSensors.setAdapter(new SensorAdapter(allSensors));
        this.accelerometer = this.sensorManager.getDefaultSensor(1);
        if (this.accelerometer == null) {
            this.tvMovementStatus.setText("No Accelerometer Found");
        }
        this.gyroscope = this.sensorManager.getDefaultSensor(4);
        Sensor sensor = this.gyroscope;
        TextView textView = this.tvGyroStatus;
        if (sensor == null) {
            textView.setText("⚠️ Gyroscope sensor not present on this device hardware.");
            this.layoutGyroReadings.setVisibility(8);
        } else {
            textView.setText("Active: " + this.gyroscope.getName());
            this.layoutGyroReadings.setVisibility(0);
        }
    }

    
    public  void handle_setupControls_0(View v) {
        startMonitoring();
    }

    private void setupControls() {
        this.btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupControls_0(view);
            }
        });
        this.btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupControls_1(view);
            }
        });
        startMonitoring();
    }

    
    public  void handle_setupControls_1(View v) {
        stopMonitoring();
    }

    
    private void startMonitoring() {
        if (this.sensorManager == null || this.isMonitoring) {
            return;
        }
        boolean registeredAny = false;
        if (this.accelerometer != null) {
            this.sensorManager.registerListener(this, this.accelerometer, 2);
            registeredAny = true;
        }
        if (this.gyroscope != null) {
            this.sensorManager.registerListener(this, this.gyroscope, 2);
            registeredAny = true;
        }
        if (!registeredAny) {
            Toast.makeText((Context) this, (CharSequence) "No motion sensors available to monitor", 0).show();
            return;
        }
        this.isMonitoring = true;
        this.btnStart.setEnabled(false);
        this.btnStop.setEnabled(true);
        this.tvMovementStatus.setText("Monitoring Active");
        Toast.makeText((Context) this, (CharSequence) "Live sensor monitoring started", 0).show();
    }

    
    private void stopMonitoring() {
        if (this.sensorManager != null && this.isMonitoring) {
            this.sensorManager.unregisterListener(this);
            this.isMonitoring = false;
            this.btnStart.setEnabled(true);
            this.btnStop.setEnabled(false);
            this.tvMovementStatus.setText("Monitoring Paused");
            Toast.makeText((Context) this, (CharSequence) "Sensor monitoring paused", 0).show();
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (this.isMonitoring) {
            if (event.sensor.getType() == 1) {
                float x = event.values[0];
                float y = event.values[1];
                float z = event.values[2];
                double magnitude = Math.sqrt((x * x) + (y * y) + (z * z));
                this.tvAccelX.setText(String.format(Locale.getDefault(), "%.2f m/s²", Float.valueOf(x)));
                this.tvAccelY.setText(String.format(Locale.getDefault(), "%.2f m/s²", Float.valueOf(y)));
                this.tvAccelZ.setText(String.format(Locale.getDefault(), "%.2f m/s²", Float.valueOf(z)));
                this.tvAccelMag.setText(String.format(Locale.getDefault(), "%.2f m/s²", Double.valueOf(magnitude)));
                updateMovementStatus(x, y, z, magnitude);
                return;
            }
            if (event.sensor.getType() == 4) {
                float gx = event.values[0];
                float gy = event.values[1];
                float gz = event.values[2];
                this.tvGyroX.setText(String.format(Locale.getDefault(), "X (Pitch): %.3f rad/s", Float.valueOf(gx)));
                this.tvGyroY.setText(String.format(Locale.getDefault(), "Y (Roll):  %.3f rad/s", Float.valueOf(gy)));
                this.tvGyroZ.setText(String.format(Locale.getDefault(), "Z (Yaw):   %.3f rad/s", Float.valueOf(gz)));
            }
        }
    }

    private void updateMovementStatus(float x, float y, float z, double magnitude) {
        if (magnitude > 14.5d) {
            this.tvMovementStatus.setText("⚡ Vigorous Movement / Shake");
            return;
        }
        if (x > 4.0d) {
            this.tvMovementStatus.setText("◀ Tilting Left");
            return;
        }
        if (x < -4.0d) {
            this.tvMovementStatus.setText("▶ Tilting Right");
            return;
        }
        if (y > 5.5d) {
            this.tvMovementStatus.setText("▲ Upright Portrait");
            return;
        }
        if (y < -5.5d) {
            this.tvMovementStatus.setText("▼ Upside Down");
            return;
        }
        if (z > 8.0d) {
            this.tvMovementStatus.setText("📱 Flat (Face Up)");
            return;
        }
        double d = z;
        TextView textView = this.tvMovementStatus;
        if (d < -8.0d) {
            textView.setText("📱 Flat (Face Down)");
        } else {
            textView.setText("Device at Rest");
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    protected void onResume() {
        super.onResume();
        if (this.isMonitoring && this.sensorManager != null) {
            if (this.accelerometer != null) {
                this.sensorManager.registerListener(this, this.accelerometer, 2);
            }
            if (this.gyroscope != null) {
                this.sensorManager.registerListener(this, this.gyroscope, 2);
            }
        }
    }

    protected void onPause() {
        super.onPause();
        if (this.sensorManager != null) {
            this.sensorManager.unregisterListener(this);
        }
    }
}
