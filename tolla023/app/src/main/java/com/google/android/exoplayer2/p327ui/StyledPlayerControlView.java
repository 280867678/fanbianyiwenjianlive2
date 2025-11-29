package com.google.android.exoplayer2.p327ui;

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
import com.google.android.exoplayer2.p327ui.AbstractC4552u0;
import com.google.android.exoplayer2.p327ui.StyledPlayerControlView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p063c.p120j.p121a.p122a.AbstractC2089j0;
import p063c.p120j.p121a.p122a.AbstractC2133k1;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2520q0;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2132k0;
import p063c.p120j.p121a.p122a.C2218l1;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2539t0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2445j;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2447k;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2452n;
import p063c.p120j.p121a.p122a.p166o2.C2429f;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.C2468e0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView */
/* loaded from: classes.dex */
public class StyledPlayerControlView extends FrameLayout {

    /* renamed from: A */
    private final Drawable f16925A;

    /* renamed from: A0 */
    private AbstractC4477l f16926A0;

    /* renamed from: B */
    private final Drawable f16927B;

    /* renamed from: B0 */
    private AbstractC4477l f16928B0;

    /* renamed from: C */
    private final float f16929C;

    /* renamed from: C0 */
    private AbstractC4555v0 f16930C0;

    /* renamed from: D */
    private final float f16931D;

    /* renamed from: D0 */
    private ImageView f16932D0;

    /* renamed from: E0 */
    private ImageView f16933E0;

    /* renamed from: F0 */
    private ImageView f16934F0;

    /* renamed from: G */
    private final String f16935G;

    /* renamed from: G0 */
    private View f16936G0;

    /* renamed from: H */
    private final String f16937H;

    /* renamed from: I */
    private final Drawable f16938I;

    /* renamed from: J */
    private final Drawable f16939J;

    /* renamed from: K */
    private final String f16940K;

    /* renamed from: L */
    private final String f16941L;

    /* renamed from: M */
    private final Drawable f16942M;

    /* renamed from: N */
    private final Drawable f16943N;

    /* renamed from: O */
    private final String f16944O;

    /* renamed from: P */
    private final String f16945P;

    /* renamed from: Q */
    private AbstractC2225m1 f16946Q;

    /* renamed from: R */
    private AbstractC2089j0 f16947R;

    /* renamed from: S */
    private AbstractC4470e f16948S;

    /* renamed from: T */
    private AbstractC2133k1 f16949T;

    /* renamed from: U */
    private AbstractC4469d f16950U;

    /* renamed from: V */
    private boolean f16951V;

    /* renamed from: W */
    private boolean f16952W;

    /* renamed from: a */
    private final View$OnClickListenerC4468c f16953a;

    /* renamed from: a0 */
    private boolean f16954a0;

    /* renamed from: b */
    private final CopyOnWriteArrayList<AbstractC4479n> f16955b;

    /* renamed from: b0 */
    private boolean f16956b0;

    /* renamed from: c */
    private final View f16957c;

    /* renamed from: c0 */
    private boolean f16958c0;

    /* renamed from: d */
    private final View f16959d;

    /* renamed from: d0 */
    private int f16960d0;

    /* renamed from: e */
    private final View f16961e;

    /* renamed from: e0 */
    private int f16962e0;

    /* renamed from: f */
    private final View f16963f;

    /* renamed from: f0 */
    private int f16964f0;

    /* renamed from: g */
    private final View f16965g;

    /* renamed from: g0 */
    private long[] f16966g0;

    /* renamed from: h */
    private final TextView f16967h;

    /* renamed from: h0 */
    private boolean[] f16968h0;

    /* renamed from: i */
    private final TextView f16969i;

    /* renamed from: i0 */
    private long[] f16970i0;

    /* renamed from: j */
    private final ImageView f16971j;

    /* renamed from: j0 */
    private boolean[] f16972j0;

    /* renamed from: k */
    private final ImageView f16973k;

    /* renamed from: k0 */
    private long f16974k0;

    /* renamed from: l */
    private final View f16975l;

    /* renamed from: l0 */
    private long f16976l0;

    /* renamed from: m */
    private final TextView f16977m;

    /* renamed from: m0 */
    private long f16978m0;

    /* renamed from: n */
    private final TextView f16979n;

    /* renamed from: n0 */
    private C4525r0 f16980n0;

    /* renamed from: o */
    private final AbstractC4552u0 f16981o;

    /* renamed from: o0 */
    private Resources f16982o0;

    /* renamed from: p */
    private final StringBuilder f16983p;

    /* renamed from: p0 */
    private int f16984p0;

    /* renamed from: q */
    private final Formatter f16985q;

    /* renamed from: q0 */
    private RecyclerView f16986q0;

    /* renamed from: r */
    private final AbstractC2563y1.C2565b f16987r;

    /* renamed from: r0 */
    private C4472g f16988r0;

    /* renamed from: s */
    private final AbstractC2563y1.C2566c f16989s;

    /* renamed from: s0 */
    private C4474i f16990s0;

    /* renamed from: t */
    private final Runnable f16991t;

    /* renamed from: t0 */
    private PopupWindow f16992t0;

    /* renamed from: u */
    private final Drawable f16993u;

    /* renamed from: u0 */
    private String[] f16994u0;

    /* renamed from: v */
    private final Drawable f16995v;

    /* renamed from: v0 */
    private int[] f16996v0;

    /* renamed from: w */
    private final Drawable f16997w;

    /* renamed from: w0 */
    private int f16998w0;

    /* renamed from: x */
    private final String f16999x;

    /* renamed from: x0 */
    private boolean f17000x0;

    /* renamed from: y */
    private final String f17001y;

    /* renamed from: y0 */
    private int f17002y0;

    /* renamed from: z */
    private final String f17003z;

