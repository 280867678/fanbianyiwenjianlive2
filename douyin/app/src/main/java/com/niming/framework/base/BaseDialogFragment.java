package com.niming.framework.base;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.g;
import androidx.fragment.app.m;
import com.niming.framework.R;

/* loaded from: classes2.dex */
public abstract class BaseDialogFragment extends android.support.v4.app.BaseDialogFragment implements View.OnClickListener {
    private static final float p0 = 0.0f;
    protected a o0;

    /* loaded from: classes2.dex */
    public interface a {
        void b();

        void dismiss();
    }

    protected int a(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Bundle bundle) {
    }

    protected abstract void a(View view);

    protected int b(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getWidth();
    }

    protected abstract int getViewRes();

    public int h() {
        return -2;
    }

    public int i() {
        return -2;
    }

    public float j() {
        return 0.0f;
    }

    public int k() {
        return 80;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean l() {
        return true;
    }

    public boolean m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean n() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // androidx.fragment.app.b
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            a(arguments);
        }
        return a(layoutInflater, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        a aVar = this.o0;
        if (aVar != null) {
            aVar.dismiss();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (m()) {
                attributes.windowAnimations = R.style.BottomDialogFragmentAnimation;
            }
            attributes.width = b(getActivity());
            attributes.height = h();
            attributes.dimAmount = j();
            attributes.gravity = k();
            window.setAttributes(attributes);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        a(view);
        Dialog dialog = getDialog();
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(n());
        setCancelable(l());
    }

    @Override // androidx.fragment.app.b
    public int show(m mVar, String str) {
        a aVar = this.o0;
        if (aVar != null) {
            aVar.b();
        }
        return super.show(mVar, str);
    }

    private View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(getViewRes(), viewGroup, false);
    }

    @Override // android.support.v4.app.BaseDialogFragment, androidx.fragment.app.b
    public void show(g gVar, String str) {
        a aVar = this.o0;
        if (aVar != null) {
            aVar.b();
        }
        super.show(gVar, str);
    }
}
