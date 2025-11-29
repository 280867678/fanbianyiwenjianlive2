package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.Clock;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.exoplayer2.j */
/* loaded from: classes.dex */
final class ExoPlayerImpl implements ExoPlayer {

    /* renamed from: w */
    private static final String f17219w = "ExoPlayerImpl";

    /* renamed from: A */
    private final Handler f17220A;

    /* renamed from: B */
    private final ExoPlayerImplInternal f17221B;

    /* renamed from: C */
    private final Handler f17222C;

    /* renamed from: D */
    private final CopyOnWriteArraySet<Player.AbstractC2426b> f17223D;

    /* renamed from: E */
    private final Timeline.C2442b f17224E;

    /* renamed from: F */
    private final Timeline.C2441a f17225F;

    /* renamed from: G */
    private final ArrayDeque<C2570a> f17226G;

    /* renamed from: H */
    private boolean f17227H;

    /* renamed from: I */
    private int f17228I;

    /* renamed from: J */
    private boolean f17229J;

    /* renamed from: K */
    private int f17230K;

    /* renamed from: L */
    private boolean f17231L;

    /* renamed from: M */
    private boolean f17232M;

    /* renamed from: N */
    private PlaybackParameters f17233N;
    @Nullable

    /* renamed from: O */
    private ExoPlaybackException f17234O;

    /* renamed from: P */
    private PlaybackInfo f17235P;

    /* renamed from: Q */
    private int f17236Q;

    /* renamed from: R */
    private int f17237R;

    /* renamed from: S */
    private long f17238S;

    /* renamed from: x */
    private final Renderer[] f17239x;

    /* renamed from: y */
    private final TrackSelector f17240y;

