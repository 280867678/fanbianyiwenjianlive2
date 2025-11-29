package i.a.a;

import android.app.Activity;
import android.content.DialogInterface;
import android.support.v4.app.Fragment;
import i.a.a.e.e;
import java.util.Arrays;
import pub.devrel.easypermissions.EasyPermissions;
import pub.devrel.easypermissions.RationaleDialogFragment;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* compiled from: RationaleDialogClickListener.java */
/* loaded from: classes2.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public Object f14804b;

    /* renamed from: c  reason: collision with root package name */
    public d f14805c;

    /* renamed from: d  reason: collision with root package name */
    public EasyPermissions.PermissionCallbacks f14806d;

    /* renamed from: e  reason: collision with root package name */
    public EasyPermissions.a f14807e;

    public c(RationaleDialogFragmentCompat rationaleDialogFragmentCompat, d dVar, EasyPermissions.PermissionCallbacks permissionCallbacks, EasyPermissions.a aVar) {
        Object obj;
        if (rationaleDialogFragmentCompat.getParentFragment() != null) {
            obj = rationaleDialogFragmentCompat.getParentFragment();
        } else {
            obj = rationaleDialogFragmentCompat.getActivity();
        }
        this.f14804b = obj;
        this.f14805c = dVar;
        this.f14806d = permissionCallbacks;
        this.f14807e = aVar;
    }

    public final void a() {
        EasyPermissions.PermissionCallbacks permissionCallbacks = this.f14806d;
        if (permissionCallbacks != null) {
            d dVar = this.f14805c;
            permissionCallbacks.a(dVar.f14811d, Arrays.asList(dVar.f14813f));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i2) {
        d dVar = this.f14805c;
        int i3 = dVar.f14811d;
        if (i2 == -1) {
            String[] strArr = dVar.f14813f;
            EasyPermissions.a aVar = this.f14807e;
            if (aVar != null) {
                aVar.a(i3);
            }
            Object obj = this.f14804b;
            if (obj instanceof Fragment) {
                e.a((Fragment) obj).a(i3, strArr);
            } else if (obj instanceof Activity) {
                e.a((Activity) obj).a(i3, strArr);
            } else {
                throw new RuntimeException("Host must be an Activity or Fragment!");
            }
        } else {
            EasyPermissions.a aVar2 = this.f14807e;
            if (aVar2 != null) {
                aVar2.b(i3);
            }
            a();
        }
    }

    public c(RationaleDialogFragment rationaleDialogFragment, d dVar, EasyPermissions.PermissionCallbacks permissionCallbacks, EasyPermissions.a aVar) {
        this.f14804b = rationaleDialogFragment.getActivity();
        this.f14805c = dVar;
        this.f14806d = permissionCallbacks;
        this.f14807e = aVar;
    }
}
