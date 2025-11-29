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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.niming.framework.C4728R;

/* loaded from: classes2.dex */
public abstract class BaseDialogFragment extends android.support.p002v4.app.BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b */
    private static final float f26508b = 0.0f;

    /* renamed from: a */
    protected AbstractC4743a f26509a;

    /* renamed from: com.niming.framework.base.BaseDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4743a {
        /* renamed from: a */
        void mo6354a();

        /* renamed from: b */
        void mo6353b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
    }

    /* renamed from: a */
    protected abstract void mo6230a(View view);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo6232a() {
        return true;
    }

    /* renamed from: b */
    public boolean mo9203b() {
        return true;
    }

    /* renamed from: c */
    public int mo6226c() {
        return 80;
    }

    /* renamed from: d */
    public float mo6224d() {
        return 0.0f;
    }

    /* renamed from: e */
    public int mo7932e() {
        return -2;
    }

    /* renamed from: f */
    public int m9740f() {
        return -2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public boolean mo6223g() {
        return true;
    }

    /* renamed from: h */
    protected abstract int mo6222h();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            mo6231a(arguments);
        }
        return m9741a(layoutInflater, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(mo6223g());
        setCancelable(mo6232a());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (mo9203b()) {
                attributes.windowAnimations = C4728R.style.BottomDialogFragmentAnimation;
            }
            attributes.width = mo9202b(getActivity());
            attributes.height = mo7932e();
            attributes.dimAmount = mo6224d();
            attributes.gravity = mo6226c();
            window.setAttributes(attributes);
        }
    }

    /* renamed from: a */
    protected int m9742a(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getHeight();
    }

    /* renamed from: b */
    protected int mo9202b(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getWidth();
    }

    /* renamed from: a */
    private View m9741a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(mo6222h(), viewGroup, false);
        mo6230a(inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction mVar, String str) {
        AbstractC4743a aVar = this.f26509a;
        if (aVar != null) {
            aVar.mo6354a();
        }
        return super.show(mVar, str);
    }

    @Override // android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        AbstractC4743a aVar = this.f26509a;
        if (aVar != null) {
            aVar.mo6354a();
        }
        super.show(gVar, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC4743a aVar = this.f26509a;
        if (aVar != null) {
            aVar.mo6353b();
        }
        super.onDestroy();
    }
}
