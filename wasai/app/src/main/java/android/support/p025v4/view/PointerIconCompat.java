package android.support.p025v4.view;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* renamed from: android.support.v4.view.r */
/* loaded from: classes.dex */
public final class PointerIconCompat {

    /* renamed from: a */
    private Object f2446a;

    private PointerIconCompat(Object obj) {
        this.f2446a = obj;
    }

    /* renamed from: a */
    public Object m23709a() {
        return this.f2446a;
    }

    /* renamed from: a */
    public static PointerIconCompat m23708a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.getSystemIcon(context, i));
        }
        return new PointerIconCompat(null);
    }
}
