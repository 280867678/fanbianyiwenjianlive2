package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class Enums {
    @GwtIncompatible

    /* renamed from: a */
    public static final Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> f24405a = new WeakHashMap();

    /* loaded from: classes.dex */
    private static final class StringConverter<T extends Enum<T>> extends Converter<String, T> implements Serializable {

        /* renamed from: b */
        public final Class<T> f24406b;

        /* renamed from: a */
        public T mo17089e(String str) {
            return (T) Enum.valueOf(this.f24406b, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.base.Converter
        /* renamed from: d */
        public /* bridge */ /* synthetic */ String mo17090d(Object obj) {
            return m19100a((StringConverter<T>) ((Enum) obj));
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof StringConverter) {
                return this.f24406b.equals(((StringConverter) obj).f24406b);
            }
            return false;
        }

        public int hashCode() {
            return this.f24406b.hashCode();
        }

        public String toString() {
            return "Enums.stringConverter(" + this.f24406b.getName() + ".class)";
        }

        /* renamed from: a */
        public String m19100a(T t) {
            return t.name();
        }
    }
}
