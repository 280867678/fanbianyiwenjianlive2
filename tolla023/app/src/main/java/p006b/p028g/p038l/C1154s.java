package p006b.p028g.p038l;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: b.g.l.s */
/* loaded from: classes.dex */
public final class C1154s {

    /* renamed from: a */
    private Object f5766a;

    private C1154s(Object obj) {
        this.f5766a = obj;
    }

    /* renamed from: b */
    public static C1154s m22648b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new C1154s(PointerIcon.getSystemIcon(context, i)) : new C1154s(null);
    }

    /* renamed from: a */
    public Object m22649a() {
        return this.f5766a;
    }
}
