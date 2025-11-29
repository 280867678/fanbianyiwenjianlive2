package p477jc.glide.load.engine;

import java.util.Map;
import p477jc.glide.load.Key;
import p477jc.glide.load.Options;
import p477jc.glide.load.Transformation;

/* renamed from: jc.glide.load.engine.EngineKeyFactory */
/* loaded from: classes.dex */
class EngineKeyFactory {
    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineKey buildKey(Object obj, Key key, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options options) {
        return new EngineKey(obj, key, i, i2, map, cls, cls2, options);
    }
}
