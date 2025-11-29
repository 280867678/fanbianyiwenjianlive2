package com.gg.ssp.net.x.d.e;

import com.gg.ssp.net.x.a.b.h;
import com.gg.ssp.net.x.d.a.b;
import com.gg.ssp.net.x.d.b.i;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* access modifiers changed from: package-private */
/* compiled from: ObjectLoader */
public class j extends h<Object> {
    private final Type b;
    private final Class<?> c;
    private final i d;
    private final h<?> e;

    public j(Type type) {
        b bVar;
        Class cls;
        this.b = type;
        if (type instanceof ParameterizedType) {
            this.c = (Class) ((ParameterizedType) type).getRawType();
        } else if (!(type instanceof TypeVariable)) {
            this.c = (Class) type;
        } else {
            throw new IllegalArgumentException("not support callback type " + type.toString());
        }
        if (List.class.equals(this.c)) {
            type = h.a(this.b, List.class, 0);
            if (type instanceof ParameterizedType) {
                cls = (Class) ((ParameterizedType) type).getRawType();
            } else if (!(type instanceof TypeVariable)) {
                cls = (Class) type;
            } else {
                throw new IllegalArgumentException("not support callback type " + type.toString());
            }
            bVar = (b) cls.getAnnotation(b.class);
        } else {
            bVar = (b) this.c.getAnnotation(b.class);
        }
        if (bVar != null) {
            try {
                Class<? extends i> a = bVar.a();
                this.d = (i) a.newInstance();
                this.e = i.a(h.a(a, i.class, 0));
                if (this.e instanceof j) {
                    throw new IllegalArgumentException("not support callback type " + type);
                }
            } catch (Throwable th) {
                throw new RuntimeException("create parser error", th);
            }
        } else {
            throw new IllegalArgumentException("not found @HttpResponse from " + type);
        }
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public h<Object> a() {
        throw new IllegalAccessError("use constructor create ObjectLoader.");
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void a(m mVar) {
        this.e.a(mVar);
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public Object c(e eVar) {
        eVar.a(this.d);
        return this.d.a(this.b, this.c, this.e.c(eVar));
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public Object b(DiskCacheEntity diskCacheEntity) {
        return this.d.a(this.b, this.c, this.e.b(diskCacheEntity));
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void b(e eVar) {
        this.e.b(eVar);
    }
}
