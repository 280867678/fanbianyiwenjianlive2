package com.google.android.exoplayer2.p322ui;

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
import androidx.core.content.p005d.C0477f;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.p322ui.AbstractC4479u0;
import com.google.android.exoplayer2.p322ui.StyledPlayerControlView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p118i.p119a.p120a.AbstractC2065j0;
import p063c.p118i.p119a.p120a.AbstractC2109k1;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2496q0;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2108k0;
import p063c.p118i.p119a.p120a.C2194l1;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2515t0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2421j;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2423k;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2428n;
import p063c.p118i.p119a.p120a.p164o2.C2405f;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.C2444e0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView */
/* loaded from: classes.dex */
public class StyledPlayerControlView extends FrameLayout {

    /* renamed from: A */
    private final Drawable f16752A;

    /* renamed from: A0 */
    private AbstractC4404l f16753A0;

    /* renamed from: B */
    private final Drawable f16754B;

    /* renamed from: B0 */
    private AbstractC4404l f16755B0;

    /* renamed from: C */
    private final float f16756C;

    /* renamed from: C0 */
    private AbstractC4482v0 f16757C0;

    /* renamed from: D */
    private final float f16758D;

    /* renamed from: D0 */
    private ImageView f16759D0;

    /* renamed from: E0 */
    private ImageView f16760E0;

    /* renamed from: F0 */
    private ImageView f16761F0;

    /* renamed from: G */
    private final String f16762G;

    /* renamed from: G0 */
    private View f16763G0;

    /* renamed from: H */
    private final String f16764H;

    /* renamed from: I */
    private final Drawable f16765I;

    /* renamed from: J */
    private final Drawable f16766J;

    /* renamed from: K */
    private final String f16767K;

    /* renamed from: L */
    private final String f16768L;

    /* renamed from: M */
    private final Drawable f16769M;

    /* renamed from: N */
    private final Drawable f16770N;

    /* renamed from: O */
    private final String f16771O;

    /* renamed from: P */
    private final String f16772P;

    /* renamed from: Q */
    private AbstractC2201m1 f16773Q;

    /* renamed from: R */
    private AbstractC2065j0 f16774R;

    /* renamed from: S */
    private AbstractC4397e f16775S;

    /* renamed from: T */
    private AbstractC2109k1 f16776T;

    /* renamed from: U */
    private AbstractC4396d f16777U;

    /* renamed from: V */
    private boolean f16778V;

    /* renamed from: W */
    private boolean f16779W;

    /* renamed from: a */
    private final View$OnClickListenerC4395c f16780a;

    /* renamed from: a0 */
    private boolean f16781a0;

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC4406n> f16782b;

    /* renamed from: b0 */
    private boolean f16783b0;

    /* renamed from: c */
    private final View f16784c;

    /* renamed from: c0 */
    private boolean f16785c0;

    /* renamed from: d */
    private final View f16786d;

    /* renamed from: d0 */
    private int f16787d0;

    /* renamed from: e */
    private final View f16788e;

    /* renamed from: e0 */
    private int f16789e0;

    /* renamed from: f */
    private final View f16790f;

    /* renamed from: f0 */
    private int f16791f0;

    /* renamed from: g */
    private final View f16792g;

    /* renamed from: g0 */
    private long[] f16793g0;

    /* renamed from: h */
    private final TextView f16794h;

    /* renamed from: h0 */
    private boolean[] f16795h0;

    /* renamed from: i */
    private final TextView f16796i;

    /* renamed from: i0 */
    private long[] f16797i0;

    /* renamed from: j */
    private final ImageView f16798j;

    /* renamed from: j0 */
    private boolean[] f16799j0;

    /* renamed from: k */
    private final ImageView f16800k;

    /* renamed from: k0 */
    private long f16801k0;

    /* renamed from: l */
    private final View f16802l;

    /* renamed from: l0 */
    private long f16803l0;

    /* renamed from: m */
    private final TextView f16804m;

    /* renamed from: m0 */
    private long f16805m0;

    /* renamed from: n */
    private final TextView f16806n;

    /* renamed from: n0 */
    private C4452r0 f16807n0;

    /* renamed from: o */
    private final AbstractC4479u0 f16808o;

    /* renamed from: o0 */
    private Resources f16809o0;

    /* renamed from: p */
    private final StringBuilder f16810p;

    /* renamed from: p0 */
    private int f16811p0;

    /* renamed from: q */
    private final Formatter f16812q;

    /* renamed from: q0 */
    private RecyclerView f16813q0;

    /* renamed from: r */
    private final AbstractC2539y1.C2541b f16814r;

    /* renamed from: r0 */
    private C4399g f16815r0;

    /* renamed from: s */
    private final AbstractC2539y1.C2542c f16816s;

    /* renamed from: s0 */
    private C4401i f16817s0;

    /* renamed from: t */
    private final Runnable f16818t;

    /* renamed from: t0 */
    private PopupWindow f16819t0;

    /* renamed from: u */
    private final Drawable f16820u;

    /* renamed from: u0 */
    private String[] f16821u0;

    /* renamed from: v */
    private final Drawable f16822v;

    /* renamed from: v0 */
    private int[] f16823v0;

    /* renamed from: w */
    private final Drawable f16824w;

    /* renamed from: w0 */
    private int f16825w0;

    /* renamed from: x */
    private final String f16826x;

    /* renamed from: x0 */
    private boolean f16827x0;

    /* renamed from: y */
    private final String f16828y;

    /* renamed from: y0 */
    private int f16829y0;

    /* renamed from: z */
    private final String f16830z;

