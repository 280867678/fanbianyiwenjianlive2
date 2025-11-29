package com.tencent.smtt.sdk.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.alipay.sdk.util.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class g {
    private static g a;
    private static f b;

    private g() {
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (a == null) {
                a = new g();
            }
            gVar = a;
        }
        return gVar;
    }

    public static String a(String[] strArr) {
        StringBuilder stringBuilder = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            if (strArr.length > 1) {
                for (int i = 0; i < strArr.length - 1; i++) {
                    stringBuilder.append(strArr[i]);
                    stringBuilder.append(",");
                }
            }
            stringBuilder.append(strArr[strArr.length - 1]);
        }
        return stringBuilder.toString();
    }

    public static String[] a(String str) {
        return !TextUtils.isEmpty(str) ? str.split(",") : null;
    }

    private synchronized SharedPreferences b(Context context) {
        return context.getSharedPreferences("tbs_emergence", 4);
    }

    public List<String> a(Context context, String str) {
        String string = b(context).getString(str, "");
        List<String> arrayList = new ArrayList();
        String[] split = string.split(i.b);
        if (split.length > 0) {
            arrayList.addAll(Arrays.asList(split));
        }
        return arrayList;
    }

    public void a(Context context) {
        b = f.a(new File(context.getFilesDir(), "prefs.lock"));
    }

    public void a(Context context, String str, long j) {
        Editor edit = b(context).edit();
        edit.putLong(str, j);
        edit.apply();
        edit.commit();
    }

    public void a(Context context, String str, String str2) {
        List a = a(context, str);
        a.add(str2);
        a(context, str, a);
    }

    public void a(Context context, String str, List<String> list) {
        Editor edit = b(context).edit();
        StringBuilder stringBuilder = new StringBuilder();
        if (!(list == null || list.isEmpty())) {
            if (list.size() > 1) {
                for (int i = 0; i < list.size() - 1; i++) {
                    stringBuilder.append((String) list.get(i));
                    stringBuilder.append(i.b);
                }
            }
            stringBuilder.append((String) list.get(list.size() - 1));
        }
        edit.putString(str, stringBuilder.toString());
        edit.apply();
        edit.commit();
    }

    public long b(Context context, String str) {
        return b(context).getLong(str, -1);
    }

    public boolean b() {
        return b != null;
    }

    public void c() {
        f fVar = b;
        if (fVar != null) {
            fVar.b();
            b = null;
        }
    }
}
