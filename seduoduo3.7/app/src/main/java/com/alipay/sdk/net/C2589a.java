package com.alipay.sdk.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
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
public final class C2589a {

    /* renamed from: a */
    public static final CookieManager f8879a = new CookieManager();

    /* renamed from: com.alipay.sdk.net.a$a */
    /* loaded from: classes.dex */
    public static final class C2590a {

        /* renamed from: a */
        public final String f8880a;

        /* renamed from: b */
        public final byte[] f8881b;

        /* renamed from: c */
        public final Map<String, String> f8882c;

        public C2590a(String str, Map<String, String> map, byte[] bArr) {
            this.f8880a = str;
            this.f8881b = bArr;
            this.f8882c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f8880a, this.f8882c);
        }
    }

    /* renamed from: com.alipay.sdk.net.a$b */
    /* loaded from: classes.dex */
    public static final class C2591b {

        /* renamed from: a */
        public final Map<String, List<String>> f8883a;

        /* renamed from: b */
        public final String f8884b;

        /* renamed from: c */
        public final byte[] f8885c;

        public C2591b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f8883a = map;
            this.f8884b = str;
            this.f8885c = bArr;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:64:0x0192
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static com.alipay.sdk.net.C2589a.C2591b m35566a(android.content.Context r12, com.alipay.sdk.net.C2589a.C2590a r13) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.net.C2589a.m35566a(android.content.Context, com.alipay.sdk.net.a$a):com.alipay.sdk.net.a$b");
    }

    /* renamed from: b */
    public static NetworkInfo m35564b(Context context) {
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
    public static String m35563c(Context context) {
        try {
            NetworkInfo b = m35564b(context);
            if (b != null && b.isAvailable()) {
                return b.getType() == 1 ? "wifi" : b.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return "none";
    }

    /* renamed from: a */
    public static Proxy m35567a(Context context) {
        String c = m35563c(context);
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

    /* renamed from: a */
    public static byte[] m35565a(InputStream inputStream) throws IOException {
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
