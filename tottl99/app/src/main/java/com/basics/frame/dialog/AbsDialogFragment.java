package com.basics.frame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.C3369l;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class AbsDialogFragment extends DialogFragment {
    protected Context mContext;
    protected View mRootView;

    /* renamed from: com.basics.frame.dialog.AbsDialogFragment$a */
    /* loaded from: classes.dex */
    class DialogC3308a extends Dialog {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        DialogC3308a(Context context, int i) {
            super(context, i);
            AbsDialogFragment.this = r1;
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            C3369l.m15453c(AbsDialogFragment.this.mRootView);
            super.dismiss();
        }
    }

    protected abstract boolean canCancel();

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
        DialogC3308a dialogC3308a = new DialogC3308a(this.mContext, getDialogStyle());
        dialogC3308a.setContentView(this.mRootView);
        dialogC3308a.setCancelable(canCancel());
        dialogC3308a.setCanceledOnTouchOutside(canCancel());
        setWindowAttributes(dialogC3308a.getWindow());
        return dialogC3308a;
    }

    protected abstract void setWindowAttributes(Window window);

    @Override // androidx.fragment.app.DialogFragment
    public void show(AbstractC0546j abstractC0546j, String str) {
        try {
            abstractC0546j.mo3359i().mo3240p(this).mo3233h();
            super.show(abstractC0546j, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
