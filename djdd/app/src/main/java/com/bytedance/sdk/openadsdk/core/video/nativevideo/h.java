package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import a.b.a.h0;
import a.b.a.l0;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.c.b;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.b;
import com.bytedance.sdk.openadsdk.core.video.renderview.a;
import com.bytedance.sdk.openadsdk.core.video.renderview.b;
import com.bytedance.sdk.openadsdk.core.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.core.widget.d;
import com.bytedance.sdk.openadsdk.core.widget.e;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: NativeVideoLayout.java */
/* loaded from: classes.dex */
public class h implements b, a, d.a, e.b, ai.a {
    e A;
    d B;
    boolean C;
    com.bytedance.sdk.openadsdk.downloadnew.core.a D;
    c E;
    com.bytedance.sdk.openadsdk.core.a.a F;
    TTDrawFeedAd.DrawVideoListener G;
    boolean H;
    private View I;
    private TextView J;
    private TextView K;
    private final String L;

    /* renamed from: a  reason: collision with root package name */
    View f2526a;

    /* renamed from: b  reason: collision with root package name */
    b f2527b;

    /* renamed from: c  reason: collision with root package name */
    ImageView f2528c;

    /* renamed from: d  reason: collision with root package name */
    View f2529d;

    /* renamed from: e  reason: collision with root package name */
    View f2530e;

    /* renamed from: f  reason: collision with root package name */
    ImageView f2531f;

    /* renamed from: g  reason: collision with root package name */
    ViewStub f2532g;

    /* renamed from: h  reason: collision with root package name */
    View f2533h;

    /* renamed from: i  reason: collision with root package name */
    ImageView f2534i;

    /* renamed from: j  reason: collision with root package name */
    View f2535j;

    /* renamed from: k  reason: collision with root package name */
    RoundImageView f2536k;
    TextView l;
    TextView m;
    TextView n;
    ProgressBar o;
    ViewStub p;
    int q;
    int r;
    int s;
    int t;
    boolean u;
    boolean v;
    int w;
    EnumSet<b.a> x;
    k y;
    Context z;

    public h(Context context, View view, boolean z, EnumSet<b.a> enumSet, k kVar, c cVar, boolean z2) {
        this.u = true;
        this.C = true;
        this.H = true;
        this.L = Build.MODEL;
        if (!(this instanceof g)) {
            this.z = StubApp.getOrigApplicationContext(n.a().getApplicationContext());
            c(z2);
            this.f2526a = view;
            this.u = z;
            this.x = enumSet == null ? EnumSet.noneOf(b.a.class) : enumSet;
            this.E = cVar;
            this.y = kVar;
            c(8);
            a(context, this.f2526a);
            a();
            n();
        }
    }

