package com.huantansheng.easyphotos.utils.result;

import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* renamed from: com.huantansheng.easyphotos.utils.result.a */
/* loaded from: classes.dex */
public class C5193a {
    private C5193a() {
    }

    /* renamed from: a */
    private HolderFragment m23319a(AbstractC0546j abstractC0546j) {
        return (HolderFragment) abstractC0546j.mo3345Y("com.huantansheng.easyphotos");
    }

    /* renamed from: b */
    public static HolderFragment m23320b(Fragment fragment) {
        return new C5193a().m23322d(fragment.getChildFragmentManager());
    }

    /* renamed from: c */
    public static HolderFragment m23321c(FragmentActivity fragmentActivity) {
        return new C5193a().m23322d(fragmentActivity.mo3155c0());
    }

    /* renamed from: d */
    private HolderFragment m23322d(AbstractC0546j abstractC0546j) {
        HolderFragment m23319a = m23319a(abstractC0546j);
        if (m23319a == null) {
            HolderFragment holderFragment = new HolderFragment();
            abstractC0546j.mo3359i().mo3472e(holderFragment, "com.huantansheng.easyphotos").mo3234i();
            abstractC0546j.mo3338U();
            return holderFragment;
        }
        return m23319a;
    }
}
