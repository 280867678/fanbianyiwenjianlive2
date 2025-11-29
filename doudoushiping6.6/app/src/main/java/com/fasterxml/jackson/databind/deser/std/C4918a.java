package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.fasterxml.jackson.databind.deser.std.a */
/* loaded from: classes3.dex */
public class C4918a {

    /* renamed from: a */
    private static final HashSet<String> f14679a = new HashSet<>();

    static {
        for (Class cls : new Class[]{UUID.class, AtomicBoolean.class, StackTraceElement.class, ByteBuffer.class, Void.class}) {
            f14679a.add(cls.getName());
        }
        for (Class<?> cls2 : FromStringDeserializer.types()) {
            f14679a.add(cls2.getName());
        }
    }

    /* renamed from: a */
    public static AbstractC4869d<?> m53589a(Class<?> cls, String str) {
        if (!f14679a.contains(str)) {
            return null;
        }
        FromStringDeserializer.Std findDeserializer = FromStringDeserializer.findDeserializer(cls);
        if (findDeserializer != null) {
            return findDeserializer;
        }
        if (cls == UUID.class) {
            return new UUIDDeserializer();
        }
        if (cls == StackTraceElement.class) {
            return new StackTraceElementDeserializer();
        }
        if (cls == AtomicBoolean.class) {
            return new AtomicBooleanDeserializer();
        }
        if (cls == ByteBuffer.class) {
            return new ByteBufferDeserializer();
        }
        if (cls == Void.class) {
            return NullifyingDeserializer.instance;
        }
        return null;
    }
}
