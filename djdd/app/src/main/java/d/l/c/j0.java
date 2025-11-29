package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class j0 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile j0 f10382b;

    /* renamed from: a  reason: collision with root package name */
    private Context f10383a;

    private j0(Context context) {
        this.f10383a = context;
    }

    public static j0 a(Context context) {
        if (f10382b == null) {
            synchronized (j0.class) {
                if (f10382b == null) {
                    f10382b = new j0(context);
                }
            }
        }
        return f10382b;
    }

    public synchronized long a(String str, String str2, long j2) {
        try {
        } catch (Throwable unused) {
            return j2;
        }
        return this.f10383a.getSharedPreferences(str, 4).getLong(str2, j2);
    }

    public synchronized String a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f10383a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m5748a(String str, String str2, long j2) {
        SharedPreferences.Editor edit = this.f10383a.getSharedPreferences(str, 4).edit();
        edit.putLong(str2, j2);
        edit.commit();
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m5749a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.f10383a.getSharedPreferences(str, 4).edit();
        edit.putString(str2, str3);
        edit.commit();
    }
}
