package kotlin.jvm.internal;

import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes.dex */
public class PropertyReference1Impl extends PropertyReference1 {
    public PropertyReference1Impl(KDeclarationContainer kDeclarationContainer, String str, String str2) {
        super(CallableReference.f40547a, ((ClassBasedDeclarationContainer) kDeclarationContainer).mo3913a(), str, str2, kDeclarationContainer instanceof KClass ? 0 : 1);
    }

    @Override // kotlin.reflect.KProperty1
    public Object get(Object obj) {
        return mo3827b().call(obj);
    }
}
