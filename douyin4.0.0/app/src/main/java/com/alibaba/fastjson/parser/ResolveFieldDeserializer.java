package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.p090a.FieldDeserializer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: com.alibaba.fastjson.parser.m */
/* loaded from: classes.dex */
final class ResolveFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    private final int f10809a;

    /* renamed from: f */
    private final List f10810f;

    /* renamed from: g */
    private final DefaultJSONParser f10811g;

    /* renamed from: h */
    private final Object f10812h;

    /* renamed from: i */
    private final Map f10813i;

    /* renamed from: j */
    private final Collection f10814j;

    @Override // com.alibaba.fastjson.parser.p090a.FieldDeserializer
    /* renamed from: a */
    public void mo33247a(DefaultJSONParser bVar, Object obj, Type type, Map<String, Object> map) {
    }

    public ResolveFieldDeserializer(DefaultJSONParser bVar, List list, int i) {
        super(null, null, 0);
        this.f10811g = bVar;
        this.f10809a = i;
        this.f10810f = list;
        this.f10812h = null;
        this.f10813i = null;
        this.f10814j = null;
    }

    public ResolveFieldDeserializer(Map map, Object obj) {
        super(null, null, 0);
        this.f10811g = null;
        this.f10809a = -1;
        this.f10810f = null;
        this.f10812h = obj;
        this.f10813i = map;
        this.f10814j = null;
    }

    public ResolveFieldDeserializer(Collection collection) {
        super(null, null, 0);
        this.f10811g = null;
        this.f10809a = -1;
        this.f10810f = null;
        this.f10812h = null;
        this.f10813i = null;
        this.f10814j = collection;
    }

    @Override // com.alibaba.fastjson.parser.p090a.FieldDeserializer
    /* renamed from: a */
    public void mo33246a(Object obj, Object obj2) {
        JSONArray jSONArray;
        Object relatedArray;
        Map map = this.f10813i;
        if (map != null) {
            map.put(this.f10812h, obj2);
            return;
        }
        Collection collection = this.f10814j;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        this.f10810f.set(this.f10809a, obj2);
        List list = this.f10810f;
        if ((list instanceof JSONArray) && (relatedArray = (jSONArray = (JSONArray) list).getRelatedArray()) != null && Array.getLength(relatedArray) > this.f10809a) {
            if (jSONArray.getComponentType() != null) {
                obj2 = TypeUtils.m33445a(obj2, jSONArray.getComponentType(), this.f10811g.f10695b);
            }
            Array.set(relatedArray, this.f10809a, obj2);
        }
    }
}
