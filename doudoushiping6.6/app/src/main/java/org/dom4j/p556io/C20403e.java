package org.dom4j.p556io;

import java.util.ArrayList;
import java.util.HashMap;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.AbstractC20439k;

/* renamed from: org.dom4j.io.e */
/* loaded from: classes.dex */
class C20403e implements AbstractC20429j {

    /* renamed from: a */
    private boolean f62854a = true;

    /* renamed from: b */
    private String f62855b = "/";

    /* renamed from: c */
    private ArrayList<String> f62856c = new ArrayList<>();

    /* renamed from: d */
    private ArrayList<AbstractC20429j> f62857d = new ArrayList<>();

    /* renamed from: e */
    private HashMap<String, AbstractC20429j> f62858e = new HashMap<>();

    /* renamed from: f */
    private AbstractC20429j f62859f;

    /* renamed from: a */
    public void m6452a(String str, AbstractC20429j jVar) {
        this.f62858e.put(str, jVar);
    }

    /* renamed from: a */
    public AbstractC20429j m6453a(String str) {
        return this.f62858e.remove(str);
    }

    /* renamed from: b */
    public boolean m6449b(String str) {
        return this.f62858e.containsKey(str);
    }

    /* renamed from: c */
    public AbstractC20429j m6447c(String str) {
        return this.f62858e.get(str);
    }

    /* renamed from: a */
    public int m6454a() {
        return this.f62857d.size();
    }

    /* renamed from: a */
    public void m6451a(AbstractC20429j jVar) {
        this.f62859f = jVar;
    }

    /* renamed from: b */
    public void m6450b() {
        this.f62854a = true;
        this.f62855b = "/";
        this.f62856c.clear();
        this.f62857d.clear();
        this.f62858e.clear();
        this.f62859f = null;
    }

    /* renamed from: c */
    public String m6448c() {
        return this.f62855b;
    }

    @Override // org.dom4j.AbstractC20429j
    /* renamed from: a */
    public void mo6180a(AbstractC20439k kVar) {
        AbstractC20429j jVar;
        AbstractC20395i c = kVar.mo6155c();
        this.f62856c.add(this.f62855b);
        if (this.f62854a) {
            this.f62855b += c.getName();
            this.f62854a = false;
        } else {
            this.f62855b += "/" + c.getName();
        }
        HashMap<String, AbstractC20429j> hashMap = this.f62858e;
        if (hashMap != null && hashMap.containsKey(this.f62855b)) {
            AbstractC20429j jVar2 = this.f62858e.get(this.f62855b);
            this.f62857d.add(jVar2);
            jVar2.mo6180a(kVar);
        } else if (this.f62857d.isEmpty() && (jVar = this.f62859f) != null) {
            jVar.mo6180a(kVar);
        }
    }

    @Override // org.dom4j.AbstractC20429j
    /* renamed from: b */
    public void mo6179b(AbstractC20439k kVar) {
        AbstractC20429j jVar;
        HashMap<String, AbstractC20429j> hashMap = this.f62858e;
        if (hashMap != null && hashMap.containsKey(this.f62855b)) {
            ArrayList<AbstractC20429j> arrayList = this.f62857d;
            arrayList.remove(arrayList.size() - 1);
            this.f62858e.get(this.f62855b).mo6179b(kVar);
        } else if (this.f62857d.isEmpty() && (jVar = this.f62859f) != null) {
            jVar.mo6179b(kVar);
        }
        ArrayList<String> arrayList2 = this.f62856c;
        this.f62855b = arrayList2.remove(arrayList2.size() - 1);
        if (this.f62856c.size() == 0) {
            this.f62854a = true;
        }
    }
}
