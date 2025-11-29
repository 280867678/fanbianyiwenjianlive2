package com.bytedance.sdk.openadsdk.h;

import a.b.a.g0;
import com.bytedance.sdk.openadsdk.h.a.b;
import com.bytedance.sdk.openadsdk.h.b.c;
import com.bytedance.sdk.openadsdk.h.e.f;
import com.bytedance.sdk.openadsdk.h.g.d;
import com.bytedance.sdk.openadsdk.h.i;
import com.bytedance.sdk.openadsdk.h.l;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsTask.java */
/* loaded from: classes.dex */
public abstract class a implements k {
    private static final AtomicLong m = new AtomicLong();

    /* renamed from: a  reason: collision with root package name */
    protected volatile com.bytedance.sdk.openadsdk.h.a.a f3150a;

    /* renamed from: b  reason: collision with root package name */
    protected final c f3151b;

    /* renamed from: e  reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.h.d.a f3154e;

    /* renamed from: f  reason: collision with root package name */
    protected volatile List<i.b> f3155f;

    /* renamed from: g  reason: collision with root package name */
    protected volatile String f3156g;

    /* renamed from: h  reason: collision with root package name */
    protected volatile String f3157h;

    /* renamed from: i  reason: collision with root package name */
    protected volatile i f3158i;

    /* renamed from: j  reason: collision with root package name */
    protected volatile l f3159j;

    /* renamed from: c  reason: collision with root package name */
    protected final AtomicInteger f3152c = new AtomicInteger();

    /* renamed from: d  reason: collision with root package name */
    protected final AtomicLong f3153d = new AtomicLong();

    /* renamed from: k  reason: collision with root package name */
    protected volatile boolean f3160k = false;
    public final long l = m.incrementAndGet();
    private final AtomicInteger n = new AtomicInteger(0);
    private int o = -1;

    public a(com.bytedance.sdk.openadsdk.h.a.a aVar, c cVar) {
        this.f3150a = aVar;
        this.f3151b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Boolean bool, String str, @g0 Throwable th) {
    }

    public boolean b() {
        return this.n.get() == 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        this.n.compareAndSet(0, 2);
    }

    public boolean d() {
        return this.n.get() == 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() throws com.bytedance.sdk.openadsdk.h.c.a {
        if (b()) {
            throw new com.bytedance.sdk.openadsdk.h.c.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int f() {
        if (this.f3158i != null) {
            return this.f3158i.f3319c.f3320a;
        }
        return this.f3150a instanceof b ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean g() {
        return f() == 1;
    }

    public void a() {
        this.n.compareAndSet(0, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.bytedance.sdk.openadsdk.h.e.a a(l.a aVar, int i2, int i3, String str) throws IOException, d.c.b.a.f.a {
        com.bytedance.sdk.openadsdk.h.e.b b2 = com.bytedance.sdk.openadsdk.h.e.c.a().b();
        f fVar = new f();
        HashMap hashMap = new HashMap();
        fVar.f3255b = aVar.f3343a;
        fVar.f3254a = 0;
        if ("HEAD".equalsIgnoreCase(str)) {
            fVar.f3254a = 4;
        }
        List<i.b> list = this.f3155f;
        if (list != null && !list.isEmpty()) {
            for (i.b bVar : list) {
                if (!"Range".equalsIgnoreCase(bVar.f3327a) && !"Connection".equalsIgnoreCase(bVar.f3327a) && !"Proxy-Connection".equalsIgnoreCase(bVar.f3327a) && !"Host".equalsIgnoreCase(bVar.f3327a)) {
                    hashMap.put(bVar.f3327a, bVar.f3328b);
                }
            }
        }
        String a2 = d.a(i2, i3);
        if (a2 != null) {
            hashMap.put("Range", a2);
        }
        if (e.f3244f) {
            hashMap.put("Cache-Control", "no-cache");
        }
        d c2 = d.c();
        f a3 = f.a();
        boolean z = this.f3158i == null;
        c a4 = z ? c2.a() : a3.b();
        c b3 = z ? c2.b() : a3.c();
        if (!(a4 == null && b3 == null)) {
            if (a4 != null) {
                fVar.f3256c = a4.a(aVar.f3344b);
            }
            if (b3 != null) {
                fVar.f3257d = b3.a(aVar.f3344b);
            }
        }
        fVar.f3258e = hashMap;
        if (!this.f3160k) {
            return b2.a(fVar);
        }
        this.f3160k = false;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i2, int i3) {
        if (i2 > 0 && i3 >= 0) {
            int i4 = e.f3245g;
            int f2 = f();
            if (i4 == 1 || (i4 == 2 && f2 == 1)) {
                int i5 = (int) ((i3 / i2) * 100.0f);
                if (i5 > 100) {
                    i5 = 100;
                }
                synchronized (this) {
                    if (i5 > this.o) {
                        this.o = i5;
                        d.b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.1
                            /* renamed from: ًًٌٍََُِِِّْْْٕٕٕٟٟٟٟٟٗٝٞٚٗٓٚ٘ٛٓٛٔٞٞٚٔٙٗ  reason: not valid java name and contains not printable characters */
                            private static String m2121(String str) {
                                StringBuilder sb = new StringBuilder();
                                char[] charArray = str.toCharArray();
                                for (int i6 = 0; i6 < charArray.length; i6++) {
                                    switch (i6 % 4) {
                                        case 0:
                                            sb.append((char) (charArray[i6] ^ 27732));
                                            break;
                                        case 1:
                                            sb.append((char) (charArray[i6] ^ 41256));
                                            break;
                                        case 2:
                                            sb.append((char) (charArray[i6] ^ 52610));
                                            break;
                                        default:
                                            sb.append((char) (charArray[i6] ^ 65535));
                                            break;
                                    }
                                }
                                return sb.toString();
                            }

                            /* renamed from: ًٌٌٌٍٍٍٍٍََََُِِِّّٜٕٜٖٟٟٝٚٓٞٞٓٞٗٗٝٔٚٗٞٔ  reason: not valid java name and contains not printable characters */
                            private static int m2122(int i6) {
                                int[] iArr = new int[4];
                                iArr[3] = (i6 >> 24) & ISdkLite.REGION_UNSET;
                                iArr[2] = (i6 >> 16) & ISdkLite.REGION_UNSET;
                                iArr[1] = (i6 >> 8) & ISdkLite.REGION_UNSET;
                                iArr[0] = i6 & ISdkLite.REGION_UNSET;
                                for (int i7 = 0; i7 < iArr.length; i7++) {
                                    iArr[i7] = iArr[i7] ^ 2036379976;
                                }
                                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                a aVar = a.this;
                                com.bytedance.sdk.openadsdk.h.d.a aVar2 = aVar.f3154e;
                                if (aVar2 != null) {
                                    aVar2.a(aVar.f3159j, a.this.o);
                                }
                            }
                        });
                    }
                }
            }
        }
    }
}
