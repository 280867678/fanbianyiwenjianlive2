package com.tencent.smtt.sdk.p128a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.util.C1047i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.a.g */
/* loaded from: classes12.dex */
public class C8548g {

    /* renamed from: a */
    private static C8548g f3698a;

    /* renamed from: b */
    private static C8547f f3699b;

    private C8548g() {
    }

    /* renamed from: a */
    public static synchronized C8548g m983a() {
        C8548g gVar;
        synchronized (C8548g.class) {
            if (f3698a == null) {
                f3698a = new C8548g();
            }
            gVar = f3698a;
        }
        return gVar;
    }

    /* renamed from: a */
    public static String m976a(String[] strArr) {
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
    public static String[] m977a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(",");
        }
        return null;
    }

    /* renamed from: b */
    private synchronized SharedPreferences m974b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    /* renamed from: a */
    public List<String> m981a(Context context, String str) {
        String string = m974b(context).getString(str, "");
        ArrayList arrayList = new ArrayList();
        String[] split = string.split(C1047i.f649b);
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m982a(Context context) {
        f3699b = C8547f.m985a(new File(context.getFilesDir(), "prefs.lock"));
    }

    /* renamed from: a */
    public void m980a(Context context, String str, long j) {
        SharedPreferences.Editor edit = m974b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    /* renamed from: a */
    public void m979a(Context context, String str, String str2) {
        List<String> a = m981a(context, str);
        a.add(str2);
        m978a(context, str, a);
    }

    /* renamed from: a */
    public void m978a(Context context, String str, List<String> list) {
        SharedPreferences.Editor edit = m974b(context).edit();
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                for (int i = 0; i < list.size() - 1; i++) {
                    sb.append(list.get(i));
                    sb.append(C1047i.f649b);
                }
            }
            sb.append(list.get(list.size() - 1));
        }
        edit.putString(str, sb.toString());
        edit.apply();
        edit.commit();
    }

    /* renamed from: b */
    public long m973b(Context context, String str) {
        return m974b(context).getLong(str, -1L);
    }

    /* renamed from: b */
    public boolean m975b() {
        return f3699b != null;
    }

    /* renamed from: c */
    public void m972c() {
        C8547f fVar = f3699b;
        if (fVar != null) {
            fVar.m984b();
            f3699b = null;
        }
    }
}
