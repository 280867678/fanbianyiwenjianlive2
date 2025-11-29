package com.bytedance.sdk.openadsdk.activity;

import a.b.a.h0;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static TTFullScreenVideoAd.FullScreenVideoAdInteractionListener aB;
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener aA;

    static {
        StubApp.interface11(3997);
    }

    private void H() {
        Intent intent = getIntent();
        if (intent != null) {
            this.s = intent.getBooleanExtra(m967("咦筎ᜰﾈ咊筂ᜰﾈ咻筊ᜰﾞ咱筹\u173dﾞ咧").intern(), true);
            this.u = intent.getStringExtra(m967("咣筏\u173bﾚ咺筹\u173cﾞ咶筎\u173aﾠ咠答ᜳ").intern());
            this.v = intent.getIntExtra(m967("咺答᜶ﾚ咻筒\u173eﾋ咼等ᜱ").intern(), 2);
            this.ab = intent.getStringExtra(m967("咧筏ᜫﾠ咦筅\u173aﾑ咰").intern());
            this.ap = intent.getBooleanExtra(m967("咼筕ᜀﾉ咰答᜶ﾋ咬筹ᜯﾓ咴筟\u173eﾝ咹筃").intern(), false);
        }
    }

    private void I() {
        k kVar = this.p;
        if (kVar == null) {
            s.e(m967("咁筲\u1719ﾊ咹筊ᜌﾜ咧筃\u173aﾑ咃筏\u173bﾚ咺筧\u173cﾋ咼筐᜶ﾋ咬").intern(), m967("咸筫\u173eﾋ咰答᜶ﾞ咹筫\u173aﾋ咴笆᜶ﾌ哵筈ᜪﾓ咹笆ᝳ\uffdf咻等\u177fﾛ咴筒\u173e\uffdf咡等\u177fﾛ咼筕ᜯﾓ咴筟\u177fￓ咡筎\u173a\uffdf咁筲\u1719ﾊ咹筊ᜌﾜ咧筃\u173aﾑ咃筏\u173bﾚ咺筧\u173cﾋ咼筐᜶ﾋ咬笆\u1739ﾖ咻筏ᜬﾗ咰筂\u177f\uffde哴").intern());
            finish();
            return;
        }
        if (kVar.l() && this.p.c() == 1) {
            a(StubApp.getOrigApplicationContext(getApplicationContext()));
        }
        this.ao = 8;
        this.P = af.d(this.p.J());
        this.N = this.p.K();
        this.G = this.p.G();
        this.H = this.p.J();
        this.M = (int) C();
        this.I = 5;
        this.L = n.h().b(this.P);
        this.J = 2754;
        a(this.L);
        h();
        m();
        g();
        i();
        f();
        e();
        a(m967("咳筓ᜳﾓ咦筅ᜭﾚ咰筈ᜀﾚ咻筂\u173cﾞ咧筂").intern());
        J();
        b(m967("咳筓ᜳﾓ咦筅ᜭﾚ咰筈ᜀﾖ咻筒\u173aﾍ咦筒᜶ﾋ咼筇ᜳﾠ咴筂").intern());
        k();
    }

    private void J() {
        RelativeLayout relativeLayout = this.f1570g;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
                /* renamed from: ًًًٌٌٌٌٌٍُِِِِّّّْٖٕٟٟٖٟٕ٘ٚٙ٘ٔ٘ٙٓٝٚٞٙ٘ٝٗ  reason: not valid java name and contains not printable characters */
                private static int m971(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1395288656);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٍٍََُِّّّّٟٜٜٕٕٜٙٙٔٛٞٙٚ٘ٚٞٔٝٔ٘ٛ٘ٔٚٙٙ  reason: not valid java name and contains not printable characters */
                private static String m972(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 50896));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 58020));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 62885));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTFullScreenVideoActivity.this.N();
                    TTFullScreenVideoActivity.this.finish();
                }
            });
        }
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.setListener(new b() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                /* renamed from: ًًًٌٍَََََُِّْٕٟٖٟٖٟٕٖٟ٘ٞٙٙٞ٘ٛٓٚٓٛٔٝٔٓٗٙ  reason: not valid java name and contains not printable characters */
                private static int m973(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1394455533);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٍٍُُّّْٕٕٟٖٕٕٟٞٛٗٔٙٔٚٔٚٛٝٞٛٓٝٝ٘ٔٝٙٗٝ٘ٙ٘  reason: not valid java name and contains not printable characters */
                private static String m974(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 48849));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 22081));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 29408));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b
                public void a(View view) {
                    HashMap hashMap = new HashMap();
                    if (!TextUtils.isEmpty(TTFullScreenVideoActivity.this.ab)) {
                        hashMap.put(m974("뺣嘨犔ﾠ뺢嘢犅ﾑ뺴").intern(), TTFullScreenVideoActivity.this.ab);
                    }
                    TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                    hashMap.put(m974("뺡嘭犁ﾆ뺎嘵犙ﾏ뺴").intern(), Integer.valueOf(af.a(tTFullScreenVideoActivity.z, tTFullScreenVideoActivity.w)));
                    TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                    String intern = m974("뺷嘴犌ﾓ뺢嘢犒ﾚ뺴嘯犿ﾖ뺿嘵犅ﾍ뺢嘵犉ﾋ뺸嘠犌ﾠ뺰嘥").intern();
                    tTFullScreenVideoActivity2.a(intern, m974("뺷嘤犅ﾛ뺎嘣犒ﾚ뺰嘪").intern(), hashMap);
                    TTFullScreenVideoActivity.this.a(intern, m974("뺢嘪犉ﾏ").intern(), (Map<String, Object>) null);
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        TTFullScreenVideoActivity.this.d(m974("뺾嘯犳ﾔ뺸嘱犐ﾚ뺵嘗犉ﾛ뺴嘮").intern());
                    } else if (TTFullScreenVideoActivity.this.aA != null) {
                        TTFullScreenVideoActivity.this.aA.onSkippedVideo();
                    }
                    if (TTFullScreenVideoActivity.this.L()) {
                        TTFullScreenVideoActivity.this.z();
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b
                public void b(View view) {
                    k kVar;
                    TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                    tTFullScreenVideoActivity.L = !tTFullScreenVideoActivity.L;
                    if (tTFullScreenVideoActivity.z == null || (kVar = tTFullScreenVideoActivity.p) == null || kVar.c() == 1) {
                        k kVar2 = TTFullScreenVideoActivity.this.p;
                        if (kVar2 != null && kVar2.l() && TTFullScreenVideoActivity.this.p.c() == 1) {
                            TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                            tTFullScreenVideoActivity2.c(tTFullScreenVideoActivity2.L);
                            return;
                        }
                        return;
                    }
                    TTFullScreenVideoActivity tTFullScreenVideoActivity3 = TTFullScreenVideoActivity.this;
                    tTFullScreenVideoActivity3.z.c(tTFullScreenVideoActivity3.L);
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.b
                public void c(View view) {
                    TTFullScreenVideoActivity.this.D();
                }
            });
        }
    }

    private void K() {
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.a((CharSequence) null, m967("\ud926\uf4e1").intern());
            this.f1564a.setSkipEnable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        HashMap hashMap = new HashMap();
        k kVar = this.p;
        if (kVar != null && kVar.l() && this.p.c() == 1) {
            hashMap.put(m967("咱筓ᜭﾞ咡筏ᜰﾑ").intern(), Long.valueOf(System.currentTimeMillis() - this.ar));
        }
        d.n(this.f1566c, this.p, m967("咳筓ᜳﾓ咦筅ᜭﾚ咰筈ᜀﾖ咻筒\u173aﾍ咦筒᜶ﾋ咼筇ᜳﾠ咴筂").intern(), m967("咶筊᜶ﾜ咾筹\u173cﾓ咺筕\u173a").intern(), hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final String str) {
        y().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            /* renamed from: ًًًًٌٌٍٍٍََُُِِّّّّّْْٕٕٗٞٗٝ٘ٝٝٝ٘ٙٔٙٔٙٛٞ  reason: not valid java name and contains not printable characters */
            private static String m969(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42358));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ ' '));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 28456));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍََََُّّْْْٟٜٖٜٟٜٖٟٗٞٛٚٓٞٝٝٔٗٛٓٛ٘ٞٝٙٚ  reason: not valid java name and contains not printable characters */
            private static int m970(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1540190199);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.b(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.r, str);
                } catch (Throwable th) {
                    s.c(m969("ꔢt潮ﾊꔚL潻ﾜꔄE潍ﾑꔠI潌ﾚꔙa潋ﾋꔟV潁ﾋꔏ").intern(), m969("ꔓX潍ﾜꔃT潍ﾹꔃL潄ﾩꔟD潍ﾐꔵA潄ﾓꔔA潋ﾔꕖE潐ﾚꔕU潜ﾚꕖT潀ﾍꔙW漈ﾺꔎC潍ﾏꔂI潇ﾑꕖ\u001a漈").intern(), th);
                }
            }
        });
    }

    private void e(int i2) {
        if (this.f1564a != null) {
            this.f1564a.a((CharSequence) null, new SpannableStringBuilder(i2 + m967("咦⼨䒰爌\udb12").intern()));
        }
    }

    /* renamed from: ًًًٌٍَََََُِّْٜٜٖٜٖٕٜٖ٘٘ٛٗٓٙٛٞٗٗٚٝٚٔٙٛٔٞ  reason: not valid java name and contains not printable characters */
    private static String m967(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21717));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31526));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5983));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌَُُِِْْْٖٟٜٕٜٖٙٓٔ٘ٗٓٗٔٝٞٛٛٓٚٔ٘ٓٚ٘٘٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m968(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 480582538;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void E() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m967("咺筈\u171eﾛ咃筏\u173bﾚ咺筤\u173eﾍ咖筊᜶ﾜ咾").intern());
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aA;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onAdVideoBarClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void F() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m967("咺筈\u171eﾛ咆筎ᜰﾈ").intern());
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aA;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onAdShow();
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
        String intern = m967("咡筒ᜀﾞ咶筒᜶ﾉ咼筒ᜦﾠ咳筓ᜳﾓ咊筐᜶ﾛ咰等").intern();
        if (e2 == 0) {
            setContentView(z.f(this, intern));
        } else if (this.p.e() == 1) {
            setContentView(z.f(this, m967("咡筒ᜀﾞ咶筒᜶ﾉ咼筒ᜦﾠ咳筓ᜳﾓ咊筐᜶ﾛ咰等ᜀﾑ咰筑ᜬﾋ咬筊\u173a").intern()));
        } else if (this.p.e() == 3) {
            setContentView(z.f(this, m967("咡筒ᜀﾞ咶筒᜶ﾉ咼筒ᜦﾠ咳筓ᜳﾓ咊筐᜶ﾛ咰等ᜀﾑ咰筑ᜀﾝ咴答ᜀￌ咊筕ᜫﾆ咹筃").intern()));
        } else {
            setContentView(z.f(this, intern));
        }
        s.b(m967("咧筃ᜯﾐ咧筒ᝲￊ").intern(), m967("咲筃ᜫﾯ咹筇ᜦﾽ咴答ᜌﾋ咬筊\u173aￂ").intern() + this.p.e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean L() {
        return n.h().j(String.valueOf(this.P)) == 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m967("咺筈ᜉﾖ咱筃ᜰﾼ咺筋ᜯﾓ咰筒\u173a").intern());
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aA;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onVideoComplete();
        }
    }

    protected void f(int i2) {
        TopProxyLayout topProxyLayout;
        TopProxyLayout topProxyLayout2;
        if (n.h().b(String.valueOf(this.P))) {
            if (!this.S.getAndSet(true) && (topProxyLayout = this.f1564a) != null) {
                topProxyLayout.setShowSkip(true);
            }
            if (i2 <= 5) {
                e(5 - i2);
                TopProxyLayout topProxyLayout3 = this.f1564a;
                if (topProxyLayout3 != null) {
                    topProxyLayout3.setSkipEnable(false);
                    return;
                }
                return;
            }
            K();
        } else if (i2 >= 5) {
            if (!this.S.getAndSet(true) && (topProxyLayout2 = this.f1564a) != null) {
                topProxyLayout2.setShowSkip(true);
            }
            K();
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        aB = null;
    }

    @Override // android.app.Activity
    public void finish() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m967("咺筈\u171eﾛ咖筊ᜰﾌ咰").intern());
        } else {
            TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aA;
            if (fullScreenVideoAdInteractionListener != null) {
                fullScreenVideoAdInteractionListener.onAdClose();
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
            d(m967("咧筃\u173cﾆ咶筊\u173aﾭ咰筕").intern());
        }
        if (this.aA != null) {
            this.aA = null;
        }
        Map<String, a> map = this.F;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().d();
                }
            }
        }
        if (TextUtils.isEmpty(this.u)) {
            com.bytedance.sdk.openadsdk.core.video.rewardvideo.d.a(n.a()).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Map<String, a> map = this.F;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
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
        Map<String, a> map = this.F;
        if (map != null) {
            for (Map.Entry<String, a> entry : map.entrySet()) {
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
        aB = this.aA;
        try {
            bundle.putString(m967("咸筇ᜫﾚ咧筏\u173eﾓ咊筋\u173aﾋ咴").intern(), this.p != null ? this.p.X().toString() : null);
            bundle.putString(m967("咸筓ᜳﾋ咼筹ᜯﾍ咺筅\u173aﾌ咦筹ᜲﾚ咡筇ᜀﾒ咱笓").intern(), this.r);
            bundle.putLong(m967("咣筏\u173bﾚ咺筹\u173cﾊ咧答\u173aﾑ咡").intern(), this.z == null ? this.t : this.z.m());
            bundle.putString(m967("咣筏\u173bﾚ咺筹\u173cﾞ咶筎\u173aﾠ咠答ᜳ").intern(), this.u);
            bundle.putInt(m967("咺答᜶ﾚ咻筒\u173eﾋ咼等ᜱ").intern(), this.v);
            bundle.putBoolean(m967("咼筕ᜀﾒ咠筒\u173a").intern(), this.L);
            bundle.putString(m967("咧筏ᜫﾠ咦筅\u173aﾑ咰").intern(), this.ab);
            bundle.putBoolean(m967("咽筇ᜬﾠ咦筎ᜰﾈ咊筕᜴ﾖ咥筹\u173dﾋ咻").intern(), this.S.get());
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void d(int i2) {
        if (i2 == 10002) {
            M();
        }
    }

    private boolean a(Bundle bundle) {
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern = m967("咁筲\u1719ﾊ咹筊ᜌﾜ咧筃\u173aﾑ咃筏\u173bﾚ咺筧\u173cﾋ咼筐᜶ﾋ咬").intern();
        String intern2 = m967("咸筓ᜳﾋ咼筹ᜯﾍ咺筅\u173aﾌ咦筹ᜲﾚ咡筇ᜀﾒ咱笓").intern();
        if (b2) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(m967("咸筓ᜳﾋ咼筹ᜯﾍ咺筅\u173aﾌ咦筹ᜲﾞ咡筃ᜭﾖ咴筊ᜲﾚ咡筇").intern());
                this.r = intent.getStringExtra(intern2);
                if (stringExtra != null) {
                    try {
                        this.p = c.a(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        s.c(intern, m967("咼筈᜶ﾋ咑筇ᜫﾞ哵筫ᜪﾓ咡筏\u1718ﾓ咺筄\u173eﾓ咜筈\u1739ﾐ哵筒\u1737ﾍ咺筑ᜬ\uffdf").intern(), e2);
                    }
                }
            }
            k kVar = this.p;
            if (kVar != null && kVar.v() == 4) {
                this.A = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1566c, this.p, m967("咳筓ᜳﾓ咦筅ᜭﾚ咰筈ᜀﾖ咻筒\u173aﾍ咦筒᜶ﾋ咼筇ᜳﾠ咴筂").intern());
            }
        } else {
            this.p = t.a().c();
            this.aA = t.a().e();
            this.A = t.a().f();
            t.a().g();
        }
        if (bundle != null) {
            if (this.aA == null) {
                this.aA = aB;
                aB = null;
            }
            try {
                String string = bundle.getString(m967("咸筇ᜫﾚ咧筏\u173eﾓ咊筋\u173aﾋ咴").intern());
                this.r = bundle.getString(intern2);
                this.u = bundle.getString(m967("咣筏\u173bﾚ咺筹\u173cﾞ咶筎\u173aﾠ咠答ᜳ").intern());
                this.v = bundle.getInt(m967("咺答᜶ﾚ咻筒\u173eﾋ咼等ᜱ").intern(), 2);
                this.L = bundle.getBoolean(m967("咼筕ᜀﾒ咠筒\u173a").intern());
                this.ab = bundle.getString(m967("咧筏ᜫﾠ咦筅\u173aﾑ咰").intern());
                this.p = c.a(new JSONObject(string));
                this.S.set(bundle.getBoolean(m967("咽筇ᜬﾠ咦筎ᜰﾈ咊筕᜴ﾖ咥筹\u173dﾋ咻").intern()));
                if (this.S.get()) {
                    if (this.f1564a != null) {
                        this.f1564a.setShowSkip(true);
                    }
                    K();
                }
            } catch (Throwable unused) {
            }
            if (this.A == null) {
                this.A = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1566c, this.p, m967("咧筃ᜨﾞ咧筂\u173aﾛ咊筐᜶ﾛ咰等").intern());
            }
        }
        k kVar2 = this.p;
        boolean z = false;
        if (kVar2 == null) {
            s.e(intern, m967("咸筫\u173eﾋ咰答᜶ﾞ咹筫\u173aﾋ咴笆᜶ﾌ哵筈ᜪﾓ咹笆ᝳ\uffdf咻等\u177fﾛ咴筒\u173e\uffdf咡等\u177fﾛ咼筕ᜯﾓ咴筟\u177fￓ咡筎\u173a\uffdf咁筲\u1719ﾊ咹筊ᜌﾜ咧筃\u173aﾑ咃筏\u173bﾚ咺筧\u173cﾋ咼筐᜶ﾋ咬笆\u1739ﾖ咻筏ᜬﾗ咰筂\u177f\uffde哴").intern());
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
            this.z = new com.bytedance.sdk.openadsdk.core.video.rewardvideo.c(this.f1566c, this.l, this.p);
        }
        String str = null;
        if (!TextUtils.isEmpty(this.ab)) {
            hashMap = new HashMap();
            hashMap.put(m967("咧筏ᜫﾠ咦筅\u173aﾑ咰").intern(), this.ab);
        } else {
            hashMap = null;
        }
        this.z.a(hashMap);
        this.z.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            /* renamed from: ًًٌٌٍٍََُُُُُِْْْْْٖٕٕٟٕٞٛٔٔٚٝٚٛٓٚ٘٘ٓٚٓٓ  reason: not valid java name and contains not printable characters */
            private static String m975(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 22764));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 32308));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64613));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٍٍََََّّْْٟٟٖٖٕٕٟٕٞ٘ٝٓٙٔٔٝٝٗٝٛٝٗٗٛٓٗ٘  reason: not valid java name and contains not printable characters */
            private static int m976(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1548557361);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, int i2) {
                TTFullScreenVideoActivity.this.M();
                if (TTFullScreenVideoActivity.this.L()) {
                    TTFullScreenVideoActivity.this.n();
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j3, int i2) {
                if (!TTFullScreenVideoActivity.this.o()) {
                    com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = TTFullScreenVideoActivity.this.z;
                    if (cVar != null) {
                        cVar.l();
                    }
                    s.e(m975("墸繠ﰣﾊ墀繘ﰶﾜ增繑ﰀﾑ墺繝ﰁﾚ境繵ﰆﾋ墅繂ﰌﾋ墕").intern(), m975("境繚ﰠﾍ增繛ﰗ쿾棭丵챤쿾棭丵챤").intern());
                    if (TTFullScreenVideoActivity.this.L()) {
                        TTFullScreenVideoActivity.this.n();
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                s.b(m975("墸繠ﰣﾊ墀繘ﰶﾜ增繑ﰀﾑ墺繝ﰁﾚ境繵ﰆﾋ墅繂ﰌﾋ墕").intern(), m975("境繚ﰱﾖ墁繑ﰪﾊ墘丵챤쿾棭丵챤쿾棭").intern());
                if (TTFullScreenVideoActivity.this.L()) {
                    TTFullScreenVideoActivity.this.n();
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put(m975("墚繖ﰑﾋ墳繇ﰎﾖ墜繫ﰑﾆ墜繑").intern(), 0);
                TTFullScreenVideoActivity.this.a(m975("墊繁ﰉﾓ墟繗ﰗﾚ墉繚ﰺﾖ墂繀ﰀﾍ墟繀ﰌﾋ墅繕ﰉﾠ墍繐").intern(), hashMap2);
                com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = TTFullScreenVideoActivity.this.z;
                if (cVar != null) {
                    cVar.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, long j4) {
                TopProxyLayout topProxyLayout;
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                double C = tTFullScreenVideoActivity.C();
                long j5 = j3 / 1000;
                double d2 = j5;
                Double.isNaN(d2);
                tTFullScreenVideoActivity.M = (int) (C - d2);
                TTFullScreenVideoActivity.this.f((int) j5);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity2.M >= 0 && (topProxyLayout = tTFullScreenVideoActivity2.f1564a) != null) {
                    topProxyLayout.setShowCountDown(true);
                    TTFullScreenVideoActivity tTFullScreenVideoActivity3 = TTFullScreenVideoActivity.this;
                    tTFullScreenVideoActivity3.f1564a.a(String.valueOf(tTFullScreenVideoActivity3.M), (CharSequence) null);
                }
                if (TTFullScreenVideoActivity.this.M <= 0) {
                    s.b(m975("墸繠ﰣﾊ墀繘ﰶﾜ增繑ﰀﾑ墺繝ﰁﾚ境繵ﰆﾋ墅繂ﰌﾋ墕").intern(), m975("境繚ﰵﾍ境繓ﰗﾚ墟繇ﰰﾏ墈繕ﰑﾚ棭丵챤쿾棭丵챤쿾").intern());
                    if (TTFullScreenVideoActivity.this.L()) {
                        TTFullScreenVideoActivity.this.n();
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                    }
                }
                if ((TTFullScreenVideoActivity.this.W.get() || TTFullScreenVideoActivity.this.U.get()) && TTFullScreenVideoActivity.this.o()) {
                    TTFullScreenVideoActivity.this.z.h();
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
        s.e(m967("咢筜᜵").intern(), m967("咣筏\u173bﾚ咺筳ᜭﾓ哯").intern() + str);
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar == null) {
            return false;
        }
        boolean a2 = cVar.a(str, this.p.G(), this.l.getWidth(), this.l.getHeight(), null, this.p.J(), j2, this.L);
        if (a2 && !z) {
            d.a(this.f1566c, this.p, m967("咳筓ᜳﾓ咦筅ᜭﾚ咰筈ᜀﾖ咻筒\u173aﾍ咦筒᜶ﾋ咼筇ᜳﾠ咴筂").intern(), hashMap);
            F();
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void a(View view, int i2, int i3, int i4, int i5) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            d(m967("咺筈\u171eﾛ咃筏\u173bﾚ咺筤\u173eﾍ咖筊᜶ﾜ咾").intern());
            return;
        }
        TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener = this.aA;
        if (fullScreenVideoAdInteractionListener != null) {
            fullScreenVideoAdInteractionListener.onAdVideoBarClick();
        }
    }
}
