package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.ser.AbstractC5049b;
import com.fasterxml.jackson.databind.ser.AbstractC5053f;
import com.fasterxml.jackson.databind.ser.AbstractC5056h;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class SimpleFilterProvider extends AbstractC5053f implements Serializable {
    private static final long serialVersionUID = 1;
    protected boolean _cfgFailOnUnknownId;
    protected AbstractC5056h _defaultFilter;
    protected final Map<String, AbstractC5056h> _filtersById;

    public SimpleFilterProvider() {
        this(new HashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleFilterProvider(Map<String, ?> map) {
        this._cfgFailOnUnknownId = true;
        for (Object obj : map.values()) {
            if (!(obj instanceof AbstractC5056h)) {
                this._filtersById = m52955a(map);
                return;
            }
        }
        this._filtersById = map;
    }

    /* renamed from: a */
    private static final Map<String, AbstractC5056h> m52955a(Map<String, ?> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof AbstractC5056h) {
                hashMap.put(entry.getKey(), (AbstractC5056h) value);
            } else if (value instanceof AbstractC5049b) {
                hashMap.put(entry.getKey(), m52956a((AbstractC5049b) value));
            } else {
                throw new IllegalArgumentException("Unrecognized filter type (" + value.getClass().getName() + ")");
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private static final AbstractC5056h m52956a(AbstractC5049b bVar) {
        return SimpleBeanPropertyFilter.from(bVar);
    }

    @Deprecated
    public SimpleFilterProvider setDefaultFilter(AbstractC5049b bVar) {
        this._defaultFilter = SimpleBeanPropertyFilter.from(bVar);
        return this;
    }

    public SimpleFilterProvider setDefaultFilter(AbstractC5056h hVar) {
        this._defaultFilter = hVar;
        return this;
    }

    public SimpleFilterProvider setDefaultFilter(SimpleBeanPropertyFilter simpleBeanPropertyFilter) {
        this._defaultFilter = simpleBeanPropertyFilter;
        return this;
    }

    public AbstractC5056h getDefaultFilter() {
        return this._defaultFilter;
    }

    public SimpleFilterProvider setFailOnUnknownId(boolean z) {
        this._cfgFailOnUnknownId = z;
        return this;
    }

    public boolean willFailOnUnknownId() {
        return this._cfgFailOnUnknownId;
    }

    @Deprecated
    public SimpleFilterProvider addFilter(String str, AbstractC5049b bVar) {
        this._filtersById.put(str, m52956a(bVar));
        return this;
    }

    public SimpleFilterProvider addFilter(String str, AbstractC5056h hVar) {
        this._filtersById.put(str, hVar);
        return this;
    }

    public SimpleFilterProvider addFilter(String str, SimpleBeanPropertyFilter simpleBeanPropertyFilter) {
        this._filtersById.put(str, simpleBeanPropertyFilter);
        return this;
    }

    public AbstractC5056h removeFilter(String str) {
        return this._filtersById.remove(str);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5053f
    @Deprecated
    public AbstractC5049b findFilter(Object obj) {
        throw new UnsupportedOperationException("Access to deprecated filters not supported");
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5053f
    public AbstractC5056h findPropertyFilter(Object obj, Object obj2) {
        AbstractC5056h hVar = this._filtersById.get(obj);
        if (hVar != null || (hVar = this._defaultFilter) != null || !this._cfgFailOnUnknownId) {
            return hVar;
        }
        throw new IllegalArgumentException("No filter configured with id '" + obj + "' (type " + obj.getClass().getName() + ")");
    }
}
