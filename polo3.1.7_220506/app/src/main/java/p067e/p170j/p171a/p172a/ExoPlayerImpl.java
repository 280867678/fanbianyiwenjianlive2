package p067e.p170j.p171a.p172a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.PlayerMessage;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p214t0.TrackSelector;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectorResult;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.Clock;

/* renamed from: e.j.a.a.l */
/* loaded from: classes.dex */
public final class ExoPlayerImpl extends BasePlayer implements ExoPlayer {

    /* renamed from: b */
    public final TrackSelectorResult f13719b;

    /* renamed from: c */
    public final Renderer[] f13720c;

    /* renamed from: d */
    public final TrackSelector f13721d;

    /* renamed from: e */
    public final Handler f13722e;

    /* renamed from: f */
    public final ExoPlayerImplInternal f13723f;

    /* renamed from: g */
    public final Handler f13724g;

    /* renamed from: h */
    public final CopyOnWriteArraySet<Player.AbstractC4632b> f13725h;

    /* renamed from: i */
    public final Timeline.C4352b f13726i;

    /* renamed from: j */
    public final ArrayDeque<C4396b> f13727j;

    /* renamed from: k */
    public boolean f13728k;

    /* renamed from: l */
    public boolean f13729l;

    /* renamed from: m */
    public int f13730m;

    /* renamed from: n */
    public boolean f13731n;

    /* renamed from: o */
    public int f13732o;

    /* renamed from: p */
    public boolean f13733p;

    /* renamed from: q */
    public boolean f13734q;

    /* renamed from: r */
    public PlaybackParameters f13735r;
    @Nullable

    /* renamed from: s */
    public ExoPlaybackException f13736s;

    /* renamed from: t */
    public PlaybackInfo f13737t;

    /* renamed from: u */
    public int f13738u;

    /* renamed from: v */
    public int f13739v;

    /* renamed from: w */
    public long f13740w;

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: e.j.a.a.l$a */
    /* loaded from: classes.dex */
    public class HandlerC4395a extends Handler {
        public HandlerC4395a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ExoPlayerImpl.this.m8436a(message);
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: e.j.a.a.l$b */
    /* loaded from: classes.dex */
    public static final class C4396b {

        /* renamed from: a */
        public final PlaybackInfo f13742a;

        /* renamed from: b */
        public final Set<Player.AbstractC4632b> f13743b;

        /* renamed from: c */
        public final TrackSelector f13744c;

        /* renamed from: d */
        public final boolean f13745d;

        /* renamed from: e */
        public final int f13746e;

        /* renamed from: f */
        public final int f13747f;

        /* renamed from: g */
        public final boolean f13748g;

        /* renamed from: h */
        public final boolean f13749h;

        /* renamed from: i */
        public final boolean f13750i;

        /* renamed from: j */
        public final boolean f13751j;

        /* renamed from: k */
        public final boolean f13752k;

        /* renamed from: l */
        public final boolean f13753l;

        public C4396b(PlaybackInfo tVar, PlaybackInfo tVar2, Set<Player.AbstractC4632b> set, TrackSelector hVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.f13742a = tVar;
            this.f13743b = set;
            this.f13744c = hVar;
            this.f13745d = z;
            this.f13746e = i;
            this.f13747f = i2;
            this.f13748g = z2;
            this.f13749h = z3;
            boolean z5 = false;
            this.f13750i = z4 || tVar2.f16060f != tVar.f16060f;
            this.f13751j = (tVar2.f16055a == tVar.f16055a && tVar2.f16056b == tVar.f16056b) ? false : true;
            this.f13752k = tVar2.f16061g != tVar.f16061g;
            this.f13753l = tVar2.f16063i != tVar.f16063i ? true : z5;
        }

