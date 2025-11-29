package com.bytedance.sdk.openadsdk.component.banner;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTBannerAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.component.banner.b;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.a.b;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* compiled from: TTBannerAdImpl.java */
/* loaded from: classes.dex */
public class e implements TTBannerAd, ai.a {

    /* renamed from: a  reason: collision with root package name */
    private final d f1788a;

    /* renamed from: b  reason: collision with root package name */
    private final a f1789b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1790c;

    /* renamed from: d  reason: collision with root package name */
    private ai f1791d;

    /* renamed from: e  reason: collision with root package name */
    private int f1792e;

    /* renamed from: f  reason: collision with root package name */
    private k f1793f;

    /* renamed from: g  reason: collision with root package name */
    private TTBannerAd.AdInteractionListener f1794g;

    /* renamed from: h  reason: collision with root package name */
    private TTAppDownloadListener f1795h;

    /* renamed from: i  reason: collision with root package name */
    private b f1796i;

    /* renamed from: j  reason: collision with root package name */
    private final b f1797j;

    /* renamed from: k  reason: collision with root package name */
    private a f1798k;
    private String l = m1159("甈䎡蜽ﾑ甏䎲蜌ﾞ甎").intern();
    private AdSlot m;

    public e(Context context, a aVar, AdSlot adSlot) {
        this.f1790c = context;
        this.f1789b = aVar;
        this.m = adSlot;
        this.f1793f = aVar.b();
        this.f1788a = new d(context);
        this.f1797j = b.a(this.f1790c);
        a(this.f1788a.b(), aVar);
    }

