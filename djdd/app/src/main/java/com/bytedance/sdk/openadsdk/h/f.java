package com.bytedance.sdk.openadsdk.h;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.login.LoginConstants;
import com.bytedance.sdk.openadsdk.h.a.b;
import com.bytedance.sdk.openadsdk.h.b.c;
import com.bytedance.sdk.openadsdk.h.g;
import com.bytedance.sdk.openadsdk.h.g.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProxyServer.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: e  reason: collision with root package name */
    private static volatile f f3260e;

    /* renamed from: a  reason: collision with root package name */
    private volatile ServerSocket f3261a;

    /* renamed from: b  reason: collision with root package name */
    private volatile int f3262b;

    /* renamed from: f  reason: collision with root package name */
    private volatile c f3265f;

    /* renamed from: g  reason: collision with root package name */
    private volatile com.bytedance.sdk.openadsdk.h.a.c f3266g;

    /* renamed from: h  reason: collision with root package name */
    private volatile b f3267h;

    /* renamed from: k  reason: collision with root package name */
    private volatile c f3270k;
    private volatile c l;

    /* renamed from: c  reason: collision with root package name */
    private final AtomicInteger f3263c = new AtomicInteger(0);

    /* renamed from: d  reason: collision with root package name */
    private final ExecutorService f3264d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.h.f.1
        /* renamed from: ًًٌٍٍٍَََُُْٜٜٟٟٖٖٜٜٜٜٖٞٝٓٝٔٔٗٓٝٙ٘ٗٓ٘ٝٚ٘  reason: not valid java name and contains not printable characters */
        private static int m2211(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 127799687;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٌٌٌٍٍَُُُُُّّْٕٖٟٟٓٝٗٙٗٗ٘ٓٞٛٞٙٚٚٞ  reason: not valid java name and contains not printable characters */
        private static String m2212(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18876));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45210));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25128));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(m2212("䧊냳扌ﾚ䧓낷托ﾍ䧓냢扑ﾌ䧙냨扞ﾚ䧎낷").intern() + thread.getId());
            return thread;
        }
    });

    /* renamed from: i  reason: collision with root package name */
    private final SparseArray<Set<g>> f3268i = new SparseArray<>(2);

    /* renamed from: j  reason: collision with root package name */
    private final g.c f3269j = new g.c() { // from class: com.bytedance.sdk.openadsdk.h.f.2
        /* renamed from: ًًٌٌٍٍََِّّٟٟٖٜٜٕٕٖٓٔٙ٘ٞٚٗٞٛٛٙٓٞٔ٘ٛٚٓٓٝٚ  reason: not valid java name and contains not printable characters */
        private static int m2213(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 990040385;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍٍٍٍَُِّْٖٖٕٟٟٖٜٟٜٖٗٛٛٓٚٚٛٔٗ٘ٝٝٞٔٚٚٔٙٝ  reason: not valid java name and contains not printable characters */
        private static String m2214(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35274));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21643));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11867));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.h.g.c
        public void a(g gVar) {
            synchronized (f.this.f3268i) {
                Set set = (Set) f.this.f3268i.get(gVar.f());
                if (set != null) {
                    set.add(gVar);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.h.g.c
        public void b(g gVar) {
            if (e.f3241c) {
                Log.d(m2214("覞哊⸜ﾠ覚哙⸔ﾧ覓哔⸋ﾍ覥哳⸢ﾬ覯哹⸭ﾚ覸").intern(), m2214("覫哭ⸯﾚ覸哎⸣ﾚ覩哾ⸯﾚ触咫⸋ﾍ覥哳⸢ﾫ覫哸⸰ￅ觪").intern() + gVar);
            }
            int f2 = gVar.f();
            synchronized (f.this.f3268i) {
                Set set = (Set) f.this.f3268i.get(f2);
                if (set != null) {
                    set.remove(gVar);
                }
            }
        }
    };
    private final Runnable m = new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.f.3
        /* renamed from: ًًًٌٌٌٍَُُِْْْٖٖٜٖٜٕٕٛٙٔٓٙٔ٘ٚٙٚٗ٘٘ٗ٘ٗٙٓٚ  reason: not valid java name and contains not printable characters */
        private static int m2215(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1874303785;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُُُِِّّْٜٕٖٟٖٚٝٝٔٓٙٗٙ٘ٚ٘ٛٛٝٛٗٙٓٛٚٞٙ  reason: not valid java name and contains not printable characters */
        private static String m2216(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46301));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18910));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29959));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            String intern = m2216("듬䧬田\uffd1듭䧰男\uffd1듬").intern();
            String intern2 = m2216("뒉䦟畀ﾠ뒍䦌畈ﾧ뒄䦁畗ﾍ뒲䦦畾ﾬ뒸䦬畱ﾚ뒯").intern();
            try {
                int i2 = 0;
                f.this.f3261a = new ServerSocket(0, 50, InetAddress.getByName(intern));
                f fVar = f.this;
                fVar.f3262b = fVar.f3261a.getLocalPort();
                if (f.this.f3262b == -1) {
                    f.b(m2216("뒮䦱畤ﾔ뒸䦪甧ﾑ뒲䦪甧ﾝ뒲䦫畩ﾛ").intern(), "");
                    f.this.e();
                    return;
                }
                j.a(intern, f.this.f3262b);
                if (f.this.g() && f.this.f3263c.compareAndSet(0, 1)) {
                    if (e.f3241c) {
                        Log.i(intern2, m2216("뒭䦬畨ﾇ뒤䧾畴ﾚ뒯䦨畢ﾍ듽䦭畳ﾞ뒯䦪甦").intern());
                    }
                    while (f.this.f3263c.get() == 1) {
                        try {
                            try {
                                Socket accept = f.this.f3261a.accept();
                                c cVar = f.this.f3265f;
                                if (cVar != null) {
                                    f.this.f3264d.execute(new g.a().a(cVar).a(f.this.f3264d).a(accept).a(f.this.f3269j).a());
                                } else {
                                    d.a(accept);
                                }
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                f.b(m2216("뒼䦽畤ﾚ뒭䦪甧ﾚ뒯䦬畨ﾍ").intern(), Log.getStackTraceString(e2));
                                i2++;
                                if (i2 > 3) {
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            String stackTraceString = Log.getStackTraceString(th);
                            Log.e(intern2, m2216("뒭䦬畨ﾇ뒤䧾畴ﾚ뒯䦨畢ﾍ듽䦽畵ﾞ뒮䦶畢ﾛ듼䧾甧").intern() + stackTraceString);
                            f.b(m2216("뒸䦬畵ﾐ뒯").intern(), stackTraceString);
                        }
                    }
                    if (e.f3241c) {
                        Log.i(intern2, m2216("뒭䦬畨ﾇ뒤䧾畴ﾚ뒯䦨畢ﾍ듽䦽畫ﾐ뒮䦻畣\uffde").intern());
                    }
                    f.this.e();
                }
            } catch (IOException e3) {
                if (e.f3241c) {
                    Log.e(intern2, m2216("뒾䦬畢ﾞ뒩䦻甧ﾬ뒸䦬畱ﾚ뒯䦍畨ﾜ뒶䦻畳\uffdf뒸䦬畵ﾐ뒯䧿甧\uffdf").intern() + Log.getStackTraceString(e3));
                }
                f.b(m2216("뒾䦬畢ﾞ뒩䦻甧ﾬ뒸䦬畱ﾚ뒯䦍畨ﾜ뒶䦻畳\uffdf뒸䦬畵ﾐ뒯").intern(), Log.getStackTraceString(e3));
                f.this.e();
            }
        }
    };
    private final AtomicBoolean n = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProxyServer.java */
    /* loaded from: classes.dex */
    public static final class a implements Callable<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        private final String f3277a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3278b;

        a(String str, int i2) {
            this.f3277a = str;
            this.f3278b = i2;
        }

        /* renamed from: ًٌٍٍََُُُُِِِْْْْٟٕٟٟٜٖٚٞٞٔٝٝٞٔٛٛٝٓٝٓٙٛٓ  reason: not valid java name and contains not printable characters */
        private static String m2219(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28564));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48311));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22828));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍََُِِِِِِّّّٟٜٟٕٟٛٝٝٓٚٓٛٚٔٙٚٛٝٓٙ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static int m2220(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1108209186;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                socket = new Socket(this.f3277a, this.f3278b);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write(m2219("濄볞奂ﾘ澞").intern().getBytes(d.f3312a));
                    outputStream.flush();
                    if (m2219("濛볼").intern().equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        f.b(m2219("濤볞奂ﾘ澴볒奞ﾍ濻볅").intern(), Log.getStackTraceString(th));
                        d.a(socket);
                        return false;
                    } finally {
                        d.a(socket);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                socket = null;
            }
            d.a(socket);
            return false;
        }
    }

    private f() {
        this.f3268i.put(0, new HashSet());
        this.f3268i.put(1, new HashSet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f3263c.compareAndSet(1, 2) || this.f3263c.compareAndSet(0, 2)) {
            d.a(this.f3261a);
            this.f3264d.shutdownNow();
            f();
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f3268i) {
            int size = this.f3268i.size();
            for (int i2 = 0; i2 < size; i2++) {
                Set<g> set = this.f3268i.get(this.f3268i.keyAt(i2));
                if (set != null) {
                    arrayList.addAll(set);
                    set.clear();
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        Future submit = this.f3264d.submit(new a(d.e.b.j.f.a.LOCAL_IP_ADDRESS, this.f3262b));
        h();
        try {
            if (!((Boolean) submit.get()).booleanValue()) {
                Log.e("TAG_PROXY_ProxyServer", "Ping error");
                b("ping error", "");
                e();
                return false;
            } else if (!e.f3241c) {
                return true;
            } else {
                Log.i("TAG_PROXY_ProxyServer", "Ping OK!");
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            b("ping error", Log.getStackTraceString(th));
            e();
            return false;
        }
    }

    private void h() {
        Socket socket = null;
        try {
            try {
                socket = this.f3261a.accept();
                socket.setSoTimeout(2000);
                if ("Ping".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("OK\n".getBytes(d.f3312a));
                    outputStream.flush();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                b("ping error", Log.getStackTraceString(e2));
            }
        } finally {
            d.a(socket);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b() {
        return this.f3270k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.l;
    }

    public void d() {
        if (this.n.compareAndSet(false, true)) {
            new Thread(this.m).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i2, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.f3268i) {
            Set<g> set = this.f3268i.get(i2);
            if (set != null) {
                for (g gVar : set) {
                    if (gVar != null && str.equals(gVar.f3157h)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static f a() {
        if (f3260e == null) {
            synchronized (f.class) {
                if (f3260e == null) {
                    f3260e = new f();
                }
            }
        }
        return f3260e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c cVar) {
        this.f3265f = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.sdk.openadsdk.h.a.c cVar) {
        this.f3266g = cVar;
    }

    public String a(boolean z, boolean z2, String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            b(Constants.URL, "url is empty");
            return null;
        } else if (TextUtils.isEmpty(str)) {
            b("key", "key is empty");
            return strArr[0];
        } else if (this.f3265f == null) {
            b("db", "VideoProxyDB is null");
            return strArr[0];
        } else {
            if ((z ? this.f3267h : this.f3266g) == null) {
                b("cache", "Cache is null");
                return strArr[0];
            }
            int i2 = this.f3263c.get();
            if (i2 != 1) {
                b("state", "ProxyServer is not running, " + i2);
                return strArr[0];
            }
            List<String> a2 = d.a(strArr);
            if (a2 == null) {
                b(Constants.URL, "url not start with http/https");
                return strArr[0];
            }
            String a3 = i.a(str, z2 ? str : com.bytedance.sdk.openadsdk.h.g.b.a(str), a2);
            if (a3 == null) {
                b(Constants.URL, "combine proxy url error");
                return strArr[0];
            } else if (z) {
                return "http://127.0.0.1:" + this.f3262b + "?f=1" + LoginConstants.AND + a3;
            } else {
                return "http://127.0.0.1:" + this.f3262b + "?" + a3;
            }
        }
    }
}
