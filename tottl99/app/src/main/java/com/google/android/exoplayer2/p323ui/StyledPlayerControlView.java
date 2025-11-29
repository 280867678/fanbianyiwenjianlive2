package com.google.android.exoplayer2.p323ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.p005d.C0466f;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.p323ui.AbstractC4457u0;
import com.google.android.exoplayer2.p323ui.StyledPlayerControlView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.AbstractC2047j0;
import p063c.p118i.p119a.p120a.AbstractC2091k1;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2478q0;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2090k0;
import p063c.p118i.p119a.p120a.C2176l1;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2497t0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2403j;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2405k;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2410n;
import p063c.p118i.p119a.p120a.p164o2.C2387f;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.C2426e0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView */
/* loaded from: classes.dex */
public class StyledPlayerControlView extends FrameLayout {

    /* renamed from: A */
    private final Drawable f16739A;

    /* renamed from: A0 */
    private AbstractC4382l f16740A0;

    /* renamed from: B */
    private final Drawable f16741B;

    /* renamed from: B0 */
    private AbstractC4382l f16742B0;

    /* renamed from: C */
    private final float f16743C;

    /* renamed from: C0 */
    private AbstractC4460v0 f16744C0;

    /* renamed from: D */
    private final float f16745D;

    /* renamed from: D0 */
    private ImageView f16746D0;

    /* renamed from: E0 */
    private ImageView f16747E0;

    /* renamed from: F0 */
    private ImageView f16748F0;

    /* renamed from: G */
    private final String f16749G;

    /* renamed from: G0 */
    private View f16750G0;

    /* renamed from: H */
    private final String f16751H;

    /* renamed from: I */
    private final Drawable f16752I;

    /* renamed from: J */
    private final Drawable f16753J;

    /* renamed from: K */
    private final String f16754K;

    /* renamed from: L */
    private final String f16755L;

    /* renamed from: M */
    private final Drawable f16756M;

    /* renamed from: N */
    private final Drawable f16757N;

    /* renamed from: O */
    private final String f16758O;

    /* renamed from: P */
    private final String f16759P;

    /* renamed from: Q */
    private AbstractC2183m1 f16760Q;

    /* renamed from: R */
    private AbstractC2047j0 f16761R;

    /* renamed from: S */
    private AbstractC4375e f16762S;

    /* renamed from: T */
    private AbstractC2091k1 f16763T;

    /* renamed from: U */
    private AbstractC4374d f16764U;

    /* renamed from: V */
    private boolean f16765V;

    /* renamed from: W */
    private boolean f16766W;

    /* renamed from: a */
    private final View$OnClickListenerC4373c f16767a;

    /* renamed from: a0 */
    private boolean f16768a0;

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC4384n> f16769b;

    /* renamed from: b0 */
    private boolean f16770b0;

    /* renamed from: c */
    private final View f16771c;

    /* renamed from: c0 */
    private boolean f16772c0;

    /* renamed from: d */
    private final View f16773d;

    /* renamed from: d0 */
    private int f16774d0;

    /* renamed from: e */
    private final View f16775e;

    /* renamed from: e0 */
    private int f16776e0;

    /* renamed from: f */
    private final View f16777f;

    /* renamed from: f0 */
    private int f16778f0;

    /* renamed from: g */
    private final View f16779g;

    /* renamed from: g0 */
    private long[] f16780g0;

    /* renamed from: h */
    private final TextView f16781h;

    /* renamed from: h0 */
    private boolean[] f16782h0;

    /* renamed from: i */
    private final TextView f16783i;

    /* renamed from: i0 */
    private long[] f16784i0;

    /* renamed from: j */
    private final ImageView f16785j;

    /* renamed from: j0 */
    private boolean[] f16786j0;

    /* renamed from: k */
    private final ImageView f16787k;

    /* renamed from: k0 */
    private long f16788k0;

    /* renamed from: l */
    private final View f16789l;

    /* renamed from: l0 */
    private long f16790l0;

    /* renamed from: m */
    private final TextView f16791m;

    /* renamed from: m0 */
    private long f16792m0;

    /* renamed from: n */
    private final TextView f16793n;

    /* renamed from: n0 */
    private C4430r0 f16794n0;

    /* renamed from: o */
    private final AbstractC4457u0 f16795o;

    /* renamed from: o0 */
    private Resources f16796o0;

    /* renamed from: p */
    private final StringBuilder f16797p;

    /* renamed from: p0 */
    private int f16798p0;

    /* renamed from: q */
    private final Formatter f16799q;

    /* renamed from: q0 */
    private RecyclerView f16800q0;

    /* renamed from: r */
    private final AbstractC2521y1.C2523b f16801r;

    /* renamed from: r0 */
    private C4377g f16802r0;

    /* renamed from: s */
    private final AbstractC2521y1.C2524c f16803s;

    /* renamed from: s0 */
    private C4379i f16804s0;

    /* renamed from: t */
    private final Runnable f16805t;

    /* renamed from: t0 */
    private PopupWindow f16806t0;

    /* renamed from: u */
    private final Drawable f16807u;

    /* renamed from: u0 */
    private String[] f16808u0;

    /* renamed from: v */
    private final Drawable f16809v;

    /* renamed from: v0 */
    private int[] f16810v0;

    /* renamed from: w */
    private final Drawable f16811w;

    /* renamed from: w0 */
    private int f16812w0;

    /* renamed from: x */
    private final String f16813x;

    /* renamed from: x0 */
    private boolean f16814x0;

    /* renamed from: y */
    private final String f16815y;

    /* renamed from: y0 */
    private int f16816y0;

    /* renamed from: z */
    private final String f16817z;