    /* renamed from: ٍَََِِِّّّّّْْٕٟٖٖٕٜٖٖٟٖٜٜٖٝٙٞٓٙ٘ٔٝٙٗٓٞٝ  reason: not valid java name and contains not printable characters */
    private static String m1159(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30058));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17344));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34643));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌَِّّْٟٖٟٕٕٕٟٛٝٗٚ٘ٞٗٝٛٛٙ٘ٗٝٓٚٛٞ٘٘ٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1160(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1518479790);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public View getBannerView() {
        return this.f1788a;
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public TTAdDislike getDislikeDialog(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (dislikeInteractionCallback == null) {
            return null;
        }
        b(dislikeInteractionCallback);
        return this.f1796i;
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public int getInteractionType() {
        k kVar = this.f1793f;
        if (kVar == null) {
            return -1;
        }
        return kVar.v();
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public Map<String, Object> getMediaExtraInfo() {
        k kVar = this.f1793f;
        if (kVar != null) {
            return kVar.R();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public void setBannerInteractionListener(TTBannerAd.AdInteractionListener adInteractionListener) {
        this.f1794g = adInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public void setDownloadListener(TTAppDownloadListener tTAppDownloadListener) {
        this.f1795h = tTAppDownloadListener;
        a aVar = this.f1798k;
        if (aVar != null) {
            aVar.a(this.f1795h);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public void setShowDislikeIcon(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (dislikeInteractionCallback != null) {
            a(dislikeInteractionCallback);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTBannerAd
    public void setSlideIntervalTime(int i2) {
        if (i2 > 0) {
            this.l = m1159("甙䎬蜺ﾛ甏䎟蜱ﾞ甄䎮蜶ﾍ电䎡蜷").intern();
            a(this.f1788a.b(), this.f1789b);
            this.f1788a.a();
            this.f1788a.a(1000);
            if (i2 < 30000) {
                i2 = 30000;
            } else if (i2 > 120000) {
                i2 = 120000;
            }
            this.f1792e = i2;
            this.f1791d = new ai(Looper.getMainLooper(), this);
        }
    }

    private void b(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        if (this.f1796i == null) {
            this.f1796i = new b(this.f1790c, this.f1793f);
        }
        this.f1796i.setDislikeInteractionCallback(dislikeInteractionCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        ai aiVar = this.f1791d;
        if (aiVar != null) {
            aiVar.removeCallbacksAndMessages(null);
        }
    }

    private void a(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        b(dislikeInteractionCallback);
        this.f1788a.a(this.f1796i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ai aiVar = this.f1791d;
        if (aiVar != null) {
            aiVar.removeCallbacksAndMessages(null);
            this.f1791d.sendEmptyMessageDelayed(1, this.f1792e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 1) {
            a();
        }
    }

    private void a() {
        this.f1797j.a(this.m, new b.a() { // from class: com.bytedance.sdk.openadsdk.component.banner.e.1
            /* renamed from: ًًًٌٌٌٍَََُُِِّْْْْٖٕٖٜٖ٘ٓٝٙٝٗٝٔٝٔ٘ٙٔٞٞ٘  reason: not valid java name and contains not printable characters */
            private static int m1161(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-413369650);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍٍَُُِِِِّْٜٕٕٟٟٕٟٚٙٔٝٚٚٞٝ٘ٗٓٔٔٛٗ٘ٞ  reason: not valid java name and contains not printable characters */
            private static String m1162(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24472));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 32382));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 21004));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.component.banner.b.a
            public void a(@g0 a aVar) {
                e.this.a(aVar);
                e.this.f1788a.e();
                e.this.b();
            }

            @Override // com.bytedance.sdk.openadsdk.component.banner.b.a
            public void a() {
                e.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@g0 a aVar) {
        if (this.f1788a.c() != null && !this.f1788a.f()) {
            a(this.f1788a.c(), aVar);
        }
    }

    private a a(k kVar) {
        if (kVar.v() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1790c, kVar, this.l);
        }
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void a(@g0 c cVar, @g0 a aVar) {
        cVar.a(aVar.a());
        final k b2 = aVar.b();
        this.f1793f = b2;
        this.f1796i = new com.bytedance.sdk.openadsdk.dislike.b(this.f1790c, this.f1793f);
        cVar.a(b2);
        this.f1798k = a(b2);
        a aVar2 = this.f1798k;
        if (aVar2 != null) {
            aVar2.b();
            if (cVar.getContext() != null && (cVar.getContext() instanceof Activity)) {
                this.f1798k.a((Activity) cVar.getContext());
            }
        }
        d.a(b2);
        EmptyView a2 = a(cVar);
        if (a2 == null) {
            a2 = new EmptyView(this.f1790c, cVar);
            cVar.addView(a2);
        }
        a aVar3 = this.f1798k;
        if (aVar3 != null) {
            aVar3.a(a2);
        }
        a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.component.banner.e.2
            /* renamed from: ٌٌٌٌٌََََِْْٖٕٖٖٜٟٖٖٜٜٔٓٙٝ٘ٓ٘ٚٚٛٓٝٝٝٓٞٛٚ  reason: not valid java name and contains not printable characters */
            private static int m1163(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-512398738);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌَُُِٟٕٜٕٕٕٟٜٖٖٞٙٓٛٞٓ٘٘ٔٛٗ٘ٓٓٛٗٚ٘ٔٝ  reason: not valid java name and contains not printable characters */
            private static String m1164(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 38932));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 58077));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 164));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(boolean z) {
                if (e.this.f1798k != null) {
                    if (z) {
                        if (e.this.f1798k != null) {
                            e.this.f1798k.b();
                        }
                    } else if (e.this.f1798k != null) {
                        e.this.f1798k.c();
                    }
                }
                String intern = m1164("顀\ue289æﾞ顺\ue2b3Áﾍ顕\ue2b9").intern();
                if (z) {
                    e.this.b();
                    s.b(intern, m1164("ᮣ뵊熂轆朘뷝奯瑞\ufde2").intern());
                    return;
                }
                s.b(intern, m1164("섥녦熂轆朘늁毆瑞\ufde2").intern());
                e.this.c();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void b() {
                e.this.c();
                if (e.this.f1798k != null) {
                    e.this.f1798k.d();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a() {
                if (e.this.f1798k != null) {
                    e.this.f1798k.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
            public void a(View view) {
                e.this.b();
                s.b(m1164("顀\ue289æﾞ顺\ue2b3Áﾍ顕\ue2b9").intern(), m1164("顖\ue29cêﾱ顑\ue28f\u0084ﾬ顜\ue292ó").intern());
                d.a(e.this.f1790c, b2, e.this.l, (Map<String, Object>) null);
                if (e.this.f1794g != null) {
                    e.this.f1794g.onAdShow(view, b2.v());
                }
                if (b2.O()) {
                    af.a(b2, view);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.a.a aVar4 = new com.bytedance.sdk.openadsdk.core.a.a(this.f1790c, b2, this.l, 2);
        aVar4.a(cVar);
        aVar4.b(this.f1788a.d());
        aVar4.a(this.f1798k);
        aVar4.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.component.banner.e.3
            /* renamed from: ًًًًًٌٍٍَُُُِِّّْْْٜٕٟٕٟٜٕٕٖٟٖ٘ٞٚٙٙٝٛٚٞ٘  reason: not valid java name and contains not printable characters */
            private static int m1165(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1472263879;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍَُِّّْٟٟٜٖٕٕٜٖٝٚٚٔٛٝٙٓٛٔٛٗ٘ٙٗٝٔٓٝٗٚٔ  reason: not valid java name and contains not printable characters */
            private static String m1166(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14040));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 29129));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32536));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.a.b.a
            public void a(View view, int i2) {
                if (e.this.f1794g != null) {
                    e.this.f1794g.onAdClicked(view, i2);
                }
            }
        });
        cVar.setOnClickListener(aVar4);
        cVar.setOnTouchListener(aVar4);
        a aVar5 = this.f1798k;
        if (aVar5 != null) {
            aVar5.a(this.f1795h);
        }
        a2.setNeedCheckingShow(true);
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
}
