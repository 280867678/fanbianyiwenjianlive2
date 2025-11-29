package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public final class PropertyBasedCreator {

    /* renamed from: a */
    protected final int f14593a;

    /* renamed from: b */
    protected final AbstractC4908m f14594b;

    /* renamed from: c */
    protected final HashMap<String, SettableBeanProperty> f14595c;

    /* renamed from: d */
    protected final SettableBeanProperty[] f14596d;

    protected PropertyBasedCreator(DeserializationContext deserializationContext, AbstractC4908m mVar, SettableBeanProperty[] settableBeanPropertyArr, boolean z, boolean z2) {
        this.f14594b = mVar;
        if (z) {
            this.f14595c = new CaseInsensitiveMap();
        } else {
            this.f14595c = new HashMap<>();
        }
        int length = settableBeanPropertyArr.length;
        this.f14593a = length;
        this.f14596d = new SettableBeanProperty[length];
        if (z2) {
            DeserializationConfig config = deserializationContext.getConfig();
            for (SettableBeanProperty settableBeanProperty : settableBeanPropertyArr) {
                if (!settableBeanProperty.isIgnorable()) {
                    List<PropertyName> findAliases = settableBeanProperty.findAliases(config);
                    if (!findAliases.isEmpty()) {
                        for (PropertyName propertyName : findAliases) {
                            this.f14595c.put(propertyName.getSimpleName(), settableBeanProperty);
                        }
                    }
                }
            }
        }
        for (int i = 0; i < length; i++) {
            SettableBeanProperty settableBeanProperty2 = settableBeanPropertyArr[i];
            this.f14596d[i] = settableBeanProperty2;
            if (!settableBeanProperty2.isIgnorable()) {
                this.f14595c.put(settableBeanProperty2.getName(), settableBeanProperty2);
            }
        }
    }

    /* renamed from: a */
    public static PropertyBasedCreator m53680a(DeserializationContext deserializationContext, AbstractC4908m mVar, SettableBeanProperty[] settableBeanPropertyArr, BeanPropertyMap beanPropertyMap) throws JsonMappingException {
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[length];
        for (int i = 0; i < length; i++) {
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i];
            if (!settableBeanProperty.hasValueDeserializer()) {
                settableBeanProperty = settableBeanProperty.withValueDeserializer(deserializationContext.findContextualValueDeserializer(settableBeanProperty.getType(), settableBeanProperty));
            }
            settableBeanPropertyArr2[i] = settableBeanProperty;
        }
        return new PropertyBasedCreator(deserializationContext, mVar, settableBeanPropertyArr2, beanPropertyMap.isCaseInsensitive(), beanPropertyMap.hasAliases());
    }

    /* renamed from: a */
    public static PropertyBasedCreator m53679a(DeserializationContext deserializationContext, AbstractC4908m mVar, SettableBeanProperty[] settableBeanPropertyArr, boolean z) throws JsonMappingException {
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[length];
        for (int i = 0; i < length; i++) {
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i];
            if (!settableBeanProperty.hasValueDeserializer()) {
                settableBeanProperty = settableBeanProperty.withValueDeserializer(deserializationContext.findContextualValueDeserializer(settableBeanProperty.getType(), settableBeanProperty));
            }
            settableBeanPropertyArr2[i] = settableBeanProperty;
        }
        return new PropertyBasedCreator(deserializationContext, mVar, settableBeanPropertyArr2, z, false);
    }

    @Deprecated
    /* renamed from: a */
    public static PropertyBasedCreator m53681a(DeserializationContext deserializationContext, AbstractC4908m mVar, SettableBeanProperty[] settableBeanPropertyArr) throws JsonMappingException {
        return m53679a(deserializationContext, mVar, settableBeanPropertyArr, deserializationContext.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
    }

    /* renamed from: a */
    public Collection<SettableBeanProperty> m53685a() {
        return this.f14595c.values();
    }

    /* renamed from: a */
    public SettableBeanProperty m53678a(String str) {
        return this.f14595c.get(str);
    }

    /* renamed from: a */
    public SettableBeanProperty m53684a(int i) {
        for (SettableBeanProperty settableBeanProperty : this.f14595c.values()) {
            if (settableBeanProperty.getPropertyIndex() == i) {
                return settableBeanProperty;
            }
        }
        return null;
    }

    /* renamed from: a */
    public C4901f m53683a(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectIdReader objectIdReader) {
        return new C4901f(jsonParser, deserializationContext, this.f14593a, objectIdReader);
    }

    /* renamed from: a */
    public Object m53682a(DeserializationContext deserializationContext, C4901f fVar) throws IOException {
        Object createFromObjectWith = this.f14594b.createFromObjectWith(deserializationContext, this.f14596d, fVar);
        if (createFromObjectWith != null) {
            createFromObjectWith = fVar.m53640a(deserializationContext, createFromObjectWith);
            for (AbstractC4897e a = fVar.m53641a(); a != null; a = a.f14633a) {
                a.mo53642a(createFromObjectWith);
            }
        }
        return createFromObjectWith;
    }

    /* loaded from: classes4.dex */
    static class CaseInsensitiveMap extends HashMap<String, SettableBeanProperty> {
        private static final long serialVersionUID = 1;

        CaseInsensitiveMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public SettableBeanProperty get(Object obj) {
            return (SettableBeanProperty) super.get((Object) ((String) obj).toLowerCase());
        }

        public SettableBeanProperty put(String str, SettableBeanProperty settableBeanProperty) {
            return (SettableBeanProperty) super.put((CaseInsensitiveMap) str.toLowerCase(), (String) settableBeanProperty);
        }
    }
}
