package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.b;
import com.alibaba.fastjson.parser.p.f;
import java.io.IOException;
import java.lang.reflect.Type;

/* compiled from: StringCodec.java */
/* loaded from: classes.dex */
public class b0 implements t, f {

    /* renamed from: a  reason: collision with root package name */
    public static b0 f2991a = new b0();

    private b0() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        String str = (String) obj;
        z zVar = mVar.f3005b;
        if (str == null) {
            zVar.Q();
        } else {
            zVar.f(str);
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        return (T) bVar.X();
    }
}
