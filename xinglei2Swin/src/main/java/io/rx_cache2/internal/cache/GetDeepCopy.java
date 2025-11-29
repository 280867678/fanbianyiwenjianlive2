package io.rx_cache2.internal.cache;

import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

public final class GetDeepCopy extends Action {
    private final JolyglotGenerics jolyglot;

    @Inject
    public GetDeepCopy(Memory memory, Persistence persistence, JolyglotGenerics jolyglotGenerics) {
        super(memory, persistence);
        this.jolyglot = jolyglotGenerics;
    }

    public <T> T deepCopy(T r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r5.getClass();	 Catch:{ Exception -> 0x002d }
        r1 = java.util.Collection.class;	 Catch:{ Exception -> 0x002d }
        r1 = r1.isAssignableFrom(r0);	 Catch:{ Exception -> 0x002d }
        r2 = r0.isArray();	 Catch:{ Exception -> 0x002d }
        r3 = java.util.Map.class;	 Catch:{ Exception -> 0x002d }
        r0 = r3.isAssignableFrom(r0);	 Catch:{ Exception -> 0x002d }
        if (r1 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x002d }
    L_0x0016:
        r5 = r4.getDeepCopyCollection(r5);	 Catch:{ Exception -> 0x002d }
        return r5;	 Catch:{ Exception -> 0x002d }
    L_0x001b:
        if (r2 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x002d }
    L_0x001d:
        r5 = r4.getDeepCopyArray(r5);	 Catch:{ Exception -> 0x002d }
        return r5;	 Catch:{ Exception -> 0x002d }
    L_0x0022:
        if (r0 == 0) goto L_0x0029;	 Catch:{ Exception -> 0x002d }
    L_0x0024:
        r5 = r4.getDeepCopyMap(r5);	 Catch:{ Exception -> 0x002d }
        return r5;	 Catch:{ Exception -> 0x002d }
    L_0x0029:
        r5 = r4.getDeepCopyObject(r5);	 Catch:{ Exception -> 0x002d }
    L_0x002d:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.cache.GetDeepCopy.deepCopy(java.lang.Object):T");
    }

    private <T> T getDeepCopyCollection(T t) {
        Collection collection = (Collection) t;
        if (collection.isEmpty()) {
            return t;
        }
        Type type = t.getClass();
        if (List.class.isAssignableFrom(type)) {
            type = List.class;
        }
        Class cls = collection.toArray()[0].getClass();
        Type newParameterizedType = this.jolyglot.newParameterizedType(type, cls);
        return this.jolyglot.fromJson(this.jolyglot.toJson(t), newParameterizedType);
    }

    private <T> T getDeepCopyArray(T t) {
        Object[] objArr = (Object[]) t;
        if (objArr.length == 0) {
            return t;
        }
        Type arrayOf = this.jolyglot.arrayOf(objArr[0].getClass());
        return this.jolyglot.fromJson(this.jolyglot.toJson(t), arrayOf);
    }

    private <T, K, V> T getDeepCopyMap(T t) {
        Map map = (Map) t;
        if (map.isEmpty()) {
            return t;
        }
        Class cls = map.values().toArray()[0].getClass();
        Class cls2 = map.keySet().toArray()[0].getClass();
        Type newParameterizedType = this.jolyglot.newParameterizedType(Map.class, cls2, cls);
        return this.jolyglot.fromJson(this.jolyglot.toJson(t), newParameterizedType);
    }

    private <T> T getDeepCopyObject(T t) {
        if (t == null) {
            return t;
        }
        Type newParameterizedType = this.jolyglot.newParameterizedType(t.getClass(), new Type[0]);
        return this.jolyglot.fromJson(this.jolyglot.toJson(t), newParameterizedType);
    }
}
