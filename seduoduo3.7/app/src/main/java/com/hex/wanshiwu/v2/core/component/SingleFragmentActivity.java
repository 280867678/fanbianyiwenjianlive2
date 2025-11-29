package com.hex.wanshiwu.v2.core.component;

import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.aiyouni.sdd67.R;

import me.imid.swipebacklayout.lib.app.SwipeBackActivity;

/* renamed from: com.hex.wanshiwu.v2.core.component.SingleFragmentActivity */
/* loaded from: classes2.dex */
public abstract class SingleFragmentActivity<T extends BaseFragment> extends SwipeBackActivity {
    /* renamed from: a */
    public final void m14636a(T t) {
        getSupportFragmentManager().m38549b().m38384a(m14635g(), t).mo38385a();
    }

    public abstract T createFragment();

    @IdRes
    /* renamed from: g */
    public int m14635g() {
        return R.id.fragment_container;
    }

    /* renamed from: h */
    public final T m14634h() {
        return (T) getSupportFragmentManager().m38548b(m14635g());
    }

    @LayoutRes
    /* renamed from: i */
    public int mo11186i() {
        return R.layout.activity_single_fragment;
    }

    /* renamed from: j */
    public void m14633j() {
        setContentView(mo11186i());
        if (!m14632k().booleanValue()) {
            mo9243l();
            m14636a((SingleFragmentActivity<T>) createFragment());
        }
    }

    /* renamed from: k */
    public final Boolean m14632k() {
        return Boolean.valueOf(m14634h() != null);
    }

    /* renamed from: l */
    public void mo9243l() {
    }

    /* renamed from: m */
    public boolean m14631m() {
        return true;
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (m14631m()) {
            m14633j();
        }
    }
}
