package com.alipay.sdk.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.slzhibo.library.analytics.AopConstants;
import io.reactivex.annotations.SchedulerSupport;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieManager;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Map;

/* renamed from: com.alipay.sdk.net.a */
/* loaded from: classes.dex */
public final class C1015a {

    /* renamed from: a */
    private static final String f518a = "msp";

    /* renamed from: b */
    private static final String f519b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    private static final CookieManager f520c = new CookieManager();

    /* renamed from: com.alipay.sdk.net.a$a */
    /* loaded from: classes.dex */
    public static final class C1016a {

        /* renamed from: a */
        public final String f521a;

        /* renamed from: b */
        public final byte[] f522b;

        /* renamed from: c */
        public final Map<String, String> f523c;

        public C1016a(String str, Map<String, String> map, byte[] bArr) {
            this.f521a = str;
            this.f522b = bArr;
            this.f523c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f521a, this.f523c);
        }
    }

    /* renamed from: com.alipay.sdk.net.a$b */
    /* loaded from: classes.dex */
    public static final class C1017b {

        /* renamed from: a */
        public final Map<String, List<String>> f524a;

        /* renamed from: b */
        public final String f525b;

        /* renamed from: c */
        public final byte[] f526c;

        public C1017b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f524a = map;
            this.f525b = str;
            this.f526c = bArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.alipay.sdk.net.C1015a.C1017b m2276a(android.content.Context r12, com.alipay.sdk.net.C1015a.C1016a r13) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.net.C1015a.m2276a(android.content.Context, com.alipay.sdk.net.a$a):com.alipay.sdk.net.a$b");
    }

    /* renamed from: a */
    private static Proxy m2277a(Context context) {
        String c = m2273c(context);
        if (c != null && !c.contains("wap")) {
            return null;
        }
        try {
            String property = System.getProperty("https.proxyHost");
            String property2 = System.getProperty("https.proxyPort");
            if (!TextUtils.isEmpty(property)) {
                return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, Integer.parseInt(property2)));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static NetworkInfo m2274b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static String m2273c(Context context) {
        try {
            NetworkInfo b = m2274b(context);
            if (b != null && b.isAvailable()) {
                return b.getType() == 1 ? AopConstants.WIFI : b.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return SchedulerSupport.NONE;
    }

    /* renamed from: a */
    private static byte[] m2275a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, bArr.length);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
