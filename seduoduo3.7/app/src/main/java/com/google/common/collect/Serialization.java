package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class Serialization {

    /* loaded from: classes2.dex */
    static final class FieldSetter<T> {

        /* renamed from: a */
        public final Field f25499a;

        public FieldSetter(Field field) {
            this.f25499a = field;
            field.setAccessible(true);
        }
    }

    /* renamed from: a */
    public static <T> FieldSetter<T> m17752a(Class<T> cls, String str) {
        try {
            return new FieldSetter<>(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }
}
