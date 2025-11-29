package android.arch.p001a.p002a;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import java.util.concurrent.Executor;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.a.a.a */
/* loaded from: classes3.dex */
public class C0002a extends AbstractC0006c {

    /* renamed from: a */
    private static volatile C0002a f19a;
    @AbstractC0208af

    /* renamed from: d */
    private static final Executor f20d = new Executor() { // from class: android.arch.a.a.a.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0002a.m72593a().mo72588b(runnable);
        }
    };
    @AbstractC0208af

    /* renamed from: e */
    private static final Executor f21e = new Executor() { // from class: android.arch.a.a.a.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0002a.m72593a().mo72589a(runnable);
        }
    };
    @AbstractC0208af

    /* renamed from: c */
    private AbstractC0006c f23c = new C0005b();
    @AbstractC0208af

    /* renamed from: b */
    private AbstractC0006c f22b = this.f23c;

    private C0002a() {
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C0002a m72593a() {
        if (f19a != null) {
            return f19a;
        }
        synchronized (C0002a.class) {
            if (f19a == null) {
                f19a = new C0002a();
            }
        }
        return f19a;
    }

    /* renamed from: a */
    public void m72592a(@AbstractC0209ag AbstractC0006c cVar) {
        if (cVar == null) {
            cVar = this.f23c;
        }
        this.f22b = cVar;
    }

    @Override // android.arch.p001a.p002a.AbstractC0006c
    /* renamed from: a */
    public void mo72589a(Runnable runnable) {
        this.f22b.mo72589a(runnable);
    }

    @Override // android.arch.p001a.p002a.AbstractC0006c
    /* renamed from: b */
    public void mo72588b(Runnable runnable) {
        this.f22b.mo72588b(runnable);
    }

    @AbstractC0208af
    /* renamed from: b */
    public static Executor m72591b() {
        return f20d;
    }

    @AbstractC0208af
    /* renamed from: c */
    public static Executor m72590c() {
        return f21e;
    }

    @Override // android.arch.p001a.p002a.AbstractC0006c
    /* renamed from: d */
    public boolean mo72586d() {
        return this.f22b.mo72586d();
    }
}
