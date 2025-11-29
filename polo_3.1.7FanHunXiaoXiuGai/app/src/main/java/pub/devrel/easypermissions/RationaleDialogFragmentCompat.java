package pub.devrel.easypermissions;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import android.support.annotation.StyleRes;
import android.support.p001v4.app.FragmentManager;
import android.support.p004v7.app.AppCompatDialogFragment;
import p535i.p536a.p537a.RationaleDialogClickListener;
import p535i.p536a.p537a.RationaleDialogConfig;
import pub.devrel.easypermissions.EasyPermissions;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes2.dex */
public class RationaleDialogFragmentCompat extends AppCompatDialogFragment {

    /* renamed from: b */
    public EasyPermissions.PermissionCallbacks f21348b;

    /* renamed from: c */
    public EasyPermissions.AbstractC6418a f21349c;

    /* renamed from: a */
    public static RationaleDialogFragmentCompat m16a(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String[] strArr) {
        RationaleDialogFragmentCompat rationaleDialogFragmentCompat = new RationaleDialogFragmentCompat();
        rationaleDialogFragmentCompat.setArguments(new RationaleDialogConfig(str2, str3, str, i, i2, strArr).m147a());
        return rationaleDialogFragmentCompat;
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() != null) {
            if (getParentFragment() instanceof EasyPermissions.PermissionCallbacks) {
                this.f21348b = (EasyPermissions.PermissionCallbacks) getParentFragment();
            }
            if (getParentFragment() instanceof EasyPermissions.AbstractC6418a) {
                this.f21349c = (EasyPermissions.AbstractC6418a) getParentFragment();
            }
        }
        if (context instanceof EasyPermissions.PermissionCallbacks) {
            this.f21348b = (EasyPermissions.PermissionCallbacks) context;
        }
        if (context instanceof EasyPermissions.AbstractC6418a) {
            this.f21349c = (EasyPermissions.AbstractC6418a) context;
        }
    }

    @Override // android.support.p004v7.app.AppCompatDialogFragment, android.support.p001v4.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        RationaleDialogConfig dVar = new RationaleDialogConfig(getArguments());
        return dVar.m145b(getContext(), new RationaleDialogClickListener(this, dVar, this.f21348b, this.f21349c));
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f21348b = null;
        this.f21349c = null;
    }

    /* renamed from: a */
    public void m17a(FragmentManager fragmentManager, String str) {
        if (!fragmentManager.isStateSaved()) {
            show(fragmentManager, str);
        }
    }
}
