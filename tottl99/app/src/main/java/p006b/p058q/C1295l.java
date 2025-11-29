package p006b.p058q;

import android.view.ViewGroup;

/* renamed from: b.q.l */
/* loaded from: classes.dex */
public class C1295l {

    /* renamed from: a */
    private ViewGroup f6228a;

    /* renamed from: b */
    private Runnable f6229b;

    /* renamed from: b */
    public static C1295l m6950b(ViewGroup viewGroup) {
        return (C1295l) viewGroup.getTag(C1288j.f6206c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m6951c(ViewGroup viewGroup, C1295l c1295l) {
        viewGroup.setTag(C1288j.f6206c, c1295l);
    }

    /* renamed from: a */
    public void mo6445a() {
        Runnable runnable;
        if (m6950b(this.f6228a) != this || (runnable = this.f6229b) == null) {
            return;
        }
        runnable.run();
    }
}
