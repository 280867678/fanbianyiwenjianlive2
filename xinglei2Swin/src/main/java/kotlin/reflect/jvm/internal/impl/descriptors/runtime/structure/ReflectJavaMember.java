package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner.DefaultImpls;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ReflectJavaMember extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaMember {
    @NotNull
    public abstract Member getMember();

    @Nullable
    public ReflectJavaAnnotation findAnnotation(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return DefaultImpls.findAnnotation(this, fqName);
    }

    @NotNull
    public List<ReflectJavaAnnotation> getAnnotations() {
        return DefaultImpls.getAnnotations(this);
    }

    @NotNull
    public Visibility getVisibility() {
        return ReflectJavaModifierListOwner.DefaultImpls.getVisibility(this);
    }

    public boolean isAbstract() {
        return ReflectJavaModifierListOwner.DefaultImpls.isAbstract(this);
    }

    public boolean isDeprecatedInJavaDoc() {
        return DefaultImpls.isDeprecatedInJavaDoc(this);
    }

    public boolean isFinal() {
        return ReflectJavaModifierListOwner.DefaultImpls.isFinal(this);
    }

    public boolean isStatic() {
        return ReflectJavaModifierListOwner.DefaultImpls.isStatic(this);
    }

    @NotNull
    public AnnotatedElement getElement() {
        Member member = getMember();
        if (member != null) {
            return (AnnotatedElement) member;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
    }

    public int getModifiers() {
        return getMember().getModifiers();
    }

    @NotNull
    public Name getName() {
        Name identifier;
        String name = getMember().getName();
        if (name != null) {
            identifier = Name.identifier(name);
            if (identifier != null) {
                return identifier;
            }
        }
        identifier = SpecialNames.NO_NAME_PROVIDED;
        Intrinsics.checkNotNullExpressionValue(identifier, "SpecialNames.NO_NAME_PROVIDED");
        return identifier;
    }

    @NotNull
    public ReflectJavaClass getContainingClass() {
        Class declaringClass = getMember().getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "member.declaringClass");
        return new ReflectJavaClass(declaringClass);
    }

    @NotNull
    protected final List<JavaValueParameter> getValueParameters(@NotNull Type[] typeArr, @NotNull Annotation[][] annotationArr, boolean z) {
        Intrinsics.checkNotNullParameter(typeArr, "parameterTypes");
        Intrinsics.checkNotNullParameter(annotationArr, "parameterAnnotations");
        List arrayList = new ArrayList(typeArr.length);
        List loadParameterNames = Java8ParameterNamesLoader.INSTANCE.loadParameterNames(getMember());
        int size = loadParameterNames != null ? loadParameterNames.size() - typeArr.length : 0;
        int length = typeArr.length;
        int i = 0;
        while (i < length) {
            String str;
            ReflectJavaType create = ReflectJavaType.Factory.create(typeArr[i]);
            if (loadParameterNames != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(loadParameterNames, i + size);
                if (str == null) {
                    typeArr = new StringBuilder();
                    typeArr.append("No parameter with index ");
                    typeArr.append(i);
                    typeArr.append(43);
                    typeArr.append(size);
                    typeArr.append(" (name=");
                    typeArr.append(getName());
                    typeArr.append(" type=");
                    typeArr.append(create);
                    typeArr.append(") in ");
                    typeArr.append(loadParameterNames);
                    typeArr.append("@ReflectJavaMember");
                    throw new IllegalStateException(typeArr.toString().toString());
                }
            } else {
                str = null;
            }
            boolean z2 = z && i == ArraysKt___ArraysKt.getLastIndex(typeArr);
            arrayList.add(new ReflectJavaValueParameter(create, annotationArr[i], str, z2));
            i++;
        }
        return arrayList;
    }

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof ReflectJavaMember) || Intrinsics.areEqual(getMember(), ((ReflectJavaMember) obj).getMember()) == null) ? null : true;
    }

    public int hashCode() {
        return getMember().hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getClass().getName());
        stringBuilder.append(": ");
        stringBuilder.append(getMember());
        return stringBuilder.toString();
    }
}
