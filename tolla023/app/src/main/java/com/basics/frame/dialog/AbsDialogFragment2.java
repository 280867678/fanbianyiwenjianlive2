package com.basics.frame.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class AbsDialogFragment2 extends DialogFragment {

    /* renamed from: a */
    protected Context f13705a;

    /* renamed from: b */
    protected View f13706b;

    /* renamed from: c */
    private AbstractC3389a f13707c;

    /* renamed from: com.basics.frame.dialog.AbsDialogFragment2$a */
    /* loaded from: classes.dex */
    public interface AbstractC3389a {
        /* renamed from: a */
        void m15526a(AbsDialogFragment2 absDialogFragment2);

        /* renamed from: b */
        void m15525b(AbsDialogFragment2 absDialogFragment2);
    }

    protected abstract boolean canCancel();

    protected abstract int getDialogStyle();

    protected abstract int getLayoutId();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AbstractC3389a abstractC3389a = this.f13707c;
        if (abstractC3389a != null) {
            abstractC3389a.m15525b(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = (Context) new WeakReference(getActivity()).get();
        this.f13705a = context;
        this.f13706b = LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) null);
        Dialog dialog = new Dialog(this.f13705a, getDialogStyle());
        dialog.setContentView(this.f13706b);
        dialog.setCancelable(canCancel());
        dialog.setCanceledOnTouchOutside(canCancel());
        setWindowAttributes(dialog.getWindow());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC3389a abstractC3389a = this.f13707c;
        if (abstractC3389a != null) {
            abstractC3389a.m15526a(this);
        }
        this.f13707c = null;
        super.onDestroy();
    }

    protected abstract void setWindowAttributes(Window window);
}
