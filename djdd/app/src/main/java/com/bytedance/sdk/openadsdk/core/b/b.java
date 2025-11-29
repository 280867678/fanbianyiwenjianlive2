package com.bytedance.sdk.openadsdk.core.b;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.a;
import com.bytedance.sdk.openadsdk.core.nativeexpress.h;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* compiled from: TTBannerExpressAdImpl.java */
/* loaded from: classes.dex */
public class b extends h implements ai.a {

    /* renamed from: a  reason: collision with root package name */
    TTDislikeDialogAbstract f1952a;

    /* renamed from: b  reason: collision with root package name */
    private a f1953b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1954c;

    /* renamed from: d  reason: collision with root package name */
    private k f1955d;

    /* renamed from: f  reason: collision with root package name */
    private AdSlot f1956f;

    /* renamed from: g  reason: collision with root package name */
    private TTNativeExpressAd.ExpressAdInteractionListener f1957g;

    /* renamed from: h  reason: collision with root package name */
    private TTAppDownloadListener f1958h;

    /* renamed from: i  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.dislike.b f1959i;

    /* renamed from: j  reason: collision with root package name */
    private a f1960j;

    /* renamed from: k  reason: collision with root package name */
    private ai f1961k;
    private int l;
    private TTAdDislike.DislikeInteractionCallback m;
    private Context n;
    private String o = m1267("菹\ue444鍎ﾑ菾\ue457鍿ﾞ菿").intern();

    public b(Context context, k kVar, AdSlot adSlot) {
        this.f1954c = context;
        this.f1955d = kVar;
        this.f1956f = adSlot;
        this.f1953b = new a(context, kVar, adSlot);
        b(this.f1953b.c(), this.f1955d);
    }

