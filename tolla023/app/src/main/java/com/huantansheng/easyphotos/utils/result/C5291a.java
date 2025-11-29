package com.huantansheng.easyphotos.utils.result;

import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* renamed from: com.huantansheng.easyphotos.utils.result.a */
/* loaded from: classes.dex */
public class C5291a {
    private C5291a() {
    }

    /* renamed from: a */
    private HolderFragment m8827a(AbstractC0557j abstractC0557j) {
        return (HolderFragment) abstractC0557j.m25221Y("com.huantansheng.easyphotos");
    }

    /* renamed from: b */
    public static HolderFragment m8826b(Fragment fragment) {
        return new C5291a().m8824d(fragment.getChildFragmentManager());
    }

    /* renamed from: c */
    public static HolderFragment m8825c(FragmentActivity fragmentActivity) {
        return new C5291a().m8824d(fragmentActivity.m25370m0());
    }

    /* renamed from: d */
    private HolderFragment m8824d(AbstractC0557j abstractC0557j) {
        HolderFragment m8827a = m8827a(abstractC0557j);
        if (m8827a == null) {
            HolderFragment holderFragment = new HolderFragment();
            abstractC0557j.m25198i().m25096e(holderFragment, "com.huantansheng.easyphotos").mo25092i();
            abstractC0557j.m25229U();
            return holderFragment;
        }
        return m8827a;
    }
}
