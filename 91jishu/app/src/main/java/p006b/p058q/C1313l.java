package p006b.p058q;

import android.view.ViewGroup;

/* renamed from: b.q.l */
/* loaded from: classes.dex */
public class C1313l {

    /* renamed from: a */
    private ViewGroup f6234a;

    /* renamed from: b */
    private Runnable f6235b;

    /* renamed from: b */
    public static C1313l m21037b(ViewGroup viewGroup) {
        return (C1313l) viewGroup.getTag(C1306j.f6212c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m21036c(ViewGroup viewGroup, C1313l c1313l) {
        viewGroup.setTag(C1306j.f6212c, c1313l);
    }

    /* renamed from: a */
    public void m21038a() {
        Runnable runnable;
        if (m21037b(this.f6234a) != this || (runnable = this.f6235b) == null) {
            return;
        }
        runnable.run();
    }
}
