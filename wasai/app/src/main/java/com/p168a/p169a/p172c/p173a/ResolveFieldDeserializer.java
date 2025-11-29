package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSONArray;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p177f.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: com.a.a.c.a.v */
/* loaded from: classes.dex */
public final class ResolveFieldDeserializer extends FieldDeserializer {

    /* renamed from: a */
    private final int f7523a;

    /* renamed from: d */
    private final List f7524d;

    /* renamed from: e */
    private final DefaultJSONParser f7525e;

    /* renamed from: f */
    private final Object f7526f;

    /* renamed from: g */
    private final Map f7527g;

    /* renamed from: h */
    private final Collection f7528h;

    @Override // com.p168a.p169a.p172c.p173a.FieldDeserializer
    /* renamed from: a */
    public void mo17237a(DefaultJSONParser aVar, Object obj, Type type, Map<String, Object> map) {
    }

    public ResolveFieldDeserializer(DefaultJSONParser aVar, List list, int i) {
        super(null, null);
        this.f7525e = aVar;
        this.f7523a = i;
        this.f7524d = list;
        this.f7526f = null;
        this.f7527g = null;
        this.f7528h = null;
    }

    public ResolveFieldDeserializer(Map map, Object obj) {
        super(null, null);
        this.f7525e = null;
        this.f7523a = -1;
        this.f7524d = null;
        this.f7526f = obj;
        this.f7527g = map;
        this.f7528h = null;
    }

    public ResolveFieldDeserializer(Collection collection) {
        super(null, null);
        this.f7525e = null;
        this.f7523a = -1;
        this.f7524d = null;
        this.f7526f = null;
        this.f7527g = null;
        this.f7528h = collection;
    }

    @Override // com.p168a.p169a.p172c.p173a.FieldDeserializer
    /* renamed from: a */
    public void mo17236a(Object obj, Object obj2) {
        JSONArray bVar;
        Object b;
        Map map = this.f7527g;
        if (map != null) {
            map.put(this.f7526f, obj2);
            return;
        }
        Collection collection = this.f7528h;
        if (collection != null) {
            collection.add(obj2);
            return;
        }
        this.f7524d.set(this.f7523a, obj2);
        List list = this.f7524d;
        if ((list instanceof JSONArray) && (b = (bVar = (JSONArray) list).m17400b()) != null && Array.getLength(b) > this.f7523a) {
            if (bVar.m17398c() != null) {
                obj2 = TypeUtils.m16893a(obj2, bVar.m17398c(), this.f7525e.m17319d());
            }
            Array.set(b, this.f7523a, obj2);
        }
    }
}