    private void b(View view, Context context) {
        ViewStub viewStub;
        if (view != null && context != null && (viewStub = this.p) != null && viewStub.getParent() != null && this.I == null) {
            this.p.inflate();
            this.I = view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ西᠀팓ﾚ襮ᠰ팆ﾚ襲\u181b팀ﾍ襃᠃팄ﾆ襳\u181a팑ﾠ襸\u181d팄ﾈ").intern()));
            this.J = (TextView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ襾\u181a팑ﾋ襳᠁팺ﾛ襮\u180e팒").intern()));
            this.K = (TextView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ襮᠊팕ﾓ襽᠖").intern()));
        }
    }

    private int e(int i2) {
        if (this.s <= 0 || this.t <= 0) {
            return 0;
        }
        int dimensionPixelSize = this.z.getResources().getDimensionPixelSize(z.h(this.z, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃᠌팊ﾑ襨\u180e파ﾑ襹\u181d팺ﾒ襽᠗팍ﾚ襵᠈팍ﾋ").intern()));
        int dimensionPixelSize2 = this.z.getResources().getDimensionPixelSize(z.h(this.z, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃᠌팊ﾑ襨\u180e파ﾑ襹\u181d팺ﾒ襵᠁팍ﾚ襵᠈팍ﾋ").intern()));
        int i3 = (int) (this.t * ((i2 * 1.0f) / this.s));
        return i3 > dimensionPixelSize ? dimensionPixelSize : i3 < dimensionPixelSize2 ? dimensionPixelSize2 : i3;
    }

    private void f(int i2) {
        ag.a(this.f2535j, i2);
        ag.a(this.I, i2);
    }

    private void y() {
        Context context = this.z;
        if (context != null && this.f2526a != null) {
            View view = new View(context) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.2

                /* renamed from: b  reason: collision with root package name */
                private final AtomicBoolean f2539b = new AtomicBoolean(true);

                private void a() {
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar;
                    if (this.f2539b.getAndSet(false) && (aVar = h.this.D) != null) {
                        aVar.a();
                    }
                }

                private void b() {
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar;
                    if (!this.f2539b.getAndSet(true) && (aVar = h.this.D) != null) {
                        aVar.d();
                    }
                }

                /* renamed from: ًٌٌٌٌٍٍَِِّّّّْْٕٜٜٖٖٟٔٔٝ٘٘ٝٞٞٝٝٚٝٗٗٓٝ٘ٓ  reason: not valid java name and contains not printable characters */
                private static int m1669(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 2049942288;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٍَََُِّّٟٕٕٕٜٖٟٜٖٜٜٟٙٙٙٔٗٚٚٗٔٗٛٚٝ٘ٞٓٝ  reason: not valid java name and contains not printable characters */
                private static String m1670(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 63578));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 9925));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 341));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.View
                protected void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    a();
                }

                @Override // android.view.View
                protected void onDetachedFromWindow() {
                    super.onDetachedFromWindow();
                    b();
                }

                @Override // android.view.View
                public void onFinishTemporaryDetach() {
                    super.onFinishTemporaryDetach();
                    a();
                }

                @Override // android.view.View
                protected void onMeasure(int i2, int i3) {
                    super.onMeasure(0, 0);
                }

                @Override // android.view.View
                public void onStartTemporaryDetach() {
                    super.onStartTemporaryDetach();
                    b();
                }

                @Override // android.view.View
                public void onWindowFocusChanged(boolean z) {
                    super.onWindowFocusChanged(z);
                    com.bytedance.sdk.openadsdk.downloadnew.core.a aVar = h.this.D;
                    if (aVar == null) {
                        return;
                    }
                    if (z) {
                        aVar.b();
                    } else {
                        aVar.c();
                    }
                }
            };
            View view2 = this.f2526a;
            if (view2 instanceof ViewGroup) {
                ((ViewGroup) view2).addView(view, 0, new RelativeLayout.LayoutParams(0, 0));
            }
        }
    }

