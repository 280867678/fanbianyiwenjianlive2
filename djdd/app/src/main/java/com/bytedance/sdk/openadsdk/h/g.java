package com.bytedance.sdk.openadsdk.h;

import android.util.Log;
import com.bytedance.sdk.openadsdk.h.b;
import com.bytedance.sdk.openadsdk.h.c.d;
import com.bytedance.sdk.openadsdk.h.h;
import com.bytedance.sdk.openadsdk.h.i;
import com.bytedance.sdk.openadsdk.h.l;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProxyTask.java */
/* loaded from: classes.dex */
public class g extends com.bytedance.sdk.openadsdk.h.a {
    private final Socket m;
    private final c n;
    private final ExecutorService o;
    private volatile com.bytedance.sdk.openadsdk.h.b q;
    private volatile boolean r = true;
    private final d p = d.c();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProxyTask.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final OutputStream f3304a;

        /* renamed from: b  reason: collision with root package name */
        private int f3305b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3306c;

        b(OutputStream outputStream, int i2) {
            this.f3304a = outputStream;
            this.f3305b = i2;
        }

        /* renamed from: ٌٌٌٍٍٍٍَُُُِّْٕٟٕٕٜٜٕٖٖٖٜٜٝ٘ٗٛٗ٘ٞٔٞٗٞٗٓٙ  reason: not valid java name and contains not printable characters */
        private static String m2239(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59803));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57738));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44843));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌَََُُِْْٕٟٜٟٜٟٕ٘ٛٚٛٔٔٝٛٗٚٓٙ٘ٓٓٙٝٙٓٝ  reason: not valid java name and contains not printable characters */
        private static int m2240(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1135889031;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        boolean a() {
            return this.f3306c;
        }

        void b(byte[] bArr, int i2, int i3) throws d {
            try {
                this.f3304a.write(bArr, i2, i3);
                this.f3305b += i3;
            } catch (IOException e2) {
                throw new d(e2);
            }
        }

        void a(byte[] bArr, int i2, int i3) throws d {
            if (!this.f3306c) {
                try {
                    this.f3304a.write(bArr, i2, i3);
                    this.f3306c = true;
                } catch (IOException e2) {
                    throw new d(e2);
                }
            }
        }

        int b() {
            return this.f3305b;
        }
    }

    /* compiled from: ProxyTask.java */
    /* loaded from: classes.dex */
    public interface c {
        /* renamed from: ًًٌٌٌٍََُِّْٟٕٟٖٟٜٕٖٓٙٓٗٝٓٝٙٝٔٙٝٞٙٚٝٗٛ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m2243(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1588188022);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٌٌٍَِّّّّّْْْٜٕٖٕٟٜٜٕٕٚٚٝٞٙ٘ٙٚٓٙٚٛٝ  reason: not valid java name and contains not printable characters */
        private static String m2244(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 63646));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55397));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10383));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(g gVar);

        void b(g gVar);
    }

    g(a aVar) {
        super(aVar.f3297a, aVar.f3298b);
        this.o = aVar.f3299c;
        this.m = aVar.f3300d;
        this.n = aVar.f3301e;
    }

    private void a(boolean z, int i2, int i3, int i4, int i5) {
    }

    private void b(b bVar, l.a aVar) throws IOException, d, d.c.b.a.f.a {
        byte[] a2 = a(this.f3151b.a(this.f3157h, this.f3158i.f3319c.f3320a), bVar, aVar);
        if (a2 != null) {
            bVar.a(a2, 0, a2.length);
        }
    }

    private void c(b bVar, l.a aVar) throws h.a, d, IOException, com.bytedance.sdk.openadsdk.h.c.a, com.bytedance.sdk.openadsdk.h.c.b, d.c.b.a.f.a {
        if (this.r) {
            File c2 = this.f3150a.c(this.f3157h);
            long length = c2.length();
            com.bytedance.sdk.openadsdk.h.b.a a2 = this.f3151b.a(this.f3157h, this.f3158i.f3319c.f3320a);
            int b2 = bVar.b();
            long j2 = length - b2;
            int i2 = (int) j2;
            int i3 = a2 == null ? -1 : a2.f3188c;
            if (length > bVar.b()) {
                if (e.f3241c) {
                    Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + j2);
                }
                a(true, i2, i3, (int) length, b2);
                a(a2, c2, bVar, aVar);
                return;
            }
            a(false, i2, i3, (int) length, b2);
        } else {
            a(false, 0, 0, 0, bVar.b());
        }
        d(bVar, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0104 A[Catch: all -> 0x01db, TRY_LEAVE, TryCatch #5 {all -> 0x01db, blocks: (B:30:0x00ef, B:34:0x00fc, B:35:0x0100, B:37:0x0104, B:42:0x014e, B:45:0x015e, B:46:0x0160), top: B:81:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015e A[Catch: all -> 0x01db, TryCatch #5 {all -> 0x01db, blocks: (B:30:0x00ef, B:34:0x00fc, B:35:0x0100, B:37:0x0104, B:42:0x014e, B:45:0x015e, B:46:0x0160), top: B:81:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0170 A[Catch: all -> 0x01d7, TryCatch #4 {all -> 0x01d7, blocks: (B:48:0x016a, B:50:0x0170, B:52:0x0175, B:56:0x01a4, B:57:0x01ab, B:58:0x01af, B:60:0x01b3, B:61:0x01b8, B:55:0x017b), top: B:83:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b3 A[Catch: all -> 0x01d7, TryCatch #4 {all -> 0x01d7, blocks: (B:48:0x016a, B:50:0x0170, B:52:0x0175, B:56:0x01a4, B:57:0x01ab, B:58:0x01af, B:60:0x01b3, B:61:0x01b8, B:55:0x017b), top: B:83:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01af A[EDGE_INSN: B:87:0x01af->B:58:0x01af ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(com.bytedance.sdk.openadsdk.h.g.b r13, com.bytedance.sdk.openadsdk.h.l.a r14) throws com.bytedance.sdk.openadsdk.h.c.d, java.io.IOException, com.bytedance.sdk.openadsdk.h.c.a, com.bytedance.sdk.openadsdk.h.c.b, d.c.b.a.f.a {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.h.g.d(com.bytedance.sdk.openadsdk.h.g$b, com.bytedance.sdk.openadsdk.h.l$a):void");
    }

    private b h() {
        try {
            this.f3158i = i.a(this.m.getInputStream());
            OutputStream outputStream = this.m.getOutputStream();
            com.bytedance.sdk.openadsdk.h.a.a aVar = this.f3158i.f3319c.f3320a == 1 ? e.f3239a : e.f3240b;
            if (aVar == null) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.f3150a = aVar;
            this.f3156g = this.f3158i.f3319c.f3321b;
            this.f3157h = this.f3158i.f3319c.f3322c;
            this.f3159j = new l(this.f3158i.f3319c.f3326g);
            this.f3155f = this.f3158i.f3318b;
            if (e.f3241c) {
                Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.f3158i.toString());
            }
            return new b(outputStream, this.f3158i.f3319c.f3323d);
        } catch (i.d e2) {
            com.bytedance.sdk.openadsdk.h.g.d.a(this.m);
            if (e.f3241c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
            a(this.f3150a == null ? null : Boolean.valueOf(g()), this.f3156g, e2);
            return null;
        } catch (IOException e3) {
            com.bytedance.sdk.openadsdk.h.g.d.a(this.m);
            if (e.f3241c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
            }
            a(this.f3150a == null ? null : Boolean.valueOf(g()), this.f3156g, e3);
            return null;
        }
    }

    private void i() {
        com.bytedance.sdk.openadsdk.h.b bVar = this.q;
        this.q = null;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bytedance.sdk.openadsdk.h.b.a a2;
        b h2 = h();
        if (h2 != null) {
            c cVar = this.n;
            if (cVar != null) {
                cVar.a(this);
            }
            this.f3150a.a(this.f3157h);
            if (e.f3246h != 0 && ((a2 = this.f3151b.a(this.f3157h, this.f3158i.f3319c.f3320a)) == null || this.f3150a.c(this.f3157h).length() < a2.f3188c)) {
                this.p.a(g(), this.f3157h);
            }
            try {
                a(h2);
            } catch (com.bytedance.sdk.openadsdk.h.c.a e2) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
            } catch (d.c.b.a.f.a e3) {
                e3.printStackTrace();
            } catch (Throwable th) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
                }
            }
            this.f3150a.b(this.f3157h);
            this.p.a(g(), null);
            a();
            com.bytedance.sdk.openadsdk.h.g.d.a(this.m);
            c cVar2 = this.n;
            if (cVar2 != null) {
                cVar2.b(this);
            }
        }
    }

    /* compiled from: ProxyTask.java */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        com.bytedance.sdk.openadsdk.h.a.a f3297a;

        /* renamed from: b  reason: collision with root package name */
        com.bytedance.sdk.openadsdk.h.b.c f3298b;

        /* renamed from: c  reason: collision with root package name */
        ExecutorService f3299c;

        /* renamed from: d  reason: collision with root package name */
        Socket f3300d;

        /* renamed from: e  reason: collision with root package name */
        c f3301e;

        /* renamed from: ٌٍٍٍٍٍٍَََُُُِِّّْْْْٖٕٟٕٕٕ٘ٚٔٓٗٚٞٙٔٞٓٙٛ  reason: not valid java name and contains not printable characters */
        private static int m2235(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 918688192;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٍٍَُُِّّٖٟٖٖٖٜٟٖٛٝٗٔٗ٘ٓٞٗٙٞٔٛٓٞٛٝٙٚٙٔٛٔٞ  reason: not valid java name and contains not printable characters */
        private static String m2236(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3313));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36574));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8512));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(com.bytedance.sdk.openadsdk.h.b.c cVar) {
            if (cVar != null) {
                this.f3298b = cVar;
                return this;
            }
            throw new IllegalArgumentException(m2236("ಕ躼Ⅰￂೌ軾℮ﾊಝ躲").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(ExecutorService executorService) {
            if (executorService != null) {
                this.f3299c = executorService;
                return this;
            }
            throw new IllegalArgumentException(m2236("ಔ躦℥ﾜ\u0c84躪ℯﾍ\u0cd1軣ⅽ\uffdfಟ身ℬﾓ").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(Socket socket) {
            if (socket != null) {
                this.f3300d = socket;
                return this;
            }
            throw new IllegalArgumentException(m2236("ಂ躱℣ﾔಔ躪Ⅰￂೌ軾℮ﾊಝ躲").intern());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(c cVar) {
            this.f3301e = cVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public g a() {
            if (this.f3298b != null && this.f3299c != null && this.f3300d != null) {
                return new g(this);
            }
            throw new IllegalArgumentException();
        }
    }

    private boolean a(b bVar) throws com.bytedance.sdk.openadsdk.h.c.a, d.c.b.a.f.a {
        while (this.f3159j.a()) {
            e();
            l.a b2 = this.f3159j.b();
            try {
                a(bVar, b2);
                return true;
            } catch (com.bytedance.sdk.openadsdk.h.c.b e2) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
                return false;
            } catch (com.bytedance.sdk.openadsdk.h.c.c e3) {
                b2.a();
                a(Boolean.valueOf(g()), this.f3156g, e3);
            } catch (d e4) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                }
                return true;
            } catch (h.a e5) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                }
                this.r = false;
                a(Boolean.valueOf(g()), this.f3156g, e5);
            } catch (d.c.b.a.f.b e6) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e6));
                }
            } catch (IOException e7) {
                if (e7 instanceof SocketTimeoutException) {
                    b2.b();
                }
                if (!b()) {
                    a(Boolean.valueOf(g()), this.f3156g, e7);
                } else if (e.f3241c) {
                    if ("Canceled".equalsIgnoreCase(e7.getMessage())) {
                        Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
                    } else {
                        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e7));
                    }
                }
            } catch (Exception e8) {
                if (e.f3241c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e8));
                }
            }
        }
        return false;
    }

    private void a(b bVar, l.a aVar) throws d, IOException, h.a, com.bytedance.sdk.openadsdk.h.c.a, com.bytedance.sdk.openadsdk.h.c.b, d.c.b.a.f.a {
        if ("HEAD".equalsIgnoreCase(this.f3158i.f3317a.f3329a)) {
            b(bVar, aVar);
        } else {
            c(bVar, aVar);
        }
    }

    private byte[] a(com.bytedance.sdk.openadsdk.h.b.a aVar, b bVar, l.a aVar2) throws IOException, d.c.b.a.f.a {
        if (aVar != null) {
            if (e.f3241c) {
                Log.i("TAG_PROXY_ProxyTask", "get header from db");
            }
            return com.bytedance.sdk.openadsdk.h.g.d.a(aVar, bVar.b()).getBytes(com.bytedance.sdk.openadsdk.h.g.d.f3312a);
        }
        com.bytedance.sdk.openadsdk.h.e.a a2 = a(aVar2, 0, -1, "HEAD");
        if (a2 == null) {
            return null;
        }
        try {
            String a3 = com.bytedance.sdk.openadsdk.h.g.d.a(a2, false, false);
            if (a3 == null) {
                com.bytedance.sdk.openadsdk.h.b.a a4 = com.bytedance.sdk.openadsdk.h.g.d.a(a2, this.f3151b, this.f3157h, this.f3158i.f3319c.f3320a);
                if (e.f3241c) {
                    Log.w("TAG_PROXY_ProxyTask", "get header from network");
                }
                return com.bytedance.sdk.openadsdk.h.g.d.a(a4, bVar.b()).getBytes(com.bytedance.sdk.openadsdk.h.g.d.f3312a);
            }
            throw new com.bytedance.sdk.openadsdk.h.c.c(a3 + ", rawKey: " + this.f3156g + ", url: " + aVar2);
        } finally {
            com.bytedance.sdk.openadsdk.h.g.d.a(a2.d());
        }
    }

    private void a(com.bytedance.sdk.openadsdk.h.b.a aVar, File file, b bVar, l.a aVar2) throws IOException, d, h.a, com.bytedance.sdk.openadsdk.h.c.a, com.bytedance.sdk.openadsdk.h.c.b, d.c.b.a.f.a {
        Future<?> future;
        Throwable th;
        h hVar;
        com.bytedance.sdk.openadsdk.h.b bVar2;
        if (!bVar.a()) {
            byte[] a2 = a(aVar, bVar, aVar2);
            e();
            if (a2 != null) {
                bVar.a(a2, 0, a2.length);
            } else {
                return;
            }
        }
        if (aVar == null && (aVar = this.f3151b.a(this.f3157h, this.f3158i.f3319c.f3320a)) == null) {
            if (e.f3241c) {
                Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            a((com.bytedance.sdk.openadsdk.h.b.a) null, bVar, aVar2);
            aVar = this.f3151b.a(this.f3157h, this.f3158i.f3319c.f3320a);
            if (aVar == null) {
                throw new com.bytedance.sdk.openadsdk.h.c.c("failed to get header, rawKey: " + this.f3156g + ", url: " + aVar2);
            }
        }
        if (file.length() >= aVar.f3188c || ((bVar2 = this.q) != null && !bVar2.b() && !bVar2.d())) {
            future = null;
        } else {
            com.bytedance.sdk.openadsdk.h.b a3 = new b.a().a(this.f3150a).a(this.f3151b).a(this.f3156g).b(this.f3157h).a(new l(aVar2.f3343a)).a(this.f3155f).a(this.f3158i).a(new b.AbstractC0073b() { // from class: com.bytedance.sdk.openadsdk.h.g.1
                /* renamed from: ًٌٌٌٌٌٌٍٍَُِّْٜٟٖٕٜٟٕٗ٘ٙٛٙٝٝٚٚٚٚٚٞٔٚٗٓٓٚ  reason: not valid java name and contains not printable characters */
                private static String m2231(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 17508));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 50301));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 17605));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًًٌٌٍَِِّّْْْْْْْْٜٜٟٖٟٕٕٜٜٗٝٝٝٙٗٗٝٞٔ  reason: not valid java name and contains not printable characters */
                private static int m2232(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1174834089;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.h.b.AbstractC0073b
                public void a(com.bytedance.sdk.openadsdk.h.b bVar3) {
                    g.this.f3152c.addAndGet(bVar3.f3152c.get());
                    g.this.f3153d.addAndGet(bVar3.f3153d.get());
                    synchronized (bVar3.m) {
                        bVar3.m.notifyAll();
                    }
                    if (bVar3.d()) {
                        g.this.p.a(g.this.g(), null);
                    }
                }
            }).a();
            this.q = a3;
            future = this.o.submit(a3);
            if (e.f3241c) {
                Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        }
        byte[] bArr = new byte[d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE];
        try {
            hVar = new h(file, "r");
            try {
                hVar.a(bVar.b());
                int min = this.f3158i.f3319c.f3324e > 0 ? Math.min(aVar.f3188c, this.f3158i.f3319c.f3324e) : aVar.f3188c;
                while (bVar.b() < min) {
                    e();
                    int a4 = hVar.a(bArr);
                    if (a4 <= 0) {
                        com.bytedance.sdk.openadsdk.h.b bVar3 = this.q;
                        if (bVar3 != null) {
                            com.bytedance.sdk.openadsdk.h.c.b i2 = bVar3.i();
                            if (i2 == null) {
                                h.a h2 = bVar3.h();
                                if (h2 != null) {
                                    throw h2;
                                }
                            } else {
                                throw i2;
                            }
                        }
                        if (bVar3 != null && !bVar3.b() && !bVar3.d()) {
                            e();
                            synchronized (bVar3.m) {
                                try {
                                    bVar3.m.wait(1000L);
                                } catch (InterruptedException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                        if (e.f3241c) {
                            Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");
                        }
                        throw new com.bytedance.sdk.openadsdk.h.c.c("illegal state download task has finished, rawKey: " + this.f3156g + ", url: " + aVar2);
                    }
                    bVar.b(bArr, 0, a4);
                    e();
                }
                if (e.f3241c) {
                    Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + bVar.b() + ", " + min);
                }
                c();
                hVar.a();
                if (future != null) {
                    try {
                        future.get();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (hVar != null) {
                    hVar.a();
                }
                if (future != null) {
                    try {
                        future.get();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            hVar = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.h.a
    public void a() {
        super.a();
        i();
    }
}
