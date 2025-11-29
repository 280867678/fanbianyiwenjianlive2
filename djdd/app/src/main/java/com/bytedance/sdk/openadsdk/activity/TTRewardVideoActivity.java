package com.bytedance.sdk.openadsdk.activity;

import a.b.a.h0;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.q;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.g;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.h;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b;
import com.bytedance.sdk.openadsdk.core.widget.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.d;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static TTRewardVideoAd.RewardAdInteractionListener aF;
    private o aA;
    private String aB;
    private int aC;
    private String aD;
    private String aE;
    protected int aI;
    protected int aJ;
    protected TTRewardVideoAd.RewardAdInteractionListener aK;
    private AtomicBoolean aG = new AtomicBoolean(false);
    protected final AtomicBoolean aL = new AtomicBoolean(false);

    static {
        StubApp.interface11(4024);
    }

    private void H() {
        this.aA = n.f();
        k kVar = this.p;
        if (kVar == null) {
            s.e(m1018("螖\uf07c卑ﾚ螵\uf049危ﾛ螔\uf041卧ﾚ螭\uf069占ﾋ螫\uf05e卪ﾋ螻").intern(), m1018("螯\uf065卢ﾋ螧\uf05a卪ﾞ螮\uf065卦ﾋ螣\uf008卪ﾌ蟢\uf046卶ﾓ螮\uf008匯\uffdf螬\uf047匣ﾛ螣\uf05c卢\uffdf螶\uf047匣ﾛ螫\uf05b即ﾓ螣\uf051匣ￓ螶\uf040卦\uffdf螖\uf07c卑ﾚ螵\uf049危ﾛ螔\uf041卧ﾚ螭\uf069占ﾋ螫\uf05e卪ﾋ螻\uf008卥ﾖ螬\uf041印ﾗ螧\uf04c匣\uffde蟣").intern());
            finish();
            return;
        }
        if (kVar.l() && this.p.c() == 1) {
            a(StubApp.getOrigApplicationContext(getApplicationContext()));
        }
        this.ao = 7;
        this.P = af.d(this.p.J());
        this.L = n.h().b(this.P);
        this.N = this.p.K();
        this.G = this.p.G();
        this.H = this.p.J();
        this.M = (int) C();
        this.I = 7;
        this.J = 2754;
        a(this.L);
        b();
        h();
        m();
        g();
        e();
        i();
        f();
        a(m1018("螰\uf04d却ﾞ螰\uf04c卜ﾚ螬\uf04c占ﾞ螰\uf04c").intern());
        I();
        b(m1018("螰\uf04d却ﾞ螰\uf04c卦ﾛ螝\uf05e卪ﾛ螧\uf047").intern());
        k();
    }

    private void I() {
        RelativeLayout relativeLayout = this.f1570g;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
                /* renamed from: ًًٌٌٌٌٍَََُِْْْٕٕٖٕٕٖٟٙٚٓٙٙٙ٘ٔٚٗٝٞٚٔ٘ٞٝ٘  reason: not valid java name and contains not printable characters */
                private static String m1021(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 16339));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 26057));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 16669));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٌََُُُِِّّّٟٖٟٖٕٟٕٖٞٞ٘٘ٓٞٛٞٓٔ٘ٞٛٝٞٞٙٗٛ  reason: not valid java name and contains not printable characters */
                private static int m1022(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1375641084);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTRewardVideoActivity.this.P();
                    TTRewardVideoActivity.this.finish();
                }
            });
        }
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.setListener(new b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
                /* renamed from: ًًٌٌٍَََُِِّّٕٕٕٖٟٕٜٚٛ٘ٚٓٓٔٝ٘ٛٛٗٓٞٛٙٚٚ٘٘  reason: not valid java name and contains not printable characters */
                private static String m1023(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 4871));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 65281));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 63365));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًًًٌٌٌٍٍٍٍٍَُُُِِْٟٕٖٟٓٗ٘ٙٙ٘ٓٛٙٞٞٞٞٝٗ  reason: not valid java name and contains not printable characters */
                private static int m1024(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1134260275;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b
                public void a(View view) {
                    TTRewardVideoActivity.this.J();
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b
                public void b(View view) {
                    k kVar;
                    TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                    tTRewardVideoActivity.L = !tTRewardVideoActivity.L;
                    if (tTRewardVideoActivity.z == null || (kVar = tTRewardVideoActivity.p) == null || kVar.c() == 1) {
                        k kVar2 = TTRewardVideoActivity.this.p;
                        if (kVar2 != null && kVar2.l() && TTRewardVideoActivity.this.p.c() == 1) {
                            TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                            tTRewardVideoActivity2.c(tTRewardVideoActivity2.L);
                            return;
                        }
                        return;
                    }
                    TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity3.z.c(tTRewardVideoActivity3.L);
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b
                public void c(View view) {
                    TTRewardVideoActivity.this.D();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (!n.h().d(String.valueOf(this.P))) {
            K();
        } else if (this.aG.get()) {
            K();
        } else {
            this.W.set(true);
            c cVar = this.z;
            if (cVar != null) {
                cVar.h();
            }
            this.X = new a(this);
            this.X.a(m1018("\u0e00蜣\u088f骋ค梹ㅎ缂ѵ꾿\u0a55굎").intern()).b(m1018("拉軅\udac1裴").intern()).c(m1018("\ue2fc꼫\u0a55굎").intern()).a(new a.AbstractC0069a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
                /* renamed from: ًًًًًًٌٍٍََُُِِِِْْْٜٖٖٜٜٕٕٚٛٗٗٛٙٛٛٔٝٞٙٚ  reason: not valid java name and contains not printable characters */
                private static String m1025(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 13231));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 14785));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 1028));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌََُُُِِّّْْْٟٟٜٖٖٜٜٕٕٚٙ٘ٛٓ٘ٞٞ٘ٚٓٓٔٓٗٞٛٝ  reason: not valid java name and contains not printable characters */
                private static int m1026(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1251837534;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.AbstractC0069a
                public void a() {
                    c cVar2 = TTRewardVideoActivity.this.z;
                    if (cVar2 != null) {
                        cVar2.j();
                    }
                    TTRewardVideoActivity.this.X.dismiss();
                    TTRewardVideoActivity.this.W.set(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.AbstractC0069a
                public void b() {
                    TTRewardVideoActivity.this.K();
                    TTRewardVideoActivity.this.X.dismiss();
                    TTRewardVideoActivity.this.W.set(false);
                }
            }).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        c cVar = this.z;
        if (cVar != null) {
            cVar.l();
        }
        String intern = m1018("螰\uf04d却ﾞ螰\uf04c卦ﾛ螝\uf05e卪ﾛ螧\uf047").intern();
        a(intern, m1018("螱\uf043卪ﾏ").intern(), (Map<String, Object>) null);
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.ab)) {
            hashMap.put(m1018("螰\uf041卷ﾠ螱\uf04b卦ﾑ螧").intern(), this.ab);
        }
        hashMap.put(m1018("螲\uf044卢ﾆ螝\uf05c卺ﾏ螧").intern(), Integer.valueOf(af.a(this.z, this.w)));
        a(intern, m1018("螤\uf04d卦ﾛ螝\uf04a危ﾚ螣\uf043").intern(), hashMap);
        z();
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螭\uf046卐ﾔ螫\uf058即ﾚ螦\uf07e卪ﾛ螧\uf047").intern());
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aK;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onSkippedVideo();
        }
    }

    private void N() {
        Intent intent = getIntent();
        if (intent != null) {
            this.aB = intent.getStringExtra(m1018("螰\uf04d却ﾞ螰\uf04c卜ﾑ螣\uf045卦").intern());
            this.aC = intent.getIntExtra(m1018("螰\uf04d却ﾞ螰\uf04c卜ﾞ螯\uf047卶ﾑ螶").intern(), 0);
            this.aD = intent.getStringExtra(m1018("螯\uf04d卧ﾖ螣\uf077卦ﾇ螶\uf05a卢").intern());
            this.aE = intent.getStringExtra(m1018("螷\uf05b卦ﾍ螝\uf041卧").intern());
            this.s = intent.getBooleanExtra(m1018("螱\uf040卬ﾈ螝\uf04c卬ﾈ螬\uf044卬ﾞ螦\uf077卡ﾞ螰").intern(), true);
            this.u = intent.getStringExtra(m1018("螴\uf041卧ﾚ螭\uf077占ﾞ螡\uf040卦ﾠ螷\uf05a卯").intern());
            this.v = intent.getIntExtra(m1018("螭\uf05a卪ﾚ螬\uf05c卢ﾋ螫\uf047卭").intern(), 2);
            this.ab = intent.getStringExtra(m1018("螰\uf041卷ﾠ螱\uf04b卦ﾑ螧").intern());
        }
    }

    private JSONObject O() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.utils.c a2 = d.a(this.f1566c);
        float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        float f3 = a2 == null ? CropImageView.DEFAULT_ASPECT_RATIO : d.a(this.f1566c).f3496a;
        if (d.a(this.f1566c) != null) {
            f2 = d.a(this.f1566c).f3497b;
        }
        int i2 = 0;
        c cVar = this.z;
        if (cVar != null) {
            i2 = (int) cVar.r();
        }
        try {
            jSONObject.put(m1018("螰\uf04d却ﾞ螰\uf04c卜ﾑ螣\uf045卦").intern(), this.aB);
            jSONObject.put(m1018("螰\uf04d却ﾞ螰\uf04c卜ﾞ螯\uf047卶ﾑ螶").intern(), this.aC);
            jSONObject.put(m1018("螬\uf04d卷ﾈ螭\uf05a卨").intern(), u.c(this.f1566c));
            jSONObject.put(m1018("螮\uf049卷ﾖ螶\uf05d卧ﾚ").intern(), f3);
            jSONObject.put(m1018("螮\uf047卭ﾘ螫\uf05c卶ﾛ螧").intern(), f2);
            jSONObject.put(m1018("螱\uf04c卨ﾠ螴\uf04d危ﾌ螫\uf047卭").intern(), m1018("蟰\uf006匴\uffd1蟷\uf006匷").intern());
            jSONObject.put(m1018("螷\uf05b卦ﾍ螝\uf049卤ﾚ螬\uf05c").intern(), q.f2401a);
            jSONObject.put(m1018("螧\uf050卷ﾍ螣").intern(), new JSONObject(this.H));
            jSONObject.put(m1018("螯\uf04d卧ﾖ螣\uf077卦ﾇ螶\uf05a卢").intern(), this.aD);
            jSONObject.put(m1018("螴\uf041卧ﾚ螭\uf077卧ﾊ螰\uf049卷ﾖ螭\uf046").intern(), C());
            jSONObject.put(m1018("螲\uf044卢ﾆ螝\uf05b卷ﾞ螰\uf05c卜ﾋ螱").intern(), this.aI);
            jSONObject.put(m1018("螲\uf044卢ﾆ螝\uf04d卭ﾛ螝\uf05c印").intern(), this.aJ);
            jSONObject.put(m1018("螦\uf05d危ﾞ螶\uf041卬ﾑ").intern(), i2);
            jSONObject.put(m1018("螷\uf05b卦ﾍ螝\uf041卧").intern(), this.aE);
            jSONObject.put(m1018("螶\uf05a卢ﾑ螱\uf077卪ﾛ").intern(), UUID.randomUUID().toString().replace(m1018("蟯").intern(), ""));
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        HashMap hashMap = new HashMap();
        k kVar = this.p;
        if (kVar != null && kVar.c() == 1 && this.p.l()) {
            hashMap.put(m1018("螦\uf05d危ﾞ螶\uf041卬ﾑ").intern(), Long.valueOf(System.currentTimeMillis() - this.ar));
        }
        com.bytedance.sdk.openadsdk.c.d.n(this.f1566c, this.p, m1018("螰\uf04d却ﾞ螰\uf04c卦ﾛ螝\uf05e卪ﾛ螧\uf047").intern(), m1018("螡\uf044卪ﾜ螩\uf077占ﾓ螭\uf05b卦").intern(), null);
    }

    /* renamed from: ًًًٌٌٍٍٍََُّّْٖٜٜٟٕٜٚٞٛٗٓٚٛٙٞٞٗ٘٘ٛٛٗٞ٘ٞٗ  reason: not valid java name and contains not printable characters */
    private static int m1017(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 616661564;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍٍََُِِّّّْٜٜٟٜٖٛٛٝٗ٘ٛٞٞٚٚ٘ٝٞٝٗٓٗٛٗٚ  reason: not valid java name and contains not printable characters */
    private static String m1018(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34754));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61480));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21251));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void E() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螭\uf046卂ﾛ螔\uf041卧ﾚ螭\uf06a卢ﾍ螁\uf044卪ﾜ螩").intern());
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aK;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdVideoBarClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void F() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螭\uf046卂ﾛ螑\uf040卬ﾈ").intern());
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aK;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdShow();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void G() {
        k kVar = this.p;
        if (kVar == null) {
            finish();
            return;
        }
        int e2 = kVar.e();
        String intern = m1018("螶\uf05c卜ﾞ螡\uf05c卪ﾉ螫\uf05c卺ﾠ螰\uf04d却ﾞ螰\uf04c卵ﾖ螦\uf04d卬").intern();
        if (e2 == 0) {
            setContentView(z.f(this, intern));
        } else if (this.p.e() == 1) {
            setContentView(z.f(this, m1018("螶\uf05c卜ﾞ螡\uf05c卪ﾉ螫\uf05c卺ﾠ螰\uf04d却ﾞ螰\uf04c卜ﾉ螫\uf04c卦ﾐ螝\uf046卦ﾈ螱\uf05c卺ﾓ螧").intern()));
        } else if (this.p.e() == 3) {
            setContentView(z.f(this, m1018("螶\uf05c卜ﾞ螡\uf05c卪ﾉ螫\uf05c卺ﾠ螰\uf04d却ﾞ螰\uf04c卵ﾖ螦\uf04d卬ﾠ螬\uf04d却ﾠ螠\uf049危ﾠ蟱\uf077印ﾋ螻\uf044卦").intern()));
        } else {
            setContentView(z.f(this, intern));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void L() {
        if (!this.aG.get()) {
            this.aG.set(true);
            this.aA.a(O(), new o.c() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
                /* renamed from: ًًٍٍَََُُُِِِِِِْٟٜٜٟٟٟٜٜٞٞٚٚٛٞٗٔٚ٘ٞٞٞٞٔ  reason: not valid java name and contains not printable characters */
                private static String m1029(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 4152));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24127));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 61931));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٍَََُُُِّّْْٜٟٖٖٖٕٜٜٖٚٚٔٛٝٙٓٙٚٗٛٞٚٓٔٝٝٗ  reason: not valid java name and contains not printable characters */
                private static int m1030(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 2143092929;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.c
                public void a(int i2, String str) {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        TTRewardVideoActivity.this.a(m1029("ၗ幑\uf1b9ﾚ၏幞\uf199ﾛၮ幚\uf199ﾖၞ幆").intern(), false, 0, "");
                        return;
                    }
                    TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = TTRewardVideoActivity.this.aK;
                    if (rewardAdInteractionListener != null) {
                        rewardAdInteractionListener.onRewardVerify(false, 0, "");
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.o.c
                public void a(p.c cVar) {
                    int a2 = cVar.f2400c.a();
                    String b2 = cVar.f2400c.b();
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        TTRewardVideoActivity.this.a(m1029("ၗ幑\uf1b9ﾚ၏幞\uf199ﾛၮ幚\uf199ﾖၞ幆").intern(), cVar.f2399b, a2, b2);
                        return;
                    }
                    TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = TTRewardVideoActivity.this.aK;
                    if (rewardAdInteractionListener != null) {
                        rewardAdInteractionListener.onRewardVerify(cVar.f2399b, a2, b2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螭\uf046单ﾖ螦\uf04d卬ﾼ螭\uf045即ﾓ螧\uf05c卦").intern());
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aK;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onVideoComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(String str) {
        a(str, false, 0, "");
    }

    protected void finalize() throws Throwable {
        super.finalize();
        aF = null;
    }

    @Override // android.app.Activity
    public void finish() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螭\uf046卂ﾛ螁\uf044卬ﾌ螧").intern());
        } else {
            TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aK;
            if (rewardAdInteractionListener != null) {
                rewardAdInteractionListener.onAdClose();
            }
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螰\uf04d占ﾆ螡\uf044卦ﾭ螧\uf05b").intern());
        }
        if (this.aK != null) {
            this.aK = null;
        }
        Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> map = this.F;
        if (map != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
        }
        if (TextUtils.isEmpty(this.u)) {
            h.a(n.a()).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> map = this.F;
        if (map != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().c();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Map<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> map = this.F;
        if (map != null) {
            for (Map.Entry<String, com.bytedance.sdk.openadsdk.downloadnew.core.a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        aF = this.aK;
        try {
            bundle.putString(m1018("螯\uf049卷ﾚ螰\uf041卢ﾓ螝\uf045卦ﾋ螣").intern(), this.p != null ? this.p.X().toString() : null);
            bundle.putString(m1018("螯\uf05d卯ﾋ螫\uf077即ﾍ螭\uf04b卦ﾌ螱\uf077卮ﾚ螶\uf049卜ﾒ螦\uf01d").intern(), this.r);
            bundle.putLong(m1018("螴\uf041卧ﾚ螭\uf077占ﾊ螰\uf05a卦ﾑ螶").intern(), this.z == null ? this.t : this.z.m());
            bundle.putString(m1018("螴\uf041卧ﾚ螭\uf077占ﾞ螡\uf040卦ﾠ螷\uf05a卯").intern(), this.u);
            bundle.putInt(m1018("螭\uf05a卪ﾚ螬\uf05c卢ﾋ螫\uf047卭").intern(), this.v);
            bundle.putBoolean(m1018("螫\uf05b卜ﾒ螷\uf05c卦").intern(), this.L);
            bundle.putBoolean(m1018("螪\uf049印ﾠ螱\uf040卬ﾈ螝\uf05b卨ﾖ螲\uf077卡ﾋ螬").intern(), this.S.get());
            bundle.putString(m1018("螰\uf041卷ﾠ螱\uf04b卦ﾑ螧").intern(), this.ab);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void d(int i2) {
        if (i2 == 10000) {
            L();
        } else if (i2 == 10001) {
            M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final boolean z, final int i2, final String str2) {
        y().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            /* renamed from: ًًًٌُُِّّْٜٟٖٖٖٟٕٖٕ٘ٞٓٛٔٞٚٔٛٙٙٞٔٙٝٔٞٝٞٛٝ  reason: not valid java name and contains not printable characters */
            private static String m1019(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 44084));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 56799));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 38031));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍََُُِِِّْْْْٕٜٜٖٜٟٖٖٟٜٜٕٛٗٗٞٙٙٝٛٚٙٙٞٓ  reason: not valid java name and contains not printable characters */
            private static int m1020(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 1912541441;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.b(0).executeRewardVideoCallback(TTRewardVideoActivity.this.r, str, z, i2, str2);
                } catch (Throwable th) {
                    s.c(m1019("걠\udd8b铝ﾚ걃\uddbe铽ﾛ걢\uddb6铫ﾚ걛\udd9e铬ﾋ걝\udda9铦ﾋ걍").intern(), m1019("걑\udda7铪ﾜ걁\uddab铪ﾭ걑\udda8铮ﾍ걐\udd89铦ﾛ걑\uddb0铌ﾞ걘\uddb3铭ﾞ걗\uddb4钯ﾚ걌\uddba铬ﾊ걀\uddba钯ﾋ걜\uddad铠ﾈ갔\udd9a铷ﾜ걑\uddaf铻ﾖ걛\uddb1钯ￅ갔").intern(), th);
                }
            }
        });
    }

    private boolean a(Bundle bundle) {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m1018("螰\uf04d却ﾞ螰\uf04c卦ﾛ螝\uf05e卪ﾛ螧\uf047").intern();
        String intern2 = m1018("螖\uf07c卑ﾚ螵\uf049危ﾛ螔\uf041卧ﾚ螭\uf069占ﾋ螫\uf05e卪ﾋ螻").intern();
        String intern3 = m1018("螯\uf05d卯ﾋ螫\uf077即ﾍ螭\uf04b卦ﾌ螱\uf077卮ﾚ螶\uf049卜ﾒ螦\uf01d").intern();
        if (b2) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(m1018("螯\uf05d卯ﾋ螫\uf077即ﾍ螭\uf04b卦ﾌ螱\uf077卮ﾞ螶\uf04d危ﾖ螣\uf044卮ﾚ螶\uf049").intern());
                this.r = intent.getStringExtra(intern3);
                if (stringExtra != null) {
                    try {
                        this.p = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        s.c(intern2, m1018("螖\uf07c卑ﾚ螵\uf049危ﾛ螔\uf041卧ﾚ螭\uf069占ﾋ螫\uf05e卪ﾋ螻\uf008华ﾊ螮\uf05c卪ﾸ螮\uf047卡ﾞ螮\uf061卭ﾙ螭\uf008卷ﾗ螰\uf047却\uffdf").intern(), e2);
                    }
                }
            }
            k kVar = this.p;
            if (kVar != null && kVar.v() == 4) {
                this.A = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1566c, this.p, intern);
            }
        } else {
            this.p = t.a().c();
            this.aK = t.a().d();
            this.A = t.a().f();
            t.a().g();
        }
        if (bundle != null) {
            if (this.aK == null) {
                this.aK = aF;
                aF = null;
            }
            try {
                String string = bundle.getString(m1018("螯\uf049卷ﾚ螰\uf041卢ﾓ螝\uf045卦ﾋ螣").intern());
                this.r = bundle.getString(intern3);
                this.u = bundle.getString(m1018("螴\uf041卧ﾚ螭\uf077占ﾞ螡\uf040卦ﾠ螷\uf05a卯").intern());
                this.v = bundle.getInt(m1018("螭\uf05a卪ﾚ螬\uf05c卢ﾋ螫\uf047卭").intern(), 2);
                this.L = bundle.getBoolean(m1018("螫\uf05b卜ﾒ螷\uf05c卦").intern());
                this.ab = bundle.getString(m1018("螰\uf041卷ﾠ螱\uf04b卦ﾑ螧").intern());
                this.p = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(string));
                this.S.set(bundle.getBoolean(m1018("螪\uf049印ﾠ螱\uf040卬ﾈ螝\uf05b卨ﾖ螲\uf077卡ﾋ螬").intern()));
                if (this.S.get() && this.f1564a != null) {
                    this.f1564a.setShowSkip(true);
                    this.f1564a.a((CharSequence) null, m1018("\u0a31翯").intern());
                    this.f1564a.setSkipEnable(true);
                }
            } catch (Throwable unused) {
            }
            if (this.A == null) {
                this.A = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1566c, this.p, intern);
            }
        }
        k kVar2 = this.p;
        boolean z = false;
        if (kVar2 == null) {
            s.e(intern2, m1018("螯\uf065卢ﾋ螧\uf05a卪ﾞ螮\uf065卦ﾋ螣\uf008卪ﾌ蟢\uf046卶ﾓ螮\uf008匯\uffdf螬\uf047匣ﾛ螣\uf05c卢\uffdf螶\uf047匣ﾛ螫\uf05b即ﾓ螣\uf051匣ￓ螶\uf040卦\uffdf螖\uf07c卑ﾚ螵\uf049危ﾛ螔\uf041卧ﾚ螭\uf069占ﾋ螫\uf05e卪ﾋ螻\uf008卥ﾖ螬\uf041印ﾗ螧\uf04c匣\uffde蟣").intern());
            finish();
            return false;
        }
        this.ac = kVar2.e() == 1;
        if (this.p.e() == 3) {
            z = true;
        }
        this.ad = z;
        k kVar3 = this.p;
        if (kVar3 != null) {
            kVar3.t();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected boolean a(long j2, boolean z) {
        HashMap hashMap;
        if (this.z == null) {
            this.z = new g(this.f1566c, this.l, this.p);
        }
        String str = null;
        if (!TextUtils.isEmpty(this.ab)) {
            hashMap = new HashMap();
            hashMap.put(m1018("螰\uf041卷ﾠ螱\uf04b卦ﾑ螧").intern(), this.ab);
        } else {
            hashMap = null;
        }
        this.z.a(hashMap);
        this.z.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            /* renamed from: ٌٌٌٌٌٍٍََََُِِِِّْْٕٟٖٖٖٜٟ٘ٗٞٓ٘ٛٓٙٓٓٙٛٓٝ  reason: not valid java name and contains not printable characters */
            private static String m1027(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 7250));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48902));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 48748));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٍََُِّْْٟٕٕٜٖٕٜٙٚٛٙٛٛٛٛٙٓٞٚٞٔٓٞٗٛٗٔ  reason: not valid java name and contains not printable characters */
            private static int m1028(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 133969703;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, int i2) {
                TTRewardVideoActivity.this.M();
                TTRewardVideoActivity.this.n();
                TTRewardVideoActivity.this.aJ = (int) (System.currentTimeMillis() / 1000);
                TTRewardVideoActivity.this.L();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j3, int i2) {
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    TTRewardVideoActivity.this.d(m1027("᰽뽨븺ﾖᰶ뽣븃ﾺᰠ뽴븃ﾍ").intern());
                } else {
                    TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = TTRewardVideoActivity.this.aK;
                    if (rewardAdInteractionListener != null) {
                        rewardAdInteractionListener.onVideoError();
                    }
                }
                if (!TTRewardVideoActivity.this.o()) {
                    c cVar = TTRewardVideoActivity.this.z;
                    if (cVar != null) {
                        cVar.l();
                    }
                    TTRewardVideoActivity.this.n();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                TTRewardVideoActivity.this.n();
                HashMap hashMap2 = new HashMap();
                hashMap2.put(m1027("ᰤ뽤븘ﾋᰍ뽵븇ﾖᰢ뽙븘ﾆᰢ뽣").intern(), 0);
                TTRewardVideoActivity.this.a(m1027("ᰠ뽣븛ﾞᰠ뽢븉ﾛᰍ뽰븅ﾛ᰷뽩").intern(), hashMap2);
                c cVar = TTRewardVideoActivity.this.z;
                if (cVar != null) {
                    cVar.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, long j4) {
                TopProxyLayout topProxyLayout;
                TopProxyLayout topProxyLayout2;
                int i2 = n.h().p(String.valueOf(TTRewardVideoActivity.this.P)).f2221g;
                if (j4 > 0 && ((float) (100 * j3)) / Float.valueOf((float) j4).floatValue() >= i2) {
                    TTRewardVideoActivity.this.L();
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                double C = tTRewardVideoActivity.C();
                long j5 = j3 / 1000;
                double d2 = j5;
                Double.isNaN(d2);
                tTRewardVideoActivity.M = (int) (C - d2);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity2.M >= 0 && (topProxyLayout2 = tTRewardVideoActivity2.f1564a) != null) {
                    topProxyLayout2.setShowCountDown(true);
                    TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity3.f1564a.a(String.valueOf(tTRewardVideoActivity3.M), (CharSequence) null);
                }
                int i3 = (int) j5;
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                int i4 = tTRewardVideoActivity4.O;
                boolean z2 = false;
                if (i4 != -1 && i3 == i4 && !tTRewardVideoActivity4.aL.get()) {
                    TTRewardVideoActivity.this.f1565b.setVisibility(0);
                    TTRewardVideoActivity.this.aL.set(true);
                    TTRewardVideoActivity.this.l();
                }
                int g2 = n.h().g(String.valueOf(TTRewardVideoActivity.this.P));
                if (g2 != -1 && g2 >= 0) {
                    z2 = true;
                }
                if (z2 && i3 >= g2) {
                    if (!TTRewardVideoActivity.this.S.getAndSet(true) && (topProxyLayout = TTRewardVideoActivity.this.f1564a) != null) {
                        topProxyLayout.setShowSkip(true);
                    }
                    TopProxyLayout topProxyLayout3 = TTRewardVideoActivity.this.f1564a;
                    if (topProxyLayout3 != null) {
                        topProxyLayout3.a((CharSequence) null, m1027("醡チ").intern());
                        TTRewardVideoActivity.this.f1564a.setSkipEnable(true);
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity5.M <= 0) {
                    tTRewardVideoActivity5.n();
                }
                if ((TTRewardVideoActivity.this.W.get() || TTRewardVideoActivity.this.U.get()) && TTRewardVideoActivity.this.o()) {
                    TTRewardVideoActivity.this.z.h();
                }
            }
        });
        if (this.p.t() != null) {
            str = this.p.t().g();
        }
        String str2 = this.u;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists() && file.length() > 0) {
                str = this.u;
                this.w = true;
            }
        }
        s.e(m1018("螵\uf052卩").intern(), m1018("螴\uf041卧ﾚ螭\uf07d危ﾓ蟸").intern() + str);
        c cVar = this.z;
        if (cVar == null) {
            return false;
        }
        boolean a2 = cVar.a(str, this.p.G(), this.l.getWidth(), this.l.getHeight(), null, this.p.J(), j2, this.L);
        if (a2 && !z) {
            com.bytedance.sdk.openadsdk.c.d.a(this.f1566c, this.p, m1018("螰\uf04d却ﾞ螰\uf04c卦ﾛ螝\uf05e卪ﾛ螧\uf047").intern(), hashMap);
            F();
            this.aI = (int) (System.currentTimeMillis() / 1000);
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void a(View view, int i2, int i3, int i4, int i5) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m1018("螭\uf046卂ﾛ螔\uf041卧ﾚ螭\uf06a卢ﾍ螁\uf044卪ﾜ螩").intern());
            return;
        }
        TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = this.aK;
        if (rewardAdInteractionListener != null) {
            rewardAdInteractionListener.onAdVideoBarClick();
        }
    }
}
