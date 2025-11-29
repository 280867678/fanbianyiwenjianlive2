package com.duoduo.dj;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.t;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTSplashAd;
import com.duoduo.dynamicdex.DuoMobAdUtils;
import com.duoduo.mobads.baidu.ISplashAdListener;
import com.duoduo.mobads.gdt.IGdtAdError;
import com.duoduo.mobads.gdt.splash.IGdtSplashAd;
import com.duoduo.mobads.gdt.splash.IGdtSplashAdListener;
import com.duoduo.ui.widgets.d;
import com.duoduo.ui.widgets.m;
import com.duoduo.util.d0;
import com.duoduo.util.f0;
import com.duoduo.util.h0;
import com.duoduo.util.k0;
import com.duoduo.util.l0;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.shoujiduoduo.dj.R;
import com.stub.StubApp;
import d.e.a.a.c;
import d.e.d.j0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public class MainActivity extends FragmentActivity {
    private static h0 A = null;
    private static final int B = 4;
    private static final String C = "SplashWithAdActivity";
    private static final int D = 1;
    private static String E = "";
    private static Uri F = null;
    public static boolean canJumpImmediately = false;
    private static final String z = "showedSelThemeWindow";

    /* renamed from: e  reason: collision with root package name */
    private Timer f3868e;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f3870g;

    /* renamed from: h  reason: collision with root package name */
    private Button f3871h;

    /* renamed from: i  reason: collision with root package name */
    private RelativeLayout f3872i;

    /* renamed from: k  reason: collision with root package name */
    private FrameLayout f3874k;
    private NativeAdContainer l;
    private FrameLayout m;
    private ImageView n;
    private ImageView o;
    private ImageView p;
    private com.duoduo.data.model.y.f t;

    /* renamed from: a  reason: collision with root package name */
    private final String f3864a = m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒄ﾍꟺ뎢蒕ﾖ\ua7e7뎎蒾ﾜꟹ뎉").intern();

    /* renamed from: b  reason: collision with root package name */
    private final String f3865b = m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒄ﾍꟺ뎢蒅ﾖ\ua7f6뎑蒎ﾘ\ua7c8뎉蒈ﾒ\ua7f2").intern();

    /* renamed from: c  reason: collision with root package name */
    private final String f3866c = m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒓ﾖ\ua7e1뎜蒂ﾆ\ua7c8뎉蒈ﾏ\ua7e4").intern();

    /* renamed from: d  reason: collision with root package name */
    private Timer f3867d = new Timer();

    /* renamed from: f  reason: collision with root package name */
    private boolean f3869f = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f3873j = false;
    private List<p> q = new ArrayList();
    private int r = -1;
    private String s = null;
    private long u = 0;
    private TimerTask v = new b();
    private TimerTask w = new c();
    private final q x = new q(this);
    private View.OnClickListener y = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements d.b.a.u.f<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.y.f f3875a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.duoduo.dj.MainActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0082a implements Runnable {
            RunnableC0082a() {
            }

            /* renamed from: ًًٌٌٍََُُُِِِِّّّْٖٖٕٕٜٜٙٗٔٝٞ٘ٝٔٞٔ٘ٔٓٗٞ٘  reason: not valid java name and contains not printable characters */
            private static int m2727(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2108957650;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍٍُِّّْٟٕٖٖٟٟٕٛٚٝ٘ٗٓٞٞٚٞٗٗٔٙٙٚٝٗٔٓٛ٘ٚ  reason: not valid java name and contains not printable characters */
            private static String m2728(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 12643));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54407));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 37531));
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
                int g2 = a.this.f3875a.g();
                String intern = m2728("ㄢ퓣鋘ﾓㄊ퓤鋰").intern();
                if (g2 == 1) {
                    o0.d(m2728("ㄤ퓃鋏ﾬㄓ퓫鋺ﾌㄋ퓁鋾ﾚㄇ퓆鋟").intern(), intern);
                } else {
                    o0.d(m2728("ㄷ퓓鋈ﾏㄏ퓦鋨ﾗㄥ퓢鋾ﾛㄢ퓃").intern(), intern);
                }
                o0.d(m2728("\u3130퓷鋷ﾞㄐ퓯鋚ﾻㄦ퓱鋾ﾑㄗ").intern(), m2728("ㄠ퓫鋲ﾜㄈ퓢鋿ﾺㄛ퓳鋩ﾞ").intern() + a.this.f3875a.g());
            }
        }

        a(com.duoduo.data.model.y.f fVar) {
            this.f3875a = fVar;
        }

        /* renamed from: ًٌٌٍٍٍَََُُُِّّْْْٜٟٟٖٜٓٙٓ٘ٚٗٝٞٚٗٚٔٗٔٞٛٙ  reason: not valid java name and contains not printable characters */
        private static int m2725(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 913533785;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍََََُُُِّّْٕٟٜٜٜٜٕ٘ٛٞٝٞٓٞٛٗٚٞ٘ٙ٘ٛٓٝ  reason: not valid java name and contains not printable characters */
        private static String m2726(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56367));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50216));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2174));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.b.a.u.f
        public boolean a(@a.b.a.h0 d.b.a.q.p.p pVar, Object obj, d.b.a.u.k.n<Drawable> nVar, boolean z) {
            int g2 = this.f3875a.g();
            String intern = m2726("\udc7d쑍ࠍﾳ\udc40쑉ࠚﾹ\udc4e쑁ࠒﾚ\udc4b").intern();
            if (g2 == 1) {
                o0.d(m2726("\udc68쑬ࠪﾬ\udc5f쑄ࠟﾌ\udc47쑮ࠛﾚ\udc4b쑩࠺").intern(), intern);
                return false;
            }
            o0.d(m2726("\udc7b쑼࠭ﾏ\udc43쑉ࠍﾗ\udc69쑍ࠛﾛ\udc6e쑬").intern(), intern);
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
        public boolean a(Drawable drawable, Object obj, d.b.a.u.k.n<Drawable> nVar, d.b.a.q.a aVar, boolean z) {
            this.f3875a.a(new RunnableC0082a());
            if (this.f3875a.g() == 1) {
                this.f3875a.a(App.d(), MainActivity.this.l, MainActivity.this.n, m2726("\udc68쑬ࠪﾬ\udc5f쑄ࠟﾌ\udc47쑮ࠛﾚ\udc4b쑩࠺").intern(), m2726("\udc7c쑀ࠑﾈ\udc7c쑝ࠝﾜ\udc4a쑛ࠍ").intern());
            } else {
                this.f3875a.a(MainActivity.this.m, m2726("\udc7b쑼࠭ﾏ\udc43쑉ࠍﾗ\udc69쑍ࠛﾛ\udc6e쑬").intern(), m2726("\udc7c쑀ࠑﾈ\udc7c쑝ࠝﾜ\udc4a쑛ࠍ").intern());
                this.f3875a.a(MainActivity.this.p);
            }
            int g2 = this.f3875a.g();
            String intern = m2726("\udc7c쑘ࠒﾞ\udc5c쑀\u083fﾻ\udc6a쑞ࠛﾑ\udc5b").intern();
            if (g2 == 1) {
                MainActivity.this.s = m2726("\udc6a쑐ࠊﾍ\udc4e").intern();
                o0.d(intern, m2726("\udc7c쑀ࠑﾈ\udc7c쑝ࠝﾜ\udc4a쑛ࠍﾺ\udc57쑜ࠌﾞ").intern());
                return false;
            }
            MainActivity.this.s = m2726("\udc6a쑐ࠊﾍ\udc4e쑼").intern();
            o0.d(intern, m2726("\udc7c쑀ࠑﾈ\udc7c쑝ࠝﾜ\udc4a쑛ࠍﾺ\udc57쑜ࠌﾞ\udc7b").intern());
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b extends TimerTask {
        b() {
        }

        /* renamed from: ًًٌٌٌٍٍَُُِِِِِّّْْٜٕٟٜٕٟٜٟ٘ٝٔ٘ٗٝٛٚٓ٘ٛٗٚ  reason: not valid java name and contains not printable characters */
        private static int m2729(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-151973877);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٌٌٍٍٍََََِّّْْْٖٜٖٕٕٕٖٝٙٓٚٛ٘ٔٞٚٛٝٝٛٛٔ  reason: not valid java name and contains not printable characters */
        private static String m2730(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24535));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53480));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55888));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity.this.x.sendEmptyMessage(1);
        }
    }

    /* loaded from: classes.dex */
    class c extends TimerTask {
        c() {
        }

        /* renamed from: ًًٍٍَََُُُِّّْٕٜٜٕٕٟٕٕٔٙ٘ٚٔٛٙٛٝٗٛٔٝٗ٘ٝٞٗ  reason: not valid java name and contains not printable characters */
        private static String m2731(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20500));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65290));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61435));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌُُُِّْْٜٖٟٖٟٕٕٖٛٗ٘ٛٚٙٔٚٙٗ٘ٝٓٝٛٗ٘ٙٛٚٝٛٚ  reason: not valid java name and contains not printable characters */
        private static int m2732(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1638749365;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity.this.x.sendEmptyMessage(1);
            String str = MainActivity.this.s;
            String intern = m2731("假ｺ\uef97ﾞ偧｢\uefafﾖ偹ｯ\uef94ﾊ偠").intern();
            if (str != null) {
                o0.d(m2731("假ｺ\uef97ﾞ偧｢\uefbaﾻ偑ｼ\uef9eﾑ偠").intern(), intern + MainActivity.this.s);
            }
            if (String.valueOf(3).equals(MainActivity.this.s)) {
                o0.d(m2731("偀･\uef8eﾋ偽ｫ\uef94ﾬ偤ｦ\uef9aﾌ偼ｋ\uefbf").intern(), intern);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f3880a;

        d(FragmentActivity fragmentActivity) {
            this.f3880a = fragmentActivity;
        }

        /* renamed from: ًًًٌٌٍٍٍٍَََُِّّْْٖٖٕٕٜٟٕٜٝٞٛٞٝٛٙٚٝٔٓ٘ٚٔ  reason: not valid java name and contains not printable characters */
        private static String m2733(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20752));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29389));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26314));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍََِِّْْْٕٟٟٕٕٜٕٕٟٙٔٞٚٛٓٝٓٛٝ٘ٗ٘ٓٛٛ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m2734(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1661843233);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity.d((Activity) this.f3880a);
            f0.b(m2733("兣犥暥ﾈ兵犩暙ﾚ兼犙暢ﾚ兽犨暝ﾖ兾犩暥ﾈ").intern(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements d.b.a.u.f<Drawable> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements View.OnClickListener {

            /* renamed from: com.duoduo.dj.MainActivity$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0083a implements Runnable {
                RunnableC0083a() {
                }

                /* renamed from: ًٌٌٌٌٍٍََُُِِّّْْْْٕٜٟٜٜٟٜٟٕٟٚٚٓٚٔٝ٘ٗٗٛٗ  reason: not valid java name and contains not printable characters */
                private static int m2739(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1533489667);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌَُِِّّْْْْٟٜٕٜٟٕٜٕٟٜ٘ٙٚٚٔٙٛٛٔٙٔٚٔٓ٘ٚٗٚ  reason: not valid java name and contains not printable characters */
                private static String m2740(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 25082));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 40638));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 33250));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
                /* JADX WARN: Unknown variable types count: 1 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r1 = this;
                        com.duoduo.dj.MainActivity$e$a r0 = com.duoduo.dj.MainActivity.e.a.this
                        com.duoduo.dj.MainActivity$e r0 = com.duoduo.dj.MainActivity.e.this
                        com.duoduo.dj.MainActivity r0 = com.duoduo.dj.MainActivity.this
                        com.duoduo.dj.MainActivity.a(r0, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.MainActivity.e.a.RunnableC0083a.run():void");
                }
            }

            /* loaded from: classes.dex */
            class b implements Runnable {
                b() {
                }

                /* renamed from: ًًًٌٌٌٍََُُِِّّّّْٕٜٟٜٕٟٟٓٚٔٗٔٞٙ٘ٝٓٚٛ٘ٓٚ  reason: not valid java name and contains not printable characters */
                private static int m2741(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1380922230);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٌٌٍٍَََُِِّْٖٟٕٕٖٟٖٕٕٓٔٛٓٚٞٚٚٝٗٗٚٔ٘ٔٚٚٞ  reason: not valid java name and contains not printable characters */
                private static String m2742(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 62397));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 43788));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 11398));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
                /* JADX WARN: Unknown variable types count: 1 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r1 = this;
                        com.duoduo.dj.MainActivity$e$a r0 = com.duoduo.dj.MainActivity.e.a.this
                        com.duoduo.dj.MainActivity$e r0 = com.duoduo.dj.MainActivity.e.this
                        com.duoduo.dj.MainActivity r0 = com.duoduo.dj.MainActivity.this
                        com.duoduo.dj.MainActivity.b(r0, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.MainActivity.e.a.b.run():void");
                }
            }

            a() {
            }

            /* renamed from: ًٍَََُُِِّّّْْْٕٟٖٕٕٖٜٜٕٖ٘ٚٓٓ٘ٚٚٗ٘ٙٛٓٛٝٚ  reason: not valid java name and contains not printable characters */
            private static int m2737(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-532919467);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍٍََُِِِِِّّّْْٟٖٟٜٖٜٙٗٓٓٓٓ٘ٔٓٝٛٝٝٓٙ  reason: not valid java name and contains not printable characters */
            private static String m2738(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 54160));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54220));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 11200));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* JADX WARN: Type inference failed for: r2v7, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r2v9, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MainActivity.A.i()) {
                    MainActivity.this.runOnUiThread(new RunnableC0083a());
                } else {
                    MainActivity.this.runOnUiThread(new b());
                }
                o0.d(m2738("폃펼\u2bacﾞ폣펤\u2b81ﾻ폕펺\u2ba5ﾑ폤").intern(), m2738("폓펠\u2ba9ﾜ폻펩\u2ba4ￍ").intern());
            }
        }

        e() {
        }

        /* renamed from: ًٍٍٍٍٍٍََِِّْْْٟٕٜٟٕٜٖٔٔٗ٘ٛٛٛٛٗٝٛٚٓٚ٘ٔٔٓ  reason: not valid java name and contains not printable characters */
        private static int m2735(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-775380344);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍَُِّّّّْْٕٜٟٕٕٜٕٜٕٟٟٛٚٝٔٓٝٚٓٚٚٔٓٛٚٔ  reason: not valid java name and contains not printable characters */
        private static String m2736(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13237));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14812));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1769));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.b.a.u.f
        public boolean a(@a.b.a.h0 d.b.a.q.p.p pVar, Object obj, d.b.a.u.k.n<Drawable> nVar, boolean z) {
            MainActivity.this.b(2);
            return false;
        }

        public boolean a(Drawable drawable, Object obj, d.b.a.u.k.n<Drawable> nVar, d.b.a.q.a aVar, boolean z) {
            MainActivity.this.f3870g.setVisibility(0);
            String d2 = MainActivity.A.d();
            if (MainActivity.A.i() || !k0.e(d2)) {
                MainActivity.this.f3870g.setOnClickListener(new a());
            }
            if (!k0.e(MainActivity.A.g())) {
                MainActivity.this.f3871h.setVisibility(0);
                MainActivity.this.f3871h.setOnClickListener(MainActivity.this.y);
            }
            MainActivity.this.a(2);
            return false;
        }
    }

    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        /* renamed from: ٌٍٍٍَََُُِِِْْْٕٟٖٕٟٕ٘ٚٞ٘ٓٚٞٓٞٝٓٛٚٚٙٞٙٛٗ  reason: not valid java name and contains not printable characters */
        private static int m2743(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-125190675);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَََََُُُِّّْْٜٕٖٕٟٖٙ٘ٓٝٞ٘ٞٓ٘ٝٞٓٚٓٛٙٞ  reason: not valid java name and contains not printable characters */
        private static String m2744(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 237));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5867));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20254));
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
            l0.a(MainActivity.A.f(), MainActivity.A.g(), MainActivity.A.e(), MainActivity.A.h());
            o0.d(m2744("¾᚛佲ﾞ\u009eᚃ佟ﾻ").intern(), m2744("®ᚇ佷ﾜ\u0086ᚨ佫ﾌ\u0099ᚄ佳ﾾ\u0089").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f3886a;

        g(List list) {
            this.f3886a = list;
        }

        /* renamed from: ًٌََََُُُّّْٟٖٟٜٟٟٚٓٞٞٚٓٞ٘ٔ٘ٝٛٙٙ٘ٞٚٗٚٗٞٝ  reason: not valid java name and contains not printable characters */
        private static int m2745(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 515568180;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍٍََُِّّّٟٟٟٟٟٖٕٟٜٟٟٖٗٝٓٙٝٗٞٓٛٚٗٙ٘  reason: not valid java name and contains not printable characters */
        private static String m2746(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28496));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39316));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8062));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.widgets.m.e
        public void a() {
            MainActivity.this.a(this.f3886a);
            f0.b(m2746("漣駼ἑﾈ漏駤Ἄﾖ漦駵Ἕﾆ漏駠\u1f17ﾏ漣").intern(), true);
        }

        @Override // com.duoduo.ui.widgets.m.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e f3892a;

        i(d.e eVar) {
            this.f3892a = eVar;
        }

        /* renamed from: ًٌٌٌٍٍُُّّْْْْْٖٟٕٖٜٟٕٙٚٞ٘ٝٞ٘ٛ٘ٞٔٞٓٞٙٓٗٝ  reason: not valid java name and contains not printable characters */
        private static int m2751(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1798358131);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍََُِِْْْٜٖٖٕٖٟٜٜٕٟٔ٘ٗٞٝٙ٘ٓٔٔ٘ٙٝٙ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m2752(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16572));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48277));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24733));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            d.e eVar = this.f3892a;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d.e f3894a;

        j(d.e eVar) {
            this.f3894a = eVar;
        }

        /* renamed from: ًٍٍٍٍَُُُُِِِّّّْْٕٖٖٖٕٕٖٕٕٗٛٔٛٝٞٙٚٗٝٛٗٗ  reason: not valid java name and contains not printable characters */
        private static String m2753(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47080));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5605));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55111));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌَُِِّّّّْٜٜٟٖٖٟٕٟٙٔٙ٘ٓٙٛٗٗٗٓٙٞٓٓٗٞ٘ٛ٘  reason: not valid java name and contains not printable characters */
        private static int m2754(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1564589225;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            d.e eVar = this.f3894a;
            if (eVar != null) {
                eVar.onCancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k extends TimerTask {

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            /* renamed from: ًًًٌٍٍُُِِِِّّٕٕٕٟٖٟٜٕٕٜٟٚٗٔٔ٘ٗٗٗٚ٘ٞٔٔٔٗ  reason: not valid java name and contains not printable characters */
            private static String m2757(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42175));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 63684));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 35408));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌََُُُِِِّٖٜٖٖٕٝٚٓٓٞٞٙٙٗٚٙٗٓٝٞٓٞٔٗٔٛٝ  reason: not valid java name and contains not printable characters */
            private static int m2758(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 326803105;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                MainActivity.this.l();
            }
        }

        k() {
        }

        /* renamed from: ًًًٌٌٌٌٍَُُِِّّْْٜٜ٘ٓٔٞٛٚٛٙٗٝ٘٘ٔٛٚ٘ٔٚٞٛٓ  reason: not valid java name and contains not printable characters */
        private static int m2755(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1635228093;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍََُُِِِِّْْْْْٖٖٖٕٟٕٞٚٙٞٙ٘٘ٙٓٙٗٛٗٔٙٙ  reason: not valid java name and contains not printable characters */
        private static String m2756(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42367));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ '>'));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28549));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            com.duoduo.util.v0.a.b(m2756("ꔬN濩ﾞꔌV濒ﾖꔋV濄ﾛꔾ]濱ﾖꔉW濱ﾆ").intern(), m2756("ꕎ\u0010澰ﾌꕟj濬ﾒꔚQ濰ﾋꕅ\u001e").intern());
            MainActivity.this.f3869f = true;
            MainActivity.this.runOnUiThread(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class l implements IGdtSplashAdListener {

        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            /* renamed from: ًٌٌٌٌُُِِْْْٕٟٖٟٟٜٟٟٙٞٔٗٞٔٙٓٓٚٚٓ٘ٛٙٔٙٚٔٙ  reason: not valid java name and contains not printable characters */
            private static String m2761(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32508));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 27441));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 47679));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٍٍَََِِّّْْٖٟٖٜٖٜٕٝٓٓٚٛٛٔٝٔٝ٘ٞٚ٘ٞٛٔ  reason: not valid java name and contains not printable characters */
            private static int m2762(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-525727771);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                MainActivity.this.b(1);
            }
        }

        l() {
        }

        /* renamed from: ًًٌٌَََِِّّّْْْٖٕٜٖٕٖٟٕٕٜٕٖٟٜٓٚٛٚٞٔٓٚٝٝٞ  reason: not valid java name and contains not printable characters */
        private static String m2759(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26140));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30153));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23974));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌَُُِّّْْْْْٟٟٜٖٖٝٚٔٚٛٗ٘ٔٞٗٚٞٔٚٞٙ٘ٔٔٗٙ  reason: not valid java name and contains not printable characters */
        private static int m2760(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-748476167);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.mobads.gdt.splash.IGdtSplashAdListener
        public void onADClicked() {
            o0.d(m2759("晛疍已ﾬ晬疥巇ﾌ晴疈巢").intern(), m2759("晝疍工ﾓ晵疪巍ﾚ晸疍巢").intern());
            o0.d(m2759("晏疹巊ﾞ景疡巧ﾻ晙疿巃ﾑ晨").intern(), m2759("晟疥巏ﾜ晷疬巂ￎ").intern());
        }

        @Override // com.duoduo.mobads.gdt.splash.IGdtSplashAdListener
        public void onADDismissed() {
            MainActivity.this.d(1);
        }

        @Override // com.duoduo.mobads.gdt.splash.IGdtSplashAdListener
        public void onADExposure() {
            o0.d(m2759("晛疍已ﾬ晬疥巇ﾌ晴疈巢").intern(), m2759("晝疍巣ﾇ晬疦巕ﾊ普疬巢ﾻ").intern());
        }

        @Override // com.duoduo.mobads.gdt.splash.IGdtSplashAdListener
        public void onADPresent() {
            MainActivity.this.a(1);
            o0.d(m2759("晛疍已ﾬ晬疥巇ﾌ晴疈巢").intern(), m2759("晝疍巶ﾍ晹疺巃ﾑ晨疍巢").intern());
        }

        @Override // com.duoduo.mobads.gdt.splash.IGdtSplashAdListener
        public void onADTick(long j2) {
        }

        @Override // com.duoduo.mobads.gdt.splash.IGdtSplashAdListener
        public void onNoAD(IGdtAdError iGdtAdError) {
            if (iGdtAdError != null) {
                o0.c(m2759("晛疍已ﾬ晬疥巇ﾌ晴疇巉ﾾ晘").intern(), m2759("晿疦巂ﾚ昡").intern() + iGdtAdError.getErrorCode() + m2759("晱疺巁ￂ").intern() + iGdtAdError.getErrorMsg());
            }
            o0.d(m2759("晛疍已ﾬ晬疥巇ﾌ晴疈巢").intern(), m2759("晒疦巧ﾻ晘疍").intern());
            d.e.a.a.c.b().a(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class m implements ISplashAdListener {
        m() {
        }

        /* renamed from: ًًٌٌٍٍٍٍََُُُُِْٟٕٕٜٖٜٕٜٟٕٔٞٗٞٝٝٗٛٗٔٔٔٗٝ  reason: not valid java name and contains not printable characters */
        private static String m2763(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35268));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7431));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20228));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًََُُُُِِِِّٟٜٜٖٖٟٜٜٜٜٙٚٛٚٝٛٛ٘ٗ٘ٙ٘ٞٙٔٛٔ  reason: not valid java name and contains not printable characters */
        private static int m2764(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1639643272);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.mobads.baidu.ISplashAdListener
        public void onAdClick() {
            com.duoduo.util.v0.a.b(m2763("覗ᵷ佨ﾞ覷ᵯ体ﾖ覰ᵯ佅ﾛ覅ᵤ佰ﾖ覲ᵮ佰ﾆ").intern(), m2763("覫ᵩ佅ﾛ覇ᵫ佭ﾜ覯").intern());
            MainActivity.this.v.cancel();
            o0.d(m2763("覗ᵷ佨ﾞ覷ᵯ佅ﾻ").intern(), m2763("覫ᵩ佅ﾛ覇ᵫ佭ﾜ覯ᵃ佀").intern());
            o0.d(m2763("覗ᵷ佨ﾞ覷ᵯ佅ﾻ要ᵱ佡ﾑ覰").intern(), m2763("覇ᵫ佭ﾜ覯ᵢ你ￏ").intern());
        }

        @Override // com.duoduo.mobads.baidu.ISplashAdListener
        public void onAdDismissed() {
            com.duoduo.util.v0.a.b(m2763("覗ᵷ佨ﾞ覷ᵯ体ﾖ覰ᵯ佅ﾛ覅ᵤ佰ﾖ覲ᵮ佰ﾆ").intern(), m2763("覫ᵩ佅ﾛ覀ᵮ佷ﾒ覭ᵴ佷ﾚ覠").intern());
            MainActivity.this.d(0);
        }

        @Override // com.duoduo.mobads.baidu.ISplashAdListener
        public void onAdFailed(String str) {
            com.duoduo.util.v0.a.b(m2763("覗ᵷ佨ﾞ覷ᵯ体ﾖ覰ᵯ佅ﾛ覅ᵤ佰ﾖ覲ᵮ佰ﾆ").intern(), m2763("覫ᵩ佅ﾛ覂ᵦ佭ﾓ覡ᵣ伨\uffdf覡ᵵ佶ﾼ覫ᵣ佡ￅ").intern() + str);
            MainActivity.this.b(0);
            o0.d(m2763("覗ᵷ佨ﾞ覷ᵯ佅ﾻ").intern(), m2763("覫ᵩ佅ﾛ覂ᵦ佭ﾓ覡ᵣ佀ﾻ").intern());
        }

        @Override // com.duoduo.mobads.baidu.ISplashAdListener
        public void onAdPresent() {
            MainActivity.this.a(0);
            com.duoduo.util.v0.a.b(m2763("覗ᵷ佨ﾞ覷ᵯ体ﾖ覰ᵯ佅ﾛ覅ᵤ佰ﾖ覲ᵮ佰ﾆ").intern(), m2763("覫ᵩ佅ﾛ覔ᵵ佡ﾌ覡ᵩ佰").intern());
            o0.d(m2763("覗ᵷ佨ﾞ覷ᵯ佅ﾻ").intern(), m2763("覫ᵩ佅ﾛ覔ᵵ佡ﾌ覡ᵩ佰ﾻ覀").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class n implements TTAdNative.SplashAdListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f3901a;

        /* loaded from: classes.dex */
        class a implements TTSplashAd.AdInteractionListener {
            a() {
            }

            /* renamed from: ًٌٌٍٍٍٍََُُُِّٜٕٜٜٖٜٜٟٕٕٗٞٚٛٓٝٗٔٔٝٔٙٝ٘ٝٞ  reason: not valid java name and contains not printable characters */
            private static int m2767(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2098688499;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍٍُِِِّْْْْٜٕٜٟٜٕٜٟٖٖٜٚٔ٘ٗٞٙ٘ٗٔٔٓٗٙ  reason: not valid java name and contains not printable characters */
            private static String m2768(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 8698));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 37986));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 22683));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
            public void onAdClicked(View view, int i2) {
                com.duoduo.util.v0.a.b(m2768("↩鐒壷ﾞ↉鐊壌ﾖ\u218e鐊壚ﾛ↻鐁壯ﾖ\u218c鐋壯ﾆ").intern(), m2768("↮鐍壮ﾋ↓鐃壴\uffdf↕鐌壚ﾛ↹鐎売ﾜ↑鐇壿").intern());
                o0.d(m2768("↮鐍壮ﾋ↓鐃壴ﾬ\u218a鐎壺ﾌ→鐣壟").intern(), m2768("↻鐦壘ﾓ↓鐁声ﾚ↞").intern());
                o0.d(m2768("↩鐒壷ﾞ↉鐊壚ﾻ↿鐔壾ﾑ\u218e").intern(), m2768("↹鐎売ﾜ↑鐇壿ￌ").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
            public void onAdShow(View view, int i2) {
                com.duoduo.util.v0.a.b(m2768("↩鐒壷ﾞ↉鐊壌ﾖ\u218e鐊壚ﾛ↻鐁壯ﾖ\u218c鐋壯ﾆ").intern(), m2768("↮鐍壮ﾋ↓鐃壴\uffdf↕鐌壚ﾛ↩鐊壴ﾈ").intern());
                MainActivity.this.a(3);
                o0.d(m2768("↮鐍壮ﾋ↓鐃壴ﾬ\u218a鐎壺ﾌ→鐣壟").intern(), m2768("↻鐆壈ﾗ↕鐕").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
            public void onAdSkip() {
                com.duoduo.util.v0.a.b(m2768("↩鐒壷ﾞ↉鐊壌ﾖ\u218e鐊壚ﾛ↻鐁壯ﾖ\u218c鐋壯ﾆ").intern(), m2768("↮鐍壮ﾋ↓鐃壴\uffdf↕鐌壚ﾛ↩鐉売ﾏ").intern());
                MainActivity.this.d(3);
                o0.d(m2768("↮鐍壮ﾋ↓鐃壴ﾬ\u218a鐎壺ﾌ→鐣壟").intern(), m2768("↻鐆壈ﾔ↓鐒").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.TTSplashAd.AdInteractionListener
            public void onAdTimeOver() {
                com.duoduo.util.v0.a.b(m2768("↩鐒壷ﾞ↉鐊壌ﾖ\u218e鐊壚ﾛ↻鐁壯ﾖ\u218c鐋壯ﾆ").intern(), m2768("↮鐍壮ﾋ↓鐃壴\uffdf↕鐌壚ﾛ↮鐋壶ﾚ↵鐔壾ﾍ").intern());
                MainActivity.this.d(3);
                o0.d(m2768("↮鐍壮ﾋ↓鐃壴ﾬ\u218a鐎壺ﾌ→鐣壟").intern(), m2768("↻鐆壏ﾖ↗鐇壔ﾉ↟鐐").intern());
            }
        }

        n(ViewGroup viewGroup) {
            this.f3901a = viewGroup;
        }

        /* renamed from: ًًٌٍََََُِِِّّّْٜٜٜٟٜٟٓٝٙٞٛٓٙٔٚ٘٘ٛٚٙٚٞ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m2765(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30002));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 968));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 569));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍَُُُِِِّّْْْٟٟٖٖٕٜٔٞٞٝٚٔٗٚ٘ٗٔٔٛٞٞٝٛ  reason: not valid java name and contains not printable characters */
        private static int m2766(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1403958773;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.SplashAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i2, String str) {
            com.duoduo.util.v0.a.b(m2765("畡θɕﾞ畁Πɮﾖ畆Πɸﾛ畳Ϋɍﾖ畄Ρɍﾆ").intern(), m2765("畦ΧɌﾋ畛Ωɖ\uffdf畝Φɸﾛ畴Ωɐﾓ畗άȕ\uffdf畗κɋﾼ畝άɜￅ").intern() + i2);
            MainActivity.this.b(3);
            o0.d(m2765("畦ΧɌﾋ畛Ωɖﾬ畂Τɘﾌ畚Ήɽ").intern(), m2765("畷κɋﾐ畀").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.SplashAdListener
        public void onSplashAdLoad(TTSplashAd tTSplashAd) {
            com.duoduo.util.v0.a.b(m2765("畡θɕﾞ畁Πɮﾖ畆Πɸﾛ畳Ϋɍﾖ畄Ρɍﾆ").intern(), m2765("畦ΧɌﾋ畛Ωɖ\uffdf畝Φɪﾏ畞ΩɊﾗ畳άɵﾐ畓ά").intern());
            String intern = m2765("畦ΧɌﾋ畛Ωɖﾬ畂Τɘﾌ畚Ήɽ").intern();
            if (tTSplashAd == null) {
                MainActivity.this.b(3);
                o0.d(intern, m2765("畡θɕﾞ畁Πɸﾛ畾Χɘﾛ畼νɕﾓ").intern());
                return;
            }
            View splashView = tTSplashAd.getSplashView();
            this.f3901a.removeAllViews();
            this.f3901a.addView(splashView);
            o0.d(intern, m2765("畡θɕﾞ畁Πɸﾛ畾Χɘﾛ").intern());
            tTSplashAd.setSplashInteractionListener(new a());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.SplashAdListener
        public void onTimeout() {
            com.duoduo.util.v0.a.b(m2765("畡θɕﾞ畁Πɮﾖ畆Πɸﾛ畳Ϋɍﾖ畄Ρɍﾆ").intern(), m2765("畦ΧɌﾋ畛Ωɖ\uffdf畝Φɭﾖ畟έɖﾊ畆").intern());
            o0.d(m2765("畦ΧɌﾋ畛Ωɖﾬ畂Τɘﾌ畚Ήɽ").intern(), m2765("畦Ρɔﾚ畝νɍ").intern());
            MainActivity.this.b(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class o extends c.d {
        o() {
        }

        /* renamed from: ًًًٌٍٍََُُِِِِّْٕٖٖٟٟ٘ٙ٘ٚٙٙٓٔٙٓٔٔٝٝٙٓٙٞ٘  reason: not valid java name and contains not printable characters */
        private static String m2769(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26532));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47523));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2366));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍٍََََُِِِِّْْْٟٖٕٕٜٖٟٝٗٛٞٛٛٗٓٚٝ٘ٛٝٛٞٗ  reason: not valid java name and contains not printable characters */
        private static int m2770(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 746857589;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            MainActivity.this.t = d.e.b.g.a.L().i();
            if (MainActivity.this.t == null) {
                com.duoduo.util.v0.a.b(m2769("柷맓॒ﾞ柗맋३ﾖ某맋ॿﾛ查맀ॊﾖ柒맊ॊﾆ").intern(), m2769("柶맆य़ﾓ构맰ॎﾓ柅말ॖ\uffdf柢맂ॗﾓ柁맇ट").intern());
                MainActivity.this.x.sendEmptyMessageDelayed(1, 1000L);
                o0.d(m2769("柷맓॒ﾞ柗맋ॿﾻ柡맕ज़ﾑ某").intern(), m2769("柢맂ॗﾓ柁맇").intern());
            } else if (!MainActivity.this.f3873j) {
                MainActivity mainActivity = MainActivity.this;
                mainActivity.a(mainActivity.t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class p {

        /* renamed from: a  reason: collision with root package name */
        int f3905a;

        /* renamed from: b  reason: collision with root package name */
        int f3906b;

        /* renamed from: c  reason: collision with root package name */
        int f3907c;

        p(int i2, int i3, int i4) {
            this.f3905a = i2;
            this.f3906b = i3;
            this.f3907c = i4;
        }

        /* renamed from: ًٌَََُُِِّْٖٕٕٜٟٖٜٕٟٛٞٚٛٙٗٓٛٓ٘ٛٝٞ٘ٛٝٓٓٛٓ  reason: not valid java name and contains not printable characters */
        private static int m2771(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-808633120);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍَُُِٜٜٜٕٖٟٖٖٖٖٟٕٚٙٞٙٗٛٚٔٙٗ٘ٚٚٞٙٞٔٗ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m2772(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19260));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33453));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55203));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class q extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<MainActivity> f3909a;

        q(MainActivity mainActivity) {
            this.f3909a = new WeakReference<>(mainActivity);
        }

        /* renamed from: ًًًٍٍَُِّّْْٕٟٖٟٟٕٟٟٕٕٕٙٞٞٝ٘ٗٞٚٔٔٚٛٙٞٙٚٞ  reason: not valid java name and contains not printable characters */
        private static String m2773(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59845));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24599));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63267));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍَََُّّّّّّّْْٟٖٕٜٖٕٟٙٝٞٔٚٗٝ٘ٓٓٛ٘ٓٛٓٛ  reason: not valid java name and contains not printable characters */
        private static int m2774(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1613837466;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            FragmentActivity fragmentActivity = (MainActivity) this.f3909a.get();
            if (fragmentActivity != null && message.what == 1) {
                ((MainActivity) fragmentActivity).f3867d.cancel();
                if (d.e.b.a.ActivityHasStart && MainActivity.F == null) {
                    return;
                }
                if (!f0.a(m2773("\ue9b6恿\uf74cﾈ\ue9a0恳\uf770ﾚ\ue9a9恃\uf74bﾚ\ue9a8恲\uf774ﾖ\ue9ab恳\uf74cﾈ").intern(), false)) {
                    MainActivity.b(fragmentActivity);
                } else {
                    MainActivity.d((Activity) fragmentActivity);
                }
            }
        }
    }

    static {
        StubApp.interface11(4921);
    }

    private void p() {
        this.f3867d.schedule(this.v, d());
    }

    private void q() {
        String str = com.duoduo.util.b.UMENG_CHANNEL;
        if (str == null || !str.contains(m2723("\ua7c3뎒蒔ﾋꟾ뎜蒎").intern())) {
            o();
        } else {
            s();
        }
    }

    private void r() {
        int i2 = d.e.b.g.a.L().H;
        String intern = m2723("\ua7d9뎒蒭ﾐ\ua7f6뎙蒠ﾻ").intern();
        if (i2 == 1) {
            if (intern.equals(d.e.b.g.a.L().f7886k)) {
                b(1);
            } else {
                c(this.f3874k);
            }
        }
        if (d.e.b.g.a.L().H == 0) {
            if (intern.equals(d.e.b.g.a.L().f7884i)) {
                b(0);
            } else {
                a(this.f3874k);
            }
        }
        if (d.e.b.g.a.L().H == 3) {
            if (intern.equals(d.e.b.g.a.L().f7883h)) {
                b(3);
            } else {
                d(this.f3874k);
            }
        }
        if (d.e.b.g.a.L().H != 2) {
            return;
        }
        if (intern.equals(d.e.b.g.f.b().a(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒢ﾊ\ua7e4뎉蒎ﾒ\ua7d6뎹").intern(), ""))) {
            a(2);
            return;
        }
        e();
        this.f3874k.setVisibility(8);
        b(this.f3872i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void s() {
        int i2 = Build.VERSION.SDK_INT;
        String intern = m2723("\ua7f6뎓蒅ﾍꟸ뎔蒅\uffd1\ua7e7뎘蒓ﾒꟾ뎎蒒ﾖꟸ뎓蓏ﾭ\ua7d2뎼蒥ﾠ\ua7c7뎵蒮ﾱ\ua7d2뎢蒲ﾫ\ua7d6뎩蒤").intern();
        boolean z2 = true;
        if (i2 < 29) {
            z2 = d0.a((Context) this, intern);
        }
        if (z2) {
            u();
        } else if ((((System.currentTimeMillis() - f0.a(m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒄ﾍꟺ뎢蒅ﾖ\ua7f6뎑蒎ﾘ\ua7c8뎉蒈ﾒ\ua7f2").intern(), 0L)) / 1000) / 60) / 60 < 24) {
            u();
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intern);
            a(arrayList);
        }
    }

    private void t() {
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7d0뎹蒵ﾬ\ua7d1돝蒒ﾋ\ua7f6뎏蒕ﾳꟸ뎜蒅ﾬ\ua7e7뎑蒀ﾌꟿ뎼蒏ﾛ\ua7d1뎘蒄ﾛ").intern());
        o0.d(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾻ\ua7d2뎋蒄ﾑ\ua7e3").intern(), m2723("\ua7c4뎉蒀ﾍ\ua7e3뎱蒎ﾞ\ua7f3").intern());
        r();
        d.e.b.g.a.L().o();
        this.u = System.currentTimeMillis();
        if (this.f3868e == null) {
            this.f3868e = new Timer();
        }
        this.f3868e.schedule(new k(), d.e.b.g.a.L().J);
        this.f3867d.schedule(this.w, d.e.b.g.a.L().F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void u() {
        if (d.e.b.g.a.L().n()) {
            A = new h0(d.e.b.g.f.b().a(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒢ﾊ\ua7e4뎉蒎ﾒ\ua7d6뎹").intern(), ""));
            if (d.e.b.g.a.L().s()) {
                t();
            } else {
                p();
            }
        } else {
            p();
        }
        Intent intent = getIntent();
        if (intent != null) {
            E = intent.getStringExtra(m2723("\ua7f3뎜蒕ﾞ").intern());
        }
    }

    /* renamed from: ًًًًٌٌٍٍٍَُُِِِِّّْْْْْٖٜٟٗ٘ٙٞٙٝٙ٘ٙٗٔٚٓٞ  reason: not valid java name and contains not printable characters */
    private static String m2723(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42903));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46077));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34017));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍٍََُِْْٟٖٖٜٖٖٚٞٛٔٞٔٙٗٞٗٚٙٛٞ٘٘ٔٛٛٝ  reason: not valid java name and contains not printable characters */
    private static int m2724(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1102254864);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
        MainActivity.super.onDestroy();
        this.f3867d.cancel();
        this.x.removeCallbacksAndMessages(null);
        com.duoduo.data.model.y.f fVar = this.t;
        if (fVar != null) {
            fVar.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        return i2 == 4 || i2 == 3 || MainActivity.super.onKeyDown(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        MainActivity.super.onPause();
        o0.a((Activity) this);
        o0.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾜ\ua7e3뎔蒗ﾖ\ua7e3뎄").intern());
        canJumpImmediately = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        MainActivity.super.onResume();
        o0.b((Activity) this);
        o0.c(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾜ\ua7e3뎔蒗ﾖ\ua7e3뎄").intern());
        if (canJumpImmediately) {
            d((Activity) this);
        }
        canJumpImmediately = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements d0.g {

        /* loaded from: classes.dex */
        class a implements d.e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List f3889a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f3890b;

            a(List list, int i2) {
                this.f3889a = list;
                this.f3890b = i2;
            }

            /* renamed from: ًٍٍََُُُُِّْْٕٟٜٖٖٖٟٕٚ٘ٞٛٓٓٓٝٔٝ٘ٛٓٞٛٞٛٓٞ  reason: not valid java name and contains not printable characters */
            private static int m2749(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1349259934);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍٍٍٍٍٍَُُُُِِْْٖٜٕٖٜٕٜٜٞ٘٘ٔٓٛٚ٘ٚ٘ٔٝٓ  reason: not valid java name and contains not printable characters */
            private static String m2750(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 2064));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 31997));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64877));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r0v13, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
            /* JADX WARN: Type inference failed for: r0v7, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
            @Override // com.duoduo.ui.widgets.d.e
            public void a() {
                if (d0.a((Activity) MainActivity.this, this.f3889a).size() > 0) {
                    com.yanzhenjie.permission.b.a((Activity) MainActivity.this).d().a().a(1);
                    if (this.f3890b == 1) {
                        MainActivity.this.u();
                    } else {
                        MainActivity.this.finish();
                    }
                } else {
                    MainActivity.this.a(this.f3889a);
                }
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.duoduo.dj.MainActivity, android.app.Activity] */
            @Override // com.duoduo.ui.widgets.d.e
            public void onCancel() {
                if (this.f3890b == 1) {
                    MainActivity.this.u();
                } else {
                    MainActivity.this.finish();
                }
            }
        }

        h() {
        }

        /* renamed from: ًًٌٌٌٍٍٍٍٍُُِّْْْْْٖٜٟٕٟٟٛٛٓٞٙ٘ٛٞٛٝٙٚٚٓٞ  reason: not valid java name and contains not printable characters */
        private static String m2747(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25314));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15750));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58468));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍََََُُِْٜٕٟٖٓٙٛٙٗٓٚٚ٘ٝ٘٘ٗٞٔٙ٘ٚٗٓٚٝٙ  reason: not valid java name and contains not printable characters */
        private static int m2748(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1425665975;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list, boolean z) {
            MainActivity.this.u();
            if (z) {
                d0.d(list);
            }
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list) {
            d0.c(list);
            MainActivity.this.a(new a(list, d.e.b.g.f.b().a(m2747("抷㷶\ue403ﾍ抃㷢\ue401").intern(), m2747("抦㷣\ue40aﾖ抇㷢\ue434ﾚ抐㷫\ue40dﾌ抑㷯\ue40bﾑ抧㷨\ue405ﾝ抎㷣").intern(), 1)), list);
        }
    }

    private void d(ViewGroup viewGroup) {
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7c5뎘蒐ﾊ\ua7f2뎎蒕\uffdf\ua7c3뎒蒔ﾋꟾ뎜蒎\uffdf\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾻ").intern());
        d.e.b.g.a.L().j().loadSplashAd(new AdSlot.Builder().setCodeId(d.e.b.g.a.L().f7883h).setSupportDeepLink(true).setImageAcceptedSize(1080, 1920).build(), new n(viewGroup), 3000);
        o0.d(m2723("\ua7c3뎒蒔ﾋꟾ뎜蒎ﾬ\ua7e7뎑蒀ﾌꟿ뎼蒥").intern(), m2723("\ua7c4뎉蒀ﾍ\ua7e3뎱蒎ﾞ\ua7f3").intern());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.stub_ad_layout_dd);
        if (viewStub.getParent() != null) {
            viewStub.inflate();
        }
        this.f3872i = (RelativeLayout) findViewById(R.id.ad_layout_dd);
        this.f3870g = (ImageView) findViewById(R.id.dd_ad_image_top);
        this.f3871h = (Button) findViewById(R.id.btn_down_apk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.stub_ad_layout_extra);
        if (viewStub.getParent() != null) {
            viewStub.inflate();
        }
        this.n = (ImageView) findViewById(R.id.ad_image_top);
        this.l = findViewById(R.id.ad_layout_extra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g() {
        requestWindowFeature(1);
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = getWindow();
            window.clearFlags(201326592);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h() {
        Intent intent = getIntent();
        if (intent != null) {
            F = intent.getData();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.stub_tt_feed_ad_layout);
        if (viewStub.getParent() != null) {
            viewStub.inflate();
        }
        this.m = (FrameLayout) findViewById(R.id.tt_feed_ad_layout);
        this.o = (ImageView) findViewById(R.id.tt_feed_ad_image);
        this.p = (ImageView) findViewById(R.id.tt_ad_logo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j() {
        this.f3874k = (FrameLayout) findViewById(R.id.single_ad_layout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean k() {
        if (!d.e.b.a.ActivityHasStart || F != null) {
            return false;
        }
        finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("ꟸ뎓蒨ﾑꟾ뎉蒵ﾖꟺ뎘蒮ﾊ\ua7e3돜").intern());
        if (!this.f3873j) {
            a(true);
        }
    }

    private void m() {
        String intern = m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern();
        com.duoduo.util.v0.a.b(intern, m2723("\ua7d0뎹蒵ﾬ\ua7d1돝蒎ﾑ\ua7c4뎍蒍ﾞ\ua7e4뎕蒧ﾞꟾ뎑蒄ﾛ").intern());
        this.t = d.e.b.g.a.L().i();
        long currentTimeMillis = System.currentTimeMillis() - this.u;
        if (currentTimeMillis < d.e.b.g.a.L().f7880e && this.t == null) {
            d.e.a.a.c.b().a((int) (d.e.b.g.a.L().f7880e - currentTimeMillis), new o());
        } else if (this.t != null || !this.f3869f) {
            com.duoduo.data.model.y.f fVar = this.t;
            if (fVar != null && !this.f3873j) {
                a(fVar);
            }
        } else {
            com.duoduo.util.v0.a.b(intern, m2723("\ua7c5뎘蒀ﾓ\ua7b7뎮蒑ﾓ\ua7f6뎎蒉\uffdf\ua7d1뎜蒈ﾓ\ua7f2뎙蓀").intern());
            this.x.sendEmptyMessageDelayed(1, 1500L);
            o0.d(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾻ\ua7d2뎋蒄ﾑ\ua7e3").intern(), m2723("\ua7d1뎜蒈ﾓ\ua7f2뎙").intern());
        }
    }

    private void n() {
        boolean z2 = d.e.b.a.MainActivityHasStart;
        String intern = m2723("\ua7c2뎎蒄ﾍ\ua7d6뎞蒕ﾖꟸ뎓").intern();
        if (!z2) {
            d.e.b.a.MainActivityHasStart = true;
            o0.d(intern, m2723("\uf897\uefb2탎굗").intern());
            return;
        }
        o0.d(intern, m2723("\uf399\ue00dଵꤡ").intern());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o() {
        String[] strArr = {m2723("\ua7f6뎓蒅ﾍꟸ뎔蒅\uffd1\ua7e7뎘蒓ﾒꟾ뎎蒒ﾖꟸ뎓蓏ﾭ\ua7d2뎼蒥ﾠ\ua7c7뎵蒮ﾱ\ua7d2뎢蒲ﾫ\ua7d6뎩蒤").intern(), m2723("\ua7f6뎓蒅ﾍꟸ뎔蒅\uffd1\ua7e7뎘蒓ﾒꟾ뎎蒒ﾖꟸ뎓蓏ﾭ\ua7d2뎼蒥ﾠ\ua7d2뎥蒵ﾺ\ua7c5뎳蒠ﾳ\ua7c8뎮蒵ﾰ\ua7c5뎼蒦ﾺ").intern(), m2723("\ua7f6뎓蒅ﾍꟸ뎔蒅\uffd1\ua7e7뎘蒓ﾒꟾ뎎蒒ﾖꟸ뎓蓏ﾨ\ua7c5뎴蒵ﾺ\ua7c8뎸蒹ﾫ\ua7d2뎯蒯ﾾ\ua7db뎢蒲ﾫ\ua7d8뎯蒠ﾸ\ua7d2").intern()};
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        arrayList.add(1);
        arrayList.add(2);
        List<Integer> a2 = d.e.b.g.f.b().a(m2723("\ua7c2뎎蒄ﾍ\ua7d6뎞蒕ﾖꟸ뎓").intern(), m2723("\ua7db뎈蒀ﾑ\ua7f4뎕蒱ﾚ\ua7e5뎐蒈ﾌ\ua7e4뎔蒎ﾑ").intern(), arrayList);
        if (Build.VERSION.SDK_INT >= 29 && a2.contains(0)) {
            a2.remove((Object) 0);
        }
        ArrayList arrayList2 = new ArrayList();
        if (a2 != null && a2.size() > 0) {
            for (int i2 = 0; i2 < a2.size(); i2++) {
                int intValue = a2.get(i2).intValue();
                if (intValue >= 0 && intValue < strArr.length) {
                    String str = strArr[intValue];
                    if (!d0.a((Context) this, str)) {
                        arrayList2.add(str);
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            u();
        } else if ((((System.currentTimeMillis() - f0.a(m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒄ﾍꟺ뎢蒅ﾖ\ua7f6뎑蒎ﾘ\ua7c8뎉蒈ﾒ\ua7f2").intern(), 0L)) / 1000) / 60) / 60 < 24) {
            u();
        } else {
            List<String> a3 = com.yanzhenjie.permission.n.e.a((Context) this, (List<String>) arrayList2);
            com.duoduo.ui.widgets.m mVar = new com.duoduo.ui.widgets.m();
            mVar.a(a3);
            if (!f0.a(m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒓ﾖ\ua7e1뎜蒂ﾆ\ua7c8뎉蒈ﾏ\ua7e4").intern(), false)) {
                mVar.e();
            }
            mVar.setCancelable(false);
            mVar.a(new g(arrayList2));
            mVar.show(getFragmentManager(), m2723("\ua7e7뎘蒓ﾒꟾ뎎蒒ﾖꟸ뎓").intern());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(ViewGroup viewGroup) {
        IGdtSplashAd splashAd = DuoMobAdUtils.Ins.GdtIns.getSplashAd(this, d.e.b.g.a.L().f7885j, d.e.b.g.a.L().f7886k, new l());
        if (splashAd != null) {
            splashAd.fetchAndShowIn(viewGroup);
        }
        o0.d(m2723("\ua7d0뎹蒵ﾬ\ua7e7뎑蒀ﾌꟿ뎼蒥").intern(), m2723("\ua7c4뎉蒀ﾍ\ua7e3뎱蒎ﾞ\ua7f3").intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7d8뎓蓁ﾬ\ua7d3뎶蓁ﾾ\ua7f3뎻蒀ﾖꟻ뎘蒅ￅ\ua7b7").intern() + i2);
        this.f3874k.setVisibility(8);
        m();
    }

    private int c() {
        int i2;
        int i3 = -1;
        int i4 = -1;
        for (p pVar : this.q) {
            if (pVar.f3907c == 1 && (i2 = pVar.f3906b) > i4) {
                i3 = pVar.f3905a;
                i4 = i2;
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(FragmentActivity fragmentActivity) {
        j0 j0Var = new j0();
        j0Var.a(new d(fragmentActivity));
        t a2 = fragmentActivity.getSupportFragmentManager().a();
        a2.a((int) R.id.layout_root, j0Var);
        a2.f();
    }

    private void c(int i2) {
        this.r = i2;
        this.f3873j = true;
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7d8뎓蓁ﾭ\ua7f2뎜蒍\uffdf\ua7d6뎙蒲ﾗꟸ뎊蓛\uffdf").intern() + i2);
        o0.d(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾻ\ua7d2뎋蒄ﾑ\ua7e3").intern(), m2723("\ua7c4뎕蒎ﾈ\ua7c4뎈蒂ﾜ\ua7f2뎎蒒").intern() + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i2) {
        if (this.r == i2) {
            this.x.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(List<String> list) {
        d0.b(this, new h(), (String[]) list.toArray(new String[list.size()]));
        f0.b(m2723("\ua7e4뎕蒎ﾈ\ua7c8뎍蒄ﾍꟺ뎢蒅ﾖ\ua7f6뎑蒎ﾘ\ua7c8뎉蒈ﾒ\ua7f2").intern(), System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Activity activity) {
        if (canJumpImmediately) {
            Intent intent = new Intent(activity, RootActivity.class);
            intent.putExtra(m2723("\ua7f3뎜蒕ﾞ").intern(), E);
            Uri uri = F;
            if (uri != null) {
                intent.setData(uri);
                F = null;
            }
            activity.startActivity(intent);
            activity.finish();
            com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7c4뎕蒎ﾈ\ua7b7뎐蒀ﾖꟹ돝蒀ﾜ\ua7e3뎔蒗ﾖ\ua7e3뎄").intern());
            return;
        }
        canJumpImmediately = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Activity activity) {
        if (A != null && !d.e.b.a.ActivityHasStart) {
            Intent intent = new Intent(activity, RootActivity.class);
            intent.putExtra(m2723("\ua7f3뎜蒕ﾞ").intern(), m2723("\ua7ec돟蒠ﾜ\ua7e3뎔蒎ﾑ\ua7b5돇蓐ￓ\ua7b7돟蒯ﾞꟺ뎘蓃ￅ\ua7b5").intern() + A.f() + m2723("\ua7b5돑蓁\uffdd\ua7c2뎏蒍\uffdd\ua7ad돟").intern() + A.d() + m2723("\ua7b5뎀").intern());
            activity.startActivity(intent);
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity) {
        if (A != null && !d.e.b.a.ActivityHasStart) {
            Intent intent = new Intent(activity, RootActivity.class);
            intent.putExtra(m2723("\ua7f3뎜蒕ﾞ").intern(), m2723("\ua7ec돟蒠ﾜ\ua7e3뎔蒎ﾑ\ua7b5돇蓒ￓ\ua7b7돟蒴ﾍꟻ돟蓛\uffdd").intern() + A.d() + m2723("\ua7b5뎀").intern());
            activity.startActivity(intent);
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(d.e eVar, List<String> list) {
        List<String> a2 = com.yanzhenjie.permission.n.e.a((Context) this, list);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < a2.size(); i2++) {
            String intern = m2723("\ua7be").intern();
            if (i2 == 0) {
                sb.append(m2723("\ua7bf").intern());
                sb.append(a2.get(i2));
                sb.append(intern);
            } else {
                sb.append(m2723("鞖돕").intern());
                sb.append(a2.get(i2));
                sb.append(intern);
            }
        }
        String sb2 = sb.toString();
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(m2723("샔▭\uf1d2琈").intern());
        builder.setMessage(m2723("\ua7d3뎷\uddfbꛥ\u3097㩼ݖ갩").intern() + sb2 + m2723("샔▭篭넚\ue84a㠼\uefad餍쳴\uedc5\ue04c髁\ue99c㲀쨄갵윿앹ে갈ﰞ\ue295듣琈\uf0bf菭ཟ肑\ua7ba\ued69\uf1c9ￒ\ua7d3뎷\uddfbꛥ\ua7ba풾\u12b1쿮\ue9ba\uecfd탎").intern() + sb2 + m2723("샔▭篭넚쳴\uedc5쮞諗\ua7d3뎷\uddfbꛥ").intern());
        builder.setCancelable(false);
        builder.setPositiveButton(m2723("\uf42c㡃ﮏ").intern(), new i(eVar));
        builder.setNegativeButton(m2723("얆쐘ᒲ녹").intern(), new j(eVar));
        builder.create().show();
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [android.content.Context, com.duoduo.dj.App] */
    private void b(ViewGroup viewGroup) {
        viewGroup.setVisibility(0);
        A = new h0(d.e.b.g.f.b().a(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒢ﾊ\ua7e4뎉蒎ﾒ\ua7d6뎹").intern(), ""));
        if (A.a()) {
            d.b.a.c.f(App.d()).a(A.c()).a((d.b.a.u.f<Drawable>) new e()).a(this.f3870g);
        } else {
            b(2);
        }
    }

    private int d() {
        h0 h0Var = A;
        return (h0Var != null && h0Var.a()) ? A.b() * 1000 : d.g.a.a.a.DEFAULT_RETRY_SLEEP_TIME_MILLIS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(ViewGroup viewGroup) {
        try {
            DuoMobAdUtils.Ins.BaiduIns.getSplashAd(this, viewGroup, new m(), d.e.b.g.a.L().f7882g, d.e.b.g.a.L().f7884i, true);
            o0.d(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒠ﾻ").intern(), m2723("\ua7c4뎉蒀ﾍ\ua7e3뎱蒎ﾞ\ua7f3").intern());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        this.s = String.valueOf(i2);
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7d8뎓蓁ﾬ\ua7d3뎶蓁ﾾ\ua7f3뎮蒉ﾐ\ua7e0돇蓁").intern() + i2);
        c(i2);
    }

    private void a(boolean z2) {
        if (!this.f3873j) {
            int c2 = c();
            this.t = d.e.b.g.a.L().i();
            if (c2 != -1) {
                c(c2);
                return;
            }
            com.duoduo.data.model.y.f fVar = this.t;
            if (fVar != null) {
                a(fVar);
            } else if (!z2) {
                m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(com.duoduo.data.model.y.f fVar) {
        ImageView imageView;
        this.f3873j = true;
        com.duoduo.util.v0.a.b(m2723("\ua7c4뎍蒍ﾞ\ua7e4뎕蒶ﾖ\ua7e3뎕蒠ﾛ\ua7d6뎞蒕ﾖ\ua7e1뎔蒕ﾆ").intern(), m2723("\ua7d0뎹蒵ﾬ\ua7d1돝蒒ﾋ\ua7f6뎏蒕ﾬꟿ뎒蒖ﾹ\ua7f2뎘蒅ﾬ\ua7e7뎑蒀ﾌꟿ").intern());
        this.f3874k.setVisibility(8);
        if (fVar.g() == 1) {
            f();
            imageView = this.n;
        } else {
            i();
            imageView = this.o;
        }
        d.b.a.c.f(App.d()).a(fVar.c()).a((d.b.a.u.f<Drawable>) new a(fVar)).a(imageView);
    }
}
