package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.f;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class NativeVideoTsView extends FrameLayout implements c.a, f.a, ai.a {
    private AtomicBoolean A;

    /* renamed from: a  reason: collision with root package name */
    protected final k f2481a;

    /* renamed from: b  reason: collision with root package name */
    protected c f2482b;

    /* renamed from: c  reason: collision with root package name */
    protected FrameLayout f2483c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f2484d;

    /* renamed from: e  reason: collision with root package name */
    protected RelativeLayout f2485e;

    /* renamed from: f  reason: collision with root package name */
    protected ImageView f2486f;

    /* renamed from: g  reason: collision with root package name */
    protected ImageView f2487g;

    /* renamed from: h  reason: collision with root package name */
    protected ImageView f2488h;

    /* renamed from: i  reason: collision with root package name */
    protected String f2489i;

    /* renamed from: j  reason: collision with root package name */
    protected int f2490j;

    /* renamed from: k  reason: collision with root package name */
    AtomicBoolean f2491k;
    boolean l;
    public a m;
    private final Context n;
    private ViewGroup o;
    private boolean p;
    private boolean q;
    private boolean r;
    private long s;
    private final ai t;
    private boolean u;
    private final String v;
    private ViewStub w;
    private c.b x;
    private final AtomicBoolean y;
    private boolean z;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ٌٌٍََُِِّْٕٟٟٕٕٖٟٟٖٖٓٔ٘ٚٓ٘ٝٛٔٚٞٗٙٝٞٚٗٚٝٝ  reason: not valid java name and contains not printable characters */
        private static String m1611(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2432));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46436));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8026));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌُُُُِِِِّّّّٖٕٖٜٖٟٜٟٚٗٔٙٓٛٗٓٔٔٔٛٙٞ  reason: not valid java name and contains not printable characters */
        private static int m1612(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 624710157;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(boolean z, long j2, long j3, long j4, boolean z2);
    }

    public NativeVideoTsView(@g0 Context context, @g0 k kVar) {
        this(context, kVar, false);
    }

    private void c(boolean z) {
        if (this.f2481a != null && this.f2482b != null) {
            boolean q = q();
            r();
            if (q && this.f2482b.v()) {
                s.b(m1608("ᢂ\uee9c㔇ﾖᢺ\uee98㔥ﾖᢨ\uee98㔜ﾾᢨ\ueeab㔚ﾚᢻ").intern(), m1608("\u18af\uee95㔒ﾑ\u18ab\uee98㔥ﾖᢨ\uee98㔜ﾬᢸ\uee9c㔇ﾊᢿ\ueed0㕞ￒᢥ\uee8e㔵ﾍᢣ\uee90㔷ﾚᢸ\uee9c㔚ﾓᢜ\uee9c㔔ﾚᣤ\ueed4㕎").intern() + q + m1608("\ue7c0\uee90㔽ﾞᢸ\uee94㔅ﾚᢚ\uee94㔗ﾚᢣ\ueebe㔜ﾑᢸ\uee8f㔜ﾓᢠ\uee98㔁\uffd1ᢥ\uee8e㔣ﾓ\u18ad\uee84㔰ﾐᢡ\uee8d㔟ﾚᢸ\uee98㕛ￖᣱ").intern() + this.f2482b.v());
                b(true);
                d();
            } else if (!z || this.f2482b.v() || this.f2482b.s()) {
                if (this.f2482b.t() != null && this.f2482b.t().g()) {
                    this.f2482b.h();
                    c.b bVar = this.x;
                    if (bVar != null) {
                        bVar.d();
                    }
                }
            } else if (this.f2482b.t() != null && this.f2482b.t().i() && this.p) {
                if (m1608("ᢍ\ueeb1㔣ￒᢍ\ueeb1㕃ￏ").intern().equals(this.v)) {
                    this.f2482b.j();
                } else {
                    ((f) this.f2482b).g(q);
                }
                c.b bVar2 = this.x;
                if (bVar2 != null) {
                    bVar2.c();
                }
            }
        }
    }

    private void d() {
        a(0L, 0);
        this.x = null;
    }

    private void i() {
        addView(a(this.n));
        k();
    }

    private void j() {
        if ((this instanceof NativeDrawVideoTsView) && !this.f2491k.get() && h.b().r() != null) {
            this.f2488h.setImageBitmap(h.b().r());
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f2488h.getLayoutParams();
            int a2 = (int) ag.a(getContext(), this.f2490j);
            layoutParams.width = a2;
            layoutParams.height = a2;
            this.f2488h.setLayoutParams(layoutParams);
            this.f2491k.set(true);
        }
    }

    private void k() {
        this.f2482b = new f(this.n, this.f2483c, this.f2481a, this.f2489i, !v());
        l();
        this.o.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.1
            /* renamed from: ًًًٌٌٍٍََُُْْْْٕٟٟٖٜٕٖٜٛٔٓٞٚٗٚٗٝٛٛٚٝٝٝٓٝ  reason: not valid java name and contains not printable characters */
            private static int m1609(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1871830994);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍُُِّّّّْٜٜٜٜٟٖٜٗٚٚٛٞٙٚٛٓٞٞٗٚٛٚٗٝٚ  reason: not valid java name and contains not printable characters */
            private static String m1610(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 7189));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 62270));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 53702));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                NativeVideoTsView nativeVideoTsView = NativeVideoTsView.this;
                ((f) nativeVideoTsView.f2482b).a(nativeVideoTsView.o.getWidth(), NativeVideoTsView.this.o.getHeight());
                NativeVideoTsView.this.o.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
        });
    }

    private void l() {
        c cVar = this.f2482b;
        if (cVar != null) {
            cVar.e(this.p);
            ((f) this.f2482b).a((f.a) this);
            this.f2482b.a(this);
        }
    }

    private void m() {
        if (this.f2482b == null) {
            k();
        }
        if (this.f2482b != null && this.y.get()) {
            this.y.set(false);
            b();
            if (g()) {
                ag.a(this.f2485e, 8);
                ImageView imageView = this.f2487g;
                if (imageView != null) {
                    ag.a(imageView, 8);
                }
                this.f2482b.a(this.f2481a.t().g(), this.f2481a.G(), this.o.getWidth(), this.o.getHeight(), null, this.f2481a.J(), 0L, u());
                this.f2482b.d(false);
                return;
            }
            boolean v = this.f2482b.v();
            String intern = m1608("ᢂ\uee9c㔇ﾖᢺ\uee98㔥ﾖᢨ\uee98㔜ﾾᢨ\ueeab㔚ﾚᢻ").intern();
            if (v) {
                s.b(intern, m1608("\u18ad\uee89㔇ﾞ\u18af\uee95㔧ﾞᢿ\uee96㕞ﾒᢂ\uee9c㔇ﾖᢺ\uee98㔥ﾖᢨ\uee98㔜ﾼᢣ\uee93㔇ﾍᢣ\uee91㔟ﾚᢾ\ueed3㔚ﾌᢜ\uee91㔒ﾆᢏ\uee92㔞ﾏᢠ\uee98㔇ﾚᣤ\ueed4㕎").intern() + this.f2482b.v());
                b(true);
                return;
            }
            s.c(intern, m1608("\u18ad\uee89㔇ﾞ\u18af\uee95㔧ﾞᢿ\uee96㕝\uffd1ᣢ\ueed3㕝\uffd1ᣢ\uee90㔡ﾓᢅ\uee90㔔ﾼᢣ\uee8b㔖ﾍᣢ\ueed3㕝\uffd1ᣢ\ueeab㔺ﾬᢅ\ueebf㔿ﾺ").intern());
            f();
            ag.a(this.f2485e, 0);
        }
    }

    private void n() {
        this.m = null;
        h();
        o();
    }

    private void o() {
        if (!this.y.get()) {
            this.y.set(true);
            c cVar = this.f2482b;
            if (cVar != null) {
                cVar.a(true);
            }
        }
        this.A.set(false);
    }

    private void p() {
        c(aa.a(this, 50, 5));
        this.t.sendEmptyMessageDelayed(1, 500L);
    }

    private boolean q() {
        if (v()) {
            return false;
        }
        String intern = m1608("ᢿ\uee8d㔬ﾒᢹ\uee91㔇ﾖᢓ\uee93㔒ﾋᢥ\uee8b㔖ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔗ﾞᢸ\uee9c").intern();
        return com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔚ﾌᢓ\uee9b㔁ﾐᢡ\ueea2㔗ﾚᢸ\uee9c㔚ﾓᢓ\uee8d㔒ﾘᢩ").intern(), false) || com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔚ﾌᢪ\uee8f㔜ﾒᢺ\uee94㔗ﾚᢣ\uee99㔖ﾋ\u18ad\uee94㔟ﾏ\u18ad\uee9a㔖").intern(), false);
    }

    private void r() {
        if (!v()) {
            String intern = m1608("ᢿ\uee8d㔬ﾒᢹ\uee91㔇ﾖᢓ\uee93㔒ﾋᢥ\uee8b㔖ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔗ﾞᢸ\uee9c").intern();
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔚ﾌᢪ\uee8f㔜ﾒᢺ\uee94㔗ﾚᢣ\uee99㔖ﾋ\u18ad\uee94㔟ﾏ\u18ad\uee9a㔖").intern(), (Boolean) false);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔚ﾌᢓ\uee9b㔁ﾐᢡ\ueea2㔗ﾚᢸ\uee9c㔚ﾓᢓ\uee8d㔒ﾘᢩ").intern(), (Boolean) false);
        }
    }

    private void s() {
        c cVar = this.f2482b;
        String intern = m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔚ﾌᢓ\uee88㔃ﾛ\u18ad\uee89㔖ﾠᢪ\uee91㔒ﾘ").intern();
        String intern2 = m1608("ᢿ\uee8d㔬ﾒᢹ\uee91㔇ﾖᢓ\uee93㔒ﾋᢥ\uee8b㔖ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔗ﾞᢸ\uee9c").intern();
        if (!(cVar == null || v() || !com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, false))) {
            boolean a2 = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, m1608("ᢧ\uee98㔊ﾠᢢ\uee9c㔇ﾖᢺ\uee98㔬ﾉᢥ\uee99㔖ﾐᢓ\uee9e㔜ﾒᢼ\uee91㔖ﾋᢩ").intern(), false);
            long a3 = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔐ﾊᢾ\uee8f㔖ﾑᢸ\ueea2㔃ﾓ\u18ad\uee84㔬ﾏᢣ\uee8e㔚ﾋᢥ\uee92㔝").intern(), 0L);
            long a4 = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔇ﾐᢸ\uee9c㔟ﾠᢼ\uee91㔒ﾆᢓ\uee99㔆ﾍ\u18ad\uee89㔚ﾐᢢ").intern(), this.f2482b.o());
            long a5 = com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, m1608("ᢧ\uee98㔊ﾠᢺ\uee94㔗ﾚᢣ\ueea2㔗ﾊᢾ\uee9c㔇ﾖᢣ\uee93").intern(), this.f2482b.r());
            this.f2482b.d(a2);
            this.f2482b.a(a3);
            this.f2482b.b(a4);
            this.f2482b.c(a5);
            com.bytedance.sdk.openadsdk.multipro.d.a.a(intern2, intern, (Boolean) false);
            s.e(m1608("ᢁ\uee88㔟ﾋᢥ\ueead㔁ﾐ\u18af\uee98㔀ﾌ").intern(), m1608("ᢣ\uee93㔡ﾚᢿ\uee88㔞ﾚᢊ\uee98㔖ﾛᢂ\uee9c㔇ﾖᢺ\uee98㔥ﾖᢨ\uee98㔜ﾼᢣ\uee93㔇ﾍᢣ\uee91㔟ﾚᢾ\ueeb9㔒ﾋ\u18ad\ueed0㔚ﾌᢏ\uee92㔞ﾏᢠ\uee98㔇ﾚᣱ").intern() + a2 + m1608("ᣠ\uee8d㔜ﾌᢥ\uee89㔚ﾐᢢ\ueec0").intern() + a3 + m1608("ᣠ\uee89㔜ﾋ\u18ad\uee91㔣ﾓ\u18ad\uee84㔷ﾊᢾ\uee9c㔇ﾖᢣ\uee93㕎").intern() + a4 + m1608("ᣠ\uee99㔆ﾍ\u18ad\uee89㔚ﾐᢢ\ueec0").intern() + a5);
        }
    }

    private boolean t() {
        return 2 == n.h().c(af.d(this.f2481a.J()));
    }

    private boolean u() {
        return this.f2484d;
    }

    private boolean v() {
        return this.q;
    }

    private void w() {
        ag.e(this.f2487g);
        ag.e(this.f2485e);
    }

    /* renamed from: ٌٌٌٍٍََُُُِْٕٟٟٕٖٕٕٜٔٙٝٓٓٙٗ٘ٗٚٞٛٙٞٗٛٛٗٞٔ  reason: not valid java name and contains not printable characters */
    private static int m1607(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1964060122);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍََََُُِِِّْٖٟٕٕٕٖٜٖٛٓٙٙٝٞٔٞٞٓٞٛٛٓ٘  reason: not valid java name and contains not printable characters */
    private static String m1608(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6348));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61181));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13683));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        k kVar = this.f2481a;
        if (kVar != null) {
            int d2 = af.d(kVar.J());
            int c2 = n.h().c(d2);
            if (c2 == 1) {
                this.p = u.d(this.n);
            } else if (c2 == 2) {
                this.p = u.e(this.n) || u.d(this.n);
            } else if (c2 == 3) {
                this.p = false;
            } else if (c2 == 4) {
                this.l = true;
            }
            if (!this.q) {
                this.f2484d = n.h().a(d2);
            } else {
                this.f2484d = false;
            }
            if (m1608("ᢿ\uee8d㔟ﾞᢿ\uee95㔬ﾞᢨ").intern().equals(this.f2489i)) {
                this.p = true;
                this.f2484d = true;
            }
            c cVar = this.f2482b;
            if (cVar != null) {
                cVar.e(this.p);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void b(long j2, int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.f.a
    public void e() {
        c.b bVar = this.x;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void f() {
        ViewStub viewStub;
        if (this.n != null && (viewStub = this.w) != null && viewStub.getParent() != null && this.f2481a != null && this.f2485e == null) {
            this.f2485e = (RelativeLayout) this.w.inflate();
            if (!(this.f2481a.t() == null || this.f2481a.t().f() == null)) {
                e.a(this.n).a(this.f2481a.t().f(), this.f2486f);
            }
            this.f2486f = (ImageView) findViewById(z.e(this.n, m1608("ᢸ\uee89㔬ﾑ\u18ad\uee89㔚ﾉᢩ\ueea2㔅ﾖᢨ\uee98㔜ﾠᢥ\uee90㔔ﾠᢥ\uee99").intern()));
            this.f2488h = (ImageView) findViewById(z.e(this.n, m1608("ᢸ\uee89㔬ﾑ\u18ad\uee89㔚ﾉᢩ\ueea2㔅ﾖᢨ\uee98㔜ﾠᢼ\uee91㔒ﾆ").intern()));
            j();
        }
    }

    public boolean g() {
        return this.p;
    }

    public c getNativeVideoController() {
        return this.f2482b;
    }

    public void h() {
        h u;
        c cVar = this.f2482b;
        if (cVar != null && (u = cVar.u()) != null) {
            u.e();
            View s = u.s();
            if (s != null) {
                s.setVisibility(8);
                if (s.getParent() != null) {
                    ((ViewGroup) s.getParent()).removeView(s);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        c cVar;
        if (!(this.q || (aVar = this.m) == null || (cVar = this.f2482b) == null)) {
            aVar.a(cVar.v(), this.f2482b.r(), this.f2482b.o(), this.f2482b.m(), this.p);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        n();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        super.onWindowFocusChanged(z);
        s();
        if (!q() || (cVar4 = this.f2482b) == null || !cVar4.v()) {
            b();
            if (v() || !g() || (cVar2 = this.f2482b) == null || cVar2.s()) {
                if (g()) {
                    return;
                }
                if (!z && (cVar = this.f2482b) != null && cVar.t() != null && this.f2482b.t().g()) {
                    this.t.removeMessages(1);
                    c(false);
                } else if (z) {
                    this.t.obtainMessage(1).sendToTarget();
                }
            } else if (this.t == null) {
            } else {
                if (!z || (cVar3 = this.f2482b) == null || cVar3.v()) {
                    this.t.removeMessages(1);
                    c(false);
                    return;
                }
                this.t.obtainMessage(1).sendToTarget();
            }
        } else {
            r();
            ag.a(this.f2485e, 8);
            b(true);
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onWindowVisibilityChanged(int i2) {
        c cVar;
        c cVar2;
        c cVar3;
        super.onWindowVisibilityChanged(i2);
        s();
        if (this.z) {
            this.z = i2 == 0;
        }
        if (!q() || (cVar3 = this.f2482b) == null || !cVar3.v()) {
            b();
            if (!v() && g() && (cVar = this.f2482b) != null && !cVar.s()) {
                if (this.r) {
                    this.f2482b.a(this.f2481a.t().g(), this.f2481a.G(), this.o.getWidth(), this.o.getHeight(), null, this.f2481a.J(), this.s, u());
                    this.r = false;
                    ag.a(this.f2485e, 8);
                }
                if (i2 == 0 && this.t != null && (cVar2 = this.f2482b) != null && !cVar2.v()) {
                    this.t.obtainMessage(1).sendToTarget();
                    return;
                }
                return;
            }
            return;
        }
        r();
        ag.a(this.f2485e, 8);
        b(true);
        d();
    }

    public void setControllerStatusCallBack(a aVar) {
        this.m = aVar;
    }

    public void setDrawVideoListener(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        c cVar = this.f2482b;
        if (cVar != null) {
            ((f) cVar).a(drawVideoListener);
        }
    }

    public void setIsAutoPlay(boolean z) {
        if (!this.u) {
            int c2 = n.h().c(af.d(this.f2481a.J()));
            if (z && c2 != 4 && (!u.e(this.n) ? !u.d(this.n) : !t())) {
                z = false;
            }
            this.p = z;
            c cVar = this.f2482b;
            if (cVar != null) {
                cVar.e(this.p);
            }
            if (!this.p) {
                f();
                RelativeLayout relativeLayout = this.f2485e;
                if (relativeLayout != null) {
                    ag.a(relativeLayout, 0);
                    e.a(this.n).a(this.f2481a.t().f(), this.f2486f);
                }
            } else {
                ag.a(this.f2485e, 8);
            }
            this.u = true;
        }
    }

    public void setIsQuiet(boolean z) {
        this.f2484d = z;
        c cVar = this.f2482b;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    public void setNativeVideoAdListener(c.a aVar) {
        c cVar = this.f2482b;
        if (cVar != null) {
            cVar.a(aVar);
        }
    }

    public void setNativeVideoController(c cVar) {
        this.f2482b = cVar;
    }

    public void setVideoAdInteractionListener(c.b bVar) {
        this.x = bVar;
    }

    public void setVideoAdLoadListener(c.AbstractC0066c cVar) {
        c cVar2 = this.f2482b;
        if (cVar2 != null) {
            cVar2.a(cVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 4 || i2 == 8) {
            o();
        }
    }

    public NativeVideoTsView(@g0 Context context, @g0 k kVar, boolean z) {
        this(context, kVar, z, m1608("ᢩ\uee90㔑ﾚᢨ\uee98㔗ﾠ\u18ad\uee99").intern());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a(long j2, int i2) {
        c.b bVar = this.x;
        if (bVar != null) {
            bVar.a_();
        }
    }

    public NativeVideoTsView(@g0 Context context, @g0 k kVar, boolean z, String str) {
        super(context);
        this.p = true;
        this.f2484d = true;
        this.q = false;
        this.f2489i = m1608("ᢩ\uee90㔑ﾚᢨ\uee98㔗ﾠ\u18ad\uee99").intern();
        this.f2490j = 50;
        this.r = true;
        this.f2491k = new AtomicBoolean(false);
        this.t = new ai(this);
        this.u = false;
        this.v = Build.MODEL;
        this.l = false;
        this.y = new AtomicBoolean(false);
        this.z = true;
        this.A = new AtomicBoolean(false);
        this.f2489i = str;
        this.n = context;
        this.f2481a = kVar;
        this.q = z;
        setContentDescription(m1608("ᢂ\uee9c㔇ﾖᢺ\uee98㔥ﾖᢨ\uee98㔜ﾾᢨ\ueeab㔚ﾚᢻ").intern());
        b();
        i();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
    public void a(long j2, long j3) {
        c.b bVar = this.x;
        if (bVar != null) {
            bVar.a(j2, j3);
        }
    }

    private View a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(z.e(this.n, m1608("ᢸ\uee89㔬ﾑ\u18ad\uee89㔚ﾉᢩ\ueea2㔅ﾖᢨ\uee98㔜ﾠᢠ\uee9c㔊ﾐᢹ\uee89").intern()));
        layoutParams.gravity = 17;
        frameLayout.setVisibility(8);
        this.o = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        frameLayout2.setId(z.e(this.n, m1608("ᢸ\uee89㔬ﾑ\u18ad\uee89㔚ﾉᢩ\ueea2㔅ﾖᢨ\uee98㔜ﾠᢪ\uee8f㔒ﾒᢩ").intern()));
        layoutParams2.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout.addView(frameLayout2);
        this.f2483c = frameLayout2;
        ViewStub viewStub = new ViewStub(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        viewStub.setId(z.e(this.n, m1608("ᢸ\uee89㔬ﾑ\u18ad\uee89㔚ﾉᢩ\ueea2㔅ﾖᢨ\uee98㔜ﾠᢥ\uee90㔔ﾠ\u18af\uee92㔅ﾚᢾ\ueea2㔅ﾖᢩ\uee8a㔠ﾋᢹ\uee9f").intern()));
        viewStub.setLayoutResource(z.f(this.n, m1608("ᢸ\uee89㔬ﾑ\u18ad\uee89㔚ﾉᢩ\ueea2㔅ﾖᢨ\uee98㔜ﾠᢥ\uee90㔔ﾠ\u18af\uee92㔅ﾚᢾ\ueea2㔟ﾞᢵ\uee92㔆ﾋ").intern()));
        viewStub.setLayoutParams(layoutParams3);
        frameLayout.addView(viewStub);
        this.w = viewStub;
        return frameLayout;
    }

    public void b(boolean z) {
        c cVar = this.f2482b;
        if (cVar != null) {
            cVar.d(z);
            h u = this.f2482b.u();
            if (u != null) {
                u.w();
                View s = u.s();
                if (s != null) {
                    if (s.getParent() != null) {
                        ((ViewGroup) s.getParent()).removeView(s);
                    }
                    s.setVisibility(0);
                    addView(s);
                    u.a(this.f2481a, new WeakReference<>(this.n), false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        if (u.c(n.a()) != 0) {
            if (this.f2482b.t() != null) {
                if (this.f2482b.t().g()) {
                    c(false);
                    ai aiVar = this.t;
                    if (aiVar != null) {
                        aiVar.removeMessages(1);
                    }
                    a(true);
                    return;
                } else if (this.f2482b.t().i()) {
                    c(true);
                    ai aiVar2 = this.t;
                    if (aiVar2 != null) {
                        aiVar2.sendEmptyMessageDelayed(1, 500L);
                    }
                    a(false);
                    return;
                }
            }
            if (!g() && !this.A.get()) {
                this.A.set(true);
                w();
                this.f2482b.a(this.f2481a.t().g(), this.f2481a.G(), this.o.getWidth(), this.o.getHeight(), null, this.f2481a.J(), this.s, u());
                ai aiVar3 = this.t;
                if (aiVar3 != null) {
                    aiVar3.sendEmptyMessageDelayed(1, 500L);
                }
                a(false);
            }
        }
    }

    public boolean a(long j2, boolean z, boolean z2) {
        int i2;
        long j3;
        this.o.setVisibility(0);
        if (this.f2482b == null) {
            this.f2482b = new f(this.n, this.f2483c, this.f2481a, this.f2489i);
            l();
        }
        this.s = j2;
        if (!v()) {
            return true;
        }
        this.f2482b.b(false);
        boolean a2 = this.f2482b.a(this.f2481a.t().g(), this.f2481a.G(), this.o.getWidth(), this.o.getHeight(), null, this.f2481a.J(), j2, u());
        if ((j2 > 0 && !z && !z2) || (j2 > 0 && z)) {
            c cVar = this.f2482b;
            if (cVar != null) {
                long o = cVar.o();
                i2 = this.f2482b.q();
                j3 = o;
            } else {
                j3 = 0;
                i2 = 0;
            }
            d.a(this.n, this.f2481a, this.f2489i, m1608("ᢪ\uee98㔖ﾛᢓ\uee9e㔜ﾑᢸ\uee94㔝ﾊᢩ").intern(), j3, i2, af.a(this.f2481a, this.f2482b.n(), this.f2482b.t()));
        }
        return a2;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 1) {
            p();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.f.a
    public void a(int i2) {
        b();
    }

    protected void a(boolean z) {
        if (this.f2487g == null) {
            this.f2487g = new ImageView(getContext());
            if (h.b().r() != null) {
                this.f2487g.setImageBitmap(h.b().r());
            } else {
                this.f2487g.setImageResource(z.d(n.a(), m1608("ᢸ\uee89㔬ﾑᢩ\uee8a㔬ﾏᢠ\uee9c㔊ﾠᢺ\uee94㔗ﾚᢣ").intern()));
            }
            this.f2487g.setScaleType(ImageView.ScaleType.FIT_XY);
            int a2 = (int) ag.a(getContext(), this.f2490j);
            int a3 = (int) ag.a(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a2, a2);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = a3;
            layoutParams.bottomMargin = a3;
            this.o.addView(this.f2487g, layoutParams);
        }
        if (z) {
            this.f2487g.setVisibility(0);
        } else {
            this.f2487g.setVisibility(8);
        }
    }
}
