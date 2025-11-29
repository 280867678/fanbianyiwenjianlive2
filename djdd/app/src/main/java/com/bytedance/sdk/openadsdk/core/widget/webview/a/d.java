package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.i;
import d.c.b.a.b.j;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TmplDiffManager.java */
/* loaded from: classes.dex */
public class d implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    private static volatile d f2858a;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f2860c;

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f2859b = Executors.newSingleThreadExecutor();

    /* renamed from: d  reason: collision with root package name */
    private final AtomicLong f2861d = new AtomicLong(n.h().j() * 1000);

    private d() {
        HandlerThread handlerThread = new HandlerThread(m1883("맨䪾쓄ﾓ맸䪺쓒ﾙ맱䪲쓚ﾞ맛䪶쓆ￒ맨䪻쓆ﾚ망䪷").intern());
        handlerThread.start();
        this.f2860c = new Handler(handlerThread.getLooper(), this);
        this.f2860c.sendEmptyMessage(1);
    }

    private void c() {
        JSONObject b2;
        List<p> b3 = c.a().b();
        if (!b3.isEmpty()) {
            for (p pVar : b3) {
                if (!TextUtils.isEmpty(pVar.d()) && (b2 = b(pVar.d())) != null) {
                    String optString = b2.optString(m1883("맑䪷쒁").intern());
                    String optString2 = b2.optString(m1883("맊䪶쓆ﾌ맕䪼쓚").intern());
                    String optString3 = b2.optString(m1883("맘䪲쓀ﾞ").intern());
                    if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3) && !optString.equals(pVar.c())) {
                        pVar.c(optString).e(optString3);
                        if (f.b(optString2)) {
                            pVar.f(optString2);
                            b.a().a(true);
                        }
                        c.a().a(pVar);
                    }
                }
            }
        }
    }

    /* renamed from: ًًًٍٍََََُِِْْْٜٖٖٜٟٖٓٚٛٔٚٞٝٝ٘ٔٓٝٞٓٔٚٓٝٓ  reason: not valid java name and contains not printable characters */
    private static String m1883(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47548));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19155));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50356));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍَََُُِّّّّّْٜٟٖٖٕٕٕٟٝٙٚٝٗٗٓٗٓٗٙ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m1884(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1606896352;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        long j2 = n.h().j() * 1000;
        if (this.f2861d.get() != j2) {
            this.f2860c.removeMessages(1);
            this.f2861d.set(j2);
            this.f2860c.sendEmptyMessage(1);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message != null && message.what == 1) {
            c();
            this.f2860c.sendEmptyMessageDelayed(1, this.f2861d.get());
        }
        return true;
    }

    public static d a() {
        if (f2858a == null) {
            synchronized (d.class) {
                if (f2858a == null) {
                    f2858a = new d();
                }
            }
        }
        return f2858a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject b(String str) {
        i a2 = i.a();
        new j(0, str, a2).setShouldCache(false).build(e.a(n.a()).d());
        try {
            d.c.b.a.e.p b2 = a2.get();
            if (b2 == null || !b2.a() || b2.f7462a == 0) {
                return null;
            }
            return new JSONObject((String) b2.f7462a);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public p a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return c.a().a(str);
    }

    public void a(k kVar) {
        if (kVar != null && kVar.r() != null) {
            String b2 = kVar.r().b();
            String d2 = kVar.r().d();
            String c2 = kVar.r().c();
            int d3 = af.d(kVar.J());
            m c3 = m.a().a(b2).b(c2).c(d2);
            a(c3, d3 + "");
        }
    }

    public synchronized void a(m mVar, final String str) {
        if (mVar != null) {
            final String str2 = mVar.f2284a;
            final String str3 = mVar.f2286c;
            final String str4 = mVar.f2285b;
            if (TextUtils.isEmpty(str)) {
                str = h.b().d();
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str2)) {
                this.f2859b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.d.1
                    /* renamed from: ًًٍٍُُِِِّّّّْٟٖٕٕٟٟٟٕ٘ٓٚٙٔٚ٘ٝٗ٘ٞٞٚٞٓٛٙٞ  reason: not valid java name and contains not printable characters */
                    private static String m1885(String str5) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str5.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 2513));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 47336));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 7107));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٍُُُُُِِّّّْْٖٟ٘ٗٞٛٞٓ٘ٔ٘ٔٓٝٝٛٗٚٙ٘ٛٛٝ  reason: not valid java name and contains not printable characters */
                    private static int m1886(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-2058387601);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject b2;
                        p a2 = d.this.a(str2);
                        if ((a2 == null || !str4.equals(a2.c())) && (b2 = d.this.b(str3)) != null) {
                            String optString = b2.optString(m1885("়뢌\u1bf6").intern());
                            String optString2 = b2.optString(m1885("ধ뢍᮱ﾌস뢇ᮭ").intern());
                            String optString3 = b2.optString(m1885("\u09b5뢉᮷ﾞ").intern());
                            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                                p f2 = new p().a(str).b(str2).c(optString).d(str3).e(optString3).f(optString2);
                                if (f.b(optString2)) {
                                    f2.f(optString2);
                                    b.a().a(true);
                                }
                                c.a().a(f2);
                            }
                        }
                    }
                });
            }
        }
    }

    public void a(Set<String> set) {
        try {
            c.a().a(set);
        } catch (Throwable unused) {
        }
    }
}
