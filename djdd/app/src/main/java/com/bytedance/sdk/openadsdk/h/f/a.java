package com.bytedance.sdk.openadsdk.h.f;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.h.a.c;
import com.bytedance.sdk.openadsdk.h.d;
import com.bytedance.sdk.openadsdk.h.e;
import com.bytedance.sdk.openadsdk.h.f;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: VideoCachePreloader.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f3274a = s.c();

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, Boolean> f3275b;

    /* renamed from: c  reason: collision with root package name */
    private C0074a f3276c;

    /* compiled from: VideoCachePreloader.java */
    /* renamed from: com.bytedance.sdk.openadsdk.h.f.a$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًٌٍََََُِّّْْْْْْْٖٕٟٚٔ٘٘ٚٛٓٔٞٙٝٚٔٙٝٔٛ٘  reason: not valid java name and contains not printable characters */
        private static String m2221(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13762));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26331));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10644));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍَََُُُِّْٟٕٜٖٖٖٕٛٚٙٗٝٚ٘ٗٚٗٚٔٓٝ٘ٝٞٞٓٗٛ  reason: not valid java name and contains not printable characters */
        private static int m2222(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-116899924);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VideoCachePreloader.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final a f3291a = new a(null);

        /* renamed from: ًٌٍٍٍََََُُِِّّّّْْْٜٜٜٜٜٜٟٟٛٔٗٔٙٙٞٞٓٚٔٞ  reason: not valid java name and contains not printable characters */
        private static int m2227(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 579229708;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍُِِِّّٜٖٜٕٔٝٔٓٝٝٚٙٓٓٙٞٚٝٝ٘ٔٙ٘ٝٗٚٞ  reason: not valid java name and contains not printable characters */
        private static String m2228(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26806));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56964));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11583));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* synthetic */ a(AnonymousClass1 r1) {
        this();
    }

    public static a a() {
        return b.f3291a;
    }

    private static c c() {
        IOException e2;
        c cVar = null;
        if (!com.bytedance.sdk.openadsdk.h.g.a.d()) {
            return null;
        }
        File file = new File(com.bytedance.sdk.openadsdk.h.g.a.a(com.bytedance.sdk.openadsdk.h.g.a.b(), m2217("\uf49b\udbfa繈ﾗ\uf49d").intern()).getPath());
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            c cVar2 = new c(file);
            try {
                cVar2.a(104857600L);
                return cVar2;
            } catch (IOException e3) {
                e2 = e3;
                cVar = cVar2;
                e2.printStackTrace();
                return cVar;
            }
        } catch (IOException e4) {
            e2 = e4;
        }
    }

    /* renamed from: ًًٍٍَََِّّْْْْْٕٕٕٖٖٟٖٚٓ٘ٙٗٗٓٞٙٗٝٞٗٙٞٛٗٓ  reason: not valid java name and contains not printable characters */
    private static String m2217(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62712));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56219));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32299));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍَََُُِِِِّْْْٖٕٟٟٟٕٜٝٙ٘ٗٚٙٙٗٛٓٔٝ٘٘  reason: not valid java name and contains not printable characters */
    private static int m2218(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1984374541;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean b() {
        if (this.f3276c != null) {
            return true;
        }
        c c2 = c();
        if (c2 == null) {
            return false;
        }
        e.a(true);
        e.b(true);
        e.a(1);
        f.a().d();
        try {
            this.f3276c = new C0074a();
            this.f3276c.start();
            e.a(c2, n.a());
            d.c().a(30000L, 30000L, 30000L);
            d.c().a(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private a() {
        this.f3275b = new HashMap<>();
        b();
    }

    public boolean a(com.bytedance.sdk.openadsdk.h.f.b bVar) {
        if (!b()) {
            return false;
        }
        this.f3276c.a(bVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoCachePreloader.java */
    /* renamed from: com.bytedance.sdk.openadsdk.h.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0074a extends Thread {

        /* renamed from: d  reason: collision with root package name */
        private final Queue<C0075a> f3282d = new ArrayBlockingQueue(10);

        /* renamed from: b  reason: collision with root package name */
        private Queue<C0075a> f3280b = new LinkedBlockingQueue();

        /* renamed from: c  reason: collision with root package name */
        private boolean f3281c = true;

        /* renamed from: e  reason: collision with root package name */
        private Queue<C0075a> f3283e = new LinkedBlockingQueue();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: VideoCachePreloader.java */
        /* renamed from: com.bytedance.sdk.openadsdk.h.f.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0075a {

            /* renamed from: a  reason: collision with root package name */
            public int f3284a;

            /* renamed from: b  reason: collision with root package name */
            public String f3285b;

            /* renamed from: c  reason: collision with root package name */
            public String[] f3286c;

            /* renamed from: d  reason: collision with root package name */
            public int f3287d;

            /* renamed from: e  reason: collision with root package name */
            public String f3288e;

            /* renamed from: f  reason: collision with root package name */
            public com.bytedance.sdk.openadsdk.h.f.b f3289f;

            public C0075a() {
            }

            /* renamed from: ًٌٌٌٍٍَُُِِِِّّْْْٖٟٟٜٕٕٞٔٗ٘ٔٞٞٛٗٗٛ٘ٝٝٔٞ  reason: not valid java name and contains not printable characters */
            private static int m2225(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1141605383);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٍََُِّّّّْْٕٕٕٖٕٕٜٖٓٚٔٗٔٔٛٙٛٚٗٝٔٔٓ٘ٝٛ  reason: not valid java name and contains not printable characters */
            private static String m2226(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 13114));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 29980));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49337));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }
        }

        public C0074a() {
        }

        private C0075a a(int i2, com.bytedance.sdk.openadsdk.h.f.b bVar) {
            b();
            s.b(m2224("籙闙ᇯﾚ籠闳ᇪﾜ籧闕ᇛﾍ籪關ᇤﾞ籫闕ᇹ").intern(), m2224("籿闟ᇤﾓ簵閐").intern() + this.f3282d.size());
            C0075a poll = this.f3282d.poll();
            if (poll == null) {
                poll = new C0075a();
            }
            poll.f3284a = i2;
            poll.f3289f = bVar;
            return poll;
        }

        private void a() {
        }

        private void b() {
        }

        private synchronized void b(C0075a aVar) {
            b();
            this.f3283e.add(aVar);
            notify();
        }

        private void c(C0075a aVar) {
            a();
            if (aVar != null) {
                this.f3280b.offer(aVar);
                notify();
            }
        }

        /* renamed from: ًًًٌٌََُّْٕٕٖٕٟٟٟٜٝٔٔٞٛٚٔٗٓٓٚٙٛٞٚٔٝٝٔٞٞٚ  reason: not valid java name and contains not printable characters */
        private static int m2223(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2076722292);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍََُّْٕٜٖٕٟٜٟٝٚٗٚٞٓٚ٘ٝٝٙٔٔٓٚٛٙٗٞٙٛ٘ٞٚ  reason: not valid java name and contains not printable characters */
        private static String m2224(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31759));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38320));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4491));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String[] strArr;
            while (this.f3281c) {
                synchronized (this) {
                    if (!this.f3283e.isEmpty()) {
                        c();
                    }
                    while (!this.f3280b.isEmpty()) {
                        C0075a poll = this.f3280b.poll();
                        if (poll != null) {
                            int i2 = poll.f3284a;
                            if (i2 != 0) {
                                if (i2 == 1) {
                                    d.c().a(poll.f3285b);
                                } else if (i2 == 2) {
                                    d.c().d();
                                } else if (i2 == 3) {
                                    d.c().d();
                                    if (e.c() != null) {
                                        e.c().a();
                                    }
                                    if (e.b() != null) {
                                        e.b().a();
                                    }
                                } else if (i2 == 4) {
                                    d.c().d();
                                    this.f3281c = false;
                                }
                            } else if (poll.f3286c != null && poll.f3286c.length > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (String str : poll.f3286c) {
                                    if (com.bytedance.sdk.openadsdk.h.g.d.a(str)) {
                                        arrayList.add(str);
                                    }
                                }
                                d.c().a(false, !TextUtils.isEmpty(poll.f3288e), poll.f3287d, poll.f3285b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                            }
                            a(poll);
                        }
                    }
                    try {
                        wait();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }

        private void c() {
            a();
            while (true) {
                C0075a poll = this.f3283e.poll();
                if (poll != null) {
                    com.bytedance.sdk.openadsdk.h.f.b bVar = poll.f3289f;
                    String str = bVar.f3292a;
                    poll.f3285b = str;
                    poll.f3286c = new String[]{str};
                    poll.f3287d = bVar.f3293b;
                    String str2 = bVar.f3294c;
                    poll.f3288e = str2;
                    if (!TextUtils.isEmpty(str2)) {
                        poll.f3285b = poll.f3289f.f3294c;
                    }
                    poll.f3289f = null;
                    c(poll);
                } else {
                    return;
                }
            }
        }

        private void a(C0075a aVar) {
            a();
            aVar.f3286c = null;
            aVar.f3285b = null;
            aVar.f3284a = -1;
            aVar.f3289f = null;
            this.f3282d.offer(aVar);
        }

        public void a(com.bytedance.sdk.openadsdk.h.f.b bVar) {
            b(a(0, bVar));
        }
    }

    public String b(com.bytedance.sdk.openadsdk.h.f.b bVar) {
        if (bVar == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(bVar.f3294c);
        return f.a().a(false, z, z ? bVar.f3294c : bVar.f3292a, bVar.f3292a);
    }
}
