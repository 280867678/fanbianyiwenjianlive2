package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

public final class ReflectJavaClassFinderKt {
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Class<?> tryLoadClass(@org.jetbrains.annotations.NotNull java.lang.ClassLoader r1, @org.jetbrains.annotations.NotNull java.lang.String r2) {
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
        r0 = "$this$tryLoadClass";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0);
        r0 = "fqName";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0);
        r0 = 0;
        r1 = java.lang.Class.forName(r2, r0, r1);	 Catch:{ ClassNotFoundException -> 0x0010 }
        goto L_0x0011;
    L_0x0010:
        r1 = 0;
    L_0x0011:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt.tryLoadClass(java.lang.ClassLoader, java.lang.String):java.lang.Class<?>");
    }
}
