package kotlin.p505i;

import android.support.p014f.C0460a;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.lang.Comparable;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.AbstractC19442g;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0016\u0010\u0005\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0013"}, m10020e = {"Lkotlin/ranges/ComparableRange;", C0460a.f1912er, "", "Lkotlin/ranges/ClosedRange;", C6639b.f21503L, "endInclusive", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)V", "getEndInclusive", "()Ljava/lang/Comparable;", "Ljava/lang/Comparable;", "getStart", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlin-stdlib"})
/* renamed from: kotlin.i.h */
/* loaded from: classes.dex */
class C19444h<T extends Comparable<? super T>> implements AbstractC19442g<T> {
    @AbstractC21186d

    /* renamed from: a */
    private final T f59998a;
    @AbstractC21186d

    /* renamed from: b */
    private final T f59999b;

    public C19444h(@AbstractC21186d T start, @AbstractC21186d T endInclusive) {
        C19563ae.m10736f(start, "start");
        C19563ae.m10736f(endInclusive, "endInclusive");
        this.f59998a = start;
        this.f59999b = endInclusive;
    }

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    public boolean mo11036a(@AbstractC21186d T value) {
        C19563ae.m10736f(value, "value");
        return AbstractC19442g.C19443a.m11200a(this, value);
    }

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    public boolean mo11035e() {
        return AbstractC19442g.C19443a.m11201a(this);
    }

    @Override // kotlin.p505i.AbstractC19442g
    @AbstractC21186d
    /* renamed from: g */
    public T mo11033g() {
        return this.f59998a;
    }

    @Override // kotlin.p505i.AbstractC19442g
    @AbstractC21186d
    /* renamed from: i */
    public T mo11031i() {
        return this.f59999b;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19444h) {
            if (!mo11035e() || !((C19444h) obj).mo11035e()) {
                C19444h hVar = (C19444h) obj;
                if (!C19563ae.m10758a(mo11033g(), hVar.mo11033g()) || !C19563ae.m10758a(mo11031i(), hVar.mo11031i())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (mo11035e()) {
            return -1;
        }
        return (mo11033g().hashCode() * 31) + mo11031i().hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return mo11033g() + ".." + mo11031i();
    }
}
