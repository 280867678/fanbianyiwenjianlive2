package p535i.p536a.p537a.p538e;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.p001v4.app.ActivityCompat;
import android.util.Log;
import pub.devrel.easypermissions.RationaleDialogFragment;

/* renamed from: i.a.a.e.a */
/* loaded from: classes2.dex */
public class ActivityPermissionHelper extends PermissionHelper<Activity> {
    public ActivityPermissionHelper(Activity activity) {
        super(activity);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public void mo137a(int i, @NonNull String... strArr) {
        ActivityCompat.requestPermissions(m140b(), strArr, i);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: b */
    public void mo139b(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        FragmentManager fragmentManager = m140b().getFragmentManager();
        if (fragmentManager.findFragmentByTag("RationaleDialogFragment") instanceof RationaleDialogFragment) {
            Log.d("ActPermissionHelper", "Found existing fragment, not showing rationale.");
        } else {
            RationaleDialogFragment.m18a(str2, str3, str, i, i2, strArr).m19a(fragmentManager, "RationaleDialogFragment");
        }
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public boolean mo136a(@NonNull String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(m140b(), str);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public Context mo138a() {
        return m140b();
    }
}
