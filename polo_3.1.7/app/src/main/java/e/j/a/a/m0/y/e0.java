package e.j.a.a.m0.y;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.i;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.v;
import java.util.Collections;
import java.util.List;

/* compiled from: TsPayloadReader.java */
/* loaded from: classes.dex */
public interface e0 {

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f9581a;

        /* renamed from: b  reason: collision with root package name */
        public final byte[] f9582b;

        public a(String str, int i2, byte[] bArr) {
            this.f9581a = str;
            this.f9582b = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f9583a;

        /* renamed from: b  reason: collision with root package name */
        public final String f9584b;

        /* renamed from: c  reason: collision with root package name */
        public final List<a> f9585c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f9586d;

        public b(int i2, String str, List<a> list, byte[] bArr) {
            List<a> list2;
            this.f9583a = i2;
            this.f9584b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f9585c = list2;
            this.f9586d = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public interface c {
        SparseArray<e0> a();

        e0 a(int i2, b bVar);
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final String f9587a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9588b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9589c;

        /* renamed from: d  reason: collision with root package name */
        public int f9590d;

        /* renamed from: e  reason: collision with root package name */
        public String f9591e;

        public d(int i2, int i3) {
            this(Integer.MIN_VALUE, i2, i3);
        }

        public void a() {
            int i2 = this.f9590d;
            this.f9590d = i2 == Integer.MIN_VALUE ? this.f9588b : i2 + this.f9589c;
            this.f9591e = this.f9587a + this.f9590d;
        }

        public String b() {
            d();
            return this.f9591e;
        }

        public int c() {
            d();
            return this.f9590d;
        }

        public final void d() {
            if (this.f9590d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public d(int i2, int i3, int i4) {
            String str;
            if (i2 != Integer.MIN_VALUE) {
                str = i2 + "/";
            } else {
                str = "";
            }
            this.f9587a = str;
            this.f9588b = i3;
            this.f9589c = i4;
            this.f9590d = Integer.MIN_VALUE;
        }
    }

    void a();

    void a(f0 f0Var, i iVar, d dVar);

    void a(v vVar, int i2) throws ParserException;
}
