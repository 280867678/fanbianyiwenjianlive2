package kotlin.jvm.internal;

import java.util.Collection;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.AbstractC19656b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m10020e = {"Lkotlin/jvm/internal/PackageReference;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "jClass", "Ljava/lang/Class;", "moduleName", "", "(Ljava/lang/Class;Ljava/lang/String;)V", "getJClass", "()Ljava/lang/Class;", "members", "", "Lkotlin/reflect/KCallable;", "getMembers", "()Ljava/util/Collection;", "equals", "", "other", "", "hashCode", "", "toString", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.aj */
/* loaded from: classes.dex */
public final class C19568aj implements AbstractC19596r {
    @AbstractC21186d

    /* renamed from: a */
    private final Class<?> f60100a;

    /* renamed from: b */
    private final String f60101b;

    public C19568aj(@AbstractC21186d Class<?> jClass, @AbstractC21186d String moduleName) {
        C19563ae.m10736f(jClass, "jClass");
        C19563ae.m10736f(moduleName, "moduleName");
        this.f60100a = jClass;
        this.f60101b = moduleName;
    }

    @Override // kotlin.jvm.internal.AbstractC19596r
    @AbstractC21186d
    /* renamed from: a */
    public Class<?> mo10586a() {
        return this.f60100a;
    }

    @Override // kotlin.reflect.AbstractC19661e
    @AbstractC21186d
    /* renamed from: d */
    public Collection<AbstractC19656b<?>> mo10313d() {
        throw new KotlinReflectionNotSupportedError();
    }

    public boolean equals(@AbstractC21187e Object obj) {
        return (obj instanceof C19568aj) && C19563ae.m10758a(mo10586a(), ((C19568aj) obj).mo10586a());
    }

    public int hashCode() {
        return mo10586a().hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return mo10586a().toString() + " (Kotlin reflection is not available)";
    }
}
