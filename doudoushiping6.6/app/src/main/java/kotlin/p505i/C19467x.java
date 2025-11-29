package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19173ay;
import kotlin.C19195bk;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0017B\u0018\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u001b\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0017\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\t\u0010\bø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m10020e = {"Lkotlin/ranges/ULongRange;", "Lkotlin/ranges/ULongProgression;", "Lkotlin/ranges/ClosedRange;", "Lkotlin/ULong;", C6639b.f21503L, "endInclusive", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEndInclusive", "()Lkotlin/ULong;", "getStart", "contains", "", "value", "contains-VKZWuLQ", "(J)Z", "equals", "other", "", "hashCode", "", "isEmpty", "toString", "", "Companion", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.i.x */
/* loaded from: classes.dex */
public final class C19467x extends C19464v implements AbstractC19442g<C19173ay> {

    /* renamed from: b */
    public static final C19468a f60038b = new C19468a(null);
    @AbstractC21186d

    /* renamed from: c */
    private static final C19467x f60039c = new C19467x(-1, 0, null);

    private C19467x(long j, long j2) {
        super(j, j2, 1L, null);
    }

    public /* synthetic */ C19467x(long j, long j2, C19599u uVar) {
        this(j, j2);
    }

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    public /* synthetic */ boolean mo11036a(C19173ay ayVar) {
        return m11037a(ayVar.m14285b());
    }

    @AbstractC21186d
    /* renamed from: f */
    public C19173ay mo11033g() {
        return C19173ay.m14279c(m11043a());
    }

    @AbstractC21186d
    /* renamed from: h */
    public C19173ay mo11031i() {
        return C19173ay.m14279c(m11042b());
    }

    /* renamed from: a */
    public boolean m11037a(long j) {
        return C19195bk.m14081a(m11043a(), j) <= 0 && C19195bk.m14081a(j, m11042b()) <= 0;
    }

    @Override // kotlin.p505i.C19464v, kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    public boolean mo11035e() {
        return C19195bk.m14081a(m11043a(), m11042b()) > 0;
    }

    @Override // kotlin.p505i.C19464v
    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19467x) {
            if (!mo11035e() || !((C19467x) obj).mo11035e()) {
                C19467x xVar = (C19467x) obj;
                if (!(m11043a() == xVar.m11043a() && m11042b() == xVar.m11042b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.p505i.C19464v
    public int hashCode() {
        if (mo11035e()) {
            return -1;
        }
        return ((int) C19173ay.m14284b(m11042b() ^ C19173ay.m14284b(m11042b() >>> 32))) + (((int) C19173ay.m14284b(m11043a() ^ C19173ay.m14284b(m11043a() >>> 32))) * 31);
    }

    @Override // kotlin.p505i.C19464v
    @AbstractC21186d
    public String toString() {
        return C19173ay.m14291a(m11043a()) + ".." + C19173ay.m14291a(m11042b());
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/ranges/ULongRange$Companion;", "", "()V", "EMPTY", "Lkotlin/ranges/ULongRange;", "getEMPTY", "()Lkotlin/ranges/ULongRange;", "kotlin-stdlib"})
    /* renamed from: kotlin.i.x$a */
    /* loaded from: classes.dex */
    public static final class C19468a {
        private C19468a() {
        }

        public /* synthetic */ C19468a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19467x m11029a() {
            return C19467x.f60039c;
        }
    }
}
