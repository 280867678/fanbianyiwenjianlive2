package com.google.android.exoplayer2.p013ui;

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
import com.google.android.exoplayer2.p013ui.PlayerControlView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.C4650x;
import p067e.p170j.p171a.p172a.ControlDispatcher;
import p067e.p170j.p171a.p172a.DefaultControlDispatcher;
import p067e.p170j.p171a.p172a.ExoPlayerLibraryInfo;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.PlaybackPreparer;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p215u0.TimeBar;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.RepeatModeUtil;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: A */
    public ControlDispatcher f3635A;

    /* renamed from: B */
    public AbstractC1498c f3636B;
    @Nullable

    /* renamed from: C */
    public PlaybackPreparer f3637C;

    /* renamed from: D */
    public boolean f3638D;

    /* renamed from: E */
    public boolean f3639E;

    /* renamed from: F */
    public boolean f3640F;

    /* renamed from: G */
    public boolean f3641G;

    /* renamed from: H */
    public int f3642H;

    /* renamed from: I */
    public int f3643I;

    /* renamed from: J */
    public int f3644J;

    /* renamed from: K */
    public int f3645K;

    /* renamed from: L */
    public boolean f3646L;

    /* renamed from: M */
    public long f3647M;

    /* renamed from: N */
    public long[] f3648N;

    /* renamed from: O */
    public boolean[] f3649O;

    /* renamed from: P */
    public long[] f3650P;

    /* renamed from: Q */
    public boolean[] f3651Q;

    /* renamed from: b */
    public final View$OnClickListenerC1497b f3652b;

    /* renamed from: c */
    public final View f3653c;

    /* renamed from: d */
    public final View f3654d;

    /* renamed from: e */
    public final View f3655e;

    /* renamed from: f */
    public final View f3656f;

    /* renamed from: g */
    public final View f3657g;

    /* renamed from: h */
    public final View f3658h;

    /* renamed from: i */
    public final ImageView f3659i;

    /* renamed from: j */
    public final View f3660j;

    /* renamed from: k */
    public final TextView f3661k;

    /* renamed from: l */
    public final TextView f3662l;

    /* renamed from: m */
    public final TimeBar f3663m;

    /* renamed from: n */
    public final StringBuilder f3664n;

    /* renamed from: o */
    public final Formatter f3665o;

    /* renamed from: p */
    public final Timeline.C4352b f3666p;

    /* renamed from: q */
    public final Timeline.C4353c f3667q;

    /* renamed from: r */
    public final Runnable f3668r;

    /* renamed from: s */
    public final Runnable f3669s;

    /* renamed from: t */
    public final Drawable f3670t;

    /* renamed from: u */
    public final Drawable f3671u;

    /* renamed from: v */
    public final Drawable f3672v;

    /* renamed from: w */
    public final String f3673w;

    /* renamed from: x */
    public final String f3674x;

    /* renamed from: y */
    public final String f3675y;

    /* renamed from: z */
    public Player f3676z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$c */
    /* loaded from: classes.dex */
    public interface AbstractC1498c {
        /* renamed from: a */
        void m18959a(int i);
    }

    static {
        ExoPlayerLibraryInfo.m7788a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static boolean m19010a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m19006a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f3669s);
        } else if (motionEvent.getAction() == 1) {
            m18997c();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Player getPlayer() {
        return this.f3676z;
    }

    public int getRepeatToggleModes() {
        return this.f3645K;
    }

    public boolean getShowShuffleButton() {
        return this.f3646L;
    }

    public int getShowTimeoutMs() {
        return this.f3644J;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3638D = true;
        long j = this.f3647M;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m19000b();
            } else {
                postDelayed(this.f3669s, uptimeMillis);
            }
        } else if (m18993e()) {
            m18997c();
        }
        m18981k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3638D = false;
        removeCallbacks(this.f3668r);
        removeCallbacks(this.f3669s);
    }

    public void setControlDispatcher(@Nullable ControlDispatcher eVar) {
        if (eVar == null) {
            eVar = new DefaultControlDispatcher();
        }
        this.f3635A = eVar;
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.f3650P = new long[0];
            this.f3651Q = new boolean[0];
        } else {
            if (jArr.length == zArr.length) {
                z = true;
            }
            Assertions.m6343a(z);
            this.f3650P = jArr;
            this.f3651Q = zArr;
        }
        m18975n();
    }

    public void setFastForwardIncrementMs(int i) {
        this.f3643I = i;
        m18979l();
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer vVar) {
        this.f3637C = vVar;
    }

    public void setPlayer(@Nullable Player wVar) {
        boolean z = true;
        Assertions.m6341b(Looper.myLooper() == Looper.getMainLooper());
        if (!(wVar == null || wVar.mo6374q() == Looper.getMainLooper())) {
            z = false;
        }
        Assertions.m6343a(z);
        Player wVar2 = this.f3676z;
        if (wVar2 != wVar) {
            if (wVar2 != null) {
                wVar2.mo6391b(this.f3652b);
            }
            this.f3676z = wVar;
            if (wVar != null) {
                wVar.mo6394a(this.f3652b);
            }
            m18981k();
        }
    }

    public void setRepeatToggleModes(int i) {
        this.f3645K = i;
        Player wVar = this.f3676z;
        if (wVar != null) {
            int repeatMode = wVar.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.f3635A.mo8805a(this.f3676z, 0);
            } else if (i == 1 && repeatMode == 2) {
                this.f3635A.mo8805a(this.f3676z, 1);
            } else if (i == 2 && repeatMode == 1) {
                this.f3635A.mo8805a(this.f3676z, 2);
            }
        }
        m18973o();
    }

    public void setRewindIncrementMs(int i) {
        this.f3642H = i;
        m18979l();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f3639E = z;
        m18969q();
    }

    public void setShowShuffleButton(boolean z) {
        this.f3646L = z;
        m18971p();
    }

    public void setShowTimeoutMs(int i) {
        this.f3644J = i;
        if (m18993e()) {
            m18997c();
        }
    }

    public void setVisibilityListener(AbstractC1498c cVar) {
        this.f3636B = cVar;
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$b */
    /* loaded from: classes.dex */
    public final class View$OnClickListenerC1497b implements Player.AbstractC4632b, TimeBar.AbstractC4610a, View.OnClickListener {
        public View$OnClickListenerC1497b() {
        }

        @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar.AbstractC4610a
        /* renamed from: a */
        public void mo6612a(TimeBar fVar, long j) {
            if (PlayerControlView.this.f3662l != null) {
                PlayerControlView.this.f3662l.setText(C4643i0.m6258a(PlayerControlView.this.f3664n, PlayerControlView.this.f3665o, j));
            }
        }

        @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar.AbstractC4610a
        /* renamed from: b */
        public void mo6610b(TimeBar fVar, long j) {
            PlayerControlView.this.f3641G = true;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.this.f3676z == null) {
                return;
            }
            if (PlayerControlView.this.f3654d == view) {
                PlayerControlView.this.m18991f();
            } else if (PlayerControlView.this.f3653c == view) {
                PlayerControlView.this.m18989g();
            } else if (PlayerControlView.this.f3657g == view) {
                PlayerControlView.this.m19011a();
            } else if (PlayerControlView.this.f3658h == view) {
                PlayerControlView.this.m18985i();
            } else if (PlayerControlView.this.f3655e == view) {
                if (PlayerControlView.this.f3676z.getPlaybackState() == 1) {
                    if (PlayerControlView.this.f3637C != null) {
                        PlayerControlView.this.f3637C.m6588a();
                    }
                } else if (PlayerControlView.this.f3676z.getPlaybackState() == 4) {
                    PlayerControlView.this.f3635A.mo8804a(PlayerControlView.this.f3676z, PlayerControlView.this.f3676z.mo6383h(), -9223372036854775807L);
                }
                PlayerControlView.this.f3635A.mo8802b(PlayerControlView.this.f3676z, true);
            } else if (PlayerControlView.this.f3656f == view) {
                PlayerControlView.this.f3635A.mo8802b(PlayerControlView.this.f3676z, false);
            } else if (PlayerControlView.this.f3659i == view) {
                PlayerControlView.this.f3635A.mo8805a(PlayerControlView.this.f3676z, RepeatModeUtil.m6079a(PlayerControlView.this.f3676z.getRepeatMode(), PlayerControlView.this.f3645K));
            } else if (PlayerControlView.this.f3660j == view) {
                PlayerControlView.this.f3635A.mo8803a(PlayerControlView.this.f3676z, true ^ PlayerControlView.this.f3676z.mo6373r());
            }
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C4650x.m6070a(this, z);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters uVar) {
            C4650x.m6071a(this, uVar);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            C4650x.m6074a(this, exoPlaybackException);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onPlayerStateChanged(boolean z, int i) {
            PlayerControlView.this.m18977m();
            PlayerControlView.this.m18975n();
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onPositionDiscontinuity(int i) {
            PlayerControlView.this.m18979l();
            PlayerControlView.this.m18975n();
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onRepeatModeChanged(int i) {
            PlayerControlView.this.m18973o();
            PlayerControlView.this.m18979l();
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onSeekProcessed() {
            C4650x.m6076a(this);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onShuffleModeEnabledChanged(boolean z) {
            PlayerControlView.this.m18971p();
            PlayerControlView.this.m18979l();
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onTimelineChanged(Timeline g0Var, @Nullable Object obj, int i) {
            PlayerControlView.this.m18979l();
            PlayerControlView.this.m18969q();
            PlayerControlView.this.m18975n();
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
            C4650x.m6073a(this, trackGroupArray, gVar);
        }

        @Override // p067e.p170j.p171a.p172a.p215u0.TimeBar.AbstractC4610a
        /* renamed from: a */
        public void mo6611a(TimeBar fVar, long j, boolean z) {
            PlayerControlView.this.f3641G = false;
            if (!z && PlayerControlView.this.f3676z != null) {
                PlayerControlView.this.m18999b(j);
            }
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m19000b() {
        if (m18993e()) {
            setVisibility(8);
            AbstractC1498c cVar = this.f3636B;
            if (cVar != null) {
                cVar.m18959a(getVisibility());
            }
            removeCallbacks(this.f3668r);
            removeCallbacks(this.f3669s);
            this.f3647M = -9223372036854775807L;
        }
    }

    /* renamed from: c */
    public final void m18997c() {
        removeCallbacks(this.f3669s);
        if (this.f3644J > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f3644J;
            this.f3647M = uptimeMillis + i;
            if (this.f3638D) {
                postDelayed(this.f3669s, i);
                return;
            }
            return;
        }
        this.f3647M = -9223372036854775807L;
    }

    /* renamed from: d */
    public final boolean m18995d() {
        Player wVar = this.f3676z;
        return (wVar == null || wVar.getPlaybackState() == 4 || this.f3676z.getPlaybackState() == 1 || !this.f3676z.mo6386e()) ? false : true;
    }

    /* renamed from: e */
    public boolean m18993e() {
        return getVisibility() == 0;
    }

    /* renamed from: f */
    public final void m18991f() {
        Timeline p = this.f3676z.mo6375p();
        if (!p.m8757c() && !this.f3676z.mo6389c()) {
            int h = this.f3676z.mo6383h();
            int n = this.f3676z.mo6377n();
            if (n != -1) {
                m19009a(n, -9223372036854775807L);
            } else if (p.m8762a(h, this.f3667q).f13419b) {
                m19009a(h, -9223372036854775807L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        if (r1.f13418a == false) goto L_0x003f;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18989g() {
        /*
            r6 = this;
            e.j.a.a.w r0 = r6.f3676z
            e.j.a.a.g0 r0 = r0.mo6375p()
            boolean r1 = r0.m8757c()
            if (r1 != 0) goto L_0x004d
            e.j.a.a.w r1 = r6.f3676z
            boolean r1 = r1.mo6389c()
            if (r1 == 0) goto L_0x0015
            goto L_0x004d
        L_0x0015:
            e.j.a.a.w r1 = r6.f3676z
            int r1 = r1.mo6383h()
            e.j.a.a.g0$c r2 = r6.f3667q
            r0.m8762a(r1, r2)
            e.j.a.a.w r0 = r6.f3676z
            int r0 = r0.mo6380k()
            r1 = -1
            if (r0 == r1) goto L_0x0048
            e.j.a.a.w r1 = r6.f3676z
            long r1 = r1.getCurrentPosition()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x003f
            e.j.a.a.g0$c r1 = r6.f3667q
            boolean r2 = r1.f13419b
            if (r2 == 0) goto L_0x0048
            boolean r1 = r1.f13418a
            if (r1 != 0) goto L_0x0048
        L_0x003f:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.m19009a(r0, r1)
            goto L_0x004d
        L_0x0048:
            r0 = 0
            r6.m19008a(r0)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p013ui.PlayerControlView.m18989g():void");
    }

    /* renamed from: h */
    public final void m18987h() {
        View view;
        View view2;
        boolean d = m18995d();
        if (!d && (view2 = this.f3655e) != null) {
            view2.requestFocus();
        } else if (d && (view = this.f3656f) != null) {
            view.requestFocus();
        }
    }

    /* renamed from: i */
    public final void m18985i() {
        if (this.f3642H > 0) {
            m19008a(Math.max(this.f3676z.getCurrentPosition() - this.f3642H, 0L));
        }
    }

    /* renamed from: j */
    public void m18983j() {
        if (!m18993e()) {
            setVisibility(0);
            AbstractC1498c cVar = this.f3636B;
            if (cVar != null) {
                cVar.m18959a(getVisibility());
            }
            m18981k();
            m18987h();
        }
        m18997c();
    }

    /* renamed from: k */
    public final void m18981k() {
        m18977m();
        m18979l();
        m18973o();
        m18971p();
        m18975n();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18979l() {
        /*
            r6 = this;
            boolean r0 = r6.m18993e()
            if (r0 == 0) goto L_0x008d
            boolean r0 = r6.f3638D
            if (r0 != 0) goto L_0x000c
            goto L_0x008d
        L_0x000c:
            e.j.a.a.w r0 = r6.f3676z
            if (r0 == 0) goto L_0x0015
            e.j.a.a.g0 r0 = r0.mo6375p()
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0022
            boolean r3 = r0.m8757c()
            if (r3 != 0) goto L_0x0022
            r3 = 1
            goto L_0x0023
        L_0x0022:
            r3 = 0
        L_0x0023:
            if (r3 == 0) goto L_0x005e
            e.j.a.a.w r3 = r6.f3676z
            boolean r3 = r3.mo6389c()
            if (r3 != 0) goto L_0x005e
            e.j.a.a.w r3 = r6.f3676z
            int r3 = r3.mo6383h()
            e.j.a.a.g0$c r4 = r6.f3667q
            r0.m8762a(r3, r4)
            e.j.a.a.g0$c r0 = r6.f3667q
            boolean r3 = r0.f13418a
            if (r3 != 0) goto L_0x004d
            boolean r0 = r0.f13419b
            if (r0 == 0) goto L_0x004d
            e.j.a.a.w r0 = r6.f3676z
            boolean r0 = r0.hasPrevious()
            if (r0 == 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r0 = 0
            goto L_0x004e
        L_0x004d:
            r0 = 1
        L_0x004e:
            e.j.a.a.g0$c r4 = r6.f3667q
            boolean r4 = r4.f13419b
            if (r4 != 0) goto L_0x005c
            e.j.a.a.w r4 = r6.f3676z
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
            android.view.View r5 = r6.f3653c
            r6.m19001a(r0, r5)
            android.view.View r0 = r6.f3654d
            r6.m19001a(r4, r0)
            int r0 = r6.f3643I
            if (r0 <= 0) goto L_0x0073
            if (r3 == 0) goto L_0x0073
            r0 = 1
            goto L_0x0074
        L_0x0073:
            r0 = 0
        L_0x0074:
            android.view.View r4 = r6.f3657g
            r6.m19001a(r0, r4)
            int r0 = r6.f3642H
            if (r0 <= 0) goto L_0x0080
            if (r3 == 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r1 = 0
        L_0x0081:
            android.view.View r0 = r6.f3658h
            r6.m19001a(r1, r0)
            e.j.a.a.u0.f r0 = r6.f3663m
            if (r0 == 0) goto L_0x008d
            r0.setEnabled(r3)
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p013ui.PlayerControlView.m18979l():void");
    }

    /* renamed from: m */
    public final void m18977m() {
        boolean z;
        if (m18993e() && this.f3638D) {
            boolean d = m18995d();
            View view = this.f3655e;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (d && view.isFocused()) | false;
                this.f3655e.setVisibility(d ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f3656f;
            if (view2 != null) {
                if (d || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f3656f;
                if (d) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                m18987h();
            }
        }
    }

    /* renamed from: n */
    public final void m18975n() {
        long j;
        long j2;
        long j3;
        int i;
        long j4;
        Timeline.C4353c cVar;
        if (m18993e() && this.f3638D) {
            Player wVar = this.f3676z;
            long j5 = 0;
            boolean z = true;
            if (wVar != null) {
                Timeline p = wVar.mo6375p();
                if (!p.m8757c()) {
                    int h = this.f3676z.mo6383h();
                    int i2 = this.f3640F ? 0 : h;
                    int b = this.f3640F ? p.mo7036b() - 1 : h;
                    j4 = 0;
                    j3 = 0;
                    i = 0;
                    while (true) {
                        if (i2 > b) {
                            break;
                        }
                        if (i2 == h) {
                            j3 = C.m8806b(j4);
                        }
                        p.m8762a(i2, this.f3667q);
                        Timeline.C4353c cVar2 = this.f3667q;
                        if (cVar2.f13423f == -9223372036854775807L) {
                            Assertions.m6341b(this.f3640F ^ z);
                            break;
                        }
                        int i3 = cVar2.f13420c;
                        while (true) {
                            cVar = this.f3667q;
                            if (i3 <= cVar.f13421d) {
                                p.m8764a(i3, this.f3666p);
                                int a = this.f3666p.m8756a();
                                int i4 = i;
                                for (int i5 = 0; i5 < a; i5++) {
                                    long b2 = this.f3666p.m8749b(i5);
                                    if (b2 == Long.MIN_VALUE) {
                                        h = h;
                                        long j6 = this.f3666p.f13415c;
                                        if (j6 != -9223372036854775807L) {
                                            b2 = j6;
                                        }
                                    } else {
                                        h = h;
                                    }
                                    long f = b2 + this.f3666p.m8740f();
                                    if (f >= 0 && f <= this.f3667q.f13423f) {
                                        long[] jArr = this.f3648N;
                                        if (i4 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.f3648N = Arrays.copyOf(this.f3648N, length);
                                            this.f3649O = Arrays.copyOf(this.f3649O, length);
                                        }
                                        this.f3648N[i4] = C.m8806b(j4 + f);
                                        this.f3649O[i4] = this.f3666p.m8742d(i5);
                                        i4++;
                                    }
                                }
                                i3++;
                                i = i4;
                            }
                        }
                        j4 += cVar.f13423f;
                        i2++;
                        h = h;
                        z = true;
                    }
                } else {
                    j4 = 0;
                    j3 = 0;
                    i = 0;
                }
                j5 = C.m8806b(j4);
                j2 = this.f3676z.mo6381j() + j3;
                j = this.f3676z.mo6372s() + j3;
                if (this.f3663m != null) {
                    int length2 = this.f3650P.length;
                    int i6 = i + length2;
                    long[] jArr2 = this.f3648N;
                    if (i6 > jArr2.length) {
                        this.f3648N = Arrays.copyOf(jArr2, i6);
                        this.f3649O = Arrays.copyOf(this.f3649O, i6);
                    }
                    System.arraycopy(this.f3650P, 0, this.f3648N, i, length2);
                    System.arraycopy(this.f3651Q, 0, this.f3649O, i, length2);
                    this.f3663m.setAdGroupTimesMs(this.f3648N, this.f3649O, i6);
                }
            } else {
                j2 = 0;
                j = 0;
            }
            TextView textView = this.f3661k;
            if (textView != null) {
                textView.setText(C4643i0.m6258a(this.f3664n, this.f3665o, j5));
            }
            TextView textView2 = this.f3662l;
            if (textView2 != null && !this.f3641G) {
                textView2.setText(C4643i0.m6258a(this.f3664n, this.f3665o, j2));
            }
            TimeBar fVar = this.f3663m;
            if (fVar != null) {
                fVar.setPosition(j2);
                this.f3663m.setBufferedPosition(j);
                this.f3663m.setDuration(j5);
            }
            removeCallbacks(this.f3668r);
            Player wVar2 = this.f3676z;
            int playbackState = wVar2 == null ? 1 : wVar2.getPlaybackState();
            if (!(playbackState == 1 || playbackState == 4)) {
                long j7 = 1000;
                if (this.f3676z.mo6386e() && playbackState == 3) {
                    float f2 = this.f3676z.mo6392b().f16113a;
                    if (f2 > 0.1f) {
                        if (f2 <= 5.0f) {
                            long max = 1000 / Math.max(1, Math.round(1.0f / f2));
                            j7 = max - (j2 % max);
                            if (j7 < max / 5) {
                                j7 += max;
                            }
                            if (f2 != 1.0f) {
                                j7 = ((float) j7) / f2;
                            }
                        } else {
                            j7 = 200;
                        }
                    }
                }
                postDelayed(this.f3668r, j7);
            }
        }
    }

    /* renamed from: o */
    public final void m18973o() {
        ImageView imageView;
        if (m18993e() && this.f3638D && (imageView = this.f3659i) != null) {
            if (this.f3645K == 0) {
                imageView.setVisibility(8);
            } else if (this.f3676z == null) {
                m19001a(false, (View) imageView);
            } else {
                m19001a(true, (View) imageView);
                int repeatMode = this.f3676z.getRepeatMode();
                if (repeatMode == 0) {
                    this.f3659i.setImageDrawable(this.f3670t);
                    this.f3659i.setContentDescription(this.f3673w);
                } else if (repeatMode == 1) {
                    this.f3659i.setImageDrawable(this.f3671u);
                    this.f3659i.setContentDescription(this.f3674x);
                } else if (repeatMode == 2) {
                    this.f3659i.setImageDrawable(this.f3672v);
                    this.f3659i.setContentDescription(this.f3675y);
                }
                this.f3659i.setVisibility(0);
            }
        }
    }

    /* renamed from: p */
    public final void m18971p() {
        View view;
        if (m18993e() && this.f3638D && (view = this.f3660j) != null) {
            if (!this.f3646L) {
                view.setVisibility(8);
                return;
            }
            Player wVar = this.f3676z;
            if (wVar == null) {
                m19001a(false, view);
                return;
            }
            view.setAlpha(wVar.mo6373r() ? 1.0f : 0.3f);
            this.f3660j.setEnabled(true);
            this.f3660j.setVisibility(0);
        }
    }

    /* renamed from: q */
    public final void m18969q() {
        Player wVar = this.f3676z;
        if (wVar != null) {
            this.f3640F = this.f3639E && m19002a(wVar.mo6375p(), this.f3667q);
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        int i2 = R$layout.exo_player_control_view;
        this.f3642H = 5000;
        this.f3643I = 15000;
        this.f3644J = 5000;
        this.f3645K = 0;
        this.f3647M = -9223372036854775807L;
        this.f3646L = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.PlayerControlView, 0, 0);
            try {
                this.f3642H = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_rewind_increment, this.f3642H);
                this.f3643I = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_fastforward_increment, this.f3643I);
                this.f3644J = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_show_timeout, this.f3644J);
                i2 = obtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_controller_layout_id, i2);
                this.f3645K = m19007a(obtainStyledAttributes, this.f3645K);
                this.f3646L = obtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_shuffle_button, this.f3646L);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f3666p = new Timeline.C4352b();
        this.f3667q = new Timeline.C4353c();
        this.f3664n = new StringBuilder();
        this.f3665o = new Formatter(this.f3664n, Locale.getDefault());
        this.f3648N = new long[0];
        this.f3649O = new boolean[0];
        this.f3650P = new long[0];
        this.f3651Q = new boolean[0];
        this.f3652b = new View$OnClickListenerC1497b();
        this.f3635A = new DefaultControlDispatcher();
        this.f3668r = new Runnable() { // from class: e.j.a.a.u0.c
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m18975n();
            }
        };
        this.f3669s = new Runnable() { // from class: e.j.a.a.u0.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m19000b();
            }
        };
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        this.f3661k = (TextView) findViewById(R$id.exo_duration);
        this.f3662l = (TextView) findViewById(R$id.exo_position);
        this.f3663m = (TimeBar) findViewById(R$id.exo_progress);
        TimeBar fVar = this.f3663m;
        if (fVar != null) {
            fVar.addListener(this.f3652b);
        }
        this.f3655e = findViewById(R$id.exo_play);
        View view = this.f3655e;
        if (view != null) {
            view.setOnClickListener(this.f3652b);
        }
        this.f3656f = findViewById(R$id.exo_pause);
        View view2 = this.f3656f;
        if (view2 != null) {
            view2.setOnClickListener(this.f3652b);
        }
        this.f3653c = findViewById(R$id.exo_prev);
        View view3 = this.f3653c;
        if (view3 != null) {
            view3.setOnClickListener(this.f3652b);
        }
        this.f3654d = findViewById(R$id.exo_next);
        View view4 = this.f3654d;
        if (view4 != null) {
            view4.setOnClickListener(this.f3652b);
        }
        this.f3658h = findViewById(R$id.exo_rew);
        View view5 = this.f3658h;
        if (view5 != null) {
            view5.setOnClickListener(this.f3652b);
        }
        this.f3657g = findViewById(R$id.exo_ffwd);
        View view6 = this.f3657g;
        if (view6 != null) {
            view6.setOnClickListener(this.f3652b);
        }
        this.f3659i = (ImageView) findViewById(R$id.exo_repeat_toggle);
        ImageView imageView = this.f3659i;
        if (imageView != null) {
            imageView.setOnClickListener(this.f3652b);
        }
        this.f3660j = findViewById(R$id.exo_shuffle);
        View view7 = this.f3660j;
        if (view7 != null) {
            view7.setOnClickListener(this.f3652b);
        }
        Resources resources = context.getResources();
        this.f3670t = resources.getDrawable(R$drawable.exo_controls_repeat_off);
        this.f3671u = resources.getDrawable(R$drawable.exo_controls_repeat_one);
        this.f3672v = resources.getDrawable(R$drawable.exo_controls_repeat_all);
        this.f3673w = resources.getString(R$string.exo_controls_repeat_off_description);
        this.f3674x = resources.getString(R$string.exo_controls_repeat_one_description);
        this.f3675y = resources.getString(R$string.exo_controls_repeat_all_description);
    }

    /* renamed from: a */
    public static int m19007a(TypedArray typedArray, int i) {
        return typedArray.getInt(R$styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    /* renamed from: a */
    public final void m19001a(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.3f);
            view.setVisibility(0);
        }
    }

    /* renamed from: a */
    public final void m19011a() {
        if (this.f3643I > 0) {
            long duration = this.f3676z.getDuration();
            long currentPosition = this.f3676z.getCurrentPosition() + this.f3643I;
            if (duration != -9223372036854775807L) {
                currentPosition = Math.min(currentPosition, duration);
            }
            m19008a(currentPosition);
        }
    }

    /* renamed from: b */
    public final void m18999b(long j) {
        int i;
        Timeline p = this.f3676z.mo6375p();
        if (this.f3640F && !p.m8757c()) {
            int b = p.mo7036b();
            i = 0;
            while (true) {
                long c = p.m8762a(i, this.f3667q).m8736c();
                if (j < c) {
                    break;
                } else if (i == b - 1) {
                    j = c;
                    break;
                } else {
                    j -= c;
                    i++;
                }
            }
        } else {
            i = this.f3676z.mo6383h();
        }
        m19009a(i, j);
    }

    /* renamed from: a */
    public final void m19008a(long j) {
        m19009a(this.f3676z.mo6383h(), j);
    }

    /* renamed from: a */
    public final void m19009a(int i, long j) {
        if (!this.f3635A.mo8804a(this.f3676z, i, j)) {
            m18975n();
        }
    }

    /* renamed from: a */
    public boolean m19006a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f3676z == null || !m19010a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                m19011a();
            } else if (keyCode == 89) {
                m18985i();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 85) {
                    ControlDispatcher eVar = this.f3635A;
                    Player wVar = this.f3676z;
                    eVar.mo8802b(wVar, !wVar.mo6386e());
                } else if (keyCode == 87) {
                    m18991f();
                } else if (keyCode == 88) {
                    m18989g();
                } else if (keyCode == 126) {
                    this.f3635A.mo8802b(this.f3676z, true);
                } else if (keyCode == 127) {
                    this.f3635A.mo8802b(this.f3676z, false);
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m19002a(Timeline g0Var, Timeline.C4353c cVar) {
        if (g0Var.mo7036b() > 100) {
            return false;
        }
        int b = g0Var.mo7036b();
        for (int i = 0; i < b; i++) {
            if (g0Var.m8762a(i, cVar).f13423f == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }
}
