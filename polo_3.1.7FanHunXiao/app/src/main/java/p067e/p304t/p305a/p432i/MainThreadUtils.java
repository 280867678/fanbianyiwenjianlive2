package p067e.p304t.p305a.p432i;

import android.annotation.SuppressLint;
import p067e.p304t.p305a.p432i.MainThreadUtils;
import p481f.p482a.Observable;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: e.t.a.i.r */
/* loaded from: classes2.dex */
public class MainThreadUtils {

    /* compiled from: MainThreadUtils.java */
    /* renamed from: e.t.a.i.r$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6045a {
        /* renamed from: a */
        void mo1137a();
    }

    /* compiled from: MainThreadUtils.java */
    /* renamed from: e.t.a.i.r$b */
    /* loaded from: classes2.dex */
    public static class C6046b {

        /* renamed from: a */
        public static final MainThreadUtils f20321a = new MainThreadUtils();
    }

    /* renamed from: a */
    public static MainThreadUtils m1140a() {
        return C6046b.f20321a;
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public void m1139a(final AbstractC6045a aVar) {
        Observable.m503a(true).m507a(AndroidSchedulers.m453a()).m489b(AndroidSchedulers.m453a()).m494b(new Consumer() { // from class: e.t.a.i.b
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                MainThreadUtils.m1138a(MainThreadUtils.AbstractC6045a.this, (Boolean) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m1138a(AbstractC6045a aVar, Boolean bool) throws Exception {
        if (aVar != null) {
            aVar.mo1137a();
        }
    }
}
