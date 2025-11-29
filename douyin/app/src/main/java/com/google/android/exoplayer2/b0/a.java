package com.google.android.exoplayer2.b0;

import android.net.NetworkInfo;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.b0.b;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.d;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.video.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

/* compiled from: AnalyticsCollector.java */
/* loaded from: classes.dex */
public class a implements Player.b, d, com.google.android.exoplayer2.audio.d, f, t, c.a, com.google.android.exoplayer2.drm.c {
    private final com.google.android.exoplayer2.util.c p0;
    @MonotonicNonNull
    private Player s0;
    private final CopyOnWriteArraySet<com.google.android.exoplayer2.b0.b> o0 = new CopyOnWriteArraySet<>();
    private final b r0 = new b();
    private final a0.c q0 = new a0.c();

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: com.google.android.exoplayer2.b0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0179a {
        public a a(@Nullable Player player, com.google.android.exoplayer2.util.c cVar) {
            return new a(player, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnalyticsCollector.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        private c f4535c;

        /* renamed from: d  reason: collision with root package name */
        private c f4536d;
        private boolean f;

        /* renamed from: a  reason: collision with root package name */
        private final ArrayList<c> f4533a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private final a0.b f4534b = new a0.b();
        private a0 e = a0.f4443a;

        private void h() {
            if (!this.f4533a.isEmpty()) {
                this.f4535c = this.f4533a.get(0);
            }
        }

        @Nullable
        public c b() {
            if (this.f4533a.isEmpty()) {
                return null;
            }
            ArrayList<c> arrayList = this.f4533a;
            return arrayList.get(arrayList.size() - 1);
        }

        @Nullable
        public c c() {
            if (this.f4533a.isEmpty() || this.e.c() || this.f) {
                return null;
            }
            return this.f4533a.get(0);
        }

        @Nullable
        public c d() {
            return this.f4536d;
        }

        public boolean e() {
            return this.f;
        }

        public void f() {
            this.f = false;
            h();
        }

        public void g() {
            this.f = true;
        }

        @Nullable
        public c a() {
            return this.f4535c;
        }

        public void a(int i) {
            h();
        }

        @Nullable
        public s.a b(int i) {
            a0 a0Var = this.e;
            if (a0Var == null) {
                return null;
            }
            int a2 = a0Var.a();
            s.a aVar = null;
            for (int i2 = 0; i2 < this.f4533a.size(); i2++) {
                c cVar = this.f4533a.get(i2);
                int i3 = cVar.f4538b.f5281a;
                if (i3 < a2 && this.e.a(i3, this.f4534b).f4446c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = cVar.f4538b;
                }
            }
            return aVar;
        }

        public void c(int i, s.a aVar) {
            this.f4536d = new c(i, aVar);
        }

        public void a(a0 a0Var) {
            for (int i = 0; i < this.f4533a.size(); i++) {
                ArrayList<c> arrayList = this.f4533a;
                arrayList.set(i, a(arrayList.get(i), a0Var));
            }
            c cVar = this.f4536d;
            if (cVar != null) {
                this.f4536d = a(cVar, a0Var);
            }
            this.e = a0Var;
            h();
        }

        public void b(int i, s.a aVar) {
            c cVar = new c(i, aVar);
            this.f4533a.remove(cVar);
            if (cVar.equals(this.f4536d)) {
                this.f4536d = this.f4533a.isEmpty() ? null : this.f4533a.get(0);
            }
        }

        public void a(int i, s.a aVar) {
            this.f4533a.add(new c(i, aVar));
            if (this.f4533a.size() == 1 && !this.e.c()) {
                h();
            }
        }

        private c a(c cVar, a0 a0Var) {
            int a2;
            return (a0Var.c() || this.e.c() || (a2 = a0Var.a(this.e.a(cVar.f4538b.f5281a, this.f4534b, true).f4445b)) == -1) ? cVar : new c(a0Var.a(a2, this.f4534b).f4446c, cVar.f4538b.a(a2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnalyticsCollector.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f4537a;

        /* renamed from: b  reason: collision with root package name */
        public final s.a f4538b;

        public c(int i, s.a aVar) {
            this.f4537a = i;
            this.f4538b = aVar;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f4537a == cVar.f4537a && this.f4538b.equals(cVar.f4538b);
        }

        public int hashCode() {
            return (this.f4537a * 31) + this.f4538b.hashCode();
        }
    }

    protected a(@Nullable Player player, com.google.android.exoplayer2.util.c cVar) {
        this.s0 = player;
        this.p0 = (com.google.android.exoplayer2.util.c) com.google.android.exoplayer2.util.a.a(cVar);
    }

    private b.a h() {
        return a(this.r0.a());
    }

    private b.a i() {
        return a(this.r0.b());
    }

    private b.a j() {
        return a(this.r0.c());
    }

    private b.a k() {
        return a(this.r0.d());
    }

    public void a(com.google.android.exoplayer2.b0.b bVar) {
        this.o0.add(bVar);
    }

    public void b(com.google.android.exoplayer2.b0.b bVar) {
        this.o0.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void c(com.google.android.exoplayer2.decoder.d dVar) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void d(com.google.android.exoplayer2.decoder.d dVar) {
        b.a h = h();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(h, 2, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void e() {
        if (this.r0.e()) {
            this.r0.f();
            b.a j = j();
            Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
            while (it.hasNext()) {
                it.next().a(j);
            }
        }
    }

    public final void f() {
        if (!this.r0.e()) {
            b.a j = j();
            this.r0.g();
            Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
            while (it.hasNext()) {
                it.next().f(j);
            }
        }
    }

    public final void g() {
        for (c cVar : new ArrayList(this.r0.f4533a)) {
            b(cVar.f4537a, cVar.f4538b);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void onRepeatModeChanged(int i) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(j, i);
        }
    }

    public void a(Player player) {
        com.google.android.exoplayer2.util.a.b(this.s0 == null);
        this.s0 = (Player) com.google.android.exoplayer2.util.a.a(player);
    }

    @Override // com.google.android.exoplayer2.audio.d
    public final void b(com.google.android.exoplayer2.decoder.d dVar) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, 1, dVar);
        }
    }

    public final void a(int i, int i2) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, i, i2);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void c(int i, s.a aVar) {
        this.r0.a(i, aVar);
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().e(d2);
        }
    }

    protected Set<com.google.android.exoplayer2.b0.b> d() {
        return Collections.unmodifiableSet(this.o0);
    }

    @Override // com.google.android.exoplayer2.audio.d
    public final void b(String str, long j, long j2) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, 1, str, j2);
        }
    }

