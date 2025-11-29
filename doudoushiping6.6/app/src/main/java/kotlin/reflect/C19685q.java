package kotlin.reflect;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m10020e = {"Lkotlin/reflect/KTypeProjection;", "", "variance", "Lkotlin/reflect/KVariance;", "type", "Lkotlin/reflect/KType;", "(Lkotlin/reflect/KVariance;Lkotlin/reflect/KType;)V", "getType", "()Lkotlin/reflect/KType;", "getVariance", "()Lkotlin/reflect/KVariance;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.reflect.q */
/* loaded from: classes.dex */
public final class C19685q {

    /* renamed from: a */
    public static final C19686a f60222a = new C19686a(null);
    @AbstractC21186d

    /* renamed from: d */
    private static final C19685q f60223d = new C19685q(null, null);
    @AbstractC21187e

    /* renamed from: b */
    private final KVariance f60224b;
    @AbstractC21187e

    /* renamed from: c */
    private final AbstractC19682o f60225c;

    /* renamed from: a */
    public static /* synthetic */ C19685q m10293a(C19685q qVar, KVariance kVariance, AbstractC19682o oVar, int i, Object obj) {
        if ((i & 1) != 0) {
            kVariance = qVar.f60224b;
        }
        if ((i & 2) != 0) {
            oVar = qVar.f60225c;
        }
        return qVar.m10294a(kVariance, oVar);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19685q m10294a(@AbstractC21187e KVariance kVariance, @AbstractC21187e AbstractC19682o oVar) {
        return new C19685q(kVariance, oVar);
    }

    @AbstractC21187e
    /* renamed from: d */
    public final KVariance m10290d() {
        return this.f60224b;
    }

    @AbstractC21187e
    /* renamed from: e */
    public final AbstractC19682o m10289e() {
        return this.f60225c;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19685q)) {
            return false;
        }
        C19685q qVar = (C19685q) obj;
        return C19563ae.m10758a(this.f60224b, qVar.f60224b) && C19563ae.m10758a(this.f60225c, qVar.f60225c);
    }

    public int hashCode() {
        KVariance kVariance = this.f60224b;
        int i = 0;
        int hashCode = (kVariance != null ? kVariance.hashCode() : 0) * 31;
        AbstractC19682o oVar = this.f60225c;
        if (oVar != null) {
            i = oVar.hashCode();
        }
        return hashCode + i;
    }

    @AbstractC21186d
    public String toString() {
        return "KTypeProjection(variance=" + this.f60224b + ", type=" + this.f60225c + ")";
    }

    public C19685q(@AbstractC21187e KVariance kVariance, @AbstractC21187e AbstractC19682o oVar) {
        this.f60224b = kVariance;
        this.f60225c = oVar;
    }

    @AbstractC21187e
    /* renamed from: a */
    public final KVariance m10295a() {
        return this.f60224b;
    }

    @AbstractC21187e
    /* renamed from: b */
    public final AbstractC19682o m10292b() {
        return this.f60225c;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, m10020e = {"Lkotlin/reflect/KTypeProjection$Companion;", "", "()V", "STAR", "Lkotlin/reflect/KTypeProjection;", "getSTAR", "()Lkotlin/reflect/KTypeProjection;", "contravariant", "type", "Lkotlin/reflect/KType;", "covariant", "invariant", "kotlin-stdlib"})
    /* renamed from: kotlin.reflect.q$a */
    /* loaded from: classes.dex */
    public static final class C19686a {
        private C19686a() {
        }

        public /* synthetic */ C19686a(C19599u uVar) {
            this();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19685q m10288a() {
            return C19685q.f60223d;
        }

        @AbstractC21186d
        /* renamed from: a */
        public final C19685q m10287a(@AbstractC21186d AbstractC19682o type) {
            C19563ae.m10736f(type, "type");
            return new C19685q(KVariance.INVARIANT, type);
        }

        @AbstractC21186d
        /* renamed from: b */
        public final C19685q m10286b(@AbstractC21186d AbstractC19682o type) {
            C19563ae.m10736f(type, "type");
            return new C19685q(KVariance.IN, type);
        }

        @AbstractC21186d
        /* renamed from: c */
        public final C19685q m10285c(@AbstractC21186d AbstractC19682o type) {
            C19563ae.m10736f(type, "type");
            return new C19685q(KVariance.OUT, type);
        }
    }
}
