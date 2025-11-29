package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.annotation.ac */
/* loaded from: classes3.dex */
public class C4739ac implements AbstractC4738ab {

    /* renamed from: a */
    protected Map<ObjectIdGenerator.IdKey, Object> f13907a;

    @Override // com.fasterxml.jackson.annotation.AbstractC4738ab
    /* renamed from: a */
    public void mo54867a(ObjectIdGenerator.IdKey idKey, Object obj) {
        Map<ObjectIdGenerator.IdKey, Object> map = this.f13907a;
        if (map == null) {
            this.f13907a = new HashMap();
        } else if (map.containsKey(idKey)) {
            throw new IllegalStateException("Already had POJO for id (" + idKey.key.getClass().getName() + ") [" + idKey + "]");
        }
        this.f13907a.put(idKey, obj);
    }

    @Override // com.fasterxml.jackson.annotation.AbstractC4738ab
    /* renamed from: a */
    public Object mo54868a(ObjectIdGenerator.IdKey idKey) {
        Map<ObjectIdGenerator.IdKey, Object> map = this.f13907a;
        if (map == null) {
            return null;
        }
        return map.get(idKey);
    }

    @Override // com.fasterxml.jackson.annotation.AbstractC4738ab
    /* renamed from: a */
    public boolean mo54866a(AbstractC4738ab abVar) {
        return abVar.getClass() == getClass();
    }

    @Override // com.fasterxml.jackson.annotation.AbstractC4738ab
    /* renamed from: a */
    public AbstractC4738ab mo54865a(Object obj) {
        return new C4739ac();
    }
}