        /* renamed from: a */
        public void m8425a() {
            if (this.f13751j || this.f13747f == 0) {
                for (Player.AbstractC4632b bVar : this.f13743b) {
                    PlaybackInfo tVar = this.f13742a;
                    bVar.onTimelineChanged(tVar.f16055a, tVar.f16056b, this.f13747f);
                }
            }
            if (this.f13745d) {
                for (Player.AbstractC4632b bVar2 : this.f13743b) {
                    bVar2.onPositionDiscontinuity(this.f13746e);
                }
            }
            if (this.f13753l) {
                this.f13744c.mo6632a(this.f13742a.f16063i.f16111d);
                for (Player.AbstractC4632b bVar3 : this.f13743b) {
                    PlaybackInfo tVar2 = this.f13742a;
                    bVar3.onTracksChanged(tVar2.f16062h, tVar2.f16063i.f16110c);
                }
            }
            if (this.f13752k) {
                for (Player.AbstractC4632b bVar4 : this.f13743b) {
                    bVar4.onLoadingChanged(this.f13742a.f16061g);
                }
            }
            if (this.f13750i) {
                for (Player.AbstractC4632b bVar5 : this.f13743b) {
                    bVar5.onPlayerStateChanged(this.f13749h, this.f13742a.f16060f);
                }
            }
            if (this.f13748g) {
                for (Player.AbstractC4632b bVar6 : this.f13743b) {
                    bVar6.onSeekProcessed();
                }
            }
        }
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(Renderer[] a0VarArr, TrackSelector hVar, LoadControl pVar, BandwidthMeter eVar, Clock gVar, Looper looper) {
        C4646o.m6183c("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.9.3] [" + C4643i0.f16427e + "]");
        Assertions.m6341b(a0VarArr.length > 0);
        Assertions.m6345a(a0VarArr);
        this.f13720c = a0VarArr;
        Assertions.m6345a(hVar);
        this.f13721d = hVar;
        this.f13728k = false;
        this.f13730m = 0;
        this.f13731n = false;
        this.f13725h = new CopyOnWriteArraySet<>();
        this.f13719b = new TrackSelectorResult(new RendererConfiguration[a0VarArr.length], new AbstractC4604f[a0VarArr.length], null);
        this.f13726i = new Timeline.C4352b();
        this.f13735r = PlaybackParameters.f16112e;
        SeekParameters e0Var = SeekParameters.f13366d;
        this.f13722e = new HandlerC4395a(looper);
        this.f13737t = PlaybackInfo.m6682a(0L, this.f13719b);
        this.f13727j = new ArrayDeque<>();
        this.f13723f = new ExoPlayerImplInternal(a0VarArr, hVar, this.f13719b, pVar, eVar, this.f13728k, this.f13730m, this.f13731n, this.f13722e, this, gVar);
        this.f13724g = new Handler(this.f13723f.m8399b());
    }

    /* renamed from: A */
    public void m8438A() {
        C4646o.m6183c("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.9.3] [" + C4643i0.f16427e + "] [" + ExoPlayerLibraryInfo.m7789a() + "]");
        this.f13723f.m8364k();
        this.f13722e.removeCallbacksAndMessages(null);
    }

