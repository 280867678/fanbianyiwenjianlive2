package tencent.p432n5;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import tencent.p120d5.ExtractorOutput;
import tencent.p583s1.outline;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.i0 */
/* loaded from: classes.dex */
public interface TsPayloadReader {

    /* compiled from: TsPayloadReader.java */
    /* renamed from: tencent.n5.i0$a */
    /* loaded from: classes.dex */
    public static final class C3397a {

        /* renamed from: a */
        public final String f14405a;

        /* renamed from: b */
        public final byte[] f14406b;

        public C3397a(String str, int i, byte[] bArr) {
            this.f14405a = str;
            this.f14406b = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: tencent.n5.i0$b */
    /* loaded from: classes.dex */
    public static final class C3398b {

        /* renamed from: a */
        public final int f14407a;

        /* renamed from: b */
        public final String f14408b;

        /* renamed from: c */
        public final List<C3397a> f14409c;

        /* renamed from: d */
        public final byte[] f14410d;

        public C3398b(int i, String str, List<C3397a> list, byte[] bArr) {
            List<C3397a> list2;
            this.f14407a = i;
            this.f14408b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f14409c = list2;
            this.f14410d = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: tencent.n5.i0$c */
    /* loaded from: classes.dex */
    public interface AbstractC3399c {
        /* renamed from: a */
        SparseArray<TsPayloadReader> mo6860a();

        /* renamed from: b */
        TsPayloadReader mo6859b(int i, C3398b bVar);
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: tencent.n5.i0$d */
    /* loaded from: classes.dex */
    public static final class C3400d {

        /* renamed from: a */
        public final String f14411a;

        /* renamed from: b */
        public final int f14412b;

        /* renamed from: c */
        public final int f14413c;

        /* renamed from: d */
        public int f14414d;

        /* renamed from: e */
        public String f14415e;

        public C3400d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(12);
                sb.append(i);
                sb.append("/");
                str = sb.toString();
            } else {
                str = "";
            }
            this.f14411a = str;
            this.f14412b = i2;
            this.f14413c = i3;
            this.f14414d = Integer.MIN_VALUE;
            this.f14415e = "";
        }

        /* renamed from: a */
        public void m6870a() {
            int i = this.f14414d;
            int i2 = i == Integer.MIN_VALUE ? this.f14412b : i + this.f14413c;
            this.f14414d = i2;
            String str = this.f14411a;
            this.f14415e = outline.m3609p(outline.m3657I(str, 11), str, i2);
        }

        /* renamed from: b */
        public String m6869b() {
            if (this.f14414d != Integer.MIN_VALUE) {
                return this.f14415e;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        /* renamed from: c */
        public int m6868c() {
            int i = this.f14414d;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    /* renamed from: a */
    void mo6835a();

    /* renamed from: b */
    void mo6834b(TimestampAdjuster l0Var, ExtractorOutput iVar, C3400d dVar);

    /* renamed from: c */
    void mo6833c(ParsableByteArray b0Var, int i);
}
