package com.google.android.exoplayer2.util;

import android.os.Build;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.fp */
/* loaded from: classes3.dex */
public final class C1402fp {
    public FragmentActivity OooO00o;
    public Fragment OooO0O0;

    public C1402fp(FragmentActivity fragmentActivity) {
        C1907tw.OooO0o0(fragmentActivity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        this.OooO00o = fragmentActivity;
    }

    public final C1295cq OooO00o(List<String> list) {
        int i;
        C1907tw.OooO0o0(list, "permissions");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i2 = Build.VERSION.SDK_INT;
        FragmentActivity fragmentActivity = this.OooO00o;
        if (fragmentActivity != null) {
            C1907tw.OooO0OO(fragmentActivity);
            i = fragmentActivity.getApplicationInfo().targetSdkVersion;
        } else {
            Fragment fragment = this.OooO0O0;
            C1907tw.OooO0OO(fragment);
            i = fragment.requireContext().getApplicationInfo().targetSdkVersion;
        }
        for (String str : list) {
            if (C1648mp.OooO00o().contains(str)) {
                linkedHashSet2.add(str);
            } else {
                linkedHashSet.add(str);
            }
        }
        if (linkedHashSet2.contains("android.permission.ACCESS_BACKGROUND_LOCATION") && (i2 == 29 || (i2 == 30 && i < 30))) {
            linkedHashSet2.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            linkedHashSet.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        return new C1295cq(this.OooO00o, this.OooO0O0, linkedHashSet, linkedHashSet2);
    }

    public final C1295cq OooO0O0(String... strArr) {
        C1907tw.OooO0o0(strArr, "permissions");
        return OooO00o(C1546jt.OooO0oO(Arrays.copyOf(strArr, strArr.length)));
    }
}
