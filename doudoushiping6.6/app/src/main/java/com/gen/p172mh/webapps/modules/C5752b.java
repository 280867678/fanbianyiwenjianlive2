package com.gen.p172mh.webapps.modules;

import com.eclipsesource.p157v8.V8Object;
import com.gen.p172mh.webapps.build.AbstractC5719c;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.modules.b */
/* loaded from: classes4.dex */
public class C5752b {

    /* renamed from: a */
    V8Object f16768a;

    /* renamed from: b */
    Map<String, V8Object> f16769b = new HashMap();

    /* renamed from: c */
    AbstractC5719c f16770c;

    /* renamed from: d */
    String f16771d;

    /* renamed from: a */
    public String m51517a() {
        return this.f16771d;
    }

    /* renamed from: a */
    public void m51514a(String str) {
        this.f16771d = str;
    }

    /* renamed from: b */
    public V8Object m51513b() {
        return this.f16768a;
    }

    /* renamed from: a */
    public void m51516a(V8Object v8Object) {
        this.f16768a = v8Object;
    }

    /* renamed from: c */
    public WebEngine m51512c() {
        return this.f16770c.mo51591c();
    }

    /* renamed from: a */
    public void m51515a(AbstractC5719c cVar) {
        this.f16770c = cVar;
    }

    /* renamed from: d */
    public AbstractC5719c m51511d() {
        return this.f16770c;
    }

    /* renamed from: e */
    public Map<String, V8Object> m51510e() {
        return this.f16769b;
    }

    /* renamed from: f */
    public void m51509f() {
        Map<String, V8Object> map = this.f16769b;
        if (map != null) {
            map.clear();
            this.f16769b = null;
        }
        V8Object v8Object = this.f16768a;
        if (v8Object != null) {
            v8Object.close();
            this.f16768a = null;
        }
        if (this.f16770c != null) {
            this.f16770c = null;
        }
    }
}
