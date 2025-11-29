package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0015B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0096\u0002J\u0013\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, m10020e = {"Lkotlin/ranges/LongRange;", "Lkotlin/ranges/LongProgression;", "Lkotlin/ranges/ClosedRange;", "", C6639b.f21503L, "endInclusive", "(JJ)V", "getEndInclusive", "()Ljava/lang/Long;", "getStart", "contains", "", "value", "equals", "other", "", "hashCode", "", "isEmpty", "toString", "", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.i.n */
/* loaded from: classes.dex */
public final class C19453n extends C19450l implements AbstractC19442g<Long> {

    /* renamed from: b */
    public static final C19454a f60018b = new C19454a(null);
    @AbstractC21186d

    /* renamed from: c */
    private static final C19453n f60019c = new C19453n(1, 0);

    public C19453n(long j, long j2) {
        super(j, j2, 1L);
    }

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    public /* synthetic */ boolean mo11036a(Long l) {
        return m11182a(l.longValue());
    }

    @AbstractC21186d
    /* renamed from: f */
    public Long mo11033g() {
        return Long.valueOf(m11188a());
    }

    @AbstractC21186d
    /* renamed from: h */
    public Long mo11031i() {
        return Long.valueOf(m11187b());
    }

    /* renamed from: a */
    public boolean m11182a(long j) {
        return m11188a() <= j && j <= m11187b();
    }

    @Override // kotlin.p505i.C19450l, kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    public boolean mo11035e() {
        return m11188a() > m11187b();
    }

    @Override // kotlin.p505i.C19450l
    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19453n) {
            if (!mo11035e() || !((C19453n) obj).mo11035e()) {
                C19453n nVar = (C19453n) obj;
                if (!(m11188a() == nVar.m11188a() && m11187b() == nVar.m11187b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.p505i.C19450l
    public int hashCode() {
        if (mo11035e()) {
            return -1;
        }
        return (int) ((31 * (m11188a() ^ (m11188a() >>> 32))) + (m11187b() ^ (m11187b() >>> 32)));
    }

    @Override // kotlin.p505i.C19450l
    @AbstractC21186d
    public String toString() {
        return m11188a() + ".." + m11187b();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/ranges/LongRange$Companion;", "", "()V", "EMPTY", "Lkotlin/ranges/LongRange;", "getEMPTY", "()Lkotlin/ranges/LongRange;", "kotlin-stdlib"})
    /* renamed from: kotlin.i.n$a */
    /* loaded from: classes.dex */
    public static final class C19454a {
        private C19454a() {
        }

        public /* synthetic */ C19454a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19453n m11178a() {
            return C19453n.f60019c;
        }
    }
}
