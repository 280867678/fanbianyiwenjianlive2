package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever;", "", "()V", "cache", "Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "notOnJava9", "buildCache", "continuation", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "getModuleName", "", "Cache", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
final class ModuleNameRetriever {
    public static final ModuleNameRetriever INSTANCE = new ModuleNameRetriever();
    @Nullable
    @JvmField
    public static Cache cache;
    private static final Cache notOnJava9 = new Cache(null, null, null);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "", "getModuleMethod", "Ljava/lang/reflect/Method;", "getDescriptorMethod", "nameMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
    private static final class Cache {
        @Nullable
        @JvmField
        public final Method getDescriptorMethod;
        @Nullable
        @JvmField
        public final Method getModuleMethod;
        @Nullable
        @JvmField
        public final Method nameMethod;

        public Cache(@Nullable Method method, @Nullable Method method2, @Nullable Method method3) {
            this.getModuleMethod = method;
            this.getDescriptorMethod = method2;
            this.nameMethod = method3;
        }
    }

    private ModuleNameRetriever() {
    }

    @Nullable
    public final String getModuleName(@NotNull BaseContinuationImpl baseContinuationImpl) {
        Intrinsics.checkNotNullParameter(baseContinuationImpl, "continuation");
        Cache cache = cache;
        if (cache == null) {
            cache = buildCache(baseContinuationImpl);
        }
        if (cache == notOnJava9) {
            return null;
        }
        Method method = cache.getModuleMethod;
        if (method != null) {
            baseContinuationImpl = method.invoke(baseContinuationImpl.getClass(), new Object[0]);
            if (baseContinuationImpl != null) {
                method = cache.getDescriptorMethod;
                if (method != null) {
                    baseContinuationImpl = method.invoke(baseContinuationImpl, new Object[0]);
                    if (baseContinuationImpl != null) {
                        Method method2 = cache.nameMethod;
                        baseContinuationImpl = method2 != null ? method2.invoke(baseContinuationImpl, new Object[0]) : null;
                        if (!(baseContinuationImpl instanceof String)) {
                            baseContinuationImpl = null;
                        }
                        return (String) baseContinuationImpl;
                    }
                }
            }
        }
        return null;
    }

    private final kotlin.coroutines.jvm.internal.ModuleNameRetriever.Cache buildCache(kotlin.coroutines.jvm.internal.BaseContinuationImpl r6) {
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
        r5 = this;
        r0 = java.lang.Class.class;	 Catch:{ Exception -> 0x003f }
        r1 = "getModule";	 Catch:{ Exception -> 0x003f }
        r2 = 0;	 Catch:{ Exception -> 0x003f }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x003f }
        r0 = r0.getDeclaredMethod(r1, r3);	 Catch:{ Exception -> 0x003f }
        r1 = r6.getClass();	 Catch:{ Exception -> 0x003f }
        r1 = r1.getClassLoader();	 Catch:{ Exception -> 0x003f }
        r3 = "java.lang.Module";	 Catch:{ Exception -> 0x003f }
        r1 = r1.loadClass(r3);	 Catch:{ Exception -> 0x003f }
        r3 = "getDescriptor";	 Catch:{ Exception -> 0x003f }
        r4 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x003f }
        r1 = r1.getDeclaredMethod(r3, r4);	 Catch:{ Exception -> 0x003f }
        r6 = r6.getClass();	 Catch:{ Exception -> 0x003f }
        r6 = r6.getClassLoader();	 Catch:{ Exception -> 0x003f }
        r3 = "java.lang.module.ModuleDescriptor";	 Catch:{ Exception -> 0x003f }
        r6 = r6.loadClass(r3);	 Catch:{ Exception -> 0x003f }
        r3 = "name";	 Catch:{ Exception -> 0x003f }
        r2 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x003f }
        r6 = r6.getDeclaredMethod(r3, r2);	 Catch:{ Exception -> 0x003f }
        r2 = new kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache;	 Catch:{ Exception -> 0x003f }
        r2.<init>(r0, r1, r6);	 Catch:{ Exception -> 0x003f }
        cache = r2;	 Catch:{ Exception -> 0x003f }
        return r2;
    L_0x003f:
        r6 = notOnJava9;
        cache = r6;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ModuleNameRetriever.buildCache(kotlin.coroutines.jvm.internal.BaseContinuationImpl):kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache");
    }
}
