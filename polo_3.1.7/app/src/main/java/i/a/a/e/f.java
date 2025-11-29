package i.a.a.e;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;

/* compiled from: SupportFragmentPermissionHelper.java */
/* loaded from: classes2.dex */
public class f extends c<Fragment> {
    public f(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override // i.a.a.e.e
    public void a(int i2, @NonNull String... strArr) {
        b().requestPermissions(strArr, i2);
    }

    @Override // i.a.a.e.c
    public FragmentManager c() {
        return b().getChildFragmentManager();
    }

    @Override // i.a.a.e.e
    public boolean a(@NonNull String str) {
        return b().shouldShowRequestPermissionRationale(str);
    }

    @Override // i.a.a.e.e
    public Context a() {
        return b().getActivity();
    }
}