    /* renamed from: B */
    public final boolean m8437B() {
        return this.f13737t.f16055a.m8757c() || this.f13732o > 0;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public void mo6394a(Player.AbstractC4632b bVar) {
        this.f13725h.add(bVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: b */
    public void mo6391b(Player.AbstractC4632b bVar) {
        this.f13725h.remove(bVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: c */
    public void mo6388c(boolean z) {
        m8429a(z, false);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: d */
    public long mo6387d() {
        return Math.max(0L, C.m8806b(this.f13737t.f16066l));
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: e */
    public boolean mo6386e() {
        return this.f13728k;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    @Nullable
    /* renamed from: f */
    public ExoPlaybackException mo6385f() {
        return this.f13736s;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: g */
    public int mo6384g() {
        if (mo6389c()) {
            return this.f13737t.f16057c.f15710c;
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public long getCurrentPosition() {
        if (m8437B()) {
            return this.f13740w;
        }
        if (this.f13737t.f16057c.m7008a()) {
            return C.m8806b(this.f13737t.f16067m);
        }
        PlaybackInfo tVar = this.f13737t;
        return m8435a(tVar.f16057c, tVar.f16067m);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public long getDuration() {
        if (!mo6389c()) {
            return m8830v();
        }
        PlaybackInfo tVar = this.f13737t;
        MediaSource.C4574a aVar = tVar.f16057c;
        tVar.f16055a.mo7122a(aVar.f15708a, this.f13726i);
        return C.m8806b(this.f13726i.m8754a(aVar.f15709b, aVar.f15710c));
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public int getPlaybackState() {
        return this.f13737t.f16060f;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public int getRepeatMode() {
        return this.f13730m;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: h */
    public int mo6383h() {
        if (m8437B()) {
            return this.f13738u;
        }
        PlaybackInfo tVar = this.f13737t;
        return tVar.f16055a.mo7122a(tVar.f16057c.f15708a, this.f13726i).f13414b;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    @Nullable
    /* renamed from: i */
    public Player.AbstractC4635e mo6382i() {
        return null;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: j */
    public long mo6381j() {
        if (!mo6389c()) {
            return getCurrentPosition();
        }
        PlaybackInfo tVar = this.f13737t;
        tVar.f16055a.mo7122a(tVar.f16057c.f15708a, this.f13726i);
        return this.f13726i.m8741e() + C.m8806b(this.f13737t.f16059e);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: l */
    public long mo6379l() {
        if (!mo6389c()) {
            return mo6372s();
        }
        PlaybackInfo tVar = this.f13737t;
        if (tVar.f16064j.equals(tVar.f16057c)) {
            return C.m8806b(this.f13737t.f16065k);
        }
        return getDuration();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: m */
    public int mo6378m() {
        if (mo6389c()) {
            return this.f13737t.f16057c.f15709b;
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: o */
    public TrackGroupArray mo6376o() {
        return this.f13737t.f16062h;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: p */
    public Timeline mo6375p() {
        return this.f13737t.f16055a;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: q */
    public Looper mo6374q() {
        return this.f13722e.getLooper();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: r */
    public boolean mo6373r() {
        return this.f13731n;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: s */
    public long mo6372s() {
        if (m8437B()) {
            return this.f13740w;
        }
        PlaybackInfo tVar = this.f13737t;
        if (tVar.f16064j.f15711d != tVar.f16057c.f15711d) {
            return tVar.f16055a.m8762a(mo6383h(), this.f13348a).m8736c();
        }
        long j = tVar.f16065k;
        if (this.f13737t.f16064j.m7008a()) {
            PlaybackInfo tVar2 = this.f13737t;
            Timeline.C4352b a = tVar2.f16055a.mo7122a(tVar2.f16064j.f15708a, this.f13726i);
            long b = a.m8749b(this.f13737t.f16064j.f15709b);
            j = b == Long.MIN_VALUE ? a.f13415c : b;
        }
        return m8435a(this.f13737t.f16064j, j);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public void setRepeatMode(int i) {
        if (this.f13730m != i) {
            this.f13730m = i;
            this.f13723f.m8422a(i);
            Iterator<Player.AbstractC4632b> it = this.f13725h.iterator();
            while (it.hasNext()) {
                it.next().onRepeatModeChanged(i);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: t */
    public TrackSelectionArray mo6371t() {
        return this.f13737t.f16063i.f16110c;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    @Nullable
    /* renamed from: u */
    public Player.AbstractC4634d mo6370u() {
        return null;
    }

    /* renamed from: y */
    public int m8427y() {
        if (m8437B()) {
            return this.f13739v;
        }
        PlaybackInfo tVar = this.f13737t;
        return tVar.f16055a.mo7047a(tVar.f16057c.f15708a);
    }

    /* renamed from: z */
    public int m8426z() {
        return this.f13720c.length;
    }

    /* renamed from: a */
    public void m8434a(MediaSource zVar, boolean z, boolean z2) {
        this.f13736s = null;
        PlaybackInfo a = m8428a(z, z2, 2);
        this.f13733p = true;
        this.f13732o++;
        this.f13723f.m8407a(zVar, z, z2);
        m8432a(a, false, 4, 1, false, false);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: b */
    public PlaybackParameters mo6392b() {
        return this.f13735r;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: c */
    public boolean mo6389c() {
        return !m8437B() && this.f13737t.f16057c.m7008a();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: b */
    public void mo6390b(boolean z) {
        if (z) {
            this.f13736s = null;
        }
        PlaybackInfo a = m8428a(z, z, 1);
        this.f13732o++;
        this.f13723f.m8366i(z);
        m8432a(a, false, 4, 1, false, false);
    }

    /* renamed from: a */
    public void m8429a(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.f13729l != z3) {
            this.f13729l = z3;
            this.f13723f.m8378d(z3);
        }
        if (this.f13728k != z) {
            this.f13728k = z;
            m8432a(this.f13737t, false, 4, 1, false, true);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public void mo6393a(boolean z) {
        if (this.f13731n != z) {
            this.f13731n = z;
            this.f13723f.m8372f(z);
            Iterator<Player.AbstractC4632b> it = this.f13725h.iterator();
            while (it.hasNext()) {
                it.next().onShuffleModeEnabledChanged(z);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public void mo6395a(int i, long j) {
        Timeline g0Var = this.f13737t.f16055a;
        if (i < 0 || (!g0Var.m8757c() && i >= g0Var.mo7036b())) {
            throw new IllegalSeekPositionException(g0Var, i, j);
        }
        this.f13734q = true;
        this.f13732o++;
        if (mo6389c()) {
            C4646o.m6182d("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            this.f13722e.obtainMessage(0, 1, -1, this.f13737t).sendToTarget();
            return;
        }
        this.f13738u = i;
        if (g0Var.m8757c()) {
            this.f13740w = j == -9223372036854775807L ? 0L : j;
            this.f13739v = 0;
        } else {
            long b = j == -9223372036854775807L ? g0Var.m8762a(i, this.f13348a).m8737b() : C.m8807a(j);
            Pair<Object, Long> a = g0Var.m8760a(this.f13348a, this.f13726i, i, b);
            this.f13740w = C.m8806b(b);
            this.f13739v = g0Var.mo7047a(a.first);
        }
        this.f13723f.m8394b(g0Var, i, C.m8807a(j));
        Iterator<Player.AbstractC4632b> it = this.f13725h.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(1);
        }
    }

    /* renamed from: a */
    public void m8431a(@Nullable PlaybackParameters uVar) {
        if (uVar == null) {
            uVar = PlaybackParameters.f16112e;
        }
        this.f13723f.m8391b(uVar);
    }

    /* renamed from: a */
    public PlayerMessage m8430a(PlayerMessage.AbstractC4668b bVar) {
        return new PlayerMessage(this.f13723f, bVar, this.f13737t.f16055a, mo6383h(), this.f13724g);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public int mo6396a(int i) {
        return this.f13720c[i].getTrackType();
    }

    /* renamed from: a */
    public void m8436a(Message message) {
        int i = message.what;
        boolean z = true;
        if (i == 0) {
            PlaybackInfo tVar = (PlaybackInfo) message.obj;
            int i2 = message.arg1;
            if (message.arg2 == -1) {
                z = false;
            }
            m8433a(tVar, i2, z, message.arg2);
        } else if (i == 1) {
            PlaybackParameters uVar = (PlaybackParameters) message.obj;
            if (!this.f13735r.equals(uVar)) {
                this.f13735r = uVar;
                Iterator<Player.AbstractC4632b> it = this.f13725h.iterator();
                while (it.hasNext()) {
                    it.next().onPlaybackParametersChanged(uVar);
                }
            }
        } else if (i == 2) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
            this.f13736s = exoPlaybackException;
            Iterator<Player.AbstractC4632b> it2 = this.f13725h.iterator();
            while (it2.hasNext()) {
                it2.next().onPlayerError(exoPlaybackException);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public final void m8433a(PlaybackInfo tVar, int i, boolean z, int i2) {
        this.f13732o -= i;
        if (this.f13732o == 0) {
            if (tVar.f16058d == -9223372036854775807L) {
                tVar = tVar.m6678a(tVar.f16057c, 0L, tVar.f16059e);
            }
            if ((!this.f13737t.f16055a.m8757c() || this.f13733p) && tVar.f16055a.m8757c()) {
                this.f13739v = 0;
                this.f13738u = 0;
                this.f13740w = 0L;
            }
            int i3 = this.f13733p ? 0 : 2;
            boolean z2 = this.f13734q;
            this.f13733p = false;
            this.f13734q = false;
            m8432a(tVar, z, i2, i3, z2, false);
        }
    }

    /* renamed from: a */
    public final PlaybackInfo m8428a(boolean z, boolean z2, int i) {
        MediaSource.C4574a aVar;
        long j = 0;
        if (z) {
            this.f13738u = 0;
            this.f13739v = 0;
            this.f13740w = 0L;
        } else {
            this.f13738u = mo6383h();
            this.f13739v = m8427y();
            this.f13740w = getCurrentPosition();
        }
        if (z) {
            aVar = this.f13737t.m6675a(this.f13731n, this.f13348a);
        } else {
            aVar = this.f13737t.f16057c;
        }
        if (!z) {
            j = this.f13737t.f16067m;
        }
        return new PlaybackInfo(z2 ? Timeline.f13412a : this.f13737t.f16055a, z2 ? null : this.f13737t.f16056b, aVar, j, z ? -9223372036854775807L : this.f13737t.f16059e, i, false, z2 ? TrackGroupArray.f3517e : this.f13737t.f16062h, z2 ? this.f13719b : this.f13737t.f16063i, aVar, j, 0L, j);
    }

    /* renamed from: a */
    public final void m8432a(PlaybackInfo tVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4 = !this.f13727j.isEmpty();
        this.f13727j.addLast(new C4396b(tVar, this.f13737t, this.f13725h, this.f13721d, z, i, i2, z2, this.f13728k, z3));
        this.f13737t = tVar;
        if (!z4) {
            while (!this.f13727j.isEmpty()) {
                this.f13727j.peekFirst().m8425a();
                this.f13727j.removeFirst();
            }
        }
    }

    /* renamed from: a */
    public final long m8435a(MediaSource.C4574a aVar, long j) {
        long b = C.m8806b(j);
        this.f13737t.f16055a.mo7122a(aVar.f15708a, this.f13726i);
        return b + this.f13726i.m8741e();
    }
}
