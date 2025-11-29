package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.t;
import com.google.android.exoplayer2.ui.f;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.b0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {
    public static final int e1 = 15000;
    public static final int f1 = 5000;
    public static final int g1 = 5000;
    public static final int h1 = 0;
    public static final int i1 = 100;
    private static final long j1 = 3000;
    private final StringBuilder A0;
    private final Formatter B0;
    private final a0.b C0;
    private final a0.c D0;
    private final Drawable E0;
    private final Drawable F0;
    private final Drawable G0;
    private final String H0;
    private final String I0;
    private final String J0;
    private Player K0;
    private ControlDispatcher L0;
    private d M0;
    @Nullable
    private t N0;
    private boolean O0;
    private boolean P0;
    private boolean Q0;
    private boolean R0;
    private int S0;
    private int T0;
    private int U0;
    private int V0;
    private boolean W0;
    private long X0;
    private long[] Y0;
    private boolean[] Z0;
    private long[] a1;
    private boolean[] b1;
    private final Runnable c1;
    private final Runnable d1;
    private final c o0;
    private final View p0;
    private final View q0;
    private final View r0;
    private final View s0;
    private final View t0;
    private final View u0;
    private final ImageView v0;
    private final View w0;
    private final TextView x0;
    private final TextView y0;
    private final f z0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerControlView.this.n();
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerControlView.this.a();
        }
    }

    /* loaded from: classes.dex */
    private final class c extends Player.a implements f.a, View.OnClickListener {
        private c() {
        }

        @Override // com.google.android.exoplayer2.ui.f.a
        public void a(f fVar, long j) {
            if (PlayerControlView.this.y0 != null) {
                PlayerControlView.this.y0.setText(b0.a(PlayerControlView.this.A0, PlayerControlView.this.B0, j));
            }
        }

        @Override // com.google.android.exoplayer2.ui.f.a
        public void b(f fVar, long j) {
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.removeCallbacks(playerControlView.d1);
            PlayerControlView.this.R0 = true;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlayerControlView.this.K0 != null) {
                if (PlayerControlView.this.q0 == view) {
                    PlayerControlView.this.g();
                } else if (PlayerControlView.this.p0 == view) {
                    PlayerControlView.this.h();
                } else if (PlayerControlView.this.t0 == view) {
                    PlayerControlView.this.d();
                } else if (PlayerControlView.this.u0 == view) {
                    PlayerControlView.this.j();
                } else if (PlayerControlView.this.r0 == view) {
                    if (PlayerControlView.this.K0.getPlaybackState() == 1) {
                        if (PlayerControlView.this.N0 != null) {
                            PlayerControlView.this.N0.a();
                        }
                    } else if (PlayerControlView.this.K0.getPlaybackState() == 4) {
                        PlayerControlView.this.L0.a(PlayerControlView.this.K0, PlayerControlView.this.K0.n(), C.f4435b);
                    }
                    PlayerControlView.this.L0.c(PlayerControlView.this.K0, true);
                } else if (PlayerControlView.this.s0 == view) {
                    PlayerControlView.this.L0.c(PlayerControlView.this.K0, false);
                } else if (PlayerControlView.this.v0 == view) {
                    PlayerControlView.this.L0.a(PlayerControlView.this.K0, RepeatModeUtil.a(PlayerControlView.this.K0.getRepeatMode(), PlayerControlView.this.V0));
                } else if (PlayerControlView.this.w0 == view) {
                    PlayerControlView.this.L0.b(PlayerControlView.this.K0, true ^ PlayerControlView.this.K0.y());
                }
            }
            PlayerControlView.this.e();
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void onRepeatModeChanged(int i) {
            PlayerControlView.this.o();
            PlayerControlView.this.l();
        }

        /* synthetic */ c(PlayerControlView playerControlView, a aVar) {
            this();
        }

        @Override // com.google.android.exoplayer2.ui.f.a
        public void a(f fVar, long j, boolean z) {
            PlayerControlView.this.R0 = false;
            if (!z && PlayerControlView.this.K0 != null) {
                PlayerControlView.this.b(j);
            }
            PlayerControlView.this.e();
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void b(boolean z) {
            PlayerControlView.this.p();
            PlayerControlView.this.l();
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void b(int i) {
            PlayerControlView.this.l();
            PlayerControlView.this.n();
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void a(boolean z, int i) {
            PlayerControlView.this.m();
            PlayerControlView.this.n();
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void a(a0 a0Var, @Nullable Object obj, int i) {
            PlayerControlView.this.l();
            PlayerControlView.this.q();
            PlayerControlView.this.n();
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(int i);
    }

    static {
        k.a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    private static boolean a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public Player getPlayer() {
        return this.K0;
    }

    public int getRepeatToggleModes() {
        return this.V0;
    }

    public boolean getShowShuffleButton() {
        return this.W0;
    }

    public int getShowTimeoutMs() {
        return this.U0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O0 = true;
        long j = this.X0;
        if (j != C.f4435b) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                a();
            } else {
                postDelayed(this.d1, uptimeMillis);
            }
        } else if (b()) {
            e();
        }
        k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O0 = false;
        removeCallbacks(this.c1);
        removeCallbacks(this.d1);
    }

    public void setControlDispatcher(@Nullable ControlDispatcher cVar) {
        if (cVar == null) {
            cVar = new com.google.android.exoplayer2.d();
        }
        this.L0 = cVar;
    }

    public void setFastForwardIncrementMs(int i) {
        this.T0 = i;
        l();
    }

    public void setPlaybackPreparer(@Nullable t tVar) {
        this.N0 = tVar;
    }

    public void setPlayer(Player player) {
        Player player2 = this.K0;
        if (player2 != player) {
            if (player2 != null) {
                player2.b(this.o0);
            }
            this.K0 = player;
            if (player != null) {
                player.a(this.o0);
            }
            k();
        }
    }

    public void setRepeatToggleModes(int i) {
        this.V0 = i;
        Player player = this.K0;
        if (player != null) {
            int repeatMode = player.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.L0.a(this.K0, 0);
            } else if (i == 1 && repeatMode == 2) {
                this.L0.a(this.K0, 1);
            } else if (i == 2 && repeatMode == 1) {
                this.L0.a(this.K0, 2);
            }
        }
    }

    public void setRewindIncrementMs(int i) {
        this.S0 = i;
        l();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.P0 = z;
        q();
    }

    public void setShowShuffleButton(boolean z) {
        this.W0 = z;
        p();
    }

    public void setShowTimeoutMs(int i) {
        this.U0 = i;
        if (b()) {
            e();
        }
    }

    public void setVisibilityListener(d dVar) {
        this.M0 = dVar;
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.T0 > 0) {
            long duration = this.K0.getDuration();
            long currentPosition = this.K0.getCurrentPosition() + this.T0;
            if (duration != C.f4435b) {
                currentPosition = Math.min(currentPosition, duration);
            }
            a(currentPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        removeCallbacks(this.d1);
        if (this.U0 > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.U0;
            this.X0 = uptimeMillis + i;
            if (this.O0) {
                postDelayed(this.d1, i);
                return;
            }
            return;
        }
        this.X0 = C.f4435b;
    }

    private boolean f() {
        Player player = this.K0;
        return (player == null || player.getPlaybackState() == 4 || this.K0.getPlaybackState() == 1 || !this.K0.e()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        a0 x = this.K0.x();
        if (!x.c()) {
            int n = this.K0.n();
            int v = this.K0.v();
            if (v != -1) {
                a(v, C.f4435b);
            } else if (x.a(n, this.D0, false).e) {
                a(n, C.f4435b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r1.f4451d == false) goto L_0x0037;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r6 = this;
            com.google.android.exoplayer2.Player r0 = r6.K0
            com.google.android.exoplayer2.a0 r0 = r0.x()
            boolean r1 = r0.c()
            if (r1 == 0) goto L_0x000d
            return
        L_0x000d:
            com.google.android.exoplayer2.Player r1 = r6.K0
            int r1 = r1.n()
            com.google.android.exoplayer2.a0$c r2 = r6.D0
            r0.a(r1, r2)
            com.google.android.exoplayer2.Player r0 = r6.K0
            int r0 = r0.r()
            r1 = -1
            if (r0 == r1) goto L_0x0040
            com.google.android.exoplayer2.Player r1 = r6.K0
            long r1 = r1.getCurrentPosition()
            r3 = 3000(0xbb8, double:1.482E-320)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x0037
            com.google.android.exoplayer2.a0$c r1 = r6.D0
            boolean r2 = r1.e
            if (r2 == 0) goto L_0x0040
            boolean r1 = r1.f4451d
            if (r1 != 0) goto L_0x0040
        L_0x0037:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.a(r0, r1)
            goto L_0x0045
        L_0x0040:
            r0 = 0
            r6.a(r0)
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.h():void");
    }

    private void i() {
        View view;
        View view2;
        boolean f = f();
        if (!f && (view2 = this.r0) != null) {
            view2.requestFocus();
        } else if (f && (view = this.s0) != null) {
            view.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.S0 > 0) {
            a(Math.max(this.K0.getCurrentPosition() - this.S0, 0L));
        }
    }

    private void k() {
        m();
        l();
        o();
        p();
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l() {
        /*
            r6 = this;
            boolean r0 = r6.b()
            if (r0 == 0) goto L_0x008e
            boolean r0 = r6.O0
            if (r0 != 0) goto L_0x000c
            goto L_0x008e
        L_0x000c:
            com.google.android.exoplayer2.Player r0 = r6.K0
            if (r0 == 0) goto L_0x0015
            com.google.android.exoplayer2.a0 r0 = r0.x()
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
            if (r3 == 0) goto L_0x005f
            com.google.android.exoplayer2.Player r3 = r6.K0
            boolean r3 = r3.d()
            if (r3 != 0) goto L_0x005f
            com.google.android.exoplayer2.Player r3 = r6.K0
            int r3 = r3.n()
            com.google.android.exoplayer2.a0$c r4 = r6.D0
            r0.a(r3, r4)
            com.google.android.exoplayer2.a0$c r0 = r6.D0
            boolean r3 = r0.f4451d
            r4 = -1
            if (r3 != 0) goto L_0x004e
            boolean r0 = r0.e
            if (r0 == 0) goto L_0x004e
            com.google.android.exoplayer2.Player r0 = r6.K0
            int r0 = r0.r()
            if (r0 == r4) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r0 = 0
            goto L_0x004f
        L_0x004e:
            r0 = 1
        L_0x004f:
            com.google.android.exoplayer2.a0$c r5 = r6.D0
            boolean r5 = r5.e
            if (r5 != 0) goto L_0x005d
            com.google.android.exoplayer2.Player r5 = r6.K0
            int r5 = r5.v()
            if (r5 == r4) goto L_0x0061
        L_0x005d:
            r4 = 1
            goto L_0x0062
        L_0x005f:
            r0 = 0
            r3 = 0
        L_0x0061:
            r4 = 0
        L_0x0062:
            android.view.View r5 = r6.p0
            r6.a(r0, r5)
            android.view.View r0 = r6.q0
            r6.a(r4, r0)
            int r0 = r6.T0
            if (r0 <= 0) goto L_0x0074
            if (r3 == 0) goto L_0x0074
            r0 = 1
            goto L_0x0075
        L_0x0074:
            r0 = 0
        L_0x0075:
            android.view.View r4 = r6.t0
            r6.a(r0, r4)
            int r0 = r6.S0
            if (r0 <= 0) goto L_0x0081
            if (r3 == 0) goto L_0x0081
            goto L_0x0082
        L_0x0081:
            r1 = 0
        L_0x0082:
            android.view.View r0 = r6.u0
            r6.a(r1, r0)
            com.google.android.exoplayer2.ui.f r0 = r6.z0
            if (r0 == 0) goto L_0x008e
            r0.setEnabled(r3)
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.l():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        boolean z;
        if (b() && this.O0) {
            boolean f = f();
            View view = this.r0;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (f && view.isFocused()) | false;
                this.r0.setVisibility(f ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.s0;
            if (view2 != null) {
                if (f || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.s0;
                if (f) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        long j;
        long j2;
        long j3;
        int i;
        long j4;
        a0.c cVar;
        if (b() && this.O0) {
            Player player = this.K0;
            long j5 = 0;
            boolean z = true;
            if (player != null) {
                a0 x = player.x();
                if (!x.c()) {
                    int n = this.K0.n();
                    int i2 = this.Q0 ? 0 : n;
                    int b2 = this.Q0 ? x.b() - 1 : n;
                    j4 = 0;
                    j3 = 0;
                    i = 0;
                    while (true) {
                        if (i2 > b2) {
                            break;
                        }
                        if (i2 == n) {
                            j3 = j4;
                        }
                        x.a(i2, this.D0);
                        a0.c cVar2 = this.D0;
                        if (cVar2.i == C.f4435b) {
                            com.google.android.exoplayer2.util.a.b(this.Q0 ^ z);
                            break;
                        }
                        int i3 = cVar2.f;
                        while (true) {
                            cVar = this.D0;
                            if (i3 <= cVar.g) {
                                x.a(i3, this.C0);
                                int a2 = this.C0.a();
                                int i4 = i;
                                for (int i5 = 0; i5 < a2; i5++) {
                                    long b3 = this.C0.b(i5);
                                    if (b3 == Long.MIN_VALUE) {
                                        n = n;
                                        long j6 = this.C0.f4447d;
                                        if (j6 != C.f4435b) {
                                            b3 = j6;
                                        }
                                    } else {
                                        n = n;
                                    }
                                    long f = b3 + this.C0.f();
                                    if (f >= 0 && f <= this.D0.i) {
                                        long[] jArr = this.Y0;
                                        if (i4 == jArr.length) {
                                            int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                            this.Y0 = Arrays.copyOf(this.Y0, length);
                                            this.Z0 = Arrays.copyOf(this.Z0, length);
                                        }
                                        this.Y0[i4] = C.b(j4 + f);
                                        this.Z0[i4] = this.C0.d(i5);
                                        i4++;
                                    }
                                }
                                i3++;
                                i = i4;
                            }
                        }
                        j4 += cVar.i;
                        i2++;
                        n = n;
                        z = true;
                    }
                } else {
                    j4 = 0;
                    j3 = 0;
                    i = 0;
                }
                j5 = C.b(j4);
                long b4 = C.b(j3);
                if (this.K0.d()) {
                    j2 = b4 + this.K0.q();
                    j = j2;
                } else {
                    j2 = this.K0.getCurrentPosition() + b4;
                    j = b4 + this.K0.t();
                }
                if (this.z0 != null) {
                    int length2 = this.a1.length;
                    int i6 = i + length2;
                    long[] jArr2 = this.Y0;
                    if (i6 > jArr2.length) {
                        this.Y0 = Arrays.copyOf(jArr2, i6);
                        this.Z0 = Arrays.copyOf(this.Z0, i6);
                    }
                    System.arraycopy(this.a1, 0, this.Y0, i, length2);
                    System.arraycopy(this.b1, 0, this.Z0, i, length2);
                    this.z0.a(this.Y0, this.Z0, i6);
                }
            } else {
                j2 = 0;
                j = 0;
            }
            TextView textView = this.x0;
            if (textView != null) {
                textView.setText(b0.a(this.A0, this.B0, j5));
            }
            TextView textView2 = this.y0;
            if (textView2 != null && !this.R0) {
                textView2.setText(b0.a(this.A0, this.B0, j2));
            }
            f fVar = this.z0;
            if (fVar != null) {
                fVar.setPosition(j2);
                this.z0.setBufferedPosition(j);
                this.z0.setDuration(j5);
            }
            removeCallbacks(this.c1);
            Player player2 = this.K0;
            int playbackState = player2 == null ? 1 : player2.getPlaybackState();
            if (!(playbackState == 1 || playbackState == 4)) {
                long j7 = 1000;
                if (this.K0.e() && playbackState == 3) {
                    float f2 = this.K0.c().f5041a;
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
                postDelayed(this.c1, j7);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        ImageView imageView;
        if (b() && this.O0 && (imageView = this.v0) != null) {
            if (this.V0 == 0) {
                imageView.setVisibility(8);
            } else if (this.K0 == null) {
                a(false, (View) imageView);
            } else {
                a(true, (View) imageView);
                int repeatMode = this.K0.getRepeatMode();
                if (repeatMode == 0) {
                    this.v0.setImageDrawable(this.E0);
                    this.v0.setContentDescription(this.H0);
                } else if (repeatMode == 1) {
                    this.v0.setImageDrawable(this.F0);
                    this.v0.setContentDescription(this.I0);
                } else if (repeatMode == 2) {
                    this.v0.setImageDrawable(this.G0);
                    this.v0.setContentDescription(this.J0);
                }
                this.v0.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        View view;
        if (b() && this.O0 && (view = this.w0) != null) {
            if (!this.W0) {
                view.setVisibility(8);
                return;
            }
            Player player = this.K0;
            if (player == null) {
                a(false, view);
                return;
            }
            view.setAlpha(player.y() ? 1.0f : 0.3f);
            this.w0.setEnabled(true);
            this.w0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        Player player = this.K0;
        if (player != null) {
            this.Q0 = this.P0 && a(player.x(), this.D0);
        }
    }

    public boolean b() {
        return getVisibility() == 0;
    }

    public void c() {
        if (!b()) {
            setVisibility(0);
            d dVar = this.M0;
            if (dVar != null) {
                dVar.a(getVisibility());
            }
            k();
            i();
        }
        e();
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        int i;
        a0 x = this.K0.x();
        if (this.Q0 && !x.c()) {
            int b2 = x.b();
            i = 0;
            while (true) {
                long c2 = x.a(i, this.D0).c();
                if (j < c2) {
                    break;
                } else if (i == b2 - 1) {
                    j = c2;
                    break;
                } else {
                    j -= c2;
                    i++;
                }
            }
        } else {
            i = this.K0.n();
        }
        a(i, j);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        this.c1 = new a();
        this.d1 = new b();
        int i2 = R.layout.exo_player_control_view;
        this.S0 = 5000;
        this.T0 = 15000;
        this.U0 = 5000;
        this.V0 = 0;
        this.X0 = C.f4435b;
        this.W0 = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.PlayerControlView, 0, 0);
            try {
                this.S0 = obtainStyledAttributes.getInt(R.styleable.PlayerControlView_rewind_increment, this.S0);
                this.T0 = obtainStyledAttributes.getInt(R.styleable.PlayerControlView_fastforward_increment, this.T0);
                this.U0 = obtainStyledAttributes.getInt(R.styleable.PlayerControlView_show_timeout, this.U0);
                i2 = obtainStyledAttributes.getResourceId(R.styleable.PlayerControlView_controller_layout_id, i2);
                this.V0 = a(obtainStyledAttributes, this.V0);
                this.W0 = obtainStyledAttributes.getBoolean(R.styleable.PlayerControlView_show_shuffle_button, this.W0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.C0 = new a0.b();
        this.D0 = new a0.c();
        this.A0 = new StringBuilder();
        this.B0 = new Formatter(this.A0, Locale.getDefault());
        this.Y0 = new long[0];
        this.Z0 = new boolean[0];
        this.a1 = new long[0];
        this.b1 = new boolean[0];
        this.o0 = new c(this, null);
        this.L0 = new com.google.android.exoplayer2.d();
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        this.x0 = (TextView) findViewById(R.id.exo_duration);
        this.y0 = (TextView) findViewById(R.id.exo_position);
        this.z0 = (f) findViewById(R.id.exo_progress);
        f fVar = this.z0;
        if (fVar != null) {
            fVar.b(this.o0);
        }
        this.r0 = findViewById(R.id.exo_play);
        View view = this.r0;
        if (view != null) {
            view.setOnClickListener(this.o0);
        }
        this.s0 = findViewById(R.id.exo_pause);
        View view2 = this.s0;
        if (view2 != null) {
            view2.setOnClickListener(this.o0);
        }
        this.p0 = findViewById(R.id.exo_prev);
        View view3 = this.p0;
        if (view3 != null) {
            view3.setOnClickListener(this.o0);
        }
        this.q0 = findViewById(R.id.exo_next);
        View view4 = this.q0;
        if (view4 != null) {
            view4.setOnClickListener(this.o0);
        }
        this.u0 = findViewById(R.id.exo_rew);
        View view5 = this.u0;
        if (view5 != null) {
            view5.setOnClickListener(this.o0);
        }
        this.t0 = findViewById(R.id.exo_ffwd);
        View view6 = this.t0;
        if (view6 != null) {
            view6.setOnClickListener(this.o0);
        }
        this.v0 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        ImageView imageView = this.v0;
        if (imageView != null) {
            imageView.setOnClickListener(this.o0);
        }
        this.w0 = findViewById(R.id.exo_shuffle);
        View view7 = this.w0;
        if (view7 != null) {
            view7.setOnClickListener(this.o0);
        }
        Resources resources = context.getResources();
        this.E0 = resources.getDrawable(R.drawable.exo_controls_repeat_off);
        this.F0 = resources.getDrawable(R.drawable.exo_controls_repeat_one);
        this.G0 = resources.getDrawable(R.drawable.exo_controls_repeat_all);
        this.H0 = resources.getString(R.string.exo_controls_repeat_off_description);
        this.I0 = resources.getString(R.string.exo_controls_repeat_one_description);
        this.J0 = resources.getString(R.string.exo_controls_repeat_all_description);
    }

    private static int a(TypedArray typedArray, int i) {
        return typedArray.getInt(R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public void a(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.a1 = new long[0];
            this.b1 = new boolean[0];
        } else {
            if (jArr.length == zArr.length) {
                z = true;
            }
            com.google.android.exoplayer2.util.a.a(z);
            this.a1 = jArr;
            this.b1 = zArr;
        }
        n();
    }

    public void a() {
        if (b()) {
            setVisibility(8);
            d dVar = this.M0;
            if (dVar != null) {
                dVar.a(getVisibility());
            }
            removeCallbacks(this.c1);
            removeCallbacks(this.d1);
            this.X0 = C.f4435b;
        }
    }

    private void a(boolean z, View view) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.3f);
            view.setVisibility(0);
        }
    }

    private void a(long j) {
        a(this.K0.n(), j);
    }

    private void a(int i, long j) {
        if (!this.L0.a(this.K0, i, j)) {
            n();
        }
    }

    public boolean a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.K0 == null || !a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                d();
            } else if (keyCode == 89) {
                j();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 85) {
                    ControlDispatcher cVar = this.L0;
                    Player player = this.K0;
                    cVar.c(player, !player.e());
                } else if (keyCode == 87) {
                    g();
                } else if (keyCode == 88) {
                    h();
                } else if (keyCode == 126) {
                    this.L0.c(this.K0, true);
                } else if (keyCode == 127) {
                    this.L0.c(this.K0, false);
                }
            }
        }
        return true;
    }

    private static boolean a(a0 a0Var, a0.c cVar) {
        if (a0Var.b() > 100) {
            return false;
        }
        int b2 = a0Var.b();
        for (int i = 0; i < b2; i++) {
            if (a0Var.a(i, cVar).i == C.f4435b) {
                return false;
            }
        }
        return true;
    }
}
