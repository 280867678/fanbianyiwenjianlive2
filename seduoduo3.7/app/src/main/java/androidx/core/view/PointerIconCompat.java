package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* loaded from: classes.dex */
public final class PointerIconCompat {

    /* renamed from: a */
    public Object f3599a;

    public PointerIconCompat(Object obj) {
        this.f3599a = obj;
    }

    /* renamed from: a */
    public Object m39680a() {
        return this.f3599a;
    }

    /* renamed from: a */
    public static PointerIconCompat m39679a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.getSystemIcon(context, i));
        }
        return new PointerIconCompat(null);
    }
}
