package com.google.android.exoplayer2.p002ui;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import tencent.p210g0.C2073f;
import tencent.p650u6.DefaultTrackSelector;
import tencent.p650u6.MappingTrackSelector;
import tencent.p650u6.TrackSelection;
import tencent.p650u6.TrackSelector;
import tencent.p679v4.ControlDispatcher;
import tencent.p679v4.DefaultControlDispatcher;
import tencent.p679v4.ExoPlayer;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.Format;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.PlaybackPreparer;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p681v6.C5819i0;
import tencent.p681v6.DefaultTrackNameProvider;
import tencent.p681v6.StyledPlayerControlViewLayoutManager;
import tencent.p681v6.TimeBar;
import tencent.p681v6.TrackNameProvider;
import tencent.p774y6.C6958m0;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView */
/* loaded from: classes.dex */
public class StyledPlayerControlView extends FrameLayout {

    /* renamed from: N0 */
    public static final /* synthetic */ int f1711N0 = 0;

    /* renamed from: A */
    public final Drawable f1712A;

    /* renamed from: A0 */
    public PopupWindow f1713A0;

    /* renamed from: B */
    public final Drawable f1714B;

    /* renamed from: B0 */
    public boolean f1715B0;

    /* renamed from: C */
    public final float f1716C;

    /* renamed from: C0 */
    public int f1717C0;

    /* renamed from: D */
    public final float f1718D;

    /* renamed from: D0 */
    public DefaultTrackSelector f1719D0;

    /* renamed from: E0 */
    public AbstractC0323l f1720E0;

    /* renamed from: F0 */
    public AbstractC0323l f1721F0;

    /* renamed from: G0 */
    public TrackNameProvider f1722G0;

    /* renamed from: H0 */
    public ImageView f1723H0;

    /* renamed from: I0 */
    public ImageView f1724I0;

    /* renamed from: J0 */
    public ImageView f1725J0;

    /* renamed from: K0 */
    public View f1726K0;

    /* renamed from: L0 */
    public View f1727L0;

    /* renamed from: M0 */
    public View f1728M0;

    /* renamed from: O */
    public final String f1729O;

    /* renamed from: P */
    public final String f1730P;

    /* renamed from: Q */
    public final Drawable f1731Q;

    /* renamed from: R */
    public final Drawable f1732R;

    /* renamed from: S */
    public final String f1733S;

    /* renamed from: T */
    public final String f1734T;

    /* renamed from: U */
    public final Drawable f1735U;

    /* renamed from: V */
    public final Drawable f1736V;

    /* renamed from: W */
    public final String f1737W;

    /* renamed from: a */
    public final View$OnClickListenerC0314c f1738a;

    /* renamed from: a0 */
    public final String f1739a0;

    /* renamed from: b */
    public final CopyOnWriteArrayList<AbstractC0324m> f1740b;

    /* renamed from: b0 */
    public Player f1741b0;

    /* renamed from: c */
    public final View f1742c;

    /* renamed from: c0 */
    public ControlDispatcher f1743c0;

    /* renamed from: d */
    public final View f1744d;

    /* renamed from: d0 */
    public AbstractC0317f f1745d0;

    /* renamed from: e */
    public final View f1746e;

    /* renamed from: e0 */
    public PlaybackPreparer f1747e0;

    /* renamed from: f */
    public final View f1748f;

    /* renamed from: f0 */
    public AbstractC0315d f1749f0;

    /* renamed from: g */
    public final View f1750g;

    /* renamed from: g0 */
    public boolean f1751g0;

    /* renamed from: h */
    public final TextView f1752h;

    /* renamed from: h0 */
    public boolean f1753h0;

    /* renamed from: i */
    public final TextView f1754i;

    /* renamed from: i0 */
    public boolean f1755i0;

    /* renamed from: j */
    public final ImageView f1756j;

    /* renamed from: j0 */
    public boolean f1757j0;

    /* renamed from: k */
    public final ImageView f1758k;

    /* renamed from: k0 */
    public boolean f1759k0;

    /* renamed from: l */
    public final View f1760l;

    /* renamed from: l0 */
    public int f1761l0;

    /* renamed from: m */
    public final TextView f1762m;

    /* renamed from: m0 */
    public int f1763m0;

    /* renamed from: n */
    public final TextView f1764n;

    /* renamed from: n0 */
    public int f1765n0;

    /* renamed from: o */
    public final TimeBar f1766o;

    /* renamed from: o0 */
    public long[] f1767o0;

    /* renamed from: p */
    public final StringBuilder f1768p;

    /* renamed from: p0 */
    public boolean[] f1769p0;

    /* renamed from: q */
    public final Formatter f1770q;

    /* renamed from: q0 */
    public long[] f1771q0;

    /* renamed from: r */
    public final Timeline.C5790b f1772r;

    /* renamed from: r0 */
    public boolean[] f1773r0;

    /* renamed from: s */
    public final Timeline.C5791c f1774s;

    /* renamed from: s0 */
    public long f1775s0;

    /* renamed from: t */
    public final Runnable f1776t;

    /* renamed from: t0 */
    public long f1777t0;

    /* renamed from: u */
    public final Drawable f1778u;

    /* renamed from: u0 */
    public long f1779u0;

    /* renamed from: v */
    public final Drawable f1780v;

    /* renamed from: v0 */
    public StyledPlayerControlViewLayoutManager f1781v0;

    /* renamed from: w */
    public final Drawable f1782w;

    /* renamed from: w0 */
    public Resources f1783w0;

    /* renamed from: x */
    public final String f1784x;

    /* renamed from: x0 */
    public RecyclerView f1785x0;

    /* renamed from: y */
    public final String f1786y;

    /* renamed from: y0 */
    public C0319h f1787y0;

    /* renamed from: z */
    public final String f1788z;

