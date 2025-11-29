package p067e.p475x.p476a.p477a.p478j;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: e.x.a.a.j.j */
/* loaded from: classes2.dex */
public final class C6125j {
    /* renamed from: a */
    public static SharedPreferences m764a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: a */
    public static void m763a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = m764a(context, "youdaoSdkCache").edit();
        edit.putString(str, str2);
        edit.commit();
    }
}
