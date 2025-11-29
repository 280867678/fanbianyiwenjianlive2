package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.o */
/* loaded from: classes.dex */
class EngineKeyFactory {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public EngineKey m27959a(Object obj, AbstractC2119c cVar, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options fVar) {
        return new EngineKey(obj, cVar, i, i2, map, cls, cls2, fVar);
    }
}
