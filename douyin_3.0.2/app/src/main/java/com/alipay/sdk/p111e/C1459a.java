package com.alipay.sdk.p111e;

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

/* renamed from: com.alipay.sdk.e.a */
/* loaded from: classes.dex */
public final class C1459a {

    /* renamed from: a */
    private static final String f9872a = "msp";

    /* renamed from: b */
    private static final String f9873b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    private static final CookieManager f9874c = new CookieManager();

    /* renamed from: com.alipay.sdk.e.a$a */
    /* loaded from: classes.dex */
    public static final class C1460a {

        /* renamed from: a */
        public final String f9875a;

        /* renamed from: b */
        public final byte[] f9876b;

        /* renamed from: c */
        public final Map<String, String> f9877c;

        public C1460a(String str, Map<String, String> map, byte[] bArr) {
            this.f9875a = str;
            this.f9876b = bArr;
            this.f9877c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f9875a, this.f9877c);
        }
    }

    /* renamed from: com.alipay.sdk.e.a$b */
    /* loaded from: classes.dex */
    public static final class C1461b {

        /* renamed from: a */
        public final Map<String, List<String>> f9878a;

        /* renamed from: b */
        public final String f9879b;

        /* renamed from: c */
        public final byte[] f9880c;

        public C1461b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f9878a = map;
            this.f9879b = str;
            this.f9880c = bArr;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:63:0x019a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static com.alipay.sdk.p111e.C1459a.C1461b m28824a(android.content.Context r12, com.alipay.sdk.p111e.C1459a.C1460a r13) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p111e.C1459a.m28824a(android.content.Context, com.alipay.sdk.e.a$a):com.alipay.sdk.e.a$b");
    }

    /* renamed from: a */
    private static Proxy m28825a(Context context) {
        String c = m28821c(context);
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
    private static NetworkInfo m28822b(Context context) {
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
    private static String m28821c(Context context) {
        try {
            NetworkInfo b = m28822b(context);
            return (b == null || !b.isAvailable()) ? "none" : b.getType() == 1 ? "wifi" : b.getExtraInfo().toLowerCase();
        } catch (Exception unused) {
            return "none";
        }
    }

    /* renamed from: a */
    private static byte[] m28823a(InputStream inputStream) throws IOException {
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