    /* renamed from: z0 */
    private C2387f f16818z0;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$b */
    /* loaded from: classes.dex */
    public final class C4372b extends AbstractC4382l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C4372b() {
            super();
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: i */
        public /* synthetic */ void mo15519j(View view) {
            if (StyledPlayerControlView.this.f16818z0 != null) {
                C2387f.C2393e mo8771G = StyledPlayerControlView.this.f16818z0.mo8766s().mo8771G();
                for (int i = 0; i < this.f16841a.size(); i++) {
                    mo8771G = mo8771G.mo8786e(this.f16841a.get(i).intValue());
                }
                ((C2387f) C2427f.m11766e(StyledPlayerControlView.this.f16818z0)).mo8764K(mo8771G);
            }
            StyledPlayerControlView.this.f16802r0.mo15527c(1, StyledPlayerControlView.this.getResources().getString(C4418n0.f17040w));
            StyledPlayerControlView.this.f16806t0.dismiss();
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l
        /* renamed from: b */
        public void mo15516b(List<Integer> list, List<C4381k> list2, AbstractC2403j.C2404a c2404a) {
            boolean z;
            C4377g c4377g;
            String str;
            Resources resources;
            int i;
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    z = false;
                    break;
                }
                int intValue = list.get(i2).intValue();
                C2247s0 mo8812e = c2404a.mo8812e(intValue);
                if (StyledPlayerControlView.this.f16818z0 != null && StyledPlayerControlView.this.f16818z0.mo8766s().mo8774K(intValue, mo8812e)) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (list2.isEmpty()) {
                c4377g = StyledPlayerControlView.this.f16802r0;
                resources = StyledPlayerControlView.this.getResources();
                i = C4418n0.f17041x;
            } else if (z) {
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    C4381k c4381k = list2.get(i3);
                    if (c4381k.f16840e) {
                        c4377g = StyledPlayerControlView.this.f16802r0;
                        str = c4381k.f16839d;
                        c4377g.mo15527c(1, str);
                        break;
                    }
                }
                this.f16841a = list;
                this.f16842b = list2;
                this.f16843c = c2404a;
            } else {
                c4377g = StyledPlayerControlView.this.f16802r0;
                resources = StyledPlayerControlView.this.getResources();
                i = C4418n0.f17040w;
            }
            str = resources.getString(i);
            c4377g.mo15527c(1, str);
            this.f16841a = list;
            this.f16842b = list2;
            this.f16843c = c2404a;
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l
        /* renamed from: f */
        public void mo15517f(C4383m c4383m) {
            boolean z;
            c4383m.f16845a.setText(C4418n0.f17040w);
            C2387f.C2391d mo8766s = ((C2387f) C2427f.m11766e(StyledPlayerControlView.this.f16818z0)).mo8766s();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f16841a.size()) {
                    z = false;
                    break;
                }
                int intValue = this.f16841a.get(i2).intValue();
                if (mo8766s.mo8774K(intValue, ((AbstractC2403j.C2404a) C2427f.m11766e(this.f16843c)).mo8812e(intValue))) {
                    z = true;
                    break;
                }
                i2++;
            }
            View view = c4383m.f16846b;
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
            c4383m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.g
                {
                    StyledPlayerControlView.C4372b.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4372b.this.mo15519j(view2);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l
        /* renamed from: h */
        public void mo15518h(String str) {
            StyledPlayerControlView.this.f16802r0.mo15527c(1, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$c */
    /* loaded from: classes.dex */
    public final class View$OnClickListenerC4373c implements AbstractC2183m1.AbstractC2184a, AbstractC4457u0.AbstractC4458a, View.OnClickListener, PopupWindow.OnDismissListener {
        private View$OnClickListenerC4373c() {
            StyledPlayerControlView.this = r1;
        }

        @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0.AbstractC4458a
        /* renamed from: a */
        public void mo15416a(AbstractC4457u0 abstractC4457u0, long j) {
            if (StyledPlayerControlView.this.f16793n != null) {
                StyledPlayerControlView.this.f16793n.setText(C2458p0.m11953d0(StyledPlayerControlView.this.f16797p, StyledPlayerControlView.this.f16799q, j));
            }
        }

        @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0.AbstractC4458a
        /* renamed from: b */
        public void mo15417b(AbstractC4457u0 abstractC4457u0, long j, boolean z) {
            StyledPlayerControlView.this.f16772c0 = false;
            if (!z && StyledPlayerControlView.this.f16760Q != null) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.m19157o0(styledPlayerControlView.f16760Q, j);
            }
            StyledPlayerControlView.this.f16794n0.mo15638U();
        }

        @Override // com.google.android.exoplayer2.p323ui.AbstractC4457u0.AbstractC4458a
        /* renamed from: c */
        public void mo15418c(AbstractC4457u0 abstractC4457u0, long j) {
            StyledPlayerControlView.this.f16772c0 = true;
            if (StyledPlayerControlView.this.f16793n != null) {
                StyledPlayerControlView.this.f16793n.setText(C2458p0.m11953d0(StyledPlayerControlView.this.f16797p, StyledPlayerControlView.this.f16799q, j));
            }
            StyledPlayerControlView.this.f16794n0.mo15637T();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerControlView styledPlayerControlView;
            RecyclerView.AbstractC0662h abstractC0662h;
            AbstractC2183m1 abstractC2183m1 = StyledPlayerControlView.this.f16760Q;
            if (abstractC2183m1 == null) {
                return;
            }
            StyledPlayerControlView.this.f16794n0.mo15638U();
            if (StyledPlayerControlView.this.f16773d == view) {
                StyledPlayerControlView.this.f16761R.mo7855j(abstractC2183m1);
            } else if (StyledPlayerControlView.this.f16771c == view) {
                StyledPlayerControlView.this.f16761R.mo7854i(abstractC2183m1);
            } else if (StyledPlayerControlView.this.f16777f == view) {
                if (abstractC2183m1.mo8232G() == 4) {
                    return;
                }
                StyledPlayerControlView.this.f16761R.mo7848c(abstractC2183m1);
            } else if (StyledPlayerControlView.this.f16779g == view) {
                StyledPlayerControlView.this.f16761R.mo7850e(abstractC2183m1);
            } else if (StyledPlayerControlView.this.f16775e == view) {
                StyledPlayerControlView.this.m19127S(abstractC2183m1);
            } else if (StyledPlayerControlView.this.f16785j == view) {
                StyledPlayerControlView.this.f16761R.mo7847b(abstractC2183m1, C2426e0.m11760a(abstractC2183m1.mo8237Q(), StyledPlayerControlView.this.f16778f0));
            } else if (StyledPlayerControlView.this.f16787k == view) {
                StyledPlayerControlView.this.f16761R.mo7852g(abstractC2183m1, !abstractC2183m1.mo8240T());
            } else {
                if (StyledPlayerControlView.this.f16750G0 == view) {
                    StyledPlayerControlView.this.f16794n0.mo15637T();
                    styledPlayerControlView = StyledPlayerControlView.this;
                    abstractC0662h = styledPlayerControlView.f16802r0;
                } else if (StyledPlayerControlView.this.f16746D0 != view) {
                    return;
                } else {
                    StyledPlayerControlView.this.f16794n0.mo15637T();
                    styledPlayerControlView = StyledPlayerControlView.this;
                    abstractC0662h = styledPlayerControlView.f16740A0;
                }
                styledPlayerControlView.m19128T(abstractC0662h);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (StyledPlayerControlView.this.f16814x0) {
                StyledPlayerControlView.this.f16794n0.mo15638U();
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
            if (c2185b.mo8262c(5, 6)) {
                StyledPlayerControlView.this.m19173x0();
            }
            if (c2185b.mo8262c(5, 6, 8)) {
                StyledPlayerControlView.this.m19175y0();
            }
            if (c2185b.mo7128b(9)) {
                StyledPlayerControlView.this.m19177z0();
            }
            if (c2185b.mo7128b(10)) {
                StyledPlayerControlView.this.m19112D0();
            }
            if (c2185b.mo8262c(9, 10, 12, 0)) {
                StyledPlayerControlView.this.m19171w0();
            }
            if (c2185b.mo8262c(12, 0)) {
                StyledPlayerControlView.this.m19114E0();
            }
            if (c2185b.mo7128b(13)) {
                StyledPlayerControlView.this.m19108B0();
            }
            if (c2185b.mo7128b(2)) {
                StyledPlayerControlView.this.m19116F0();
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo32896x285eed75(boolean z) {
            C2176l1.m10373b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo32895x87d9a236(boolean z) {
            C2176l1.m10374c(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2176l1.m10375d(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2176l1.m10376e(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2176l1.m10377f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onMediaItemTransition(C1585a1 c1585a1, int i) {
            C2176l1.m10378g(this, c1585a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            C2176l1.m10379h(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackParametersChanged(C2048j1 c2048j1) {
            C2176l1.m10380i(this, c2048j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            C2176l1.m10381j(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo32894x54c8497(int i) {
            C2176l1.m10382k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerError(C2414p0 c2414p0) {
            C2176l1.m10383l(this, c2414p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2176l1.m10384m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2176l1.m10385n(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2176l1.m10386o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onSeekProcessed() {
            C2176l1.m10387p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2176l1.m10388q(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2176l1.m10389r(this, list);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i) {
            C2176l1.m10390s(this, abstractC2521y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
            C2176l1.m10391t(this, abstractC2521y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTracksChanged(C2247s0 c2247s0, C2406l c2406l) {
            C2176l1.m10392u(this, c2247s0, c2406l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4374d {
        /* renamed from: a */
        void mo15522a(boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$e */
    /* loaded from: classes.dex */
    public interface AbstractC4375e {
        /* renamed from: a */
        void mo15523a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$f */
    /* loaded from: classes.dex */
    public final class C4376f extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        private final TextView f16821a;

        /* renamed from: b */
        private final TextView f16822b;

        /* renamed from: c */
        private final ImageView f16823c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4376f(View view) {
            super(view);
            StyledPlayerControlView.this = r1;
            this.f16821a = (TextView) view.findViewById(C4410j0.f16990t);
            this.f16822b = (TextView) view.findViewById(C4410j0.f16965N);
            this.f16823c = (ImageView) view.findViewById(C4410j0.f16989s);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.h
                {
                    StyledPlayerControlView.C4376f.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4376f.this.mo15524e(view2);
                }
            });
        }

        /* renamed from: d */
        public /* synthetic */ void mo15524e(View view) {
            StyledPlayerControlView.this.m19149j0(getAdapterPosition());
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$g */
    /* loaded from: classes.dex */
    public class C4377g extends RecyclerView.AbstractC0662h<C4376f> {

        /* renamed from: a */
        private final String[] f16825a;

        /* renamed from: b */
        private final String[] f16826b;

        /* renamed from: c */
        private final Drawable[] f16827c;

        public C4377g(String[] strArr, Drawable[] drawableArr) {
            StyledPlayerControlView.this = r1;
            this.f16825a = strArr;
            this.f16826b = new String[strArr.length];
            this.f16827c = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: a */
        public void onBindViewHolder(C4376f c4376f, int i) {
            c4376f.f16821a.setText(this.f16825a[i]);
            if (this.f16826b[i] == null) {
                c4376f.f16822b.setVisibility(8);
            } else {
                c4376f.f16822b.setText(this.f16826b[i]);
            }
            Drawable drawable = this.f16827c[i];
            ImageView imageView = c4376f.f16823c;
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageDrawable(this.f16827c[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: b */
        public C4376f mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4376f(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4414l0.f17008g, (ViewGroup) null));
        }

        /* renamed from: c */
        public void mo15527c(int i, String str) {
            this.f16826b[i] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemCount() {
            return this.f16825a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public long getItemId(int i) {
            return i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$h */
    /* loaded from: classes.dex */
    public final class C4378h extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        private final TextView f16829a;

        /* renamed from: b */
        private final View f16830b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4378h(View view) {
            super(view);
            StyledPlayerControlView.this = r1;
            this.f16829a = (TextView) view.findViewById(C4410j0.f16968Q);
            this.f16830b = view.findViewById(C4410j0.f16977g);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.i
                {
                    StyledPlayerControlView.C4378h.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4378h.this.mo15528d(view2);
                }
            });
        }

        /* renamed from: c */
        public /* synthetic */ void mo15528d(View view) {
            StyledPlayerControlView.this.m19151k0(getAdapterPosition());
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$i */
    /* loaded from: classes.dex */
    public class C4379i extends RecyclerView.AbstractC0662h<C4378h> {

        /* renamed from: a */
        private String[] f16832a = new String[0];

        /* renamed from: b */
        private int f16833b;

        public C4379i() {
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: a */
        public void mo15529a(String[] strArr, int i) {
            this.f16832a = strArr;
            this.f16833b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: b */
        public void onBindViewHolder(C4378h c4378h, int i) {
            if (i < this.f16832a.length) {
                c4378h.f16829a.setText(this.f16832a[i]);
            }
            c4378h.f16830b.setVisibility(i == this.f16833b ? 0 : 4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: c */
        public C4378h mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4378h(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4414l0.f17009h, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemCount() {
            return this.f16832a.length;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$j */
    /* loaded from: classes.dex */
    public final class C4380j extends AbstractC4382l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C4380j() {
            super();
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: i */
        public /* synthetic */ void mo15533j(View view) {
            if (StyledPlayerControlView.this.f16818z0 != null) {
                C2387f.C2393e mo8771G = StyledPlayerControlView.this.f16818z0.mo8766s().mo8771G();
                for (int i = 0; i < this.f16841a.size(); i++) {
                    int intValue = this.f16841a.get(i).intValue();
                    mo8771G = mo8771G.mo8786e(intValue).mo8788i(intValue, true);
                }
                ((C2387f) C2427f.m11766e(StyledPlayerControlView.this.f16818z0)).mo8764K(mo8771G);
                StyledPlayerControlView.this.f16806t0.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l
        /* renamed from: b */
        public void mo15516b(List<Integer> list, List<C4381k> list2, AbstractC2403j.C2404a c2404a) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= list2.size()) {
                    break;
                } else if (list2.get(i).f16840e) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (StyledPlayerControlView.this.f16746D0 != null) {
                ImageView imageView = StyledPlayerControlView.this.f16746D0;
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                imageView.setImageDrawable(z ? styledPlayerControlView.f16752I : styledPlayerControlView.f16753J);
                StyledPlayerControlView.this.f16746D0.setContentDescription(z ? StyledPlayerControlView.this.f16754K : StyledPlayerControlView.this.f16755L);
            }
            this.f16841a = list;
            this.f16842b = list2;
            this.f16843c = c2404a;
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l, androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: e */
        public void onBindViewHolder(C4383m c4383m, int i) {
            super.onBindViewHolder(c4383m, i);
            if (i > 0) {
                c4383m.f16846b.setVisibility(this.f16842b.get(i + (-1)).f16840e ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l
        /* renamed from: f */
        public void mo15517f(C4383m c4383m) {
            boolean z;
            c4383m.f16845a.setText(C4418n0.f17041x);
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f16842b.size()) {
                    z = true;
                    break;
                } else if (this.f16842b.get(i2).f16840e) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            View view = c4383m.f16846b;
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
            c4383m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.j
                {
                    StyledPlayerControlView.C4380j.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4380j.this.mo15533j(view2);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4382l
        /* renamed from: h */
        public void mo15518h(String str) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$k */
    /* loaded from: classes.dex */
    public static final class C4381k {

        /* renamed from: a */
        public final int f16836a;

        /* renamed from: b */
        public final int f16837b;

        /* renamed from: c */
        public final int f16838c;

        /* renamed from: d */
        public final String f16839d;

        /* renamed from: e */
        public final boolean f16840e;

        public C4381k(int i, int i2, int i3, String str, boolean z) {
            this.f16836a = i;
            this.f16837b = i2;
            this.f16838c = i3;
            this.f16839d = str;
            this.f16840e = z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC4382l extends RecyclerView.AbstractC0662h<C4383m> {

        /* renamed from: a */
        protected List<Integer> f16841a = new ArrayList();

        /* renamed from: b */
        protected List<C4381k> f16842b = new ArrayList();

        /* renamed from: c */
        protected AbstractC2403j.C2404a f16843c = null;

        public AbstractC4382l() {
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: c */
        public /* synthetic */ void mo15535d(C4381k c4381k, View view) {
            if (this.f16843c == null || StyledPlayerControlView.this.f16818z0 == null) {
                return;
            }
            C2387f.C2393e mo8771G = StyledPlayerControlView.this.f16818z0.mo8766s().mo8771G();
            for (int i = 0; i < this.f16841a.size(); i++) {
                int intValue = this.f16841a.get(i).intValue();
                mo8771G = intValue == c4381k.f16836a ? mo8771G.mo8789j(intValue, ((AbstractC2403j.C2404a) C2427f.m11766e(this.f16843c)).mo8812e(intValue), new C2387f.C2394f(c4381k.f16837b, c4381k.f16838c)).mo8788i(intValue, false) : mo8771G.mo8786e(intValue).mo8788i(intValue, true);
            }
            ((C2387f) C2427f.m11766e(StyledPlayerControlView.this.f16818z0)).mo8764K(mo8771G);
            mo15518h(c4381k.f16839d);
            StyledPlayerControlView.this.f16806t0.dismiss();
        }

        /* renamed from: a */
        public void mo15534a() {
            this.f16842b = Collections.emptyList();
            this.f16843c = null;
        }

        /* renamed from: b */
        public abstract void mo15516b(List<Integer> list, List<C4381k> list2, AbstractC2403j.C2404a c2404a);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: e */
        public void onBindViewHolder(C4383m c4383m, int i) {
            if (StyledPlayerControlView.this.f16818z0 == null || this.f16843c == null) {
                return;
            }
            if (i == 0) {
                mo15517f(c4383m);
                return;
            }
            boolean z = true;
            final C4381k c4381k = this.f16842b.get(i - 1);
            int i2 = 0;
            if (!((C2387f) C2427f.m11766e(StyledPlayerControlView.this.f16818z0)).mo8766s().mo8774K(c4381k.f16836a, this.f16843c.mo8812e(c4381k.f16836a)) || !c4381k.f16840e) {
                z = false;
            }
            c4383m.f16845a.setText(c4381k.f16839d);
            View view = c4383m.f16846b;
            if (!z) {
                i2 = 4;
            }
            view.setVisibility(i2);
            c4383m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.k
                {
                    StyledPlayerControlView.AbstractC4382l.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.AbstractC4382l.this.mo15535d(c4381k, view2);
                }
            });
        }

        /* renamed from: f */
        public abstract void mo15517f(C4383m c4383m);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: g */
        public C4383m mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4383m(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4414l0.f17009h, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemCount() {
            if (this.f16842b.isEmpty()) {
                return 0;
            }
            return this.f16842b.size() + 1;
        }

        /* renamed from: h */
        public abstract void mo15518h(String str);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$m */
    /* loaded from: classes.dex */
    public static class C4383m extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        public final TextView f16845a;

        /* renamed from: b */
        public final View f16846b;

        public C4383m(View view) {
            super(view);
            this.f16845a = (TextView) view.findViewById(C4410j0.f16968Q);
            this.f16846b = view.findViewById(C4410j0.f16977g);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$n */
    /* loaded from: classes.dex */
    public interface AbstractC4384n {
        /* renamed from: a */
        void mo15537a(int i);
    }

    static {
        C2497t0.m12341a("goog.exo.ui");
    }

    public StyledPlayerControlView(Context context) {
        this(context, null);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        View$OnClickListenerC4373c view$OnClickListenerC4373c;
        boolean z9;
        boolean z10;
        int i2 = C4414l0.f17005d;
        this.f16790l0 = 5000L;
        this.f16792m0 = 15000L;
        this.f16774d0 = 5000;
        this.f16778f0 = 0;
        this.f16776e0 = 200;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4422p0.f17073Y, 0, 0);
            try {
                this.f16790l0 = obtainStyledAttributes.getInt(C4422p0.f17082d0, (int) this.f16790l0);
                this.f16792m0 = obtainStyledAttributes.getInt(C4422p0.f17078b0, (int) this.f16792m0);
                i2 = obtainStyledAttributes.getResourceId(C4422p0.f17076a0, i2);
                this.f16774d0 = obtainStyledAttributes.getInt(C4422p0.f17096k0, this.f16774d0);
                this.f16778f0 = m19130V(obtainStyledAttributes, this.f16778f0);
                boolean z11 = obtainStyledAttributes.getBoolean(C4422p0.f17090h0, true);
                boolean z12 = obtainStyledAttributes.getBoolean(C4422p0.f17084e0, true);
                boolean z13 = obtainStyledAttributes.getBoolean(C4422p0.f17088g0, true);
                boolean z14 = obtainStyledAttributes.getBoolean(C4422p0.f17086f0, true);
                boolean z15 = obtainStyledAttributes.getBoolean(C4422p0.f17092i0, false);
                boolean z16 = obtainStyledAttributes.getBoolean(C4422p0.f17094j0, false);
                boolean z17 = obtainStyledAttributes.getBoolean(C4422p0.f17098l0, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C4422p0.f17100m0, this.f16776e0));
                boolean z18 = obtainStyledAttributes.getBoolean(C4422p0.f17074Z, true);
                obtainStyledAttributes.recycle();
                z7 = z15;
                z8 = z16;
                z3 = z11;
                z4 = z12;
                z5 = z13;
                z = z18;
                z6 = z14;
                z2 = z17;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z = true;
            z2 = false;
            z3 = true;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = false;
            z8 = false;
        }
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        View$OnClickListenerC4373c view$OnClickListenerC4373c2 = new View$OnClickListenerC4373c();
        this.f16767a = view$OnClickListenerC4373c2;
        this.f16769b = new CopyOnWriteArrayList<>();
        this.f16801r = new AbstractC2521y1.C2523b();
        this.f16803s = new AbstractC2521y1.C2524c();
        StringBuilder sb = new StringBuilder();
        this.f16797p = sb;
        this.f16799q = new Formatter(sb, Locale.getDefault());
        this.f16780g0 = new long[0];
        this.f16782h0 = new boolean[0];
        this.f16784i0 = new long[0];
        this.f16786j0 = new boolean[0];
        boolean z19 = z3;
        this.f16761R = new C2090k0(this.f16792m0, this.f16790l0);
        this.f16805t = new Runnable() { // from class: com.google.android.exoplayer2.ui.m
            {
                StyledPlayerControlView.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StyledPlayerControlView.this.m19175y0();
            }
        };
        this.f16791m = (TextView) findViewById(C4410j0.f16982l);
        this.f16793n = (TextView) findViewById(C4410j0.f16955D);
        ImageView imageView = (ImageView) findViewById(C4410j0.f16966O);
        this.f16746D0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(view$OnClickListenerC4373c2);
        }
        ImageView imageView2 = (ImageView) findViewById(C4410j0.f16988r);
        this.f16747E0 = imageView2;
        m19132Z(imageView2, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m19145h0(view);
            }
        });
        ImageView imageView3 = (ImageView) findViewById(C4410j0.f16992v);
        this.f16748F0 = imageView3;
        m19132Z(imageView3, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m19145h0(view);
            }
        });
        View findViewById = findViewById(C4410j0.f16962K);
        this.f16750G0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(view$OnClickListenerC4373c2);
        }
        int i3 = C4410j0.f16957F;
        AbstractC4457u0 abstractC4457u0 = (AbstractC4457u0) findViewById(i3);
        View findViewById2 = findViewById(C4410j0.f16958G);
        if (abstractC4457u0 != null) {
            this.f16795o = abstractC4457u0;
            view$OnClickListenerC4373c = view$OnClickListenerC4373c2;
            z9 = z;
            z10 = z2;
        } else if (findViewById2 != null) {
            view$OnClickListenerC4373c = view$OnClickListenerC4373c2;
            z9 = z;
            z10 = z2;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, C4420o0.f17045a);
            defaultTimeBar.setId(i3);
            defaultTimeBar.setLayoutParams(findViewById2.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById2.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById2);
            viewGroup.removeView(findViewById2);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f16795o = defaultTimeBar;
        } else {
            view$OnClickListenerC4373c = view$OnClickListenerC4373c2;
            z9 = z;
            z10 = z2;
            this.f16795o = null;
        }
        AbstractC4457u0 abstractC4457u02 = this.f16795o;
        View$OnClickListenerC4373c view$OnClickListenerC4373c3 = view$OnClickListenerC4373c;
        if (abstractC4457u02 != null) {
            abstractC4457u02.mo15352b(view$OnClickListenerC4373c3);
        }
        View findViewById3 = findViewById(C4410j0.f16954C);
        this.f16775e = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(view$OnClickListenerC4373c3);
        }
        View findViewById4 = findViewById(C4410j0.f16956E);
        this.f16771c = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(view$OnClickListenerC4373c3);
        }
        View findViewById5 = findViewById(C4410j0.f16993w);
        this.f16773d = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(view$OnClickListenerC4373c3);
        }
        Typeface m2521b = C0466f.m2521b(context, C4408i0.f16950a);
        View findViewById6 = findViewById(C4410j0.f16960I);
        TextView textView = findViewById6 == null ? (TextView) findViewById(C4410j0.f16961J) : null;
        this.f16783i = textView;
        if (textView != null) {
            textView.setTypeface(m2521b);
        }
        findViewById6 = findViewById6 == null ? textView : findViewById6;
        this.f16779g = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(view$OnClickListenerC4373c3);
        }
        View findViewById7 = findViewById(C4410j0.f16986p);
        TextView textView2 = findViewById7 == null ? (TextView) findViewById(C4410j0.f16987q) : null;
        this.f16781h = textView2;
        if (textView2 != null) {
            textView2.setTypeface(m2521b);
        }
        findViewById7 = findViewById7 == null ? textView2 : findViewById7;
        this.f16777f = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(view$OnClickListenerC4373c3);
        }
        ImageView imageView4 = (ImageView) findViewById(C4410j0.f16959H);
        this.f16785j = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(view$OnClickListenerC4373c3);
        }
        ImageView imageView5 = (ImageView) findViewById(C4410j0.f16963L);
        this.f16787k = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(view$OnClickListenerC4373c3);
        }
        Resources resources = context.getResources();
        this.f16796o0 = resources;
        this.f16743C = resources.getInteger(C4412k0.f17000b) / 100.0f;
        this.f16745D = this.f16796o0.getInteger(C4412k0.f16999a) / 100.0f;
        View findViewById8 = findViewById(C4410j0.f16970S);
        this.f16789l = findViewById8;
        if (findViewById8 != null) {
            m19163s0(false, findViewById8);
        }
        C4430r0 c4430r0 = new C4430r0(this);
        this.f16794n0 = c4430r0;
        c4430r0.mo15639V(z9);
        this.f16802r0 = new C4377g(new String[]{this.f16796o0.getString(C4418n0.f17025h), this.f16796o0.getString(C4418n0.f17042y)}, new Drawable[]{this.f16796o0.getDrawable(C4406h0.f16946q), this.f16796o0.getDrawable(C4406h0.f16936g)});
        this.f16808u0 = this.f16796o0.getStringArray(C4400e0.f16920a);
        this.f16810v0 = this.f16796o0.getIntArray(C4400e0.f16921b);
        this.f16816y0 = this.f16796o0.getDimensionPixelSize(C4404g0.f16925a);
        this.f16804s0 = new C4379i();
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(C4414l0.f17007f, (ViewGroup) null);
        this.f16800q0 = recyclerView;
        recyclerView.setAdapter(this.f16802r0);
        this.f16800q0.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16806t0 = new PopupWindow((View) this.f16800q0, -2, -2, true);
        if (C2458p0.f10466a < 23) {
            this.f16806t0.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.f16806t0.setOnDismissListener(this.f16767a);
        this.f16814x0 = true;
        this.f16744C0 = new C4396c0(getResources());
        this.f16752I = this.f16796o0.getDrawable(C4406h0.f16948s);
        this.f16753J = this.f16796o0.getDrawable(C4406h0.f16947r);
        this.f16754K = this.f16796o0.getString(C4418n0.f17019b);
        this.f16755L = this.f16796o0.getString(C4418n0.f17018a);
        this.f16740A0 = new C4380j();
        this.f16742B0 = new C4372b();
        this.f16756M = this.f16796o0.getDrawable(C4406h0.f16938i);
        this.f16757N = this.f16796o0.getDrawable(C4406h0.f16937h);
        this.f16807u = this.f16796o0.getDrawable(C4406h0.f16942m);
        this.f16809v = this.f16796o0.getDrawable(C4406h0.f16943n);
        this.f16811w = this.f16796o0.getDrawable(C4406h0.f16941l);
        this.f16739A = this.f16796o0.getDrawable(C4406h0.f16945p);
        this.f16741B = this.f16796o0.getDrawable(C4406h0.f16944o);
        this.f16758O = this.f16796o0.getString(C4418n0.f17021d);
        this.f16759P = this.f16796o0.getString(C4418n0.f17020c);
        this.f16813x = this.f16796o0.getString(C4418n0.f17027j);
        this.f16815y = this.f16796o0.getString(C4418n0.f17028k);
        this.f16817z = this.f16796o0.getString(C4418n0.f17026i);
        this.f16749G = this.f16796o0.getString(C4418n0.f17031n);
        this.f16751H = this.f16796o0.getString(C4418n0.f17030m);
        this.f16794n0.mo15640W((ViewGroup) findViewById(C4410j0.f16974d), true);
        this.f16794n0.mo15640W(this.f16777f, z4);
        this.f16794n0.mo15640W(this.f16779g, z19);
        this.f16794n0.mo15640W(this.f16771c, z5);
        this.f16794n0.mo15640W(this.f16773d, z6);
        this.f16794n0.mo15640W(this.f16787k, z7);
        this.f16794n0.mo15640W(this.f16746D0, z8);
        this.f16794n0.mo15640W(this.f16789l, z10);
        this.f16794n0.mo15640W(this.f16785j, this.f16778f0 != 0);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.n
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                StyledPlayerControlView.this.m19147i0(view, i4, i5, i6, i7, i8, i9, i10, i11);
            }
        });
    }

    /* renamed from: A0 */
    private void m19106A0() {
        AbstractC2047j0 abstractC2047j0 = this.f16761R;
        if (abstractC2047j0 instanceof C2090k0) {
            this.f16790l0 = ((C2090k0) abstractC2047j0).mo7964n();
        }
        int i = (int) (this.f16790l0 / 1000);
        TextView textView = this.f16783i;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f16779g;
        if (view != null) {
            view.setContentDescription(this.f16796o0.getQuantityString(C4416m0.f17012b, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: B0 */
    public void m19108B0() {
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        if (abstractC2183m1 == null) {
            return;
        }
        int round = Math.round(abstractC2183m1.mo8245c().f9031b * 100.0f);
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f16810v0;
            if (i2 >= iArr.length) {
                this.f16812w0 = i3;
                this.f16802r0.mo15527c(0, this.f16808u0[i3]);
                return;
            }
            int abs = Math.abs(round - iArr[i2]);
            if (abs < i) {
                i3 = i2;
                i = abs;
            }
            i2++;
        }
    }

    /* renamed from: C0 */
    private void m19110C0() {
        this.f16800q0.measure(0, 0);
        this.f16806t0.setWidth(Math.min(this.f16800q0.getMeasuredWidth(), getWidth() - (this.f16816y0 * 2)));
        this.f16806t0.setHeight(Math.min(getHeight() - (this.f16816y0 * 2), this.f16800q0.getMeasuredHeight()));
    }

    /* renamed from: D0 */
    public void m19112D0() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!mo15483c0() || !this.f16766W || (imageView = this.f16787k) == null) {
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        if (!this.f16794n0.mo15642m(imageView)) {
            m19163s0(false, this.f16787k);
            return;
        }
        if (abstractC2183m1 == null) {
            m19163s0(false, this.f16787k);
            this.f16787k.setImageDrawable(this.f16741B);
            imageView2 = this.f16787k;
        } else {
            m19163s0(true, this.f16787k);
            this.f16787k.setImageDrawable(abstractC2183m1.mo8240T() ? this.f16739A : this.f16741B);
            imageView2 = this.f16787k;
            if (abstractC2183m1.mo8240T()) {
                str = this.f16749G;
                imageView2.setContentDescription(str);
            }
        }
        str = this.f16751H;
        imageView2.setContentDescription(str);
    }

    /* renamed from: E0 */
    public void m19114E0() {
        int i;
        AbstractC2521y1.C2524c c2524c;
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        if (abstractC2183m1 == null) {
            return;
        }
        boolean z = true;
        this.f16770b0 = this.f16768a0 && m19124O(abstractC2183m1.mo8238R(), this.f16803s);
        long j = 0;
        this.f16788k0 = 0L;
        AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
        if (!mo8238R.mo9122q()) {
            int mo8261y = abstractC2183m1.mo8261y();
            boolean z2 = this.f16770b0;
            int i2 = z2 ? 0 : mo8261y;
            int mo8452p = z2 ? mo8238R.mo8452p() - 1 : mo8261y;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > mo8452p) {
                    break;
                }
                if (i2 == mo8261y) {
                    this.f16788k0 = C1838i0.m8818d(j2);
                }
                mo8238R.mo9121n(i2, this.f16803s);
                AbstractC2521y1.C2524c c2524c2 = this.f16803s;
                if (c2524c2.f10821r == -9223372036854775807L) {
                    C2427f.m11767f(this.f16770b0 ^ z);
                    break;
                }
                int i3 = c2524c2.f10818o;
                while (true) {
                    c2524c = this.f16803s;
                    if (i3 <= c2524c.f10819p) {
                        mo8238R.mo9117f(i3, this.f16801r);
                        int mo9126c = this.f16801r.mo9126c();
                        for (int i4 = 0; i4 < mo9126c; i4++) {
                            long mo9130f = this.f16801r.mo9130f(i4);
                            if (mo9130f == Long.MIN_VALUE) {
                                long j3 = this.f16801r.f10801d;
                                if (j3 != -9223372036854775807L) {
                                    mo9130f = j3;
                                }
                            }
                            long mo9138m = mo9130f + this.f16801r.mo9138m();
                            if (mo9138m >= 0) {
                                long[] jArr = this.f16780g0;
                                if (i == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f16780g0 = Arrays.copyOf(jArr, length);
                                    this.f16782h0 = Arrays.copyOf(this.f16782h0, length);
                                }
                                this.f16780g0[i] = C1838i0.m8818d(j2 + mo9138m);
                                this.f16782h0[i] = this.f16801r.mo9139n(i4);
                                i++;
                            }
                        }
                        i3++;
                    }
                }
                j2 += c2524c.f10821r;
                i2++;
                z = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long m8818d = C1838i0.m8818d(j);
        TextView textView = this.f16791m;
        if (textView != null) {
            textView.setText(C2458p0.m11953d0(this.f16797p, this.f16799q, m8818d));
        }
        AbstractC4457u0 abstractC4457u0 = this.f16795o;
        if (abstractC4457u0 != null) {
            abstractC4457u0.setDuration(m8818d);
            int length2 = this.f16784i0.length;
            int i5 = i + length2;
            long[] jArr2 = this.f16780g0;
            if (i5 > jArr2.length) {
                this.f16780g0 = Arrays.copyOf(jArr2, i5);
                this.f16782h0 = Arrays.copyOf(this.f16782h0, i5);
            }
            System.arraycopy(this.f16784i0, 0, this.f16780g0, i, length2);
            System.arraycopy(this.f16786j0, 0, this.f16782h0, i, length2);
            this.f16795o.mo15351a(this.f16780g0, this.f16782h0, i5);
        }
        m19175y0();
    }

    /* renamed from: F0 */
    public void m19116F0() {
        m19131Y();
        m19163s0(this.f16740A0.getItemCount() > 0, this.f16746D0);
    }

    /* renamed from: O */
    private static boolean m19124O(AbstractC2521y1 abstractC2521y1, AbstractC2521y1.C2524c c2524c) {
        if (abstractC2521y1.mo8452p() > 100) {
            return false;
        }
        int mo8452p = abstractC2521y1.mo8452p();
        for (int i = 0; i < mo8452p; i++) {
            if (abstractC2521y1.mo9121n(i, c2524c).f10821r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Q */
    private void m19125Q(AbstractC2183m1 abstractC2183m1) {
        this.f16761R.mo7857l(abstractC2183m1, false);
    }

    /* renamed from: R */
    private void m19126R(AbstractC2183m1 abstractC2183m1) {
        int mo8232G = abstractC2183m1.mo8232G();
        if (mo8232G == 1) {
            AbstractC2091k1 abstractC2091k1 = this.f16763T;
            if (abstractC2091k1 != null) {
                abstractC2091k1.mo7967a();
            } else {
                this.f16761R.mo7853h(abstractC2183m1);
            }
        } else if (mo8232G == 4) {
            m19155n0(abstractC2183m1, abstractC2183m1.mo8261y(), -9223372036854775807L);
        }
        this.f16761R.mo7857l(abstractC2183m1, true);
    }

    /* renamed from: S */
    public void m19127S(AbstractC2183m1 abstractC2183m1) {
        int mo8232G = abstractC2183m1.mo8232G();
        if (mo8232G == 1 || mo8232G == 4 || !abstractC2183m1.mo8253j()) {
            m19126R(abstractC2183m1);
        } else {
            m19125Q(abstractC2183m1);
        }
    }

    /* renamed from: T */
    public void m19128T(RecyclerView.AbstractC0662h<?> abstractC0662h) {
        this.f16800q0.setAdapter(abstractC0662h);
        m19110C0();
        this.f16814x0 = false;
        this.f16806t0.dismiss();
        this.f16814x0 = true;
        this.f16806t0.showAsDropDown(this, (getWidth() - this.f16806t0.getWidth()) - this.f16816y0, (-this.f16806t0.getHeight()) - this.f16816y0);
    }

    /* renamed from: U */
    private void m19129U(AbstractC2403j.C2404a c2404a, int i, List<C4381k> list) {
        C2247s0 mo8812e = c2404a.mo8812e(i);
        AbstractC2405k mo8815a = ((AbstractC2183m1) C2427f.m11766e(this.f16760Q)).mo8242W().mo8815a(i);
        for (int i2 = 0; i2 < mo8812e.f9634b; i2++) {
            C2244r0 mo8468l = mo8812e.mo8468l(i2);
            for (int i3 = 0; i3 < mo8468l.f9622a; i3++) {
                C2503v0 mo8457l = mo8468l.mo8457l(i3);
                if (c2404a.mo8813f(i, i2, i3) == 4) {
                    list.add(new C4381k(i, i2, i3, this.f16744C0.mo15615a(mo8457l), (mo8815a == null || mo8815a.mo8750k(mo8457l) == -1) ? false : true));
                }
            }
        }
    }

    /* renamed from: V */
    private static int m19130V(TypedArray typedArray, int i) {
        return typedArray.getInt(C4422p0.f17080c0, i);
    }

    /* renamed from: Y */
    private void m19131Y() {
        C2387f c2387f;
        AbstractC2403j.C2404a mo8807g;
        this.f16740A0.mo15534a();
        this.f16742B0.mo15534a();
        if (this.f16760Q == null || (c2387f = this.f16818z0) == null || (mo8807g = c2387f.mo8807g()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < mo8807g.mo8810c(); i++) {
            if (mo8807g.mo8811d(i) == 3 && this.f16794n0.mo15642m(this.f16746D0)) {
                m19129U(mo8807g, i, arrayList);
                arrayList3.add(Integer.valueOf(i));
            } else if (mo8807g.mo8811d(i) == 1) {
                m19129U(mo8807g, i, arrayList2);
                arrayList4.add(Integer.valueOf(i));
            }
        }
        this.f16740A0.mo15516b(arrayList3, arrayList, mo8807g);
        this.f16742B0.mo15516b(arrayList4, arrayList2, mo8807g);
    }

    /* renamed from: Z */
    private static void m19132Z(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b0 */
    private static boolean m19135b0(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* renamed from: h0 */
    public void m19145h0(View view) {
        if (this.f16764U == null) {
            return;
        }
        boolean z = !this.f16765V;
        this.f16765V = z;
        m19167u0(this.f16747E0, z);
        m19167u0(this.f16748F0, this.f16765V);
        AbstractC4374d abstractC4374d = this.f16764U;
        if (abstractC4374d == null) {
            return;
        }
        abstractC4374d.mo15522a(this.f16765V);
    }

    /* renamed from: i0 */
    public void m19147i0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && this.f16806t0.isShowing()) {
            m19110C0();
            this.f16806t0.update(view, (getWidth() - this.f16806t0.getWidth()) - this.f16816y0, (-this.f16806t0.getHeight()) - this.f16816y0, -1, -1);
        }
    }

    /* renamed from: j0 */
    public void m19149j0(int i) {
        RecyclerView.AbstractC0662h<?> abstractC0662h;
        if (i == 0) {
            this.f16804s0.mo15529a(this.f16808u0, this.f16812w0);
            this.f16798p0 = 0;
            abstractC0662h = this.f16804s0;
        } else if (i != 1) {
            this.f16806t0.dismiss();
            return;
        } else {
            this.f16798p0 = 1;
            abstractC0662h = this.f16742B0;
        }
        m19128T(abstractC0662h);
    }

    /* renamed from: k0 */
    public void m19151k0(int i) {
        if (this.f16798p0 == 0 && i != this.f16812w0) {
            setPlaybackSpeed(this.f16810v0[i] / 100.0f);
        }
        this.f16806t0.dismiss();
    }

    /* renamed from: n0 */
    private boolean m19155n0(AbstractC2183m1 abstractC2183m1, int i, long j) {
        return this.f16761R.mo7851f(abstractC2183m1, i, j);
    }

    /* renamed from: o0 */
    public void m19157o0(AbstractC2183m1 abstractC2183m1, long j) {
        int mo8261y;
        AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
        if (this.f16770b0 && !mo8238R.mo9122q()) {
            int mo8452p = mo8238R.mo8452p();
            mo8261y = 0;
            while (true) {
                long mo9145d = mo8238R.mo9121n(mo8261y, this.f16803s).mo9145d();
                if (j < mo9145d) {
                    break;
                } else if (mo8261y == mo8452p - 1) {
                    j = mo9145d;
                    break;
                } else {
                    j -= mo9145d;
                    mo8261y++;
                }
            }
        } else {
            mo8261y = abstractC2183m1.mo8261y();
        }
        if (!m19155n0(abstractC2183m1, mo8261y, j)) {
            m19175y0();
        }
    }

    /* renamed from: p0 */
    private boolean m19159p0() {
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        return (abstractC2183m1 == null || abstractC2183m1.mo8232G() == 4 || this.f16760Q.mo8232G() == 1 || !this.f16760Q.mo8253j()) ? false : true;
    }

    /* renamed from: s0 */
    private void m19163s0(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.f16743C : this.f16745D);
    }

    private void setPlaybackSpeed(float f) {
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        if (abstractC2183m1 == null) {
            return;
        }
        this.f16761R.mo7846a(abstractC2183m1, abstractC2183m1.mo8245c().mo7859b(f));
    }

    /* renamed from: t0 */
    private void m19165t0() {
        AbstractC2047j0 abstractC2047j0 = this.f16761R;
        if (abstractC2047j0 instanceof C2090k0) {
            this.f16792m0 = ((C2090k0) abstractC2047j0).mo7963m();
        }
        int i = (int) (this.f16792m0 / 1000);
        TextView textView = this.f16781h;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f16777f;
        if (view != null) {
            view.setContentDescription(this.f16796o0.getQuantityString(C4416m0.f17011a, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: u0 */
    private void m19167u0(ImageView imageView, boolean z) {
        String str;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.f16756M);
            str = this.f16758O;
        } else {
            imageView.setImageDrawable(this.f16757N);
            str = this.f16759P;
        }
        imageView.setContentDescription(str);
    }

    /* renamed from: v0 */
    private static void m19169v0(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19171w0() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC4457u0 abstractC4457u0;
        if (!mo15483c0() || !this.f16766W) {
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        boolean z5 = false;
        if (abstractC2183m1 != null) {
            AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
            if (!mo8238R.mo9122q() && !abstractC2183m1.mo8248f()) {
                mo8238R.mo9121n(abstractC2183m1.mo8261y(), this.f16803s);
                AbstractC2521y1.C2524c c2524c = this.f16803s;
                z3 = c2524c.f10813j;
                z2 = z3 || !c2524c.mo9148f() || abstractC2183m1.hasPrevious();
                boolean z6 = z3 && this.f16761R.mo7849d();
                z4 = z3 && this.f16761R.mo7856k();
                if ((this.f16803s.mo9148f() && this.f16803s.f10814k) || abstractC2183m1.hasNext()) {
                    z5 = true;
                }
                z = z5;
                z5 = z6;
                if (z5) {
                    m19106A0();
                }
                if (z4) {
                    m19165t0();
                }
                m19163s0(z2, this.f16771c);
                m19163s0(z5, this.f16779g);
                m19163s0(z4, this.f16777f);
                m19163s0(z, this.f16773d);
                abstractC4457u0 = this.f16795o;
                if (abstractC4457u0 != null) {
                    return;
                }
                abstractC4457u0.setEnabled(z3);
                return;
            }
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = false;
        if (z5) {
        }
        if (z4) {
        }
        m19163s0(z2, this.f16771c);
        m19163s0(z5, this.f16779g);
        m19163s0(z4, this.f16777f);
        m19163s0(z, this.f16773d);
        abstractC4457u0 = this.f16795o;
        if (abstractC4457u0 != null) {
        }
    }

    /* renamed from: x0 */
    public void m19173x0() {
        View view;
        Resources resources;
        int i;
        if (!mo15483c0() || !this.f16766W || this.f16775e == null) {
            return;
        }
        if (m19159p0()) {
            ((ImageView) this.f16775e).setImageDrawable(this.f16796o0.getDrawable(C4406h0.f16939j));
            view = this.f16775e;
            resources = this.f16796o0;
            i = C4418n0.f17023f;
        } else {
            ((ImageView) this.f16775e).setImageDrawable(this.f16796o0.getDrawable(C4406h0.f16940k));
            view = this.f16775e;
            resources = this.f16796o0;
            i = C4418n0.f17024g;
        }
        view.setContentDescription(resources.getString(i));
    }

    /* renamed from: y0 */
    public void m19175y0() {
        long j;
        if (!mo15483c0() || !this.f16766W) {
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        long j2 = 0;
        if (abstractC2183m1 != null) {
            j2 = this.f16788k0 + abstractC2183m1.mo8230D();
            j = this.f16788k0 + abstractC2183m1.mo8241U();
        } else {
            j = 0;
        }
        TextView textView = this.f16793n;
        if (textView != null && !this.f16772c0) {
            textView.setText(C2458p0.m11953d0(this.f16797p, this.f16799q, j2));
        }
        AbstractC4457u0 abstractC4457u0 = this.f16795o;
        if (abstractC4457u0 != null) {
            abstractC4457u0.setPosition(j2);
            this.f16795o.setBufferedPosition(j);
        }
        AbstractC4375e abstractC4375e = this.f16762S;
        if (abstractC4375e != null) {
            abstractC4375e.mo15523a(j2, j);
        }
        removeCallbacks(this.f16805t);
        int mo8232G = abstractC2183m1 == null ? 1 : abstractC2183m1.mo8232G();
        long j3 = 1000;
        if (abstractC2183m1 == null || !abstractC2183m1.isPlaying()) {
            if (mo8232G == 4 || mo8232G == 1) {
                return;
            }
            postDelayed(this.f16805t, 1000L);
            return;
        }
        AbstractC4457u0 abstractC4457u02 = this.f16795o;
        long min = Math.min(abstractC4457u02 != null ? abstractC4457u02.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
        float f = abstractC2183m1.mo8245c().f9031b;
        if (f > 0.0f) {
            j3 = ((float) min) / f;
        }
        postDelayed(this.f16805t, C2458p0.m11980r(j3, this.f16776e0, 1000L));
    }

    /* renamed from: z0 */
    public void m19177z0() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!mo15483c0() || !this.f16766W || (imageView = this.f16785j) == null) {
            return;
        }
        if (this.f16778f0 == 0) {
            m19163s0(false, imageView);
            return;
        }
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        if (abstractC2183m1 == null) {
            m19163s0(false, imageView);
            this.f16785j.setImageDrawable(this.f16807u);
            this.f16785j.setContentDescription(this.f16813x);
            return;
        }
        m19163s0(true, imageView);
        int mo8237Q = abstractC2183m1.mo8237Q();
        if (mo8237Q == 0) {
            this.f16785j.setImageDrawable(this.f16807u);
            imageView2 = this.f16785j;
            str = this.f16813x;
        } else if (mo8237Q == 1) {
            this.f16785j.setImageDrawable(this.f16809v);
            imageView2 = this.f16785j;
            str = this.f16815y;
        } else if (mo8237Q != 2) {
            return;
        } else {
            this.f16785j.setImageDrawable(this.f16811w);
            imageView2 = this.f16785j;
            str = this.f16817z;
        }
        imageView2.setContentDescription(str);
    }

    /* renamed from: N */
    public void mo15478N(AbstractC4384n abstractC4384n) {
        C2427f.m11766e(abstractC4384n);
        this.f16769b.add(abstractC4384n);
    }

    /* renamed from: P */
    public boolean mo15479P(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        if (abstractC2183m1 == null || !m19135b0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (abstractC2183m1.mo8232G() == 4) {
                return true;
            }
            this.f16761R.mo7848c(abstractC2183m1);
            return true;
        } else if (keyCode == 89) {
            this.f16761R.mo7850e(abstractC2183m1);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m19127S(abstractC2183m1);
                return true;
            } else if (keyCode == 87) {
                this.f16761R.mo7855j(abstractC2183m1);
                return true;
            } else if (keyCode == 88) {
                this.f16761R.mo7854i(abstractC2183m1);
                return true;
            } else if (keyCode == 126) {
                m19126R(abstractC2183m1);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m19125Q(abstractC2183m1);
                return true;
            }
        }
    }

    /* renamed from: W */
    public void mo15480W() {
        this.f16794n0.mo15643o();
    }

    /* renamed from: X */
    public void mo15481X() {
        this.f16794n0.mo15644r();
    }

    /* renamed from: a0 */
    public boolean mo15482a0() {
        return this.f16794n0.mo15645u();
    }

    /* renamed from: c0 */
    public boolean mo15483c0() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return mo15479P(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: g0 */
    public void mo15485g0() {
        Iterator<AbstractC4384n> it = this.f16769b.iterator();
        while (it.hasNext()) {
            it.next().mo15537a(getVisibility());
        }
    }

    public AbstractC2183m1 getPlayer() {
        return this.f16760Q;
    }

    public int getRepeatToggleModes() {
        return this.f16778f0;
    }

    public boolean getShowShuffleButton() {
        return this.f16794n0.mo15642m(this.f16787k);
    }

    public boolean getShowSubtitleButton() {
        return this.f16794n0.mo15642m(this.f16746D0);
    }

    public int getShowTimeoutMs() {
        return this.f16774d0;
    }

    public boolean getShowVrButton() {
        return this.f16794n0.mo15642m(this.f16789l);
    }

    /* renamed from: l0 */
    public void mo15492l0(AbstractC4384n abstractC4384n) {
        this.f16769b.remove(abstractC4384n);
    }

    /* renamed from: m0 */
    public void mo15493m0() {
        View view = this.f16775e;
        if (view != null) {
            view.requestFocus();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16794n0.mo15635N();
        this.f16766W = true;
        if (mo15482a0()) {
            this.f16794n0.mo15638U();
        }
        mo15497r0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16794n0.mo15636O();
        this.f16766W = false;
        removeCallbacks(this.f16805t);
        this.f16794n0.mo15637T();
    }

    /* renamed from: q0 */
    public void mo15496q0() {
        this.f16794n0.mo15641Z();
    }

    /* renamed from: r0 */
    public void mo15497r0() {
        m19173x0();
        m19171w0();
        m19177z0();
        m19112D0();
        m19116F0();
        m19114E0();
    }

    public void setAnimationEnabled(boolean z) {
        this.f16794n0.mo15639V(z);
    }

    public void setControlDispatcher(AbstractC2047j0 abstractC2047j0) {
        if (this.f16761R != abstractC2047j0) {
            this.f16761R = abstractC2047j0;
            m19171w0();
        }
    }

    /* renamed from: setOnFullScreenModeChangedListener */
    public void m32982xe241d129(AbstractC4374d abstractC4374d) {
        this.f16764U = abstractC4374d;
        boolean z = true;
        m19169v0(this.f16747E0, abstractC4374d != null);
        ImageView imageView = this.f16748F0;
        if (abstractC4374d == null) {
            z = false;
        }
        m19169v0(imageView, z);
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2091k1 abstractC2091k1) {
        this.f16763T = abstractC2091k1;
    }

    public void setPlayer(AbstractC2183m1 abstractC2183m1) {
        C2387f c2387f;
        boolean z = true;
        C2427f.m11767f(Looper.myLooper() == Looper.getMainLooper());
        if (abstractC2183m1 != null && abstractC2183m1.mo8239S() != Looper.getMainLooper()) {
            z = false;
        }
        C2427f.m11762a(z);
        AbstractC2183m1 abstractC2183m12 = this.f16760Q;
        if (abstractC2183m12 == abstractC2183m1) {
            return;
        }
        if (abstractC2183m12 != null) {
            abstractC2183m12.mo8260x(this.f16767a);
        }
        this.f16760Q = abstractC2183m1;
        if (abstractC2183m1 != null) {
            abstractC2183m1.mo8258t(this.f16767a);
        }
        if (abstractC2183m1 instanceof AbstractC2478q0) {
            AbstractC2410n mo8995n = ((AbstractC2478q0) abstractC2183m1).mo8995n();
            if (mo8995n instanceof C2387f) {
                c2387f = (C2387f) mo8995n;
            }
            mo15497r0();
            m19108B0();
        }
        c2387f = null;
        this.f16818z0 = c2387f;
        mo15497r0();
        m19108B0();
    }

    public void setProgressUpdateListener(AbstractC4375e abstractC4375e) {
        this.f16762S = abstractC4375e;
    }

    public void setRepeatToggleModes(int i) {
        this.f16778f0 = i;
        AbstractC2183m1 abstractC2183m1 = this.f16760Q;
        boolean z = false;
        if (abstractC2183m1 != null) {
            int mo8237Q = abstractC2183m1.mo8237Q();
            if (i == 0 && mo8237Q != 0) {
                this.f16761R.mo7847b(this.f16760Q, 0);
            } else if (i == 1 && mo8237Q == 2) {
                this.f16761R.mo7847b(this.f16760Q, 1);
            } else if (i == 2 && mo8237Q == 1) {
                this.f16761R.mo7847b(this.f16760Q, 2);
            }
        }
        C4430r0 c4430r0 = this.f16794n0;
        ImageView imageView = this.f16785j;
        if (i != 0) {
            z = true;
        }
        c4430r0.mo15640W(imageView, z);
        m19177z0();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f16794n0.mo15640W(this.f16777f, z);
        m19171w0();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f16768a0 = z;
        m19114E0();
    }

    public void setShowNextButton(boolean z) {
        this.f16794n0.mo15640W(this.f16773d, z);
        m19171w0();
    }

    public void setShowPreviousButton(boolean z) {
        this.f16794n0.mo15640W(this.f16771c, z);
        m19171w0();
    }

    public void setShowRewindButton(boolean z) {
        this.f16794n0.mo15640W(this.f16779g, z);
        m19171w0();
    }

    public void setShowShuffleButton(boolean z) {
        this.f16794n0.mo15640W(this.f16787k, z);
        m19112D0();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f16794n0.mo15640W(this.f16746D0, z);
    }

    public void setShowTimeoutMs(int i) {
        this.f16774d0 = i;
        if (mo15482a0()) {
            this.f16794n0.mo15638U();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f16794n0.mo15640W(this.f16789l, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f16776e0 = C2458p0.m11978q(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f16789l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m19163s0(onClickListener != null, this.f16789l);
        }
    }
}
