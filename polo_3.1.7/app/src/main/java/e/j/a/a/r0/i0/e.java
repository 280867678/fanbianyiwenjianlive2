package e.j.a.a.r0.i0;

import android.support.annotation.Nullable;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.f;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: ChunkExtractorWrapper.java */
/* loaded from: classes.dex */
public final class e implements i {

    /* renamed from: b  reason: collision with root package name */
    public final g f9930b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9931c;

    /* renamed from: d  reason: collision with root package name */
    public final Format f9932d;

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray<a> f9933e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    public boolean f9934f;

    /* renamed from: g  reason: collision with root package name */
    public b f9935g;

    /* renamed from: h  reason: collision with root package name */
    public long f9936h;

    /* renamed from: i  reason: collision with root package name */
    public o f9937i;
    public Format[] j;

    /* compiled from: ChunkExtractorWrapper.java */
    /* loaded from: classes.dex */
    public interface b {
        q a(int i2, int i3);
    }

    public e(g gVar, int i2, Format format) {
        this.f9930b = gVar;
        this.f9931c = i2;
        this.f9932d = format;
    }

    public void a(@Nullable b bVar, long j, long j2) {
        this.f9935g = bVar;
        this.f9936h = j2;
        if (!this.f9934f) {
            this.f9930b.a(this);
            if (j != -9223372036854775807L) {
                this.f9930b.a(0L, j);
            }
            this.f9934f = true;
            return;
        }
        g gVar = this.f9930b;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        gVar.a(0L, j);
        for (int i2 = 0; i2 < this.f9933e.size(); i2++) {
            this.f9933e.valueAt(i2).a(bVar, j2);
        }
    }

    public Format[] b() {
        return this.j;
    }

    public o c() {
        return this.f9937i;
    }

    /* compiled from: ChunkExtractorWrapper.java */
    /* loaded from: classes.dex */
    public static final class a implements q {

        /* renamed from: a  reason: collision with root package name */
        public final int f9938a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9939b;

        /* renamed from: c  reason: collision with root package name */
        public final Format f9940c;

        /* renamed from: d  reason: collision with root package name */
        public final f f9941d = new f();

        /* renamed from: e  reason: collision with root package name */
        public Format f9942e;

        /* renamed from: f  reason: collision with root package name */
        public q f9943f;

        /* renamed from: g  reason: collision with root package name */
        public long f9944g;

        public a(int i2, int i3, Format format) {
            this.f9938a = i2;
            this.f9939b = i3;
            this.f9940c = format;
        }

        public void a(b bVar, long j) {
            if (bVar == null) {
                this.f9943f = this.f9941d;
                return;
            }
            this.f9944g = j;
            this.f9943f = bVar.a(this.f9938a, this.f9939b);
            Format format = this.f9942e;
            if (format != null) {
                this.f9943f.a(format);
            }
        }

        @Override // e.j.a.a.m0.q
        public void a(Format format) {
            Format format2 = this.f9940c;
            if (format2 != null) {
                format = format.a(format2);
            }
            this.f9942e = format;
            this.f9943f.a(this.f9942e);
        }

        @Override // e.j.a.a.m0.q
        public int a(h hVar, int i2, boolean z) throws IOException, InterruptedException {
            return this.f9943f.a(hVar, i2, z);
        }

        @Override // e.j.a.a.m0.q
        public void a(v vVar, int i2) {
            this.f9943f.a(vVar, i2);
        }

        @Override // e.j.a.a.m0.q
        public void a(long j, int i2, int i3, int i4, q.a aVar) {
            long j2 = this.f9944g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f9943f = this.f9941d;
            }
            this.f9943f.a(j, i2, i3, i4, aVar);
        }
    }

    @Override // e.j.a.a.m0.i
    public q a(int i2, int i3) {
        a aVar = this.f9933e.get(i2);
        if (aVar == null) {
            e.j.a.a.w0.e.b(this.j == null);
            aVar = new a(i2, i3, i3 == this.f9931c ? this.f9932d : null);
            aVar.a(this.f9935g, this.f9936h);
            this.f9933e.put(i2, aVar);
        }
        return aVar;
    }

    @Override // e.j.a.a.m0.i
    public void a() {
        Format[] formatArr = new Format[this.f9933e.size()];
        for (int i2 = 0; i2 < this.f9933e.size(); i2++) {
            formatArr[i2] = this.f9933e.valueAt(i2).f9942e;
        }
        this.j = formatArr;
    }

    @Override // e.j.a.a.m0.i
    public void a(o oVar) {
        this.f9937i = oVar;
    }
}
