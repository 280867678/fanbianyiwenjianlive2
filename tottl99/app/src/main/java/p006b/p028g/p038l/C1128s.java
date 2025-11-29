package p006b.p028g.p038l;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: b.g.l.s */
/* loaded from: classes.dex */
public final class C1128s {

    /* renamed from: a */
    private Object f5775a;

    private C1128s(Object obj) {
        this.f5775a = obj;
    }

    /* renamed from: b */
    public static C1128s m6244b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new C1128s(PointerIcon.getSystemIcon(context, i)) : new C1128s(null);
    }

    /* renamed from: a */
    public Object mo6098a() {
        return this.f5775a;
    }
}
