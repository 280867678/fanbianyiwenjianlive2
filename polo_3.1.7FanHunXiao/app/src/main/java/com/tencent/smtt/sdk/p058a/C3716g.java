package com.tencent.smtt.sdk.p058a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.a.g */
/* loaded from: classes2.dex */
public class C3716g {

    /* renamed from: a */
    public static C3716g f11101a;

    /* renamed from: b */
    public static C3715f f11102b;

    /* renamed from: a */
    public static synchronized C3716g m11796a() {
        C3716g gVar;
        synchronized (C3716g.class) {
            if (f11101a == null) {
                f11101a = new C3716g();
            }
            gVar = f11101a;
        }
        return gVar;
    }

    /* renamed from: a */
    public static String m11789a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            if (strArr.length > 1) {
                for (int i = 0; i < strArr.length - 1; i++) {
                    sb.append(strArr[i]);
                    sb.append(",");
                }
            }
            sb.append(strArr[strArr.length - 1]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String[] m11790a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(",");
        }
        return null;
    }

    /* renamed from: b */
    private synchronized SharedPreferences m11787b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    /* renamed from: a */
    public List<String> m11794a(Context context, String str) {
        String string = m11787b(context).getString(str, "");
        ArrayList arrayList = new ArrayList();
        String[] split = string.split(";");
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m11795a(Context context) {
        f11102b = C3715f.m11798a(new File(context.getFilesDir(), "prefs.lock"));
    }

    /* renamed from: a */
    public void m11793a(Context context, String str, long j) {
        SharedPreferences.Editor edit = m11787b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    /* renamed from: a */
    public void m11792a(Context context, String str, String str2) {
        List<String> a = m11794a(context, str);
        a.add(str2);
        m11791a(context, str, a);
    }

    /* renamed from: a */
    public void m11791a(Context context, String str, List<String> list) {
        SharedPreferences.Editor edit = m11787b(context).edit();
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                for (int i = 0; i < list.size() - 1; i++) {
                    sb.append(list.get(i));
                    sb.append(";");
                }
            }
            sb.append(list.get(list.size() - 1));
        }
        edit.putString(str, sb.toString());
        edit.apply();
        edit.commit();
    }

    /* renamed from: b */
    public long m11786b(Context context, String str) {
        return m11787b(context).getLong(str, -1L);
    }

    /* renamed from: b */
    public boolean m11788b() {
        return f11102b != null;
    }

    /* renamed from: c */
    public void m11785c() {
        C3715f fVar = f11102b;
        if (fVar != null) {
            fVar.m11797b();
            f11102b = null;
        }
    }
}
