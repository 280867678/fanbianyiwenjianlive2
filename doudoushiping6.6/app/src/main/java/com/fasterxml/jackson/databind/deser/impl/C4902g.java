package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.AbstractC4738ab;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.g */
/* loaded from: classes3.dex */
public class C4902g {

    /* renamed from: a */
    protected Object f14648a;

    /* renamed from: b */
    protected final ObjectIdGenerator.IdKey f14649b;

    /* renamed from: c */
    protected LinkedList<AbstractC4903a> f14650c;

    /* renamed from: d */
    protected AbstractC4738ab f14651d;

    /* renamed from: a */
    public boolean m53627a(DeserializationContext deserializationContext) {
        return false;
    }

    public C4902g(ObjectIdGenerator.IdKey idKey) {
        this.f14649b = idKey;
    }

    /* renamed from: a */
    public void m53628a(AbstractC4738ab abVar) {
        this.f14651d = abVar;
    }

    /* renamed from: a */
    public ObjectIdGenerator.IdKey m53629a() {
        return this.f14649b;
    }

    /* renamed from: a */
    public void m53626a(AbstractC4903a aVar) {
        if (this.f14650c == null) {
            this.f14650c = new LinkedList<>();
        }
        this.f14650c.add(aVar);
    }

    /* renamed from: a */
    public void m53625a(Object obj) throws IOException {
        this.f14651d.mo54867a(this.f14649b, obj);
        this.f14648a = obj;
        Object obj2 = this.f14649b.key;
        LinkedList<AbstractC4903a> linkedList = this.f14650c;
        if (linkedList != null) {
            Iterator<AbstractC4903a> it2 = linkedList.iterator();
            this.f14650c = null;
            while (it2.hasNext()) {
                it2.next().mo53603a(obj2, obj);
            }
        }
    }

    /* renamed from: b */
    public Object m53624b() {
        Object a = this.f14651d.mo54868a(this.f14649b);
        this.f14648a = a;
        return a;
    }

    /* renamed from: c */
    public boolean m53623c() {
        LinkedList<AbstractC4903a> linkedList = this.f14650c;
        return linkedList != null && !linkedList.isEmpty();
    }

    /* renamed from: d */
    public Iterator<AbstractC4903a> m53622d() {
        LinkedList<AbstractC4903a> linkedList = this.f14650c;
        if (linkedList == null) {
            return Collections.emptyList().iterator();
        }
        return linkedList.iterator();
    }

    /* renamed from: e */
    public AbstractC4738ab m53621e() {
        return this.f14651d;
    }

    public String toString() {
        return String.valueOf(this.f14649b);
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.g$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC4903a {

        /* renamed from: a */
        private final UnresolvedForwardReference f14652a;

        /* renamed from: b */
        private final Class<?> f14653b;

        /* renamed from: a */
        public abstract void mo53603a(Object obj, Object obj2) throws IOException;

        public AbstractC4903a(UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            this.f14652a = unresolvedForwardReference;
            this.f14653b = cls;
        }

        public AbstractC4903a(UnresolvedForwardReference unresolvedForwardReference, JavaType javaType) {
            this.f14652a = unresolvedForwardReference;
            this.f14653b = javaType.getRawClass();
        }

        /* renamed from: a */
        public JsonLocation m53620a() {
            return this.f14652a.getLocation();
        }

        /* renamed from: b */
        public Class<?> m53619b() {
            return this.f14653b;
        }

        /* renamed from: b */
        public boolean m53618b(Object obj) {
            return obj.equals(this.f14652a.getUnresolvedId());
        }
    }
}
