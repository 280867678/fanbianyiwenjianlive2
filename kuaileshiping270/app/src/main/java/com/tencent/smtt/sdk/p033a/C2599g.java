package com.tencent.smtt.sdk.p033a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.a.g */
/* loaded from: classes4.dex */
public class C2599g {

    /* renamed from: a */
    public static C2599g f1666a;

    /* renamed from: b */
    public static C2598f f1667b;

    /* renamed from: a */
    public static synchronized C2599g m692a() {
        C2599g gVar;
        synchronized (C2599g.class) {
            if (f1666a == null) {
                f1666a = new C2599g();
            }
            gVar = f1666a;
        }
        return gVar;
    }

    /* renamed from: a */
    public static String m685a(String[] strArr) {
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
    public static String[] m686a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(",");
        }
        return null;
    }

    /* renamed from: b */
    private synchronized SharedPreferences m683b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    /* renamed from: a */
    public List<String> m690a(Context context, String str) {
        String string = m683b(context).getString(str, "");
        ArrayList arrayList = new ArrayList();
        String[] split = string.split(";");
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m691a(Context context) {
        f1667b = C2598f.m694a(new File(context.getFilesDir(), "prefs.lock"));
    }

    /* renamed from: a */
    public void m689a(Context context, String str, long j) {
        SharedPreferences.Editor edit = m683b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    /* renamed from: a */
    public void m688a(Context context, String str, String str2) {
        List<String> a = m690a(context, str);
        a.add(str2);
        m687a(context, str, a);
    }

    /* renamed from: a */
    public void m687a(Context context, String str, List<String> list) {
        SharedPreferences.Editor edit = m683b(context).edit();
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
    public long m682b(Context context, String str) {
        return m683b(context).getLong(str, -1L);
    }

    /* renamed from: b */
    public boolean m684b() {
        return f1667b != null;
    }

    /* renamed from: c */
    public void m681c() {
        C2598f fVar = f1667b;
        if (fVar != null) {
            fVar.m693b();
            f1667b = null;
        }
    }
}
