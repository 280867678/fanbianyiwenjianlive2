package com.tencent.smtt.sdk.p106a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.a.g */
public class C4653g {

    /* renamed from: a */
    private static C4653g f2446a;

    /* renamed from: b */
    private static C4652f f2447b;

    private C4653g() {
    }

    /* renamed from: a */
    public static synchronized C4653g m2509a() {
        C4653g gVar;
        synchronized (C4653g.class) {
            if (f2446a == null) {
                f2446a = new C4653g();
            }
            gVar = f2446a;
        }
        return gVar;
    }

    /* renamed from: a */
    public static String m2510a(String[] strArr) {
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
    public static String[] m2511a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(",");
        }
        return null;
    }

    /* renamed from: b */
    private synchronized SharedPreferences m2512b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    /* renamed from: a */
    public List<String> mo52289a(Context context, String str) {
        String string = m2512b(context).getString(str, "");
        ArrayList arrayList = new ArrayList();
        String[] split = string.split(";");
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void mo52290a(Context context) {
        f2447b = C4652f.m2506a(new File(context.getFilesDir(), "prefs.lock"));
    }

    /* renamed from: a */
    public void mo52291a(Context context, String str, long j) {
        SharedPreferences.Editor edit = m2512b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    /* renamed from: a */
    public void mo52292a(Context context, String str, String str2) {
        List<String> a = mo52289a(context, str);
        a.add(str2);
        mo52293a(context, str, a);
    }

    /* renamed from: a */
    public void mo52293a(Context context, String str, List<String> list) {
        SharedPreferences.Editor edit = m2512b(context).edit();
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
    public long mo52294b(Context context, String str) {
        return m2512b(context).getLong(str, -1);
    }

    /* renamed from: b */
    public boolean mo52295b() {
        return f2447b != null;
    }

    /* renamed from: c */
    public void mo52296c() {
        C4652f fVar = f2447b;
        if (fVar != null) {
            fVar.mo52288b();
            f2447b = null;
        }
    }
}
