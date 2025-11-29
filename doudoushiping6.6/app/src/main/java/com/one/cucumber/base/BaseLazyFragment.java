package com.one.cucumber.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.one.cucumber.C8607R;
import com.one.cucumber.p277b.DialogC8842d;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10630ak;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.success.wtsecret.base.C11999d;
import java.util.List;

@SuppressLint({"LogNotTimber"})
/* loaded from: classes4.dex */
public abstract class BaseLazyFragment extends Fragment implements View.OnClickListener, AbstractC8853a {

    /* renamed from: b */
    private FrameLayout f28775b;

    /* renamed from: c */
    private LayoutInflater f28776c;

    /* renamed from: d */
    private Bundle f28777d;

    /* renamed from: f */
    private Context f28779f;

    /* renamed from: h */
    private DialogC8842d f28781h;

    /* renamed from: i */
    private Dialog f28782i;

    /* renamed from: a */
    private String f28774a = getClass().getSimpleName();

    /* renamed from: e */
    private boolean f28778e = false;

    /* renamed from: g */
    private final C10630ak f28780g = new C10630ak();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo38079a(@AbstractC0209ag Bundle bundle) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo37953b(View view) {
    }

    @AbstractC0203aa
    /* renamed from: f */
    protected abstract int mo37950f();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo37949g() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo37948h() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public void mo37956i() {
    }

