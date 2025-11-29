package p535i.p536a.p537a.p538e;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.p001v4.app.Fragment;
import android.support.p004v7.app.AppCompatActivity;

/* renamed from: i.a.a.e.e */
/* loaded from: classes2.dex */
public abstract class PermissionHelper<T> {

    /* renamed from: a */
    public T f21114a;

    public PermissionHelper(@NonNull T t) {
        this.f21114a = t;
    }

    @NonNull
    /* renamed from: a */
    public static PermissionHelper<? extends Activity> m144a(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return new LowApiPermissionsHelper(activity);
        }
        if (activity instanceof AppCompatActivity) {
            return new AppCompatActivityPermissionsHelper((AppCompatActivity) activity);
        }
        return new ActivityPermissionHelper(activity);
    }

    /* renamed from: a */
    public abstract Context mo138a();

    /* renamed from: a */
    public abstract void mo137a(int i, @NonNull String... strArr);

    /* renamed from: a */
    public abstract boolean mo136a(@NonNull String str);

    @NonNull
    /* renamed from: b */
    public T m140b() {
        return this.f21114a;
    }

    /* renamed from: b */
    public abstract void mo139b(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr);

    @NonNull
    /* renamed from: a */
    public static PermissionHelper<Fragment> m143a(Fragment fragment) {
        if (Build.VERSION.SDK_INT < 23) {
            return new LowApiPermissionsHelper(fragment);
        }
        return new SupportFragmentPermissionHelper(fragment);
    }

    /* renamed from: a */
    public final boolean m141a(@NonNull String... strArr) {
        for (String str : strArr) {
            if (mo136a(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m142a(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String... strArr) {
        if (m141a(strArr)) {
            mo139b(str, str2, str3, i, i2, strArr);
        } else {
            mo137a(i2, strArr);
        }
    }
}
