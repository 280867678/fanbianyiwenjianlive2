package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.OrientationEventListener;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.c */
/* loaded from: classes4.dex */
abstract class AbstractC5551c {

    /* renamed from: b */
    static final SparseIntArray f16146b = new SparseIntArray();

    /* renamed from: a */
    private final OrientationEventListener f16147a;

    /* renamed from: c */
    Display f16148c;

    /* renamed from: d */
    private int f16149d = 0;

    /* renamed from: a */
    public abstract void mo51911a(int i);

    static {
        f16146b.put(0, 0);
        f16146b.put(1, 90);
        f16146b.put(2, 180);
        f16146b.put(3, 270);
    }

    public AbstractC5551c(Context context) {
        this.f16147a = new OrientationEventListener(context) { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.c.1

            /* renamed from: b */
            private int f16151b = -1;

            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int rotation;
                if (i != -1 && AbstractC5551c.this.f16148c != null && this.f16151b != (rotation = AbstractC5551c.this.f16148c.getRotation())) {
                    this.f16151b = rotation;
                    AbstractC5551c.this.m51908b(AbstractC5551c.f16146b.get(rotation));
                }
            }
        };
    }

    /* renamed from: a */
    public void m51910a(Display display) {
        this.f16148c = display;
        this.f16147a.enable();
        m51908b(f16146b.get(display.getRotation()));
    }

    /* renamed from: a */
    public void m51912a() {
        this.f16147a.disable();
        this.f16148c = null;
    }

    /* renamed from: b */
    public int m51909b() {
        return this.f16149d;
    }

    /* renamed from: b */
    void m51908b(int i) {
        this.f16149d = i;
        mo51911a(i);
    }
}
