package com.alipay.sdk.p118e;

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
public final class C1671a {

    /* renamed from: a */
    private static final String f11402a = "msp";

    /* renamed from: b */
    private static final String f11403b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    private static final CookieManager f11404c = new CookieManager();

    /* renamed from: com.alipay.sdk.e.a$a */
    /* loaded from: classes.dex */
    public static final class C1672a {

        /* renamed from: a */
        public final String f11405a;

        /* renamed from: b */
        public final byte[] f11406b;

        /* renamed from: c */
        public final Map<String, String> f11407c;

        public C1672a(String str, Map<String, String> map, byte[] bArr) {
            this.f11405a = str;
            this.f11406b = bArr;
            this.f11407c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f11405a, this.f11407c);
        }
    }

    /* renamed from: com.alipay.sdk.e.a$b */
    /* loaded from: classes.dex */
    public static final class C1673b {

        /* renamed from: a */
        public final Map<String, List<String>> f11408a;

        /* renamed from: b */
        public final String f11409b;

        /* renamed from: c */
        public final byte[] f11410c;

        public C1673b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f11408a = map;
            this.f11409b = str;
            this.f11410c = bArr;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:63:0x019a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static com.alipay.sdk.p118e.C1671a.C1673b m32668a(android.content.Context r12, com.alipay.sdk.p118e.C1671a.C1672a r13) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p118e.C1671a.m32668a(android.content.Context, com.alipay.sdk.e.a$a):com.alipay.sdk.e.a$b");
    }

    /* renamed from: a */
    private static Proxy m32669a(Context context) {
        String c = m32665c(context);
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
    private static NetworkInfo m32666b(Context context) {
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
    private static String m32665c(Context context) {
        try {
            NetworkInfo b = m32666b(context);
            return (b == null || !b.isAvailable()) ? "none" : b.getType() == 1 ? "wifi" : b.getExtraInfo().toLowerCase();
        } catch (Exception unused) {
            return "none";
        }
    }

    /* renamed from: a */
    private static byte[] m32667a(InputStream inputStream) throws IOException {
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
