package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.ser.AbstractC5051d;
import com.fasterxml.jackson.databind.ser.AbstractC5075l;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.C5101c;
import java.io.Serializable;

/* loaded from: classes3.dex */
public final class SerializerFactoryConfig implements Serializable {
    private static final long serialVersionUID = 1;
    protected final AbstractC5075l[] _additionalKeySerializers;
    protected final AbstractC5075l[] _additionalSerializers;
    protected final AbstractC5051d[] _modifiers;
    protected static final AbstractC5075l[] NO_SERIALIZERS = new AbstractC5075l[0];
    protected static final AbstractC5051d[] NO_MODIFIERS = new AbstractC5051d[0];

    public SerializerFactoryConfig() {
        this(null, null, null);
    }

    protected SerializerFactoryConfig(AbstractC5075l[] lVarArr, AbstractC5075l[] lVarArr2, AbstractC5051d[] dVarArr) {
        this._additionalSerializers = lVarArr == null ? NO_SERIALIZERS : lVarArr;
        this._additionalKeySerializers = lVarArr2 == null ? NO_SERIALIZERS : lVarArr2;
        this._modifiers = dVarArr == null ? NO_MODIFIERS : dVarArr;
    }

    public SerializerFactoryConfig withAdditionalSerializers(AbstractC5075l lVar) {
        if (lVar != null) {
            return new SerializerFactoryConfig((AbstractC5075l[]) C5092b.m52837a(this._additionalSerializers, lVar), this._additionalKeySerializers, this._modifiers);
        }
        throw new IllegalArgumentException("Cannot pass null Serializers");
    }

    public SerializerFactoryConfig withAdditionalKeySerializers(AbstractC5075l lVar) {
        if (lVar != null) {
            return new SerializerFactoryConfig(this._additionalSerializers, (AbstractC5075l[]) C5092b.m52837a(this._additionalKeySerializers, lVar), this._modifiers);
        }
        throw new IllegalArgumentException("Cannot pass null Serializers");
    }

    public SerializerFactoryConfig withSerializerModifier(AbstractC5051d dVar) {
        if (dVar != null) {
            return new SerializerFactoryConfig(this._additionalSerializers, this._additionalKeySerializers, (AbstractC5051d[]) C5092b.m52837a(this._modifiers, dVar));
        }
        throw new IllegalArgumentException("Cannot pass null modifier");
    }

    public boolean hasSerializers() {
        return this._additionalSerializers.length > 0;
    }

    public boolean hasKeySerializers() {
        return this._additionalKeySerializers.length > 0;
    }

    public boolean hasSerializerModifiers() {
        return this._modifiers.length > 0;
    }

    public Iterable<AbstractC5075l> serializers() {
        return new C5101c(this._additionalSerializers);
    }

    public Iterable<AbstractC5075l> keySerializers() {
        return new C5101c(this._additionalKeySerializers);
    }

    public Iterable<AbstractC5051d> serializerModifiers() {
        return new C5101c(this._modifiers);
    }
}
