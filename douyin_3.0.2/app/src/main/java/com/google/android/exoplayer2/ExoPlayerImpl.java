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
import com.google.android.exoplayer2.util.C2493ab;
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
    private static final String f15193w = "ExoPlayerImpl";

    /* renamed from: A */
    private final Handler f15194A;

    /* renamed from: B */
    private final ExoPlayerImplInternal f15195B;

    /* renamed from: C */
    private final Handler f15196C;

    /* renamed from: D */
    private final CopyOnWriteArraySet<Player.AbstractC2064b> f15197D;

    /* renamed from: E */
    private final Timeline.C2080b f15198E;

    /* renamed from: F */
    private final Timeline.C2079a f15199F;

    /* renamed from: G */
    private final ArrayDeque<C2208a> f15200G;

    /* renamed from: H */
    private boolean f15201H;

    /* renamed from: I */
    private int f15202I;

    /* renamed from: J */
    private boolean f15203J;

    /* renamed from: K */
    private int f15204K;

    /* renamed from: L */
    private boolean f15205L;

    /* renamed from: M */
    private boolean f15206M;

    /* renamed from: N */
    private PlaybackParameters f15207N;
    @Nullable

    /* renamed from: O */
    private ExoPlaybackException f15208O;

    /* renamed from: P */
    private PlaybackInfo f15209P;

    /* renamed from: Q */
    private int f15210Q;

    /* renamed from: R */
    private int f15211R;

    /* renamed from: S */
    private long f15212S;

    /* renamed from: x */
    private final Renderer[] f15213x;

    /* renamed from: y */
    private final TrackSelector f15214y;

    /* renamed from: z */
    private final TrackSelectorResult f15215z;

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public Player.AbstractC2066d mo22732b() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public Player.AbstractC2065c mo22726c() {
        return null;
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(Renderer[] rendererArr, TrackSelector hVar, LoadControl nVar, Clock cVar) {
        Log.i(f15193w, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [" + ExoPlayerLibraryInfo.f15301c + "] [" + C2493ab.f18338e + "]");
        Assertions.m20400b(rendererArr.length > 0);
        this.f15213x = (Renderer[]) Assertions.m20406a(rendererArr);
        this.f15214y = (TrackSelector) Assertions.m20406a(hVar);
        this.f15201H = false;
        this.f15202I = 0;
        this.f15203J = false;
        this.f15197D = new CopyOnWriteArraySet<>();
        this.f15215z = new TrackSelectorResult(new RendererConfiguration[rendererArr.length], new TrackSelection[rendererArr.length], null);
        this.f15198E = new Timeline.C2080b();
        this.f15199F = new Timeline.C2079a();
        this.f15207N = PlaybackParameters.f17704a;
        this.f15194A = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()) { // from class: com.google.android.exoplayer2.j.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                ExoPlayerImpl.this.m22744a(message);
            }
        };
        this.f15209P = new PlaybackInfo(Timeline.f13286a, 0L, TrackGroupArray.f15754a, this.f15215z);
        this.f15200G = new ArrayDeque<>();
        this.f15195B = new ExoPlayerImplInternal(rendererArr, hVar, this.f15215z, nVar, this.f15201H, this.f15202I, this.f15203J, this.f15194A, this, cVar);
        this.f15196C = new Handler(this.f15195B.m22672b());
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public Looper mo22748a() {
        return this.f15195B.m22672b();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22743a(Player.AbstractC2064b bVar) {
        this.f15197D.add(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo22729b(Player.AbstractC2064b bVar) {
        this.f15197D.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: d */
    public int mo22723d() {
        return this.f15209P.f16945f;
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: e */
    public ExoPlaybackException mo22722e() {
        return this.f15208O;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22741a(MediaSource sVar) {
        mo22740a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22740a(MediaSource sVar, boolean z, boolean z2) {
        this.f15208O = null;
        PlaybackInfo a = m22734a(z, z2, 2);
        this.f15205L = true;
        this.f15204K++;
        this.f15195B.m22679a(sVar, z, z2);
        m22738a(a, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22735a(boolean z) {
        if (this.f15201H != z) {
            this.f15201H = z;
            this.f15195B.m22676a(z);
            m22738a(this.f15209P, false, 4, 1, false, true);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: f */
    public boolean mo22721f() {
        return this.f15201H;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22747a(int i) {
        if (this.f15202I != i) {
            this.f15202I = i;
            this.f15195B.m22697a(i);
            Iterator<Player.AbstractC2064b> it = this.f15197D.iterator();
            while (it.hasNext()) {
                it.next().mo323a_(i);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: g */
    public int mo22720g() {
        return this.f15202I;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo22728b(boolean z) {
        if (this.f15203J != z) {
            this.f15203J = z;
            this.f15195B.m22662b(z);
            Iterator<Player.AbstractC2064b> it = this.f15197D.iterator();
            while (it.hasNext()) {
                it.next().mo314b(z);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: h */
    public boolean mo22719h() {
        return this.f15203J;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: i */
    public boolean mo22718i() {
        return this.f15209P.f16946g;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: j */
    public void mo22717j() {
        mo22731b(mo22711p());
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo22731b(int i) {
        mo22746a(i, C2061C.f13111b);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22745a(long j) {
        mo22746a(mo22711p(), j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22746a(int i, long j) {
        Timeline acVar = this.f15209P.f16940a;
        if (i < 0 || (!acVar.m23665a() && i >= acVar.mo21559b())) {
            throw new IllegalSeekPositionException(acVar, i, j);
        }
        this.f15206M = true;
        this.f15204K++;
        if (mo22702y()) {
            Log.w(f15193w, "seekTo ignored because an ad is playing");
            this.f15194A.obtainMessage(0, 1, -1, this.f15209P).sendToTarget();
            return;
        }
        this.f15210Q = i;
        if (acVar.m23665a()) {
            this.f15212S = j == C2061C.f13111b ? 0L : j;
            this.f15211R = 0;
        } else {
            long b = j == C2061C.f13111b ? acVar.m23662a(i, this.f15198E).m23638b() : C2061C.m23804b(j);
            Pair<Integer, Long> a = acVar.m23660a(this.f15198E, this.f15199F, i, b);
            this.f15212S = C2061C.m23806a(b);
            this.f15211R = ((Integer) a.first).intValue();
        }
        this.f15195B.m22690a(acVar, i, C2061C.m23804b(j));
        Iterator<Player.AbstractC2064b> it = this.f15197D.iterator();
        while (it.hasNext()) {
            it.next().mo322b(1);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22737a(@Nullable PlaybackParameters uVar) {
        if (uVar == null) {
            uVar = PlaybackParameters.f17704a;
        }
        this.f15195B.m22664b(uVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: k */
    public PlaybackParameters mo22716k() {
        return this.f15207N;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22742a(@Nullable SeekParameters aaVar) {
        if (aaVar == null) {
            aaVar = SeekParameters.f13257e;
        }
        this.f15195B.m22691a(aaVar);
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: l */
    public Object mo22715l() {
        int p = mo22711p();
        if (p > this.f15209P.f16940a.mo21559b()) {
            return null;
        }
        return this.f15209P.f16940a.m23661a(p, this.f15198E, true).f13293a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: m */
    public void mo22714m() {
        mo22724c(false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public void mo22724c(boolean z) {
        if (z) {
            this.f15208O = null;
        }
        PlaybackInfo a = m22734a(z, z, 1);
        this.f15204K++;
        this.f15195B.m22656c(z);
        m22738a(a, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: n */
    public void mo22713n() {
        Log.i(f15193w, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [" + ExoPlayerLibraryInfo.f15301c + "] [" + C2493ab.f18338e + "] [" + ExoPlayerLibraryInfo.m22623a() + "]");
        this.f15195B.m22699a();
        this.f15194A.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22733a(ExoPlayer.C2206c... cVarArr) {
        for (ExoPlayer.C2206c cVar : cVarArr) {
            mo22736a(cVar.f15190a).m20017a(cVar.f15191b).m20013a(cVar.f15192c).m20003i();
        }
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public PlayerMessage mo22736a(PlayerMessage.AbstractC2520b bVar) {
        return new PlayerMessage(this.f15195B, bVar, this.f15209P.f16940a, mo22711p(), this.f15196C);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: b */
    public void mo22727b(ExoPlayer.C2206c... cVarArr) {
        ArrayList<PlayerMessage> arrayList = new ArrayList();
        for (ExoPlayer.C2206c cVar : cVarArr) {
            arrayList.add(mo22736a(cVar.f15190a).m20017a(cVar.f15191b).m20013a(cVar.f15192c).m20003i());
        }
        boolean z = false;
        for (PlayerMessage wVar : arrayList) {
            boolean z2 = z;
            boolean z3 = true;
            while (z3) {
                try {
                    wVar.m20000l();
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
    public int mo22712o() {
        if (m22749H()) {
            return this.f15211R;
        }
        return this.f15209P.f16942c.f16663a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: p */
    public int mo22711p() {
        if (m22749H()) {
            return this.f15210Q;
        }
        return this.f15209P.f16940a.m23664a(this.f15209P.f16942c.f16663a, this.f15199F).f13289c;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: q */
    public int mo22710q() {
        Timeline acVar = this.f15209P.f16940a;
        if (acVar.m23665a()) {
            return -1;
        }
        return acVar.mo21562a(mo22711p(), this.f15202I, this.f15203J);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: r */
    public int mo22709r() {
        Timeline acVar = this.f15209P.f16940a;
        if (acVar.m23665a()) {
            return -1;
        }
        return acVar.mo21561b(mo22711p(), this.f15202I, this.f15203J);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: s */
    public long mo22708s() {
        Timeline acVar = this.f15209P.f16940a;
        if (acVar.m23665a()) {
            return C2061C.f13111b;
        }
        if (!mo22702y()) {
            return acVar.m23662a(mo22711p(), this.f15198E).m23637c();
        }
        MediaSource.C2367a aVar = this.f15209P.f16942c;
        acVar.m23664a(aVar.f16663a, this.f15199F);
        return C2061C.m23806a(this.f15199F.m23645c(aVar.f16664b, aVar.f16665c));
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: t */
    public long mo22707t() {
        if (m22749H()) {
            return this.f15212S;
        }
        return m22730b(this.f15209P.f16949j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: u */
    public long mo22706u() {
        if (m22749H()) {
            return this.f15212S;
        }
        return m22730b(this.f15209P.f16950k);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: v */
    public int mo22705v() {
        long u = mo22706u();
        long s = mo22708s();
        if (u == C2061C.f13111b || s == C2061C.f13111b) {
            return 0;
        }
        if (s == 0) {
            return 100;
        }
        return C2493ab.m20389a((int) ((u * 100) / s), 0, 100);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: w */
    public boolean mo22704w() {
        Timeline acVar = this.f15209P.f16940a;
        return !acVar.m23665a() && acVar.m23662a(mo22711p(), this.f15198E).f13297e;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: x */
    public boolean mo22703x() {
        Timeline acVar = this.f15209P.f16940a;
        return !acVar.m23665a() && acVar.m23662a(mo22711p(), this.f15198E).f13296d;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: y */
    public boolean mo22702y() {
        return !m22749H() && this.f15209P.f16942c.m21547a();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: z */
    public int mo22701z() {
        if (mo22702y()) {
            return this.f15209P.f16942c.f16664b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: A */
    public int mo22756A() {
        if (mo22702y()) {
            return this.f15209P.f16942c.f16665c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: B */
    public long mo22755B() {
        if (!mo22702y()) {
            return mo22707t();
        }
        this.f15209P.f16940a.m23664a(this.f15209P.f16942c.f16663a, this.f15199F);
        return this.f15199F.m23647c() + C2061C.m23806a(this.f15209P.f16944e);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: C */
    public int mo22754C() {
        return this.f15213x.length;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public int mo22725c(int i) {
        return this.f15213x[i].mo19997a();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: D */
    public TrackGroupArray mo22753D() {
        return this.f15209P.f16947h;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: E */
    public TrackSelectionArray mo22752E() {
        return this.f15209P.f16948i.f17702c;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: F */
    public Timeline mo22751F() {
        return this.f15209P.f16940a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: G */
    public Object mo22750G() {
        return this.f15209P.f16941b;
    }

    /* renamed from: a */
    void m22744a(Message message) {
        switch (message.what) {
            case 0:
                m22739a((PlaybackInfo) message.obj, message.arg1, message.arg2 != -1, message.arg2);
                return;
            case 1:
                PlaybackParameters uVar = (PlaybackParameters) message.obj;
                if (!this.f15207N.equals(uVar)) {
                    this.f15207N = uVar;
                    Iterator<Player.AbstractC2064b> it = this.f15197D.iterator();
                    while (it.hasNext()) {
                        it.next().mo327a(uVar);
                    }
                    return;
                }
                return;
            case 2:
                ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
                this.f15208O = exoPlaybackException;
                Iterator<Player.AbstractC2064b> it2 = this.f15197D.iterator();
                while (it2.hasNext()) {
                    it2.next().mo352a(exoPlaybackException);
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m22739a(PlaybackInfo tVar, int i, boolean z, int i2) {
        this.f15204K -= i;
        if (this.f15204K == 0) {
            PlaybackInfo a = tVar.f16943d == C2061C.f13111b ? tVar.m21329a(tVar.f16942c, 0L, tVar.f16944e) : tVar;
            if ((!this.f15209P.f16940a.m23665a() || this.f15205L) && a.f16940a.m23665a()) {
                this.f15211R = 0;
                this.f15210Q = 0;
                this.f15212S = 0L;
            }
            int i3 = this.f15205L ? 0 : 2;
            boolean z2 = this.f15206M;
            this.f15205L = false;
            this.f15206M = false;
            m22738a(a, z, i2, i3, z2, false);
        }
    }

    /* renamed from: a */
    private PlaybackInfo m22734a(boolean z, boolean z2, int i) {
        if (z) {
            this.f15210Q = 0;
            this.f15211R = 0;
            this.f15212S = 0L;
        } else {
            this.f15210Q = mo22711p();
            this.f15211R = mo22712o();
            this.f15212S = mo22707t();
        }
        return new PlaybackInfo(z2 ? Timeline.f13286a : this.f15209P.f16940a, z2 ? null : this.f15209P.f16941b, this.f15209P.f16942c, this.f15209P.f16943d, this.f15209P.f16944e, i, false, z2 ? TrackGroupArray.f15754a : this.f15209P.f16947h, z2 ? this.f15215z : this.f15209P.f16948i);
    }

    /* renamed from: a */
    private void m22738a(PlaybackInfo tVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4 = !this.f15200G.isEmpty();
        this.f15200G.addLast(new C2208a(tVar, this.f15209P, this.f15197D, this.f15214y, z, i, i2, z2, this.f15201H, z3));
        this.f15209P = tVar;
        if (!z4) {
            while (!this.f15200G.isEmpty()) {
                this.f15200G.peekFirst().m22700a();
                this.f15200G.removeFirst();
            }
        }
    }

    /* renamed from: b */
    private long m22730b(long j) {
        long a = C2061C.m23806a(j);
        if (this.f15209P.f16942c.m21547a()) {
            return a;
        }
        this.f15209P.f16940a.m23664a(this.f15209P.f16942c.f16663a, this.f15199F);
        return a + this.f15199F.m23647c();
    }

    /* renamed from: H */
    private boolean m22749H() {
        return this.f15209P.f16940a.m23665a() || this.f15204K > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: com.google.android.exoplayer2.j$a */
    /* loaded from: classes.dex */
    public static final class C2208a {

        /* renamed from: a */
        private final PlaybackInfo f15217a;

        /* renamed from: b */
        private final Set<Player.AbstractC2064b> f15218b;

        /* renamed from: c */
        private final TrackSelector f15219c;

        /* renamed from: d */
        private final boolean f15220d;

        /* renamed from: e */
        private final int f15221e;

        /* renamed from: f */
        private final int f15222f;

        /* renamed from: g */
        private final boolean f15223g;

        /* renamed from: h */
        private final boolean f15224h;

        /* renamed from: i */
        private final boolean f15225i;

        /* renamed from: j */
        private final boolean f15226j;

        /* renamed from: k */
        private final boolean f15227k;

        /* renamed from: l */
        private final boolean f15228l;

        public C2208a(PlaybackInfo tVar, PlaybackInfo tVar2, Set<Player.AbstractC2064b> set, TrackSelector hVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.f15217a = tVar;
            this.f15218b = set;
            this.f15219c = hVar;
            this.f15220d = z;
            this.f15221e = i;
            this.f15222f = i2;
            this.f15223g = z2;
            this.f15224h = z3;
            boolean z5 = false;
            this.f15225i = z4 || tVar2.f16945f != tVar.f16945f;
            this.f15226j = (tVar2.f16940a == tVar.f16940a && tVar2.f16941b == tVar.f16941b) ? false : true;
            this.f15227k = tVar2.f16946g != tVar.f16946g;
            this.f15228l = tVar2.f16948i != tVar.f16948i ? true : z5;
        }

        /* renamed from: a */
        public void m22700a() {
            if (this.f15226j || this.f15222f == 0) {
                for (Player.AbstractC2064b bVar : this.f15218b) {
                    bVar.mo330a(this.f15217a.f16940a, this.f15217a.f16941b, this.f15222f);
                }
            }
            if (this.f15220d) {
                for (Player.AbstractC2064b bVar2 : this.f15218b) {
                    bVar2.mo322b(this.f15221e);
                }
            }
            if (this.f15228l) {
                this.f15219c.mo20894a(this.f15217a.f16948i.f17703d);
                for (Player.AbstractC2064b bVar3 : this.f15218b) {
                    bVar3.mo329a(this.f15217a.f16947h, this.f15217a.f16948i.f17702c);
                }
            }
            if (this.f15227k) {
                for (Player.AbstractC2064b bVar4 : this.f15218b) {
                    bVar4.mo325a(this.f15217a.f16946g);
                }
            }
            if (this.f15225i) {
                for (Player.AbstractC2064b bVar5 : this.f15218b) {
                    bVar5.mo324a(this.f15224h, this.f15217a.f16945f);
                }
            }
            if (this.f15223g) {
                for (Player.AbstractC2064b bVar6 : this.f15218b) {
                    bVar6.mo354a();
                }
            }
        }
    }
}
