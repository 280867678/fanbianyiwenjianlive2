package kotlin.reflect;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypesJVM.kt */
/* loaded from: classes.dex */
final /* synthetic */ class TypesJVMKt$typeToString$unwrap$1 extends FunctionReferenceImpl implements Function1<Class<? extends Object>, Class<?>> {

    /* renamed from: j */
    public static final TypesJVMKt$typeToString$unwrap$1 f40703j = new TypesJVMKt$typeToString$unwrap$1();

    public TypesJVMKt$typeToString$unwrap$1() {
        super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final Class<?> m3809a(@NotNull Class<?> p1) {
        Intrinsics.m3923c(p1, "p1");
        return p1.getComponentType();
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Class<?> mo238a(Class<? extends Object> cls) {
        return m3809a((Class<?>) cls);
    }
}