    @Override // android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f28779f = context;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f28777d = bundle;
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        this.f28776c = layoutInflater;
        this.f28775b = new FrameLayout(layoutInflater.getContext());
        this.f28775b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return this.f28775b;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f28778e && getUserVisibleHint() && m41490n()) {
            m41492j();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint() && m41490n()) {
            if (!this.f28778e) {
                m41489o();
            } else {
                mo37947k();
            }
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f28778e && getUserVisibleHint() && m41490n()) {
            mo37946l();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.f28778e && getUserVisibleHint() && m41490n()) {
            m41491m();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m41500b("onDestroy");
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m41500b("onDestroyView");
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        m41506a(z);
    }

    @Override // android.support.p019v4.app.Fragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    @AbstractC0208af
    public Context getContext() {
        Context context = super.getContext();
        return context == null ? this.f28779f : context;
    }

    /* renamed from: b */
    private void m41499b(boolean z) {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        if (!fragments.isEmpty()) {
            for (Fragment fragment : fragments) {
                if ((fragment instanceof BaseLazyFragment) && fragment.isVisible() && fragment.getUserVisibleHint()) {
                    ((BaseLazyFragment) fragment).m41506a(z);
                }
            }
        }
    }

    /* renamed from: a */
    public void m41506a(boolean z) {
        if (this.f28778e) {
            if (z) {
                mo37947k();
            } else {
                mo37946l();
            }
            m41499b(z);
        } else if (this.f28775b != null && z) {
            m41489o();
        }
    }

    /* renamed from: n */
    private boolean m41490n() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment.isVisible() && parentFragment.getUserVisibleHint();
        }
        return true;
    }

    public void onBackPressed(View view) {
        FragmentActivity activity;
        if (this.f28780g.m36599c() && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8853a
    /* renamed from: a */
    public boolean mo37996a() {
        m41500b("onBackPressed");
        return false;
    }

    /* renamed from: a */
    public void m41512a(CharSequence charSequence) {
        if (this.f28781h == null) {
            this.f28781h = new DialogC8842d(getContext());
        }
        this.f28781h.m41545a(charSequence);
        m41515a(this.f28781h);
    }

    /* renamed from: a */
    public void m41516a(@AbstractC0220ap int i) {
        m41512a((CharSequence) getString(i));
    }

    /* renamed from: b */
    public void m41503b() {
        m41512a((CharSequence) null);
    }

    /* renamed from: c */
    public void m41498c() {
        m41501b(this.f28781h);
    }

    /* renamed from: a */
    public void m41515a(@AbstractC0209ag Dialog dialog) {
        m41501b(this.f28782i);
        if (dialog != null && !dialog.isShowing()) {
            try {
                dialog.show();
                this.f28782i = dialog;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public void m41501b(@AbstractC0209ag Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f28782i = null;
    }

    /* renamed from: a */
    public void m41513a(View view, FrameLayout.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f28775b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f28775b.addView(view, layoutParams);
        }
    }

    /* renamed from: a */
    public void m41514a(View view) {
        m41513a(view, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: b */
    public void m41502b(@AbstractC0203aa int i) {
        m41514a(this.f28776c.inflate(i, (ViewGroup) null));
    }

    @AbstractC0208af
    /* renamed from: d */
    public FrameLayout m41495d() {
        return this.f28775b;
    }

    /* renamed from: c */
    public <T extends View> T m41497c(@AbstractC0248v int i) {
        return (T) this.f28775b.findViewById(i);
    }

    /* renamed from: a */
    public void m41511a(Class<? extends Activity> cls) {
        startActivity(new Intent(getContext(), cls));
    }

    /* renamed from: a */
    public void m41510a(Class<? extends Activity> cls, int i) {
        startActivityForResult(new Intent(getContext(), cls), i);
    }

    /* renamed from: a */
    public void m41504a(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setOnClickListener(this);
            }
        }
    }

    /* renamed from: a */
    public void m41505a(int... iArr) {
        for (int i : iArr) {
            View c = m41497c(i);
            if (c != null) {
                c.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f28780g.m36599c()) {
            mo37953b(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m41494d(@AbstractC0220ap int i) {
        m41509a(getString(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41509a(String str) {
        if (!C11999d.m31839a(str)) {
            Toast.makeText(getContext(), str, 1).show();
        }
    }

    /* renamed from: a */
    protected void m41507a(@AbstractC0209ag String str, String str2) {
        if (C11999d.m31839a(str)) {
            str = str2;
        }
        m41509a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41508a(@AbstractC0209ag String str, @AbstractC0220ap int i) {
        if (C11999d.m31839a(str)) {
            str = getString(i);
        }
        m41509a(str);
    }

    /* renamed from: b */
    protected void m41500b(String str) {
        C10624ag.m36658b(str);
    }

    /* renamed from: c */
    public void m41496c(String str) {
        if (str == null) {
            str = "";
        }
        this.f28774a = str;
    }

    /* renamed from: e */
    public String m41493e() {
        return this.f28774a;
    }

    /* renamed from: o */
    private void m41489o() {
        this.f28778e = true;
        mo37964b(this.f28777d);
        if (!mo38079a(getArguments())) {
            mo37949g();
            View c = m41497c(C8607R.C8610id.fake_status_bar);
            if (c != null) {
                ViewGroup.LayoutParams layoutParams = c.getLayoutParams();
                layoutParams.height = CommonUtil.getStatusBarHeight(getContext());
                c.setLayoutParams(layoutParams);
            }
            mo37948h();
            mo37956i();
            m41492j();
            mo37947k();
        }
    }

    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
        m41500b("onCreateLazy");
        int f = mo37950f();
        if (f > 0) {
            m41502b(f);
        }
    }

    /* renamed from: j */
    public void m41492j() {
        m41500b("onStartLazy");
    }

    /* renamed from: k */
    public void mo37947k() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseCommonActivity) {
            m41500b("setCurrentLazyFragment");
            ((BaseCommonActivity) activity).m41536a(this);
        }
        m41500b("onResumeLazy");
    }

    /* renamed from: l */
    public void mo37946l() {
        m41500b("onPauseLazy");
    }

    /* renamed from: m */
    public void m41491m() {
        m41500b("onStopLazy");
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseCommonActivity) {
            m41500b("removeCurrentLazyFragment");
            ((BaseCommonActivity) activity).m41525b(this);
        }
    }
}
