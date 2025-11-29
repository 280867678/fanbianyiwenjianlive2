package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.b;
import com.alibaba.fastjson.parser.d;
import java.io.IOException;
import java.lang.reflect.Type;

/* compiled from: BooleanCodec.java */
/* loaded from: classes.dex */
public final class f implements t, com.alibaba.fastjson.parser.p.f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f2998a = new f();

    private f() {
    }

    @Override // com.alibaba.fastjson.serializer.t
    public void a(m mVar, Object obj, Object obj2, Type type) throws IOException {
        z zVar = mVar.f3005b;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            if ((zVar.q0 & SerializerFeature.WriteNullBooleanAsFalse.mask) != 0) {
                zVar.write("false");
            } else {
                zVar.Q();
            }
        } else if (bool.booleanValue()) {
            zVar.write("true");
        } else {
            zVar.write("false");
        }
    }

    @Override // com.alibaba.fastjson.parser.p.f
    public <T> T a(b bVar, Type type, Object obj) {
        d dVar = bVar.s0;
        int u = dVar.u();
        if (u == 6) {
            dVar.b(16);
            return (T) Boolean.TRUE;
        } else if (u == 7) {
            dVar.b(16);
            return (T) Boolean.FALSE;
        } else if (u == 2) {
            int e = dVar.e();
            dVar.b(16);
            if (e == 1) {
                return (T) Boolean.TRUE;
            }
            return (T) Boolean.FALSE;
        } else {
            Object V = bVar.V();
            if (V == null) {
                return null;
            }
            return (T) com.alibaba.fastjson.h.d.c(V);
        }
    }
}
