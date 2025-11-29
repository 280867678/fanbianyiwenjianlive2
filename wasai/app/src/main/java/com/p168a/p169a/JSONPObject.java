package com.p168a.p169a;

import com.p168a.p169a.p174d.JSONSerializable;
import com.p168a.p169a.p174d.JSONSerializer;
import com.p168a.p169a.p174d.SerializeWriter;
import com.p168a.p169a.p174d.SerializerFeature;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.a.a.f */
/* loaded from: classes.dex */
public class JSONPObject implements JSONSerializable {

    /* renamed from: a */
    public static String f7789a = "/**/";

    /* renamed from: c */
    private static final int f7790c = SerializerFeature.BrowserSecure.f7740E;

    /* renamed from: b */
    private String f7791b;

    /* renamed from: d */
    private final List<Object> f7792d = new ArrayList();

    public JSONPObject() {
    }

    public JSONPObject(String str) {
        this.f7791b = str;
    }

    /* renamed from: a */
    public void m16956a(Object obj) {
        this.f7792d.add(obj);
    }

    @Override // com.p168a.p169a.p174d.JSONSerializable
    /* renamed from: a */
    public void mo16957a(JSONSerializer agVar, Object obj, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        int i2 = f7790c;
        if ((i & i2) != 0 || baVar.m17020a(i2)) {
            baVar.write(f7789a);
        }
        baVar.write(this.f7791b);
        baVar.write(40);
        for (int i3 = 0; i3 < this.f7792d.size(); i3++) {
            if (i3 != 0) {
                baVar.write(44);
            }
            agVar.m17073c(this.f7792d.get(i3));
        }
        baVar.write(41);
    }

    public String toString() {
        return JSON.m17447a(this);
    }
}
