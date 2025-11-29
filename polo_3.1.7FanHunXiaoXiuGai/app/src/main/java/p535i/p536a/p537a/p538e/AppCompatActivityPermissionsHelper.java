package p535i.p536a.p537a.p538e;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p001v4.app.ActivityCompat;
import android.support.p001v4.app.FragmentManager;
import android.support.p004v7.app.AppCompatActivity;

/* renamed from: i.a.a.e.b */
/* loaded from: classes2.dex */
public class AppCompatActivityPermissionsHelper extends BaseSupportPermissionsHelper<AppCompatActivity> {
    public AppCompatActivityPermissionsHelper(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public void mo137a(int i, @NonNull String... strArr) {
        ActivityCompat.requestPermissions(m140b(), strArr, i);
    }

    @Override // p535i.p536a.p537a.p538e.BaseSupportPermissionsHelper
    /* renamed from: c */
    public FragmentManager mo135c() {
        return m140b().getSupportFragmentManager();
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public boolean mo136a(@NonNull String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(m140b(), str);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public Context mo138a() {
        return m140b();
    }
}
