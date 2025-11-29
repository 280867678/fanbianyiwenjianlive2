package cn.jpush.android.p141ad;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import cn.jpush.android.helper.Logger;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* renamed from: cn.jpush.android.ad.i */
/* loaded from: classes.dex */
public class C1333i {

    /* renamed from: a */
    private static final Object f6535a = new Object();

    /* renamed from: b */
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> f6536b = new ConcurrentHashMap<>();

    /* renamed from: cn.jpush.android.ad.i$a */
    /* loaded from: classes.dex */
    private static class C1334a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        private String f6537a;

        C1334a(String str) {
            this.f6537a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(this.f6537a, Locale.ENGLISH);
        }
    }

    /* renamed from: a */
    public static double m18581a(double d, double d2, double d3, double d4) {
        double d5 = d2 * 0.008726646259971648d;
        double d6 = d4 * 0.008726646259971648d;
        return Math.round((Math.asin(Math.sqrt(Math.pow(Math.sin(d5 - d6), 2.0d) + ((Math.cos(d5 * 2.0d) * Math.cos(d6 * 2.0d)) * Math.pow(Math.sin((d - d3) * 0.008726646259971648d), 2.0d)))) * 1.2756274E7d) * 10000.0d) / 10000;
    }

    /* renamed from: a */
    public static int m18580a(Context context, int i) {
        return context == null ? i : (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public static ViewGroup.LayoutParams m18579a(Context context, View view, boolean z, int i, int i2, int i3, int i4) {
        if (context == null || view == null) {
            return null;
        }
        try {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : new ViewGroup.MarginLayoutParams(layoutParams);
            if (z) {
                i = m18580a(context, i);
                i3 = m18580a(context, i3);
                i2 = m18580a(context, i2);
                i4 = m18580a(context, i4);
            }
            marginLayoutParams.setMargins(i, i2, i3, i4);
            view.setLayoutParams(marginLayoutParams);
            return marginLayoutParams;
        } catch (Throwable th) {
            Logger.m18388w("Utils", "[setViewMargin] failed. err: " + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m18575a(Collection<String> collection, String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : collection) {
            sb.append(str2);
            sb.append(str);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static SimpleDateFormat m18576a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f6536b.get(str);
        if (threadLocal == null) {
            synchronized (f6535a) {
                threadLocal = f6536b.get(str);
                if (threadLocal == null) {
                    threadLocal = new C1334a(str);
                    f6536b.put(str, threadLocal);
                }
            }
        }
        return threadLocal.get();
    }

    /* renamed from: a */
    public static ArrayList<String> m18574a(JSONArray jSONArray) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!(jSONArray == null || jSONArray.length() == 0)) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m18578a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static byte[] m18577a(InputStream inputStream) {
        if (inputStream != null) {
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            return bArr;
        }
        throw new IOException("InputStream is null");
    }

    /* renamed from: b */
    public static byte[] m18573b(InputStream inputStream) {
        Throwable th;
        if (inputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            m18578a(byteArrayOutputStream);
                            return byteArray;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    m18578a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new IOException("InputStream is null");
        }
    }
}
