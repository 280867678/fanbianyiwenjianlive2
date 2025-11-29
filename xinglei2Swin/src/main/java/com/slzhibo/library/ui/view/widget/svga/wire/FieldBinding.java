package com.slzhibo.library.ui.view.widget.svga.wire;

import com.slzhibo.library.ui.view.widget.svga.wire.WireField.Label;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

final class FieldBinding<M extends Message<M, B>, B extends Message$Builder<M, B>> {
    private ProtoAdapter<Object> adapter;
    private final String adapterString;
    private final Field builderField;
    private final Method builderMethod;
    private ProtoAdapter<?> keyAdapter;
    private final String keyAdapterString;
    public final Label label;
    private final Field messageField;
    public final String name;
    public final boolean redacted;
    private ProtoAdapter<?> singleAdapter;
    public final int tag;

    private static java.lang.reflect.Field getBuilderField(java.lang.Class<?> r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = r3.getField(r4);	 Catch:{ NoSuchFieldException -> 0x0005 }
        return r3;
    L_0x0005:
        r0 = new java.lang.AssertionError;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "No builder field ";
        r1.append(r2);
        r3 = r3.getName();
        r1.append(r3);
        r3 = ".";
        r1.append(r3);
        r1.append(r4);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.FieldBinding.getBuilderField(java.lang.Class, java.lang.String):java.lang.reflect.Field");
    }

    private static java.lang.reflect.Method getBuilderMethod(java.lang.Class<?> r3, java.lang.String r4, java.lang.Class<?> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 1;
        r0 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x000b }
        r1 = 0;	 Catch:{ NoSuchMethodException -> 0x000b }
        r0[r1] = r5;	 Catch:{ NoSuchMethodException -> 0x000b }
        r3 = r3.getMethod(r4, r0);	 Catch:{ NoSuchMethodException -> 0x000b }
        return r3;
    L_0x000b:
        r0 = new java.lang.AssertionError;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "No builder method ";
        r1.append(r2);
        r3 = r3.getName();
        r1.append(r3);
        r3 = ".";
        r1.append(r3);
        r1.append(r4);
        r3 = "(";
        r1.append(r3);
        r3 = r5.getName();
        r1.append(r3);
        r3 = ")";
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.wire.FieldBinding.getBuilderMethod(java.lang.Class, java.lang.String, java.lang.Class):java.lang.reflect.Method");
    }

    FieldBinding(WireField wireField, Field field, Class<B> cls) {
        this.label = wireField.label();
        this.name = field.getName();
        this.tag = wireField.tag();
        this.keyAdapterString = wireField.keyAdapter();
        this.adapterString = wireField.adapter();
        this.redacted = wireField.redacted();
        this.messageField = field;
        this.builderField = getBuilderField(cls, this.name);
        this.builderMethod = getBuilderMethod(cls, this.name, field.getType());
    }

    boolean isMap() {
        return this.keyAdapterString.isEmpty() ^ 1;
    }

    ProtoAdapter<?> singleAdapter() {
        ProtoAdapter<?> protoAdapter = this.singleAdapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        protoAdapter = ProtoAdapter.get(this.adapterString);
        this.singleAdapter = protoAdapter;
        return protoAdapter;
    }

    ProtoAdapter<?> keyAdapter() {
        ProtoAdapter<?> protoAdapter = this.keyAdapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        protoAdapter = ProtoAdapter.get(this.keyAdapterString);
        this.keyAdapter = protoAdapter;
        return protoAdapter;
    }

    ProtoAdapter<Object> adapter() {
        ProtoAdapter<Object> protoAdapter = this.adapter;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        if (isMap()) {
            protoAdapter = ProtoAdapter.newMapAdapter(keyAdapter(), singleAdapter());
            this.adapter = protoAdapter;
            return protoAdapter;
        }
        protoAdapter = singleAdapter().withLabel(this.label);
        this.adapter = protoAdapter;
        return protoAdapter;
    }

    void value(B b, Object obj) {
        if (this.label.isRepeated()) {
            ((List) getFromBuilder(b)).add(obj);
        } else if (this.keyAdapterString.isEmpty()) {
            set(b, obj);
        } else {
            ((Map) getFromBuilder(b)).putAll((Map) obj);
        }
    }

    void set(B b, Object obj) {
        try {
            if (this.label.isOneOf()) {
                this.builderMethod.invoke(b, new Object[]{obj});
                return;
            }
            this.builderField.set(b, obj);
        } catch (IllegalAccessException e) {
            b = e;
            throw new AssertionError(b);
        } catch (InvocationTargetException e2) {
            b = e2;
            throw new AssertionError(b);
        }
    }

    Object get(M m) {
        try {
            return this.messageField.get(m);
        } catch (M m2) {
            throw new AssertionError(m2);
        }
    }

    Object getFromBuilder(B b) {
        try {
            return this.builderField.get(b);
        } catch (B b2) {
            throw new AssertionError(b2);
        }
    }
}
