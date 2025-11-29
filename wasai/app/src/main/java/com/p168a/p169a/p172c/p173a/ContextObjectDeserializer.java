package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.p172c.DefaultJSONParser;
import java.lang.reflect.Type;

/* renamed from: com.a.a.c.a.e */
/* loaded from: classes.dex */
public abstract class ContextObjectDeserializer implements ObjectDeserializer {
    /* renamed from: a */
    public abstract <T> T mo17246a(DefaultJSONParser aVar, Type type, Object obj, String str, int i);

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        return (T) mo17246a(aVar, type, obj, null, 0);
    }
}