    /* renamed from: z0 */
    public C0316e f1789z0;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$b */
    /* loaded from: classes.dex */
    public final class C0313b extends AbstractC0323l {
        public C0313b(C0312a aVar) {
            super();
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: a */
        public void mo11943a(List<Integer> list, List<C0322k> list2, MappingTrackSelector.C5578a aVar) {
            boolean z;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    z = false;
                    break;
                }
                int intValue = list.get(i2).intValue();
                TrackGroupArray r0Var = aVar.f21185d[intValue];
                DefaultTrackSelector fVar = StyledPlayerControlView.this.f1719D0;
                if (fVar != null && fVar.m3121e().m3112b(intValue, r0Var)) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (!list2.isEmpty()) {
                if (z) {
                    while (true) {
                        if (i >= list2.size()) {
                            break;
                        }
                        C0322k kVar = list2.get(i);
                        if (kVar.f1805e) {
                            StyledPlayerControlView.this.f1787y0.f1797b[1] = kVar.f1804d;
                            break;
                        }
                        i++;
                    }
                } else {
                    StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                    styledPlayerControlView.f1787y0.f1797b[1] = styledPlayerControlView.getResources().getString(R.string.exo_track_selection_auto);
                }
            } else {
                StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                styledPlayerControlView2.f1787y0.f1797b[1] = styledPlayerControlView2.getResources().getString(R.string.exo_track_selection_none);
            }
            this.f1806a = list;
            this.f1807b = list2;
            this.f1808c = aVar;
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: c */
        public void mo11941c(C0320i iVar) {
            boolean z;
            iVar.f1799a.setText(R.string.exo_track_selection_auto);
            DefaultTrackSelector fVar = StyledPlayerControlView.this.f1719D0;
            Objects.requireNonNull(fVar);
            DefaultTrackSelector.C5569d e = fVar.m3121e();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f1806a.size()) {
                    z = false;
                    break;
                }
                int intValue = this.f1806a.get(i2).intValue();
                MappingTrackSelector.C5578a aVar = this.f1808c;
                Objects.requireNonNull(aVar);
                if (e.m3112b(intValue, aVar.f21185d[intValue])) {
                    z = true;
                    break;
                }
                i2++;
            }
            View view = iVar.f1800b;
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C0313b bVar = StyledPlayerControlView.C0313b.this;
                    DefaultTrackSelector fVar2 = StyledPlayerControlView.this.f1719D0;
                    if (fVar2 != null) {
                        DefaultTrackSelector.C5571e a = fVar2.m3121e().m3113a();
                        for (int i3 = 0; i3 < bVar.f1806a.size(); i3++) {
                            a.m3110c(bVar.f1806a.get(i3).intValue());
                        }
                        DefaultTrackSelector fVar3 = StyledPlayerControlView.this.f1719D0;
                        Objects.requireNonNull(fVar3);
                        fVar3.m3116j(a);
                    }
                    StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                    StyledPlayerControlView.C0319h hVar = styledPlayerControlView.f1787y0;
                    hVar.f1797b[1] = styledPlayerControlView.getResources().getString(R.string.exo_track_selection_auto);
                    StyledPlayerControlView.this.f1713A0.dismiss();
                }
            });
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: d */
        public void mo11940d(String str) {
            StyledPlayerControlView.this.f1787y0.f1797b[1] = str;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$c */
    /* loaded from: classes.dex */
    public final class View$OnClickListenerC0314c implements Player.AbstractC5751c, TimeBar.AbstractC5837a, View.OnClickListener, PopupWindow.OnDismissListener {
        public View$OnClickListenerC0314c(C0312a aVar) {
        }

        @Override // tencent.p681v6.TimeBar.AbstractC5837a
        /* renamed from: a */
        public void mo2392a(TimeBar m0Var, long j) {
            StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
            TextView textView = styledPlayerControlView.f1764n;
            if (textView != null) {
                textView.setText(C6958m0.m652A(styledPlayerControlView.f1768p, styledPlayerControlView.f1770q, j));
            }
        }

        @Override // tencent.p681v6.TimeBar.AbstractC5837a
        /* renamed from: b */
        public void mo2391b(TimeBar m0Var, long j) {
            StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
            styledPlayerControlView.f1759k0 = true;
            TextView textView = styledPlayerControlView.f1764n;
            if (textView != null) {
                textView.setText(C6958m0.m652A(styledPlayerControlView.f1768p, styledPlayerControlView.f1770q, j));
            }
            StyledPlayerControlView.this.f1781v0.m2401g();
        }

        @Override // tencent.p681v6.TimeBar.AbstractC5837a
        /* renamed from: c */
        public void mo2390c(TimeBar m0Var, long j, boolean z) {
            Player o1Var;
            StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
            int i = 0;
            styledPlayerControlView.f1759k0 = false;
            if (!z && (o1Var = styledPlayerControlView.f1741b0) != null) {
                Timeline J = o1Var.mo2637J();
                if (styledPlayerControlView.f1757j0 && !J.m2566q()) {
                    int p = J.mo191p();
                    while (true) {
                        long b = J.m2567n(i, styledPlayerControlView.f1774s).m2559b();
                        if (j < b) {
                            break;
                        } else if (i == p - 1) {
                            j = b;
                            break;
                        } else {
                            j -= b;
                            i++;
                        }
                    }
                } else {
                    i = o1Var.mo2632O();
                }
                Objects.requireNonNull((DefaultControlDispatcher) styledPlayerControlView.f1743c0);
                o1Var.mo2601l(i, j);
                styledPlayerControlView.m11951p();
            }
            StyledPlayerControlView.this.f1781v0.m2400h();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
            Player o1Var = styledPlayerControlView.f1741b0;
            if (o1Var != null) {
                styledPlayerControlView.f1781v0.m2400h();
                StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                if (styledPlayerControlView2.f1744d == view) {
                    ((DefaultControlDispatcher) styledPlayerControlView2.f1743c0).m2776b(o1Var);
                } else if (styledPlayerControlView2.f1742c == view) {
                    ((DefaultControlDispatcher) styledPlayerControlView2.f1743c0).m2775c(o1Var);
                } else if (styledPlayerControlView2.f1748f == view) {
                    if (o1Var.mo2596r() != 4) {
                        ((DefaultControlDispatcher) StyledPlayerControlView.this.f1743c0).m2777a(o1Var);
                    }
                } else if (styledPlayerControlView2.f1750g == view) {
                    ((DefaultControlDispatcher) styledPlayerControlView2.f1743c0).m2774d(o1Var);
                } else if (styledPlayerControlView2.f1746e == view) {
                    styledPlayerControlView2.m11963d(o1Var);
                } else if (styledPlayerControlView2.f1756j == view) {
                    ControlDispatcher l0Var = styledPlayerControlView2.f1743c0;
                    int J = C5817h0.m2509J(o1Var.mo2638I(), StyledPlayerControlView.this.f1765n0);
                    Objects.requireNonNull((DefaultControlDispatcher) l0Var);
                    o1Var.mo2645A(J);
                } else if (styledPlayerControlView2.f1758k == view) {
                    Objects.requireNonNull((DefaultControlDispatcher) styledPlayerControlView2.f1743c0);
                    o1Var.mo2597q(!o1Var.mo2635L());
                } else if (styledPlayerControlView2.f1726K0 == view) {
                    styledPlayerControlView2.f1781v0.m2401g();
                    StyledPlayerControlView styledPlayerControlView3 = StyledPlayerControlView.this;
                    styledPlayerControlView3.m11962e(styledPlayerControlView3.f1787y0);
                } else if (styledPlayerControlView2.f1727L0 == view) {
                    styledPlayerControlView2.f1781v0.m2401g();
                    StyledPlayerControlView styledPlayerControlView4 = StyledPlayerControlView.this;
                    styledPlayerControlView4.m11962e(styledPlayerControlView4.f1789z0);
                } else if (styledPlayerControlView2.f1728M0 == view) {
                    styledPlayerControlView2.f1781v0.m2401g();
                    StyledPlayerControlView styledPlayerControlView5 = StyledPlayerControlView.this;
                    styledPlayerControlView5.m11962e(styledPlayerControlView5.f1721F0);
                } else if (styledPlayerControlView2.f1723H0 == view) {
                    styledPlayerControlView2.f1781v0.m2401g();
                    StyledPlayerControlView styledPlayerControlView6 = StyledPlayerControlView.this;
                    styledPlayerControlView6.m11962e(styledPlayerControlView6.f1720E0);
                }
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
            if (styledPlayerControlView.f1715B0) {
                styledPlayerControlView.f1781v0.m2400h();
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onEvents(Player o1Var, Player.C5752d dVar) {
            if (dVar.m2758b(5, 6)) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                int i = StyledPlayerControlView.f1711N0;
                styledPlayerControlView.m11953n();
            }
            if (dVar.m2758b(5, 6, 8)) {
                StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                int i2 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView2.m11951p();
            }
            if (dVar.m2759a(9)) {
                StyledPlayerControlView styledPlayerControlView3 = StyledPlayerControlView.this;
                int i3 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView3.m11950q();
            }
            if (dVar.m2759a(10)) {
                StyledPlayerControlView styledPlayerControlView4 = StyledPlayerControlView.this;
                int i4 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView4.m11948s();
            }
            if (dVar.m2758b(9, 10, 12, 0)) {
                StyledPlayerControlView styledPlayerControlView5 = StyledPlayerControlView.this;
                int i5 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView5.m11954m();
            }
            if (dVar.m2758b(12, 0)) {
                StyledPlayerControlView styledPlayerControlView6 = StyledPlayerControlView.this;
                int i6 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView6.m11947t();
            }
            if (dVar.m2759a(13)) {
                StyledPlayerControlView styledPlayerControlView7 = StyledPlayerControlView.this;
                int i7 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView7.m11952o();
            }
            if (dVar.m2759a(2)) {
                StyledPlayerControlView styledPlayerControlView8 = StyledPlayerControlView.this;
                int i8 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView8.m11946u();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0315d {
        /* renamed from: a */
        void m11945a(boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$e */
    /* loaded from: classes.dex */
    public final class C0316e extends RecyclerView.AbstractC0158g<C0320i> {

        /* renamed from: a */
        public final String[] f1790a;

        /* renamed from: b */
        public final int[] f1791b;

        /* renamed from: c */
        public int f1792c;

        public C0316e(String[] strArr, int[] iArr) {
            this.f1790a = strArr;
            this.f1791b = iArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public int getItemCount() {
            return this.f1790a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public void onBindViewHolder(C0320i iVar, final int i) {
            C0320i iVar2 = iVar;
            String[] strArr = this.f1790a;
            if (i < strArr.length) {
                iVar2.f1799a.setText(strArr[i]);
            }
            iVar2.f1800b.setVisibility(i == this.f1792c ? 0 : 4);
            iVar2.itemView.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyledPlayerControlView.C0316e eVar = StyledPlayerControlView.C0316e.this;
                    int i2 = i;
                    if (i2 != eVar.f1792c) {
                        StyledPlayerControlView.this.setPlaybackSpeed(eVar.f1791b[i2] / 100.0f);
                    }
                    StyledPlayerControlView.this.f1713A0.dismiss();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public C0320i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C0320i(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$f */
    /* loaded from: classes.dex */
    public interface AbstractC0317f {
        /* renamed from: a */
        void m11944a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$g */
    /* loaded from: classes.dex */
    public final class C0318g extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public final TextView f1793a;

        /* renamed from: b */
        public final TextView f1794b;

        /* renamed from: c */
        public final ImageView f1795c;

        public C0318g(View view) {
            super(view);
            if (C6958m0.f26345a < 26) {
                view.setFocusable(true);
            }
            this.f1793a = (TextView) view.findViewById(R.id.exo_main_text);
            this.f1794b = (TextView) view.findViewById(R.id.exo_sub_text);
            this.f1795c = (ImageView) view.findViewById(R.id.exo_icon);
            view.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C0318g gVar = StyledPlayerControlView.C0318g.this;
                    StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                    int adapterPosition = gVar.getAdapterPosition();
                    if (adapterPosition == 0) {
                        styledPlayerControlView.m11962e(styledPlayerControlView.f1789z0);
                    } else if (adapterPosition == 1) {
                        styledPlayerControlView.m11962e(styledPlayerControlView.f1721F0);
                    } else {
                        styledPlayerControlView.f1713A0.dismiss();
                    }
                }
            });
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$h */
    /* loaded from: classes.dex */
    public class C0319h extends RecyclerView.AbstractC0158g<C0318g> {

        /* renamed from: a */
        public final String[] f1796a;

        /* renamed from: b */
        public final String[] f1797b;

        /* renamed from: c */
        public final Drawable[] f1798c;

        public C0319h(String[] strArr, Drawable[] drawableArr) {
            this.f1796a = strArr;
            this.f1797b = new String[strArr.length];
            this.f1798c = drawableArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public int getItemCount() {
            return this.f1796a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public void onBindViewHolder(C0318g gVar, int i) {
            C0318g gVar2 = gVar;
            gVar2.f1793a.setText(this.f1796a[i]);
            String[] strArr = this.f1797b;
            if (strArr[i] == null) {
                gVar2.f1794b.setVisibility(8);
            } else {
                gVar2.f1794b.setText(strArr[i]);
            }
            Drawable[] drawableArr = this.f1798c;
            if (drawableArr[i] == null) {
                gVar2.f1795c.setVisibility(8);
            } else {
                gVar2.f1795c.setImageDrawable(drawableArr[i]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public C0318g onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C0318g(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$i */
    /* loaded from: classes.dex */
    public static class C0320i extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public final TextView f1799a;

        /* renamed from: b */
        public final View f1800b;

        public C0320i(View view) {
            super(view);
            if (C6958m0.f26345a < 26) {
                view.setFocusable(true);
            }
            this.f1799a = (TextView) view.findViewById(R.id.exo_text);
            this.f1800b = view.findViewById(R.id.exo_check);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$j */
    /* loaded from: classes.dex */
    public final class C0321j extends AbstractC0323l {
        public C0321j(C0312a aVar) {
            super();
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: a */
        public void mo11943a(List<Integer> list, List<C0322k> list2, MappingTrackSelector.C5578a aVar) {
            Drawable drawable;
            String str;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= list2.size()) {
                    break;
                } else if (list2.get(i).f1805e) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
            ImageView imageView = styledPlayerControlView.f1723H0;
            if (imageView != null) {
                if (z) {
                    drawable = styledPlayerControlView.f1731Q;
                } else {
                    drawable = styledPlayerControlView.f1732R;
                }
                imageView.setImageDrawable(drawable);
                StyledPlayerControlView styledPlayerControlView2 = StyledPlayerControlView.this;
                ImageView imageView2 = styledPlayerControlView2.f1723H0;
                if (z) {
                    str = styledPlayerControlView2.f1733S;
                } else {
                    str = styledPlayerControlView2.f1734T;
                }
                imageView2.setContentDescription(str);
            }
            this.f1806a = list;
            this.f1807b = list2;
            this.f1808c = aVar;
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: b */
        public void onBindViewHolder(C0320i iVar, int i) {
            super.onBindViewHolder(iVar, i);
            if (i > 0) {
                iVar.f1800b.setVisibility(this.f1807b.get(i + (-1)).f1805e ? 0 : 4);
            }
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: c */
        public void mo11941c(C0320i iVar) {
            boolean z;
            iVar.f1799a.setText(R.string.exo_track_selection_none);
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.f1807b.size()) {
                    z = true;
                    break;
                } else if (this.f1807b.get(i2).f1805e) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            View view = iVar.f1800b;
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    StyledPlayerControlView.C0321j jVar = StyledPlayerControlView.C0321j.this;
                    DefaultTrackSelector fVar = StyledPlayerControlView.this.f1719D0;
                    if (fVar != null) {
                        DefaultTrackSelector.C5571e a = fVar.m3121e().m3113a();
                        for (int i3 = 0; i3 < jVar.f1806a.size(); i3++) {
                            int intValue = jVar.f1806a.get(i3).intValue();
                            a.m3110c(intValue);
                            a.m3108e(intValue, true);
                        }
                        DefaultTrackSelector fVar2 = StyledPlayerControlView.this.f1719D0;
                        Objects.requireNonNull(fVar2);
                        fVar2.m3116j(a);
                        StyledPlayerControlView.this.f1713A0.dismiss();
                    }
                }
            });
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0323l
        /* renamed from: d */
        public void mo11940d(String str) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$k */
    /* loaded from: classes.dex */
    public static final class C0322k {

        /* renamed from: a */
        public final int f1801a;

        /* renamed from: b */
        public final int f1802b;

        /* renamed from: c */
        public final int f1803c;

        /* renamed from: d */
        public final String f1804d;

        /* renamed from: e */
        public final boolean f1805e;

        public C0322k(int i, int i2, int i3, String str, boolean z) {
            this.f1801a = i;
            this.f1802b = i2;
            this.f1803c = i3;
            this.f1804d = str;
            this.f1805e = z;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC0323l extends RecyclerView.AbstractC0158g<C0320i> {

        /* renamed from: a */
        public List<Integer> f1806a = new ArrayList();

        /* renamed from: b */
        public List<C0322k> f1807b = new ArrayList();

        /* renamed from: c */
        public MappingTrackSelector.C5578a f1808c = null;

        public AbstractC0323l() {
        }

        /* renamed from: a */
        public abstract void mo11943a(List<Integer> list, List<C0322k> list2, MappingTrackSelector.C5578a aVar);

        /* renamed from: b */
        public void onBindViewHolder(C0320i iVar, int i) {
            if (StyledPlayerControlView.this.f1719D0 != null && this.f1808c != null) {
                if (i == 0) {
                    mo11941c(iVar);
                    return;
                }
                boolean z = true;
                final C0322k kVar = this.f1807b.get(i - 1);
                TrackGroupArray r0Var = this.f1808c.f21185d[kVar.f1801a];
                DefaultTrackSelector fVar = StyledPlayerControlView.this.f1719D0;
                Objects.requireNonNull(fVar);
                boolean b = fVar.m3121e().m3112b(kVar.f1801a, r0Var);
                int i2 = 0;
                if (!b || !kVar.f1805e) {
                    z = false;
                }
                iVar.f1799a.setText(kVar.f1804d);
                View view = iVar.f1800b;
                if (!z) {
                    i2 = 4;
                }
                view.setVisibility(i2);
                iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: tencent.v6.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DefaultTrackSelector fVar2;
                        StyledPlayerControlView.AbstractC0323l lVar = StyledPlayerControlView.AbstractC0323l.this;
                        StyledPlayerControlView.C0322k kVar2 = kVar;
                        if (!(lVar.f1808c == null || (fVar2 = StyledPlayerControlView.this.f1719D0) == null)) {
                            DefaultTrackSelector.C5571e a = fVar2.m3121e().m3113a();
                            for (int i3 = 0; i3 < lVar.f1806a.size(); i3++) {
                                int intValue = lVar.f1806a.get(i3).intValue();
                                if (intValue == kVar2.f1801a) {
                                    MappingTrackSelector.C5578a aVar = lVar.f1808c;
                                    Objects.requireNonNull(aVar);
                                    TrackGroupArray r0Var2 = aVar.f21185d[intValue];
                                    DefaultTrackSelector.C5572f fVar3 = new DefaultTrackSelector.C5572f(kVar2.f1802b, kVar2.f1803c);
                                    Map<TrackGroupArray, DefaultTrackSelector.C5572f> map = a.f21136H.get(intValue);
                                    if (map == null) {
                                        map = new HashMap<>();
                                        a.f21136H.put(intValue, map);
                                    }
                                    if (!map.containsKey(r0Var2) || !C6958m0.m628a(map.get(r0Var2), fVar3)) {
                                        map.put(r0Var2, fVar3);
                                    }
                                    a.m3108e(intValue, false);
                                } else {
                                    a.m3110c(intValue);
                                    a.m3108e(intValue, true);
                                }
                            }
                            DefaultTrackSelector fVar4 = StyledPlayerControlView.this.f1719D0;
                            Objects.requireNonNull(fVar4);
                            fVar4.m3116j(a);
                            lVar.mo11940d(kVar2.f1804d);
                            StyledPlayerControlView.this.f1713A0.dismiss();
                        }
                    }
                });
            }
        }

        /* renamed from: c */
        public abstract void mo11941c(C0320i iVar);

        /* renamed from: d */
        public abstract void mo11940d(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public int getItemCount() {
            if (this.f1807b.isEmpty()) {
                return 0;
            }
            return this.f1807b.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public C0320i onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C0320i(LayoutInflater.from(StyledPlayerControlView.this.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlView$m */
    /* loaded from: classes.dex */
    public interface AbstractC0324m {
        /* renamed from: a */
        void mo11924a(int i);
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.ui");
    }

    public StyledPlayerControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        Player o1Var = this.f1741b0;
        if (o1Var != null) {
            ControlDispatcher l0Var = this.f1743c0;
            PlaybackParameters m1Var = new PlaybackParameters(f, o1Var.mo2618b().f21944b);
            Objects.requireNonNull((DefaultControlDispatcher) l0Var);
            o1Var.mo2615d(m1Var);
        }
    }

    /* renamed from: b */
    public boolean m11965b(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player o1Var = this.f1741b0;
        if (o1Var != null) {
            if (keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88) {
                if (keyEvent.getAction() == 0) {
                    if (keyCode == 90) {
                        if (o1Var.mo2596r() != 4) {
                            ((DefaultControlDispatcher) this.f1743c0).m2777a(o1Var);
                        }
                    } else if (keyCode == 89) {
                        ((DefaultControlDispatcher) this.f1743c0).m2774d(o1Var);
                    } else if (keyEvent.getRepeatCount() == 0) {
                        if (keyCode == 79 || keyCode == 85) {
                            m11963d(o1Var);
                        } else if (keyCode == 87) {
                            ((DefaultControlDispatcher) this.f1743c0).m2776b(o1Var);
                        } else if (keyCode == 88) {
                            ((DefaultControlDispatcher) this.f1743c0).m2775c(o1Var);
                        } else if (keyCode == 126) {
                            m11964c(o1Var);
                        } else if (keyCode == 127) {
                            Objects.requireNonNull((DefaultControlDispatcher) this.f1743c0);
                            o1Var.mo2609g(false);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m11964c(Player o1Var) {
        int r = o1Var.mo2596r();
        if (r == 1) {
            PlaybackPreparer n1Var = this.f1747e0;
            if (n1Var != null) {
                n1Var.m2769a();
            } else {
                Objects.requireNonNull((DefaultControlDispatcher) this.f1743c0);
                o1Var.mo2613e();
            }
        } else if (r == 4) {
            int O = o1Var.mo2632O();
            Objects.requireNonNull((DefaultControlDispatcher) this.f1743c0);
            o1Var.mo2601l(O, -9223372036854775807L);
        }
        Objects.requireNonNull((DefaultControlDispatcher) this.f1743c0);
        o1Var.mo2609g(true);
    }

    /* renamed from: d */
    public final void m11963d(Player o1Var) {
        int r = o1Var.mo2596r();
        if (r == 1 || r == 4 || !o1Var.mo2598p()) {
            m11964c(o1Var);
            return;
        }
        Objects.requireNonNull((DefaultControlDispatcher) this.f1743c0);
        o1Var.mo2609g(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m11965b(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: e */
    public final void m11962e(RecyclerView.AbstractC0158g<?> gVar) {
        this.f1785x0.setAdapter(gVar);
        m11949r();
        this.f1715B0 = false;
        this.f1713A0.dismiss();
        this.f1715B0 = true;
        this.f1713A0.showAsDropDown(this, (getWidth() - this.f1713A0.getWidth()) - this.f1717C0, (-this.f1713A0.getHeight()) - this.f1717C0);
    }

    /* renamed from: f */
    public final void m11961f(MappingTrackSelector.C5578a aVar, int i, List<C0322k> list) {
        TrackGroupArray r0Var = aVar.f21185d[i];
        Player o1Var = this.f1741b0;
        Objects.requireNonNull(o1Var);
        TrackSelection jVar = o1Var.mo2630Q().f21190b[i];
        for (int i2 = 0; i2 < r0Var.f27210a; i2++) {
            TrackGroup q0Var = r0Var.f27211b[i2];
            for (int i3 = 0; i3 < q0Var.f27205a; i3++) {
                Format y0Var = q0Var.f27206b[i3];
                if ((aVar.f21187f[i][i2][i3] & 7) == 4) {
                    list.add(new C0322k(i, i2, i3, this.f1722G0.mo2389a(y0Var), (jVar == null || jVar.mo3085i(y0Var) == -1) ? false : true));
                }
            }
        }
    }

    /* renamed from: g */
    public void m11960g() {
        StyledPlayerControlViewLayoutManager k0Var = this.f1781v0;
        int i = k0Var.f22412z;
        if (i != 3 && i != 2) {
            k0Var.m2401g();
            if (!k0Var.f22386C) {
                k0Var.m2398j(2);
            } else if (k0Var.f22412z == 1) {
                k0Var.f22399m.start();
            } else {
                k0Var.f22400n.start();
            }
        }
    }

    public Player getPlayer() {
        return this.f1741b0;
    }

    public int getRepeatToggleModes() {
        return this.f1765n0;
    }

    public boolean getShowShuffleButton() {
        return this.f1781v0.m2405c(this.f1758k);
    }

    public boolean getShowSubtitleButton() {
        return this.f1781v0.m2405c(this.f1723H0);
    }

    public int getShowTimeoutMs() {
        return this.f1761l0;
    }

    public boolean getShowVrButton() {
        return this.f1781v0.m2405c(this.f1760l);
    }

    /* renamed from: h */
    public boolean m11959h() {
        StyledPlayerControlViewLayoutManager k0Var = this.f1781v0;
        return k0Var.f22412z == 0 && k0Var.f22387a.m11958i();
    }

    /* renamed from: i */
    public boolean m11958i() {
        return getVisibility() == 0;
    }

    /* renamed from: j */
    public void m11957j() {
        m11953n();
        m11954m();
        m11950q();
        m11948s();
        m11946u();
        m11952o();
        m11947t();
    }

    /* renamed from: k */
    public final void m11956k(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? this.f1716C : this.f1718D);
        }
    }

    /* renamed from: l */
    public final void m11955l(ImageView imageView, boolean z) {
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(this.f1735U);
                imageView.setContentDescription(this.f1737W);
                return;
            }
            imageView.setImageDrawable(this.f1736V);
            imageView.setContentDescription(this.f1739a0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11954m() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.StyledPlayerControlView.m11954m():void");
    }

    /* renamed from: n */
    public final void m11953n() {
        if (m11958i() && this.f1753h0 && this.f1746e != null) {
            Player o1Var = this.f1741b0;
            boolean z = true;
            if (o1Var == null || o1Var.mo2596r() == 4 || this.f1741b0.mo2596r() == 1 || !this.f1741b0.mo2598p()) {
                z = false;
            }
            if (z) {
                ((ImageView) this.f1746e).setImageDrawable(this.f1783w0.getDrawable(R.drawable.exo_styled_controls_pause));
                this.f1746e.setContentDescription(this.f1783w0.getString(R.string.exo_controls_pause_description));
                return;
            }
            ((ImageView) this.f1746e).setImageDrawable(this.f1783w0.getDrawable(R.drawable.exo_styled_controls_play));
            this.f1746e.setContentDescription(this.f1783w0.getString(R.string.exo_controls_play_description));
        }
    }

    /* renamed from: o */
    public final void m11952o() {
        Player o1Var = this.f1741b0;
        if (o1Var != null) {
            C0316e eVar = this.f1789z0;
            float f = o1Var.mo2618b().f21943a;
            Objects.requireNonNull(eVar);
            int round = Math.round(f * 100.0f);
            int i = Integer.MAX_VALUE;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int[] iArr = eVar.f1791b;
                if (i2 < iArr.length) {
                    int abs = Math.abs(round - iArr[i2]);
                    if (abs < i) {
                        i3 = i2;
                        i = abs;
                    }
                    i2++;
                } else {
                    eVar.f1792c = i3;
                    C0319h hVar = this.f1787y0;
                    C0316e eVar2 = this.f1789z0;
                    hVar.f1797b[0] = eVar2.f1790a[eVar2.f1792c];
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        StyledPlayerControlViewLayoutManager k0Var = this.f1781v0;
        k0Var.f22387a.addOnLayoutChangeListener(k0Var.f22410x);
        this.f1753h0 = true;
        if (m11959h()) {
            this.f1781v0.m2400h();
        }
        m11957j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StyledPlayerControlViewLayoutManager k0Var = this.f1781v0;
        k0Var.f22387a.removeOnLayoutChangeListener(k0Var.f22410x);
        this.f1753h0 = false;
        removeCallbacks(this.f1776t);
        this.f1781v0.m2401g();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f1781v0.f22388b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    /* renamed from: p */
    public final void m11951p() {
        long j;
        if (m11958i() && this.f1753h0) {
            Player o1Var = this.f1741b0;
            long j2 = 0;
            if (o1Var != null) {
                j2 = this.f1775s0 + o1Var.mo2605i();
                j = this.f1775s0 + o1Var.mo2633N();
            } else {
                j = 0;
            }
            TextView textView = this.f1764n;
            if (textView != null && !this.f1759k0) {
                textView.setText(C6958m0.m652A(this.f1768p, this.f1770q, j2));
            }
            TimeBar m0Var = this.f1766o;
            if (m0Var != null) {
                m0Var.setPosition(j2);
                this.f1766o.setBufferedPosition(j);
            }
            AbstractC0317f fVar = this.f1745d0;
            if (fVar != null) {
                fVar.m11944a(j2, j);
            }
            removeCallbacks(this.f1776t);
            int r = o1Var == null ? 1 : o1Var.mo2596r();
            long j3 = 1000;
            if (o1Var != null && o1Var.isPlaying()) {
                TimeBar m0Var2 = this.f1766o;
                long min = Math.min(m0Var2 != null ? m0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
                float f = o1Var.mo2618b().f21943a;
                if (f > 0.0f) {
                    j3 = ((float) min) / f;
                }
                postDelayed(this.f1776t, C6958m0.m619j(j3, this.f1763m0, 1000L));
            } else if (r != 4 && r != 1) {
                postDelayed(this.f1776t, 1000L);
            }
        }
    }

    /* renamed from: q */
    public final void m11950q() {
        ImageView imageView;
        if (m11958i() && this.f1753h0 && (imageView = this.f1756j) != null) {
            if (this.f1765n0 == 0) {
                m11956k(false, imageView);
                return;
            }
            Player o1Var = this.f1741b0;
            if (o1Var == null) {
                m11956k(false, imageView);
                this.f1756j.setImageDrawable(this.f1778u);
                this.f1756j.setContentDescription(this.f1784x);
                return;
            }
            m11956k(true, imageView);
            int I = o1Var.mo2638I();
            if (I == 0) {
                this.f1756j.setImageDrawable(this.f1778u);
                this.f1756j.setContentDescription(this.f1784x);
            } else if (I == 1) {
                this.f1756j.setImageDrawable(this.f1780v);
                this.f1756j.setContentDescription(this.f1786y);
            } else if (I == 2) {
                this.f1756j.setImageDrawable(this.f1782w);
                this.f1756j.setContentDescription(this.f1788z);
            }
        }
    }

    /* renamed from: r */
    public final void m11949r() {
        this.f1785x0.measure(0, 0);
        this.f1713A0.setWidth(Math.min(this.f1785x0.getMeasuredWidth(), getWidth() - (this.f1717C0 * 2)));
        this.f1713A0.setHeight(Math.min(getHeight() - (this.f1717C0 * 2), this.f1785x0.getMeasuredHeight()));
    }

    /* renamed from: s */
    public final void m11948s() {
        ImageView imageView;
        String str;
        if (m11958i() && this.f1753h0 && (imageView = this.f1758k) != null) {
            Player o1Var = this.f1741b0;
            if (!this.f1781v0.m2405c(imageView)) {
                m11956k(false, this.f1758k);
            } else if (o1Var == null) {
                m11956k(false, this.f1758k);
                this.f1758k.setImageDrawable(this.f1714B);
                this.f1758k.setContentDescription(this.f1730P);
            } else {
                m11956k(true, this.f1758k);
                this.f1758k.setImageDrawable(o1Var.mo2635L() ? this.f1712A : this.f1714B);
                ImageView imageView2 = this.f1758k;
                if (o1Var.mo2635L()) {
                    str = this.f1729O;
                } else {
                    str = this.f1730P;
                }
                imageView2.setContentDescription(str);
            }
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.f1781v0.f22386C = z;
    }

    public void setControlDispatcher(ControlDispatcher l0Var) {
        if (this.f1743c0 != l0Var) {
            this.f1743c0 = l0Var;
            m11954m();
        }
    }

    public void setOnFullScreenModeChangedListener(AbstractC0315d dVar) {
        this.f1749f0 = dVar;
        ImageView imageView = this.f1724I0;
        boolean z = true;
        boolean z2 = dVar != null;
        if (imageView != null) {
            if (z2) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        ImageView imageView2 = this.f1725J0;
        if (dVar == null) {
            z = false;
        }
        if (imageView2 != null) {
            if (z) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
    }

    @Deprecated
    public void setPlaybackPreparer(PlaybackPreparer n1Var) {
        this.f1747e0 = n1Var;
    }

    public void setPlayer(Player o1Var) {
        boolean z = true;
        C5817h0.m2426r(Looper.myLooper() == Looper.getMainLooper());
        if (!(o1Var == null || o1Var.mo2636K() == Looper.getMainLooper())) {
            z = false;
        }
        C5817h0.m2460f(z);
        Player o1Var2 = this.f1741b0;
        if (o1Var2 != o1Var) {
            if (o1Var2 != null) {
                o1Var2.mo2634M(this.f1738a);
            }
            this.f1741b0 = o1Var;
            if (o1Var != null) {
                o1Var.mo2644C(this.f1738a);
            }
            if (o1Var instanceof ExoPlayer) {
                TrackSelector a = ((ExoPlayer) o1Var).mo2620a();
                if (a instanceof DefaultTrackSelector) {
                    this.f1719D0 = (DefaultTrackSelector) a;
                }
            } else {
                this.f1719D0 = null;
            }
            m11957j();
        }
    }

    public void setProgressUpdateListener(AbstractC0317f fVar) {
        this.f1745d0 = fVar;
    }

    public void setRepeatToggleModes(int i) {
        this.f1765n0 = i;
        Player o1Var = this.f1741b0;
        boolean z = false;
        if (o1Var != null) {
            int I = o1Var.mo2638I();
            if (i == 0 && I != 0) {
                ControlDispatcher l0Var = this.f1743c0;
                Player o1Var2 = this.f1741b0;
                Objects.requireNonNull((DefaultControlDispatcher) l0Var);
                o1Var2.mo2645A(0);
            } else if (i == 1 && I == 2) {
                ControlDispatcher l0Var2 = this.f1743c0;
                Player o1Var3 = this.f1741b0;
                Objects.requireNonNull((DefaultControlDispatcher) l0Var2);
                o1Var3.mo2645A(1);
            } else if (i == 2 && I == 1) {
                ControlDispatcher l0Var3 = this.f1743c0;
                Player o1Var4 = this.f1741b0;
                Objects.requireNonNull((DefaultControlDispatcher) l0Var3);
                o1Var4.mo2645A(2);
            }
        }
        StyledPlayerControlViewLayoutManager k0Var = this.f1781v0;
        ImageView imageView = this.f1756j;
        if (i != 0) {
            z = true;
        }
        k0Var.m2399i(imageView, z);
        m11950q();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f1781v0.m2399i(this.f1748f, z);
        m11954m();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f1755i0 = z;
        m11947t();
    }

    public void setShowNextButton(boolean z) {
        this.f1781v0.m2399i(this.f1744d, z);
        m11954m();
    }

    public void setShowPreviousButton(boolean z) {
        this.f1781v0.m2399i(this.f1742c, z);
        m11954m();
    }

    public void setShowRewindButton(boolean z) {
        this.f1781v0.m2399i(this.f1750g, z);
        m11954m();
    }

    public void setShowShuffleButton(boolean z) {
        this.f1781v0.m2399i(this.f1758k, z);
        m11948s();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f1781v0.m2399i(this.f1723H0, z);
    }

    public void setShowTimeoutMs(int i) {
        this.f1761l0 = i;
        if (m11959h()) {
            this.f1781v0.m2400h();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f1781v0.m2399i(this.f1760l, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f1763m0 = C6958m0.m620i(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f1760l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m11956k(onClickListener != null, this.f1760l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11947t() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.StyledPlayerControlView.m11947t():void");
    }

    /* renamed from: u */
    public final void m11946u() {
        DefaultTrackSelector fVar;
        MappingTrackSelector.C5578a aVar;
        AbstractC0323l lVar = this.f1720E0;
        Objects.requireNonNull(lVar);
        lVar.f1807b = Collections.emptyList();
        lVar.f1808c = null;
        AbstractC0323l lVar2 = this.f1721F0;
        Objects.requireNonNull(lVar2);
        lVar2.f1807b = Collections.emptyList();
        lVar2.f1808c = null;
        boolean z = false;
        if (!(this.f1741b0 == null || (fVar = this.f1719D0) == null || (aVar = fVar.f21181c) == null)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (int i = 0; i < aVar.f21182a; i++) {
                if (aVar.f21184c[i] == 3 && this.f1781v0.m2405c(this.f1723H0)) {
                    m11961f(aVar, i, arrayList);
                    arrayList3.add(Integer.valueOf(i));
                } else if (aVar.f21184c[i] == 1) {
                    m11961f(aVar, i, arrayList2);
                    arrayList4.add(Integer.valueOf(i));
                }
            }
            this.f1720E0.mo11943a(arrayList3, arrayList, aVar);
            this.f1721F0.mo11943a(arrayList4, arrayList2, aVar);
        }
        if (this.f1720E0.getItemCount() > 0) {
            z = true;
        }
        m11956k(z, this.f1723H0);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    /* JADX WARN: Finally extract failed */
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
        boolean z9;
        View$OnClickListenerC0314c cVar;
        boolean z10;
        TextView textView;
        boolean z11;
        Resources resources;
        boolean z12;
        this.f1777t0 = 5000L;
        this.f1779u0 = 15000L;
        this.f1761l0 = 5000;
        this.f1765n0 = 0;
        this.f1763m0 = 200;
        int i2 = R.layout.exo_styled_player_control_view;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C5819i0.f22371e, 0, 0);
            try {
                this.f1777t0 = obtainStyledAttributes.getInt(11, (int) this.f1777t0);
                this.f1779u0 = obtainStyledAttributes.getInt(7, (int) this.f1779u0);
                i2 = obtainStyledAttributes.getResourceId(6, R.layout.exo_styled_player_control_view);
                this.f1761l0 = obtainStyledAttributes.getInt(23, this.f1761l0);
                this.f1765n0 = obtainStyledAttributes.getInt(10, this.f1765n0);
                boolean z13 = obtainStyledAttributes.getBoolean(20, true);
                boolean z14 = obtainStyledAttributes.getBoolean(17, true);
                boolean z15 = obtainStyledAttributes.getBoolean(19, true);
                boolean z16 = obtainStyledAttributes.getBoolean(18, true);
                boolean z17 = obtainStyledAttributes.getBoolean(21, false);
                boolean z18 = obtainStyledAttributes.getBoolean(22, false);
                boolean z19 = obtainStyledAttributes.getBoolean(24, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(25, this.f1763m0));
                boolean z20 = obtainStyledAttributes.getBoolean(2, true);
                obtainStyledAttributes.recycle();
                z = z20;
                z5 = z13;
                z4 = z14;
                z8 = z19;
                z2 = z16;
                z6 = z17;
                z3 = z15;
                z7 = z18;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z8 = false;
            z7 = false;
            z6 = false;
            z5 = true;
            z4 = true;
            z3 = true;
            z2 = true;
            z = true;
        }
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(NeuQuant.alpharadbias);
        View$OnClickListenerC0314c cVar2 = new View$OnClickListenerC0314c(null);
        this.f1738a = cVar2;
        this.f1740b = new CopyOnWriteArrayList<>();
        this.f1772r = new Timeline.C5790b();
        this.f1774s = new Timeline.C5791c();
        StringBuilder sb = new StringBuilder();
        this.f1768p = sb;
        this.f1770q = new Formatter(sb, Locale.getDefault());
        this.f1767o0 = new long[0];
        this.f1769p0 = new boolean[0];
        this.f1771q0 = new long[0];
        this.f1773r0 = new boolean[0];
        boolean z21 = z5;
        boolean z22 = z4;
        this.f1743c0 = new DefaultControlDispatcher(this.f1779u0, this.f1777t0);
        this.f1776t = new Runnable() { // from class: tencent.v6.m
            @Override // java.lang.Runnable
            public final void run() {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                int i3 = StyledPlayerControlView.f1711N0;
                styledPlayerControlView.m11951p();
            }
        };
        this.f1762m = (TextView) findViewById(R.id.exo_duration);
        this.f1764n = (TextView) findViewById(R.id.exo_position);
        ImageView imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.f1723H0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar2);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.f1724I0 = imageView2;
        View.OnClickListener lVar = new View.OnClickListener() { // from class: tencent.v6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                if (styledPlayerControlView.f1749f0 != null) {
                    boolean z23 = !styledPlayerControlView.f1751g0;
                    styledPlayerControlView.f1751g0 = z23;
                    styledPlayerControlView.m11955l(styledPlayerControlView.f1724I0, z23);
                    styledPlayerControlView.m11955l(styledPlayerControlView.f1725J0, styledPlayerControlView.f1751g0);
                    StyledPlayerControlView.AbstractC0315d dVar = styledPlayerControlView.f1749f0;
                    if (dVar != null) {
                        dVar.m11945a(styledPlayerControlView.f1751g0);
                    }
                }
            }
        };
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(lVar);
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.f1725J0 = imageView3;
        View.OnClickListener lVar2 = new View.OnClickListener() { // from class: tencent.v6.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                if (styledPlayerControlView.f1749f0 != null) {
                    boolean z23 = !styledPlayerControlView.f1751g0;
                    styledPlayerControlView.f1751g0 = z23;
                    styledPlayerControlView.m11955l(styledPlayerControlView.f1724I0, z23);
                    styledPlayerControlView.m11955l(styledPlayerControlView.f1725J0, styledPlayerControlView.f1751g0);
                    StyledPlayerControlView.AbstractC0315d dVar = styledPlayerControlView.f1749f0;
                    if (dVar != null) {
                        dVar.m11945a(styledPlayerControlView.f1751g0);
                    }
                }
            }
        };
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(lVar2);
        }
        View findViewById = findViewById(R.id.exo_settings);
        this.f1726K0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(cVar2);
        }
        View findViewById2 = findViewById(R.id.exo_playback_speed);
        this.f1727L0 = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(cVar2);
        }
        View findViewById3 = findViewById(R.id.exo_audio_track);
        this.f1728M0 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(cVar2);
        }
        TimeBar m0Var = (TimeBar) findViewById(R.id.exo_progress);
        View findViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (m0Var != null) {
            this.f1766o = m0Var;
            cVar = cVar2;
            z10 = z8;
            z9 = z7;
            z11 = z6;
            textView = null;
        } else if (findViewById4 != null) {
            textView = null;
            cVar = cVar2;
            z10 = z8;
            z9 = z7;
            z11 = z6;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(findViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById4.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById4);
            viewGroup.removeView(findViewById4);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f1766o = defaultTimeBar;
        } else {
            cVar = cVar2;
            z10 = z8;
            z9 = z7;
            z11 = z6;
            textView = null;
            this.f1766o = null;
        }
        TimeBar m0Var2 = this.f1766o;
        View$OnClickListenerC0314c cVar3 = cVar;
        if (m0Var2 != null) {
            m0Var2.mo2393b(cVar3);
        }
        View findViewById5 = findViewById(R.id.exo_play_pause);
        this.f1746e = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(cVar3);
        }
        View findViewById6 = findViewById(R.id.exo_prev);
        this.f1742c = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(cVar3);
        }
        View findViewById7 = findViewById(R.id.exo_next);
        this.f1744d = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(cVar3);
        }
        Typeface a = C2073f.m8520a(context, R.font.roboto_medium_numbers);
        View findViewById8 = findViewById(R.id.exo_rew);
        TextView textView2 = findViewById8 == null ? (TextView) findViewById(R.id.exo_rew_with_amount) : textView;
        this.f1754i = textView2;
        if (textView2 != null) {
            textView2.setTypeface(a);
        }
        findViewById8 = findViewById8 == null ? textView2 : findViewById8;
        this.f1750g = findViewById8;
        if (findViewById8 != null) {
            findViewById8.setOnClickListener(cVar3);
        }
        View findViewById9 = findViewById(R.id.exo_ffwd);
        TextView textView3 = findViewById9 == null ? (TextView) findViewById(R.id.exo_ffwd_with_amount) : textView;
        this.f1752h = textView3;
        if (textView3 != null) {
            textView3.setTypeface(a);
        }
        findViewById9 = findViewById9 == null ? textView3 : findViewById9;
        this.f1748f = findViewById9;
        if (findViewById9 != null) {
            findViewById9.setOnClickListener(cVar3);
        }
        ImageView imageView4 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f1756j = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(cVar3);
        }
        ImageView imageView5 = (ImageView) findViewById(R.id.exo_shuffle);
        this.f1758k = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(cVar3);
        }
        this.f1783w0 = context.getResources();
        this.f1716C = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f1718D = this.f1783w0.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View findViewById10 = findViewById(R.id.exo_vr);
        this.f1760l = findViewById10;
        if (findViewById10 != null) {
            m11956k(false, findViewById10);
        }
        StyledPlayerControlViewLayoutManager k0Var = new StyledPlayerControlViewLayoutManager(this);
        this.f1781v0 = k0Var;
        k0Var.f22386C = z;
        this.f1787y0 = new C0319h(new String[]{this.f1783w0.getString(R.string.exo_controls_playback_speed), this.f1783w0.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{this.f1783w0.getDrawable(R.drawable.exo_styled_controls_speed), this.f1783w0.getDrawable(R.drawable.exo_styled_controls_audiotrack)});
        this.f1717C0 = this.f1783w0.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.f1785x0 = recyclerView;
        recyclerView.setAdapter(this.f1787y0);
        this.f1785x0.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) this.f1785x0, -2, -2, true);
        this.f1713A0 = popupWindow;
        if (C6958m0.f26345a < 23) {
            z12 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z12 = false;
        }
        this.f1713A0.setOnDismissListener(cVar3);
        this.f1715B0 = true;
        this.f1722G0 = new DefaultTrackNameProvider(getResources());
        this.f1731Q = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_subtitle_on);
        this.f1732R = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_subtitle_off);
        this.f1733S = this.f1783w0.getString(R.string.exo_controls_cc_enabled_description);
        this.f1734T = this.f1783w0.getString(R.string.exo_controls_cc_disabled_description);
        this.f1720E0 = new C0321j(null);
        this.f1721F0 = new C0313b(null);
        this.f1789z0 = new C0316e(this.f1783w0.getStringArray(R.array.exo_playback_speeds), this.f1783w0.getIntArray(R.array.exo_speed_multiplied_by_100));
        this.f1735U = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_fullscreen_exit);
        this.f1736V = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_fullscreen_enter);
        this.f1778u = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_repeat_off);
        this.f1780v = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_repeat_one);
        this.f1782w = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_repeat_all);
        this.f1712A = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_shuffle_on);
        this.f1714B = this.f1783w0.getDrawable(R.drawable.exo_styled_controls_shuffle_off);
        this.f1737W = this.f1783w0.getString(R.string.exo_controls_fullscreen_exit_description);
        this.f1739a0 = this.f1783w0.getString(R.string.exo_controls_fullscreen_enter_description);
        this.f1784x = this.f1783w0.getString(R.string.exo_controls_repeat_off_description);
        this.f1786y = this.f1783w0.getString(R.string.exo_controls_repeat_one_description);
        this.f1788z = this.f1783w0.getString(R.string.exo_controls_repeat_all_description);
        this.f1729O = this.f1783w0.getString(R.string.exo_controls_shuffle_on_description);
        this.f1730P = this.f1783w0.getString(R.string.exo_controls_shuffle_off_description);
        this.f1781v0.m2399i((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        this.f1781v0.m2399i(findViewById9, z22);
        this.f1781v0.m2399i(findViewById8, z21);
        this.f1781v0.m2399i(findViewById6, z3);
        this.f1781v0.m2399i(findViewById7, z2);
        this.f1781v0.m2399i(imageView5, z11);
        this.f1781v0.m2399i(this.f1723H0, z9);
        this.f1781v0.m2399i(findViewById10, z10);
        this.f1781v0.m2399i(imageView4, this.f1765n0 != 0 ? true : z12);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: tencent.v6.n
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                StyledPlayerControlView styledPlayerControlView = StyledPlayerControlView.this;
                int i11 = StyledPlayerControlView.f1711N0;
                Objects.requireNonNull(styledPlayerControlView);
                int i12 = i6 - i4;
                int i13 = i10 - i8;
                if (!(i5 - i3 == i9 - i7 && i12 == i13) && styledPlayerControlView.f1713A0.isShowing()) {
                    styledPlayerControlView.m11949r();
                    styledPlayerControlView.f1713A0.update(view, (styledPlayerControlView.getWidth() - styledPlayerControlView.f1713A0.getWidth()) - styledPlayerControlView.f1717C0, (-styledPlayerControlView.f1713A0.getHeight()) - styledPlayerControlView.f1717C0, -1, -1);
                }
            }
        });
    }
}
