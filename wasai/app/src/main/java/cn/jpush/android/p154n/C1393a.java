package cn.jpush.android.p154n;

import android.content.Context;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1326d;
import cn.jpush.android.p141ad.C1331g;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jpush.android.n.a */
/* loaded from: classes.dex */
class C1393a {

    /* renamed from: a */
    private static final byte[] f6838a = {117, 125, 89, 80, 123, 103, 119, 99, 84};

    /* renamed from: b */
    private static final byte[] f6839b = {65, 119, 108, 100, 126, 89, 68, 55, 107, 121, Byte.MAX_VALUE, 68, 69, 119, 124, 56, 82, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 73, 105, 76, 119, 101, 81};

    /* renamed from: c */
    private static final byte[] f6840c = {78, 124, Byte.MAX_VALUE, 70, 125, 81, 73, 119, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 115, 105, 68};

    /* renamed from: d */
    private static final byte[] f6841d = {123, 115, 101, 96, 82, 112, 101, 119, 99, 73, 99, 117, 97, 102};

    /* renamed from: e */
    private static final byte[] f6842e = {111, 115, 101, 96, 82, 112, 101, 119, 99, 73, 99, 117, 97, 102};

    /* renamed from: f */
    private static final byte[] f6843f = {113, 116, 68, 105, 109, 109, 123, 80, 68};

    /* renamed from: g */
    private static final byte[] f6844g = {67, 118, 109, 100, 114, 85, 116, 118, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 115, 105, 68};

    /* renamed from: h */
    private static final byte[] f6845h = {111, 115, 101, 116, 69, 106, 107, 100, 120, 64, 84, 112, 103, 120};

    /* renamed from: i */
    private static final byte[] f6846i = {111, 115, 101, 124, 65, 123, 109, 122};

    /* renamed from: a */
    public static Object m18287a(Context context) {
        return context.getSystemService(C1326d.m18600b(f6838a));
    }

    /* renamed from: a */
    public static Object m18285a(String str) {
        try {
            return C1331g.m18595a(Class.forName(C1326d.m18600b(f6839b)), C1326d.m18600b(f6840c), new Object[]{"", str}, new Class[]{CharSequence.class, CharSequence.class});
        } catch (Throwable th) {
            Logger.m18388w("CpGuard", "newData e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static void m18286a(Object obj, Object obj2) {
        try {
            C1331g.m18593a(obj, C1326d.m18600b(f6841d), new Class[]{Class.forName(C1326d.m18600b(f6839b))}, new Object[]{obj2});
        } catch (Throwable th) {
            Logger.m18388w("CpGuard", "setData e:" + th);
        }
    }
}
