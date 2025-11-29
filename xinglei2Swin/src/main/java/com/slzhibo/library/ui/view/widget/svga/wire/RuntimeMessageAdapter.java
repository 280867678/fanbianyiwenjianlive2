package com.slzhibo.library.ui.view.widget.svga.wire;

import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter.EnumConstantNotFoundException;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField.Label;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class RuntimeMessageAdapter<M extends Message<M, B>, B extends Message$Builder<M, B>> extends ProtoAdapter<M> {
    private static final String REDACTED = "██";
    private final Class<B> builderType;
    private final Map<Integer, FieldBinding<M, B>> fieldBindings;
    private final Class<M> messageType;

    static <M extends Message<M, B>, B extends Message$Builder<M, B>> RuntimeMessageAdapter<M, B> create(Class<M> cls) {
        Class builderType = getBuilderType(cls);
        Map linkedHashMap = new LinkedHashMap();
        for (Field field : cls.getDeclaredFields()) {
            WireField wireField = (WireField) field.getAnnotation(WireField.class);
            if (wireField != null) {
                linkedHashMap.put(Integer.valueOf(wireField.tag()), new FieldBinding(wireField, field, builderType));
            }
        }
        return new RuntimeMessageAdapter(cls, builderType, Collections.unmodifiableMap(linkedHashMap));
    }

    RuntimeMessageAdapter(Class<M> cls, Class<B> cls2, Map<Integer, FieldBinding<M, B>> map) {
        super(FieldEncoding.LENGTH_DELIMITED, cls);
        this.messageType = cls;
        this.builderType = cls2;
        this.fieldBindings = map;
    }

    Map<Integer, FieldBinding<M, B>> fieldBindings() {
        return this.fieldBindings;
    }

    B newBuilder() {
        Object e;
        try {
            return (Message$Builder) this.builderType.newInstance();
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new AssertionError(e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new AssertionError(e);
        }
    }

    private static <M extends com.slzhibo.library.ui.view.widget.svga.wire.Message<M, B>, B extends com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder<M, B>> java.lang.Class<B> getBuilderType(java.lang.Class<M> r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x001a }
        r0.<init>();	 Catch:{ ClassNotFoundException -> 0x001a }
        r1 = r3.getName();	 Catch:{ ClassNotFoundException -> 0x001a }
        r0.append(r1);	 Catch:{ ClassNotFoundException -> 0x001a }
        r1 = "$Builder";	 Catch:{ ClassNotFoundException -> 0x001a }
        r0.append(r1);	 Catch:{ ClassNotFoundException -> 0x001a }
        r0 = r0.toString();	 Catch:{ ClassNotFoundException -> 0x001a }
        r3 = java.lang.Class.forName(r0);	 Catch:{ ClassNotFoundException -> 0x001a }
        return r3;
    L_0x001a:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "No builder class found for message type ";
        r1.append(r2);
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.RuntimeMessageAdapter.getBuilderType(java.lang.Class):java.lang.Class<B>");
    }

    public int encodedSize(M m) {
        int i = m.cachedSerializedSize;
        if (i != 0) {
            return i;
        }
        i = 0;
        for (FieldBinding fieldBinding : this.fieldBindings.values()) {
            Object obj = fieldBinding.get(m);
            if (obj != null) {
                i += fieldBinding.adapter().encodedSizeWithTag(fieldBinding.tag, obj);
            }
        }
        i += m.unknownFields().size();
        m.cachedSerializedSize = i;
        return i;
    }

    public void encode(ProtoWriter protoWriter, M m) throws IOException {
        for (FieldBinding fieldBinding : this.fieldBindings.values()) {
            Object obj = fieldBinding.get(m);
            if (obj != null) {
                fieldBinding.adapter().encodeWithTag(protoWriter, fieldBinding.tag, obj);
            }
        }
        protoWriter.writeBytes(m.unknownFields());
    }

    public M redact(M m) {
        m = m.newBuilder();
        for (FieldBinding fieldBinding : this.fieldBindings.values()) {
            if (fieldBinding.redacted) {
                if (fieldBinding.label == Label.REQUIRED) {
                    throw new UnsupportedOperationException(String.format("Field '%s' in %s is required and cannot be redacted.", new Object[]{fieldBinding.name, this.javaType.getName()}));
                }
            }
            boolean isAssignableFrom = Message.class.isAssignableFrom(fieldBinding.singleAdapter().javaType);
            if (!fieldBinding.redacted) {
                if (!isAssignableFrom || fieldBinding.label.isRepeated()) {
                    if (isAssignableFrom && fieldBinding.label.isRepeated()) {
                        Internal.redactElements((List) fieldBinding.getFromBuilder(m), fieldBinding.singleAdapter());
                    }
                }
            }
            Object fromBuilder = fieldBinding.getFromBuilder(m);
            if (fromBuilder != null) {
                fieldBinding.set(m, fieldBinding.adapter().redact(fromBuilder));
            }
        }
        m.clearUnknownFields();
        return m.build();
    }

    public boolean equals(Object obj) {
        return ((obj instanceof RuntimeMessageAdapter) && ((RuntimeMessageAdapter) obj).messageType == this.messageType) ? true : null;
    }

    public int hashCode() {
        return this.messageType.hashCode();
    }

    public String toString(M m) {
        StringBuilder stringBuilder = new StringBuilder();
        for (FieldBinding fieldBinding : this.fieldBindings.values()) {
            Object obj = fieldBinding.get(m);
            if (obj != null) {
                stringBuilder.append(", ");
                stringBuilder.append(fieldBinding.name);
                stringBuilder.append('=');
                if (fieldBinding.redacted) {
                    obj = REDACTED;
                }
                stringBuilder.append(obj);
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.messageType.getSimpleName());
        stringBuilder2.append('{');
        stringBuilder.replace(null, 2, stringBuilder2.toString());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public M decode(ProtoReader protoReader) throws IOException {
        Message$Builder newBuilder = newBuilder();
        long beginMessage = protoReader.beginMessage();
        while (true) {
            int nextTag = protoReader.nextTag();
            if (nextTag != -1) {
                FieldBinding fieldBinding = (FieldBinding) this.fieldBindings.get(Integer.valueOf(nextTag));
                if (fieldBinding != null) {
                    try {
                        ProtoAdapter adapter;
                        if (fieldBinding.isMap()) {
                            adapter = fieldBinding.adapter();
                        } else {
                            adapter = fieldBinding.singleAdapter();
                        }
                        fieldBinding.value(newBuilder, adapter.decode(protoReader));
                    } catch (EnumConstantNotFoundException e) {
                        newBuilder.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf((long) e.value));
                    }
                } else {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    newBuilder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                }
            } else {
                protoReader.endMessage(beginMessage);
                return newBuilder.build();
            }
        }
    }
}
