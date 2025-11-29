package p006b.p058q;

import android.view.ViewGroup;

/* renamed from: b.q.l */
/* loaded from: classes.dex */
public class C1321l {

    /* renamed from: a */
    private ViewGroup f6221a;

    /* renamed from: b */
    private Runnable f6222b;

    /* renamed from: b */
    public static C1321l m22082b(ViewGroup viewGroup) {
        return (C1321l) viewGroup.getTag(C1314j.f6199c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m22081c(ViewGroup viewGroup, C1321l c1321l) {
        viewGroup.setTag(C1314j.f6199c, c1321l);
    }

    /* renamed from: a */
    public void m22083a() {
        Runnable runnable;
        if (m22082b(this.f6221a) != this || (runnable = this.f6222b) == null) {
            return;
        }
        runnable.run();
    }
}
