package kotlin.jvm.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C19309u;
import kotlin.jvm.C19516a;
import kotlin.reflect.AbstractC19658c;
import kotlin.reflect.AbstractC19660d;
import kotlin.reflect.AbstractC19682o;
import kotlin.reflect.C19685q;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.4")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\f\u0010\u0017\u001a\u00020\u0013*\u00020\u0006H\u0002R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u001c\u0010\u0012\u001a\u00020\u0013*\u0006\u0012\u0002\b\u00030\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, m10020e = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "classifier", "Lkotlin/reflect/KClassifier;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "isMarkedNullable", "", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "annotations", "", "getAnnotations", "()Ljava/util/List;", "getArguments", "getClassifier", "()Lkotlin/reflect/KClassifier;", "()Z", "arrayClassName", "", "Ljava/lang/Class;", "getArrayClassName", "(Ljava/lang/Class;)Ljava/lang/String;", "asString", "equals", "other", "", "hashCode", "", "toString", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.as */
/* loaded from: classes.dex */
public final class C19577as implements AbstractC19682o {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19660d f60117a;
    @AbstractC21186d

    /* renamed from: b */
    private final List<C19685q> f60118b;

    /* renamed from: c */
    private final boolean f60119c;

    public C19577as(@AbstractC21186d AbstractC19660d classifier, @AbstractC21186d List<C19685q> arguments, boolean z) {
        C19563ae.m10736f(classifier, "classifier");
        C19563ae.m10736f(arguments, "arguments");
        this.f60117a = classifier;
        this.f60118b = arguments;
        this.f60119c = z;
    }

    @Override // kotlin.reflect.AbstractC19682o
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19660d mo10304a() {
        return this.f60117a;
    }

    @Override // kotlin.reflect.AbstractC19682o
    @AbstractC21186d
    /* renamed from: b */
    public List<C19685q> mo10303b() {
        return this.f60118b;
    }

    @Override // kotlin.reflect.AbstractC19682o
    /* renamed from: c */
    public boolean mo10302c() {
        return this.f60119c;
    }

    @Override // kotlin.reflect.AbstractC19655a
    @AbstractC21186d
    public List<Annotation> getAnnotations() {
        return C19309u.m11549a();
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (obj instanceof C19577as) {
            C19577as asVar = (C19577as) obj;
            if (C19563ae.m10758a(mo10304a(), asVar.mo10304a()) && C19563ae.m10758a(mo10303b(), asVar.mo10303b()) && mo10302c() == asVar.mo10302c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((mo10304a().hashCode() * 31) + mo10303b().hashCode()) * 31) + Boolean.valueOf(mo10302c()).hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return m10616d() + " (Kotlin reflection is not available)";
    }

    /* renamed from: d */
    private final String m10616d() {
        String str;
        AbstractC19660d a = mo10304a();
        Class<?> cls = null;
        if (!(a instanceof AbstractC19658c)) {
            a = null;
        }
        AbstractC19658c cVar = (AbstractC19658c) a;
        if (cVar != null) {
            cls = C19516a.m10791b(cVar);
        }
        if (cls == null) {
            str = mo10304a().toString();
        } else {
            str = cls.isArray() ? m10619a(cls) : cls.getName();
        }
        String str2 = "";
        String a2 = mo10303b().isEmpty() ? str2 : C19309u.m13967a(mo10303b(), ", ", "<", ">", 0, null, new TypeReference$asString$args$1(this), 24, null);
        if (mo10302c()) {
            str2 = "?";
        }
        return str + a2 + str2;
    }

    /* renamed from: a */
    private final String m10619a(@AbstractC21186d Class<?> cls) {
        return C19563ae.m10758a(cls, boolean[].class) ? "kotlin.BooleanArray" : C19563ae.m10758a(cls, char[].class) ? "kotlin.CharArray" : C19563ae.m10758a(cls, byte[].class) ? "kotlin.ByteArray" : C19563ae.m10758a(cls, short[].class) ? "kotlin.ShortArray" : C19563ae.m10758a(cls, int[].class) ? "kotlin.IntArray" : C19563ae.m10758a(cls, float[].class) ? "kotlin.FloatArray" : C19563ae.m10758a(cls, long[].class) ? "kotlin.LongArray" : C19563ae.m10758a(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final String m10617a(@AbstractC21186d C19685q qVar) {
        String str;
        if (qVar.m10295a() == null) {
            return "*";
        }
        AbstractC19682o b = qVar.m10292b();
        if (!(b instanceof C19577as)) {
            b = null;
        }
        C19577as asVar = (C19577as) b;
        if (asVar == null || (str = asVar.m10616d()) == null) {
            str = String.valueOf(qVar.m10292b());
        }
        KVariance a = qVar.m10295a();
        if (a != null) {
            int i = C19578at.f60120a[a.ordinal()];
            if (i == 1) {
                return str;
            }
            if (i == 2) {
                return "in " + str;
            } else if (i == 3) {
                return "out " + str;
            }
        }
        throw new NoWhenBranchMatchedException();
    }
}
