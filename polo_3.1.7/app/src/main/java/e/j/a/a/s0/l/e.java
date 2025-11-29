package e.j.a.a.s0.l;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.s0.f;
import e.j.a.a.s0.h;
import e.j.a.a.s0.i;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* compiled from: CeaDecoder.java */
/* loaded from: classes.dex */
public abstract class e implements f {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayDeque<b> f10426a = new ArrayDeque<>();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayDeque<i> f10427b;

    /* renamed from: c  reason: collision with root package name */
    public final PriorityQueue<b> f10428c;

    /* renamed from: d  reason: collision with root package name */
    public b f10429d;

    /* renamed from: e  reason: collision with root package name */
    public long f10430e;

    /* renamed from: f  reason: collision with root package name */
    public long f10431f;

    /* compiled from: CeaDecoder.java */
    /* loaded from: classes.dex */
    public static final class b extends h implements Comparable<b> {

        /* renamed from: h  reason: collision with root package name */
        public long f10432h;

        public b() {
        }

        /* renamed from: a */
        public int compareTo(@NonNull b bVar) {
            if (d() != bVar.d()) {
                return d() ? 1 : -1;
            }
            long j = this.f9097e - bVar.f9097e;
            if (j == 0) {
                j = this.f10432h - bVar.f10432h;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* compiled from: CeaDecoder.java */
    /* loaded from: classes.dex */
    public final class c extends i {
        public c() {
        }

        @Override // e.j.a.a.j0.f
        public final void f() {
            e.this.a((i) this);
        }
    }

    public e() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.f10426a.add(new b());
        }
        this.f10427b = new ArrayDeque<>();
        for (int i3 = 0; i3 < 2; i3++) {
            this.f10427b.add(new c());
        }
        this.f10428c = new PriorityQueue<>();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public abstract void a(h hVar);

    public abstract e.j.a.a.s0.e c();

    public abstract boolean d();

    @Override // e.j.a.a.j0.c
    public void flush() {
        this.f10431f = 0L;
        this.f10430e = 0L;
        while (!this.f10428c.isEmpty()) {
            a(this.f10428c.poll());
        }
        b bVar = this.f10429d;
        if (bVar != null) {
            a(bVar);
            this.f10429d = null;
        }
    }

    @Override // e.j.a.a.j0.c
    public void release() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.j0.c
    public h b() throws SubtitleDecoderException {
        e.j.a.a.w0.e.b(this.f10429d == null);
        if (this.f10426a.isEmpty()) {
            return null;
        }
        this.f10429d = this.f10426a.pollFirst();
        return this.f10429d;
    }

    @Override // e.j.a.a.s0.f
    public void a(long j) {
        this.f10430e = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.j.a.a.j0.c
    public i a() throws SubtitleDecoderException {
        if (this.f10427b.isEmpty()) {
            return null;
        }
        while (!this.f10428c.isEmpty() && this.f10428c.peek().f9097e <= this.f10430e) {
            b poll = this.f10428c.poll();
            if (poll.d()) {
                i pollFirst = this.f10427b.pollFirst();
                pollFirst.b(4);
                a(poll);
                return pollFirst;
            }
            a((h) poll);
            if (d()) {
                e.j.a.a.s0.e c2 = c();
                if (!poll.c()) {
                    i pollFirst2 = this.f10427b.pollFirst();
                    pollFirst2.a(poll.f9097e, c2, RecyclerView.FOREVER_NS);
                    a(poll);
                    return pollFirst2;
                }
            }
            a(poll);
        }
        return null;
    }

    /* renamed from: b */
    public void a(h hVar) throws SubtitleDecoderException {
        e.j.a.a.w0.e.a(hVar == this.f10429d);
        if (hVar.c()) {
            a(this.f10429d);
        } else {
            b bVar = this.f10429d;
            long j = this.f10431f;
            this.f10431f = 1 + j;
            bVar.f10432h = j;
            this.f10428c.add(this.f10429d);
        }
        this.f10429d = null;
    }

    public final void a(b bVar) {
        bVar.b();
        this.f10426a.add(bVar);
    }

    public void a(i iVar) {
        iVar.b();
        this.f10427b.add(iVar);
    }
}
