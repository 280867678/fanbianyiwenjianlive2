package h.a.a;

import android.os.Looper;

/* compiled from: MainThreadSupport.java */
/* loaded from: classes2.dex */
public interface g {

    /* compiled from: MainThreadSupport.java */
    /* loaded from: classes2.dex */
    public static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        public final Looper f14674a;

        public a(Looper looper) {
            this.f14674a = looper;
        }

        @Override // h.a.a.g
        public boolean a() {
            return this.f14674a == Looper.myLooper();
        }

        @Override // h.a.a.g
        public k a(c cVar) {
            return new e(cVar, this.f14674a, 10);
        }
    }

    k a(c cVar);

    boolean a();
}