    /* renamed from: ًٌٌٌٌٍٍََََِّْْْٜٖٟٕٟٝٝٙ٘ٗ٘ٛٚٝ٘ٝٝٞ٘ٚٞٓٓٔ  reason: not valid java name and contains not printable characters */
    private static String m1267(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33691));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58405));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37664));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٍٍَُُِِّّّّّّْْٖٜٕٟٗٔٞٓ٘ٝٙٙ٘ٚٞٝٙٚ  reason: not valid java name and contains not printable characters */
    private static int m1268(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1798413207);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void destroy() {
        a aVar = this.f1953b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public View getExpressAdView() {
        return this.f1953b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public List<FilterWord> getFilterWords() {
        k kVar = this.f1955d;
        if (kVar == null) {
            return null;
        }
        return kVar.L();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public int getImageMode() {
        k kVar = this.f1955d;
        if (kVar == null) {
            return -1;
        }
        return kVar.K();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public int getInteractionType() {
        k kVar = this.f1955d;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1955d;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void render() {
        this.f1953b.a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDislikeCallback(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (dislikeInteractionCallback != null && activity != null) {
            this.m = dislikeInteractionCallback;
            a(activity, dislikeInteractionCallback);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDislikeDialog(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        if (tTDislikeDialogAbstract == null) {
            s.b(m1267("菿\ue44c鍁ﾓ菴\ue442錀ﾖ菨\ue405鍎ﾊ菷\ue449錌\uffdf菫\ue449鍅ﾞ菨\ue440錀ﾜ菳\ue440鍃ﾔ").intern());
            return;
        }
        this.f1952a = tTDislikeDialogAbstract;
        tTDislikeDialogAbstract.setMaterialMeta(this.f1955d);
        a aVar = this.f1953b;
        if (aVar != null && aVar.c() != null) {
            this.f1953b.c().setOuterDislike(tTDislikeDialogAbstract);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        this.f1958h = tTAppDownloadListener;
        a aVar = this.f1960j;
        if (aVar != null) {
            aVar.a(this.f1958h);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setExpressInteractionListener(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.f1957g = expressAdInteractionListener;
        this.f1953b.a(expressAdInteractionListener);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setSlideIntervalTime(int i2) {
        if (i2 > 0) {
            this.o = m1267("菨\ue449鍉ﾛ菾\ue47a鍂ﾞ菵\ue44b鍅ﾍ菄\ue444鍄").intern();
            b(this.f1953b.c(), this.f1955d);
            this.f1953b.a(1000);
            if (i2 < 30000) {
                i2 = 30000;
            } else if (i2 > 120000) {
                i2 = 120000;
            }
            this.l = i2;
            this.f1961k = new ai(Looper.getMainLooper(), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ai aiVar = this.f1961k;
        if (aiVar != null) {
            aiVar.removeCallbacksAndMessages(null);
        }
    }

    private void c() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.a.a(this.f1954c).a(this.f1956f, 1, null, new a.AbstractC0063a() { // from class: com.bytedance.sdk.openadsdk.core.b.b.2
            /* renamed from: ًٌٍٍََُُّّّٖٕٜٟٜٖٖٟٕٟٟٗٙٓٙٔٚٚٗٗٝٗٚٝٓٚٙٙٗ  reason: not valid java name and contains not printable characters */
            private static int m1271(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1518101678;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍٍٍَُُُِِِّْْٜٖٕٟٝٔ٘ٓٙٛٔٝٔٔٙٔ٘ٝٙٚٝ  reason: not valid java name and contains not printable characters */
            private static String m1272(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 41123));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 64705));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 52303));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.a.AbstractC0063a
            public void a(List<k> list) {
                k kVar = list == null ? null : list.get(0);
                b.this.f1953b.a(kVar, b.this.f1956f);
                b.this.b(kVar);
                b.this.f1953b.e();
                b.this.a();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.a.AbstractC0063a
            public void a() {
                b.this.a();
            }
        }, c.TRANSFER_TIMEOUT);
    }

    private void a(Activity activity, TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (this.f1959i == null) {
            this.f1959i = new com.bytedance.sdk.openadsdk.dislike.b(activity, this.f1955d);
        }
        this.n = activity;
        this.f1959i.setDislikeInteractionCallback(dislikeInteractionCallback);
        a aVar = this.f1953b;
        if (aVar != null && aVar.c() != null) {
            this.f1953b.c().setDislike(this.f1959i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setExpressInteractionListener(TTNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f1957g = adInteractionListener;
        this.f1953b.a(adInteractionListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(@g0 k kVar) {
        if (this.f1953b.d() != null && this.f1953b.f()) {
            a(this.f1953b.d(), kVar);
            b(this.f1953b.d(), kVar);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void b(@g0 NativeExpressView nativeExpressView, @g0 final k kVar) {
        if (nativeExpressView != null && kVar != null) {
            this.f1955d = kVar;
            this.f1960j = a(kVar);
            com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = this.f1960j;
            if (aVar != null) {
                aVar.b();
                if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                    this.f1960j.a((Activity) nativeExpressView.getContext());
                }
            }
            d.a(kVar);
            EmptyView a2 = a(nativeExpressView);
            if (a2 == null) {
                a2 = new EmptyView(this.f1954c, nativeExpressView);
                nativeExpressView.addView(a2);
            }
            com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = this.f1960j;
            if (aVar2 != null) {
                aVar2.a(a2);
            }
            a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.core.b.b.1
                /* renamed from: ًًًًٌٍٍٍٍَِّّّْْٖٖٕٕٕٜٜ٘ٚٔٔٓٓٔٓٓ٘ٔ٘ٚٗٔٞ٘  reason: not valid java name and contains not printable characters */
                private static String m1269(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 4366));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 40290));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 17499));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌَُُِّّّْْٖٖٜٖٕٜٖٟٖٞٞ٘ٝٗٓٞٓٓ٘٘ٚٙٓٔٔٓٛٔٝ  reason: not valid java name and contains not printable characters */
                private static int m1270(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-272790811);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(boolean z) {
                    s.b(m1269("ᅭ鴊䐾ﾜᅥ鴵䐾ﾝᅘ鴋䐾ﾈᅇ鴑䐏ﾍᅯ鴌䐨ﾏᅯ鴐䐾ﾑᅺ").intern(), m1269("ᅚ鴣䐜ￂ").intern() + b.this.o + m1269("ᄢ鴍䐵ﾨᅧ鴌䐿ﾐᅹ鴤䐴ﾜᅻ鴑䐘ﾗᅯ鴌䐼ﾚᅪ鵌䑵\uffd1ᄠ鴊䐺ﾌᅙ鴋䐵ﾛᅡ鴕䐝ﾐᅭ鴗䐨ￂ").intern() + z);
                    if (b.this.f1960j != null) {
                        if (z) {
                            if (b.this.f1960j != null) {
                                b.this.f1960j.b();
                            }
                        } else if (b.this.f1960j != null) {
                            b.this.f1960j.c();
                        }
                    }
                    String intern = m1269("ᅚ鴶䐙ﾞᅠ鴌䐾ﾍᅋ鴚䐫ﾍᅫ鴑䐨ﾾᅪ").intern();
                    if (z) {
                        b.this.a();
                        s.b(intern, m1269("銹싵㕽轆\uee02쉢ᶐ瑞瓸").intern());
                        return;
                    }
                    s.b(intern, m1269("䠿컙㕽轆\uee02촾⼹瑞瓸").intern());
                    b.this.b();
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void b() {
                    if (b.this.f1960j != null) {
                        b.this.f1960j.d();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a() {
                    if (b.this.f1960j != null) {
                        b.this.f1960j.a();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(View view) {
                    s.b(m1269("ᅚ鴶䐙ﾞᅠ鴌䐾ﾍᅋ鴚䐫ﾍᅫ鴑䐨ﾾᅪ").intern(), m1269("ᅋ鴚䐫ﾍᅫ鴑䐨ﾩᅧ鴇䐬\uffdfᅝ鴪䐔ﾨ").intern());
                    d.a(b.this.f1954c, kVar, b.this.o, (Map<String, Object>) null);
                    if (b.this.f1957g != null) {
                        b.this.f1957g.onAdShow(view, kVar.v());
                    }
                    if (kVar.O()) {
                        af.a(kVar, view);
                    }
                    b.this.a();
                    if (!(b.this.f2362e.getAndSet(true) || b.this.f1953b == null || b.this.f1953b.c() == null)) {
                        ag.a(b.this.f1954c, b.this.f1955d, b.this.o, b.this.f1953b.c().getWebView());
                    }
                    if (b.this.f1953b != null && b.this.f1953b.c() != null) {
                        b.this.f1953b.c().h();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.nativeexpress.c cVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.c(this.f1954c, kVar, this.o, 2);
            cVar.a(nativeExpressView);
            cVar.a(this.f1960j);
            nativeExpressView.setClickListener(cVar);
            com.bytedance.sdk.openadsdk.core.nativeexpress.b bVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(this.f1954c, kVar, this.o, 2);
            bVar.a(nativeExpressView);
            bVar.a(this.f1960j);
            nativeExpressView.setClickCreativeListener(bVar);
            com.bytedance.sdk.openadsdk.downloadnew.core.a aVar3 = this.f1960j;
            if (aVar3 != null) {
                aVar3.a(this.f1958h);
            }
            a2.setNeedCheckingShow(true);
        }
    }

    private com.bytedance.sdk.openadsdk.downloadnew.core.a a(k kVar) {
        if (kVar.v() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1954c, kVar, this.o);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        ai aiVar = this.f1961k;
        if (aiVar != null) {
            aiVar.removeCallbacksAndMessages(null);
            this.f1961k.sendEmptyMessageDelayed(112201, this.l);
        }
    }

    private void a(@g0 NativeExpressView nativeExpressView, @g0 k kVar) {
        if (nativeExpressView != null && kVar != null) {
            if (this.m != null) {
                this.f1959i.a(kVar);
                if (nativeExpressView != null) {
                    nativeExpressView.setDislike(this.f1959i);
                }
            }
            TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f1952a;
            if (tTDislikeDialogAbstract != null) {
                tTDislikeDialogAbstract.setMaterialMeta(kVar);
                if (nativeExpressView != null) {
                    nativeExpressView.setOuterDislike(this.f1952a);
                }
            }
        }
    }

    private EmptyView a(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 112201) {
            c();
        }
    }
}
