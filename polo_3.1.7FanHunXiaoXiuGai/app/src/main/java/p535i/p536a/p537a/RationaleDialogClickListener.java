package p535i.p536a.p537a;

import android.app.Activity;
import android.content.DialogInterface;
import android.support.p001v4.app.Fragment;
import java.util.Arrays;
import p535i.p536a.p537a.p538e.PermissionHelper;
import pub.devrel.easypermissions.EasyPermissions;
import pub.devrel.easypermissions.RationaleDialogFragment;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* renamed from: i.a.a.c */
/* loaded from: classes2.dex */
public class RationaleDialogClickListener implements DialogInterface.OnClickListener {

    /* renamed from: b */
    public Object f21104b;

    /* renamed from: c */
    public RationaleDialogConfig f21105c;

    /* renamed from: d */
    public EasyPermissions.PermissionCallbacks f21106d;

    /* renamed from: e */
    public EasyPermissions.AbstractC6418a f21107e;

    public RationaleDialogClickListener(RationaleDialogFragmentCompat rationaleDialogFragmentCompat, RationaleDialogConfig dVar, EasyPermissions.PermissionCallbacks permissionCallbacks, EasyPermissions.AbstractC6418a aVar) {
        Object obj;
        if (rationaleDialogFragmentCompat.getParentFragment() != null) {
            obj = rationaleDialogFragmentCompat.getParentFragment();
        } else {
            obj = rationaleDialogFragmentCompat.getActivity();
        }
        this.f21104b = obj;
        this.f21105c = dVar;
        this.f21106d = permissionCallbacks;
        this.f21107e = aVar;
    }

    /* renamed from: a */
    public final void m148a() {
        EasyPermissions.PermissionCallbacks permissionCallbacks = this.f21106d;
        if (permissionCallbacks != null) {
            RationaleDialogConfig dVar = this.f21105c;
            permissionCallbacks.mo23a(dVar.f21111d, Arrays.asList(dVar.f21113f));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        RationaleDialogConfig dVar = this.f21105c;
        int i2 = dVar.f21111d;
        if (i == -1) {
            String[] strArr = dVar.f21113f;
            EasyPermissions.AbstractC6418a aVar = this.f21107e;
            if (aVar != null) {
                aVar.m21a(i2);
            }
            Object obj = this.f21104b;
            if (obj instanceof Fragment) {
                PermissionHelper.m143a((Fragment) obj).mo137a(i2, strArr);
            } else if (obj instanceof Activity) {
                PermissionHelper.m144a((Activity) obj).mo137a(i2, strArr);
            } else {
                throw new RuntimeException("Host must be an Activity or Fragment!");
            }
        } else {
            EasyPermissions.AbstractC6418a aVar2 = this.f21107e;
            if (aVar2 != null) {
                aVar2.m20b(i2);
            }
            m148a();
        }
    }

    public RationaleDialogClickListener(RationaleDialogFragment rationaleDialogFragment, RationaleDialogConfig dVar, EasyPermissions.PermissionCallbacks permissionCallbacks, EasyPermissions.AbstractC6418a aVar) {
        this.f21104b = rationaleDialogFragment.getActivity();
        this.f21105c = dVar;
        this.f21106d = permissionCallbacks;
        this.f21107e = aVar;
    }
}
