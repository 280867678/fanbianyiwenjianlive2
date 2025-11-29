package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.p083a.FieldDeserializer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: com.alibaba.fastjson.parser.m */
/* loaded from: classes.dex */
final class ResolveFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    private final int f9279a;

    /* renamed from: f */
    private final List f9280f;

    /* renamed from: g */
    private final DefaultJSONParser f9281g;

    /* renamed from: h */
    private final Object f9282h;

    /* renamed from: i */
    private final Map f9283i;

    /* renamed from: j */
    private final Collection f9284j;

    @Override // com.alibaba.fastjson.parser.p083a.FieldDeserializer
    /* renamed from: a */
    public void mo29403a(DefaultJSONParser bVar, Object obj, Type type, Map<String, Object> map) {
    }

    public ResolveFieldDeserializer(DefaultJSONParser bVar, List list, int i) {
        super(null, null, 0);
        this.f9281g = bVar;
        this.f9279a = i;
        this.f9280f = list;
        this.f9282h = null;
        this.f9283i = null;
        this.f9284j = null;
    }

    public ResolveFieldDeserializer(Map map, Object obj) {
        super(null, null, 0);
        this.f9281g = null;
        this.f9279a = -1;
        this.f9280f = null;
        this.f9282h = obj;
        this.f9283i = map;
        this.f9284j = null;
    }

    public ResolveFieldDeserializer(Collection collection) {
        super(null, null, 0);
        this.f9281g = null;
        this.f9279a = -1;
        this.f9280f = null;
        this.f9282h = null;
        this.f9283i = null;
        this.f9284j = collection;
    }

    @Override // com.alibaba.fastjson.parser.p083a.FieldDeserializer
    /* renamed from: a */
    public void mo29402a(Object obj, Object obj2) {
        JSONArray jSONArray;
        Object relatedArray;
        Map map = this.f9283i;
        if (map != null) {
            map.put(this.f9282h, obj2);
            return;
        }
        Collection collection = this.f9284j;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        this.f9280f.set(this.f9279a, obj2);
        List list = this.f9280f;
        if ((list instanceof JSONArray) && (relatedArray = (jSONArray = (JSONArray) list).getRelatedArray()) != null && Array.getLength(relatedArray) > this.f9279a) {
            if (jSONArray.getComponentType() != null) {
                obj2 = TypeUtils.m29601a(obj2, jSONArray.getComponentType(), this.f9281g.f9165b);
            }
            Array.set(relatedArray, this.f9279a, obj2);
        }
    }
}
