package com.bytedance.sdk.openadsdk.core.video.b;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.SurfaceHolder;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.a.a;
import com.bytedance.sdk.openadsdk.core.video.b.c;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import g.k0.i.k;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: SSMediaPlayerWrapper.java */
/* loaded from: classes.dex */
public class d implements c.a, c.b, c.AbstractC0064c, c.d, c.e, c.f, c.g, ai.a {
    private static boolean m;
    private static final SparseIntArray o = new SparseIntArray();

    /* renamed from: a  reason: collision with root package name */
    private c f2455a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2456b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2457c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2458d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2459e;

    /* renamed from: f  reason: collision with root package name */
    private int f2460f;

    /* renamed from: g  reason: collision with root package name */
    private long f2461g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f2462h;

    /* renamed from: i  reason: collision with root package name */
    private Handler f2463i;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<Runnable> f2464j;

    /* renamed from: k  reason: collision with root package name */
    private int f2465k;
    private int l;
    private String n;
    private boolean p;
    private final Object q;
    private StringBuilder r;
    private boolean s;
    private long t;
    private long u;
    private long v;
    private long w;
    private boolean x;

    public d(Handler handler) {
        this(handler, -1);
    }

    private int A() {
        AudioManager audioManager = (AudioManager) n.a().getSystemService(m1580("串ⱖ苌ﾖ丼").intern());
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    private void B() {
        if (m) {
            a(this.l, false);
            m = false;
        }
    }

    private void C() {
        if (this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
    }

    private void D() {
        if (this.u > 0) {
            this.t += System.currentTimeMillis() - this.u;
            this.u = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.f2455a == null) {
            String intern = m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern();
            s.b(intern, m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ両ⱴ苚ﾞ丣ⱓ苍ﾍ乳ⱖ苛ﾚ乳Ɒ苑ﾌ丧ⱆ苅\uffdf丞ⱆ苌ﾖ串ⱓ苄ﾞ个ⱆ苚").intern());
            this.f2455a = new b();
            this.n = m1580("乣").intern();
            this.f2455a.a((c.e) this);
            this.f2455a.a((c.b) this);
            this.f2455a.a((c.AbstractC0064c) this);
            this.f2455a.a((c.a) this);
            this.f2455a.a((c.f) this);
            this.f2455a.a((c.d) this);
            this.f2455a.a((c.g) this);
            try {
                this.f2455a.b(this.f2456b);
            } catch (Throwable th) {
                s.a(intern, m1580("丠ⱆ苜ﾳ丼ⱌ苘ﾖ丽ⱄ芈ﾚ両ⱑ苇ﾍ乩Ⰳ").intern(), th);
            }
            this.f2457c = false;
        }
    }

    private void r() {
        s.b(m1580("丧ⱂ苏ﾠ严ⱊ苌ﾚ丼ⱼ苘ﾓ串ⱚ").intern(), m1580("丈ⱕ苁ﾛ丶ⱌ苵\uffdf丞ⱆ苌ﾖ串ⱳ苄ﾞ个ⱆ苚ﾯ両ⱌ苐ﾆ买ⱐ苜ﾞ両ⱗ芈ﾙ为ⱑ苛ﾋ乳ⱓ苄ﾞ个Ⰳ苘ﾍ丶ⱓ苉ﾍ丶Ⰳ苁ﾑ严ⱌ苃ﾚ乳Ⰲ").intern());
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.2
            /* renamed from: ًًٌٍٍٍَُُِّْْْٕٖٖٕٜٝٞٔٚٔٚٔ٘ٙٔٙٞٞٙٞٛٞ٘ٔٓٚ  reason: not valid java name and contains not printable characters */
            private static int m1583(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 80063887;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٍٍٍَُُّّّّْٖٖٕٕٖٜٜٜٔٗٙ٘ٚٔٙٛ٘ٓٓٚٗٔٚٓٚٙٓ  reason: not valid java name and contains not printable characters */
            private static String m1584(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 26085));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 43527));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 14278));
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
                if (d.this.f2462h != null) {
                    d.this.f2462h.sendEmptyMessage(104);
                    s.b(m1584("斑ꩦ㞡ﾠ斓ꩮ㞢ﾚ斊꩘㞶ﾓ斄\uaa7e").intern(), m1584("斾ꩱ㞯ﾛ斀ꩨ㞛\uffdf斨ꩢ㞢ﾖ斄꩗㞪ﾞ斜ꩢ㞴ﾯ斗ꩨ㞾ﾆ旆ꩴ㞲ﾞ斗ꩳ㟦ﾙ斌ꩵ㞵ﾋ旅꩷㞪ﾞ斜ꨧ㞶ﾍ斀꩷㞧ﾍ斀ꨧ㞯ﾑ斓ꩨ㞭ﾚ旅ꨦ㟦ﾌ斀ꩩ㞢ﾲ斖ꩠ㟦ￒ旈\uaa39㟦ﾰ斵꩘㞖ﾭ斠꩗㞇ﾭ斠꩘㞇ﾬ於ꩉ㞅").intern());
                }
            }
        });
    }

    private void s() {
        String intern = m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern();
        c cVar = this.f2455a;
        if (cVar != null) {
            try {
                cVar.l();
            } catch (Throwable th) {
                s.a(intern, m1580("両ⱆ苄ﾚ串ⱐ苍ﾲ丶ⱇ苁ﾞ丣ⱏ苉ﾆ丶ⱑ芈ﾚ両ⱑ苇ﾍ乢Ⱉ芈").intern(), th);
            }
            this.f2455a.a((c.b) null);
            this.f2455a.a((c.g) null);
            this.f2455a.a((c.a) null);
            this.f2455a.a((c.d) null);
            this.f2455a.a((c.AbstractC0064c) null);
            this.f2455a.a((c.e) null);
            this.f2455a.a((c.f) null);
            try {
                this.f2455a.k();
            } catch (Throwable th2) {
                s.a(intern, m1580("両ⱆ苄ﾚ串ⱐ苍ﾲ丶ⱇ苁ﾞ丣ⱏ苉ﾆ丶ⱑ芈ﾚ両ⱑ苇ﾍ乡Ⱉ芈").intern(), th2);
            }
        }
    }

    private void t() {
        String intern = m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern();
        Handler handler = this.f2462h;
        if (handler != null && handler.getLooper() != null) {
            try {
                s.b(intern, m1580("丼ⱍ苬ﾚ丠ⱗ苇ﾍ个Ⰽ芆\uffd1乽Ⰽ芆\uffd1乽Ⰽ芆\uffd1乽").intern());
                this.f2462h.getLooper().quit();
            } catch (Throwable th) {
                s.a(intern, m1580("丼ⱍ苬ﾚ丠ⱗ苚ﾐ个Ⰳ苍ﾍ両ⱌ苚ￅ乳").intern(), th);
            }
        }
    }

    private void u() {
        Integer valueOf = Integer.valueOf(o.get(this.f2465k));
        if (valueOf == null) {
            o.put(this.f2465k, 1);
        } else {
            o.put(this.f2465k, Integer.valueOf(valueOf.intValue() + 1).intValue());
        }
    }

    private void v() {
        if (!this.x && this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
    }

    private void w() {
        if (!this.f2458d) {
            this.f2458d = true;
            Iterator it = new ArrayList(this.f2464j).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.f2464j.clear();
            this.f2458d = false;
        }
    }

    private void x() {
        ArrayList<Runnable> arrayList = this.f2464j;
        if (arrayList != null && !arrayList.isEmpty()) {
            w();
        }
    }

    private void y() {
        ArrayList<Runnable> arrayList = this.f2464j;
        if (arrayList == null || arrayList.isEmpty()) {
            t();
        } else {
            w();
        }
    }

    private void z() {
        ArrayList<Runnable> arrayList = this.f2464j;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f2464j.clear();
        }
    }

    /* renamed from: ًًٌٍَُّّّْْْٖٕٖٖٖٖٕٛٞٓٚٙٚ٘ٞٔٓٓٔٗٙٗٝٝٚٝٛٗ  reason: not valid java name and contains not printable characters */
    private static int m1579(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2020975907);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍَََّْْْٟٜٟٕٕٟٜٕٟٕٟٟٜٜٕٙٞٝٓٛٔٝٞٝٙٞ٘٘٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m1580(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20051));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11299));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33448));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void d() {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.3
            /* renamed from: ًًًٌٌٌٍٍٍٍَُِْٜٕٜٖٕٖٓٗٚٞٞٝٝٚٞ٘ٛ٘ٗٞ٘٘ٞٝٓٛ  reason: not valid java name and contains not printable characters */
            private static int m1585(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1651055811);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌُُُٕٟٖٟٖٜٟٕٟٖٝٛٙٗٛٛٙٓ٘ٗٓٞٓٛٝٔٚٙٝٞٚٔ  reason: not valid java name and contains not printable characters */
            private static String m1586(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 41069));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 32926));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 9443));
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
                if (d.this.f2462h != null) {
                    d.this.f2462h.sendEmptyMessage(105);
                }
            }
        });
    }

    public void e() {
        Handler handler = this.f2462h;
        if (handler != null) {
            handler.obtainMessage(108).sendToTarget();
        }
    }

    public void f() {
        Handler handler = this.f2462h;
        if (handler != null) {
            handler.obtainMessage(109).sendToTarget();
        }
    }

    public boolean g() {
        return (this.f2460f == 206 || this.f2462h.hasMessages(100)) && !this.p;
    }

    public boolean h() {
        return k() || g() || i();
    }

    public boolean i() {
        return (this.f2460f == 207 || this.p) && !this.f2462h.hasMessages(100);
    }

    public boolean j() {
        return this.f2460f == 203;
    }

    public boolean k() {
        return this.f2460f == 205;
    }

    public boolean l() {
        return this.f2460f == 209;
    }

    public void m() {
        this.t = 0L;
        this.u = System.currentTimeMillis();
    }

    public long n() {
        return this.w;
    }

    public long o() {
        D();
        return this.t;
    }

    public long p() {
        if (this.u > 0) {
            this.t += System.currentTimeMillis() - this.u;
            this.u = System.currentTimeMillis();
        }
        return this.t;
    }

    @SuppressLint({"unused"})
    public d(Handler handler, int i2) {
        this.f2455a = null;
        boolean z = false;
        this.f2456b = false;
        this.f2457c = false;
        this.f2460f = 201;
        this.f2461g = -1L;
        this.f2465k = 0;
        this.n = m1580("乣").intern();
        this.q = new Object();
        this.r = null;
        this.s = false;
        this.t = 0L;
        this.u = 0L;
        this.v = 0L;
        this.w = 0L;
        this.x = false;
        this.f2465k = 0;
        this.f2463i = handler;
        HandlerThread handlerThread = new HandlerThread(m1580("丅ⱊ苌ﾚ丼Ɱ苉ﾑ串ⱄ苍ﾍ").intern());
        handlerThread.start();
        this.f2462h = new ai(handlerThread.getLooper(), this);
        this.x = Build.VERSION.SDK_INT >= 17 ? true : z;
        q();
    }

    public void b() {
        this.f2462h.removeMessages(100);
        this.p = true;
        this.f2462h.sendEmptyMessage(101);
        D();
    }

    public void c() {
        this.f2460f = 203;
        D();
        z();
        if (this.f2462h != null) {
            try {
                b(m1580("両ⱆ苄ﾚ串ⱐ苍").intern());
                this.f2462h.removeCallbacksAndMessages(null);
                if (this.f2455a != null) {
                    this.f2459e = true;
                    this.f2462h.sendEmptyMessage(103);
                }
            } catch (Throwable th) {
                t();
                s.a(m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern(), m1580("両ⱆ苄ﾚ串ⱐ苍\uffdf丶ⱑ苚ﾐ両Ⱉ芈").intern(), th);
            }
        }
    }

    public MediaPlayer a() throws Throwable {
        c cVar = this.f2455a;
        if (cVar != null) {
            return ((b) cVar).e();
        }
        return null;
    }

    public void a(boolean z, long j2, boolean z2) {
        String intern = m1580("丧ⱂ苏ﾠ严ⱊ苌ﾚ丼ⱼ苘ﾓ串ⱚ").intern();
        s.b(intern, m1580("丈ⱕ苁ﾛ丶ⱌ苵\uffdf丞ⱆ苌ﾖ串ⱳ苄ﾞ个ⱆ苚ﾯ両ⱌ苐ﾆ买ⱐ苜ﾞ両ⱗ芈ﾙ为ⱑ苛ﾋ一ⱆ苍ﾔ万ⱌ苸ﾐ丠ⱊ苜ﾖ丼ⱍ芕").intern() + j2 + m1580("乿ⱅ苁ﾍ丠ⱗ苸ﾓ串ⱚ芈ￅ").intern() + z + m1580("乿ⱊ苛ﾯ串ⱖ苛ﾚ东ⱗ苀ﾚ両Ɱ苝ﾌ为ⱀ苾ﾐ丿ⱖ苅ﾚ乮").intern() + z2);
        this.p = false;
        if (!z2) {
            if (this.f2455a != null) {
                a(true);
            }
        } else if (this.f2455a != null) {
            a(false);
        }
        if (z) {
            r();
            this.f2461g = j2;
            return;
        }
        C();
        c cVar = this.f2455a;
        if (cVar != null) {
            try {
                if (j2 <= cVar.i()) {
                    j2 = this.f2455a.i();
                }
                this.f2461g = j2;
            } catch (Throwable th) {
                s.b(intern, m1580("丈ⱕ苁ﾛ丶ⱌ苵\uffdf丞ⱆ苌ﾖ串ⱳ苄ﾞ个ⱆ苚ﾯ両ⱌ苐ﾆ买ⱐ苜ﾞ両ⱗ芈\uffdf丶ⱑ苚ﾐ両Ⱉ芈ﾘ丶ⱗ苫ﾊ両ⱑ苍ﾑ丧ⱳ苇ﾌ为ⱗ苁ﾐ丽Ⰳ芒").intern() + th.toString());
            }
        }
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.1
            /* renamed from: ًًًًٌٌَََُُُِِّّْْْْٜٜٕٕٟٕٗ٘ٞٓٛٔٞٞٛٝٚٙٚٙ  reason: not valid java name and contains not printable characters */
            private static String m1581(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 20904));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 30507));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 57777));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍََُُِِِّْٟٟٕٕٕٕٜٟٟٓٙٛٚٛٛٚٔٞٞٔٞٗٓٞٚٔ  reason: not valid java name and contains not printable characters */
            private static int m1582(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 695854889;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f2462h.sendEmptyMessageDelayed(100, 0L);
                s.b(m1581("凜睊\ue1d6ﾠ凞睂\ue1d5ﾚ凇睴\ue1c1ﾓ凉睒").intern(), m1581("凳睝\ue1d8ﾛ凍睄\ue1ec\uffdf凥睎\ue1d5ﾖ凉睻\ue1ddﾞ凑睎\ue1c3ﾯ凚睄\ue1c9ﾆ冋睘\ue1c5ﾞ凚睟\ue191ﾑ凇睟\ue191ﾙ凁睙\ue1c2ﾋ冈睛\ue1ddﾞ凑看\ue190\uffdf凛睎\ue1dfﾛ凥睘\ue1d6\uffdf内眆\ue18f\uffdf凧睻\ue1eeﾬ凼睪\ue1e3ﾫ冈眇\ue191ﾉ凁睏\ue1d4ﾐ冈睘\ue1c5ﾞ凚睟\ue191ﾋ凇看\ue1c1ﾓ凉睒\ue191\uffde").intern());
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.d
    public boolean b(c cVar, int i2, int i3) {
        s.e(m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern(), m1580("两ⱋ苉ﾋ乿ⱆ苐ﾋ両ⱂ芒").intern() + i2 + m1580("乿").intern() + i3);
        if (this.f2455a != cVar) {
            return false;
        }
        Handler handler = this.f2463i;
        if (handler != null) {
            handler.obtainMessage(304, i2, i3).sendToTarget();
            if (i3 == -1004) {
                this.f2463i.obtainMessage(303, i2, i3).sendToTarget();
            }
        }
        b(i2, i3);
        return false;
    }

    private void b(int i2, int i3) {
        if (i2 == 701) {
            D();
            this.v = SystemClock.elapsedRealtime();
        } else if (i2 == 702) {
            if (this.u <= 0) {
                this.u = System.currentTimeMillis();
            }
            if (this.v > 0) {
                this.w += SystemClock.elapsedRealtime() - this.v;
                this.v = 0L;
            }
        } else if (this.x && i2 == 3 && this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.f
    public void c(c cVar) {
        Handler handler = this.f2463i;
        if (handler != null) {
            handler.sendEmptyMessage(306);
        }
    }

    public void a(final long j2) {
        D();
        int i2 = this.f2460f;
        if (i2 == 207 || i2 == 206 || i2 == 209) {
            b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.4
                /* renamed from: ًٌٍَِّّْْٟٕٕٜٖٕٟ٘ٙٝٞٚٞٔٛٞٝ٘ٞٛٚٛٝ٘ٗ٘ٓٝٝٝٓ  reason: not valid java name and contains not printable characters */
                private static int m1587(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 1884926968;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٌٍََُُُُُُّّْٟٕٕٖٟٚٚٗٙٙٞٗٙ٘ٙٝٔٔٓٓٞٞٔ  reason: not valid java name and contains not printable characters */
                private static String m1588(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 5038));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 920));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 49656));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f2462h != null) {
                        d.this.f2462h.obtainMessage(106, Long.valueOf(j2)).sendToTarget();
                    }
                }
            });
        }
    }

    public void a(final SurfaceTexture surfaceTexture) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.5
            /* renamed from: ًًٌٍٍٍٍٍَََُّّّْْْٖٜٕٕٜٟٟٖٝٛٔٛٚٙٔٝٞٗٝٛٔٝ  reason: not valid java name and contains not printable characters */
            private static int m1589(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1838730589);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌُُُّّّْْْْْٜٜٜٟٕٟٛٝٝٓٗٝٓٛٛ٘ٝٗ٘ٞٔٛٓٗٝٚ  reason: not valid java name and contains not printable characters */
            private static String m1590(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 16474));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 2691));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 14270));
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
                d.this.q();
                if (d.this.f2462h != null) {
                    d.this.f2462h.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.e
    public void b(c cVar) {
        this.f2460f = 205;
        if (this.p) {
            this.f2462h.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.8
                /* renamed from: ٍٍٍََََََِِِِّْٖٕٟٕٜٜٝٝٓٗٚٝٓٙٓٙٓٔٚٚٞٙٛٞٓ  reason: not valid java name and contains not printable characters */
                private static int m1595(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1780954799;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٍٍُُِِّْْْٟٖٟٖٕٖٜٜٔٔٞٝٓٙٙٗٛٚٔٞٓٛٞٓٔ  reason: not valid java name and contains not printable characters */
                private static String m1596(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 32984));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24745));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 23133));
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
                    try {
                        d.this.f2455a.h();
                        d.this.f2460f = 207;
                        d.this.p = false;
                    } catch (Throwable th) {
                        s.a(m1596("肋惺娐ﾚ肼惀娼ﾯ肴惈娤ﾚ肏惛娼ﾏ肨惌娯").intern(), m1596("肷惇娍ﾍ肽惙娼ﾍ肽惍婽ﾚ肪惛娲ﾍ胢悉").intern(), th);
                    }
                }
            });
        } else {
            Handler handler = this.f2462h;
            handler.sendMessage(handler.obtainMessage(100, -1, -1));
        }
        o.delete(this.f2465k);
        Handler handler2 = this.f2463i;
        if (handler2 != null) {
            handler2.sendEmptyMessage(305);
        }
        v();
    }

    public void a(final SurfaceHolder surfaceHolder) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.6
            /* renamed from: ًًٌٌٌٍٍٍَِِِّْٖٖٜٕٖٕٖٕٟٓٙٝٗٔٓٓٔٝٛٚٛٙٓٓٚ٘  reason: not valid java name and contains not printable characters */
            private static int m1591(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 99618052;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍُُِِّْْْٜٜٕٜٖٕٕٕٜٜٟٓٞٚٛٞٙٓٞٚ٘ٛٞٚٙٔٓ  reason: not valid java name and contains not printable characters */
            private static String m1592(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 62974));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 38050));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64788));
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
                d.this.q();
                if (d.this.f2462h != null) {
                    d.this.f2462h.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void a(final a aVar) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.d.7
            /* renamed from: ًٌٍٍٍٍٍٍَََُِِّّّْْٟٖٟٞ٘ٞٝ٘٘ٓٚٔٔٛٔٙٞٗٗٔٞ  reason: not valid java name and contains not printable characters */
            private static int m1593(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 769894147;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍََُُُُُِِّْٖٟٕٕٕٟٖٟٕٓٚٞٛٚٔٙ٘ٗٗٝٚٗٞ  reason: not valid java name and contains not printable characters */
            private static String m1594(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 55329));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 29143));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 44805));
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
                d.this.q();
                if (d.this.f2462h != null) {
                    d.this.f2462h.obtainMessage(107, aVar).sendToTarget();
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:137:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.os.Message r18) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.video.b.d.a(android.os.Message):void");
    }

    private void b(Runnable runnable) {
        if (runnable != null) {
            if (!this.f2459e) {
                runnable.run();
            } else {
                a(runnable);
            }
        }
    }

    private void b(String str) {
        Handler handler = this.f2462h;
        if (handler != null) {
            handler.removeMessages(201);
        }
        synchronized (this.q) {
            if (this.r != null) {
                this.r = null;
            }
        }
    }

    private void a(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.f2455a.a(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void a(int i2, Object obj) {
        if (i2 == 309) {
            B();
        }
        Handler handler = this.f2463i;
        if (handler != null) {
            handler.obtainMessage(i2, obj).sendToTarget();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.a
    public void a(c cVar, int i2) {
        Handler handler;
        if (this.f2455a == cVar && (handler = this.f2463i) != null) {
            handler.obtainMessage(301, Integer.valueOf(i2)).sendToTarget();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.b
    public void a(c cVar) {
        this.f2460f = !this.f2456b ? 209 : 206;
        o.delete(this.f2465k);
        Handler handler = this.f2463i;
        if (handler != null) {
            handler.obtainMessage(302).sendToTarget();
        }
        b(m1580("丰ⱌ苅ﾏ丿ⱆ苜ﾖ丼ⱍ").intern());
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.AbstractC0064c
    public boolean a(c cVar, int i2, int i3) {
        s.e(m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern(), m1580("两ⱋ苉ﾋ乮").intern() + i2 + m1580("丶ⱛ苜ﾍ串Ⱎ").intern() + i3);
        u();
        this.f2460f = 200;
        Handler handler = this.f2463i;
        if (handler != null) {
            handler.obtainMessage(303, i2, i3).sendToTarget();
        }
        Handler handler2 = this.f2462h;
        if (handler2 != null) {
            handler2.removeMessages(108);
            this.f2462h.removeMessages(109);
        }
        if (!this.f2457c) {
            a(k.HTTP_PERM_REDIRECT, Integer.valueOf(i2));
            this.f2457c = true;
        }
        if (a(i2, i3)) {
            t();
        }
        return true;
    }

    private boolean a(int i2, int i3) {
        s.b(m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern(), m1580("东ⱍ苭ﾍ両ⱌ苚\uffdf乾Ⰳ苭ﾍ両ⱌ苚\uffdf丰ⱌ苌ﾚ乩Ⰳ").intern() + i2 + m1580("乳ⱦ苐ﾋ両ⱂ芈ﾜ丼ⱇ苍ￅ乳").intern() + i3);
        boolean z = i2 == -1010 || i2 == -1007 || i2 == -1004 || i2 == -110 || i2 == 100 || i2 == 200;
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    private void a(Runnable runnable) {
        if (this.f2464j == null) {
            this.f2464j = new ArrayList<>();
        }
        this.f2464j.add(runnable);
    }

    private void a(int i2, boolean z) {
        int A;
        if (z && (A = A()) != i2) {
            m = true;
            this.l = A;
        }
        AudioManager audioManager = (AudioManager) n.a().getSystemService(m1580("串ⱖ苌ﾖ丼").intern());
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i2, 0);
        }
    }

    public void a(boolean z) {
        try {
            if (z) {
                this.f2455a.a(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            } else {
                this.f2455a.a(1.0f, 1.0f);
            }
        } catch (Throwable th) {
            s.a(m1580("一Ɒ若ﾚ丷ⱊ苉ﾯ丿ⱂ苑ﾚ丄ⱑ苉ﾏ丣ⱆ苚").intern(), m1580("丠ⱆ苜ﾮ並ⱊ苍ﾋ七ⱏ苉ﾆ乳ⱆ苚ﾍ丼ⱑ芒\uffdf").intern(), th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c.g
    public void a(c cVar, int i2, int i3, int i4, int i5) {
        Handler handler = this.f2463i;
        if (handler != null) {
            handler.obtainMessage(311, i2, i3).sendToTarget();
        }
    }
}
