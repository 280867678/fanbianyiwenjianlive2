package p535i.p536a.p537a.p538e;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.app.FragmentManager;

/* renamed from: i.a.a.e.f */
/* loaded from: classes2.dex */
public class SupportFragmentPermissionHelper extends BaseSupportPermissionsHelper<Fragment> {
    public SupportFragmentPermissionHelper(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public void mo137a(int i, @NonNull String... strArr) {
        m140b().requestPermissions(strArr, i);
    }

    @Override // p535i.p536a.p537a.p538e.BaseSupportPermissionsHelper
    /* renamed from: c */
    public FragmentManager mo135c() {
        return m140b().getChildFragmentManager();
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public boolean mo136a(@NonNull String str) {
        return m140b().shouldShowRequestPermissionRationale(str);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public Context mo138a() {
        return m140b().getActivity();
    }
}
