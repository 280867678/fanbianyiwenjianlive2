package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.lang.reflect.Type;

/* renamed from: com.fasterxml.jackson.databind.introspect.q */
/* loaded from: classes3.dex */
public interface AbstractC4970q {
    /* renamed from: a */
    JavaType mo53305a(Type type);

    /* renamed from: com.fasterxml.jackson.databind.introspect.q$a */
    /* loaded from: classes4.dex */
    public static class C4971a implements AbstractC4970q {

        /* renamed from: a */
        private final TypeFactory f14830a;

        /* renamed from: b */
        private final TypeBindings f14831b;

        public C4971a(TypeFactory typeFactory, TypeBindings typeBindings) {
            this.f14830a = typeFactory;
            this.f14831b = typeBindings;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4970q
        /* renamed from: a */
        public JavaType mo53305a(Type type) {
            return this.f14830a.constructType(type, this.f14831b);
        }
    }
}
