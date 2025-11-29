package p067e.slzhibo.library.utils.permission;

import android.os.Build;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import p067e.slzhibo.library.utils.permission.request.PermissionBuilder;

/* renamed from: e.t.a.i.l0.a */
/* loaded from: classes2.dex */
public class PermissionCollection {

    /* renamed from: a */
    public FragmentActivity f20262a;

    /* renamed from: b */
    public Fragment f20263b;

    public PermissionCollection(FragmentActivity fragmentActivity) {
        this.f20262a = fragmentActivity;
    }

    /* renamed from: a */
    public PermissionBuilder m1214a(String... strArr) {
        return m1215a(new ArrayList(Arrays.asList(strArr)));
    }

    /* renamed from: a */
    public PermissionBuilder m1215a(List<String> list) {
        boolean z;
        int i;
        HashSet hashSet = new HashSet(list);
        HashSet hashSet2 = new HashSet();
        if (hashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            int i2 = Build.VERSION.SDK_INT;
            Fragment fragment = this.f20263b;
            if (fragment == null || fragment.getContext() == null) {
                i = this.f20262a.getApplicationInfo().targetSdkVersion;
            } else {
                i = this.f20263b.getContext().getApplicationInfo().targetSdkVersion;
            }
            if (i2 >= 30 && i >= 30) {
                hashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                z = true;
                return new PermissionBuilder(this.f20262a, this.f20263b, hashSet, z, hashSet2);
            } else if (i2 < 29) {
                hashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                hashSet2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        z = false;
        return new PermissionBuilder(this.f20262a, this.f20263b, hashSet, z, hashSet2);
    }
}