    /* renamed from: z0 */
    private C2429f f17004z0;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$b */
    /* loaded from: classes.dex */
    public final class C4467b extends AbstractC4477l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C4467b() {
            super();
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: i */
        public /* synthetic */ void m12375j(View view) {
            if (StyledPlayerControlView.this.f17004z0 != null) {
                C2429f.C2435e m18728G = StyledPlayerControlView.this.f17004z0.m18742s().m18728G();
                for (int i = 0; i < this.f17027a.size(); i++) {
                    m18728G = m18728G.m18717e(this.f17027a.get(i).intValue());
                }
                ((C2429f) C2469f.m18567e(StyledPlayerControlView.this.f17004z0)).m18751K(m18728G);
            }
            StyledPlayerControlView.this.f16988r0.m12365c(1, StyledPlayerControlView.this.getResources().getString(C4513n0.f17226w));
            StyledPlayerControlView.this.f16992t0.dismiss();
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l
        /* renamed from: b */
        public void mo12354b(List<Integer> list, List<C4476k> list2, AbstractC2445j.C2446a c2446a) {
            boolean z;
            C4472g c4472g;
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
                C2289s0 m18679e = c2446a.m18679e(intValue);
                if (StyledPlayerControlView.this.f17004z0 != null && StyledPlayerControlView.this.f17004z0.m18742s().m18724K(intValue, m18679e)) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (list2.isEmpty()) {
                c4472g = StyledPlayerControlView.this.f16988r0;
                resources = StyledPlayerControlView.this.getResources();
                i = C4513n0.f17227x;
            } else if (z) {
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    C4476k c4476k = list2.get(i3);
                    if (c4476k.f17026e) {
                        c4472g = StyledPlayerControlView.this.f16988r0;
                        str = c4476k.f17025d;
                        c4472g.m12365c(1, str);
                        break;
                    }
                }
                this.f17027a = list;
                this.f17028b = list2;
                this.f17029c = c2446a;
            } else {
                c4472g = StyledPlayerControlView.this.f16988r0;
                resources = StyledPlayerControlView.this.getResources();
                i = C4513n0.f17226w;
            }
            str = resources.getString(i);
            c4472g.m12365c(1, str);
            this.f17027a = list;
            this.f17028b = list2;
            this.f17029c = c2446a;
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l
        /* renamed from: f */
        public void mo12350f(C4478m c4478m) {
            boolean z;
            c4478m.f17031a.setText(C4513n0.f17226w);
            C2429f.C2433d m18742s = ((C2429f) C2469f.m18567e(StyledPlayerControlView.this.f17004z0)).m18742s();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f17027a.size()) {
                    z = false;
                    break;
                }
                int intValue = this.f17027a.get(i2).intValue();
                if (m18742s.m18724K(intValue, ((AbstractC2445j.C2446a) C2469f.m18567e(this.f17029c)).m18679e(intValue))) {
                    z = true;
                    break;
                }
                i2++;
            }
            View view = c4478m.f17032b;
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
            c4478m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.g
                {
                    StyledPlayerControlView.C4467b.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4467b.this.m12375j(view2);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l
        /* renamed from: h */
        public void mo12348h(String str) {
            StyledPlayerControlView.this.f16988r0.m12365c(1, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$c */
    /* loaded from: classes.dex */
    public final class View$OnClickListenerC4468c implements AbstractC2225m1.AbstractC2226a, AbstractC4552u0.AbstractC4553a, View.OnClickListener, PopupWindow.OnDismissListener {
        private View$OnClickListenerC4468c() {
            StyledPlayerControlView.this = r1;
        }

        @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0.AbstractC4553a
        /* renamed from: a */
        public void mo12163a(AbstractC4552u0 abstractC4552u0, long j) {
            if (StyledPlayerControlView.this.f16979n != null) {
                StyledPlayerControlView.this.f16979n.setText(C2500p0.m18403d0(StyledPlayerControlView.this.f16983p, StyledPlayerControlView.this.f16985q, j));
            }
        }

        @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0.AbstractC4553a
        /* renamed from: b */
        public void mo12162b(AbstractC4552u0 abstractC4552u0, long j, boolean z) {
            StyledPlayerControlView.this.f16958c0 = false;
            if (!z && StyledPlayerControlView.this.f16946Q != null) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                styledPlayerControlView.m12400o0(styledPlayerControlView.f16946Q, j);
            }
            StyledPlayerControlView.this.f16980n0.m12240U();
        }

        @Override // com.google.android.exoplayer2.p327ui.AbstractC4552u0.AbstractC4553a
        /* renamed from: c */
        public void mo12161c(AbstractC4552u0 abstractC4552u0, long j) {
            StyledPlayerControlView.this.f16958c0 = true;
            if (StyledPlayerControlView.this.f16979n != null) {
                StyledPlayerControlView.this.f16979n.setText(C2500p0.m18403d0(StyledPlayerControlView.this.f16983p, StyledPlayerControlView.this.f16985q, j));
            }
            StyledPlayerControlView.this.f16980n0.m12241T();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerControlView styledPlayerControlView;
            RecyclerView.AbstractC0679h abstractC0679h;
            AbstractC2225m1 abstractC2225m1 = StyledPlayerControlView.this.f16946Q;
            if (abstractC2225m1 == null) {
                return;
            }
            StyledPlayerControlView.this.f16980n0.m12240U();
            if (StyledPlayerControlView.this.f16959d == view) {
                StyledPlayerControlView.this.f16947R.mo19656j(abstractC2225m1);
            } else if (StyledPlayerControlView.this.f16957c == view) {
                StyledPlayerControlView.this.f16947R.mo19657i(abstractC2225m1);
            } else if (StyledPlayerControlView.this.f16963f == view) {
                if (abstractC2225m1.mo17973G() == 4) {
                    return;
                }
                StyledPlayerControlView.this.f16947R.mo19663c(abstractC2225m1);
            } else if (StyledPlayerControlView.this.f16965g == view) {
                StyledPlayerControlView.this.f16947R.mo19661e(abstractC2225m1);
            } else if (StyledPlayerControlView.this.f16961e == view) {
                StyledPlayerControlView.this.m12437S(abstractC2225m1);
            } else if (StyledPlayerControlView.this.f16971j == view) {
                StyledPlayerControlView.this.f16947R.mo19664b(abstractC2225m1, C2468e0.m18573a(abstractC2225m1.mo17954Q(), StyledPlayerControlView.this.f16964f0));
            } else if (StyledPlayerControlView.this.f16973k == view) {
                StyledPlayerControlView.this.f16947R.mo19659g(abstractC2225m1, !abstractC2225m1.mo17948T());
            } else {
                if (StyledPlayerControlView.this.f16936G0 == view) {
                    StyledPlayerControlView.this.f16980n0.m12241T();
                    styledPlayerControlView = StyledPlayerControlView.this;
                    abstractC0679h = styledPlayerControlView.f16988r0;
                } else if (StyledPlayerControlView.this.f16932D0 != view) {
                    return;
                } else {
                    StyledPlayerControlView.this.f16980n0.m12241T();
                    styledPlayerControlView = StyledPlayerControlView.this;
                    abstractC0679h = styledPlayerControlView.f16926A0;
                }
                styledPlayerControlView.m12436T(abstractC0679h);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (StyledPlayerControlView.this.f17000x0) {
                StyledPlayerControlView.this.f16980n0.m12240U();
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
            if (c2227b.mo18272c(5, 6)) {
                StyledPlayerControlView.this.m12381x0();
            }
            if (c2227b.mo18272c(5, 6, 8)) {
                StyledPlayerControlView.this.m12379y0();
            }
            if (c2227b.mo18273b(9)) {
                StyledPlayerControlView.this.m12377z0();
            }
            if (c2227b.mo18273b(10)) {
                StyledPlayerControlView.this.m12454D0();
            }
            if (c2227b.mo18272c(9, 10, 12, 0)) {
                StyledPlayerControlView.this.m12383w0();
            }
            if (c2227b.mo18272c(12, 0)) {
                StyledPlayerControlView.this.m12452E0();
            }
            if (c2227b.mo18273b(13)) {
                StyledPlayerControlView.this.m12458B0();
            }
            if (c2227b.mo18273b(2)) {
                StyledPlayerControlView.this.m12450F0();
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2218l1.m19516b(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo11x87d9a236(boolean z) {
            C2218l1.m19515c(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2218l1.m19514d(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2218l1.m19513e(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2218l1.m19512f(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onMediaItemTransition(C1627a1 c1627a1, int i) {
            C2218l1.m19511g(this, c1627a1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            C2218l1.m19510h(this, z, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackParametersChanged(C2090j1 c2090j1) {
            C2218l1.m19509i(this, c2090j1);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            C2218l1.m19508j(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2218l1.m19507k(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerError(C2456p0 c2456p0) {
            C2218l1.m19506l(this, c2456p0);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2218l1.m19505m(this, z, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2218l1.m19504n(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2218l1.m19503o(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onSeekProcessed() {
            C2218l1.m19502p(this);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2218l1.m19501q(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2218l1.m19500r(this, list);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i) {
            C2218l1.m19499s(this, abstractC2563y1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
            C2218l1.m19498t(this, abstractC2563y1, obj, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTracksChanged(C2289s0 c2289s0, C2448l c2448l) {
            C2218l1.m19497u(this, c2289s0, c2448l);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4469d {
        /* renamed from: a */
        void m12374a(boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$e */
    /* loaded from: classes.dex */
    public interface AbstractC4470e {
        /* renamed from: a */
        void m12373a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$f */
    /* loaded from: classes.dex */
    public final class C4471f extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        private final TextView f17007a;

        /* renamed from: b */
        private final TextView f17008b;

        /* renamed from: c */
        private final ImageView f17009c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4471f(View view) {
            super(view);
            StyledPlayerControlView.this = r1;
            this.f17007a = (TextView) view.findViewById(C4505j0.f17176t);
            this.f17008b = (TextView) view.findViewById(C4505j0.f17151N);
            this.f17009c = (ImageView) view.findViewById(C4505j0.f17175s);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.h
                {
                    StyledPlayerControlView.C4471f.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4471f.this.m12368e(view2);
                }
            });
        }

        /* renamed from: d */
        public /* synthetic */ void m12368e(View view) {
            StyledPlayerControlView.this.m12410j0(getAdapterPosition());
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$g */
    /* loaded from: classes.dex */
    public class C4472g extends RecyclerView.AbstractC0679h<C4471f> {

        /* renamed from: a */
        private final String[] f17011a;

        /* renamed from: b */
        private final String[] f17012b;

        /* renamed from: c */
        private final Drawable[] f17013c;

        public C4472g(String[] strArr, Drawable[] drawableArr) {
            StyledPlayerControlView.this = r1;
            this.f17011a = strArr;
            this.f17012b = new String[strArr.length];
            this.f17013c = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: a */
        public void onBindViewHolder(C4471f c4471f, int i) {
            c4471f.f17007a.setText(this.f17011a[i]);
            if (this.f17012b[i] == null) {
                c4471f.f17008b.setVisibility(8);
            } else {
                c4471f.f17008b.setText(this.f17012b[i]);
            }
            Drawable drawable = this.f17013c[i];
            ImageView imageView = c4471f.f17009c;
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageDrawable(this.f17013c[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: b */
        public C4471f mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4471f(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4509l0.f17194g, (ViewGroup) null));
        }

        /* renamed from: c */
        public void m12365c(int i, String str) {
            this.f17012b[i] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return this.f17011a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public long getItemId(int i) {
            return i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$h */
    /* loaded from: classes.dex */
    public final class C4473h extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        private final TextView f17015a;

        /* renamed from: b */
        private final View f17016b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4473h(View view) {
            super(view);
            StyledPlayerControlView.this = r1;
            this.f17015a = (TextView) view.findViewById(C4505j0.f17154Q);
            this.f17016b = view.findViewById(C4505j0.f17163g);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.i
                {
                    StyledPlayerControlView.C4473h.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4473h.this.m12361d(view2);
                }
            });
        }

        /* renamed from: c */
        public /* synthetic */ void m12361d(View view) {
            StyledPlayerControlView.this.m12408k0(getAdapterPosition());
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$i */
    /* loaded from: classes.dex */
    public class C4474i extends RecyclerView.AbstractC0679h<C4473h> {

        /* renamed from: a */
        private String[] f17018a = new String[0];

        /* renamed from: b */
        private int f17019b;

        public C4474i() {
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: a */
        public void m12360a(String[] strArr, int i) {
            this.f17018a = strArr;
            this.f17019b = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: b */
        public void onBindViewHolder(C4473h c4473h, int i) {
            if (i < this.f17018a.length) {
                c4473h.f17015a.setText(this.f17018a[i]);
            }
            c4473h.f17016b.setVisibility(i == this.f17019b ? 0 : 4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: c */
        public C4473h mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4473h(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4509l0.f17195h, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return this.f17018a.length;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$j */
    /* loaded from: classes.dex */
    public final class C4475j extends AbstractC4477l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C4475j() {
            super();
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: i */
        public /* synthetic */ void m12356j(View view) {
            if (StyledPlayerControlView.this.f17004z0 != null) {
                C2429f.C2435e m18728G = StyledPlayerControlView.this.f17004z0.m18742s().m18728G();
                for (int i = 0; i < this.f17027a.size(); i++) {
                    int intValue = this.f17027a.get(i).intValue();
                    m18728G = m18728G.m18717e(intValue).m18713i(intValue, true);
                }
                ((C2429f) C2469f.m18567e(StyledPlayerControlView.this.f17004z0)).m18751K(m18728G);
                StyledPlayerControlView.this.f16992t0.dismiss();
            }
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l
        /* renamed from: b */
        public void mo12354b(List<Integer> list, List<C4476k> list2, AbstractC2445j.C2446a c2446a) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= list2.size()) {
                    break;
                } else if (list2.get(i).f17026e) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (StyledPlayerControlView.this.f16932D0 != null) {
                ImageView imageView = StyledPlayerControlView.this.f16932D0;
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                imageView.setImageDrawable(z ? styledPlayerControlView.f16938I : styledPlayerControlView.f16939J);
                StyledPlayerControlView.this.f16932D0.setContentDescription(z ? StyledPlayerControlView.this.f16940K : StyledPlayerControlView.this.f16941L);
            }
            this.f17027a = list;
            this.f17028b = list2;
            this.f17029c = c2446a;
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l, androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: e */
        public void onBindViewHolder(C4478m c4478m, int i) {
            super.onBindViewHolder(c4478m, i);
            if (i > 0) {
                c4478m.f17032b.setVisibility(this.f17028b.get(i + (-1)).f17026e ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l
        /* renamed from: f */
        public void mo12350f(C4478m c4478m) {
            boolean z;
            c4478m.f17031a.setText(C4513n0.f17227x);
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f17028b.size()) {
                    z = true;
                    break;
                } else if (this.f17028b.get(i2).f17026e) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            View view = c4478m.f17032b;
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
            c4478m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.j
                {
                    StyledPlayerControlView.C4475j.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C4475j.this.m12356j(view2);
                }
            });
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4477l
        /* renamed from: h */
        public void mo12348h(String str) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$k */
    /* loaded from: classes.dex */
    public static final class C4476k {

        /* renamed from: a */
        public final int f17022a;

        /* renamed from: b */
        public final int f17023b;

        /* renamed from: c */
        public final int f17024c;

        /* renamed from: d */
        public final String f17025d;

        /* renamed from: e */
        public final boolean f17026e;

        public C4476k(int i, int i2, int i3, String str, boolean z) {
            this.f17022a = i;
            this.f17023b = i2;
            this.f17024c = i3;
            this.f17025d = str;
            this.f17026e = z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC4477l extends RecyclerView.AbstractC0679h<C4478m> {

        /* renamed from: a */
        protected List<Integer> f17027a = new ArrayList();

        /* renamed from: b */
        protected List<C4476k> f17028b = new ArrayList();

        /* renamed from: c */
        protected AbstractC2445j.C2446a f17029c = null;

        public AbstractC4477l() {
            StyledPlayerControlView.this = r1;
        }

        /* renamed from: c */
        public /* synthetic */ void m12352d(C4476k c4476k, View view) {
            if (this.f17029c == null || StyledPlayerControlView.this.f17004z0 == null) {
                return;
            }
            C2429f.C2435e m18728G = StyledPlayerControlView.this.f17004z0.m18742s().m18728G();
            for (int i = 0; i < this.f17027a.size(); i++) {
                int intValue = this.f17027a.get(i).intValue();
                m18728G = intValue == c4476k.f17022a ? m18728G.m18712j(intValue, ((AbstractC2445j.C2446a) C2469f.m18567e(this.f17029c)).m18679e(intValue), new C2429f.C2436f(c4476k.f17023b, c4476k.f17024c)).m18713i(intValue, false) : m18728G.m18717e(intValue).m18713i(intValue, true);
            }
            ((C2429f) C2469f.m18567e(StyledPlayerControlView.this.f17004z0)).m18751K(m18728G);
            mo12348h(c4476k.f17025d);
            StyledPlayerControlView.this.f16992t0.dismiss();
        }

        /* renamed from: a */
        public void m12355a() {
            this.f17028b = Collections.emptyList();
            this.f17029c = null;
        }

        /* renamed from: b */
        public abstract void mo12354b(List<Integer> list, List<C4476k> list2, AbstractC2445j.C2446a c2446a);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: e */
        public void onBindViewHolder(C4478m c4478m, int i) {
            if (StyledPlayerControlView.this.f17004z0 == null || this.f17029c == null) {
                return;
            }
            if (i == 0) {
                mo12350f(c4478m);
                return;
            }
            boolean z = true;
            final C4476k c4476k = this.f17028b.get(i - 1);
            int i2 = 0;
            if (!((C2429f) C2469f.m18567e(StyledPlayerControlView.this.f17004z0)).m18742s().m18724K(c4476k.f17022a, this.f17029c.m18679e(c4476k.f17022a)) || !c4476k.f17026e) {
                z = false;
            }
            c4478m.f17031a.setText(c4476k.f17025d);
            View view = c4478m.f17032b;
            if (!z) {
                i2 = 4;
            }
            view.setVisibility(i2);
            c4478m.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.k
                {
                    StyledPlayerControlView.AbstractC4477l.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.AbstractC4477l.this.m12352d(c4476k, view2);
                }
            });
        }

        /* renamed from: f */
        public abstract void mo12350f(C4478m c4478m);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: g */
        public C4478m mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4478m(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(C4509l0.f17195h, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            if (this.f17028b.isEmpty()) {
                return 0;
            }
            return this.f17028b.size() + 1;
        }

        /* renamed from: h */
        public abstract void mo12348h(String str);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$m */
    /* loaded from: classes.dex */
    public static class C4478m extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        public final TextView f17031a;

        /* renamed from: b */
        public final View f17032b;

        public C4478m(View view) {
            super(view);
            this.f17031a = (TextView) view.findViewById(C4505j0.f17154Q);
            this.f17032b = view.findViewById(C4505j0.f17163g);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$n */
    /* loaded from: classes.dex */
    public interface AbstractC4479n {
        /* renamed from: a */
        void mo12304a(int i);
    }

    static {
        C2539t0.m18061a("goog.exo.ui");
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
        View$OnClickListenerC4468c view$OnClickListenerC4468c;
        boolean z9;
        boolean z10;
        int i2 = C4509l0.f17191d;
        this.f16976l0 = 5000L;
        this.f16978m0 = 15000L;
        this.f16960d0 = 5000;
        this.f16964f0 = 0;
        this.f16962e0 = 200;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4517p0.f17259Y, 0, 0);
            try {
                this.f16976l0 = obtainStyledAttributes.getInt(C4517p0.f17268d0, (int) this.f16976l0);
                this.f16978m0 = obtainStyledAttributes.getInt(C4517p0.f17264b0, (int) this.f16978m0);
                i2 = obtainStyledAttributes.getResourceId(C4517p0.f17262a0, i2);
                this.f16960d0 = obtainStyledAttributes.getInt(C4517p0.f17282k0, this.f16960d0);
                this.f16964f0 = m12434V(obtainStyledAttributes, this.f16964f0);
                boolean z11 = obtainStyledAttributes.getBoolean(C4517p0.f17276h0, true);
                boolean z12 = obtainStyledAttributes.getBoolean(C4517p0.f17270e0, true);
                boolean z13 = obtainStyledAttributes.getBoolean(C4517p0.f17274g0, true);
                boolean z14 = obtainStyledAttributes.getBoolean(C4517p0.f17272f0, true);
                boolean z15 = obtainStyledAttributes.getBoolean(C4517p0.f17278i0, false);
                boolean z16 = obtainStyledAttributes.getBoolean(C4517p0.f17280j0, false);
                boolean z17 = obtainStyledAttributes.getBoolean(C4517p0.f17284l0, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C4517p0.f17286m0, this.f16962e0));
                boolean z18 = obtainStyledAttributes.getBoolean(C4517p0.f17260Z, true);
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
        View$OnClickListenerC4468c view$OnClickListenerC4468c2 = new View$OnClickListenerC4468c();
        this.f16953a = view$OnClickListenerC4468c2;
        this.f16955b = new CopyOnWriteArrayList<>();
        this.f16987r = new AbstractC2563y1.C2565b();
        this.f16989s = new AbstractC2563y1.C2566c();
        StringBuilder sb = new StringBuilder();
        this.f16983p = sb;
        this.f16985q = new Formatter(sb, Locale.getDefault());
        this.f16966g0 = new long[0];
        this.f16968h0 = new boolean[0];
        this.f16970i0 = new long[0];
        this.f16972j0 = new boolean[0];
        boolean z19 = z3;
        this.f16947R = new C2132k0(this.f16978m0, this.f16976l0);
        this.f16991t = new Runnable() { // from class: com.google.android.exoplayer2.ui.m
            {
                StyledPlayerControlView.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StyledPlayerControlView.this.m12379y0();
            }
        };
        this.f16977m = (TextView) findViewById(C4505j0.f17168l);
        this.f16979n = (TextView) findViewById(C4505j0.f17141D);
        ImageView imageView = (ImageView) findViewById(C4505j0.f17152O);
        this.f16932D0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(view$OnClickListenerC4468c2);
        }
        ImageView imageView2 = (ImageView) findViewById(C4505j0.f17174r);
        this.f16933E0 = imageView2;
        m12430Z(imageView2, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m12414h0(view);
            }
        });
        ImageView imageView3 = (ImageView) findViewById(C4505j0.f17178v);
        this.f16934F0 = imageView3;
        m12430Z(imageView3, new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.l
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView.this.m12414h0(view);
            }
        });
        View findViewById = findViewById(C4505j0.f17148K);
        this.f16936G0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(view$OnClickListenerC4468c2);
        }
        int i3 = C4505j0.f17143F;
        AbstractC4552u0 abstractC4552u0 = (AbstractC4552u0) findViewById(i3);
        View findViewById2 = findViewById(C4505j0.f17144G);
        if (abstractC4552u0 != null) {
            this.f16981o = abstractC4552u0;
            view$OnClickListenerC4468c = view$OnClickListenerC4468c2;
            z9 = z;
            z10 = z2;
        } else if (findViewById2 != null) {
            view$OnClickListenerC4468c = view$OnClickListenerC4468c2;
            z9 = z;
            z10 = z2;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, C4515o0.f17231a);
            defaultTimeBar.setId(i3);
            defaultTimeBar.setLayoutParams(findViewById2.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById2.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById2);
            viewGroup.removeView(findViewById2);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f16981o = defaultTimeBar;
        } else {
            view$OnClickListenerC4468c = view$OnClickListenerC4468c2;
            z9 = z;
            z10 = z2;
            this.f16981o = null;
        }
        AbstractC4552u0 abstractC4552u02 = this.f16981o;
        View$OnClickListenerC4468c view$OnClickListenerC4468c3 = view$OnClickListenerC4468c;
        if (abstractC4552u02 != null) {
            abstractC4552u02.mo12164b(view$OnClickListenerC4468c3);
        }
        View findViewById3 = findViewById(C4505j0.f17140C);
        this.f16961e = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(view$OnClickListenerC4468c3);
        }
        View findViewById4 = findViewById(C4505j0.f17142E);
        this.f16957c = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(view$OnClickListenerC4468c3);
        }
        View findViewById5 = findViewById(C4505j0.f17179w);
        this.f16959d = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(view$OnClickListenerC4468c3);
        }
        Typeface m25627b = C0477f.m25627b(context, C4503i0.f17136a);
        View findViewById6 = findViewById(C4505j0.f17146I);
        TextView textView = findViewById6 == null ? (TextView) findViewById(C4505j0.f17147J) : null;
        this.f16969i = textView;
        if (textView != null) {
            textView.setTypeface(m25627b);
        }
        findViewById6 = findViewById6 == null ? textView : findViewById6;
        this.f16965g = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(view$OnClickListenerC4468c3);
        }
        View findViewById7 = findViewById(C4505j0.f17172p);
        TextView textView2 = findViewById7 == null ? (TextView) findViewById(C4505j0.f17173q) : null;
        this.f16967h = textView2;
        if (textView2 != null) {
            textView2.setTypeface(m25627b);
        }
        findViewById7 = findViewById7 == null ? textView2 : findViewById7;
        this.f16963f = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(view$OnClickListenerC4468c3);
        }
        ImageView imageView4 = (ImageView) findViewById(C4505j0.f17145H);
        this.f16971j = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(view$OnClickListenerC4468c3);
        }
        ImageView imageView5 = (ImageView) findViewById(C4505j0.f17149L);
        this.f16973k = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(view$OnClickListenerC4468c3);
        }
        Resources resources = context.getResources();
        this.f16982o0 = resources;
        this.f16929C = resources.getInteger(C4507k0.f17186b) / 100.0f;
        this.f16931D = this.f16982o0.getInteger(C4507k0.f17185a) / 100.0f;
        View findViewById8 = findViewById(C4505j0.f17156S);
        this.f16975l = findViewById8;
        if (findViewById8 != null) {
            m12392s0(false, findViewById8);
        }
        C4525r0 c4525r0 = new C4525r0(this);
        this.f16980n0 = c4525r0;
        c4525r0.m12239V(z9);
        this.f16988r0 = new C4472g(new String[]{this.f16982o0.getString(C4513n0.f17211h), this.f16982o0.getString(C4513n0.f17228y)}, new Drawable[]{this.f16982o0.getDrawable(C4501h0.f17132q), this.f16982o0.getDrawable(C4501h0.f17122g)});
        this.f16994u0 = this.f16982o0.getStringArray(C4495e0.f17106a);
        this.f16996v0 = this.f16982o0.getIntArray(C4495e0.f17107b);
        this.f17002y0 = this.f16982o0.getDimensionPixelSize(C4499g0.f17111a);
        this.f16990s0 = new C4474i();
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(C4509l0.f17193f, (ViewGroup) null);
        this.f16986q0 = recyclerView;
        recyclerView.setAdapter(this.f16988r0);
        this.f16986q0.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16992t0 = new PopupWindow((View) this.f16986q0, -2, -2, true);
        if (C2500p0.f10500a < 23) {
            this.f16992t0.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.f16992t0.setOnDismissListener(this.f16953a);
        this.f17000x0 = true;
        this.f16930C0 = new C4491c0(getResources());
        this.f16938I = this.f16982o0.getDrawable(C4501h0.f17134s);
        this.f16939J = this.f16982o0.getDrawable(C4501h0.f17133r);
        this.f16940K = this.f16982o0.getString(C4513n0.f17205b);
        this.f16941L = this.f16982o0.getString(C4513n0.f17204a);
        this.f16926A0 = new C4475j();
        this.f16928B0 = new C4467b();
        this.f16942M = this.f16982o0.getDrawable(C4501h0.f17124i);
        this.f16943N = this.f16982o0.getDrawable(C4501h0.f17123h);
        this.f16993u = this.f16982o0.getDrawable(C4501h0.f17128m);
        this.f16995v = this.f16982o0.getDrawable(C4501h0.f17129n);
        this.f16997w = this.f16982o0.getDrawable(C4501h0.f17127l);
        this.f16925A = this.f16982o0.getDrawable(C4501h0.f17131p);
        this.f16927B = this.f16982o0.getDrawable(C4501h0.f17130o);
        this.f16944O = this.f16982o0.getString(C4513n0.f17207d);
        this.f16945P = this.f16982o0.getString(C4513n0.f17206c);
        this.f16999x = this.f16982o0.getString(C4513n0.f17213j);
        this.f17001y = this.f16982o0.getString(C4513n0.f17214k);
        this.f17003z = this.f16982o0.getString(C4513n0.f17212i);
        this.f16935G = this.f16982o0.getString(C4513n0.f17217n);
        this.f16937H = this.f16982o0.getString(C4513n0.f17216m);
        this.f16980n0.m12238W((ViewGroup) findViewById(C4505j0.f17160d), true);
        this.f16980n0.m12238W(this.f16963f, z4);
        this.f16980n0.m12238W(this.f16965g, z19);
        this.f16980n0.m12238W(this.f16957c, z5);
        this.f16980n0.m12238W(this.f16959d, z6);
        this.f16980n0.m12238W(this.f16973k, z7);
        this.f16980n0.m12238W(this.f16932D0, z8);
        this.f16980n0.m12238W(this.f16975l, z10);
        this.f16980n0.m12238W(this.f16971j, this.f16964f0 != 0);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.n
            {
                StyledPlayerControlView.this = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                StyledPlayerControlView.this.m12412i0(view, i4, i5, i6, i7, i8, i9, i10, i11);
            }
        });
    }

    /* renamed from: A0 */
    private void m12460A0() {
        AbstractC2089j0 abstractC2089j0 = this.f16947R;
        if (abstractC2089j0 instanceof C2132k0) {
            this.f16976l0 = ((C2132k0) abstractC2089j0).m19652n();
        }
        int i = (int) (this.f16976l0 / 1000);
        TextView textView = this.f16969i;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f16965g;
        if (view != null) {
            view.setContentDescription(this.f16982o0.getQuantityString(C4511m0.f17198b, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: B0 */
    public void m12458B0() {
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        if (abstractC2225m1 == null) {
            return;
        }
        int round = Math.round(abstractC2225m1.mo17930c().f9065b * 100.0f);
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f16996v0;
            if (i2 >= iArr.length) {
                this.f16998w0 = i3;
                this.f16988r0.m12365c(0, this.f16994u0[i3]);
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
    private void m12456C0() {
        this.f16986q0.measure(0, 0);
        this.f16992t0.setWidth(Math.min(this.f16986q0.getMeasuredWidth(), getWidth() - (this.f17002y0 * 2)));
        this.f16992t0.setHeight(Math.min(getHeight() - (this.f17002y0 * 2), this.f16986q0.getMeasuredHeight()));
    }

    /* renamed from: D0 */
    public void m12454D0() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m12424c0() || !this.f16952W || (imageView = this.f16973k) == null) {
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        if (!this.f16980n0.m12219m(imageView)) {
            m12392s0(false, this.f16973k);
            return;
        }
        if (abstractC2225m1 == null) {
            m12392s0(false, this.f16973k);
            this.f16973k.setImageDrawable(this.f16927B);
            imageView2 = this.f16973k;
        } else {
            m12392s0(true, this.f16973k);
            this.f16973k.setImageDrawable(abstractC2225m1.mo17948T() ? this.f16925A : this.f16927B);
            imageView2 = this.f16973k;
            if (abstractC2225m1.mo17948T()) {
                str = this.f16935G;
                imageView2.setContentDescription(str);
            }
        }
        str = this.f16937H;
        imageView2.setContentDescription(str);
    }

    /* renamed from: E0 */
    public void m12452E0() {
        int i;
        AbstractC2563y1.C2566c c2566c;
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        if (abstractC2225m1 == null) {
            return;
        }
        boolean z = true;
        this.f16956b0 = this.f16954a0 && m12441O(abstractC2225m1.mo17952R(), this.f16989s);
        long j = 0;
        this.f16974k0 = 0L;
        AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
        if (!mo17952R.m17829q()) {
            int mo17889y = abstractC2225m1.mo17889y();
            boolean z2 = this.f16956b0;
            int i2 = z2 ? 0 : mo17889y;
            int mo13131p = z2 ? mo17952R.mo13131p() - 1 : mo17889y;
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > mo13131p) {
                    break;
                }
                if (i2 == mo17889y) {
                    this.f16974k0 = C1880i0.m20605d(j2);
                }
                mo17952R.m17830n(i2, this.f16989s);
                AbstractC2563y1.C2566c c2566c2 = this.f16989s;
                if (c2566c2.f10855r == -9223372036854775807L) {
                    C2469f.m18566f(this.f16956b0 ^ z);
                    break;
                }
                int i3 = c2566c2.f10852o;
                while (true) {
                    c2566c = this.f16989s;
                    if (i3 <= c2566c.f10853p) {
                        mo17952R.m17835f(i3, this.f16987r);
                        int m17825c = this.f16987r.m17825c();
                        for (int i4 = 0; i4 < m17825c; i4++) {
                            long m17822f = this.f16987r.m17822f(i4);
                            if (m17822f == Long.MIN_VALUE) {
                                long j3 = this.f16987r.f10835d;
                                if (j3 != -9223372036854775807L) {
                                    m17822f = j3;
                                }
                            }
                            long m17815m = m17822f + this.f16987r.m17815m();
                            if (m17815m >= 0) {
                                long[] jArr = this.f16966g0;
                                if (i == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f16966g0 = Arrays.copyOf(jArr, length);
                                    this.f16968h0 = Arrays.copyOf(this.f16968h0, length);
                                }
                                this.f16966g0[i] = C1880i0.m20605d(j2 + m17815m);
                                this.f16968h0[i] = this.f16987r.m17814n(i4);
                                i++;
                            }
                        }
                        i3++;
                    }
                }
                j2 += c2566c.f10855r;
                i2++;
                z = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long m20605d = C1880i0.m20605d(j);
        TextView textView = this.f16977m;
        if (textView != null) {
            textView.setText(C2500p0.m18403d0(this.f16983p, this.f16985q, m20605d));
        }
        AbstractC4552u0 abstractC4552u0 = this.f16981o;
        if (abstractC4552u0 != null) {
            abstractC4552u0.setDuration(m20605d);
            int length2 = this.f16970i0.length;
            int i5 = i + length2;
            long[] jArr2 = this.f16966g0;
            if (i5 > jArr2.length) {
                this.f16966g0 = Arrays.copyOf(jArr2, i5);
                this.f16968h0 = Arrays.copyOf(this.f16968h0, i5);
            }
            System.arraycopy(this.f16970i0, 0, this.f16966g0, i, length2);
            System.arraycopy(this.f16972j0, 0, this.f16968h0, i, length2);
            this.f16981o.mo12165a(this.f16966g0, this.f16968h0, i5);
        }
        m12379y0();
    }

    /* renamed from: F0 */
    public void m12450F0() {
        m12431Y();
        m12392s0(this.f16926A0.getItemCount() > 0, this.f16932D0);
    }

    /* renamed from: O */
    private static boolean m12441O(AbstractC2563y1 abstractC2563y1, AbstractC2563y1.C2566c c2566c) {
        if (abstractC2563y1.mo13131p() > 100) {
            return false;
        }
        int mo13131p = abstractC2563y1.mo13131p();
        for (int i = 0; i < mo13131p; i++) {
            if (abstractC2563y1.m17830n(i, c2566c).f10855r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Q */
    private void m12439Q(AbstractC2225m1 abstractC2225m1) {
        this.f16947R.mo19654l(abstractC2225m1, false);
    }

    /* renamed from: R */
    private void m12438R(AbstractC2225m1 abstractC2225m1) {
        int mo17973G = abstractC2225m1.mo17973G();
        if (mo17973G == 1) {
            AbstractC2133k1 abstractC2133k1 = this.f16949T;
            if (abstractC2133k1 != null) {
                abstractC2133k1.m19648a();
            } else {
                this.f16947R.mo19658h(abstractC2225m1);
            }
        } else if (mo17973G == 4) {
            m12402n0(abstractC2225m1, abstractC2225m1.mo17889y(), -9223372036854775807L);
        }
        this.f16947R.mo19654l(abstractC2225m1, true);
    }

    /* renamed from: S */
    public void m12437S(AbstractC2225m1 abstractC2225m1) {
        int mo17973G = abstractC2225m1.mo17973G();
        if (mo17973G == 1 || mo17973G == 4 || !abstractC2225m1.mo17918j()) {
            m12438R(abstractC2225m1);
        } else {
            m12439Q(abstractC2225m1);
        }
    }

    /* renamed from: T */
    public void m12436T(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        this.f16986q0.setAdapter(abstractC0679h);
        m12456C0();
        this.f17000x0 = false;
        this.f16992t0.dismiss();
        this.f17000x0 = true;
        this.f16992t0.showAsDropDown(this, (getWidth() - this.f16992t0.getWidth()) - this.f17002y0, (-this.f16992t0.getHeight()) - this.f17002y0);
    }

    /* renamed from: U */
    private void m12435U(AbstractC2445j.C2446a c2446a, int i, List<C4476k> list) {
        C2289s0 m18679e = c2446a.m18679e(i);
        AbstractC2447k m18671a = ((AbstractC2225m1) C2469f.m18567e(this.f16946Q)).mo17942W().m18671a(i);
        for (int i2 = 0; i2 < m18679e.f9668b; i2++) {
            C2286r0 m19265n = m18679e.m19265n(i2);
            for (int i3 = 0; i3 < m19265n.f9656a; i3++) {
                C2545v0 m19271n = m19265n.m19271n(i3);
                if (c2446a.m18678f(i, i2, i3) == 4) {
                    list.add(new C4476k(i, i2, i3, this.f16930C0.mo12160a(m19271n), (m18671a == null || m18671a.mo18673k(m19271n) == -1) ? false : true));
                }
            }
        }
    }

    /* renamed from: V */
    private static int m12434V(TypedArray typedArray, int i) {
        return typedArray.getInt(C4517p0.f17266c0, i);
    }

    /* renamed from: Y */
    private void m12431Y() {
        C2429f c2429f;
        AbstractC2445j.C2446a m18687g;
        this.f16926A0.m12355a();
        this.f16928B0.m12355a();
        if (this.f16946Q == null || (c2429f = this.f17004z0) == null || (m18687g = c2429f.m18687g()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < m18687g.m18681c(); i++) {
            if (m18687g.m18680d(i) == 3 && this.f16980n0.m12219m(this.f16932D0)) {
                m12435U(m18687g, i, arrayList);
                arrayList3.add(Integer.valueOf(i));
            } else if (m18687g.m18680d(i) == 1) {
                m12435U(m18687g, i, arrayList2);
                arrayList4.add(Integer.valueOf(i));
            }
        }
        this.f16926A0.mo12354b(arrayList3, arrayList, m18687g);
        this.f16928B0.mo12354b(arrayList4, arrayList2, m18687g);
    }

    /* renamed from: Z */
    private static void m12430Z(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: b0 */
    private static boolean m12426b0(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    /* renamed from: h0 */
    public void m12414h0(View view) {
        if (this.f16950U == null) {
            return;
        }
        boolean z = !this.f16951V;
        this.f16951V = z;
        m12387u0(this.f16933E0, z);
        m12387u0(this.f16934F0, this.f16951V);
        AbstractC4469d abstractC4469d = this.f16950U;
        if (abstractC4469d == null) {
            return;
        }
        abstractC4469d.m12374a(this.f16951V);
    }

    /* renamed from: i0 */
    public void m12412i0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && this.f16992t0.isShowing()) {
            m12456C0();
            this.f16992t0.update(view, (getWidth() - this.f16992t0.getWidth()) - this.f17002y0, (-this.f16992t0.getHeight()) - this.f17002y0, -1, -1);
        }
    }

    /* renamed from: j0 */
    public void m12410j0(int i) {
        RecyclerView.AbstractC0679h<?> abstractC0679h;
        if (i == 0) {
            this.f16990s0.m12360a(this.f16994u0, this.f16998w0);
            this.f16984p0 = 0;
            abstractC0679h = this.f16990s0;
        } else if (i != 1) {
            this.f16992t0.dismiss();
            return;
        } else {
            this.f16984p0 = 1;
            abstractC0679h = this.f16928B0;
        }
        m12436T(abstractC0679h);
    }

    /* renamed from: k0 */
    public void m12408k0(int i) {
        if (this.f16984p0 == 0 && i != this.f16998w0) {
            setPlaybackSpeed(this.f16996v0[i] / 100.0f);
        }
        this.f16992t0.dismiss();
    }

    /* renamed from: n0 */
    private boolean m12402n0(AbstractC2225m1 abstractC2225m1, int i, long j) {
        return this.f16947R.mo19660f(abstractC2225m1, i, j);
    }

    /* renamed from: o0 */
    public void m12400o0(AbstractC2225m1 abstractC2225m1, long j) {
        int mo17889y;
        AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
        if (this.f16956b0 && !mo17952R.m17829q()) {
            int mo13131p = mo17952R.mo13131p();
            mo17889y = 0;
            while (true) {
                long m17808d = mo17952R.m17830n(mo17889y, this.f16989s).m17808d();
                if (j < m17808d) {
                    break;
                } else if (mo17889y == mo13131p - 1) {
                    j = m17808d;
                    break;
                } else {
                    j -= m17808d;
                    mo17889y++;
                }
            }
        } else {
            mo17889y = abstractC2225m1.mo17889y();
        }
        if (!m12402n0(abstractC2225m1, mo17889y, j)) {
            m12379y0();
        }
    }

    /* renamed from: p0 */
    private boolean m12398p0() {
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        return (abstractC2225m1 == null || abstractC2225m1.mo17973G() == 4 || this.f16946Q.mo17973G() == 1 || !this.f16946Q.mo17918j()) ? false : true;
    }

    /* renamed from: s0 */
    private void m12392s0(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.f16929C : this.f16931D);
    }

    private void setPlaybackSpeed(float f) {
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        if (abstractC2225m1 == null) {
            return;
        }
        this.f16947R.mo19665a(abstractC2225m1, abstractC2225m1.mo17930c().m19886b(f));
    }

    /* renamed from: t0 */
    private void m12389t0() {
        AbstractC2089j0 abstractC2089j0 = this.f16947R;
        if (abstractC2089j0 instanceof C2132k0) {
            this.f16978m0 = ((C2132k0) abstractC2089j0).m19653m();
        }
        int i = (int) (this.f16978m0 / 1000);
        TextView textView = this.f16967h;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        View view = this.f16963f;
        if (view != null) {
            view.setContentDescription(this.f16982o0.getQuantityString(C4511m0.f17197a, i, Integer.valueOf(i)));
        }
    }

    /* renamed from: u0 */
    private void m12387u0(ImageView imageView, boolean z) {
        String str;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.f16942M);
            str = this.f16944O;
        } else {
            imageView.setImageDrawable(this.f16943N);
            str = this.f16945P;
        }
        imageView.setContentDescription(str);
    }

    /* renamed from: v0 */
    private static void m12385v0(View view, boolean z) {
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
    public void m12383w0() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AbstractC4552u0 abstractC4552u0;
        if (!m12424c0() || !this.f16952W) {
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        boolean z5 = false;
        if (abstractC2225m1 != null) {
            AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
            if (!mo17952R.m17829q() && !abstractC2225m1.mo17926f()) {
                mo17952R.m17830n(abstractC2225m1.mo17889y(), this.f16989s);
                AbstractC2563y1.C2566c c2566c = this.f16989s;
                z3 = c2566c.f10847j;
                z2 = z3 || !c2566c.m17806f() || abstractC2225m1.hasPrevious();
                boolean z6 = z3 && this.f16947R.mo19662d();
                z4 = z3 && this.f16947R.mo19655k();
                if ((this.f16989s.m17806f() && this.f16989s.f10848k) || abstractC2225m1.hasNext()) {
                    z5 = true;
                }
                z = z5;
                z5 = z6;
                if (z5) {
                    m12460A0();
                }
                if (z4) {
                    m12389t0();
                }
                m12392s0(z2, this.f16957c);
                m12392s0(z5, this.f16965g);
                m12392s0(z4, this.f16963f);
                m12392s0(z, this.f16959d);
                abstractC4552u0 = this.f16981o;
                if (abstractC4552u0 != null) {
                    return;
                }
                abstractC4552u0.setEnabled(z3);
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
        m12392s0(z2, this.f16957c);
        m12392s0(z5, this.f16965g);
        m12392s0(z4, this.f16963f);
        m12392s0(z, this.f16959d);
        abstractC4552u0 = this.f16981o;
        if (abstractC4552u0 != null) {
        }
    }

    /* renamed from: x0 */
    public void m12381x0() {
        View view;
        Resources resources;
        int i;
        if (!m12424c0() || !this.f16952W || this.f16961e == null) {
            return;
        }
        if (m12398p0()) {
            ((ImageView) this.f16961e).setImageDrawable(this.f16982o0.getDrawable(C4501h0.f17125j));
            view = this.f16961e;
            resources = this.f16982o0;
            i = C4513n0.f17209f;
        } else {
            ((ImageView) this.f16961e).setImageDrawable(this.f16982o0.getDrawable(C4501h0.f17126k));
            view = this.f16961e;
            resources = this.f16982o0;
            i = C4513n0.f17210g;
        }
        view.setContentDescription(resources.getString(i));
    }

    /* renamed from: y0 */
    public void m12379y0() {
        long j;
        if (!m12424c0() || !this.f16952W) {
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        long j2 = 0;
        if (abstractC2225m1 != null) {
            j2 = this.f16974k0 + abstractC2225m1.mo17978D();
            j = this.f16974k0 + abstractC2225m1.mo17946U();
        } else {
            j = 0;
        }
        TextView textView = this.f16979n;
        if (textView != null && !this.f16958c0) {
            textView.setText(C2500p0.m18403d0(this.f16983p, this.f16985q, j2));
        }
        AbstractC4552u0 abstractC4552u0 = this.f16981o;
        if (abstractC4552u0 != null) {
            abstractC4552u0.setPosition(j2);
            this.f16981o.setBufferedPosition(j);
        }
        AbstractC4470e abstractC4470e = this.f16948S;
        if (abstractC4470e != null) {
            abstractC4470e.m12373a(j2, j);
        }
        removeCallbacks(this.f16991t);
        int mo17973G = abstractC2225m1 == null ? 1 : abstractC2225m1.mo17973G();
        long j3 = 1000;
        if (abstractC2225m1 == null || !abstractC2225m1.isPlaying()) {
            if (mo17973G == 4 || mo17973G == 1) {
                return;
            }
            postDelayed(this.f16991t, 1000L);
            return;
        }
        AbstractC4552u0 abstractC4552u02 = this.f16981o;
        long min = Math.min(abstractC4552u02 != null ? abstractC4552u02.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
        float f = abstractC2225m1.mo17930c().f9065b;
        if (f > 0.0f) {
            j3 = ((float) min) / f;
        }
        postDelayed(this.f16991t, C2500p0.m18376r(j3, this.f16962e0, 1000L));
    }

    /* renamed from: z0 */
    public void m12377z0() {
        ImageView imageView;
        ImageView imageView2;
        String str;
        if (!m12424c0() || !this.f16952W || (imageView = this.f16971j) == null) {
            return;
        }
        if (this.f16964f0 == 0) {
            m12392s0(false, imageView);
            return;
        }
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        if (abstractC2225m1 == null) {
            m12392s0(false, imageView);
            this.f16971j.setImageDrawable(this.f16993u);
            this.f16971j.setContentDescription(this.f16999x);
            return;
        }
        m12392s0(true, imageView);
        int mo17954Q = abstractC2225m1.mo17954Q();
        if (mo17954Q == 0) {
            this.f16971j.setImageDrawable(this.f16993u);
            imageView2 = this.f16971j;
            str = this.f16999x;
        } else if (mo17954Q == 1) {
            this.f16971j.setImageDrawable(this.f16995v);
            imageView2 = this.f16971j;
            str = this.f17001y;
        } else if (mo17954Q != 2) {
            return;
        } else {
            this.f16971j.setImageDrawable(this.f16997w);
            imageView2 = this.f16971j;
            str = this.f17003z;
        }
        imageView2.setContentDescription(str);
    }

    /* renamed from: N */
    public void m12442N(AbstractC4479n abstractC4479n) {
        C2469f.m18567e(abstractC4479n);
        this.f16955b.add(abstractC4479n);
    }

    /* renamed from: P */
    public boolean m12440P(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        if (abstractC2225m1 == null || !m12426b0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (abstractC2225m1.mo17973G() == 4) {
                return true;
            }
            this.f16947R.mo19663c(abstractC2225m1);
            return true;
        } else if (keyCode == 89) {
            this.f16947R.mo19661e(abstractC2225m1);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m12437S(abstractC2225m1);
                return true;
            } else if (keyCode == 87) {
                this.f16947R.mo19656j(abstractC2225m1);
                return true;
            } else if (keyCode == 88) {
                this.f16947R.mo19657i(abstractC2225m1);
                return true;
            } else if (keyCode == 126) {
                m12438R(abstractC2225m1);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m12439Q(abstractC2225m1);
                return true;
            }
        }
    }

    /* renamed from: W */
    public void m12433W() {
        this.f16980n0.m12217o();
    }

    /* renamed from: X */
    public void m12432X() {
        this.f16980n0.m12214r();
    }

    /* renamed from: a0 */
    public boolean m12428a0() {
        return this.f16980n0.m12211u();
    }

    /* renamed from: c0 */
    public boolean m12424c0() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m12440P(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: g0 */
    public void m12416g0() {
        Iterator<AbstractC4479n> it = this.f16955b.iterator();
        while (it.hasNext()) {
            it.next().mo12304a(getVisibility());
        }
    }

    public AbstractC2225m1 getPlayer() {
        return this.f16946Q;
    }

    public int getRepeatToggleModes() {
        return this.f16964f0;
    }

    public boolean getShowShuffleButton() {
        return this.f16980n0.m12219m(this.f16973k);
    }

    public boolean getShowSubtitleButton() {
        return this.f16980n0.m12219m(this.f16932D0);
    }

    public int getShowTimeoutMs() {
        return this.f16960d0;
    }

    public boolean getShowVrButton() {
        return this.f16980n0.m12219m(this.f16975l);
    }

    /* renamed from: l0 */
    public void m12406l0(AbstractC4479n abstractC4479n) {
        this.f16955b.remove(abstractC4479n);
    }

    /* renamed from: m0 */
    public void m12404m0() {
        View view = this.f16961e;
        if (view != null) {
            view.requestFocus();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16980n0.m12247N();
        this.f16952W = true;
        if (m12428a0()) {
            this.f16980n0.m12240U();
        }
        m12394r0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16980n0.m12246O();
        this.f16952W = false;
        removeCallbacks(this.f16991t);
        this.f16980n0.m12241T();
    }

    /* renamed from: q0 */
    public void m12396q0() {
        this.f16980n0.m12235Z();
    }

    /* renamed from: r0 */
    public void m12394r0() {
        m12381x0();
        m12383w0();
        m12377z0();
        m12454D0();
        m12450F0();
        m12452E0();
    }

    public void setAnimationEnabled(boolean z) {
        this.f16980n0.m12239V(z);
    }

    public void setControlDispatcher(AbstractC2089j0 abstractC2089j0) {
        if (this.f16947R != abstractC2089j0) {
            this.f16947R = abstractC2089j0;
            m12383w0();
        }
    }

    /* renamed from: setOnFullScreenModeChangedListener */
    public void m12391xe241d129(AbstractC4469d abstractC4469d) {
        this.f16950U = abstractC4469d;
        boolean z = true;
        m12385v0(this.f16933E0, abstractC4469d != null);
        ImageView imageView = this.f16934F0;
        if (abstractC4469d == null) {
            z = false;
        }
        m12385v0(imageView, z);
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2133k1 abstractC2133k1) {
        this.f16949T = abstractC2133k1;
    }

    public void setPlayer(AbstractC2225m1 abstractC2225m1) {
        C2429f c2429f;
        boolean z = true;
        C2469f.m18566f(Looper.myLooper() == Looper.getMainLooper());
        if (abstractC2225m1 != null && abstractC2225m1.mo17950S() != Looper.getMainLooper()) {
            z = false;
        }
        C2469f.m18571a(z);
        AbstractC2225m1 abstractC2225m12 = this.f16946Q;
        if (abstractC2225m12 == abstractC2225m1) {
            return;
        }
        if (abstractC2225m12 != null) {
            abstractC2225m12.mo17891x(this.f16953a);
        }
        this.f16946Q = abstractC2225m1;
        if (abstractC2225m1 != null) {
            abstractC2225m1.mo17899t(this.f16953a);
        }
        if (abstractC2225m1 instanceof AbstractC2520q0) {
            AbstractC2452n mo17910n = ((AbstractC2520q0) abstractC2225m1).mo17910n();
            if (mo17910n instanceof C2429f) {
                c2429f = (C2429f) mo17910n;
            }
            m12394r0();
            m12458B0();
        }
        c2429f = null;
        this.f17004z0 = c2429f;
        m12394r0();
        m12458B0();
    }

    public void setProgressUpdateListener(AbstractC4470e abstractC4470e) {
        this.f16948S = abstractC4470e;
    }

    public void setRepeatToggleModes(int i) {
        this.f16964f0 = i;
        AbstractC2225m1 abstractC2225m1 = this.f16946Q;
        boolean z = false;
        if (abstractC2225m1 != null) {
            int mo17954Q = abstractC2225m1.mo17954Q();
            if (i == 0 && mo17954Q != 0) {
                this.f16947R.mo19664b(this.f16946Q, 0);
            } else if (i == 1 && mo17954Q == 2) {
                this.f16947R.mo19664b(this.f16946Q, 1);
            } else if (i == 2 && mo17954Q == 1) {
                this.f16947R.mo19664b(this.f16946Q, 2);
            }
        }
        C4525r0 c4525r0 = this.f16980n0;
        ImageView imageView = this.f16971j;
        if (i != 0) {
            z = true;
        }
        c4525r0.m12238W(imageView, z);
        m12377z0();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f16980n0.m12238W(this.f16963f, z);
        m12383w0();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f16954a0 = z;
        m12452E0();
    }

    public void setShowNextButton(boolean z) {
        this.f16980n0.m12238W(this.f16959d, z);
        m12383w0();
    }

    public void setShowPreviousButton(boolean z) {
        this.f16980n0.m12238W(this.f16957c, z);
        m12383w0();
    }

    public void setShowRewindButton(boolean z) {
        this.f16980n0.m12238W(this.f16965g, z);
        m12383w0();
    }

    public void setShowShuffleButton(boolean z) {
        this.f16980n0.m12238W(this.f16973k, z);
        m12454D0();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f16980n0.m12238W(this.f16932D0, z);
    }

    public void setShowTimeoutMs(int i) {
        this.f16960d0 = i;
        if (m12428a0()) {
            this.f16980n0.m12240U();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f16980n0.m12238W(this.f16975l, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f16962e0 = C2500p0.m18378q(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f16975l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m12392s0(onClickListener != null, this.f16975l);
        }
    }
}
