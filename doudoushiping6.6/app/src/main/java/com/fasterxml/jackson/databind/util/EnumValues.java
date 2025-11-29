package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes4.dex */
public final class EnumValues implements Serializable {
    private static final long serialVersionUID = 1;
    private final Class<Enum<?>> _enumClass;
    private final AbstractC4813i[] _textual;
    private final Enum<?>[] _values;

    /* renamed from: a */
    private transient EnumMap<?, AbstractC4813i> f15036a;

    private EnumValues(Class<Enum<?>> cls, AbstractC4813i[] iVarArr) {
        this._enumClass = cls;
        this._values = cls.getEnumConstants();
        this._textual = iVarArr;
    }

    public static EnumValues construct(SerializationConfig serializationConfig, Class<Enum<?>> cls) {
        if (serializationConfig.isEnabled(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
            return constructFromToString(serializationConfig, cls);
        }
        return constructFromName(serializationConfig, cls);
    }

    public static EnumValues constructFromName(MapperConfig<?> mapperConfig, Class<Enum<?>> cls) {
        Class<? extends Enum<?>> m = C5105g.m52755m(cls);
        Enum<?>[] enumArr = (Enum[]) m.getEnumConstants();
        if (enumArr != null) {
            String[] findEnumValues = mapperConfig.getAnnotationIntrospector().findEnumValues(m, enumArr, new String[enumArr.length]);
            AbstractC4813i[] iVarArr = new AbstractC4813i[enumArr.length];
            int length = enumArr.length;
            for (int i = 0; i < length; i++) {
                Enum<?> r5 = enumArr[i];
                String str = findEnumValues[i];
                if (str == null) {
                    str = r5.name();
                }
                iVarArr[r5.ordinal()] = mapperConfig.compileString(str);
            }
            return new EnumValues(cls, iVarArr);
        }
        throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
    }

    public static EnumValues constructFromToString(MapperConfig<?> mapperConfig, Class<Enum<?>> cls) {
        Enum[] enumArr = (Enum[]) C5105g.m52755m(cls).getEnumConstants();
        if (enumArr != null) {
            AbstractC4813i[] iVarArr = new AbstractC4813i[enumArr.length];
            for (Enum r4 : enumArr) {
                iVarArr[r4.ordinal()] = mapperConfig.compileString(r4.toString());
            }
            return new EnumValues(cls, iVarArr);
        }
        throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
    }

    public AbstractC4813i serializedValueFor(Enum<?> r2) {
        return this._textual[r2.ordinal()];
    }

    public Collection<AbstractC4813i> values() {
        return Arrays.asList(this._textual);
    }

    public List<Enum<?>> enums() {
        return Arrays.asList(this._values);
    }

    public EnumMap<?, AbstractC4813i> internalMap() {
        Enum<?>[] enumArr;
        EnumMap<?, AbstractC4813i> enumMap = this.f15036a;
        if (enumMap != null) {
            return enumMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Enum<?> r4 : this._values) {
            linkedHashMap.put(r4, this._textual[r4.ordinal()]);
        }
        return new EnumMap<>(linkedHashMap);
    }

    public Class<Enum<?>> getEnumClass() {
        return this._enumClass;
    }
}
