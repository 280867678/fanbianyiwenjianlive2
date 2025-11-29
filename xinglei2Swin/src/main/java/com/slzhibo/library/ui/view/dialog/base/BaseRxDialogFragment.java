package com.slzhibo.library.ui.view.dialog.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment;

public abstract class BaseRxDialogFragment extends RxDialogFragment {
    private final float DEFAULT_DIM = 0.5f;
    protected LoadingDialog loadingDialog = null;
    protected Context mContext;
    protected Activity mDialogActivity;
    private DialogDismissListener mDialogDismissListener;
    protected int mHeightPixels;
    protected int mWidthPixels;
    public int pageNum = 1;

    public interface DialogDismissListener {
        void onDialogDismiss(BaseRxDialogFragment baseRxDialogFragment);
    }

    public void getBundle(Bundle bundle) {
    }

    public float getDimAmount() {
        return 0.5f;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        onAttachToContext(context);
    }

    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (VERSION.SDK_INT < 23) {
            onAttachToContext(activity);
        }
    }

    public void onAttachToContext(Context context) {
        this.mContext = context;
        this.mDialogActivity = getActivity() == null ? (Activity) context : getActivity();
        this.mWidthPixels = ScreenUtils.getScreenWidth();
        this.mHeightPixels = ScreenUtils.getScreenHeight();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getBundle(getArguments());
    }

    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initSoftInputListener();
    }

    public void onStart() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        super.onStart();	 Catch:{ Exception -> 0x0003 }
    L_0x0003:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.onStart():void");
    }

    public void show(FragmentManager fragmentManager) {
        show(fragmentManager, getFragmentTag());
    }

    public void show(androidx.fragment.app.FragmentManager r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r2.beginTransaction();	 Catch:{ IllegalStateException -> 0x0013, Exception -> 0x000f }
        r0 = r0.remove(r1);	 Catch:{ IllegalStateException -> 0x0013, Exception -> 0x000f }
        r0.commit();	 Catch:{ IllegalStateException -> 0x0013, Exception -> 0x000f }
        super.show(r2, r3);	 Catch:{ IllegalStateException -> 0x0013, Exception -> 0x000f }
        goto L_0x0013;
    L_0x000f:
        r2 = move-exception;
        r2.printStackTrace();
    L_0x0013:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.show(androidx.fragment.app.FragmentManager, java.lang.String):void");
    }

    public String getFragmentTag() {
        return getClass().getSimpleName();
    }

    public void dismiss() {
        SoftKeyboardUtils.hideDialogSoftKeyboard(getDialog());
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        dialogInterface = this.mDialogDismissListener;
        if (dialogInterface != null) {
            dialogInterface.onDialogDismiss(this);
        }
    }

    public void onDestroyView() {
        if (getDialog() != null) {
            getDialog().setOnShowListener(null);
            getDialog().setOnCancelListener(null);
            getDialog().setOnDismissListener(null);
        }
        super.onDestroyView();
    }

    public void showToast(String str) {
        ToastUtils.showShort(str);
    }

    public void showToast(@StringRes int i) {
        showToast(getString(i));
    }

    public void setOnDismissListener(DialogDismissListener dialogDismissListener) {
        this.mDialogDismissListener = dialogDismissListener;
    }

    public void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    public void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    public boolean isRestrictionUser() {
        if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
            return true;
        }
        dismiss();
        return false;
    }

    public String getArgumentsString(String str) {
        return getArgumentsString(str, "");
    }

    public String getArgumentsString(String str, String str2) {
        if (getArguments() == null) {
            return str2;
        }
        return getArguments().getString(str, str2);
    }

    public int getArgumentsInt(String str) {
        return getArgumentsInt(str, 0);
    }

    public int getArgumentsInt(String str, int i) {
        if (getArguments() == null) {
            return i;
        }
        return getArguments().getInt(str, i);
    }

    public double getArgumentsDouble(String str) {
        return getArgumentsDouble(str, 0.0d);
    }

    public double getArgumentsDouble(String str, double d) {
        if (getArguments() == null) {
            return d;
        }
        return getArguments().getDouble(str, d);
    }

    public float getArgumentsFloat(String str) {
        return getArgumentsFloat(str, 0.0f);
    }

    public float getArgumentsFloat(String str, float f) {
        if (getArguments() == null) {
            return f;
        }
        return getArguments().getFloat(str, f);
    }

    public boolean getArgumentsBoolean(String str) {
        return getArgumentsBoolean(str, false);
    }

    public boolean getArgumentsBoolean(String str, boolean z) {
        if (getArguments() == null) {
            return z;
        }
        return getArguments().getBoolean(str, z);
    }

    public void showLoadingDialog(boolean z) {
        showLoadingDialog(z, true);
    }

    public void showLoadingDialog(boolean z, boolean z2) {
        Context context = this.mContext;
        if (context != null) {
            if (this.loadingDialog == null) {
                this.loadingDialog = new LoadingDialog(context, z2);
            }
            if (z) {
                z = this.loadingDialog;
                if (z && !z.isShowing()) {
                    this.loadingDialog.show();
                }
            }
        }
    }

    public void dismissLoadingDialog() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.loadingDialog;	 Catch:{ Exception -> 0x0011 }
        if (r0 == 0) goto L_0x0011;	 Catch:{ Exception -> 0x0011 }
    L_0x0004:
        r0 = r1.loadingDialog;	 Catch:{ Exception -> 0x0011 }
        r0 = r0.isShowing();	 Catch:{ Exception -> 0x0011 }
        if (r0 == 0) goto L_0x0011;	 Catch:{ Exception -> 0x0011 }
    L_0x000c:
        r0 = r1.loadingDialog;	 Catch:{ Exception -> 0x0011 }
        r0.dismiss();	 Catch:{ Exception -> 0x0011 }
    L_0x0011:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.dismissLoadingDialog():void");
    }

    private void initSoftInputListener() {
        if (getDialog() != null) {
            Window window = getDialog().getWindow();
            if (window != null) {
                window.getDecorView().setOnTouchListener(new -$$Lambda$BaseRxDialogFragment$2r6oQ_148wkOwG9HvZksT_MBlAs());
            }
        }
    }

    public /* synthetic */ boolean lambda$initSoftInputListener$0$BaseRxDialogFragment(View view, MotionEvent motionEvent) {
        if (!(motionEvent.getAction() != null || getDialog().getCurrentFocus() == null || getDialog().getCurrentFocus().getWindowToken() == null)) {
            SoftKeyboardUtils.hideDialogSoftKeyboard(getDialog());
        }
        return null;
    }
}