    private boolean z() {
        if (!m1666("襟ᡗ퍝ￎ褫ᠫ").intern().equals(this.L)) {
            if (!m1666("襑ᡚ").intern().equals(this.L)) {
                if (!m1666("襎ᡘ팑").intern().equals(this.L)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: ًًًٍٍَََََُِِّّْْٖٜٜٟٕٓٞٗٙٔٝٓٔٗٝٓٞٝٚٔٙٔٛ  reason: not valid java name and contains not printable characters */
    private static int m1665(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2067053186);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍَُُُِِِْْٜٜٕٟٕٙ٘ٓٔٗٛٙٔٗ٘٘٘ٔ٘ٝٚٓٛ  reason: not valid java name and contains not printable characters */
    private static String m1666(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35100));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6255));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54117));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(long j2) {
    }

    public void a(long j2, long j3) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v49, types: [com.bytedance.sdk.openadsdk.core.video.renderview.SSRenderTextureView] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.a(android.content.Context, android.view.View):void");
    }

    public void a(Message message) {
    }

    public void a(View view, boolean z) {
    }

    public void a(@h0 ViewGroup viewGroup) {
    }

    public void a(String str) {
    }

    public void a(boolean z) {
    }

    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceTexture surfaceTexture) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    public void b(@h0 ViewGroup viewGroup) {
    }

    public void b(boolean z) {
    }

    public boolean b(int i2) {
        return false;
    }

    public void c() {
    }

    public void c(boolean z) {
        this.C = z;
        com.bytedance.sdk.openadsdk.core.a.a aVar = this.F;
        if (aVar != null) {
            if (this.C) {
                aVar.a(true);
            } else {
                aVar.a(false);
            }
        }
    }

    public void d(int i2) {
        ag.a(this.f2526a, 0);
        com.bytedance.sdk.openadsdk.core.video.renderview.b bVar = this.f2527b;
        if (bVar != null) {
            bVar.setVisibility(i2);
        }
    }

    public void g() {
        this.o.setProgress(0);
        this.o.setSecondaryProgress(0);
        c(8);
        if (x()) {
            this.f2527b.setVisibility(8);
        }
        ImageView imageView = this.f2531f;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        c(8);
        ag.a(this.f2533h, 8);
        ag.a(this.f2534i, 8);
        ag.a(this.f2535j, 8);
        ag.a(this.f2536k, 8);
        ag.a(this.l, 8);
        ag.a(this.m, 8);
        e eVar = this.A;
        if (eVar != null) {
            eVar.a(true);
        }
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return this.u;
    }

    public void j() {
        a(true, false);
    }

    public boolean k() {
        return this.v;
    }

    public void l() {
    }

    public boolean m() {
        e eVar = this.A;
        return eVar != null && eVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        int i2;
        com.bytedance.sdk.openadsdk.core.a.a aVar;
        String intern = this.C ? m1666("襹᠂팇ﾚ襸᠊팁ﾠ襽᠋").intern() : m1666("襹᠂팇ﾚ襸᠊팁ﾠ襽᠋팺ﾓ襽᠁팁ﾖ襲᠈팕ﾞ襻᠊").intern();
        if (af.a(this.y)) {
            intern = this.C ? m1666("襸\u181d팄ﾈ襃\u180e팁").intern() : m1666("襸\u181d팄ﾈ襃\u180e팁ﾠ襰\u180e팋ﾛ襵᠁팂ﾏ襽᠈팀").intern();
            i2 = 6;
        } else if (af.c(this.y)) {
            intern = m1666("襮᠊팒ﾞ襮᠋팀ﾛ襃᠙파ﾛ襹᠀").intern();
            i2 = 7;
        } else if (af.d(this.y)) {
            intern = m1666("襺\u181a팉ﾓ襯᠌팗ﾚ襹᠁팺ﾖ襲\u181b팀ﾍ襯\u181b파ﾋ襵\u180e팉ﾠ襽᠋").intern();
            i2 = 5;
        } else {
            i2 = 1;
        }
        if (this.y.v() == 4) {
            this.D = com.bytedance.sdk.openadsdk.downloadnew.a.a(this.z, this.y, intern);
            this.D.a(2, new a.AbstractC0070a() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.1
                /* renamed from: ًًًٌٌٍٍََِِّّٕٟٟٕٖٕٕٜٗٝٚٙٝٝٛٝ٘٘ٛٔٞٙٝٚٙٗٚ  reason: not valid java name and contains not printable characters */
                private static String m1667(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 2188));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 64644));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 24557));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌََُُُِّْْٜٖٕٜٟٕٟٜٜٛٙٞٔٝٙٝ٘ٚٝٝ٘ٔ٘ٔ٘٘ٗٓٛ  reason: not valid java name and contains not printable characters */
                private static int m1668(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 1355383261;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a.AbstractC0070a
                public boolean a(int i3, k kVar, String str, String str2, Object obj) {
                    if (i3 == 2 && kVar != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        if (str2.equals(m1667("࣯ﳨ径ﾜࣧﳛ從ﾋ࣭ﳶ徙ﾠࣼﳨ後ﾆ").intern())) {
                            String intern2 = h.this.C ? m1667("࣯ﳨ径ﾜࣧﳛ從ﾋ࣭ﳶ徙").intern() : m1667("࣯ﳨ径ﾜࣧﳛ從ﾋ࣭ﳶ徙ﾠࣨﳡ徙ﾞࣥﳨ").intern();
                            h hVar = h.this;
                            com.bytedance.sdk.openadsdk.c.d.a(hVar.z, hVar.y, str, intern2, (JSONObject) null);
                            return false;
                        } else if (str2.equals(m1667("࣯ﳨ径ﾜࣧﳛ徂ﾏࣩﳪ").intern())) {
                            h hVar2 = h.this;
                            if (hVar2.C) {
                                Context context = hVar2.z;
                                k kVar2 = hVar2.y;
                                com.bytedance.sdk.openadsdk.c.d.q(context, kVar2, str, af.f(kVar2), null);
                            } else {
                                com.bytedance.sdk.openadsdk.c.d.p(hVar2.z, hVar2.y, str, m1667("࣯ﳨ径ﾜࣧﳛ徂ﾏࣩﳪ徲ﾛࣩﳰ後ﾖ\u08e0").intern(), null);
                            }
                            return false;
                        }
                    }
                    return true;
                }
            });
        }
        y();
        this.F = new com.bytedance.sdk.openadsdk.core.a.a(this.z, this.y, intern, i2);
        this.F.b(true);
        if (this.C) {
            this.F.a(true);
        } else {
            this.F.a(false);
        }
        this.F.a(this.E);
        this.F.c(true);
        com.bytedance.sdk.openadsdk.downloadnew.core.a aVar2 = this.D;
        if (aVar2 != null && (aVar = this.F) != null) {
            aVar.a(aVar2);
        }
    }

    public com.bytedance.sdk.openadsdk.core.video.renderview.b o() {
        return this.f2527b;
    }

    void p() {
        if (this.B != null && this.A == null) {
            long currentTimeMillis = System.currentTimeMillis();
            this.A = new e();
            this.A.a(this.z, this.f2526a);
            this.A.a(this.B, this);
            s.b(m1666("襩\u181c팀ﾫ襵᠂팀").intern(), m1666("襱ᠹ파ﾛ襹᠀팱ﾍ襽᠉팃ﾖ西ᠻ파ﾏ襐\u180e팜ﾐ襩\u181b퍅ﾊ襯᠊퍅ﾋ襵᠂팀\uffdf褦").intern() + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    public void q() {
        e eVar = this.A;
        if (eVar != null) {
            eVar.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        if (this.B != null) {
            return true;
        }
        s.e(m1666("襒᠊팒ﾳ襵᠙팀ﾩ襵᠊팒ﾳ襽᠖팊ﾊ襨").intern(), m1666("西\u180e팉ﾓ襾\u180e팆ﾔ褼᠆팖\uffdf襲\u181a팉ﾓ").intern());
        return false;
    }

    public View s() {
        return this.f2526a;
    }

    public void t() {
        ag.f(this.f2529d);
        ag.f(this.f2530e);
        if (this.f2528c.getVisibility() == 0) {
            ag.a(this.f2528c, 8);
        }
    }

    @l0(api = 14)
    @TargetApi(14)
    public void u() {
        ag.a(this.f2526a, 0);
        com.bytedance.sdk.openadsdk.core.video.renderview.b bVar = this.f2527b;
        if (bVar != null) {
            View view = bVar.getView();
            if (view instanceof TextureView) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int indexOfChild = viewGroup.indexOfChild(view);
                    viewGroup.removeView(view);
                    viewGroup.addView(view, indexOfChild);
                }
            }
            ag.a(view, 8);
            ag.a(view, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v() {
        ag.a(this.f2533h, 8);
        ag.a(this.f2534i, 8);
        ag.a(this.f2535j, 8);
        ag.a(this.f2536k, 8);
        ag.a(this.l, 8);
        ag.a(this.m, 8);
        ag.a(this.n, 8);
    }

    public void w() {
        ag.e(this.f2529d);
        ag.e(this.f2530e);
        ImageView imageView = this.f2531f;
        if (imageView != null) {
            ag.e(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x() {
        return !this.x.contains(b.a.f2495c) || this.u;
    }

    public void f() {
        ag.e(this.f2529d);
    }

    public void d() {
        k kVar;
        ag.f(this.f2529d);
        ag.f(this.f2530e);
        if (!(this.f2531f == null || (kVar = this.y) == null || kVar.t() == null || this.y.t().f() == null)) {
            ag.f(this.f2531f);
            com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.t().f(), this.f2531f);
        }
        if (this.f2528c.getVisibility() == 0) {
            ag.a(this.f2528c, 8);
        }
    }

    public void c(int i2, int i3) {
        this.s = i2;
        this.t = i3;
    }

    public void e() {
        a(false, this.u);
        v();
    }

    public void b(boolean z, boolean z2) {
        ImageView imageView = this.f2528c;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageResource(z.d(this.z, m1666("襨\u181b팺ﾏ襰\u180e팜ﾠ襱᠀팓ﾚ襾\u180e팗ﾠ襨᠊팝ﾋ襬\u180e팂ﾚ").intern()));
        } else {
            imageView.setImageResource(z.d(this.z, m1666("襨\u181b팺ﾌ襨᠀팕ﾠ襱᠀팓ﾚ襾\u180e팗ﾠ襨᠊팝ﾋ襬\u180e팂ﾚ").intern()));
        }
    }

    public void c(@h0 ViewGroup viewGroup) {
        if (viewGroup != null) {
            if (this.f2526a.getParent() != null) {
                ((ViewGroup) this.f2526a.getParent()).removeView(this.f2526a);
            }
            viewGroup.addView(this.f2526a);
            c(0);
        }
    }

    public void b(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = this.f2526a.getLayoutParams();
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.width = i2;
        }
        if (i3 == -1 || i3 == -2 || i3 > 0) {
            layoutParams.height = i3;
        }
        this.f2526a.setLayoutParams(layoutParams);
    }

    public void d(boolean z) {
        this.H = z;
    }

    public void c(int i2) {
        this.w = i2;
        ag.a(this.f2526a, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == this.f2527b.getHolder()) {
            this.v = false;
            if (r()) {
                this.B.b(this, surfaceHolder);
            }
        }
    }

    public h(Context context, View view, boolean z, EnumSet<b.a> enumSet, k kVar, c cVar) {
        this(context, view, z, enumSet, kVar, cVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, Context context) {
        ViewStub viewStub;
        if (view != null && context != null && (viewStub = this.f2532g) != null && viewStub.getParent() != null && this.f2533h == null) {
            this.f2533h = this.f2532g.inflate();
            this.f2534i = (ImageView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ襺᠆팋ﾖ襯᠇팺ﾜ襳᠙팀ﾍ襃᠆팈ﾞ襻᠊").intern()));
            this.f2535j = view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ西᠀팓ﾚ襮ᠰ팆ﾚ襲\u181b팀ﾍ襃᠃팄ﾆ襳\u181a팑").intern()));
            this.f2536k = (RoundImageView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ襰᠀팂ﾐ襃᠆팈ﾞ襻᠊").intern()));
            this.l = (TextView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃᠍팑ﾑ襃\u180e팁ﾠ襵᠂팄ﾘ襹ᠰ팑ﾉ").intern()));
            this.m = (TextView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ襲\u180e팈ﾚ").intern()));
            this.n = (TextView) view.findViewById(z.e(context, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃\u180e팁ﾠ襾\u181a팑ﾋ襳᠁").intern()));
        }
    }

    public boolean a(int i2, r rVar) {
        e eVar = this.A;
        return eVar == null || eVar.a(i2, rVar);
    }

    public void a(a aVar) {
        if (aVar instanceof d) {
            this.B = (d) aVar;
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f2527b.a(this);
        this.f2528c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.3
            /* renamed from: ًٌٌٌٌٍٍٍََُِِِْْٖٕٟٜٖٟٟٗٙٔ٘ٞٙٗٔٛٛٛ٘ٔ٘ٚٙٔ  reason: not valid java name and contains not printable characters */
            private static int m1671(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1997304382;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍٍٍٍٍَُْْْْٕٟٕٜٖٖٟٟٕٟٝٙٛٛٗٗٔٗ٘ٔٓٓٓٝٔٔٛ  reason: not valid java name and contains not printable characters */
            private static String m1672(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 54938));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 57600));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 55142));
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
                if (h.this.r()) {
                    TextView textView = h.this.n;
                    if (textView == null || textView.getVisibility() != 0) {
                        h hVar = h.this;
                        hVar.B.a(hVar, view);
                    }
                }
            }
        });
    }

    public void a(int i2, int i3) {
        if (i2 == -1) {
            i2 = ag.b(this.z);
        }
        if (i2 > 0) {
            this.q = i2;
            if (i() || h() || this.x.contains(b.a.f2496d)) {
                this.r = i3;
            } else {
                this.r = e(i2);
            }
            b(this.q, this.r);
        }
    }

    public void a(int i2) {
        s.c(m1666("襌\u181d팊ﾘ襮᠊팖ﾌ").intern(), m1666("襯᠊팑ﾬ襹᠊팎ﾯ襮᠀팂ﾍ襹\u181c팖ￒ襬᠊팗ﾜ襹᠁팑ￂ").intern() + i2);
        ag.a(this.o, 0);
        this.o.setProgress(i2);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void a(k kVar, WeakReference<Context> weakReference, boolean z) {
        String str;
        String str2;
        k kVar2;
        k kVar3;
        k kVar4;
        if (kVar != null) {
            a(false, this.u);
            a(this.f2526a, n.a());
            View view = this.f2533h;
            if (view != null) {
                ag.a(view, 0);
            }
            ImageView imageView = this.f2534i;
            if (imageView != null) {
                ag.a(imageView, 0);
            }
            if (af.a(this.y)) {
                b(this.f2526a, n.a());
                ag.a(this.f2535j, 8);
                ag.a(this.f2534i, 0);
                ag.a(this.I, 0);
                ag.a(this.J, 0);
                ag.a(this.K, 0);
                if (this.K != null && u.c(n.a()) == 0) {
                    ag.a(this.K, 8);
                }
                View view2 = this.f2533h;
                if (view2 != null) {
                    view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.4
                        /* renamed from: ٌٌٌٌٌٍٍٍُِِِّّّْٕٜٜٕٟٕٟٓٗٓٛٓٚٗ٘ٓٛٛٓٝٚٝٙٚ  reason: not valid java name and contains not printable characters */
                        private static String m1673(String str3) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str3.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 55116));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 58786));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 41465));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًٌٌٌٍَََََِِّْْْٟٖٕٕٟٜٟ٘٘ٝٚٞ٘ٞٔٚٗٗٚٓٛٓ  reason: not valid java name and contains not printable characters */
                        private static int m1674(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 1992449503;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view3) {
                            c cVar = h.this.E;
                            if (cVar != null) {
                                ((a) cVar).g();
                                TTDrawFeedAd.DrawVideoListener drawVideoListener = h.this.G;
                                if (drawVideoListener != null) {
                                    drawVideoListener.onClickRetry();
                                }
                            }
                        }
                    });
                }
                if (!(this.f2534i == null || (kVar4 = this.y) == null || kVar4.t() == null || this.y.t().f() == null)) {
                    com.bytedance.sdk.openadsdk.core.video.c.b.a((long) this.y.t().d(), this.y.t().g(), new b.AbstractC0065b() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.h.5
                        /* renamed from: ٌٌٌٍٍََِِّْْْٜٜٟٖٜٝٛٗٙٝٗٞٛٛ٘ٗٔٗٗٙ٘ٙٓٛٚٛٛ  reason: not valid java name and contains not printable characters */
                        private static String m1675(String str3) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str3.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 6921));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 59482));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 31820));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًٌٌٍٍٍٍََََُِِّّّّْْْٟٟٜٕٜٟٟٙٗٚ٘ٙ٘ٝٛٚ٘  reason: not valid java name and contains not printable characters */
                        private static int m1676(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1277659711);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.video.c.b.AbstractC0065b
                        public void a(Bitmap bitmap) {
                            if (bitmap != null) {
                                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) h.this.f2534i.getLayoutParams();
                                if (bitmap.getWidth() > bitmap.getHeight()) {
                                    layoutParams.width = ag.b(n.a());
                                    layoutParams.height = (bitmap.getHeight() * ag.b(n.a())) / bitmap.getWidth();
                                    layoutParams.addRule(13);
                                    h.this.f2534i.setLayoutParams(layoutParams);
                                }
                                h.this.f2534i.setImageBitmap(bitmap);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.g.e.a(h.this.z).a(h.this.y.t().f(), h.this.f2534i);
                        }
                    });
                }
            } else {
                ag.a(this.f2535j, 0);
                if (!(this.f2534i == null || (kVar3 = this.y) == null || kVar3.t() == null || this.y.t().f() == null)) {
                    com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.t().f(), this.f2534i);
                }
            }
            if (!TextUtils.isEmpty(kVar.u())) {
                str = kVar.u();
            } else if (!TextUtils.isEmpty(kVar.D())) {
                str = kVar.D();
            } else {
                str = !TextUtils.isEmpty(kVar.E()) ? kVar.E() : "";
            }
            if (this.f2536k != null && (kVar2 = this.y) != null && kVar2.w() != null && this.y.w().a() != null) {
                ag.a(this.f2536k, 0);
                ag.a(this.l, 4);
                com.bytedance.sdk.openadsdk.g.e.a(this.z).a(this.y.w().a(), this.f2536k);
                this.f2536k.setOnClickListener(this.F);
                this.f2536k.setOnTouchListener(this.F);
            } else if (!TextUtils.isEmpty(str)) {
                ag.a(this.f2536k, 4);
                ag.a(this.l, 0);
                TextView textView = this.l;
                if (textView != null) {
                    textView.setText(str.substring(0, 1));
                    this.l.setOnClickListener(this.F);
                    this.l.setOnTouchListener(this.F);
                }
            }
            if (this.m != null && !TextUtils.isEmpty(str)) {
                this.m.setText(str);
            }
            ag.a(this.m, 0);
            ag.a(this.n, 0);
            int v = kVar.v();
            String intern = m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃᠂팊ﾝ襵᠃팀ﾠ襻᠀팺ﾛ襹\u181b팄ﾖ襰").intern();
            if (v == 2 || v == 3) {
                str2 = z.a(this.z, intern);
            } else if (v == 4) {
                str2 = z.a(this.z, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃᠋팊ﾈ襲᠃팊ﾞ襸ᠰ팄ﾏ襷").intern());
            } else if (v != 5) {
                str2 = z.a(this.z, intern);
            } else {
                str2 = z.a(this.z, m1666("襨\u181b팺ﾉ襵᠋팀ﾐ襃᠋파ﾞ襰ᠰ팕ﾗ襳᠁팀").intern());
            }
            TextView textView2 = this.n;
            if (textView2 != null) {
                textView2.setText(str2);
                this.n.setOnClickListener(this.F);
                this.n.setOnTouchListener(this.F);
            }
            TextView textView3 = this.J;
            if (textView3 != null) {
                textView3.setText(str2);
                this.J.setOnClickListener(this.F);
                this.J.setOnTouchListener(this.F);
            }
            if (!this.H) {
                f(4);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == this.f2527b.getHolder()) {
            this.v = true;
            if (r()) {
                this.B.a(this, surfaceHolder);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (surfaceHolder == this.f2527b.getHolder() && r()) {
            this.B.a(this, surfaceHolder, i2, i3, i4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public void a(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.v = true;
        if (r()) {
            this.B.a(this, surfaceTexture);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.renderview.a
    public boolean a(SurfaceTexture surfaceTexture) {
        this.v = false;
        if (!r()) {
            return true;
        }
        this.B.b(this, surfaceTexture);
        return true;
    }

    public void a(boolean z, boolean z2, boolean z3) {
        int i2 = 0;
        ag.a(this.o, 0);
        ImageView imageView = this.f2528c;
        if (!z || this.f2529d.getVisibility() == 0) {
            i2 = 8;
        }
        ag.a(imageView, i2);
    }

    public void a(boolean z, boolean z2) {
        ag.a(this.o, z ? 0 : 8);
        ag.a(this.f2528c, 8);
    }

    public void a(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.G = drawVideoListener;
        com.bytedance.sdk.openadsdk.core.a.a aVar = this.F;
        if (aVar != null) {
            aVar.a(drawVideoListener);
        }
    }
}
