package com.basics.frame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.C3387l;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class AbsDialogFragment extends DialogFragment {
    protected Context mContext;
    protected View mRootView;

    /* renamed from: com.basics.frame.dialog.AbsDialogFragment$a */
    /* loaded from: classes.dex */
    class DialogC3326a extends Dialog {
        DialogC3326a(Context context, int i) {
            super(context, i);
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            C3387l.m14371c(AbsDialogFragment.this.mRootView);
            super.dismiss();
        }
    }

    protected abstract boolean canCancel();

    /* JADX INFO: Access modifiers changed from: protected */
    public View findViewById(int i) {
        View view = this.mRootView;
        if (view != null) {
            return view.findViewById(i);
        }
        return null;
    }

    protected abstract int getDialogStyle();

    protected abstract int getLayoutId();

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = (Context) new WeakReference(getActivity()).get();
        this.mContext = context;
        this.mRootView = LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) null);
        DialogC3326a dialogC3326a = new DialogC3326a(this.mContext, getDialogStyle());
        dialogC3326a.setContentView(this.mRootView);
        dialogC3326a.setCancelable(canCancel());
        dialogC3326a.setCanceledOnTouchOutside(canCancel());
        setWindowAttributes(dialogC3326a.getWindow());
        return dialogC3326a;
    }

    protected abstract void setWindowAttributes(Window window);

    @Override // androidx.fragment.app.DialogFragment
    public void show(AbstractC0557j abstractC0557j, String str) {
        try {
            abstractC0557j.m24163i().mo24050p(this).mo24058h();
            super.show(abstractC0557j, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