    /* renamed from: z */
    private final TrackSelectorResult f17241z;

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public Player.AbstractC2428d mo25317b() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public Player.AbstractC2427c mo25311c() {
        return null;
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(Renderer[] rendererArr, TrackSelector hVar, LoadControl nVar, Clock cVar) {
        Log.i(f17219w, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [" + ExoPlayerLibraryInfo.f17327c + "] [" + C2855ab.f20364e + "]");
        Assertions.m22985b(rendererArr.length > 0);
        this.f17239x = (Renderer[]) Assertions.m22991a(rendererArr);
        this.f17240y = (TrackSelector) Assertions.m22991a(hVar);
        this.f17227H = false;
        this.f17228I = 0;
        this.f17229J = false;
        this.f17223D = new CopyOnWriteArraySet<>();
        this.f17241z = new TrackSelectorResult(new RendererConfiguration[rendererArr.length], new TrackSelection[rendererArr.length], null);
        this.f17224E = new Timeline.C2442b();
        this.f17225F = new Timeline.C2441a();
        this.f17233N = PlaybackParameters.f19730a;
        this.f17220A = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()) { // from class: com.google.android.exoplayer2.j.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                ExoPlayerImpl.this.m25329a(message);
            }
        };
        this.f17235P = new PlaybackInfo(Timeline.f15312a, 0L, TrackGroupArray.f17780a, this.f17241z);
        this.f17226G = new ArrayDeque<>();
        this.f17221B = new ExoPlayerImplInternal(rendererArr, hVar, this.f17241z, nVar, this.f17227H, this.f17228I, this.f17229J, this.f17220A, this, cVar);
        this.f17222C = new Handler(this.f17221B.m25257b());
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public Looper mo25333a() {
        return this.f17221B.m25257b();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25328a(Player.AbstractC2426b bVar) {
        this.f17223D.add(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo25314b(Player.AbstractC2426b bVar) {
        this.f17223D.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: d */
    public int mo25308d() {
        return this.f17235P.f18971f;
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: e */
    public ExoPlaybackException mo25307e() {
        return this.f17234O;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25326a(MediaSource sVar) {
        mo25325a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25325a(MediaSource sVar, boolean z, boolean z2) {
        this.f17234O = null;
        PlaybackInfo a = m25319a(z, z2, 2);
        this.f17231L = true;
        this.f17230K++;
        this.f17221B.m25264a(sVar, z, z2);
        m25323a(a, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25320a(boolean z) {
        if (this.f17227H != z) {
            this.f17227H = z;
            this.f17221B.m25261a(z);
            m25323a(this.f17235P, false, 4, 1, false, true);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: f */
    public boolean mo25306f() {
        return this.f17227H;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25332a(int i) {
        if (this.f17228I != i) {
            this.f17228I = i;
            this.f17221B.m25282a(i);
            Iterator<Player.AbstractC2426b> it = this.f17223D.iterator();
            while (it.hasNext()) {
                it.next().mo311c_(i);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: g */
    public int mo25305g() {
        return this.f17228I;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo25313b(boolean z) {
        if (this.f17229J != z) {
            this.f17229J = z;
            this.f17221B.m25247b(z);
            Iterator<Player.AbstractC2426b> it = this.f17223D.iterator();
            while (it.hasNext()) {
                it.next().mo315b(z);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: h */
    public boolean mo25304h() {
        return this.f17229J;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: i */
    public boolean mo25303i() {
        return this.f17235P.f18972g;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: j */
    public void mo25302j() {
        mo25316b(mo25296p());
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo25316b(int i) {
        mo25331a(i, C2423C.f15137b);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25330a(long j) {
        mo25331a(mo25296p(), j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25331a(int i, long j) {
        Timeline acVar = this.f17235P.f18966a;
        if (i < 0 || (!acVar.m26250a() && i >= acVar.mo24144b())) {
            throw new IllegalSeekPositionException(acVar, i, j);
        }
        this.f17232M = true;
        this.f17230K++;
        if (mo25287y()) {
            Log.w(f17219w, "seekTo ignored because an ad is playing");
            this.f17220A.obtainMessage(0, 1, -1, this.f17235P).sendToTarget();
            return;
        }
        this.f17236Q = i;
        if (acVar.m26250a()) {
            this.f17238S = j == C2423C.f15137b ? 0L : j;
            this.f17237R = 0;
        } else {
            long b = j == C2423C.f15137b ? acVar.m26247a(i, this.f17224E).m26223b() : C2423C.m26389b(j);
            Pair<Integer, Long> a = acVar.m26245a(this.f17224E, this.f17225F, i, b);
            this.f17238S = C2423C.m26391a(b);
            this.f17237R = ((Integer) a.first).intValue();
        }
        this.f17221B.m25275a(acVar, i, C2423C.m26389b(j));
        Iterator<Player.AbstractC2426b> it = this.f17223D.iterator();
        while (it.hasNext()) {
            it.next().mo323b(1);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25322a(@Nullable PlaybackParameters uVar) {
        if (uVar == null) {
            uVar = PlaybackParameters.f19730a;
        }
        this.f17221B.m25249b(uVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: k */
    public PlaybackParameters mo25301k() {
        return this.f17233N;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25327a(@Nullable SeekParameters aaVar) {
        if (aaVar == null) {
            aaVar = SeekParameters.f15283e;
        }
        this.f17221B.m25276a(aaVar);
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: l */
    public Object mo25300l() {
        int p = mo25296p();
        if (p > this.f17235P.f18966a.mo24144b()) {
            return null;
        }
        return this.f17235P.f18966a.m26246a(p, this.f17224E, true).f15319a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: m */
    public void mo25299m() {
        mo25309c(false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public void mo25309c(boolean z) {
        if (z) {
            this.f17234O = null;
        }
        PlaybackInfo a = m25319a(z, z, 1);
        this.f17230K++;
        this.f17221B.m25241c(z);
        m25323a(a, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: n */
    public void mo25298n() {
        Log.i(f17219w, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [" + ExoPlayerLibraryInfo.f17327c + "] [" + C2855ab.f20364e + "] [" + ExoPlayerLibraryInfo.m25208a() + "]");
        this.f17221B.m25284a();
        this.f17220A.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25318a(ExoPlayer.C2568c... cVarArr) {
        for (ExoPlayer.C2568c cVar : cVarArr) {
            mo25321a(cVar.f17216a).m22602a(cVar.f17217b).m22598a(cVar.f17218c).m22588i();
        }
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public PlayerMessage mo25321a(PlayerMessage.AbstractC2883b bVar) {
        return new PlayerMessage(this.f17221B, bVar, this.f17235P.f18966a, mo25296p(), this.f17222C);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: b */
    public void mo25312b(ExoPlayer.C2568c... cVarArr) {
        ArrayList<PlayerMessage> arrayList = new ArrayList();
        for (ExoPlayer.C2568c cVar : cVarArr) {
            arrayList.add(mo25321a(cVar.f17216a).m22602a(cVar.f17217b).m22598a(cVar.f17218c).m22588i());
        }
        boolean z = false;
        for (PlayerMessage wVar : arrayList) {
            boolean z2 = z;
            boolean z3 = true;
            while (z3) {
                try {
                    wVar.m22585l();
                    z3 = false;
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
            z = z2;
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: o */
    public int mo25297o() {
        if (m25334H()) {
            return this.f17237R;
        }
        return this.f17235P.f18968c.f18689a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: p */
    public int mo25296p() {
        if (m25334H()) {
            return this.f17236Q;
        }
        return this.f17235P.f18966a.m26249a(this.f17235P.f18968c.f18689a, this.f17225F).f15315c;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: q */
    public int mo25295q() {
        Timeline acVar = this.f17235P.f18966a;
        if (acVar.m26250a()) {
            return -1;
        }
        return acVar.mo24147a(mo25296p(), this.f17228I, this.f17229J);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: r */
    public int mo25294r() {
        Timeline acVar = this.f17235P.f18966a;
        if (acVar.m26250a()) {
            return -1;
        }
        return acVar.mo24146b(mo25296p(), this.f17228I, this.f17229J);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: s */
    public long mo25293s() {
        Timeline acVar = this.f17235P.f18966a;
        if (acVar.m26250a()) {
            return C2423C.f15137b;
        }
        if (!mo25287y()) {
            return acVar.m26247a(mo25296p(), this.f17224E).m26222c();
        }
        MediaSource.C2729a aVar = this.f17235P.f18968c;
        acVar.m26249a(aVar.f18689a, this.f17225F);
        return C2423C.m26391a(this.f17225F.m26230c(aVar.f18690b, aVar.f18691c));
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: t */
    public long mo25292t() {
        if (m25334H()) {
            return this.f17238S;
        }
        return m25315b(this.f17235P.f18975j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: u */
    public long mo25291u() {
        if (m25334H()) {
            return this.f17238S;
        }
        return m25315b(this.f17235P.f18976k);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: v */
    public int mo25290v() {
        long u = mo25291u();
        long s = mo25293s();
        if (u == C2423C.f15137b || s == C2423C.f15137b) {
            return 0;
        }
        if (s == 0) {
            return 100;
        }
        return C2855ab.m22974a((int) ((u * 100) / s), 0, 100);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: w */
    public boolean mo25289w() {
        Timeline acVar = this.f17235P.f18966a;
        return !acVar.m26250a() && acVar.m26247a(mo25296p(), this.f17224E).f15323e;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: x */
    public boolean mo25288x() {
        Timeline acVar = this.f17235P.f18966a;
        return !acVar.m26250a() && acVar.m26247a(mo25296p(), this.f17224E).f15322d;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: y */
    public boolean mo25287y() {
        return !m25334H() && this.f17235P.f18968c.m24132a();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: z */
    public int mo25286z() {
        if (mo25287y()) {
            return this.f17235P.f18968c.f18690b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: A */
    public int mo25341A() {
        if (mo25287y()) {
            return this.f17235P.f18968c.f18691c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: B */
    public long mo25340B() {
        if (!mo25287y()) {
            return mo25292t();
        }
        this.f17235P.f18966a.m26249a(this.f17235P.f18968c.f18689a, this.f17225F);
        return this.f17225F.m26232c() + C2423C.m26391a(this.f17235P.f18970e);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: C */
    public int mo25339C() {
        return this.f17239x.length;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public int mo25310c(int i) {
        return this.f17239x[i].mo22582a();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: D */
    public TrackGroupArray mo25338D() {
        return this.f17235P.f18973h;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: E */
    public TrackSelectionArray mo25337E() {
        return this.f17235P.f18974i.f19728c;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: F */
    public Timeline mo25336F() {
        return this.f17235P.f18966a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: G */
    public Object mo25335G() {
        return this.f17235P.f18967b;
    }

    /* renamed from: a */
    void m25329a(Message message) {
        switch (message.what) {
            case 0:
                m25324a((PlaybackInfo) message.obj, message.arg1, message.arg2 != -1, message.arg2);
                return;
            case 1:
                PlaybackParameters uVar = (PlaybackParameters) message.obj;
                if (!this.f17233N.equals(uVar)) {
                    this.f17233N = uVar;
                    Iterator<Player.AbstractC2426b> it = this.f17223D.iterator();
                    while (it.hasNext()) {
                        it.next().mo327a(uVar);
                    }
                    return;
                }
                return;
            case 2:
                ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
                this.f17234O = exoPlaybackException;
                Iterator<Player.AbstractC2426b> it2 = this.f17223D.iterator();
                while (it2.hasNext()) {
                    it2.next().mo352a(exoPlaybackException);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m25324a(PlaybackInfo tVar, int i, boolean z, int i2) {
        this.f17230K -= i;
        if (this.f17230K == 0) {
            PlaybackInfo a = tVar.f18969d == C2423C.f15137b ? tVar.m23914a(tVar.f18968c, 0L, tVar.f18970e) : tVar;
            if ((!this.f17235P.f18966a.m26250a() || this.f17231L) && a.f18966a.m26250a()) {
                this.f17237R = 0;
                this.f17236Q = 0;
                this.f17238S = 0L;
            }
            int i3 = this.f17231L ? 0 : 2;
            boolean z2 = this.f17232M;
            this.f17231L = false;
            this.f17232M = false;
            m25323a(a, z, i2, i3, z2, false);
        }
    }

    /* renamed from: a */
    private PlaybackInfo m25319a(boolean z, boolean z2, int i) {
        if (z) {
            this.f17236Q = 0;
            this.f17237R = 0;
            this.f17238S = 0L;
        } else {
            this.f17236Q = mo25296p();
            this.f17237R = mo25297o();
            this.f17238S = mo25292t();
        }
        return new PlaybackInfo(z2 ? Timeline.f15312a : this.f17235P.f18966a, z2 ? null : this.f17235P.f18967b, this.f17235P.f18968c, this.f17235P.f18969d, this.f17235P.f18970e, i, false, z2 ? TrackGroupArray.f17780a : this.f17235P.f18973h, z2 ? this.f17241z : this.f17235P.f18974i);
    }

    /* renamed from: a */
    private void m25323a(PlaybackInfo tVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4 = !this.f17226G.isEmpty();
        this.f17226G.addLast(new C2570a(tVar, this.f17235P, this.f17223D, this.f17240y, z, i, i2, z2, this.f17227H, z3));
        this.f17235P = tVar;
        if (!z4) {
            while (!this.f17226G.isEmpty()) {
                this.f17226G.peekFirst().m25285a();
                this.f17226G.removeFirst();
            }
        }
    }

    /* renamed from: b */
    private long m25315b(long j) {
        long a = C2423C.m26391a(j);
        if (this.f17235P.f18968c.m24132a()) {
            return a;
        }
        this.f17235P.f18966a.m26249a(this.f17235P.f18968c.f18689a, this.f17225F);
        return a + this.f17225F.m26232c();
    }

    /* renamed from: H */
    private boolean m25334H() {
        return this.f17235P.f18966a.m26250a() || this.f17230K > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: com.google.android.exoplayer2.j$a */
    /* loaded from: classes.dex */
    public static final class C2570a {

        /* renamed from: a */
        private final PlaybackInfo f17243a;

        /* renamed from: b */
        private final Set<Player.AbstractC2426b> f17244b;

        /* renamed from: c */
        private final TrackSelector f17245c;

        /* renamed from: d */
        private final boolean f17246d;

        /* renamed from: e */
        private final int f17247e;

        /* renamed from: f */
        private final int f17248f;

        /* renamed from: g */
        private final boolean f17249g;

        /* renamed from: h */
        private final boolean f17250h;

        /* renamed from: i */
        private final boolean f17251i;

        /* renamed from: j */
        private final boolean f17252j;

        /* renamed from: k */
        private final boolean f17253k;

        /* renamed from: l */
        private final boolean f17254l;

        public C2570a(PlaybackInfo tVar, PlaybackInfo tVar2, Set<Player.AbstractC2426b> set, TrackSelector hVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.f17243a = tVar;
            this.f17244b = set;
            this.f17245c = hVar;
            this.f17246d = z;
            this.f17247e = i;
            this.f17248f = i2;
            this.f17249g = z2;
            this.f17250h = z3;
            boolean z5 = false;
            this.f17251i = z4 || tVar2.f18971f != tVar.f18971f;
            this.f17252j = (tVar2.f18966a == tVar.f18966a && tVar2.f18967b == tVar.f18967b) ? false : true;
            this.f17253k = tVar2.f18972g != tVar.f18972g;
            this.f17254l = tVar2.f18974i != tVar.f18974i ? true : z5;
        }

        /* renamed from: a */
        public void m25285a() {
            if (this.f17252j || this.f17248f == 0) {
                for (Player.AbstractC2426b bVar : this.f17244b) {
                    bVar.mo330a(this.f17243a.f18966a, this.f17243a.f18967b, this.f17248f);
                }
            }
            if (this.f17246d) {
                for (Player.AbstractC2426b bVar2 : this.f17244b) {
                    bVar2.mo323b(this.f17247e);
                }
            }
            if (this.f17254l) {
                this.f17245c.mo23479a(this.f17243a.f18974i.f19729d);
                for (Player.AbstractC2426b bVar3 : this.f17244b) {
                    bVar3.mo329a(this.f17243a.f18973h, this.f17243a.f18974i.f19728c);
                }
            }
            if (this.f17253k) {
                for (Player.AbstractC2426b bVar4 : this.f17244b) {
                    bVar4.mo325a(this.f17243a.f18972g);
                }
            }
            if (this.f17251i) {
                for (Player.AbstractC2426b bVar5 : this.f17244b) {
                    bVar5.mo324a(this.f17250h, this.f17243a.f18971f);
                }
            }
            if (this.f17249g) {
                for (Player.AbstractC2426b bVar6 : this.f17244b) {
                    bVar6.mo354a();
                }
            }
        }
    }
}
