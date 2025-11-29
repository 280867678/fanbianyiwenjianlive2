package i.a.a.e;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.StyleRes;
import android.support.v4.app.Fragment;
import android.support.v7.app.AppCompatActivity;

/* compiled from: PermissionHelper.java */
/* loaded from: classes2.dex */
public abstract class e<T> {

    /* renamed from: a  reason: collision with root package name */
    public T f14814a;

    public e(@NonNull T t) {
        this.f14814a = t;
    }

    @NonNull
    public static e<? extends Activity> a(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return new d(activity);
        }
        if (activity instanceof AppCompatActivity) {
            return new b((AppCompatActivity) activity);
        }
        return new a(activity);
    }

    public abstract Context a();

    public abstract void a(int i2, @NonNull String... strArr);

    public abstract boolean a(@NonNull String str);

    @NonNull
    public T b() {
        return this.f14814a;
    }

    public abstract void b(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i2, int i3, @NonNull String... strArr);

    @NonNull
    public static e<Fragment> a(Fragment fragment) {
        if (Build.VERSION.SDK_INT < 23) {
            return new d(fragment);
        }
        return new f(fragment);
    }

    public final boolean a(@NonNull String... strArr) {
        for (String str : strArr) {
            if (a(str)) {
                return true;
            }
        }
        return false;
    }

    public void a(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i2, int i3, @NonNull String... strArr) {
        if (a(strArr)) {
            b(str, str2, str3, i2, i3, strArr);
        } else {
            a(i3, strArr);
        }
    }
}
