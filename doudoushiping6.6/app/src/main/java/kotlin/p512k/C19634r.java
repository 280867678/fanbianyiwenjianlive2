package kotlin.p512k;

import android.support.p014f.C0460a;
import com.tencent.rtmp.sharp.jni.QLog;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19629m
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0018\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u000e\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000¢\u0006\u0002\u0010\bJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m10020e = {"Lkotlin/time/TimedValue;", C0460a.f1912er, "", "value", "duration", "Lkotlin/time/Duration;", "(Ljava/lang/Object;DLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDuration", "()D", QLog.TAG_REPORTLEVEL_DEVELOPER, "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "copy-RFiDyg4", "(Ljava/lang/Object;D)Lkotlin/time/TimedValue;", "equals", "", "other", "hashCode", "", "toString", "", "kotlin-stdlib"})
/* renamed from: kotlin.k.r */
/* loaded from: classes.dex */
public final class C19634r<T> {

    /* renamed from: a */
    private final T f60196a;

    /* renamed from: b */
    private final double f60197b;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C19634r m10419a(C19634r rVar, Object obj, double d, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = rVar.f60196a;
        }
        if ((i & 2) != 0) {
            d = rVar.f60197b;
        }
        return rVar.m10420a(obj, d);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19634r<T> m10420a(T t, double d) {
        return new C19634r<>(t, d);
    }

    /* renamed from: c */
    public final T m10417c() {
        return this.f60196a;
    }

    /* renamed from: d */
    public final double m10416d() {
        return this.f60197b;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19634r)) {
            return false;
        }
        C19634r rVar = (C19634r) obj;
        return C19563ae.m10758a(this.f60196a, rVar.f60196a) && Double.compare(this.f60197b, rVar.f60197b) == 0;
    }

    public int hashCode() {
        T t = this.f60196a;
        int hashCode = t != null ? t.hashCode() : 0;
        long doubleToLongBits = Double.doubleToLongBits(this.f60197b);
        return (hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    @AbstractC21186d
    public String toString() {
        return "TimedValue(value=" + this.f60196a + ", duration=" + C19622g.m10493u(this.f60197b) + ")";
    }

    private C19634r(T t, double d) {
        this.f60196a = t;
        this.f60197b = d;
    }

    public /* synthetic */ C19634r(Object obj, double d, C19599u uVar) {
        this(obj, d);
    }

    /* renamed from: a */
    public final T m10421a() {
        return this.f60196a;
    }

    /* renamed from: b */
    public final double m10418b() {
        return this.f60197b;
    }
}