    protected b.a d(int i, @Nullable s.a aVar) {
        com.google.android.exoplayer2.util.a.a(this.s0);
        long a2 = this.p0.a();
        a0 x = this.s0.x();
        long j = 0;
        if (i == this.s0.n()) {
            if (aVar == null || !aVar.a()) {
                j = this.s0.q();
            } else if (this.s0.u() == aVar.f5282b && this.s0.k() == aVar.f5283c) {
                j = this.s0.getCurrentPosition();
            }
        } else if (i < x.b() && (aVar == null || !aVar.a())) {
            j = x.a(i, this.q0).a();
        }
        return new b.a(a2, x, i, aVar, j, this.s0.getCurrentPosition(), this.s0.t() - this.s0.q());
    }

    public final void a(@Nullable NetworkInfo networkInfo) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, networkInfo);
        }
    }

    @Override // com.google.android.exoplayer2.audio.d
    public final void b(Format format) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, 1, format);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void c(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().c(d2, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.metadata.d
    public final void a(Metadata metadata) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, metadata);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void b(int i, s.a aVar) {
        this.r0.b(i, aVar);
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().c(d2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void c() {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().h(k);
        }
    }

    @Override // com.google.android.exoplayer2.audio.d
    public final void a(int i) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().d(k, i);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void b(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(d2, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.d
    public final void a(int i, long j, long j2) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(k, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void b(int i, @Nullable s.a aVar, t.c cVar) {
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(d2, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.d
    public final void a(com.google.android.exoplayer2.decoder.d dVar) {
        b.a h = h();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(h, 1, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void b(boolean z) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void a(String str, long j, long j2) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, 2, str, j2);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void b(int i) {
        this.r0.a(i);
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, i);
        }
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void a(Format format) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, 2, format);
        }
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void a(int i, long j) {
        b.a h = h();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(h, i, j);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c.a
    public final void b(int i, long j, long j2) {
        b.a i2 = i();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(i2, i, j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void a(int i, int i2, int i3, float f) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, i, i2, i3, f);
        }
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void b() {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().d(k);
        }
    }

    @Override // com.google.android.exoplayer2.video.f
    public final void a(Surface surface) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, surface);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(d2, bVar, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(d2, bVar, cVar, iOException, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void a(int i, s.a aVar) {
        this.r0.c(i, aVar);
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().g(d2);
        }
    }

    @Override // com.google.android.exoplayer2.source.t
    public final void a(int i, @Nullable s.a aVar, t.c cVar) {
        b.a d2 = d(i, aVar);
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(d2, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void a(a0 a0Var, @Nullable Object obj, int i) {
        this.r0.a(a0Var);
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().c(j, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void a(TrackGroupArray trackGroupArray, g gVar) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, trackGroupArray, gVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void a(boolean z) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void a(boolean z, int i) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, z, i);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void a(ExoPlaybackException exoPlaybackException) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, exoPlaybackException);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public final void a(com.google.android.exoplayer2.s sVar) {
        b.a j = j();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(j, sVar);
        }
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void a(Exception exc) {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(k, exc);
        }
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void a() {
        b.a k = k();
        Iterator<com.google.android.exoplayer2.b0.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().b(k);
        }
    }

    private b.a a(@Nullable c cVar) {
        if (cVar != null) {
            return d(cVar.f4537a, cVar.f4538b);
        }
        int n = ((Player) com.google.android.exoplayer2.util.a.a(this.s0)).n();
        return d(n, this.r0.b(n));
    }
}
