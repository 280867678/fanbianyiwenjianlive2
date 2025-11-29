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
import com.niming.framework.C5124R;

/* loaded from: classes2.dex */
public abstract class BaseDialogFragment extends android.support.p002v4.app.BaseDialogFragment implements View.OnClickListener {

    /* renamed from: a */
    private static final float f28715a = 0.0f;

    /* renamed from: c */
    protected AbstractC5141a f28716c;

    /* renamed from: com.niming.framework.base.BaseDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5141a {
        /* renamed from: a */
        void mo6387a();

        /* renamed from: b */
        void mo6386b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
    }

    /* renamed from: a */
    protected abstract void mo6183a(View view);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo6186a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public boolean mo6180b() {
        return true;
    }

    /* renamed from: c */
    public float mo6178c() {
        return 0.0f;
    }

    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    /* renamed from: f */
    protected abstract int mo6175f();

    /* renamed from: i */
    public boolean mo11554i() {
        return true;
    }

    /* renamed from: j */
    public int m12128j() {
        return -2;
    }

    /* renamed from: k */
    public int m12127k() {
        return -2;
    }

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
            mo6184a(arguments);
        }
        return m12130a(layoutInflater, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo6183a(view);
        Dialog dialog = getDialog();
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(mo6180b());
        setCancelable(mo6186a());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (mo11554i()) {
                attributes.windowAnimations = C5124R.style.BottomDialogFragmentAnimation;
            }
            attributes.width = mo11556c(getActivity());
            attributes.height = m12128j();
            attributes.dimAmount = mo6178c();
            attributes.gravity = mo6177d();
            window.setAttributes(attributes);
        }
    }

    /* renamed from: b */
    protected int m12129b(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getHeight();
    }

    /* renamed from: c */
    protected int mo11556c(Activity activity) {
        return activity.getWindowManager().getDefaultDisplay().getWidth();
    }

    /* renamed from: a */
    private View m12130a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(mo6175f(), viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction mVar, String str) {
        AbstractC5141a aVar = this.f28716c;
        if (aVar != null) {
            aVar.mo6387a();
        }
        return super.show(mVar, str);
    }

    @Override // android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        AbstractC5141a aVar = this.f28716c;
        if (aVar != null) {
            aVar.mo6387a();
        }
        super.show(gVar, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC5141a aVar = this.f28716c;
        if (aVar != null) {
            aVar.mo6386b();
        }
        super.onDestroy();
    }
}
