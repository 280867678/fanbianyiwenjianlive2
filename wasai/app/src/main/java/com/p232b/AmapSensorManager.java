package com.p232b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* renamed from: com.b.bu */
/* loaded from: classes.dex */
public final class AmapSensorManager implements SensorEventListener {

    /* renamed from: a */
    SensorManager f12655a;

    /* renamed from: b */
    Sensor f12656b;

    /* renamed from: c */
    Sensor f12657c;

    /* renamed from: d */
    Sensor f12658d;

    /* renamed from: s */
    private Context f12673s;

    /* renamed from: e */
    public boolean f12659e = false;

    /* renamed from: f */
    public double f12660f = 0.0d;

    /* renamed from: g */
    public float f12661g = 0.0f;

    /* renamed from: t */
    private float f12674t = 1013.25f;

    /* renamed from: u */
    private float f12675u = 0.0f;

    /* renamed from: h */
    Handler f12662h = new Handler() { // from class: com.b.bu.1
    };

    /* renamed from: i */
    double f12663i = 0.0d;

    /* renamed from: j */
    double f12664j = 0.0d;

    /* renamed from: k */
    double f12665k = 0.0d;

    /* renamed from: l */
    double f12666l = 0.0d;

    /* renamed from: m */
    double[] f12667m = new double[3];

    /* renamed from: n */
    volatile double f12668n = 0.0d;

    /* renamed from: o */
    long f12669o = 0;

    /* renamed from: p */
    long f12670p = 0;

    /* renamed from: q */
    final int f12671q = 100;

    /* renamed from: r */
    final int f12672r = 30;

    public AmapSensorManager(Context context) {
        this.f12673s = null;
        this.f12655a = null;
        this.f12656b = null;
        this.f12657c = null;
        this.f12658d = null;
        try {
            this.f12673s = context;
            if (this.f12655a == null) {
                this.f12655a = (SensorManager) this.f12673s.getSystemService("sensor");
            }
            try {
                this.f12656b = this.f12655a.getDefaultSensor(6);
            } catch (Throwable unused) {
            }
            try {
                this.f12657c = this.f12655a.getDefaultSensor(11);
            } catch (Throwable unused2) {
            }
            try {
                this.f12658d = this.f12655a.getDefaultSensor(1);
            } catch (Throwable unused3) {
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapSensorManager", "<init>");
        }
    }

    /* renamed from: a */
    public final void m12358a() {
        SensorManager sensorManager = this.f12655a;
        if (sensorManager != null && !this.f12659e) {
            this.f12659e = true;
            try {
                if (this.f12656b != null) {
                    sensorManager.registerListener(this, this.f12656b, 3, this.f12662h);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AMapSensorManager", "registerListener mPressure");
            }
            try {
                if (this.f12657c != null) {
                    this.f12655a.registerListener(this, this.f12657c, 3, this.f12662h);
                }
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, "AMapSensorManager", "registerListener mRotationVector");
            }
            try {
                if (this.f12658d != null) {
                    this.f12655a.registerListener(this, this.f12658d, 3, this.f12662h);
                }
            } catch (Throwable th3) {
                C2607cm.m12093a(th3, "AMapSensorManager", "registerListener mAcceleroMeterVector");
            }
        }
    }

    /* renamed from: b */
    public final void m12357b() {
        SensorManager sensorManager = this.f12655a;
        if (sensorManager != null && this.f12659e) {
            this.f12659e = false;
            try {
                if (this.f12656b != null) {
                    sensorManager.unregisterListener(this, this.f12656b);
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f12657c != null) {
                    this.f12655a.unregisterListener(this, this.f12657c);
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f12658d != null) {
                    this.f12655a.unregisterListener(this, this.f12658d);
                }
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: c */
    public final double m12356c() {
        return this.f12660f;
    }

    /* renamed from: d */
    public final float m12355d() {
        return this.f12675u;
    }

    /* renamed from: e */
    public final double m12354e() {
        return this.f12666l;
    }

    /* renamed from: f */
    public final void m12353f() {
        try {
            m12357b();
            this.f12656b = null;
            this.f12657c = null;
            this.f12655a = null;
            this.f12658d = null;
            this.f12659e = false;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapSensorManager", "destroy");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        float[] fArr2;
        if (sensorEvent != null) {
            try {
                int type = sensorEvent.sensor.getType();
                if (type != 1) {
                    if (type == 6) {
                        try {
                            if (this.f12656b != null) {
                                float[] fArr3 = (float[]) sensorEvent.values.clone();
                                if (fArr3 != null) {
                                    this.f12661g = fArr3[0];
                                }
                                if (fArr3 != null) {
                                    this.f12660f = C2613cu.m12010a(SensorManager.getAltitude(this.f12674t, fArr3[0]));
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (type == 11) {
                        try {
                            if (this.f12657c != null && (fArr = (float[]) sensorEvent.values.clone()) != null) {
                                float[] fArr4 = new float[9];
                                SensorManager.getRotationMatrixFromVector(fArr4, fArr);
                                SensorManager.getOrientation(fArr4, new float[3]);
                                this.f12675u = (float) Math.toDegrees(fArr2[0]);
                                this.f12675u = (float) Math.floor(this.f12675u > 0.0f ? this.f12675u : this.f12675u + 360.0f);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                } else if (this.f12658d != null) {
                    float[] fArr5 = (float[]) sensorEvent.values.clone();
                    this.f12667m[0] = (this.f12667m[0] * 0.800000011920929d) + (fArr5[0] * 0.19999999f);
                    this.f12667m[1] = (this.f12667m[1] * 0.800000011920929d) + (fArr5[1] * 0.19999999f);
                    this.f12667m[2] = (this.f12667m[2] * 0.800000011920929d) + (fArr5[2] * 0.19999999f);
                    this.f12663i = fArr5[0] - this.f12667m[0];
                    this.f12664j = fArr5[1] - this.f12667m[1];
                    this.f12665k = fArr5[2] - this.f12667m[2];
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - this.f12669o >= 100) {
                        double sqrt = Math.sqrt((this.f12663i * this.f12663i) + (this.f12664j * this.f12664j) + (this.f12665k * this.f12665k));
                        this.f12670p++;
                        this.f12669o = currentTimeMillis;
                        this.f12668n += sqrt;
                        if (this.f12670p >= 30) {
                            this.f12666l = this.f12668n / this.f12670p;
                            this.f12668n = 0.0d;
                            this.f12670p = 0L;
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }
}
