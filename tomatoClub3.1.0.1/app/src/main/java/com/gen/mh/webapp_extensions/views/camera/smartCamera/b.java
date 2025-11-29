package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.view.View;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class b {
    protected final a a;
    protected final e b;

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void a(byte[] bArr);

        void b();
    }

    public b(a aVar, e eVar) {
        this.a = aVar;
        this.b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a() {
        return this.b.a();
    }

    public abstract void a(int i);

    public abstract void a(boolean z);

    public abstract boolean a(com.gen.mh.webapp_extensions.views.camera.smartCamera.a aVar);

    public abstract void b(int i);

    public abstract boolean b();

    public abstract void c();

    public abstract void c(int i);

    public abstract boolean d();

    public abstract int e();

    public abstract Set<com.gen.mh.webapp_extensions.views.camera.smartCamera.a> f();

    public abstract com.gen.mh.webapp_extensions.views.camera.smartCamera.a g();

    public abstract boolean h();

    public abstract int i();

    public abstract void j();
}
