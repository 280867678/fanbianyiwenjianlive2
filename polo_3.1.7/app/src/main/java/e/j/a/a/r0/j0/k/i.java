package e.j.a.a.r0.j0.k;

import android.net.Uri;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.android.exoplayer2.Format;
import e.j.a.a.r0.j0.f;
import e.j.a.a.r0.j0.k.j;
import java.util.Collections;
import java.util.List;

/* compiled from: Representation.java */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public final Format f10099a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10100b;

    /* renamed from: c  reason: collision with root package name */
    public final long f10101c;

    /* renamed from: d  reason: collision with root package name */
    public final List<d> f10102d;

    /* renamed from: e  reason: collision with root package name */
    public final h f10103e;

    /* compiled from: Representation.java */
    /* loaded from: classes.dex */
    public static class b extends i implements f {

        /* renamed from: f  reason: collision with root package name */
        public final j.a f10104f;

        public b(String str, long j, Format format, String str2, j.a aVar, List<d> list) {
            super(str, j, format, str2, aVar, list);
            this.f10104f = aVar;
        }

        @Override // e.j.a.a.r0.j0.f
        public long a(long j) {
            return this.f10104f.b(j);
        }

        @Override // e.j.a.a.r0.j0.f
        public h b(long j) {
            return this.f10104f.a(this, j);
        }

        @Override // e.j.a.a.r0.j0.f
        public int c(long j) {
            return this.f10104f.a(j);
        }

        @Override // e.j.a.a.r0.j0.k.i
        public String c() {
            return null;
        }

        @Override // e.j.a.a.r0.j0.k.i
        public f d() {
            return this;
        }

        @Override // e.j.a.a.r0.j0.k.i
        public h e() {
            return null;
        }

        @Override // e.j.a.a.r0.j0.f
        public long a(long j, long j2) {
            return this.f10104f.a(j, j2);
        }

        @Override // e.j.a.a.r0.j0.f
        public long b(long j, long j2) {
            return this.f10104f.b(j, j2);
        }

        @Override // e.j.a.a.r0.j0.f
        public boolean a() {
            return this.f10104f.c();
        }

        @Override // e.j.a.a.r0.j0.f
        public long b() {
            return this.f10104f.b();
        }
    }

    /* compiled from: Representation.java */
    /* loaded from: classes.dex */
    public static class c extends i {

        /* renamed from: f  reason: collision with root package name */
        public final String f10105f;

        /* renamed from: g  reason: collision with root package name */
        public final h f10106g;

        /* renamed from: h  reason: collision with root package name */
        public final k f10107h;

        public c(String str, long j, Format format, String str2, j.e eVar, List<d> list, String str3, long j2) {
            super(str, j, format, str2, eVar, list);
            String str4;
            Uri.parse(str2);
            this.f10106g = eVar.b();
            k kVar = null;
            if (str3 != null) {
                str4 = str3;
            } else if (str != null) {
                str4 = str + InstructionFileId.DOT + format.f2373b + InstructionFileId.DOT + j;
            } else {
                str4 = null;
            }
            this.f10105f = str4;
            this.f10107h = this.f10106g == null ? new k(new h(null, 0L, j2)) : kVar;
        }

        @Override // e.j.a.a.r0.j0.k.i
        public String c() {
            return this.f10105f;
        }

        @Override // e.j.a.a.r0.j0.k.i
        public f d() {
            return this.f10107h;
        }

        @Override // e.j.a.a.r0.j0.k.i
        public h e() {
            return this.f10106g;
        }
    }

    public static i a(String str, long j, Format format, String str2, j jVar, List<d> list) {
        return a(str, j, format, str2, jVar, list, null);
    }

    public abstract String c();

    public abstract f d();

    public abstract h e();

    public h f() {
        return this.f10103e;
    }

    public i(String str, long j, Format format, String str2, j jVar, List<d> list) {
        List<d> list2;
        this.f10099a = format;
        this.f10100b = str2;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f10102d = list2;
        this.f10103e = jVar.a(this);
        this.f10101c = jVar.a();
    }

    public static i a(String str, long j, Format format, String str2, j jVar, List<d> list, String str3) {
        if (jVar instanceof j.e) {
            return new c(str, j, format, str2, (j.e) jVar, list, str3, -1L);
        }
        if (jVar instanceof j.a) {
            return new b(str, j, format, str2, (j.a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }
}
