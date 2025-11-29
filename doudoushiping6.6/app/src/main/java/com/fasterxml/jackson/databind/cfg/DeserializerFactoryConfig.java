package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.AbstractC4846a;
import com.fasterxml.jackson.databind.deser.AbstractC4876b;
import com.fasterxml.jackson.databind.deser.AbstractC4884h;
import com.fasterxml.jackson.databind.deser.AbstractC4886i;
import com.fasterxml.jackson.databind.deser.AbstractC4911n;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.C5101c;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class DeserializerFactoryConfig implements Serializable {
    private static final long serialVersionUID = 1;
    protected final AbstractC4846a[] _abstractTypeResolvers;
    protected final AbstractC4884h[] _additionalDeserializers;
    protected final AbstractC4886i[] _additionalKeyDeserializers;
    protected final AbstractC4876b[] _modifiers;
    protected final AbstractC4911n[] _valueInstantiators;
    protected static final AbstractC4884h[] NO_DESERIALIZERS = new AbstractC4884h[0];
    protected static final AbstractC4876b[] NO_MODIFIERS = new AbstractC4876b[0];
    protected static final AbstractC4846a[] NO_ABSTRACT_TYPE_RESOLVERS = new AbstractC4846a[0];
    protected static final AbstractC4911n[] NO_VALUE_INSTANTIATORS = new AbstractC4911n[0];
    protected static final AbstractC4886i[] DEFAULT_KEY_DESERIALIZERS = {new StdKeyDeserializers()};

    public DeserializerFactoryConfig() {
        this(null, null, null, null, null);
    }

    protected DeserializerFactoryConfig(AbstractC4884h[] hVarArr, AbstractC4886i[] iVarArr, AbstractC4876b[] bVarArr, AbstractC4846a[] aVarArr, AbstractC4911n[] nVarArr) {
        this._additionalDeserializers = hVarArr == null ? NO_DESERIALIZERS : hVarArr;
        this._additionalKeyDeserializers = iVarArr == null ? DEFAULT_KEY_DESERIALIZERS : iVarArr;
        this._modifiers = bVarArr == null ? NO_MODIFIERS : bVarArr;
        this._abstractTypeResolvers = aVarArr == null ? NO_ABSTRACT_TYPE_RESOLVERS : aVarArr;
        this._valueInstantiators = nVarArr == null ? NO_VALUE_INSTANTIATORS : nVarArr;
    }

    public DeserializerFactoryConfig withAdditionalDeserializers(AbstractC4884h hVar) {
        if (hVar != null) {
            return new DeserializerFactoryConfig((AbstractC4884h[]) C5092b.m52837a(this._additionalDeserializers, hVar), this._additionalKeyDeserializers, this._modifiers, this._abstractTypeResolvers, this._valueInstantiators);
        }
        throw new IllegalArgumentException("Cannot pass null Deserializers");
    }

    public DeserializerFactoryConfig withAdditionalKeyDeserializers(AbstractC4886i iVar) {
        if (iVar != null) {
            return new DeserializerFactoryConfig(this._additionalDeserializers, (AbstractC4886i[]) C5092b.m52837a(this._additionalKeyDeserializers, iVar), this._modifiers, this._abstractTypeResolvers, this._valueInstantiators);
        }
        throw new IllegalArgumentException("Cannot pass null KeyDeserializers");
    }

    public DeserializerFactoryConfig withDeserializerModifier(AbstractC4876b bVar) {
        if (bVar != null) {
            return new DeserializerFactoryConfig(this._additionalDeserializers, this._additionalKeyDeserializers, (AbstractC4876b[]) C5092b.m52837a(this._modifiers, bVar), this._abstractTypeResolvers, this._valueInstantiators);
        }
        throw new IllegalArgumentException("Cannot pass null modifier");
    }

    public DeserializerFactoryConfig withAbstractTypeResolver(AbstractC4846a aVar) {
        if (aVar != null) {
            return new DeserializerFactoryConfig(this._additionalDeserializers, this._additionalKeyDeserializers, this._modifiers, (AbstractC4846a[]) C5092b.m52837a(this._abstractTypeResolvers, aVar), this._valueInstantiators);
        }
        throw new IllegalArgumentException("Cannot pass null resolver");
    }

    public DeserializerFactoryConfig withValueInstantiators(AbstractC4911n nVar) {
        if (nVar != null) {
            return new DeserializerFactoryConfig(this._additionalDeserializers, this._additionalKeyDeserializers, this._modifiers, this._abstractTypeResolvers, (AbstractC4911n[]) C5092b.m52837a(this._valueInstantiators, nVar));
        }
        throw new IllegalArgumentException("Cannot pass null resolver");
    }

    public boolean hasDeserializers() {
        return this._additionalDeserializers.length > 0;
    }

    public boolean hasKeyDeserializers() {
        return this._additionalKeyDeserializers.length > 0;
    }

    public boolean hasDeserializerModifiers() {
        return this._modifiers.length > 0;
    }

    public boolean hasAbstractTypeResolvers() {
        return this._abstractTypeResolvers.length > 0;
    }

    public boolean hasValueInstantiators() {
        return this._valueInstantiators.length > 0;
    }

    public Iterable<AbstractC4884h> deserializers() {
        return new C5101c(this._additionalDeserializers);
    }

    public Iterable<AbstractC4886i> keyDeserializers() {
        return new C5101c(this._additionalKeyDeserializers);
    }

    public Iterable<AbstractC4876b> deserializerModifiers() {
        return new C5101c(this._modifiers);
    }

    public Iterable<AbstractC4846a> abstractTypeResolvers() {
        return new C5101c(this._abstractTypeResolvers);
    }

    public Iterable<AbstractC4911n> valueInstantiators() {
        return new C5101c(this._valueInstantiators);
    }
}
