package razerdp.basepopup;

import android.app.Activity;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.view.View;

/* renamed from: razerdp.basepopup.e */
/* loaded from: classes.dex */
public class C21653e implements AbstractC21648c {
    @Override // razerdp.basepopup.AbstractC21648c
    /* renamed from: a */
    public BasePopupWindow mo668a(BasePopupWindow basePopupWindow, Object obj) {
        return basePopupWindow;
    }

    @Override // razerdp.basepopup.AbstractC21648c
    /* renamed from: b */
    public BasePopupWindow mo667b(BasePopupWindow basePopupWindow, Object obj) {
        return basePopupWindow;
    }

    @Override // razerdp.basepopup.AbstractC21648c
    /* renamed from: a */
    public View mo669a(BasePopupWindow basePopupWindow, Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        try {
            for (Fragment fragment : ((FragmentActivity) activity).getSupportFragmentManager().getFragments()) {
                if (fragment instanceof DialogFragment) {
                    DialogFragment dialogFragment = (DialogFragment) fragment;
                    if (dialogFragment.getDialog() != null && dialogFragment.getDialog().isShowing() && !dialogFragment.isRemoving()) {
                        return dialogFragment.getView();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
