package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.OrientationEventListener;

/* loaded from: classes.dex */
abstract class d {
    static final SparseIntArray d = new SparseIntArray();
    private final OrientationEventListener a;
    Display b;
    private int c = 0;

    /* loaded from: classes.dex */
    class a extends OrientationEventListener {
        private int a = -1;

        a(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            Display display;
            int rotation;
            if (i != -1 && (display = d.this.b) != null && this.a != (rotation = display.getRotation())) {
                this.a = rotation;
                d.this.b(d.d.get(rotation));
            }
        }
    }

    static {
        d.put(0, 0);
        d.put(1, 90);
        d.put(2, 180);
        d.put(3, 270);
    }

    public d(Context context) {
        this.a = new a(context);
    }

    public void a() {
        this.a.disable();
        this.b = null;
    }

    public abstract void a(int i);

    public void a(Display display) {
        this.b = display;
        this.a.enable();
        b(d.get(display.getRotation()));
    }

    public int b() {
        return this.c;
    }

    void b(int i) {
        this.c = i;
        a(i);
    }
}
