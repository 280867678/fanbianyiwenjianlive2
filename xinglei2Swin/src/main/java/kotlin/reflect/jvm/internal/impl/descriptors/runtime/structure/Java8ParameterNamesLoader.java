package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class Java8ParameterNamesLoader {
    public static final Java8ParameterNamesLoader INSTANCE = new Java8ParameterNamesLoader();
    @Nullable
    private static Cache cache;

    public static final class Cache {
        @Nullable
        private final Method getName;
        @Nullable
        private final Method getParameters;

        public Cache(@Nullable Method method, @Nullable Method method2) {
            this.getParameters = method;
            this.getName = method2;
        }

        @Nullable
        public final Method getGetName() {
            return this.getName;
        }

        @Nullable
        public final Method getGetParameters() {
            return this.getParameters;
        }
    }

    private Java8ParameterNamesLoader() {
    }

    @org.jetbrains.annotations.NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.Java8ParameterNamesLoader.Cache buildCache(@org.jetbrains.annotations.NotNull java.lang.reflect.Member r5) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = "member";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r5 = r5.getClass();
        r0 = "getParameters";	 Catch:{ NoSuchMethodException -> 0x002a }
        r1 = 0;	 Catch:{ NoSuchMethodException -> 0x002a }
        r2 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x002a }
        r0 = r5.getMethod(r0, r2);	 Catch:{ NoSuchMethodException -> 0x002a }
        r5 = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt.getSafeClassLoader(r5);
        r2 = "java.lang.reflect.Parameter";
        r5 = r5.loadClass(r2);
        r2 = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.Java8ParameterNamesLoader$Cache;
        r1 = new java.lang.Class[r1];
        r3 = "getName";
        r5 = r5.getMethod(r3, r1);
        r2.<init>(r0, r5);
        return r2;
    L_0x002a:
        r5 = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.Java8ParameterNamesLoader$Cache;
        r0 = 0;
        r5.<init>(r0, r0);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.Java8ParameterNamesLoader.buildCache(java.lang.reflect.Member):kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.Java8ParameterNamesLoader$Cache");
    }

    @Nullable
    public final List<String> loadParameterNames(@NotNull Member member) {
        Intrinsics.checkNotNullParameter(member, "member");
        Cache cache = cache;
        if (cache == null) {
            cache = buildCache(member);
            cache = cache;
        }
        Method getParameters = cache.getGetParameters();
        if (getParameters != null) {
            Method getName = cache.getGetName();
            if (getName != null) {
                member = getParameters.invoke(member, new Object[0]);
                if (member != null) {
                    Object[] objArr = (Object[]) member;
                    Object arrayList = new ArrayList(objArr.length);
                    int length = objArr.length;
                    int i = 0;
                    while (i < length) {
                        Object invoke = getName.invoke(objArr[i], new Object[0]);
                        if (invoke != null) {
                            arrayList.add((String) invoke);
                            i++;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                    return arrayList;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
            }
        }
        return null;
    }
}
