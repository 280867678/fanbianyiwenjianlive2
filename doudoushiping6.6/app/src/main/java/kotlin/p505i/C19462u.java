package kotlin.p505i;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19167au;
import kotlin.C19195bk;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0017B\u0018\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u001b\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0017\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\t\u0010\bø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m10020e = {"Lkotlin/ranges/UIntRange;", "Lkotlin/ranges/UIntProgression;", "Lkotlin/ranges/ClosedRange;", "Lkotlin/UInt;", C6639b.f21503L, "endInclusive", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEndInclusive", "()Lkotlin/UInt;", "getStart", "contains", "", "value", "contains-WZ4Q5Ns", "(I)Z", "equals", "other", "", "hashCode", "", "isEmpty", "toString", "", "Companion", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.i.u */
/* loaded from: classes.dex */
public final class C19462u extends C19459s implements AbstractC19442g<C19167au> {

    /* renamed from: b */
    public static final C19463a f60028b = new C19463a(null);
    @AbstractC21186d

    /* renamed from: c */
    private static final C19462u f60029c = new C19462u(-1, 0, null);

    private C19462u(int i, int i2) {
        super(i, i2, 1, null);
    }

    public /* synthetic */ C19462u(int i, int i2, C19599u uVar) {
        this(i, i2);
    }

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    public /* synthetic */ boolean mo11036a(C19167au auVar) {
        return m11048a(auVar.m14365b());
    }

    @AbstractC21186d
    /* renamed from: f */
    public C19167au mo11033g() {
        return C19167au.m14359c(m11054a());
    }

    @AbstractC21186d
    /* renamed from: h */
    public C19167au mo11031i() {
        return C19167au.m14359c(m11053b());
    }

    /* renamed from: a */
    public boolean m11048a(int i) {
        return C19195bk.m14084a(m11054a(), i) <= 0 && C19195bk.m14084a(i, m11053b()) <= 0;
    }

    @Override // kotlin.p505i.C19459s, kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    public boolean mo11035e() {
        return C19195bk.m14084a(m11054a(), m11053b()) > 0;
    }

    @Override // kotlin.p505i.C19459s
    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19462u) {
            if (!mo11035e() || !((C19462u) obj).mo11035e()) {
                C19462u uVar = (C19462u) obj;
                if (!(m11054a() == uVar.m11054a() && m11053b() == uVar.m11053b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.p505i.C19459s
    public int hashCode() {
        if (mo11035e()) {
            return -1;
        }
        return (m11054a() * 31) + m11053b();
    }

    @Override // kotlin.p505i.C19459s
    @AbstractC21186d
    public String toString() {
        return C19167au.m14371a(m11054a()) + ".." + C19167au.m14371a(m11053b());
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/ranges/UIntRange$Companion;", "", "()V", "EMPTY", "Lkotlin/ranges/UIntRange;", "getEMPTY", "()Lkotlin/ranges/UIntRange;", "kotlin-stdlib"})
    /* renamed from: kotlin.i.u$a */
    /* loaded from: classes.dex */
    public static final class C19463a {
        private C19463a() {
        }

        public /* synthetic */ C19463a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19462u m11044a() {
            return C19462u.f60029c;
        }
    }
}
