package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.PlayerControlView;
import e.j.a.a.d;
import e.j.a.a.e;
import e.j.a.a.g0;
import e.j.a.a.n;
import e.j.a.a.t0.g;
import e.j.a.a.u;
import e.j.a.a.u0.f;
import e.j.a.a.v;
import e.j.a.a.w;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.y;
import e.j.a.a.x;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {
    public e A;
    public c B;
    @Nullable
    public v C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public long M;
    public long[] N;
    public boolean[] O;
    public long[] P;
    public boolean[] Q;

    /* renamed from: b  reason: collision with root package name */
    public final b f2585b;

    /* renamed from: c  reason: collision with root package name */
    public final View f2586c;

    /* renamed from: d  reason: collision with root package name */
    public final View f2587d;

    /* renamed from: e  reason: collision with root package name */
    public final View f2588e;

    /* renamed from: f  reason: collision with root package name */
    public final View f2589f;

    /* renamed from: g  reason: collision with root package name */
    public final View f2590g;

    /* renamed from: h  reason: collision with root package name */
    public final View f2591h;

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f2592i;
    public final View j;
    public final TextView k;
    public final TextView l;
    public final f m;
    public final StringBuilder n;
    public final Formatter o;
    public final g0.b p;
    public final g0.c q;
    public final Runnable r;
    public final Runnable s;
    public final Drawable t;
    public final Drawable u;
    public final Drawable v;
    public final String w;
    public final String x;
    public final String y;
    public w z;

    /* loaded from: classes.dex */
    public interface c {
        void a(int i2);
    }

    static {
        n.a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    public static boolean a(int i2) {
        return i2 == 90 || i2 == 89 || i2 == 85 || i2 == 126 || i2 == 127 || i2 == 87 || i2 == 88;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.s);
        } else if (motionEvent.getAction() == 1) {
            c();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public w getPlayer() {
        return this.z;
    }

    public int getRepeatToggleModes() {
        return this.K;
    }

    public boolean getShowShuffleButton() {
        return this.L;
    }

    public int getShowTimeoutMs() {
        return this.J;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D = true;
        long j = this.M;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                b();
            } else {
                postDelayed(this.s, uptimeMillis);
            }
        } else if (e()) {
            c();
        }
        k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D = false;
        removeCallbacks(this.r);
        removeCallbacks(this.s);
    }

    public void setControlDispatcher(@Nullable e eVar) {
        if (eVar == null) {
            eVar = new e.j.a.a.f();
        }
        this.A = eVar;
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.P = new long[0];
            this.Q = new boolean[0];
        } else {
            if (jArr.length == zArr.length) {
                z = true;
            }
            e.j.a.a.w0.e.a(z);
            this.P = jArr;
            this.Q = zArr;
        }
        n();
    }

    public void setFastForwardIncrementMs(int i2) {
        this.I = i2;
        l();
    }

    public void setPlaybackPreparer(@Nullable v vVar) {
        this.C = vVar;
    }

    public void setPlayer(@Nullable w wVar) {
        boolean z = true;
        e.j.a.a.w0.e.b(Looper.myLooper() == Looper.getMainLooper());
        if (!(wVar == null || wVar.q() == Looper.getMainLooper())) {
            z = false;
        }
        e.j.a.a.w0.e.a(z);
        w wVar2 = this.z;
        if (wVar2 != wVar) {
            if (wVar2 != null) {
                wVar2.b(this.f2585b);
            }
            this.z = wVar;
            if (wVar != null) {
                wVar.a(this.f2585b);
            }
            k();
        }
    }

    public void setRepeatToggleModes(int i2) {
        this.K = i2;
        w wVar = this.z;
        if (wVar != null) {
            int repeatMode = wVar.getRepeatMode();
            if (i2 == 0 && repeatMode != 0) {
                this.A.a(this.z, 0);
            } else if (i2 == 1 && repeatMode == 2) {
                this.A.a(this.z, 1);
            } else if (i2 == 2 && repeatMode == 1) {
                this.A.a(this.z, 2);
            }
        }
        o();
    }

    public void setRewindIncrementMs(int i2) {
        this.H = i2;
        l();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.E = z;
        q();
    }

    public void setShowShuffleButton(boolean z) {
        this.L = z;
        p();
    }

    public void setShowTimeoutMs(int i2) {
        this.J = i2;
        if (e()) {
            c();
        }
    }

    public void setVisibilityListener(c cVar) {
        this.B = cVar;
    }

    /* loaded from: classes.dex */
    public final class b implements w.b, f.a, View.OnClickListener {
        public b() {
        }

        @Override // e.j.a.a.u0.f.a
        public void a(f fVar, long j) {
            if (PlayerControlView.this.l != null) {
                PlayerControlView.this.l.setText(i0.a(PlayerControlView.this.n, PlayerControlView.this.o, j));
            }
        }

        @Override // e.j.a.a.u0.f.a
        public void b(f fVar, long j) {
            PlayerControlView.this.G = true;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.this.z == null) {
                return;
            }
            if (PlayerControlView.this.f2587d == view) {
                PlayerControlView.this.f();
            } else if (PlayerControlView.this.f2586c == view) {
                PlayerControlView.this.g();
            } else if (PlayerControlView.this.f2590g == view) {
                PlayerControlView.this.a();
            } else if (PlayerControlView.this.f2591h == view) {
                PlayerControlView.this.i();
            } else if (PlayerControlView.this.f2588e == view) {
                if (PlayerControlView.this.z.getPlaybackState() == 1) {
                    if (PlayerControlView.this.C != null) {
                        PlayerControlView.this.C.a();
                    }
                } else if (PlayerControlView.this.z.getPlaybackState() == 4) {
                    PlayerControlView.this.A.a(PlayerControlView.this.z, PlayerControlView.this.z.h(), -9223372036854775807L);
                }
                PlayerControlView.this.A.b(PlayerControlView.this.z, true);
            } else if (PlayerControlView.this.f2589f == view) {
                PlayerControlView.this.A.b(PlayerControlView.this.z, false);
            } else if (PlayerControlView.this.f2592i == view) {
                PlayerControlView.this.A.a(PlayerControlView.this.z, y.a(PlayerControlView.this.z.getRepeatMode(), PlayerControlView.this.K));
            } else if (PlayerControlView.this.j == view) {
                PlayerControlView.this.A.a(PlayerControlView.this.z, true ^ PlayerControlView.this.z.r());
            }
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onLoadingChanged(boolean z) {
            x.a(this, z);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onPlaybackParametersChanged(u uVar) {
            x.a(this, uVar);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            x.a(this, exoPlaybackException);
        }

        @Override // e.j.a.a.w.b
        public void onPlayerStateChanged(boolean z, int i2) {
            PlayerControlView.this.m();
            PlayerControlView.this.n();
        }

        @Override // e.j.a.a.w.b
        public void onPositionDiscontinuity(int i2) {
            PlayerControlView.this.l();
            PlayerControlView.this.n();
        }

        @Override // e.j.a.a.w.b
        public void onRepeatModeChanged(int i2) {
            PlayerControlView.this.o();
            PlayerControlView.this.l();
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onSeekProcessed() {
            x.a(this);
        }

        @Override // e.j.a.a.w.b
        public void onShuffleModeEnabledChanged(boolean z) {
            PlayerControlView.this.p();
            PlayerControlView.this.l();
        }

        @Override // e.j.a.a.w.b
        public void onTimelineChanged(g0 g0Var, @Nullable Object obj, int i2) {
            PlayerControlView.this.l();
            PlayerControlView.this.q();
            PlayerControlView.this.n();
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, g gVar) {
            x.a(this, trackGroupArray, gVar);
        }

        @Override // e.j.a.a.u0.f.a
        public void a(f fVar, long j, boolean z) {
            PlayerControlView.this.G = false;
            if (!z && PlayerControlView.this.z != null) {
                PlayerControlView.this.b(j);
            }
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b() {
        if (e()) {
            setVisibility(8);
            c cVar = this.B;
            if (cVar != null) {
                cVar.a(getVisibility());
            }
            removeCallbacks(this.r);
            removeCallbacks(this.s);
            this.M = -9223372036854775807L;
        }
    }

    public final void c() {
        removeCallbacks(this.s);
        if (this.J > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i2 = this.J;
            this.M = uptimeMillis + i2;
            if (this.D) {
                postDelayed(this.s, i2);
                return;
            }
            return;
        }
        this.M = -9223372036854775807L;
    }

    public final boolean d() {
        w wVar = this.z;
        return (wVar == null || wVar.getPlaybackState() == 4 || this.z.getPlaybackState() == 1 || !this.z.e()) ? false : true;
    }

    public boolean e() {
        return getVisibility() == 0;
    }

    public final void f() {
        g0 p = this.z.p();
        if (!p.c() && !this.z.c()) {
            int h2 = this.z.h();
            int n = this.z.n();
            if (n != -1) {
                a(n, -9223372036854775807L);
            } else if (p.a(h2, this.q).f8912b) {
                a(h2, -9223372036854775807L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        if (r1.f8911a == false) goto L_0x003f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            r6 = this;
            e.j.a.a.w r0 = r6.z
            e.j.a.a.g0 r0 = r0.p()
            boolean r1 = r0.c()
            if (r1 != 0) goto L_0x004d
            e.j.a.a.w r1 = r6.z
            boolean r1 = r1.c()
            if (r1 == 0) goto L_0x0015
            goto L_0x004d
        L_0x0015:
            e.j.a.a.w r1 = r6.z
            int r1 = r1.h()
            e.j.a.a.g0$c r2 = r6.q
            r0.a(r1, r2)
            e.j.a.a.w r0 = r6.z
            int r0 = r0.k()
            r1 = -1
            if (r0 == r1) goto L_0x0048
            e.j.a.a.w r1 = r6.z
            long r1 = r1.getCurrentPosition()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x003f
            e.j.a.a.g0$c r1 = r6.q
            boolean r2 = r1.f8912b
            if (r2 == 0) goto L_0x0048
            boolean r1 = r1.f8911a
            if (r1 != 0) goto L_0x0048
        L_0x003f:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.a(r0, r1)
            goto L_0x004d
        L_0x0048:
            r0 = 0
            r6.a(r0)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.g():void");
    }

    public final void h() {
        View view;
        View view2;
        boolean d2 = d();
        if (!d2 && (view2 = this.f2588e) != null) {
            view2.requestFocus();
        } else if (d2 && (view = this.f2589f) != null) {
            view.requestFocus();
        }
    }

    public final void i() {
        if (this.H > 0) {
            a(Math.max(this.z.getCurrentPosition() - this.H, 0L));
        }
    }

    public void j() {
        if (!e()) {
            setVisibility(0);
            c cVar = this.B;
            if (cVar != null) {
                cVar.a(getVisibility());
            }
            k();
            h();
        }
        c();
    }

    public final void k() {
        m();
        l();
        o();
        p();
        n();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            r6 = this;
            boolean r0 = r6.e()
            if (r0 == 0) goto L_0x008d
            boolean r0 = r6.D
            if (r0 != 0) goto L_0x000c
            goto L_0x008d
        L_0x000c:
            e.j.a.a.w r0 = r6.z
            if (r0 == 0) goto L_0x0015
            e.j.a.a.g0 r0 = r0.p()
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0022
            boolean r3 = r0.c()
            if (r3 != 0) goto L_0x0022
            r3 = 1
            goto L_0x0023
        L_0x0022:
            r3 = 0
        L_0x0023:
            if (r3 == 0) goto L_0x005e
            e.j.a.a.w r3 = r6.z
            boolean r3 = r3.c()
            if (r3 != 0) goto L_0x005e
            e.j.a.a.w r3 = r6.z
            int r3 = r3.h()
            e.j.a.a.g0$c r4 = r6.q
            r0.a(r3, r4)
            e.j.a.a.g0$c r0 = r6.q
            boolean r3 = r0.f8911a
            if (r3 != 0) goto L_0x004d
            boolean r0 = r0.f8912b
            if (r0 == 0) goto L_0x004d
            e.j.a.a.w r0 = r6.z
            boolean r0 = r0.hasPrevious()
            if (r0 == 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r0 = 0
            goto L_0x004e
        L_0x004d:
            r0 = 1
        L_0x004e:
            e.j.a.a.g0$c r4 = r6.q
            boolean r4 = r4.f8912b
            if (r4 != 0) goto L_0x005c
            e.j.a.a.w r4 = r6.z
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L_0x0060
        L_0x005c:
            r4 = 1
            goto L_0x0061
        L_0x005e:
            r0 = 0
            r3 = 0
        L_0x0060:
            r4 = 0
        L_0x0061:
            android.view.View r5 = r6.f2586c
            r6.a(r0, r5)
            android.view.View r0 = r6.f2587d
            r6.a(r4, r0)
            int r0 = r6.I
            if (r0 <= 0) goto L_0x0073
            if (r3 == 0) goto L_0x0073
            r0 = 1
            goto L_0x0074
        L_0x0073:
            r0 = 0
        L_0x0074:
            android.view.View r4 = r6.f2590g
            r6.a(r0, r4)
            int r0 = r6.H
            if (r0 <= 0) goto L_0x0080
            if (r3 == 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r1 = 0
        L_0x0081:
            android.view.View r0 = r6.f2591h
            r6.a(r1, r0)
            e.j.a.a.u0.f r0 = r6.m
            if (r0 == 0) goto L_0x008d
            r0.setEnabled(r3)
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.l():void");
    }

    public final void m() {
        boolean z;
        if (e() && this.D) {
            boolean d2 = d();
            View view = this.f2588e;
            int i2 = 8;
            boolean z2 = true;
            if (view != null) {
                z = (d2 && view.isFocused()) | false;
                this.f2588e.setVisibility(d2 ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f2589f;
            if (view2 != null) {
                if (d2 || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f2589f;
                if (d2) {
                    i2 = 0;
                }
                view3.setVisibility(i2);
            }
            if (z) {
                h();
            }
        }
    }

    public final void n() {
        long j;
        long j2;
        long j3;
        int i2;
        long j4;
        g0.c cVar;
        if (e() && this.D) {
            w wVar = this.z;
            long j5 = 0;
            boolean z = true;
            if (wVar != null) {
                g0 p = wVar.p();
                if (!p.c()) {
                    int h2 = this.z.h();
                    int i3 = this.F ? 0 : h2;
                    int b2 = this.F ? p.b() - 1 : h2;
                    j4 = 0;
                    j3 = 0;
                    i2 = 0;
                    while (true) {
                        if (i3 > b2) {
                            break;
                        }
                        if (i3 == h2) {
                            j3 = d.b(j4);
                        }
                        p.a(i3, this.q);
                        g0.c cVar2 = this.q;
                        if (cVar2.f8916f == -9223372036854775807L) {
                            e.j.a.a.w0.e.b(this.F ^ z);
                            break;
                        }
                        int i4 = cVar2.f8913c;
                        while (true) {
                            cVar = this.q;
                            if (i4 <= cVar.f8914d) {
                                p.a(i4, this.p);
                                int a2 = this.p.a();
                                int i5 = i2;
                                for (int i6 = 0; i6 < a2; i6++) {
                                    long b3 = this.p.b(i6);
                                    if (b3 == Long.MIN_VALUE) {
                                        h2 = h2;
                                        long j6 = this.p.f8908c;
                                        if (j6 != -9223372036854775807L) {
                                            b3 = j6;
                                        }
                                    } else {
                                        h2 = h2;
                                    }
                                    long f2 = b3 + this.p.f();
                                    if (f2 >= 0 && f2 <= this.q.f8916f) {
                                        long[] jArr = this.N;
                                        if (i5 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.N = Arrays.copyOf(this.N, length);
                                            this.O = Arrays.copyOf(this.O, length);
                                        }
                                        this.N[i5] = d.b(j4 + f2);
                                        this.O[i5] = this.p.d(i6);
                                        i5++;
                                    }
                                }
                                i4++;
                                i2 = i5;
                            }
                        }
                        j4 += cVar.f8916f;
                        i3++;
                        h2 = h2;
                        z = true;
                    }
                } else {
                    j4 = 0;
                    j3 = 0;
                    i2 = 0;
                }
                j5 = d.b(j4);
                j2 = this.z.j() + j3;
                j = this.z.s() + j3;
                if (this.m != null) {
                    int length2 = this.P.length;
                    int i7 = i2 + length2;
                    long[] jArr2 = this.N;
                    if (i7 > jArr2.length) {
                        this.N = Arrays.copyOf(jArr2, i7);
                        this.O = Arrays.copyOf(this.O, i7);
                    }
                    System.arraycopy(this.P, 0, this.N, i2, length2);
                    System.arraycopy(this.Q, 0, this.O, i2, length2);
                    this.m.setAdGroupTimesMs(this.N, this.O, i7);
                }
            } else {
                j2 = 0;
                j = 0;
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setText(i0.a(this.n, this.o, j5));
            }
            TextView textView2 = this.l;
            if (textView2 != null && !this.G) {
                textView2.setText(i0.a(this.n, this.o, j2));
            }
            f fVar = this.m;
            if (fVar != null) {
                fVar.setPosition(j2);
                this.m.setBufferedPosition(j);
                this.m.setDuration(j5);
            }
            removeCallbacks(this.r);
            w wVar2 = this.z;
            int playbackState = wVar2 == null ? 1 : wVar2.getPlaybackState();
            if (!(playbackState == 1 || playbackState == 4)) {
                long j7 = 1000;
                if (this.z.e() && playbackState == 3) {
                    float f3 = this.z.b().f10621a;
                    if (f3 > 0.1f) {
                        if (f3 <= 5.0f) {
                            long max = 1000 / Math.max(1, Math.round(1.0f / f3));
                            j7 = max - (j2 % max);
                            if (j7 < max / 5) {
                                j7 += max;
                            }
                            if (f3 != 1.0f) {
                                j7 = ((float) j7) / f3;
                            }
                        } else {
                            j7 = 200;
                        }
                    }
                }
                postDelayed(this.r, j7);
            }
        }
    }

    public final void o() {
        ImageView imageView;
        if (e() && this.D && (imageView = this.f2592i) != null) {
            if (this.K == 0) {
                imageView.setVisibility(8);
            } else if (this.z == null) {
                a(false, (View) imageView);
            } else {
                a(true, (View) imageView);
                int repeatMode = this.z.getRepeatMode();
                if (repeatMode == 0) {
                    this.f2592i.setImageDrawable(this.t);
                    this.f2592i.setContentDescription(this.w);
                } else if (repeatMode == 1) {
                    this.f2592i.setImageDrawable(this.u);
                    this.f2592i.setContentDescription(this.x);
                } else if (repeatMode == 2) {
                    this.f2592i.setImageDrawable(this.v);
                    this.f2592i.setContentDescription(this.y);
                }
                this.f2592i.setVisibility(0);
            }
        }
    }

    public final void p() {
        View view;
        if (e() && this.D && (view = this.j) != null) {
            if (!this.L) {
                view.setVisibility(8);
                return;
            }
            w wVar = this.z;
            if (wVar == null) {
                a(false, view);
                return;
            }
            view.setAlpha(wVar.r() ? 1.0f : 0.3f);
            this.j.setEnabled(true);
            this.j.setVisibility(0);
        }
    }

    public final void q() {
        w wVar = this.z;
        if (wVar != null) {
            this.F = this.E && a(wVar.p(), this.q);
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        super(context, attributeSet, i2);
        int i3 = R$layout.exo_player_control_view;
        this.H = 5000;
        this.I = 15000;
        this.J = 5000;
        this.K = 0;
        this.M = -9223372036854775807L;
        this.L = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.PlayerControlView, 0, 0);
            try {
                this.H = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_rewind_increment, this.H);
                this.I = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_fastforward_increment, this.I);
                this.J = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_show_timeout, this.J);
                i3 = obtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_controller_layout_id, i3);
                this.K = a(obtainStyledAttributes, this.K);
                this.L = obtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_shuffle_button, this.L);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.p = new g0.b();
        this.q = new g0.c();
        this.n = new StringBuilder();
        this.o = new Formatter(this.n, Locale.getDefault());
        this.N = new long[0];
        this.O = new boolean[0];
        this.P = new long[0];
        this.Q = new boolean[0];
        this.f2585b = new b();
        this.A = new e.j.a.a.f();
        this.r = new Runnable() { // from class: e.j.a.a.u0.c
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.n();
            }
        };
        this.s = new Runnable() { // from class: e.j.a.a.u0.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.b();
            }
        };
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(262144);
        this.k = (TextView) findViewById(R$id.exo_duration);
        this.l = (TextView) findViewById(R$id.exo_position);
        this.m = (f) findViewById(R$id.exo_progress);
        f fVar = this.m;
        if (fVar != null) {
            fVar.addListener(this.f2585b);
        }
        this.f2588e = findViewById(R$id.exo_play);
        View view = this.f2588e;
        if (view != null) {
            view.setOnClickListener(this.f2585b);
        }
        this.f2589f = findViewById(R$id.exo_pause);
        View view2 = this.f2589f;
        if (view2 != null) {
            view2.setOnClickListener(this.f2585b);
        }
        this.f2586c = findViewById(R$id.exo_prev);
        View view3 = this.f2586c;
        if (view3 != null) {
            view3.setOnClickListener(this.f2585b);
        }
        this.f2587d = findViewById(R$id.exo_next);
        View view4 = this.f2587d;
        if (view4 != null) {
            view4.setOnClickListener(this.f2585b);
        }
        this.f2591h = findViewById(R$id.exo_rew);
        View view5 = this.f2591h;
        if (view5 != null) {
            view5.setOnClickListener(this.f2585b);
        }
        this.f2590g = findViewById(R$id.exo_ffwd);
        View view6 = this.f2590g;
        if (view6 != null) {
            view6.setOnClickListener(this.f2585b);
        }
        this.f2592i = (ImageView) findViewById(R$id.exo_repeat_toggle);
        ImageView imageView = this.f2592i;
        if (imageView != null) {
            imageView.setOnClickListener(this.f2585b);
        }
        this.j = findViewById(R$id.exo_shuffle);
        View view7 = this.j;
        if (view7 != null) {
            view7.setOnClickListener(this.f2585b);
        }
        Resources resources = context.getResources();
        this.t = resources.getDrawable(R$drawable.exo_controls_repeat_off);
        this.u = resources.getDrawable(R$drawable.exo_controls_repeat_one);
        this.v = resources.getDrawable(R$drawable.exo_controls_repeat_all);
        this.w = resources.getString(R$string.exo_controls_repeat_off_description);
        this.x = resources.getString(R$string.exo_controls_repeat_one_description);
        this.y = resources.getString(R$string.exo_controls_repeat_all_description);
    }

    public static int a(TypedArray typedArray, int i2) {
        return typedArray.getInt(R$styleable.PlayerControlView_repeat_toggle_modes, i2);
    }

    public final void a(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.3f);
            view.setVisibility(0);
        }
    }

    public final void a() {
        if (this.I > 0) {
            long duration = this.z.getDuration();
            long currentPosition = this.z.getCurrentPosition() + this.I;
            if (duration != -9223372036854775807L) {
                currentPosition = Math.min(currentPosition, duration);
            }
            a(currentPosition);
        }
    }

    public final void b(long j) {
        int i2;
        g0 p = this.z.p();
        if (this.F && !p.c()) {
            int b2 = p.b();
            i2 = 0;
            while (true) {
                long c2 = p.a(i2, this.q).c();
                if (j < c2) {
                    break;
                } else if (i2 == b2 - 1) {
                    j = c2;
                    break;
                } else {
                    j -= c2;
                    i2++;
                }
            }
        } else {
            i2 = this.z.h();
        }
        a(i2, j);
    }

    public final void a(long j) {
        a(this.z.h(), j);
    }

    public final void a(int i2, long j) {
        if (!this.A.a(this.z, i2, j)) {
            n();
        }
    }

    public boolean a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.z == null || !a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                a();
            } else if (keyCode == 89) {
                i();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 85) {
                    e eVar = this.A;
                    w wVar = this.z;
                    eVar.b(wVar, !wVar.e());
                } else if (keyCode == 87) {
                    f();
                } else if (keyCode == 88) {
                    g();
                } else if (keyCode == 126) {
                    this.A.b(this.z, true);
                } else if (keyCode == 127) {
                    this.A.b(this.z, false);
                }
            }
        }
        return true;
    }

    public static boolean a(g0 g0Var, g0.c cVar) {
        if (g0Var.b() > 100) {
            return false;
        }
        int b2 = g0Var.b();
        for (int i2 = 0; i2 < b2; i2++) {
            if (g0Var.a(i2, cVar).f8916f == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }
}