    /* renamed from: z0 */
    private C2405f f16831z0;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$b */
    /* loaded from: classes.dex */
    public final class C4394b extends AbstractC4404l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C4394b() {
            super();
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: i */
        public /* synthetic */ void m11465j(View view) {
            if (StyledPlayerControlView.this.f16831z0 != null) {
                C2405f.C2411e m17721G = StyledPlayerControlView.this.f16831z0.m17735s().m17721G();
                for (int i = 0; i < this.f16854a.size(); i++) {
                    m17721G = m17721G.m17710e(this.f16854a.get(i).intValue());
                }
                ((C2405f) C2445f.m17560e(StyledPlayerControlView.this.f16831z0)).m17744K(m17721G);
            }
            StyledPlayerControlView.this.f16815r0.m11455c(1, StyledPlayerControlView.this.getResources().getString(C4440n0.f17053w));
            StyledPlayerControlView.this.f16819t0.dismiss();
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l
        /* renamed from: b */
        public void mo11444b(List<Integer> list, List<C4403k> list2, AbstractC2421j.C2422a c2422a) {
            boolean z;
            C4399g c4399g;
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
                C2265s0 m17672e = c2422a.m17672e(intValue);
                if (StyledPlayerControlView.this.f16831z0 != null && StyledPlayerControlView.this.f16831z0.m17735s().m17717K(intValue, m17672e)) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (list2.isEmpty()) {
                c4399g = StyledPlayerControlView.this.f16815r0;
                resources = StyledPlayerControlView.this.getResources();
                i = C4440n0.f17054x;
            } else if (z) {
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    C4403k c4403k = list2.get(i3);
                    if (c4403k.f16853e) {
                        c4399g = StyledPlayerControlView.this.f16815r0;
                        str = c4403k.f16852d;
                        c4399g.m11455c(1, str);
                        break;
                    }
                }
                this.f16854a = list;
                this.f16855b = list2;
                this.f16856c = c2422a;
            } else {
                c4399g = StyledPlayerControlView.this.f16815r0;
                resources = StyledPlayerControlView.this.getResources();
                i = C4440n0.f17053w;
            }
            str = resources.getString(i);
            c4399g.m11455c(1, str);
            this.f16854a = list;
            this.f16855b = list2;
            this.f16856c = c2422a;
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l
        /* renamed from: f */
        public void mo11440f(C4405m c4405m) {
            boolean z;
            c4405m.f16858a.setText(C4440n0.f17053w);
            C2405f.C2409d m17735s = ((C2405f) C2445f.m17560e(StyledPlayerControlView.this.f16831z0)).m17735s();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f16854a.size()) {
                    z = false;
                    break;
                }
                int intValue = this.f16854a.get(i2).intValue();
                if (m17735s.m17717K(intValue, ((AbstractC2421j.C2422a) C2445f.m17560e(this.f16856c)).m17672e(intValue))) {
                    z = true;
                    break;
                }
                i2++;
            }
            View view = c4405m.f16859b;
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
            c4405m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.g
                {
                    StyledPlayerControlView.C4394b.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4394b.this.m11465j(view2);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l
        /* renamed from: h */
        public void mo11438h(String str) {
            StyledPlayerControlView.this.f16815r0.m11455c(1, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$c */
    /* loaded from: classes.dex */
    public final class View$OnClickListenerC4395c implements AbstractC2201m1.AbstractC2202a, AbstractC4479u0.AbstractC4480a, View.OnClickListener, PopupWindow.OnDismissListener {
        private View$OnClickListenerC4395c() {
            StyledPlayerControlView.this = r1;
        }

        @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0.AbstractC4480a
        /* renamed from: a */
        public void mo11253a(AbstractC4479u0 abstractC4479u0, long j) {
            if (StyledPlayerControlView.this.f16806n != null) {
                StyledPlayerControlView.this.f16806n.setText(C2476p0.m17396d0(StyledPlayerControlView.this.f16810p, StyledPlayerControlView.this.f16812q, j));
            }
        }

        @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0.AbstractC4480a
        /* renamed from: b */
        public void mo11252b(AbstractC4479u0 abstractC4479u0, long j, boolean z) {
            StyledPlayerControlView.this.f16785c0 = false;
            if (!z && StyledPlayerControlView.this.f16773Q != null) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.m11490o0(styledPlayerControlView.f16773Q, j);
            }
            StyledPlayerControlView.this.f16807n0.m11330U();
        }

        @Override // com.google.android.exoplayer2.p322ui.AbstractC4479u0.AbstractC4480a
        /* renamed from: c */
        public void mo11251c(AbstractC4479u0 abstractC4479u0, long j) {
            StyledPlayerControlView.this.f16785c0 = true;
            if (StyledPlayerControlView.this.f16806n != null) {
                StyledPlayerControlView.this.f16806n.setText(C2476p0.m17396d0(StyledPlayerControlView.this.f16810p, StyledPlayerControlView.this.f16812q, j));
            }
            StyledPlayerControlView.this.f16807n0.m11331T();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerControlView styledPlayerControlView;
            RecyclerView.AbstractC0679h abstractC0679h;
            AbstractC2201m1 abstractC2201m1 = StyledPlayerControlView.this.f16773Q;
            if (abstractC2201m1 == null) {
                return;
            }
            StyledPlayerControlView.this.f16807n0.m11330U();
            if (StyledPlayerControlView.this.f16786d == view) {
                StyledPlayerControlView.this.f16774R.mo18649j(abstractC2201m1);
            } else if (StyledPlayerControlView.this.f16784c == view) {
                StyledPlayerControlView.this.f16774R.mo18650i(abstractC2201m1);
            } else if (StyledPlayerControlView.this.f16790f == view) {
                if (abstractC2201m1.mo16966G() == 4) {
                    return;
                }
                StyledPlayerControlView.this.f16774R.mo18656c(abstractC2201m1);
            } else if (StyledPlayerControlView.this.f16792g == view) {
                StyledPlayerControlView.this.f16774R.mo18654e(abstractC2201m1);
            } else if (StyledPlayerControlView.this.f16788e == view) {
                StyledPlayerControlView.this.m11527S(abstractC2201m1);
            } else if (StyledPlayerControlView.this.f16798j == view) {
                StyledPlayerControlView.this.f16774R.mo18657b(abstractC2201m1, C2444e0.m17566a(abstractC2201m1.mo16947Q(), StyledPlayerControlView.this.f16791f0));
            } else if (StyledPlayerControlView.this.f16800k == view) {
                StyledPlayerControlView.this.f16774R.mo18652g(abstractC2201m1, !abstractC2201m1.mo16941T());
            } else {
                if (StyledPlayerControlView.this.f16763G0 == view) {
                    StyledPlayerControlView.this.f16807n0.m11331T();
                    styledPlayerControlView = StyledPlayerControlView.this;
                    abstractC0679h = styledPlayerControlView.f16815r0;
                } else if (StyledPlayerControlView.this.f16759D0 != view) {
                    return;
                } else {
                    StyledPlayerControlView.this.f16807n0.m11331T();
                    styledPlayerControlView = StyledPlayerControlView.this;
                    abstractC0679h = styledPlayerControlView.f16753A0;
                }
                styledPlayerControlView.m11526T(abstractC0679h);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (StyledPlayerControlView.this.f16827x0) {
                StyledPlayerControlView.this.f16807n0.m11330U();
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
            if (c2203b.mo17265c(5, 6)) {
                StyledPlayerControlView.this.m11471x0();
            }
            if (c2203b.mo17265c(5, 6, 8)) {
                StyledPlayerControlView.this.m11469y0();
            }
            if (c2203b.mo17266b(9)) {
                StyledPlayerControlView.this.m11467z0();
            }
            if (c2203b.mo17266b(10)) {
                StyledPlayerControlView.this.m11544D0();
            }
            if (c2203b.mo17265c(9, 10, 12, 0)) {
                StyledPlayerControlView.this.m11473w0();
            }
            if (c2203b.mo17265c(12, 0)) {
                StyledPlayerControlView.this.m11542E0();
            }
            if (c2203b.mo17266b(13)) {
                StyledPlayerControlView.this.m11548B0();
            }
            if (c2203b.mo17266b(2)) {
                StyledPlayerControlView.this.m11540F0();
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2194l1.m18509b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo11x87d9a236(boolean z) {
            C2194l1.m18508c(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2194l1.m18507d(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2194l1.m18506e(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2194l1.m18505f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onMediaItemTransition(C1603a1 c1603a1, int i) {
            C2194l1.m18504g(this, c1603a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            C2194l1.m18503h(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackParametersChanged(C2066j1 c2066j1) {
            C2194l1.m18502i(this, c2066j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            C2194l1.m18501j(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2194l1.m18500k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerError(C2432p0 c2432p0) {
            C2194l1.m18499l(this, c2432p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2194l1.m18498m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2194l1.m18497n(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2194l1.m18496o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onSeekProcessed() {
            C2194l1.m18495p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2194l1.m18494q(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2194l1.m18493r(this, list);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i) {
            C2194l1.m18492s(this, abstractC2539y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
            C2194l1.m18491t(this, abstractC2539y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTracksChanged(C2265s0 c2265s0, C2424l c2424l) {
            C2194l1.m18490u(this, c2265s0, c2424l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4396d {
        /* renamed from: a */
        void m11464a(boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$e */
    /* loaded from: classes.dex */
    public interface AbstractC4397e {
        /* renamed from: a */
        void m11463a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$f */
    /* loaded from: classes.dex */
    public final class C4398f extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        private final TextView f16834a;

        /* renamed from: b */
        private final TextView f16835b;

        /* renamed from: c */
        private final ImageView f16836c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4398f(View view) {
            super(view);
            StyledPlayerControlView.this = r1;
            this.f16834a = (TextView) view.findViewById(C4432j0.f17003t);
            this.f16835b = (TextView) view.findViewById(C4432j0.f16978N);
            this.f16836c = (ImageView) view.findViewById(C4432j0.f17002s);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.h
                {
                    StyledPlayerControlView.C4398f.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4398f.this.m11458e(view2);
                }
            });
        }

        /* renamed from: d */
        public /* synthetic */ void m11458e(View view) {
            StyledPlayerControlView.this.m11500j0(getAdapterPosition());
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$g */
    /* loaded from: classes.dex */
    public class C4399g extends RecyclerView.AbstractC0679h<C4398f> {

        /* renamed from: a */
        private final String[] f16838a;

        /* renamed from: b */
        private final String[] f16839b;

        /* renamed from: c */
        private final Drawable[] f16840c;

        public C4399g(String[] strArr, Drawable[] drawableArr) {
            StyledPlayerControlView.this = r1;
            this.f16838a = strArr;
            this.f16839b = new String[strArr.length];
            this.f16840c = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: a */
        public void onBindViewHolder(C4398f c4398f, int i) {
            c4398f.f16834a.setText(this.f16838a[i]);
            if (this.f16839b[i] == null) {
                c4398f.f16835b.setVisibility(8);
            } else {
                c4398f.f16835b.setText(this.f16839b[i]);
            }
            Drawable drawable = this.f16840c[i];
            ImageView imageView = c4398f.f16836c;
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageDrawable(this.f16840c[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: b */
        public C4398f mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4398f(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4436l0.f17021g, (ViewGroup) null));
        }

        /* renamed from: c */
        public void m11455c(int i, String str) {
            this.f16839b[i] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return this.f16838a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public long getItemId(int i) {
            return i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$h */
    /* loaded from: classes.dex */
    public final class C4400h extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        private final TextView f16842a;

        /* renamed from: b */
        private final View f16843b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4400h(View view) {
            super(view);
            StyledPlayerControlView.this = r1;
            this.f16842a = (TextView) view.findViewById(C4432j0.f16981Q);
            this.f16843b = view.findViewById(C4432j0.f16990g);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.i
                {
                    StyledPlayerControlView.C4400h.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4400h.this.m11451d(view2);
                }
            });
        }

        /* renamed from: c */
        public /* synthetic */ void m11451d(View view) {
            StyledPlayerControlView.this.m11498k0(getAdapterPosition());
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$i */
    /* loaded from: classes.dex */
    public class C4401i extends RecyclerView.AbstractC0679h<C4400h> {

        /* renamed from: a */
        private String[] f16845a = new String[0];

        /* renamed from: b */
        private int f16846b;

        public C4401i() {
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: a */
        public void m11450a(String[] strArr, int i) {
            this.f16845a = strArr;
            this.f16846b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: b */
        public void onBindViewHolder(C4400h c4400h, int i) {
            if (i < this.f16845a.length) {
                c4400h.f16842a.setText(this.f16845a[i]);
            }
            c4400h.f16843b.setVisibility(i == this.f16846b ? 0 : 4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: c */
        public C4400h mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4400h(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4436l0.f17022h, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return this.f16845a.length;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$j */
    /* loaded from: classes.dex */
    public final class C4402j extends AbstractC4404l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C4402j() {
            super();
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: i */
        public /* synthetic */ void m11446j(View view) {
            if (StyledPlayerControlView.this.f16831z0 != null) {
                C2405f.C2411e m17721G = StyledPlayerControlView.this.f16831z0.m17735s().m17721G();
                for (int i = 0; i < this.f16854a.size(); i++) {
                    int intValue = this.f16854a.get(i).intValue();
                    m17721G = m17721G.m17710e(intValue).m17706i(intValue, true);
                }
                ((C2405f) C2445f.m17560e(StyledPlayerControlView.this.f16831z0)).m17744K(m17721G);
                StyledPlayerControlView.this.f16819t0.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l
        /* renamed from: b */
        public void mo11444b(List<Integer> list, List<C4403k> list2, AbstractC2421j.C2422a c2422a) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= list2.size()) {
                    break;
                } else if (list2.get(i).f16853e) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (StyledPlayerControlView.this.f16759D0 != null) {
                ImageView imageView = StyledPlayerControlView.this.f16759D0;
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                imageView.setImageDrawable(z ? styledPlayerControlView.f16765I : styledPlayerControlView.f16766J);
                StyledPlayerControlView.this.f16759D0.setContentDescription(z ? StyledPlayerControlView.this.f16767K : StyledPlayerControlView.this.f16768L);
            }
            this.f16854a = list;
            this.f16855b = list2;
            this.f16856c = c2422a;
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l, androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: e */
        public void onBindViewHolder(C4405m c4405m, int i) {
            super.onBindViewHolder(c4405m, i);
            if (i > 0) {
                c4405m.f16859b.setVisibility(this.f16855b.get(i + (-1)).f16853e ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l
        /* renamed from: f */
        public void mo11440f(C4405m c4405m) {
            boolean z;
            c4405m.f16858a.setText(C4440n0.f17054x);
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f16855b.size()) {
                    z = true;
                    break;
                } else if (this.f16855b.get(i2).f16853e) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            View view = c4405m.f16859b;
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
            c4405m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.j
                {
                    StyledPlayerControlView.C4402j.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4402j.this.m11446j(view2);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4404l
        /* renamed from: h */
        public void mo11438h(String str) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$k */
    /* loaded from: classes.dex */
    public static final class C4403k {

        /* renamed from: a */
        public final int f16849a;

        /* renamed from: b */
        public final int f16850b;

        /* renamed from: c */
        public final int f16851c;

        /* renamed from: d */
        public final String f16852d;

        /* renamed from: e */
        public final boolean f16853e;

        public C4403k(int i, int i2, int i3, String str, boolean z) {
            this.f16849a = i;
            this.f16850b = i2;
            this.f16851c = i3;
            this.f16852d = str;
            this.f16853e = z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC4404l extends RecyclerView.AbstractC0679h<C4405m> {

        /* renamed from: a */
        protected List<Integer> f16854a = new ArrayList();

        /* renamed from: b */
        protected List<C4403k> f16855b = new ArrayList();

        /* renamed from: c */
        protected AbstractC2421j.C2422a f16856c = null;

        public AbstractC4404l() {
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: c */
        public /* synthetic */ void m11442d(C4403k c4403k, View view) {
            if (this.f16856c == null || StyledPlayerControlView.this.f16831z0 == null) {
                return;
            }
            C2405f.C2411e m17721G = StyledPlayerControlView.this.f16831z0.m17735s().m17721G();
            for (int i = 0; i < this.f16854a.size(); i++) {
                int intValue = this.f16854a.get(i).intValue();
                m17721G = intValue == c4403k.f16849a ? m17721G.m17705j(intValue, ((AbstractC2421j.C2422a) C2445f.m17560e(this.f16856c)).m17672e(intValue), new C2405f.C2412f(c4403k.f16850b, c4403k.f16851c)).m17706i(intValue, false) : m17721G.m17710e(intValue).m17706i(intValue, true);
            }
            ((C2405f) C2445f.m17560e(StyledPlayerControlView.this.f16831z0)).m17744K(m17721G);
            mo11438h(c4403k.f16852d);
            StyledPlayerControlView.this.f16819t0.dismiss();
        }

        /* renamed from: a */
        public void m11445a() {
            this.f16855b = Collections.emptyList();
            this.f16856c = null;
        }

        /* renamed from: b */
        public abstract void mo11444b(List<Integer> list, List<C4403k> list2, AbstractC2421j.C2422a c2422a);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: e */
        public void onBindViewHolder(C4405m c4405m, int i) {
            if (StyledPlayerControlView.this.f16831z0 == null || this.f16856c == null) {
                return;
            }
            if (i == 0) {
                mo11440f(c4405m);
                return;
            }
            boolean z = true;
            final C4403k c4403k = this.f16855b.get(i - 1);
            int i2 = 0;
            if (!((C2405f) C2445f.m17560e(StyledPlayerControlView.this.f16831z0)).m17735s().m17717K(c4403k.f16849a, this.f16856c.m17672e(c4403k.f16849a)) || !c4403k.f16853e) {
                z = false;
            }
            c4405m.f16858a.setText(c4403k.f16852d);
            View view = c4405m.f16859b;
            if (!z) {
                i2 = 4;
            }
            view.setVisibility(i2);
            c4405m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.k
                {
                    StyledPlayerControlView.AbstractC4404l.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.AbstractC4404l.this.m11442d(c4403k, view2);
                }
            });
        }

        /* renamed from: f */
        public abstract void mo11440f(C4405m c4405m);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: g */
        public C4405m mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4405m(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4436l0.f17022h, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            if (this.f16855b.isEmpty()) {
                return 0;
            }
            return this.f16855b.size() + 1;
        }

        /* renamed from: h */
        public abstract void mo11438h(String str);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$m */
    /* loaded from: classes.dex */
    public static class C4405m extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        public final TextView f16858a;

        /* renamed from: b */
        public final View f16859b;

        public C4405m(View view) {
            super(view);
            this.f16858a = (TextView) view.findViewById(C4432j0.f16981Q);
            this.f16859b = view.findViewById(C4432j0.f16990g);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$n */
    /* loaded from: classes.dex */
    public interface AbstractC4406n {
        /* renamed from: a */
        void mo11394a(int i);
    }

    static {
        C2515t0.m17054a("goog.exo.ui");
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
        View$OnClickListenerC4395c view$OnClickListenerC4395c;
        boolean z9;
        boolean z10;
        int i2 = C4436l0.f17018d;
        this.f16803l0 = 5000L;
        this.f16805m0 = 15000L;
        this.f16787d0 = 5000;
        this.f16791f0 = 0;
        this.f16789e0 = 200;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4444p0.f17086Y, 0, 0);
            try {
                this.f16803l0 = obtainStyledAttributes.getInt(C4444p0.f17095d0, (int) this.f16803l0);
                this.f16805m0 = obtainStyledAttributes.getInt(C4444p0.f17091b0, (int) this.f16805m0);
                i2 = obtainStyledAttributes.getResourceId(C4444p0.f17089a0, i2);
                this.f16787d0 = obtainStyledAttributes.getInt(C4444p0.f17109k0, this.f16787d0);
                this.f16791f0 = m11524V(obtainStyledAttributes, this.f16791f0);
                boolean z11 = obtainStyledAttributes.getBoolean(C4444p0.f17103h0, true);
                boolean z12 = obtainStyledAttributes.getBoolean(C4444p0.f17097e0, true);
                boolean z13 = obtainStyledAttributes.getBoolean(C4444p0.f17101g0, true);
                boolean z14 = obtainStyledAttributes.getBoolean(C4444p0.f17099f0, true);
                boolean z15 = obtainStyledAttributes.getBoolean(C4444p0.f17105i0, false);
                boolean z16 = obtainStyledAttributes.getBoolean(C4444p0.f17107j0, false);
                boolean z17 = obtainStyledAttributes.getBoolean(C4444p0.f17111l0, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C4444p0.f17113m0, this.f16789e0));
                boolean z18 = obtainStyledAttributes.getBoolean(C4444p0.f17087Z, true);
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
        View$OnClickListenerC4395c view$OnClickListenerC4395c2 = new View$OnClickListenerC4395c();
        this.f16780a = view$OnClickListenerC4395c2;
        this.f16782b = new CopyOnWriteArrayList<>();
        this.f16814r = new AbstractC2539y1.C2541b();
        this.f16816s = new AbstractC2539y1.C2542c();
        StringBuilder sb = new StringBuilder();
        this.f16810p = sb;
        this.f16812q = new Formatter(sb, Locale.getDefault());
        this.f16793g0 = new long[0];
        this.f16795h0 = new boolean[0];
        this.f16797i0 = new long[0];
        this.f16799j0 = new boolean[0];
        boolean z19 = z3;
        this.f16774R = new C2108k0(this.f16805m0, this.f16803l0);
        this.f16818t = new Runnable() { // from class: com.google.android.exoplayer2.ui.m
            {
                StyledPlayerControlView.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StyledPlayerControlView.this.m11469y0();
            }
        };
        this.f16804m = (TextView) findViewById(C4432j0.f16995l);
        this.f16806n = (TextView) findViewById(C4432j0.f16968D);
        ImageView imageView = (ImageView) findViewById(C4432j0.f16979O);
        this.f16759D0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(view$OnClickListenerC4395c2);
        }
        ImageView imageView2 = (ImageView) findViewById(C4432j0.f17001r);
        this.f16760E0 = imageView2;
        m11520Z(imageView2, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m11504h0(view);
            }
        });
        ImageView imageView3 = (ImageView) findViewById(C4432j0.f17005v);
        this.f16761F0 = imageView3;
        m11520Z(imageView3, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m11504h0(view);
            }
        });
        View findViewById = findViewById(C4432j0.f16975K);
        this.f16763G0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(view$OnClickListenerC4395c2);
        }
        int i3 = C4432j0.f16970F;
        AbstractC4479u0 abstractC4479u0 = (AbstractC4479u0) findViewById(i3);
        View findViewById2 = findViewById(C4432j0.f16971G);
        if (abstractC4479u0 != null) {
            this.f16808o = abstractC4479u0;
            view$OnClickListenerC4395c = view$OnClickListenerC4395c2;
            z9 = z;
            z10 = z2;
        } else if (findViewById2 != null) {
            view$OnClickListenerC4395c = view$OnClickListenerC4395c2;
            z9 = z;
            z10 = z2;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, C4442o0.f17058a);
            defaultTimeBar.setId(i3);
            defaultTimeBar.setLayoutParams(findViewById2.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById2.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById2);
            viewGroup.removeView(findViewById2);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f16808o = defaultTimeBar;
        } else {
            view$OnClickListenerC4395c = view$OnClickListenerC4395c2;
            z9 = z;
            z10 = z2;
            this.f16808o = null;
        }
        AbstractC4479u0 abstractC4479u02 = this.f16808o;
        View$OnClickListenerC4395c view$OnClickListenerC4395c3 = view$OnClickListenerC4395c;
        if (abstractC4479u02 != null) {
            abstractC4479u02.mo11254b(view$OnClickListenerC4395c3);
        }
        View findViewById3 = findViewById(C4432j0.f16967C);
        this.f16788e = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(view$OnClickListenerC4395c3);
        }
        View findViewById4 = findViewById(C4432j0.f16969E);
        this.f16784c = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(view$OnClickListenerC4395c3);
        }
        View findViewById5 = findViewById(C4432j0.f17006w);
        this.f16786d = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(view$OnClickListenerC4395c3);
        }
        Typeface m24592b = C0477f.m24592b(context, C4430i0.f16963a);
        View findViewById6 = findViewById(C4432j0.f16973I);
        TextView textView = findViewById6 == null ? (TextView) findViewById(C4432j0.f16974J) : null;
        this.f16796i = textView;
        if (textView != null) {
            textView.setTypeface(m24592b);
        }
        findViewById6 = findViewById6 == null ? textView : findViewById6;
        this.f16792g = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(view$OnClickListenerC4395c3);
        }
        View findViewById7 = findViewById(C4432j0.f16999p);
        TextView textView2 = findViewById7 == null ? (TextView) findViewById(C4432j0.f17000q) : null;
        this.f16794h = textView2;
        if (textView2 != null) {
            textView2.setTypeface(m24592b);
        }
        findViewById7 = findViewById7 == null ? textView2 : findViewById7;
        this.f16790f = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(view$OnClickListenerC4395c3);
        }
        ImageView imageView4 = (ImageView) findViewById(C4432j0.f16972H);
        this.f16798j = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(view$OnClickListenerC4395c3);
        }
        ImageView imageView5 = (ImageView) findViewById(C4432j0.f16976L);
        this.f16800k = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(view$OnClickListenerC4395c3);
        }
        Resources resources = context.getResources();
        this.f16809o0 = resources;
        this.f16756C = resources.getInteger(C4434k0.f17013b) / 100.0f;
        this.f16758D = this.f16809o0.getInteger(C4434k0.f17012a) / 100.0f;
        View findViewById8 = findViewById(C4432j0.f16983S);
        this.f16802l = findViewById8;
        if (findViewById8 != null) {
            m11482s0(false, findViewById8);
        }
        C4452r0 c4452r0 = new C4452r0(this);
        this.f16807n0 = c4452r0;
        c4452r0.m11329V(z9);
        this.f16815r0 = new C4399g(new String[]{this.f16809o0.getString(C4440n0.f17038h), this.f16809o0.getString(C4440n0.f17055y)}, new Drawable[]{this.f16809o0.getDrawable(C4428h0.f16959q), this.f16809o0.getDrawable(C4428h0.f16949g)});
        this.f16821u0 = this.f16809o0.getStringArray(C4422e0.f16933a);
        this.f16823v0 = this.f16809o0.getIntArray(C4422e0.f16934b);
        this.f16829y0 = this.f16809o0.getDimensionPixelSize(C4426g0.f16938a);
        this.f16817s0 = new C4401i();
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(C4436l0.f17020f, (ViewGroup) null);
        this.f16813q0 = recyclerView;
        recyclerView.setAdapter(this.f16815r0);
        this.f16813q0.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16819t0 = new PopupWindow((View) this.f16813q0, -2, -2, true);
        if (C2476p0.f10472a < 23) {
            this.f16819t0.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.f16819t0.setOnDismissListener(this.f16780a);
        this.f16827x0 = true;
        this.f16757C0 = new C4418c0(getResources());
        this.f16765I = this.f16809o0.getDrawable(C4428h0.f16961s);
        this.f16766J = this.f16809o0.getDrawable(C4428h0.f16960r);
        this.f16767K = this.f16809o0.getString(C4440n0.f17032b);
        this.f16768L = this.f16809o0.getString(C4440n0.f17031a);
        this.f16753A0 = new C4402j();
        this.f16755B0 = new C4394b();
        this.f16769M = this.f16809o0.getDrawable(C4428h0.f16951i);
        this.f16770N = this.f16809o0.getDrawable(C4428h0.f16950h);
        this.f16820u = this.f16809o0.getDrawable(C4428h0.f16955m);
        this.f16822v = this.f16809o0.getDrawable(C4428h0.f16956n);
        this.f16824w = this.f16809o0.getDrawable(C4428h0.f16954l);
        this.f16752A = this.f16809o0.getDrawable(C4428h0.f16958p);
        this.f16754B = this.f16809o0.getDrawable(C4428h0.f16957o);
        this.f16771O = this.f16809o0.getString(C4440n0.f17034d);
        this.f16772P = this.f16809o0.getString(C4440n0.f17033c);
        this.f16826x = this.f16809o0.getString(C4440n0.f17040j);
        this.f16828y = this.f16809o0.getString(C4440n0.f17041k);
        this.f16830z = this.f16809o0.getString(C4440n0.f17039i);
        this.f16762G = this.f16809o0.getString(C4440n0.f17044n);
        this.f16764H = this.f16809o0.getString(C4440n0.f17043m);
        this.f16807n0.m11328W((ViewGroup) findViewById(C4432j0.f16987d), true);
        this.f16807n0.m11328W(this.f16790f, z4);
        this.f16807n0.m11328W(this.f16792g, z19);
        this.f16807n0.m11328W(this.f16784c, z5);
        this.f16807n0.m11328W(this.f16786d, z6);
        this.f16807n0.m11328W(this.f16800k, z7);
        this.f16807n0.m11328W(this.f16759D0, z8);
        this.f16807n0.m11328W(this.f16802l, z10);
        this.f16807n0.m11328W(this.f16798j, this.f16791f0 != 0);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.n
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                StyledPlayerControlView.this.m11502i0(view, i4, i5, i6, i7, i8, i9, i10, i11);
            }
        });
    }

    /* renamed from: A0 */
    private void m11550A0() {
        AbstractC2065j0 abstractC2065j0 = this.f16774R;
        if (abstractC2065j0 instanceof C2108k0) {
            this.f16803l0 = ((C2108k0) abstractC2065j0).m18645n();
        }
        int i = (int) (this.f16803l0 / 1000);
        TextView textView = this.f16796i;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f16792g;
        if (view != null) {
            view.setContentDescription(this.f16809o0.getQuantityString(C4438m0.f17025b, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: B0 */
    public void m11548B0() {
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        if (abstractC2201m1 == null) {
            return;
        }
        int round = Math.round(abstractC2201m1.mo16923c().f9037b * 100.0f);
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f16823v0;
            if (i2 >= iArr.length) {
                this.f16825w0 = i3;
                this.f16815r0.m11455c(0, this.f16821u0[i3]);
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
    private void m11546C0() {
        this.f16813q0.measure(0, 0);
        this.f16819t0.setWidth(Math.min(this.f16813q0.getMeasuredWidth(), getWidth() - (this.f16829y0 * 2)));
        this.f16819t0.setHeight(Math.min(getHeight() - (this.f16829y0 * 2), this.f16813q0.getMeasuredHeight()));
    }

    /* renamed from: D0 */
    public void m11544D0() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m11514c0() || !this.f16779W || (imageView = this.f16800k) == null) {
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        if (!this.f16807n0.m11309m(imageView)) {
            m11482s0(false, this.f16800k);
            return;
        }
        if (abstractC2201m1 == null) {
            m11482s0(false, this.f16800k);
            this.f16800k.setImageDrawable(this.f16754B);
            imageView2 = this.f16800k;
        } else {
            m11482s0(true, this.f16800k);
            this.f16800k.setImageDrawable(abstractC2201m1.mo16941T() ? this.f16752A : this.f16754B);
            imageView2 = this.f16800k;
            if (abstractC2201m1.mo16941T()) {
                str = this.f16762G;
                imageView2.setContentDescription(str);
            }
        }
        str = this.f16764H;
        imageView2.setContentDescription(str);
    }

    /* renamed from: E0 */
    public void m11542E0() {
        int i;
        AbstractC2539y1.C2542c c2542c;
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        if (abstractC2201m1 == null) {
            return;
        }
        boolean z = true;
        this.f16783b0 = this.f16781a0 && m11531O(abstractC2201m1.mo16945R(), this.f16816s);
        long j = 0;
        this.f16801k0 = 0L;
        AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
        if (!mo16945R.m16822q()) {
            int mo16882y = abstractC2201m1.mo16882y();
            boolean z2 = this.f16783b0;
            int i2 = z2 ? 0 : mo16882y;
            int mo12221p = z2 ? mo16945R.mo12221p() - 1 : mo16882y;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > mo12221p) {
                    break;
                }
                if (i2 == mo16882y) {
                    this.f16801k0 = C1856i0.m19598d(j2);
                }
                mo16945R.m16823n(i2, this.f16816s);
                AbstractC2539y1.C2542c c2542c2 = this.f16816s;
                if (c2542c2.f10827r == -9223372036854775807L) {
                    C2445f.m17559f(this.f16783b0 ^ z);
                    break;
                }
                int i3 = c2542c2.f10824o;
                while (true) {
                    c2542c = this.f16816s;
                    if (i3 <= c2542c.f10825p) {
                        mo16945R.m16828f(i3, this.f16814r);
                        int m16818c = this.f16814r.m16818c();
                        for (int i4 = 0; i4 < m16818c; i4++) {
                            long m16815f = this.f16814r.m16815f(i4);
                            if (m16815f == Long.MIN_VALUE) {
                                long j3 = this.f16814r.f10807d;
                                if (j3 != -9223372036854775807L) {
                                    m16815f = j3;
                                }
                            }
                            long m16808m = m16815f + this.f16814r.m16808m();
                            if (m16808m >= 0) {
                                long[] jArr = this.f16793g0;
                                if (i == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f16793g0 = Arrays.copyOf(jArr, length);
                                    this.f16795h0 = Arrays.copyOf(this.f16795h0, length);
                                }
                                this.f16793g0[i] = C1856i0.m19598d(j2 + m16808m);
                                this.f16795h0[i] = this.f16814r.m16807n(i4);
                                i++;
                            }
                        }
                        i3++;
                    }
                }
                j2 += c2542c.f10827r;
                i2++;
                z = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long m19598d = C1856i0.m19598d(j);
        TextView textView = this.f16804m;
        if (textView != null) {
            textView.setText(C2476p0.m17396d0(this.f16810p, this.f16812q, m19598d));
        }
        AbstractC4479u0 abstractC4479u0 = this.f16808o;
        if (abstractC4479u0 != null) {
            abstractC4479u0.setDuration(m19598d);
            int length2 = this.f16797i0.length;
            int i5 = i + length2;
            long[] jArr2 = this.f16793g0;
            if (i5 > jArr2.length) {
                this.f16793g0 = Arrays.copyOf(jArr2, i5);
                this.f16795h0 = Arrays.copyOf(this.f16795h0, i5);
            }
            System.arraycopy(this.f16797i0, 0, this.f16793g0, i, length2);
            System.arraycopy(this.f16799j0, 0, this.f16795h0, i, length2);
            this.f16808o.mo11255a(this.f16793g0, this.f16795h0, i5);
        }
        m11469y0();
    }

    /* renamed from: F0 */
    public void m11540F0() {
        m11521Y();
        m11482s0(this.f16753A0.getItemCount() > 0, this.f16759D0);
    }

    /* renamed from: O */
    private static boolean m11531O(AbstractC2539y1 abstractC2539y1, AbstractC2539y1.C2542c c2542c) {
        if (abstractC2539y1.mo12221p() > 100) {
            return false;
        }
        int mo12221p = abstractC2539y1.mo12221p();
        for (int i = 0; i < mo12221p; i++) {
            if (abstractC2539y1.m16823n(i, c2542c).f10827r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Q */
    private void m11529Q(AbstractC2201m1 abstractC2201m1) {
        this.f16774R.mo18647l(abstractC2201m1, false);
    }

    /* renamed from: R */
    private void m11528R(AbstractC2201m1 abstractC2201m1) {
        int mo16966G = abstractC2201m1.mo16966G();
        if (mo16966G == 1) {
            AbstractC2109k1 abstractC2109k1 = this.f16776T;
            if (abstractC2109k1 != null) {
                abstractC2109k1.m18641a();
            } else {
                this.f16774R.mo18651h(abstractC2201m1);
            }
        } else if (mo16966G == 4) {
            m11492n0(abstractC2201m1, abstractC2201m1.mo16882y(), -9223372036854775807L);
        }
        this.f16774R.mo18647l(abstractC2201m1, true);
    }

    /* renamed from: S */
    public void m11527S(AbstractC2201m1 abstractC2201m1) {
        int mo16966G = abstractC2201m1.mo16966G();
        if (mo16966G == 1 || mo16966G == 4 || !abstractC2201m1.mo16911j()) {
            m11528R(abstractC2201m1);
        } else {
            m11529Q(abstractC2201m1);
        }
    }

    /* renamed from: T */
    public void m11526T(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        this.f16813q0.setAdapter(abstractC0679h);
        m11546C0();
        this.f16827x0 = false;
        this.f16819t0.dismiss();
        this.f16827x0 = true;
        this.f16819t0.showAsDropDown(this, (getWidth() - this.f16819t0.getWidth()) - this.f16829y0, (-this.f16819t0.getHeight()) - this.f16829y0);
    }

    /* renamed from: U */
    private void m11525U(AbstractC2421j.C2422a c2422a, int i, List<C4403k> list) {
        C2265s0 m17672e = c2422a.m17672e(i);
        AbstractC2423k m17664a = ((AbstractC2201m1) C2445f.m17560e(this.f16773Q)).mo16935W().m17664a(i);
        for (int i2 = 0; i2 < m17672e.f9640b; i2++) {
            C2262r0 m18258l = m17672e.m18258l(i2);
            for (int i3 = 0; i3 < m18258l.f9628a; i3++) {
                C2521v0 m18264l = m18258l.m18264l(i3);
                if (c2422a.m17671f(i, i2, i3) == 4) {
                    list.add(new C4403k(i, i2, i3, this.f16757C0.mo11250a(m18264l), (m17664a == null || m17664a.mo17666k(m18264l) == -1) ? false : true));
                }
            }
        }
    }

    /* renamed from: V */
    private static int m11524V(TypedArray typedArray, int i) {
        return typedArray.getInt(C4444p0.f17093c0, i);
    }

    /* renamed from: Y */
    private void m11521Y() {
        C2405f c2405f;
        AbstractC2421j.C2422a m17680g;
        this.f16753A0.m11445a();
        this.f16755B0.m11445a();
        if (this.f16773Q == null || (c2405f = this.f16831z0) == null || (m17680g = c2405f.m17680g()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < m17680g.m17674c(); i++) {
            if (m17680g.m17673d(i) == 3 && this.f16807n0.m11309m(this.f16759D0)) {
                m11525U(m17680g, i, arrayList);
                arrayList3.add(Integer.valueOf(i));
            } else if (m17680g.m17673d(i) == 1) {
                m11525U(m17680g, i, arrayList2);
                arrayList4.add(Integer.valueOf(i));
            }
        }
        this.f16753A0.mo11444b(arrayList3, arrayList, m17680g);
        this.f16755B0.mo11444b(arrayList4, arrayList2, m17680g);
    }

    /* renamed from: Z */
    private static void m11520Z(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b0 */
    private static boolean m11516b0(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* renamed from: h0 */
    public void m11504h0(View view) {
        if (this.f16777U == null) {
            return;
        }
        boolean z = !this.f16778V;
        this.f16778V = z;
        m11477u0(this.f16760E0, z);
        m11477u0(this.f16761F0, this.f16778V);
        AbstractC4396d abstractC4396d = this.f16777U;
        if (abstractC4396d == null) {
            return;
        }
        abstractC4396d.m11464a(this.f16778V);
    }

    /* renamed from: i0 */
    public void m11502i0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && this.f16819t0.isShowing()) {
            m11546C0();
            this.f16819t0.update(view, (getWidth() - this.f16819t0.getWidth()) - this.f16829y0, (-this.f16819t0.getHeight()) - this.f16829y0, -1, -1);
        }
    }

    /* renamed from: j0 */
    public void m11500j0(int i) {
        RecyclerView.AbstractC0679h<?> abstractC0679h;
        if (i == 0) {
            this.f16817s0.m11450a(this.f16821u0, this.f16825w0);
            this.f16811p0 = 0;
            abstractC0679h = this.f16817s0;
        } else if (i != 1) {
            this.f16819t0.dismiss();
            return;
        } else {
            this.f16811p0 = 1;
            abstractC0679h = this.f16755B0;
        }
        m11526T(abstractC0679h);
    }

    /* renamed from: k0 */
    public void m11498k0(int i) {
        if (this.f16811p0 == 0 && i != this.f16825w0) {
            setPlaybackSpeed(this.f16823v0[i] / 100.0f);
        }
        this.f16819t0.dismiss();
    }

    /* renamed from: n0 */
    private boolean m11492n0(AbstractC2201m1 abstractC2201m1, int i, long j) {
        return this.f16774R.mo18653f(abstractC2201m1, i, j);
    }

    /* renamed from: o0 */
    public void m11490o0(AbstractC2201m1 abstractC2201m1, long j) {
        int mo16882y;
        AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
        if (this.f16783b0 && !mo16945R.m16822q()) {
            int mo12221p = mo16945R.mo12221p();
            mo16882y = 0;
            while (true) {
                long m16801d = mo16945R.m16823n(mo16882y, this.f16816s).m16801d();
                if (j < m16801d) {
                    break;
                } else if (mo16882y == mo12221p - 1) {
                    j = m16801d;
                    break;
                } else {
                    j -= m16801d;
                    mo16882y++;
                }
            }
        } else {
            mo16882y = abstractC2201m1.mo16882y();
        }
        if (!m11492n0(abstractC2201m1, mo16882y, j)) {
            m11469y0();
        }
    }

    /* renamed from: p0 */
    private boolean m11488p0() {
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        return (abstractC2201m1 == null || abstractC2201m1.mo16966G() == 4 || this.f16773Q.mo16966G() == 1 || !this.f16773Q.mo16911j()) ? false : true;
    }

    /* renamed from: s0 */
    private void m11482s0(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.f16756C : this.f16758D);
    }

    private void setPlaybackSpeed(float f) {
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        if (abstractC2201m1 == null) {
            return;
        }
        this.f16774R.mo18658a(abstractC2201m1, abstractC2201m1.mo16923c().m18879b(f));
    }

    /* renamed from: t0 */
    private void m11479t0() {
        AbstractC2065j0 abstractC2065j0 = this.f16774R;
        if (abstractC2065j0 instanceof C2108k0) {
            this.f16805m0 = ((C2108k0) abstractC2065j0).m18646m();
        }
        int i = (int) (this.f16805m0 / 1000);
        TextView textView = this.f16794h;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f16790f;
        if (view != null) {
            view.setContentDescription(this.f16809o0.getQuantityString(C4438m0.f17024a, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: u0 */
    private void m11477u0(ImageView imageView, boolean z) {
        String str;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.f16769M);
            str = this.f16771O;
        } else {
            imageView.setImageDrawable(this.f16770N);
            str = this.f16772P;
        }
        imageView.setContentDescription(str);
    }

    /* renamed from: v0 */
    private static void m11475v0(View view, boolean z) {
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
    public void m11473w0() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC4479u0 abstractC4479u0;
        if (!m11514c0() || !this.f16779W) {
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        boolean z5 = false;
        if (abstractC2201m1 != null) {
            AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
            if (!mo16945R.m16822q() && !abstractC2201m1.mo16919f()) {
                mo16945R.m16823n(abstractC2201m1.mo16882y(), this.f16816s);
                AbstractC2539y1.C2542c c2542c = this.f16816s;
                z3 = c2542c.f10819j;
                z2 = z3 || !c2542c.m16799f() || abstractC2201m1.hasPrevious();
                boolean z6 = z3 && this.f16774R.mo18655d();
                z4 = z3 && this.f16774R.mo18648k();
                if ((this.f16816s.m16799f() && this.f16816s.f10820k) || abstractC2201m1.hasNext()) {
                    z5 = true;
                }
                z = z5;
                z5 = z6;
                if (z5) {
                    m11550A0();
                }
                if (z4) {
                    m11479t0();
                }
                m11482s0(z2, this.f16784c);
                m11482s0(z5, this.f16792g);
                m11482s0(z4, this.f16790f);
                m11482s0(z, this.f16786d);
                abstractC4479u0 = this.f16808o;
                if (abstractC4479u0 != null) {
                    return;
                }
                abstractC4479u0.setEnabled(z3);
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
        m11482s0(z2, this.f16784c);
        m11482s0(z5, this.f16792g);
        m11482s0(z4, this.f16790f);
        m11482s0(z, this.f16786d);
        abstractC4479u0 = this.f16808o;
        if (abstractC4479u0 != null) {
        }
    }

    /* renamed from: x0 */
    public void m11471x0() {
        View view;
        Resources resources;
        int i;
        if (!m11514c0() || !this.f16779W || this.f16788e == null) {
            return;
        }
        if (m11488p0()) {
            ((ImageView) this.f16788e).setImageDrawable(this.f16809o0.getDrawable(C4428h0.f16952j));
            view = this.f16788e;
            resources = this.f16809o0;
            i = C4440n0.f17036f;
        } else {
            ((ImageView) this.f16788e).setImageDrawable(this.f16809o0.getDrawable(C4428h0.f16953k));
            view = this.f16788e;
            resources = this.f16809o0;
            i = C4440n0.f17037g;
        }
        view.setContentDescription(resources.getString(i));
    }

    /* renamed from: y0 */
    public void m11469y0() {
        long j;
        if (!m11514c0() || !this.f16779W) {
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        long j2 = 0;
        if (abstractC2201m1 != null) {
            j2 = this.f16801k0 + abstractC2201m1.mo16971D();
            j = this.f16801k0 + abstractC2201m1.mo16939U();
        } else {
            j = 0;
        }
        TextView textView = this.f16806n;
        if (textView != null && !this.f16785c0) {
            textView.setText(C2476p0.m17396d0(this.f16810p, this.f16812q, j2));
        }
        AbstractC4479u0 abstractC4479u0 = this.f16808o;
        if (abstractC4479u0 != null) {
            abstractC4479u0.setPosition(j2);
            this.f16808o.setBufferedPosition(j);
        }
        AbstractC4397e abstractC4397e = this.f16775S;
        if (abstractC4397e != null) {
            abstractC4397e.m11463a(j2, j);
        }
        removeCallbacks(this.f16818t);
        int mo16966G = abstractC2201m1 == null ? 1 : abstractC2201m1.mo16966G();
        long j3 = 1000;
        if (abstractC2201m1 == null || !abstractC2201m1.isPlaying()) {
            if (mo16966G == 4 || mo16966G == 1) {
                return;
            }
            postDelayed(this.f16818t, 1000L);
            return;
        }
        AbstractC4479u0 abstractC4479u02 = this.f16808o;
        long min = Math.min(abstractC4479u02 != null ? abstractC4479u02.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
        float f = abstractC2201m1.mo16923c().f9037b;
        if (f > 0.0f) {
            j3 = ((float) min) / f;
        }
        postDelayed(this.f16818t, C2476p0.m17369r(j3, this.f16789e0, 1000L));
    }

    /* renamed from: z0 */
    public void m11467z0() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m11514c0() || !this.f16779W || (imageView = this.f16798j) == null) {
            return;
        }
        if (this.f16791f0 == 0) {
            m11482s0(false, imageView);
            return;
        }
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        if (abstractC2201m1 == null) {
            m11482s0(false, imageView);
            this.f16798j.setImageDrawable(this.f16820u);
            this.f16798j.setContentDescription(this.f16826x);
            return;
        }
        m11482s0(true, imageView);
        int mo16947Q = abstractC2201m1.mo16947Q();
        if (mo16947Q == 0) {
            this.f16798j.setImageDrawable(this.f16820u);
            imageView2 = this.f16798j;
            str = this.f16826x;
        } else if (mo16947Q == 1) {
            this.f16798j.setImageDrawable(this.f16822v);
            imageView2 = this.f16798j;
            str = this.f16828y;
        } else if (mo16947Q != 2) {
            return;
        } else {
            this.f16798j.setImageDrawable(this.f16824w);
            imageView2 = this.f16798j;
            str = this.f16830z;
        }
        imageView2.setContentDescription(str);
    }

    /* renamed from: N */
    public void m11532N(AbstractC4406n abstractC4406n) {
        C2445f.m17560e(abstractC4406n);
        this.f16782b.add(abstractC4406n);
    }

    /* renamed from: P */
    public boolean m11530P(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        if (abstractC2201m1 == null || !m11516b0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (abstractC2201m1.mo16966G() == 4) {
                return true;
            }
            this.f16774R.mo18656c(abstractC2201m1);
            return true;
        } else if (keyCode == 89) {
            this.f16774R.mo18654e(abstractC2201m1);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m11527S(abstractC2201m1);
                return true;
            } else if (keyCode == 87) {
                this.f16774R.mo18649j(abstractC2201m1);
                return true;
            } else if (keyCode == 88) {
                this.f16774R.mo18650i(abstractC2201m1);
                return true;
            } else if (keyCode == 126) {
                m11528R(abstractC2201m1);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m11529Q(abstractC2201m1);
                return true;
            }
        }
    }

    /* renamed from: W */
    public void m11523W() {
        this.f16807n0.m11307o();
    }

    /* renamed from: X */
    public void m11522X() {
        this.f16807n0.m11304r();
    }

    /* renamed from: a0 */
    public boolean m11518a0() {
        return this.f16807n0.m11301u();
    }

    /* renamed from: c0 */
    public boolean m11514c0() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m11530P(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: g0 */
    public void m11506g0() {
        Iterator<AbstractC4406n> it = this.f16782b.iterator();
        while (it.hasNext()) {
            it.next().mo11394a(getVisibility());
        }
    }

    public AbstractC2201m1 getPlayer() {
        return this.f16773Q;
    }

    public int getRepeatToggleModes() {
        return this.f16791f0;
    }

    public boolean getShowShuffleButton() {
        return this.f16807n0.m11309m(this.f16800k);
    }

    public boolean getShowSubtitleButton() {
        return this.f16807n0.m11309m(this.f16759D0);
    }

    public int getShowTimeoutMs() {
        return this.f16787d0;
    }

    public boolean getShowVrButton() {
        return this.f16807n0.m11309m(this.f16802l);
    }

    /* renamed from: l0 */
    public void m11496l0(AbstractC4406n abstractC4406n) {
        this.f16782b.remove(abstractC4406n);
    }

    /* renamed from: m0 */
    public void m11494m0() {
        View view = this.f16788e;
        if (view != null) {
            view.requestFocus();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16807n0.m11337N();
        this.f16779W = true;
        if (m11518a0()) {
            this.f16807n0.m11330U();
        }
        m11484r0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16807n0.m11336O();
        this.f16779W = false;
        removeCallbacks(this.f16818t);
        this.f16807n0.m11331T();
    }

    /* renamed from: q0 */
    public void m11486q0() {
        this.f16807n0.m11325Z();
    }

    /* renamed from: r0 */
    public void m11484r0() {
        m11471x0();
        m11473w0();
        m11467z0();
        m11544D0();
        m11540F0();
        m11542E0();
    }

    public void setAnimationEnabled(boolean z) {
        this.f16807n0.m11329V(z);
    }

    public void setControlDispatcher(AbstractC2065j0 abstractC2065j0) {
        if (this.f16774R != abstractC2065j0) {
            this.f16774R = abstractC2065j0;
            m11473w0();
        }
    }

    /* renamed from: setOnFullScreenModeChangedListener */
    public void m11481xe241d129(AbstractC4396d abstractC4396d) {
        this.f16777U = abstractC4396d;
        boolean z = true;
        m11475v0(this.f16760E0, abstractC4396d != null);
        ImageView imageView = this.f16761F0;
        if (abstractC4396d == null) {
            z = false;
        }
        m11475v0(imageView, z);
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2109k1 abstractC2109k1) {
        this.f16776T = abstractC2109k1;
    }

    public void setPlayer(AbstractC2201m1 abstractC2201m1) {
        C2405f c2405f;
        boolean z = true;
        C2445f.m17559f(Looper.myLooper() == Looper.getMainLooper());
        if (abstractC2201m1 != null && abstractC2201m1.mo16943S() != Looper.getMainLooper()) {
            z = false;
        }
        C2445f.m17564a(z);
        AbstractC2201m1 abstractC2201m12 = this.f16773Q;
        if (abstractC2201m12 == abstractC2201m1) {
            return;
        }
        if (abstractC2201m12 != null) {
            abstractC2201m12.mo16884x(this.f16780a);
        }
        this.f16773Q = abstractC2201m1;
        if (abstractC2201m1 != null) {
            abstractC2201m1.mo16892t(this.f16780a);
        }
        if (abstractC2201m1 instanceof AbstractC2496q0) {
            AbstractC2428n mo16903n = ((AbstractC2496q0) abstractC2201m1).mo16903n();
            if (mo16903n instanceof C2405f) {
                c2405f = (C2405f) mo16903n;
            }
            m11484r0();
            m11548B0();
        }
        c2405f = null;
        this.f16831z0 = c2405f;
        m11484r0();
        m11548B0();
    }

    public void setProgressUpdateListener(AbstractC4397e abstractC4397e) {
        this.f16775S = abstractC4397e;
    }

    public void setRepeatToggleModes(int i) {
        this.f16791f0 = i;
        AbstractC2201m1 abstractC2201m1 = this.f16773Q;
        boolean z = false;
        if (abstractC2201m1 != null) {
            int mo16947Q = abstractC2201m1.mo16947Q();
            if (i == 0 && mo16947Q != 0) {
                this.f16774R.mo18657b(this.f16773Q, 0);
            } else if (i == 1 && mo16947Q == 2) {
                this.f16774R.mo18657b(this.f16773Q, 1);
            } else if (i == 2 && mo16947Q == 1) {
                this.f16774R.mo18657b(this.f16773Q, 2);
            }
        }
        C4452r0 c4452r0 = this.f16807n0;
        ImageView imageView = this.f16798j;
        if (i != 0) {
            z = true;
        }
        c4452r0.m11328W(imageView, z);
        m11467z0();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f16807n0.m11328W(this.f16790f, z);
        m11473w0();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f16781a0 = z;
        m11542E0();
    }

    public void setShowNextButton(boolean z) {
        this.f16807n0.m11328W(this.f16786d, z);
        m11473w0();
    }

    public void setShowPreviousButton(boolean z) {
        this.f16807n0.m11328W(this.f16784c, z);
        m11473w0();
    }

    public void setShowRewindButton(boolean z) {
        this.f16807n0.m11328W(this.f16792g, z);
        m11473w0();
    }

    public void setShowShuffleButton(boolean z) {
        this.f16807n0.m11328W(this.f16800k, z);
        m11544D0();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f16807n0.m11328W(this.f16759D0, z);
    }

    public void setShowTimeoutMs(int i) {
        this.f16787d0 = i;
        if (m11518a0()) {
            this.f16807n0.m11330U();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f16807n0.m11328W(this.f16802l, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f16789e0 = C2476p0.m17371q(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f16802l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m11482s0(onClickListener != null, this.f16802l);
        }
    }
}
