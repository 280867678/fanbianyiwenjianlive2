package com.tencent.smtt.sdk.p393a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.a.g */
/* loaded from: classes3.dex */
public class C13192g {

    /* renamed from: a */
    private static C13192g f46153a;

    /* renamed from: b */
    private static C13191f f46154b;

    private C13192g() {
    }

    /* renamed from: a */
    public static synchronized C13192g m27057a() {
        C13192g gVar;
        synchronized (C13192g.class) {
            if (f46153a == null) {
                f46153a = new C13192g();
            }
            gVar = f46153a;
        }
        return gVar;
    }

    /* renamed from: a */
    public static String m27050a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            if (strArr.length > 1) {
                for (int i = 0; i < strArr.length - 1; i++) {
                    sb.append(strArr[i]);
                    sb.append(C16737c.f52602r);
                }
            }
            sb.append(strArr[strArr.length - 1]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String[] m27051a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(C16737c.f52602r);
        }
        return null;
    }

    /* renamed from: b */
    private synchronized SharedPreferences m27048b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    /* renamed from: a */
    public List<String> m27055a(Context context, String str) {
        String string = m27048b(context).getString(str, "");
        ArrayList arrayList = new ArrayList();
        String[] split = string.split(C2794j.f5764b);
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m27056a(Context context) {
        f46154b = C13191f.m27059a(new File(context.getFilesDir(), "prefs.lock"));
    }

    /* renamed from: a */
    public void m27054a(Context context, String str, long j) {
        SharedPreferences.Editor edit = m27048b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    /* renamed from: a */
    public void m27053a(Context context, String str, String str2) {
        List<String> a = m27055a(context, str);
        a.add(str2);
        m27052a(context, str, a);
    }

    /* renamed from: a */
    public void m27052a(Context context, String str, List<String> list) {
        SharedPreferences.Editor edit = m27048b(context).edit();
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            if (list.size() > 1) {
                for (int i = 0; i < list.size() - 1; i++) {
                    sb.append(list.get(i));
                    sb.append(C2794j.f5764b);
                }
            }
            sb.append(list.get(list.size() - 1));
        }
        edit.putString(str, sb.toString());
        edit.apply();
        edit.commit();
    }

    /* renamed from: b */
    public long m27047b(Context context, String str) {
        return m27048b(context).getLong(str, -1L);
    }

    /* renamed from: b */
    public boolean m27049b() {
        return f46154b != null;
    }

    /* renamed from: c */
    public void m27046c() {
        C13191f fVar = f46154b;
        if (fVar != null) {
            fVar.m27058b();
            f46154b = null;
        }
    }
}
