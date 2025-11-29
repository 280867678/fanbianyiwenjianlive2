package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;

/* compiled from: ContextKit.java */
/* renamed from: yp  reason: default package */
/* loaded from: classes2.dex */
public class yp {
    public static boolean a(Context context) {
        Activity b = b(context);
        if (b != null && !b.isFinishing()) {
            return Build.VERSION.SDK_INT < 17 || !b.isDestroyed();
        }
        return false;
    }

    public static Activity b(Context context) {
        boolean z;
        if (context == null) {
            return null;
        }
        while (true) {
            z = context instanceof Activity;
            if (z || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (z) {
            return (Activity) context;
        }
        return null;
    }
}
