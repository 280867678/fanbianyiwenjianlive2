package e.t.a.i;

import android.annotation.SuppressLint;
import e.t.a.i.r;
import f.a.a0.e;
import f.a.m;

/* compiled from: MainThreadUtils.java */
/* loaded from: classes2.dex */
public class r {

    /* compiled from: MainThreadUtils.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    /* compiled from: MainThreadUtils.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final r f14070a = new r();
    }

    public static r a() {
        return b.f14070a;
    }

    @SuppressLint({"CheckResult"})
    public void a(final a aVar) {
        m.a(true).a(f.a.x.c.a.a()).b(f.a.x.c.a.a()).b(new e() { // from class: e.t.a.i.b
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                r.a(r.a.this, (Boolean) obj);
            }
        });
    }

    public static /* synthetic */ void a(a aVar, Boolean bool) throws Exception {
        if (aVar != null) {
            aVar.a();
        }
    }
}
