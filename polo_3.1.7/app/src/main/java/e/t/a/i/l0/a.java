package e.t.a.i.l0;

import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import e.t.a.i.l0.d.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* compiled from: PermissionCollection.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public FragmentActivity f14019a;

    /* renamed from: b  reason: collision with root package name */
    public Fragment f14020b;

    public a(FragmentActivity fragmentActivity) {
        this.f14019a = fragmentActivity;
    }

    public e a(String... strArr) {
        return a(new ArrayList(Arrays.asList(strArr)));
    }

    public e a(List<String> list) {
        boolean z;
        int i2;
        HashSet hashSet = new HashSet(list);
        HashSet hashSet2 = new HashSet();
        if (hashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            int i3 = Build.VERSION.SDK_INT;
            Fragment fragment = this.f14020b;
            if (fragment == null || fragment.getContext() == null) {
                i2 = this.f14019a.getApplicationInfo().targetSdkVersion;
            } else {
                i2 = this.f14020b.getContext().getApplicationInfo().targetSdkVersion;
            }
            if (i3 >= 30 && i2 >= 30) {
                hashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                z = true;
                return new e(this.f14019a, this.f14020b, hashSet, z, hashSet2);
            } else if (i3 < 29) {
                hashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                hashSet2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        z = false;
        return new e(this.f14019a, this.f14020b, hashSet, z, hashSet2);
    }
}
