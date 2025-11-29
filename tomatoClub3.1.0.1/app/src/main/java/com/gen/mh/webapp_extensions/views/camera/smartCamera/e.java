package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.view.SurfaceHolder;
import android.view.View;

/* loaded from: classes.dex */
public abstract class e {
    private a a;
    private int b;
    private int c;

    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    public abstract View a();

    public void a(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public void a(a aVar) {
        this.a = aVar;
    }

    public abstract Class b();

    public abstract boolean c();

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        this.a.a();
    }

    public SurfaceHolder e() {
        return null;
    }

    public Object f() {
        return null;
    }

    public int g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }
}
