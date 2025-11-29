package kotlin.jvm.internal;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.List;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.C19516a;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19658c;
import kotlin.reflect.AbstractC19662f;
import kotlin.reflect.AbstractC19682o;
import kotlin.reflect.AbstractC19684p;
import kotlin.reflect.KVisibility;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0011\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010B\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020GH\u0016J\u0012\u0010H\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u0002H\u0017J\b\u0010J\u001a\u00020-H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u001e\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010 \u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0014\u001a\u0004\b \u0010\u0015R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001e\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u001e\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0016\u0010)\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0016\u0010,\u001a\u0004\u0018\u00010-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R(\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b1\u0010\u0014\u001a\u0004\b2\u0010\u000bR\u0016\u00103\u001a\u0004\u0018\u00010-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010/R \u00105\u001a\b\u0012\u0004\u0012\u0002060\b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b7\u0010\u0014\u001a\u0004\b8\u0010\u000bR \u00109\u001a\b\u0012\u0004\u0012\u00020:0\b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b;\u0010\u0014\u001a\u0004\b<\u0010\u000bR\u001c\u0010=\u001a\u0004\u0018\u00010>8VX\u0097\u0004¢\u0006\f\u0012\u0004\b?\u0010\u0014\u001a\u0004\b@\u0010A¨\u0006K"}, m10020e = {"Lkotlin/jvm/internal/ClassReference;", "Lkotlin/reflect/KClass;", "", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "jClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "constructors", "", "Lkotlin/reflect/KFunction;", "getConstructors", "()Ljava/util/Collection;", "isAbstract", "", "isAbstract$annotations", "()V", "()Z", "isCompanion", "isCompanion$annotations", "isData", "isData$annotations", "isFinal", "isFinal$annotations", "isInner", "isInner$annotations", "isOpen", "isOpen$annotations", "isSealed", "isSealed$annotations", "getJClass", "()Ljava/lang/Class;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "sealedSubclasses", "sealedSubclasses$annotations", "getSealedSubclasses", "simpleName", "getSimpleName", "supertypes", "Lkotlin/reflect/KType;", "supertypes$annotations", "getSupertypes", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "typeParameters$annotations", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "visibility$annotations", "getVisibility", "()Lkotlin/reflect/KVisibility;", "equals", "other", "error", "", "hashCode", "", "isInstance", "value", "toString", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.s */
/* loaded from: classes.dex */
public final class C19597s implements AbstractC19596r, AbstractC19658c<Object> {
    @AbstractC21186d

    /* renamed from: a */
    private final Class<?> f60157a;

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: B */
    public static /* synthetic */ void m10588B() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: h */
    public static /* synthetic */ void m10585h() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: j */
    public static /* synthetic */ void m10584j() {
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: l */
    public static /* synthetic */ void m10583l() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: n */
    public static /* synthetic */ void m10582n() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: p */
    public static /* synthetic */ void m10581p() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: r */
    public static /* synthetic */ void m10580r() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: t */
    public static /* synthetic */ void m10579t() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: v */
    public static /* synthetic */ void m10578v() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: x */
    public static /* synthetic */ void m10577x() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: z */
    public static /* synthetic */ void m10576z() {
    }

    public C19597s(@AbstractC21186d Class<?> jClass) {
        C19563ae.m10736f(jClass, "jClass");
        this.f60157a = jClass;
    }

    @Override // kotlin.jvm.internal.AbstractC19596r
    @AbstractC21186d
    /* renamed from: a */
    public Class<?> mo10586a() {
        return this.f60157a;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21187e
    /* renamed from: b */
    public String mo10338b() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21187e
    /* renamed from: c */
    public String mo10337c() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19661e
    @AbstractC21186d
    /* renamed from: d */
    public Collection<AbstractC19656b<?>> mo10313d() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21186d
    /* renamed from: e */
    public Collection<AbstractC19662f<Object>> mo10336e() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21186d
    /* renamed from: f */
    public Collection<AbstractC19658c<?>> mo10335f() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19655a
    @AbstractC21186d
    public List<Annotation> getAnnotations() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21187e
    /* renamed from: g */
    public Object mo10334g() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public boolean mo10339a(@AbstractC21187e Object obj) {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21186d
    /* renamed from: i */
    public List<AbstractC19684p> mo10333i() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21186d
    /* renamed from: k */
    public List<AbstractC19682o> mo10332k() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21186d
    /* renamed from: m */
    public List<AbstractC19658c<? extends Object>> mo10331m() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    @AbstractC21187e
    /* renamed from: o */
    public KVisibility mo10330o() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: q */
    public boolean mo10329q() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: s */
    public boolean mo10328s() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: u */
    public boolean mo10327u() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: w */
    public boolean mo10326w() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: y */
    public boolean mo10325y() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: A */
    public boolean mo10341A() {
        m10587D();
        throw null;
    }

    @Override // kotlin.reflect.AbstractC19658c
    /* renamed from: C */
    public boolean mo10340C() {
        m10587D();
        throw null;
    }

    /* renamed from: D */
    private final Void m10587D() {
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.reflect.AbstractC19658c
    public boolean equals(@AbstractC21187e Object obj) {
        return (obj instanceof C19597s) && C19563ae.m10758a(C19516a.m10789d(this), C19516a.m10789d((AbstractC19658c) obj));
    }

    @Override // kotlin.reflect.AbstractC19658c
    public int hashCode() {
        return C19516a.m10789d(this).hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return mo10586a().toString() + " (Kotlin reflection is not available)";
    }
}
