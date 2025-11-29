package p535i.p536a.p537a.p538e;

import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.p001v4.app.FragmentManager;
import android.util.Log;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* renamed from: i.a.a.e.c */
/* loaded from: classes2.dex */
public abstract class BaseSupportPermissionsHelper<T> extends PermissionHelper<T> {
    public BaseSupportPermissionsHelper(@NonNull T t) {
        super(t);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: b */
    public void mo139b(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        FragmentManager c = mo135c();
        if (c.findFragmentByTag("RationaleDialogFragmentCompat") instanceof RationaleDialogFragmentCompat) {
            Log.d("BSPermissionsHelper", "Found existing fragment, not showing rationale.");
        } else {
            RationaleDialogFragmentCompat.m16a(str, str2, str3, i, i2, strArr).m17a(c, "RationaleDialogFragmentCompat");
        }
    }

    /* renamed from: c */
    public abstract FragmentManager mo135c();
}
