package com.p168a.p169a.p174d;

import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.q */
/* loaded from: classes.dex */
public class CharacterCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final CharacterCodec f7763a = new CharacterCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 4;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        Character ch = (Character) obj;
        if (ch == null) {
            baVar.m17012a("");
        } else if (ch.charValue() == 0) {
            baVar.m17012a("\u0000");
        } else {
            baVar.m17012a(ch.toString());
        }
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        Object m = aVar.m17310m();
        if (m == null) {
            return null;
        }
        return (T) TypeUtils.m16878c(m);
    }
}
