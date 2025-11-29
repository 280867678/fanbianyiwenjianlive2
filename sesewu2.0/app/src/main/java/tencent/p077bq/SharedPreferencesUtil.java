package tencent.p077bq;

import android.app.Application;
import android.content.SharedPreferences;

/* renamed from: tencent.bq.d */
/* loaded from: classes.dex */
public class SharedPreferencesUtil {

    /* renamed from: d */
    public static SharedPreferencesUtil f6188d;

    /* renamed from: a */
    public SharedPreferences f6189a;

    /* renamed from: b */
    public SharedPreferences.Editor f6190b;

    /* renamed from: c */
    public Application f6191c;

    public SharedPreferencesUtil(Application application) {
        this.f6191c = application;
        SharedPreferences sharedPreferences = application.getSharedPreferences("wswu718", 0);
        this.f6189a = sharedPreferences;
        this.f6190b = sharedPreferences.edit();
    }

    /* renamed from: a */
    public Boolean m9644a(String str, Boolean bool) {
        return Boolean.valueOf(this.f6189a.getBoolean(str, bool.booleanValue()));
    }
}
