package com.google.android.exoplayer2.p002ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import tencent.p679v4.ControlDispatcher;
import tencent.p679v4.DefaultControlDispatcher;
import tencent.p679v4.ExoPlayerLibraryInfo;
import tencent.p679v4.PlaybackPreparer;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p681v6.C5819i0;
import tencent.p681v6.TimeBar;
import tencent.p774y6.C6958m0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: p0 */
    public static final /* synthetic */ int f1626p0 = 0;

    /* renamed from: A */
    public final Drawable f1627A;

    /* renamed from: B */
    public final Drawable f1628B;

    /* renamed from: C */
    public final float f1629C;

    /* renamed from: D */
    public final float f1630D;

    /* renamed from: O */
    public final String f1631O;

    /* renamed from: P */
    public final String f1632P;

    /* renamed from: Q */
    public Player f1633Q;

    /* renamed from: R */
    public ControlDispatcher f1634R;

    /* renamed from: S */
    public AbstractC0309c f1635S;

    /* renamed from: T */
    public PlaybackPreparer f1636T;

    /* renamed from: U */
    public boolean f1637U;

    /* renamed from: V */
    public boolean f1638V;

    /* renamed from: W */
    public boolean f1639W;

    /* renamed from: a */
    public final View$OnClickListenerC0308b f1640a;

    /* renamed from: a0 */
    public boolean f1641a0;

    /* renamed from: b */
    public final CopyOnWriteArrayList<AbstractC0310d> f1642b;

    /* renamed from: b0 */
    public int f1643b0;

    /* renamed from: c */
    public final View f1644c;

    /* renamed from: c0 */
    public int f1645c0;

    /* renamed from: d */
    public final View f1646d;

    /* renamed from: d0 */
    public int f1647d0;

    /* renamed from: e */
    public final View f1648e;

    /* renamed from: e0 */
    public boolean f1649e0;

    /* renamed from: f */
    public final View f1650f;

    /* renamed from: f0 */
    public boolean f1651f0;

    /* renamed from: g */
    public final View f1652g;

    /* renamed from: g0 */
    public boolean f1653g0;

    /* renamed from: h */
    public final View f1654h;

    /* renamed from: h0 */
    public boolean f1655h0;

    /* renamed from: i */
    public final ImageView f1656i;

    /* renamed from: i0 */
    public boolean f1657i0;

    /* renamed from: j */
    public final ImageView f1658j;

    /* renamed from: j0 */
    public long f1659j0;

    /* renamed from: k */
    public final View f1660k;

    /* renamed from: k0 */
    public long[] f1661k0;

    /* renamed from: l */
    public final TextView f1662l;

    /* renamed from: l0 */
    public boolean[] f1663l0;

    /* renamed from: m */
    public final TextView f1664m;

    /* renamed from: m0 */
    public long[] f1665m0;

    /* renamed from: n */
    public final TimeBar f1666n;

    /* renamed from: n0 */
    public boolean[] f1667n0;

    /* renamed from: o */
    public final StringBuilder f1668o;

    /* renamed from: o0 */
    public long f1669o0;

    /* renamed from: p */
    public final Formatter f1670p;

    /* renamed from: q */
    public final Timeline.C5790b f1671q;

    /* renamed from: r */
    public final Timeline.C5791c f1672r;

    /* renamed from: s */
    public final Runnable f1673s;

    /* renamed from: t */
    public final Runnable f1674t;

    /* renamed from: u */
    public final Drawable f1675u;

    /* renamed from: v */
    public final Drawable f1676v;

    /* renamed from: w */
    public final Drawable f1677w;

    /* renamed from: x */
    public final String f1678x;

    /* renamed from: y */
    public final String f1679y;

    /* renamed from: z */
    public final String f1680z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    public final class View$OnClickListenerC0308b implements Player.AbstractC5751c, TimeBar.AbstractC5837a, View.OnClickListener {
        public View$OnClickListenerC0308b(C0307a aVar) {
        }

        @Override // tencent.p681v6.TimeBar.AbstractC5837a
        /* renamed from: a */
        public void mo2392a(TimeBar m0Var, long j) {
            PlayerControlView playerControlView = PlayerControlView.this;
            TextView textView = playerControlView.f1664m;
            if (textView != null) {
                textView.setText(C6958m0.m652A(playerControlView.f1668o, playerControlView.f1670p, j));
            }
        }

        @Override // tencent.p681v6.TimeBar.AbstractC5837a
        /* renamed from: b */
        public void mo2391b(TimeBar m0Var, long j) {
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.f1641a0 = true;
            TextView textView = playerControlView.f1664m;
            if (textView != null) {
                textView.setText(C6958m0.m652A(playerControlView.f1668o, playerControlView.f1670p, j));
            }
        }

        @Override // tencent.p681v6.TimeBar.AbstractC5837a
        /* renamed from: c */
        public void mo2390c(TimeBar m0Var, long j, boolean z) {
            Player o1Var;
            PlayerControlView playerControlView = PlayerControlView.this;
            int i = 0;
            playerControlView.f1641a0 = false;
            if (!z && (o1Var = playerControlView.f1633Q) != null) {
                Timeline J = o1Var.mo2637J();
                if (playerControlView.f1639W && !J.m2566q()) {
                    int p = J.mo191p();
                    while (true) {
                        long b = J.m2567n(i, playerControlView.f1672r).m2559b();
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
                Objects.requireNonNull((DefaultControlDispatcher) playerControlView.f1634R);
                o1Var.mo2601l(i, j);
                playerControlView.m11987l();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerControlView playerControlView = PlayerControlView.this;
            Player o1Var = playerControlView.f1633Q;
            if (o1Var != null) {
                if (playerControlView.f1646d == view) {
                    ((DefaultControlDispatcher) playerControlView.f1634R).m2776b(o1Var);
                } else if (playerControlView.f1644c == view) {
                    ((DefaultControlDispatcher) playerControlView.f1634R).m2775c(o1Var);
                } else if (playerControlView.f1652g == view) {
                    if (o1Var.mo2596r() != 4) {
                        ((DefaultControlDispatcher) PlayerControlView.this.f1634R).m2777a(o1Var);
                    }
                } else if (playerControlView.f1654h == view) {
                    ((DefaultControlDispatcher) playerControlView.f1634R).m2774d(o1Var);
                } else if (playerControlView.f1648e == view) {
                    playerControlView.m11997b(o1Var);
                } else if (playerControlView.f1650f == view) {
                    Objects.requireNonNull((DefaultControlDispatcher) playerControlView.f1634R);
                    o1Var.mo2609g(false);
                } else if (playerControlView.f1656i == view) {
                    ControlDispatcher l0Var = playerControlView.f1634R;
                    int J = C5817h0.m2509J(o1Var.mo2638I(), PlayerControlView.this.f1647d0);
                    Objects.requireNonNull((DefaultControlDispatcher) l0Var);
                    o1Var.mo2645A(J);
                } else if (playerControlView.f1658j == view) {
                    Objects.requireNonNull((DefaultControlDispatcher) playerControlView.f1634R);
                    o1Var.mo2597q(!o1Var.mo2635L());
                }
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onEvents(Player o1Var, Player.C5752d dVar) {
            if (dVar.m2758b(5, 6)) {
                PlayerControlView playerControlView = PlayerControlView.this;
                int i = PlayerControlView.f1626p0;
                playerControlView.m11988k();
            }
            if (dVar.m2758b(5, 6, 8)) {
                PlayerControlView playerControlView2 = PlayerControlView.this;
                int i2 = PlayerControlView.f1626p0;
                playerControlView2.m11987l();
            }
            if (dVar.m2759a(9)) {
                PlayerControlView playerControlView3 = PlayerControlView.this;
                int i3 = PlayerControlView.f1626p0;
                playerControlView3.m11986m();
            }
            if (dVar.m2759a(10)) {
                PlayerControlView playerControlView4 = PlayerControlView.this;
                int i4 = PlayerControlView.f1626p0;
                playerControlView4.m11985n();
            }
            if (dVar.m2758b(9, 10, 12, 0)) {
                PlayerControlView playerControlView5 = PlayerControlView.this;
                int i5 = PlayerControlView.f1626p0;
                playerControlView5.m11989j();
            }
            if (dVar.m2758b(12, 0)) {
                PlayerControlView playerControlView6 = PlayerControlView.this;
                int i6 = PlayerControlView.f1626p0;
                playerControlView6.m11984o();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0309c {
        /* renamed from: a */
        void m11983a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0310d {
        /* renamed from: a */
        void mo11967a(int i);
    }

    static {
        ExoPlayerLibraryInfo.m2647a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public boolean m11998a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player o1Var = this.f1633Q;
        if (o1Var != null) {
            if (keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88) {
                if (keyEvent.getAction() == 0) {
                    if (keyCode == 90) {
                        if (o1Var.mo2596r() != 4) {
                            ((DefaultControlDispatcher) this.f1634R).m2777a(o1Var);
                        }
                    } else if (keyCode == 89) {
                        ((DefaultControlDispatcher) this.f1634R).m2774d(o1Var);
                    } else if (keyEvent.getRepeatCount() == 0) {
                        if (keyCode == 79 || keyCode == 85) {
                            int r = o1Var.mo2596r();
                            if (r == 1 || r == 4 || !o1Var.mo2598p()) {
                                m11997b(o1Var);
                            } else {
                                Objects.requireNonNull((DefaultControlDispatcher) this.f1634R);
                                o1Var.mo2609g(false);
                            }
                        } else if (keyCode == 87) {
                            ((DefaultControlDispatcher) this.f1634R).m2776b(o1Var);
                        } else if (keyCode == 88) {
                            ((DefaultControlDispatcher) this.f1634R).m2775c(o1Var);
                        } else if (keyCode == 126) {
                            m11997b(o1Var);
                        } else if (keyCode == 127) {
                            Objects.requireNonNull((DefaultControlDispatcher) this.f1634R);
                            o1Var.mo2609g(false);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m11997b(Player o1Var) {
        int r = o1Var.mo2596r();
        if (r == 1) {
            PlaybackPreparer n1Var = this.f1636T;
            if (n1Var != null) {
                n1Var.m2769a();
            } else {
                Objects.requireNonNull((DefaultControlDispatcher) this.f1634R);
                o1Var.mo2613e();
            }
        } else if (r == 4) {
            int O = o1Var.mo2632O();
            Objects.requireNonNull((DefaultControlDispatcher) this.f1634R);
            o1Var.mo2601l(O, -9223372036854775807L);
        }
        Objects.requireNonNull((DefaultControlDispatcher) this.f1634R);
        o1Var.mo2609g(true);
    }

    /* renamed from: c */
    public void m11996c() {
        if (m11994e()) {
            setVisibility(8);
            Iterator<AbstractC0310d> it = this.f1642b.iterator();
            while (it.hasNext()) {
                it.next().mo11967a(getVisibility());
            }
            removeCallbacks(this.f1673s);
            removeCallbacks(this.f1674t);
            this.f1659j0 = -9223372036854775807L;
        }
    }

    /* renamed from: d */
    public final void m11995d() {
        removeCallbacks(this.f1674t);
        if (this.f1643b0 > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f1643b0;
            this.f1659j0 = uptimeMillis + i;
            if (this.f1637U) {
                postDelayed(this.f1674t, i);
                return;
            }
            return;
        }
        this.f1659j0 = -9223372036854775807L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m11998a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f1674t);
        } else if (motionEvent.getAction() == 1) {
            m11995d();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public boolean m11994e() {
        return getVisibility() == 0;
    }

    /* renamed from: f */
    public final void m11993f() {
        View view;
        View view2;
        boolean g = m11992g();
        if (!g && (view2 = this.f1648e) != null) {
            view2.requestFocus();
        } else if (g && (view = this.f1650f) != null) {
            view.requestFocus();
        }
    }

    /* renamed from: g */
    public final boolean m11992g() {
        Player o1Var = this.f1633Q;
        return (o1Var == null || o1Var.mo2596r() == 4 || this.f1633Q.mo2596r() == 1 || !this.f1633Q.mo2598p()) ? false : true;
    }

    public Player getPlayer() {
        return this.f1633Q;
    }

    public int getRepeatToggleModes() {
        return this.f1647d0;
    }

    public boolean getShowShuffleButton() {
        return this.f1657i0;
    }

    public int getShowTimeoutMs() {
        return this.f1643b0;
    }

    public boolean getShowVrButton() {
        View view = this.f1660k;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: h */
    public final void m11991h() {
        m11988k();
        m11989j();
        m11986m();
        m11985n();
        m11984o();
    }

    /* renamed from: i */
    public final void m11990i(boolean z, boolean z2, View view) {
        if (view != null) {
            view.setEnabled(z2);
            view.setAlpha(z2 ? this.f1629C : this.f1630D);
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11989j() {
        /*
            r8 = this;
            boolean r0 = r8.m11994e()
            if (r0 == 0) goto La3
            boolean r0 = r8.f1637U
            if (r0 != 0) goto Lc
            goto La3
        Lc:
            tencent.v4.o1 r0 = r8.f1633Q
            r1 = 0
            if (r0 == 0) goto L7c
            tencent.v4.z1 r2 = r0.mo2637J()
            boolean r3 = r2.m2566q()
            if (r3 != 0) goto L7c
            boolean r3 = r0.mo2607h()
            if (r3 != 0) goto L7c
            r3 = 4
            boolean r3 = r0.mo2763z(r3)
            int r4 = r0.mo2632O()
            tencent.v4.z1$c r5 = r8.f1672r
            r2.m2567n(r4, r5)
            r2 = 1
            if (r3 != 0) goto L44
            tencent.v4.z1$c r4 = r8.f1672r
            boolean r4 = r4.m2558c()
            if (r4 == 0) goto L44
            r4 = 6
            boolean r4 = r0.mo2763z(r4)
            if (r4 == 0) goto L42
            goto L44
        L42:
            r4 = r1
            goto L45
        L44:
            r4 = r2
        L45:
            if (r3 == 0) goto L53
            tencent.v4.l0 r5 = r8.f1634R
            tencent.v4.m0 r5 = (tencent.p679v4.DefaultControlDispatcher) r5
            boolean r5 = r5.m2772f()
            if (r5 == 0) goto L53
            r5 = r2
            goto L54
        L53:
            r5 = r1
        L54:
            if (r3 == 0) goto L62
            tencent.v4.l0 r6 = r8.f1634R
            tencent.v4.m0 r6 = (tencent.p679v4.DefaultControlDispatcher) r6
            boolean r6 = r6.m2773e()
            if (r6 == 0) goto L62
            r6 = r2
            goto L63
        L62:
            r6 = r1
        L63:
            tencent.v4.z1$c r7 = r8.f1672r
            boolean r7 = r7.m2558c()
            if (r7 == 0) goto L71
            tencent.v4.z1$c r7 = r8.f1672r
            boolean r7 = r7.f22281i
            if (r7 != 0) goto L78
        L71:
            r7 = 5
            boolean r0 = r0.mo2763z(r7)
            if (r0 == 0) goto L79
        L78:
            r1 = r2
        L79:
            r0 = r1
            r1 = r4
            goto L80
        L7c:
            r0 = r1
            r3 = r0
            r5 = r3
            r6 = r5
        L80:
            boolean r2 = r8.f1653g0
            android.view.View r4 = r8.f1644c
            r8.m11990i(r2, r1, r4)
            boolean r1 = r8.f1649e0
            android.view.View r2 = r8.f1654h
            r8.m11990i(r1, r5, r2)
            boolean r1 = r8.f1651f0
            android.view.View r2 = r8.f1652g
            r8.m11990i(r1, r6, r2)
            boolean r1 = r8.f1655h0
            android.view.View r2 = r8.f1646d
            r8.m11990i(r1, r0, r2)
            tencent.v6.m0 r0 = r8.f1666n
            if (r0 == 0) goto La3
            r0.setEnabled(r3)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.PlayerControlView.m11989j():void");
    }

    /* renamed from: k */
    public final void m11988k() {
        boolean z;
        if (m11994e() && this.f1637U) {
            boolean g = m11992g();
            View view = this.f1648e;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (g && view.isFocused()) | false;
                this.f1648e.setVisibility(g ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f1650f;
            if (view2 != null) {
                if (g || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f1650f;
                if (g) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                m11993f();
            }
        }
    }

    /* renamed from: l */
    public final void m11987l() {
        long j;
        if (m11994e() && this.f1637U) {
            Player o1Var = this.f1633Q;
            long j2 = 0;
            if (o1Var != null) {
                j2 = this.f1669o0 + o1Var.mo2605i();
                j = this.f1669o0 + o1Var.mo2633N();
            } else {
                j = 0;
            }
            TextView textView = this.f1664m;
            if (textView != null && !this.f1641a0) {
                textView.setText(C6958m0.m652A(this.f1668o, this.f1670p, j2));
            }
            TimeBar m0Var = this.f1666n;
            if (m0Var != null) {
                m0Var.setPosition(j2);
                this.f1666n.setBufferedPosition(j);
            }
            AbstractC0309c cVar = this.f1635S;
            if (cVar != null) {
                cVar.m11983a(j2, j);
            }
            removeCallbacks(this.f1673s);
            int r = o1Var == null ? 1 : o1Var.mo2596r();
            long j3 = 1000;
            if (o1Var != null && o1Var.isPlaying()) {
                TimeBar m0Var2 = this.f1666n;
                long min = Math.min(m0Var2 != null ? m0Var2.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
                float f = o1Var.mo2618b().f21943a;
                if (f > 0.0f) {
                    j3 = ((float) min) / f;
                }
                postDelayed(this.f1673s, C6958m0.m619j(j3, this.f1645c0, 1000L));
            } else if (r != 4 && r != 1) {
                postDelayed(this.f1673s, 1000L);
            }
        }
    }

    /* renamed from: m */
    public final void m11986m() {
        ImageView imageView;
        if (m11994e() && this.f1637U && (imageView = this.f1656i) != null) {
            if (this.f1647d0 == 0) {
                m11990i(false, false, imageView);
                return;
            }
            Player o1Var = this.f1633Q;
            if (o1Var == null) {
                m11990i(true, false, imageView);
                this.f1656i.setImageDrawable(this.f1675u);
                this.f1656i.setContentDescription(this.f1678x);
                return;
            }
            m11990i(true, true, imageView);
            int I = o1Var.mo2638I();
            if (I == 0) {
                this.f1656i.setImageDrawable(this.f1675u);
                this.f1656i.setContentDescription(this.f1678x);
            } else if (I == 1) {
                this.f1656i.setImageDrawable(this.f1676v);
                this.f1656i.setContentDescription(this.f1679y);
            } else if (I == 2) {
                this.f1656i.setImageDrawable(this.f1677w);
                this.f1656i.setContentDescription(this.f1680z);
            }
            this.f1656i.setVisibility(0);
        }
    }

    /* renamed from: n */
    public final void m11985n() {
        ImageView imageView;
        String str;
        if (m11994e() && this.f1637U && (imageView = this.f1658j) != null) {
            Player o1Var = this.f1633Q;
            if (!this.f1657i0) {
                m11990i(false, false, imageView);
            } else if (o1Var == null) {
                m11990i(true, false, imageView);
                this.f1658j.setImageDrawable(this.f1628B);
                this.f1658j.setContentDescription(this.f1632P);
            } else {
                m11990i(true, true, imageView);
                this.f1658j.setImageDrawable(o1Var.mo2635L() ? this.f1627A : this.f1628B);
                ImageView imageView2 = this.f1658j;
                if (o1Var.mo2635L()) {
                    str = this.f1631O;
                } else {
                    str = this.f1632P;
                }
                imageView2.setContentDescription(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11984o() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.PlayerControlView.m11984o():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1637U = true;
        long j = this.f1659j0;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m11996c();
            } else {
                postDelayed(this.f1674t, uptimeMillis);
            }
        } else if (m11994e()) {
            m11995d();
        }
        m11991h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1637U = false;
        removeCallbacks(this.f1673s);
        removeCallbacks(this.f1674t);
    }

    public void setControlDispatcher(ControlDispatcher l0Var) {
        if (this.f1634R != l0Var) {
            this.f1634R = l0Var;
            m11989j();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        ControlDispatcher l0Var = this.f1634R;
        if (l0Var instanceof DefaultControlDispatcher) {
            ((DefaultControlDispatcher) l0Var).f21941c = i;
            m11989j();
        }
    }

    @Deprecated
    public void setPlaybackPreparer(PlaybackPreparer n1Var) {
        this.f1636T = n1Var;
    }

    public void setPlayer(Player o1Var) {
        boolean z = true;
        C5817h0.m2426r(Looper.myLooper() == Looper.getMainLooper());
        if (!(o1Var == null || o1Var.mo2636K() == Looper.getMainLooper())) {
            z = false;
        }
        C5817h0.m2460f(z);
        Player o1Var2 = this.f1633Q;
        if (o1Var2 != o1Var) {
            if (o1Var2 != null) {
                o1Var2.mo2634M(this.f1640a);
            }
            this.f1633Q = o1Var;
            if (o1Var != null) {
                o1Var.mo2644C(this.f1640a);
            }
            m11991h();
        }
    }

    public void setProgressUpdateListener(AbstractC0309c cVar) {
        this.f1635S = cVar;
    }

    public void setRepeatToggleModes(int i) {
        this.f1647d0 = i;
        Player o1Var = this.f1633Q;
        if (o1Var != null) {
            int I = o1Var.mo2638I();
            if (i == 0 && I != 0) {
                ControlDispatcher l0Var = this.f1634R;
                Player o1Var2 = this.f1633Q;
                Objects.requireNonNull((DefaultControlDispatcher) l0Var);
                o1Var2.mo2645A(0);
            } else if (i == 1 && I == 2) {
                ControlDispatcher l0Var2 = this.f1634R;
                Player o1Var3 = this.f1633Q;
                Objects.requireNonNull((DefaultControlDispatcher) l0Var2);
                o1Var3.mo2645A(1);
            } else if (i == 2 && I == 1) {
                ControlDispatcher l0Var3 = this.f1634R;
                Player o1Var4 = this.f1633Q;
                Objects.requireNonNull((DefaultControlDispatcher) l0Var3);
                o1Var4.mo2645A(2);
            }
        }
        m11986m();
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        ControlDispatcher l0Var = this.f1634R;
        if (l0Var instanceof DefaultControlDispatcher) {
            ((DefaultControlDispatcher) l0Var).f21940b = i;
            m11989j();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        this.f1651f0 = z;
        m11989j();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f1638V = z;
        m11984o();
    }

    public void setShowNextButton(boolean z) {
        this.f1655h0 = z;
        m11989j();
    }

    public void setShowPreviousButton(boolean z) {
        this.f1653g0 = z;
        m11989j();
    }

    public void setShowRewindButton(boolean z) {
        this.f1649e0 = z;
        m11989j();
    }

    public void setShowShuffleButton(boolean z) {
        this.f1657i0 = z;
        m11985n();
    }

    public void setShowTimeoutMs(int i) {
        this.f1643b0 = i;
        if (m11994e()) {
            m11995d();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f1660k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f1645c0 = C6958m0.m620i(i, 16, IjkMediaCodecInfo.RANK_MAX);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f1660k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m11990i(getShowVrButton(), onClickListener != null, this.f1660k);
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        int i2 = 5000;
        this.f1643b0 = 5000;
        this.f1647d0 = 0;
        this.f1645c0 = 200;
        this.f1659j0 = -9223372036854775807L;
        this.f1649e0 = true;
        this.f1651f0 = true;
        this.f1653g0 = true;
        this.f1655h0 = true;
        this.f1657i0 = false;
        int i3 = R.layout.exo_player_control_view;
        int i4 = 15000;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C5819i0.f22369c, 0, 0);
            try {
                i2 = obtainStyledAttributes.getInt(10, 5000);
                i4 = obtainStyledAttributes.getInt(6, 15000);
                this.f1643b0 = obtainStyledAttributes.getInt(21, this.f1643b0);
                i3 = obtainStyledAttributes.getResourceId(5, R.layout.exo_player_control_view);
                this.f1647d0 = obtainStyledAttributes.getInt(9, this.f1647d0);
                this.f1649e0 = obtainStyledAttributes.getBoolean(19, this.f1649e0);
                this.f1651f0 = obtainStyledAttributes.getBoolean(16, this.f1651f0);
                this.f1653g0 = obtainStyledAttributes.getBoolean(18, this.f1653g0);
                this.f1655h0 = obtainStyledAttributes.getBoolean(17, this.f1655h0);
                this.f1657i0 = obtainStyledAttributes.getBoolean(20, this.f1657i0);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(22, this.f1645c0));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f1642b = new CopyOnWriteArrayList<>();
        this.f1671q = new Timeline.C5790b();
        this.f1672r = new Timeline.C5791c();
        StringBuilder sb = new StringBuilder();
        this.f1668o = sb;
        this.f1670p = new Formatter(sb, Locale.getDefault());
        this.f1661k0 = new long[0];
        this.f1663l0 = new boolean[0];
        this.f1665m0 = new long[0];
        this.f1667n0 = new boolean[0];
        View$OnClickListenerC0308b bVar = new View$OnClickListenerC0308b(null);
        this.f1640a = bVar;
        this.f1634R = new DefaultControlDispatcher(i4, i2);
        this.f1673s = new Runnable() { // from class: tencent.v6.d
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView playerControlView = PlayerControlView.this;
                int i5 = PlayerControlView.f1626p0;
                playerControlView.m11987l();
            }
        };
        this.f1674t = new Runnable() { // from class: tencent.v6.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m11996c();
            }
        };
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(NeuQuant.alpharadbias);
        TimeBar m0Var = (TimeBar) findViewById(R.id.exo_progress);
        View findViewById = findViewById(R.id.exo_progress_placeholder);
        if (m0Var != null) {
            this.f1666n = m0Var;
        } else if (findViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, 0);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f1666n = defaultTimeBar;
        } else {
            this.f1666n = null;
        }
        this.f1662l = (TextView) findViewById(R.id.exo_duration);
        this.f1664m = (TextView) findViewById(R.id.exo_position);
        TimeBar m0Var2 = this.f1666n;
        if (m0Var2 != null) {
            m0Var2.mo2393b(bVar);
        }
        View findViewById2 = findViewById(R.id.exo_play);
        this.f1648e = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(bVar);
        }
        View findViewById3 = findViewById(R.id.exo_pause);
        this.f1650f = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(bVar);
        }
        View findViewById4 = findViewById(R.id.exo_prev);
        this.f1644c = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(bVar);
        }
        View findViewById5 = findViewById(R.id.exo_next);
        this.f1646d = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(bVar);
        }
        View findViewById6 = findViewById(R.id.exo_rew);
        this.f1654h = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(bVar);
        }
        View findViewById7 = findViewById(R.id.exo_ffwd);
        this.f1652g = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f1656i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_shuffle);
        this.f1658j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View findViewById8 = findViewById(R.id.exo_vr);
        this.f1660k = findViewById8;
        setShowVrButton(false);
        m11990i(false, false, findViewById8);
        Resources resources = context.getResources();
        this.f1629C = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f1630D = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.f1675u = resources.getDrawable(R.drawable.exo_controls_repeat_off);
        this.f1676v = resources.getDrawable(R.drawable.exo_controls_repeat_one);
        this.f1677w = resources.getDrawable(R.drawable.exo_controls_repeat_all);
        this.f1627A = resources.getDrawable(R.drawable.exo_controls_shuffle_on);
        this.f1628B = resources.getDrawable(R.drawable.exo_controls_shuffle_off);
        this.f1678x = resources.getString(R.string.exo_controls_repeat_off_description);
        this.f1679y = resources.getString(R.string.exo_controls_repeat_one_description);
        this.f1680z = resources.getString(R.string.exo_controls_repeat_all_description);
        this.f1631O = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.f1632P = resources.getString(R.string.exo_controls_shuffle_off_description);
    }
}
