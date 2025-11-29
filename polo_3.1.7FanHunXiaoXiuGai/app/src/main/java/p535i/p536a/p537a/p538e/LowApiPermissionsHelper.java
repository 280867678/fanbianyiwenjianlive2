package p535i.p536a.p537a.p538e;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.p001v4.app.Fragment;

/* renamed from: i.a.a.e.d */
/* loaded from: classes2.dex */
public class LowApiPermissionsHelper<T> extends PermissionHelper<T> {
    public LowApiPermissionsHelper(@NonNull T t) {
        super(t);
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public void mo137a(int i, @NonNull String... strArr) {
        throw new IllegalStateException("Should never be requesting permissions on API < 23!");
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public boolean mo136a(@NonNull String str) {
        return false;
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: b */
    public void mo139b(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        throw new IllegalStateException("Should never be requesting permissions on API < 23!");
    }

    @Override // p535i.p536a.p537a.p538e.PermissionHelper
    /* renamed from: a */
    public Context mo138a() {
        if (m140b() instanceof Activity) {
            return (Context) m140b();
        }
        if (m140b() instanceof Fragment) {
            return ((Fragment) m140b()).getContext();
        }
        throw new IllegalStateException("Unknown host: " + m140b());
    }
}
