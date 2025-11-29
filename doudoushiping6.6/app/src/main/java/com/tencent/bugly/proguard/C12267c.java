package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.tencent.bugly.proguard.c */
/* loaded from: classes5.dex */
public class C12267c extends C12244a {

    /* renamed from: d */
    protected HashMap<String, byte[]> f41826d = null;

    /* renamed from: e */
    private HashMap<String, Object> f41827e = new HashMap<>();

    /* renamed from: f */
    private C12273i f41828f = new C12273i();

    @Override // com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo30750a(String str) {
        super.mo30750a(str);
    }

    /* renamed from: c */
    public void mo30743c() {
        this.f41826d = new HashMap<>();
    }

    @Override // com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public <T> void mo30747a(String str, T t) {
        if (this.f41826d == null) {
            super.mo30747a(str, (String) t);
        } else if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        } else if (t == null) {
            throw new IllegalArgumentException("put value can not is null");
        } else if (!(t instanceof Set)) {
            C12275j jVar = new C12275j();
            jVar.m30694a(this.f41699b);
            jVar.m30695a(t, 0);
            this.f41826d.put(str, C12277l.m30679a(jVar.m30701a()));
        } else {
            throw new IllegalArgumentException("can not support Set");
        }
    }

    /* renamed from: b */
    public final <T> T m30749b(String str, T t) throws C12266b {
        HashMap<String, byte[]> hashMap = this.f41826d;
        if (hashMap != null) {
            if (!hashMap.containsKey(str)) {
                return null;
            }
            if (this.f41827e.containsKey(str)) {
                return (T) this.f41827e.get(str);
            }
            try {
                this.f41828f.m30712a(this.f41826d.get(str));
                this.f41828f.m30716a(this.f41699b);
                T t2 = (T) this.f41828f.m30717a((C12273i) t, 0, true);
                if (t2 != null) {
                    this.f41827e.put(str, t2);
                }
                return t2;
            } catch (Exception e) {
                throw new C12266b(e);
            }
        } else if (!this.f41698a.containsKey(str)) {
            return null;
        } else {
            if (this.f41827e.containsKey(str)) {
                return (T) this.f41827e.get(str);
            }
            byte[] bArr = new byte[0];
            Iterator<Map.Entry<String, byte[]>> it2 = this.f41698a.get(str).entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry<String, byte[]> next = it2.next();
                next.getKey();
                bArr = next.getValue();
            }
            try {
                this.f41828f.m30712a(bArr);
                this.f41828f.m30716a(this.f41699b);
                T t3 = (T) this.f41828f.m30717a((C12273i) t, 0, true);
                this.f41827e.put(str, t3);
                return t3;
            } catch (Exception e2) {
                throw new C12266b(e2);
            }
        }
    }

    @Override // com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public byte[] mo30748a() {
        if (this.f41826d == null) {
            return super.mo30748a();
        }
        C12275j jVar = new C12275j(0);
        jVar.m30694a(this.f41699b);
        jVar.m30691a((Map) this.f41826d, 0);
        return C12277l.m30679a(jVar.m30701a());
    }

    @Override // com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public void mo30746a(byte[] bArr) {
        try {
            super.mo30746a(bArr);
        } catch (Exception unused) {
            this.f41828f.m30712a(bArr);
            this.f41828f.m30716a(this.f41699b);
            HashMap hashMap = new HashMap(1);
            hashMap.put("", new byte[0]);
            this.f41826d = this.f41828f.m30715a((Map) hashMap, 0, false);
        }
    }
}
