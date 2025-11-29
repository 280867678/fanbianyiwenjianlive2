package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.p.d;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: ResolveFieldDeserializer.java */
/* loaded from: classes.dex */
final class m extends d {
    private final int e;
    private final List f;
    private final b g;
    private final Object h;
    private final Map i;
    private final Collection j;

    public m(b bVar, List list, int i) {
        super(null, null, 0);
        this.g = bVar;
        this.e = i;
        this.f = list;
        this.h = null;
        this.i = null;
        this.j = null;
    }

    @Override // com.alibaba.fastjson.parser.p.d
    public void a(b bVar, Object obj, Type type, Map<String, Object> map) {
    }

    @Override // com.alibaba.fastjson.parser.p.d
    public void a(Object obj, Object obj2) {
        JSONArray jSONArray;
        Object relatedArray;
        Map map = this.i;
        if (map != null) {
            map.put(this.h, obj2);
            return;
        }
        Collection collection = this.j;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        this.f.set(this.e, obj2);
        List list = this.f;
        if ((list instanceof JSONArray) && (relatedArray = (jSONArray = (JSONArray) list).getRelatedArray()) != null && Array.getLength(relatedArray) > this.e) {
            if (jSONArray.getComponentType() != null) {
                obj2 = com.alibaba.fastjson.h.d.a(obj2, jSONArray.getComponentType(), this.g.p0);
            }
            Array.set(relatedArray, this.e, obj2);
        }
    }

    public m(Map map, Object obj) {
        super(null, null, 0);
        this.g = null;
        this.e = -1;
        this.f = null;
        this.h = obj;
        this.i = map;
        this.j = null;
    }

    public m(Collection collection) {
        super(null, null, 0);
        this.g = null;
        this.e = -1;
        this.f = null;
        this.h = null;
        this.i = null;
        this.j = collection;
    }
}
