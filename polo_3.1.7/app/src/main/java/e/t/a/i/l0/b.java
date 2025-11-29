package e.t.a.i.l0;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v4.content.ContextCompat;

/* compiled from: PermissionX.java */
/* loaded from: classes2.dex */
public class b {
    public static a a(FragmentActivity fragmentActivity) {
        return new a(fragmentActivity);
    }

    public static boolean a(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }
}
