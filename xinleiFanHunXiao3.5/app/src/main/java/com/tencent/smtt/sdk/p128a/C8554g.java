package com.tencent.smtt.sdk.p128a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.util.C1047i;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.a.g */
/* loaded from: classes9.dex */
public class C8554g {

    /* renamed from: a */
    private static C8554g f3696a;

    /* renamed from: b */
    private static C8553f f3697b;

    private C8554g() {
    }

    /* renamed from: a */
    public static synchronized C8554g m856a() {
        C8554g gVar;
        synchronized (C8554g.class) {
            if (f3696a == null) {
                f3696a = new C8554g();
            }
            gVar = f3696a;
        }
        return gVar;
    }

    /* renamed from: a */
    public static String m849a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            if (strArr.length > 1) {
                for (int i = 0; i < strArr.length - 1; i++) {
                    sb.append(strArr[i]);
                    sb.append(CommonUtils.COMMA_STR);
                }
            }
            sb.append(strArr[strArr.length - 1]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String[] m850a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(CommonUtils.COMMA_STR);
        }
        return null;
    }

    /* renamed from: b */
    private synchronized SharedPreferences m847b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    /* renamed from: a */
    public List<String> m854a(Context context, String str) {
        String string = m847b(context).getString(str, "");
        ArrayList arrayList = new ArrayList();
        String[] split = string.split(C1047i.f649b);
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m855a(Context context) {
        f3697b = C8553f.m858a(new File(context.getFilesDir(), "prefs.lock"));
    }

    /* renamed from: a */
    public void m853a(Context context, String str, long j) {
        SharedPreferences.Editor edit = m847b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    /* renamed from: a */
    public void m852a(Context context, String str, String str2) {
        List<String> a = m854a(context, str);
        a.add(str2);
        m851a(context, str, a);
    }

    /* renamed from: a */
    public void m851a(Context context, String str, List<String> list) {
        SharedPreferences.Editor edit = m847b(context).edit();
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
    public long m846b(Context context, String str) {
        return m847b(context).getLong(str, -1L);
    }

    /* renamed from: b */
    public boolean m848b() {
        return f3697b != null;
    }

    /* renamed from: c */
    public void m845c() {
        C8553f fVar = f3697b;
        if (fVar != null) {
            fVar.m857b();
            f3697b = null;
        }
    }
}
