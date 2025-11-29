package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.view.SurfaceHolder;
import android.view.View;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.d */
/* loaded from: classes4.dex */
public abstract class AbstractC5553d {

    /* renamed from: a */
    private AbstractC5554a f16152a;

    /* renamed from: b */
    private int f16153b;

    /* renamed from: c */
    private int f16154c;

    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.d$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5554a {
        /* renamed from: a */
        void mo51897a();
    }

    /* renamed from: a */
    public abstract View mo51907a();

    /* renamed from: b */
    public abstract Class mo51904b();

    /* renamed from: c */
    public abstract boolean mo51903c();

    /* renamed from: e */
    public SurfaceHolder mo51901e() {
        return null;
    }

    /* renamed from: f */
    public Object mo51900f() {
        return null;
    }

    /* renamed from: a */
    public void m51905a(AbstractC5554a aVar) {
        this.f16152a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m51902d() {
        this.f16152a.mo51897a();
    }

    /* renamed from: a */
    public void m51906a(int i, int i2) {
        this.f16153b = i;
        this.f16154c = i2;
    }

    /* renamed from: g */
    public int m51899g() {
        return this.f16153b;
    }

    /* renamed from: h */
    public int m51898h() {
        return this.f16154c;
    }
}
