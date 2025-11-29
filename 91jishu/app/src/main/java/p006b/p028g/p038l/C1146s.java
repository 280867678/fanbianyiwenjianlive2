package p006b.p028g.p038l;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: b.g.l.s */
/* loaded from: classes.dex */
public final class C1146s {

    /* renamed from: a */
    private Object f5781a;

    private C1146s(Object obj) {
        this.f5781a = obj;
    }

    /* renamed from: b */
    public static C1146s m21603b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new C1146s(PointerIcon.getSystemIcon(context, i)) : new C1146s(null);
    }

    /* renamed from: a */
    public Object m21604a() {
        return this.f5781a;
    }
}
