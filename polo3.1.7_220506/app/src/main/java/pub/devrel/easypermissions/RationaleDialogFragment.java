package pub.devrel.easypermissions;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import android.support.annotation.StyleRes;
import p535i.p536a.p537a.RationaleDialogClickListener;
import p535i.p536a.p537a.RationaleDialogConfig;
import pub.devrel.easypermissions.EasyPermissions;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes2.dex */
public class RationaleDialogFragment extends DialogFragment {

    /* renamed from: b */
    public EasyPermissions.PermissionCallbacks f21345b;

    /* renamed from: c */
    public EasyPermissions.AbstractC6418a f21346c;

    /* renamed from: d */
    public boolean f21347d = false;

    /* renamed from: a */
    public static RationaleDialogFragment m18a(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String[] strArr) {
        RationaleDialogFragment rationaleDialogFragment = new RationaleDialogFragment();
        rationaleDialogFragment.setArguments(new RationaleDialogConfig(str, str2, str3, i, i2, strArr).m147a());
        return rationaleDialogFragment;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (Build.VERSION.SDK_INT >= 17 && getParentFragment() != null) {
            if (getParentFragment() instanceof EasyPermissions.PermissionCallbacks) {
                this.f21345b = (EasyPermissions.PermissionCallbacks) getParentFragment();
            }
            if (getParentFragment() instanceof EasyPermissions.AbstractC6418a) {
                this.f21346c = (EasyPermissions.AbstractC6418a) getParentFragment();
            }
        }
        if (context instanceof EasyPermissions.PermissionCallbacks) {
            this.f21345b = (EasyPermissions.PermissionCallbacks) context;
        }
        if (context instanceof EasyPermissions.AbstractC6418a) {
            this.f21346c = (EasyPermissions.AbstractC6418a) context;
        }
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        RationaleDialogConfig dVar = new RationaleDialogConfig(getArguments());
        return dVar.m146a(getActivity(), new RationaleDialogClickListener(this, dVar, this.f21345b, this.f21346c));
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f21345b = null;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        this.f21347d = true;
        super.onSaveInstanceState(bundle);
    }

    /* renamed from: a */
    public void m19a(FragmentManager fragmentManager, String str) {
        if ((Build.VERSION.SDK_INT < 26 || !fragmentManager.isStateSaved()) && !this.f21347d) {
            show(fragmentManager, str);
        }
    }
}
