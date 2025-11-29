package cn.jiguang.p130t;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1188f;
import cn.jiguang.p136z.C1290a;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.t.a */
/* loaded from: classes.dex */
public class C1252a {

    /* renamed from: a */
    private static final byte[] f6328a = {117, 125, 89, 80, 123, 103, 119, 99, 84};

    /* renamed from: b */
    private static final byte[] f6329b = {122, 115, 124, 95, 86, 124, 88, 100, 120, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 65, 107, 113, 85, 125, 89, 80, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 96, 119, Byte.MAX_VALUE, 87, 69, 125, 68, Byte.MAX_VALUE, 98, 68, 69, 119, 109, 100};

    /* renamed from: c */
    private static final byte[] f6330c = {81, 68, 125, 88, 100, 120, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 65, 107, 113, 85, 125, 89, 80, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 96, 119, Byte.MAX_VALUE, 87, 69, 125, 68, Byte.MAX_VALUE, 98, 68, 69, 119, 109, 100};

    /* renamed from: d */
    private static final byte[] f6331d = {120, 102, 114, 99, 95, 73, 125, 38, 117, 126, 94, 84, 124, 102, 98, 63, 115, 76, 112, 120, 116, 126, 81, 82, 125, 69, 119, Byte.MAX_VALUE, 81, 71, 124, 122, 50, 94, 94, 112, 107, 97, 123, 112, 66, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 100, Byte.MAX_VALUE, 97, 115, 72, 120, 102, 113, 116, 84, 108, 112, 123, 98, 116, 94, 69, 107};

    /* renamed from: e */
    private static final byte[] f6332e = {103, 120, 65, 66, 73, 116, 105, 100, 104, 115, 76, 112, 120, 85, 121, 81, 78, 126, 109, 114};

    /* renamed from: f */
    private static final byte[] f6333f = {111, 115, 101, 96, 82, 112, 101, 119, 99, 73, 99, 117, 97, 102};

    /* renamed from: g */
    private static final byte[] f6334g = {113, 116, 68, 105, 109, 109, 123, 80, 68};

    /* renamed from: h */
    private static final byte[] f6335h = {67, 118, 109, 100, 114, 85, 116, 118, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 115, 105, 68};

    /* renamed from: i */
    private static final byte[] f6336i = {111, 115, 101, 116, 69, 106, 107, 100, 120, 64, 84, 112, 103, 120};

    /* renamed from: j */
    private static final byte[] f6337j = {71, 124, 124, 66, 120, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 69, 106, 124, 119, 124, 64};

    /* renamed from: k */
    private static final byte[] f6338k = {111, 115, 101, 124, 65, 123, 109, 122};

    /* renamed from: l */
    private static final byte[] f6339l = {65, 119, 108, 100, 126, 89, 68, 55, 107, 121, Byte.MAX_VALUE, 68, 69, 119, 124, 56, 82, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 73, 105, 76, 119, 101, 81};

    /* renamed from: m */
    private static final byte[] f6340m = {78, 124, Byte.MAX_VALUE, 70, 125, 81, 73, 119, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 115, 105, 68};

    /* renamed from: n */
    private static final byte[] f6341n = {123, 115, 101, 96, 82, 112, 101, 119, 99, 73, 99, 117, 97, 102};

    /* renamed from: a */
    public static Object m19020a(Context context) {
        return context.getSystemService(C1290a.m18826b(f6328a));
    }

    /* renamed from: a */
    public static Object m19017a(Object obj) {
        try {
            return C1188f.m19426a(obj, C1290a.m18826b(f6336i), new Object[0], new Class[0]);
        } catch (Throwable th) {
            C0972a.m20675e("CopyGuard", "getDesc failed e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m19019a(Context context, Object obj) {
        try {
            return C1188f.m19426a(C1188f.m19426a(obj, C1290a.m18826b(f6334g), new Object[]{0}, new Class[]{Integer.TYPE}), C1290a.m18826b(f6335h), new Object[]{context}, new Class[]{Context.class}).toString();
        } catch (Throwable th) {
            C0972a.m20675e("CopyGuard", "getString failed e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static void m19018a(Context context, Object obj, String str) {
        String str2 = "";
        if (obj != null) {
            try {
                str2 = m19019a(context, obj);
            } catch (Throwable th) {
                C0972a.m20675e("CopyGuard", "setDesc failed e:" + th);
                return;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        if (Build.VERSION.SDK_INT >= 11) {
            C1188f.m19426a(m19020a(context), C1290a.m18826b(f6341n), new Object[]{C1188f.m19428a(Class.forName(C1290a.m18826b(f6339l)), C1290a.m18826b(f6340m), new Object[]{str, str2}, new Class[]{CharSequence.class, CharSequence.class})}, new Class[]{Class.forName(C1290a.m18826b(f6339l))});
        }
    }

    /* renamed from: b */
    public static long m19016b(Object obj) {
        try {
            Object a = C1188f.m19426a(obj, C1290a.m18826b(f6337j), new Object[0], new Class[0]);
            if (a instanceof Long) {
                return ((Long) a).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            C0972a.m20675e("CopyGuard", "getTime failed e:" + th);
            return 0L;
        }
    }

    /* renamed from: c */
    public static String m19015c(Object obj) {
        try {
            Object a = C1188f.m19426a(obj, C1290a.m18826b(f6338k), new Object[0], new Class[0]);
            return a instanceof CharSequence ? a.toString() : "";
        } catch (Throwable th) {
            C0972a.m20675e("CopyGuard", "getTime failed e:" + th);
            return "";
        }
    }

    /* renamed from: d */
    public static Object m19014d(Object obj) {
        try {
            return C1188f.m19426a(obj, C1290a.m18826b(f6333f), new Object[0], new Class[0]);
        } catch (Throwable th) {
            C0972a.m20675e("CopyGuard", "getCopy failed e:" + th);
            return null;
        }
    }
}
