package p067e.p304t.p305a.p432i.p440l0;

import android.content.Context;
import android.support.p001v4.app.FragmentActivity;
import android.support.p001v4.content.ContextCompat;

/* renamed from: e.t.a.i.l0.b */
/* loaded from: classes2.dex */
public class PermissionX {
    /* renamed from: a */
    public static PermissionCollection m1212a(FragmentActivity fragmentActivity) {
        return new PermissionCollection(fragmentActivity);
    }

    /* renamed from: a */
    public static boolean m1213a(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }
}
