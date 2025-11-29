package com.huantansheng.easyphotos.utils.result;

import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* renamed from: com.huantansheng.easyphotos.utils.result.a */
/* loaded from: classes.dex */
public class C5218a {
    private C5218a() {
    }

    /* renamed from: a */
    private HolderFragment m7917a(AbstractC0557j abstractC0557j) {
        return (HolderFragment) abstractC0557j.m24186Y("com.huantansheng.easyphotos");
    }

    /* renamed from: b */
    public static HolderFragment m7916b(Fragment fragment) {
        return new C5218a().m7914d(fragment.getChildFragmentManager());
    }

    /* renamed from: c */
    public static HolderFragment m7915c(FragmentActivity fragmentActivity) {
        return new C5218a().m7914d(fragmentActivity.m24335c0());
    }

    /* renamed from: d */
    private HolderFragment m7914d(AbstractC0557j abstractC0557j) {
        HolderFragment m7917a = m7917a(abstractC0557j);
        if (m7917a == null) {
            HolderFragment holderFragment = new HolderFragment();
            abstractC0557j.m24163i().m24061e(holderFragment, "com.huantansheng.easyphotos").mo24057i();
            abstractC0557j.m24194U();
            return holderFragment;
        }
        return m7917a;
    }
}
