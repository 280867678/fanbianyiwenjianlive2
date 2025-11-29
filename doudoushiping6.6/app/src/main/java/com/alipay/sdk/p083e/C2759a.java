package com.alipay.sdk.p083e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import io.reactivex.annotations.AbstractC17760g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieManager;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Map;

/* renamed from: com.alipay.sdk.e.a */
/* loaded from: classes2.dex */
public final class C2759a {

    /* renamed from: a */
    private static final String f5628a = "msp";

    /* renamed from: b */
    private static final String f5629b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    private static final CookieManager f5630c = new CookieManager();

    /* renamed from: com.alipay.sdk.e.a$a */
    /* loaded from: classes2.dex */
    public static final class C2760a {

        /* renamed from: a */
        public final String f5631a;

        /* renamed from: b */
        public final byte[] f5632b;

        /* renamed from: c */
        public final Map<String, String> f5633c;

        public C2760a(String str, Map<String, String> map, byte[] bArr) {
            this.f5631a = str;
            this.f5632b = bArr;
            this.f5633c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f5631a, this.f5633c);
        }
    }

    /* renamed from: com.alipay.sdk.e.a$b */
    /* loaded from: classes2.dex */
    public static final class C2761b {

        /* renamed from: a */
        public final Map<String, List<String>> f5634a;

        /* renamed from: b */
        public final String f5635b;

        /* renamed from: c */
        public final byte[] f5636c;

        public C2761b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f5634a = map;
            this.f5635b = str;
            this.f5636c = bArr;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:64:0x0192
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static com.alipay.sdk.p083e.C2759a.C2761b m66716a(android.content.Context r12, com.alipay.sdk.p083e.C2759a.C2760a r13) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p083e.C2759a.m66716a(android.content.Context, com.alipay.sdk.e.a$a):com.alipay.sdk.e.a$b");
    }

    /* renamed from: a */
    private static Proxy m66717a(Context context) {
        String c = m66713c(context);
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
    private static NetworkInfo m66714b(Context context) {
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
    private static String m66713c(Context context) {
        try {
            NetworkInfo b = m66714b(context);
            if (b != null && b.isAvailable()) {
                return b.getType() == 1 ? AopConstants.WIFI : b.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return AbstractC17760g.f56392a;
    }

    /* renamed from: a */
    private static byte[] m66715a(InputStream inputStream) throws IOException {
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
