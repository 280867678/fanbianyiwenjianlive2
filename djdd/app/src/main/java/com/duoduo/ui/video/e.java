package com.duoduo.ui.video;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.support.v4.view.v;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.f;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.e.d.h1.m;
import d.e.d.h1.s;
import d.e.d.o;
import fr.castorflex.android.verticalviewpager.VerticalViewPager;
import java.util.List;
import org.json.JSONObject;

/* compiled from: FlyVideoDetailFragment.java */
/* loaded from: classes.dex */
public class e extends m {
    private static final String e1 = "FlyVideoDetailFragment";
    private static int f1 = s.a(App.d(), h.DP_WIDTH);
    private VerticalViewPager S0;
    private RelativeLayout T0;
    private c U0;
    private FrameLayout V0;
    private int W0 = -1;
    private boolean Y0 = false;
    ViewPager.l c1 = new a();
    ViewPager.j d1 = new b();
    private List<Video> a1 = d.e.b.a.VideoList;
    private int b1 = d.e.b.a.VideoIndex;
    private Video Z0 = this.a1.get(this.b1);
    private i X0 = i.C0();

    /* compiled from: FlyVideoDetailFragment.java */
    /* loaded from: classes.dex */
    class a extends ViewPager.l {
        a() {
        }

        /* renamed from: ًٌٌٌٍٍَََُُُُِّْٟٕٜٕٜٖٔٞٛٞٝٙٓٛٙٛٞٙٔٔٓٙٚٛ  reason: not valid java name and contains not printable characters */
        private static int m3225(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1536726352;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍَُُُِِّّْْْْٜٟٕٜٜٟٜٕٚ٘ٞٓٛٔٛٝ٘ٗٚٞ٘ٙٞٓ  reason: not valid java name and contains not printable characters */
        private static String m3226(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ '\t'));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3854));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26153));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void onPageScrolled(int i2, float f2, int i3) {
            com.duoduo.util.v0.a.b(m3226("Oར晐ﾩ`ཪ晌ﾐMཫ晝ﾞ`ར景ﾍhཀྵ晄ﾚgེ").intern(), m3226("dཌྷ晜ﾍ{ཫ晇ﾋ@ཪ昉ￂ4༮").intern() + i2 + m3226("%༮晙ﾐzཧ晝ﾖfའ晦ﾙoཽ晌ﾋ)༳昔\uffdf").intern() + f2 + m3226("%༮晙ﾐzཧ晝ﾖfའ晦ﾙoཽ晌ﾋYཧ晑ﾚeཽ昉ￂ4༮").intern() + i3);
            e.this.b1 = i2;
        }
    }

    /* compiled from: FlyVideoDetailFragment.java */
    /* loaded from: classes.dex */
    class b implements ViewPager.j {
        b() {
        }

        /* renamed from: ًًٌٍٍََُُُُِّْْْْٖٖٕٕٕٜٖٟٝٙٗٛٓٙٛ٘ٛٗٚٗٓٛٙ  reason: not valid java name and contains not printable characters */
        private static int m3227(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1533729727;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٌٍٍُُُِِّّٜٖٖٖٜٖٜٟٗٗٙٝٝٞٗٔ٘ٓٚٗٛٛٛٚٞ  reason: not valid java name and contains not printable characters */
        private static String m3228(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27610));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57302));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29764));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(View view, float f2) {
            View findViewById;
            ViewGroup viewGroup = (ViewGroup) view;
            com.duoduo.util.v0.a.b(m3228("殜\udfba琽ﾩ殳\udfb2琡ﾐ殞\udfb3琰ﾞ殳\udfba琂ﾍ殻\udfb1琩ﾚ殴\udfa2").intern(), m3228("殪\udfb7琣ﾚ毴\udfbf琠\uffdf毧\udfeb瑤").intern() + view.getId() + m3228("毶\udff6琴ﾐ殩\udfbf琰ﾖ段\udfb8瑤ￂ毧\udff6").intern() + f2);
            if (!(f2 >= CropImageView.DEFAULT_ASPECT_RATIO || viewGroup.getId() == e.this.b1 || (findViewById = viewGroup.findViewById(R.id.room_container)) == null || findViewById.getParent() == null || !(findViewById.getParent() instanceof ViewGroup))) {
                ((ViewGroup) findViewById.getParent()).removeView(findViewById);
            }
            if (viewGroup.getId() == e.this.b1 && f2 == CropImageView.DEFAULT_ASPECT_RATIO && e.this.b1 != e.this.W0) {
                if (e.this.T0.getParent() != null && (e.this.T0.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) e.this.T0.getParent()).removeView(e.this.T0);
                }
                if (!e.this.Y0) {
                    e.this.h().a().a(e.this.V0.getId(), e.this.X0).f();
                    e.this.Y0 = true;
                }
                e eVar = e.this;
                eVar.Z0 = (Video) eVar.a1.get(e.this.b1);
                e.this.X0.a(e.this.Z0);
                viewGroup.addView(e.this.T0);
                e eVar2 = e.this;
                eVar2.W0 = eVar2.b1;
            }
        }
    }

    /* compiled from: FlyVideoDetailFragment.java */
    /* loaded from: classes.dex */
    class c extends v {
        c() {
        }

        /* renamed from: ًٌٍٍٍُُّّْْٟٜٖٜٖٜٕٕٕٔٙٗٙٓٝ٘ٗٓٔٗ٘ٞٚٚٞٓٗٞٝ  reason: not valid java name and contains not printable characters */
        private static int m3229(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1694589026;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٍَََََُُِّْٟٟٖٕٖٛٗٝٔٓٛٔ٘ٗٝ٘ٔٔٗ٘٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m3230(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28463));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47349));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59346));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
            viewGroup.removeView(viewGroup.findViewById(i2));
        }

        public int getCount() {
            return e.this.a1.size();
        }

        public Object instantiateItem(ViewGroup viewGroup, int i2) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(m3229(493773617), (ViewGroup) null);
            inflate.setId(i2);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_video_cover);
            Video video = (Video) e.this.a1.get(i2);
            double b2 = video.b();
            double d2 = e.f1;
            Double.isNaN(d2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(e.f1, (int) (d2 * b2));
            layoutParams.addRule(13, -1);
            imageView.setLayoutParams(layoutParams);
            com.duoduo.util.u0.b.a(video.c(), imageView);
            viewGroup.addView(inflate);
            return inflate;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    public e() {
        this.I0 = true;
        this.f0 = k0.b(m3224(-1245328705));
        this.g0 = k0.b(m3224(-1245327651));
        this.J0 = false;
        this.K0 = false;
        this.X0.b(this.Z0);
    }

    private void J0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = new q(q.b.Category);
            this.H0.f3681e = g2.getInt(g.PARAM_KEY_ID);
            this.H0.f3682f = g2.getString(g.PARAM_KEY_TITLE);
            q qVar = this.H0;
            qVar.f3678b = q.c.MusicLib;
            qVar.f3679c = q.c.ChannelList;
        }
    }

    /* renamed from: ًٌٌٌٍٍَََُِّّّْْْٖٕٜٕٟٖٟٜٞٙٝٛٓٗٛٛٝٞٙ٘٘ٔٗ  reason: not valid java name and contains not printable characters */
    private static String m3223(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34646));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60511));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57090));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍََُُُِِّّّْٟٕٖٟٖٕٟٜٕٖ٘ٛٙٝٛٞٙٔٔٙٙٓٚ  reason: not valid java name and contains not printable characters */
    private static int m3224(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1293552438);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        Video video;
        if (this.H0 == null || (video = this.Z0) == null) {
            return null;
        }
        return d.e.b.c.k(video.f3577a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected void D0() {
        this.F0.setVisibility(8);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    @Override // d.e.d.h1.m
    protected void G0() {
    }

    public void a0() {
        e.super.a0();
    }

    public void e0() {
        e.super.e0();
        o0.b(m3223("蜀\uec36\udf66ﾚ蜹\uec1b\udf67ﾋ蜷\uec36\udf6eﾹ蜤\uec3e\udf65ﾒ蜳\uec31\udf76").intern());
    }

    public void f0() {
        e.super.f0();
        o0.c(m3223("蜀\uec36\udf66ﾚ蜹\uec1b\udf67ﾋ蜷\uec36\udf6eﾹ蜤\uec3e\udf65ﾒ蜳\uec31\udf76").intern());
        this.X0.a(this.Z0);
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3224(-1245263266);
    }

    public final void c(Bundle bundle) {
        e.super.c(bundle);
        J0();
        q qVar = this.H0;
        String intern = m3223("蜀\uec36\udf66ﾚ蜹\uec1b\udf67ﾋ蜷\uec36\udf6e").intern();
        if (qVar != null) {
            o0.d(intern, qVar.b());
        } else {
            o0.d(intern, m3223("蜃\uec31\udf69ﾑ蜹\uec28\udf6cﾬ蜤\uec3c").intern());
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0 = (VerticalViewPager) view.findViewById(R.id.data_view);
        this.T0 = (RelativeLayout) LayoutInflater.from(App.d()).inflate(m3224(-1245263240), (ViewGroup) null);
        this.V0 = (FrameLayout) this.T0.findViewById(R.id.fragment_container);
        this.U0 = new c();
        this.S0.setOnPageChangeListener(this.c1);
        this.S0.setPageTransformer(false, this.d1);
        this.S0.setAdapter(this.U0);
        RootActivity.a(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        if (!m.b(jSONObject) && Video.a(jSONObject) == null) {
        }
    }

    public static e a(q qVar) {
        e eVar = new e();
        eVar.m(a(qVar.f3682f, qVar.f3681e));
        return eVar;
    }

    protected static Bundle a(String str, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt(g.PARAM_KEY_ID, i2);
        bundle.putString(g.PARAM_KEY_TITLE, str);
        return bundle;
    }
}
