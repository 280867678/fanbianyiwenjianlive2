package com.bytedance.sdk.openadsdk.core.nativeexpress;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.g.a.b;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ExpressAdLoadManager.java */
/* loaded from: classes.dex */
public class a implements ai.a {

    /* renamed from: k  reason: collision with root package name */
    private static Set<a> f2336k = Collections.synchronizedSet(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    private AdSlot f2337a;

    /* renamed from: c  reason: collision with root package name */
    private Context f2339c;

    /* renamed from: d  reason: collision with root package name */
    private ai f2340d;

    /* renamed from: e  reason: collision with root package name */
    private TTAdNative.NativeExpressAdListener f2341e;

    /* renamed from: g  reason: collision with root package name */
    private List<k> f2343g;

    /* renamed from: h  reason: collision with root package name */
    private List<k> f2344h;

    /* renamed from: i  reason: collision with root package name */
    private AbstractC0063a f2345i;

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f2342f = new AtomicBoolean(false);

    /* renamed from: j  reason: collision with root package name */
    private int f2346j = 5;

    /* renamed from: b  reason: collision with root package name */
    private final o f2338b = n.f();

    /* compiled from: ExpressAdLoadManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0063a {
        /* renamed from: ٌٌٌٌٌٍََُُّْْٖٜٖٖٖٕٜٟٜٟٜٜٔٓٗٓٓ٘ٗ٘ٛٛٞٔٓٓٙ  reason: not valid java name and contains not printable characters */
        private static int m1481(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-47533721);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍََُُّْْٜٕٕٖٖٕٟٖٟٖٟٝٗٛٔٝٝٔٝٔ٘ٙٔٛٔٛٝ٘ٙٓ  reason: not valid java name and contains not printable characters */
        private static String m1482(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51437));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42041));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20388));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(List<k> list);
    }

    private a(Context context) {
        if (context != null) {
            this.f2339c = StubApp.getOrigApplicationContext(context.getApplicationContext());
        } else {
            this.f2339c = n.a();
        }
        try {
            HandlerThread handlerThread = new HandlerThread(m1475("ᘂṴ▤ﾚᘎṰ◻ﾚᘅṳ▤ﾓᘙṡ◭").intern());
            handlerThread.start();
            this.f2340d = new ai(handlerThread.getLooper(), this);
        } catch (Throwable unused) {
            this.f2340d = new ai(Looper.getMainLooper(), this);
        }
        f2336k.add(this);
    }

    private void g() {
        f2336k.remove(this);
    }

    /* renamed from: ًٌٌٌٍٍٍََََِِّٜٕٖٜٖٞٞٔٝٔٚٗٚٗ٘٘ٙٙٓٙٗٞٙٚٓٞ  reason: not valid java name and contains not printable characters */
    private static String m1475(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5750));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7680));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9609));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍُُُِِّّٟٖٜٟٕٕٕٜٕٟٜٙٔٚٝٓٚ٘ٛٛٙ٘ٔٗٓ٘  reason: not valid java name and contains not printable characters */
    private static int m1476(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1103007327;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f2343g != null && this.f2342f.get()) {
            List<k> d2 = d();
            if (d2 == null || d2.size() == 0) {
                this.f2340d.sendEmptyMessageDelayed(3, 0L);
            } else {
                this.f2340d.sendEmptyMessageDelayed(2, 500L);
            }
        }
    }

    private void c() {
        if (this.f2342f.getAndSet(false)) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.a.2
                /* renamed from: ًٍٍٍََََُُِِِِِّٟٖٜٕٜٕٖٜٜٔٞٛٙٓٗٞٓٞٛ٘ٚٙ٘ٙ  reason: not valid java name and contains not printable characters */
                private static String m1479(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 1682));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 59833));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 38313));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٍٍََُُِِّْٖٜٜٕٖٟٕٖٟٓٗٔٓٗٓٚٓٓٚٗٛٙٙٞٗٔٗٓ  reason: not valid java name and contains not printable characters */
                private static int m1480(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 207065295;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.f2344h == null || a.this.f2344h.size() <= 0) {
                        if (a.this.f2341e != null) {
                            a.this.f2341e.onError(108, g.a(108));
                            a.this.a(108);
                        }
                        if (a.this.f2345i != null) {
                            a.this.f2345i.a();
                        }
                    } else {
                        if (a.this.f2341e != null) {
                            ArrayList arrayList = new ArrayList(a.this.f2344h.size());
                            for (k kVar : a.this.f2344h) {
                                arrayList.add(a.this.a(kVar));
                            }
                            if (!arrayList.isEmpty()) {
                                a.this.f2341e.onNativeExpressAdLoad(arrayList);
                            } else {
                                a.this.f2341e.onError(103, g.a(103));
                                a.this.a(103);
                            }
                        }
                        if (a.this.f2345i != null) {
                            a.this.f2345i.a(a.this.f2344h);
                        }
                    }
                    a.this.e();
                }
            });
        }
    }

    private List<k> d() {
        ArrayList arrayList = new ArrayList();
        List<k> list = this.f2343g;
        if (!(list == null || list.size() == 0)) {
            for (k kVar : this.f2343g) {
                if (kVar.T()) {
                    if (this.f2344h == null) {
                        this.f2344h = new ArrayList();
                    }
                    if (!this.f2344h.contains(kVar)) {
                        if (b(kVar)) {
                            this.f2344h.add(kVar);
                        } else {
                            arrayList.add(kVar);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        List<k> list = this.f2343g;
        if (list != null) {
            list.clear();
        }
        List<k> list2 = this.f2344h;
        if (list2 != null) {
            list2.clear();
        }
        f();
        g();
    }

    private void f() {
        String intern = m1475("ᘳṸ◹ﾍᘓṳ◺ﾾᘒṌ◦ﾞᘒṍ◨ﾑᘗṧ◬ﾍ").intern();
        ai aiVar = this.f2340d;
        if (aiVar != null && aiVar.getLooper() != null && this.f2340d.getLooper() != Looper.getMainLooper()) {
            try {
                s.b(intern, m1475("ᘛṌ◦ﾞᘒṁ◭ﾫᘟṭ◬ﾰᘃṴ◁ﾞᘘṤ◥ﾚᘄḠ◦ﾑᘺṯ◦ﾏᘓṲ◘ﾊᘟṴ▧\uffd1ᙘḮ▧\uffd1ᙘḮ▧\uffd1ᙘḮ").intern());
                this.f2340d.getLooper().quit();
            } catch (Throwable th) {
                s.a(intern, m1475("ᘛṌ◦ﾞᘒṁ◭ﾫᘟṭ◬ﾰᘃṴ◁ﾞᘘṤ◥ﾚᘄḠ◦ﾑᘺṯ◦ﾏᘓṲ◘ﾊᘟṴ▩ﾚᘄṲ◦ﾍᙌḠ").intern(), th);
            }
        }
    }

    public static a a(Context context) {
        return new a(context);
    }

    private boolean b(k kVar) {
        p b2 = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b(kVar);
        boolean z = b2 != null && !TextUtils.isEmpty(b2.e());
        if (kVar.r() == null || TextUtils.isEmpty(kVar.r().e())) {
            return z;
        }
        return true;
    }

    public void a(AdSlot adSlot, int i2, @g0 TTAdNative.NativeExpressAdListener nativeExpressAdListener, int i3) {
        a(adSlot, i2, nativeExpressAdListener, null, i3);
    }

    public void a(AdSlot adSlot, int i2, @h0 TTAdNative.NativeExpressAdListener nativeExpressAdListener, @h0 AbstractC0063a aVar, int i3) {
        if (this.f2342f.get()) {
            s.e(m1475("ᘳṸ◹ﾍᘓṳ◺ﾾᘒṌ◦ﾞᘒṍ◨ﾑᘗṧ◬ﾍ").intern(), m1475("ᘓṸ◹ﾍᘓṳ◺\uffdfᘗṤ▩ﾖᘅḠ◥ﾐᘗṤ◠ﾑᘑḮ▧\uffd1").intern());
            return;
        }
        this.f2346j = i2;
        this.f2342f.set(true);
        this.f2337a = adSlot;
        this.f2341e = nativeExpressAdListener;
        this.f2345i = aVar;
        if (i3 <= 0) {
            i3 = c.TRANSFER_TIMEOUT;
        }
        this.f2340d.sendEmptyMessageDelayed(1, i3);
        a(this.f2337a, this.f2341e);
    }

    private void a(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (adSlot != null) {
            l lVar = new l();
            lVar.f2092e = 2;
            this.f2338b.a(adSlot, lVar, this.f2346j, new o.b() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.a.1
                /* renamed from: ٌٍٍَُُّّْْْْٖٜٜٕٖٜٕٖٝٚٞٙٓٛٗٓٔٙٚٙٗٙٞٞٝٚ٘ٓ  reason: not valid java name and contains not printable characters */
                private static String m1477(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 64721));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 20525));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 55243));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٍََُُِّّْْْٟٜٜٟٖٟٖٖٕٟٓٙٔٔٝٚٙٓ٘ٗٞٔٙٗٙ  reason: not valid java name and contains not printable characters */
                private static int m1478(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 436395387;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(int i2, String str) {
                    a.this.a(i2, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.b
                public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                    if (aVar.c() == null || aVar.c().isEmpty()) {
                        a.this.a(-3, g.a(-3));
                        return;
                    }
                    a.this.f2343g = aVar.c();
                    a.this.a();
                    a.this.b();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        List<k> list = this.f2343g;
        if (list != null) {
            for (k kVar : list) {
                if (kVar.T() && kVar.z() != null && !kVar.z().isEmpty()) {
                    for (j jVar : kVar.z()) {
                        if (!TextUtils.isEmpty(jVar.a())) {
                            e.a(this.f2339c).f().a(jVar.a(), b.a(), jVar.b(), jVar.c());
                        }
                    }
                }
                if (kVar.K() == 5 || kVar.K() == 15) {
                    if (!(kVar.t() == null || kVar.t().g() == null)) {
                        int d2 = af.d(kVar.J());
                        if (n.h().a(String.valueOf(d2)) && n.h().o(String.valueOf(d2))) {
                            com.bytedance.sdk.openadsdk.h.f.a.a().a(new com.bytedance.sdk.openadsdk.h.f.b().a(kVar.t().g()).a(204800).b(kVar.t().j()));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        List<k> list = this.f2343g;
        d f2 = d.b().a(this.f2346j).c(this.f2337a.getCodeId()).f((list == null || list.size() <= 0) ? "" : af.h(this.f2343g.get(0).J()));
        f2.b(i2).g(g.a(i2));
        com.bytedance.sdk.openadsdk.f.a.a().h(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str) {
        if (this.f2342f.getAndSet(false)) {
            TTAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2341e;
            if (nativeExpressAdListener != null) {
                nativeExpressAdListener.onError(i2, str);
            }
            AbstractC0063a aVar = this.f2345i;
            if (aVar != null) {
                aVar.a();
            }
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TTNativeExpressAd a(k kVar) {
        int i2 = this.f2346j;
        if (i2 == 1) {
            return new com.bytedance.sdk.openadsdk.core.b.b(this.f2339c, kVar, this.f2337a);
        }
        if (i2 == 2) {
            return new com.bytedance.sdk.openadsdk.core.d.a(this.f2339c, kVar, this.f2337a);
        }
        if (i2 != 5) {
            if (i2 != 9) {
                return null;
            }
            return new i(this.f2339c, kVar, this.f2337a);
        } else if (kVar.t() != null) {
            return new j(this.f2339c, kVar, this.f2337a);
        } else {
            return new g(this.f2339c, kVar, this.f2337a);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 1) {
            this.f2340d.removeCallbacksAndMessages(null);
            c();
        }
        if (message.what == 2) {
            b();
        }
        if (message.what == 3) {
            this.f2340d.removeCallbacksAndMessages(null);
            c();
        }
    }
}
