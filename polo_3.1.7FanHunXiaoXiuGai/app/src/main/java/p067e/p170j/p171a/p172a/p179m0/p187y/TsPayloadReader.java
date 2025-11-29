package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.e0 */
/* loaded from: classes.dex */
public interface TsPayloadReader {

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e.j.a.a.m0.y.e0$a */
    /* loaded from: classes.dex */
    public static final class C4460a {

        /* renamed from: a */
        public final String f14520a;

        /* renamed from: b */
        public final byte[] f14521b;

        public C4460a(String str, int i, byte[] bArr) {
            this.f14520a = str;
            this.f14521b = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e.j.a.a.m0.y.e0$b */
    /* loaded from: classes.dex */
    public static final class C4461b {

        /* renamed from: a */
        public final int f14522a;

        /* renamed from: b */
        public final String f14523b;

        /* renamed from: c */
        public final List<C4460a> f14524c;

        /* renamed from: d */
        public final byte[] f14525d;

        public C4461b(int i, String str, List<C4460a> list, byte[] bArr) {
            List<C4460a> list2;
            this.f14522a = i;
            this.f14523b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f14524c = list2;
            this.f14525d = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e.j.a.a.m0.y.e0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4462c {
        /* renamed from: a */
        SparseArray<TsPayloadReader> mo7905a();

        /* renamed from: a */
        TsPayloadReader mo7903a(int i, C4461b bVar);
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e.j.a.a.m0.y.e0$d */
    /* loaded from: classes.dex */
    public static final class C4463d {

        /* renamed from: a */
        public final String f14526a;

        /* renamed from: b */
        public final int f14527b;

        /* renamed from: c */
        public final int f14528c;

        /* renamed from: d */
        public int f14529d;

        /* renamed from: e */
        public String f14530e;

        public C4463d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        /* renamed from: a */
        public void m7940a() {
            int i = this.f14529d;
            this.f14529d = i == Integer.MIN_VALUE ? this.f14527b : i + this.f14528c;
            this.f14530e = this.f14526a + this.f14529d;
        }

        /* renamed from: b */
        public String m7939b() {
            m7937d();
            return this.f14530e;
        }

        /* renamed from: c */
        public int m7938c() {
            m7937d();
            return this.f14529d;
        }

        /* renamed from: d */
        public final void m7937d() {
            if (this.f14529d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public C4463d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + "/";
            } else {
                str = "";
            }
            this.f14526a = str;
            this.f14527b = i2;
            this.f14528c = i3;
            this.f14529d = Integer.MIN_VALUE;
        }
    }

    /* renamed from: a */
    void mo7811a();

    /* renamed from: a */
    void mo7810a(TimestampAdjuster f0Var, ExtractorOutput iVar, C4463d dVar);

    /* renamed from: a */
    void mo7809a(ParsableByteArray vVar, int i) throws ParserException;
}
