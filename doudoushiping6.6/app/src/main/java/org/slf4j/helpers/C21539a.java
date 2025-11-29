package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.slf4j.p600a.AbstractC21526c;

/* renamed from: org.slf4j.helpers.a */
/* loaded from: classes.dex */
public class C21539a implements AbstractC21526c {

    /* renamed from: a */
    private InheritableThreadLocal<Map<String, String>> f66725a = new InheritableThreadLocal<Map<String, String>>() { // from class: org.slf4j.helpers.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Map<String, String> childValue(Map<String, String> map) {
            if (map == null) {
                return null;
            }
            return new HashMap(map);
        }
    };

    @Override // org.slf4j.p600a.AbstractC21526c
    /* renamed from: a */
    public void mo1040a(String str, String str2) {
        if (str != null) {
            Map<String, String> map = this.f66725a.get();
            if (map == null) {
                map = new HashMap<>();
                this.f66725a.set(map);
            }
            map.put(str, str2);
            return;
        }
        throw new IllegalArgumentException("key cannot be null");
    }

    @Override // org.slf4j.p600a.AbstractC21526c
    /* renamed from: a */
    public String mo1041a(String str) {
        Map<String, String> map = this.f66725a.get();
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // org.slf4j.p600a.AbstractC21526c
    /* renamed from: b */
    public void mo1038b(String str) {
        Map<String, String> map = this.f66725a.get();
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // org.slf4j.p600a.AbstractC21526c
    /* renamed from: a */
    public void mo1042a() {
        Map<String, String> map = this.f66725a.get();
        if (map != null) {
            map.clear();
            this.f66725a.remove();
        }
    }

    /* renamed from: b */
    public Set<String> m1070b() {
        Map<String, String> map = this.f66725a.get();
        if (map != null) {
            return map.keySet();
        }
        return null;
    }

    @Override // org.slf4j.p600a.AbstractC21526c
    /* renamed from: c */
    public Map<String, String> mo1037c() {
        Map<String, String> map = this.f66725a.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // org.slf4j.p600a.AbstractC21526c
    /* renamed from: a */
    public void mo1039a(Map<String, String> map) {
        this.f66725a.set(new HashMap(map));
    }
}
