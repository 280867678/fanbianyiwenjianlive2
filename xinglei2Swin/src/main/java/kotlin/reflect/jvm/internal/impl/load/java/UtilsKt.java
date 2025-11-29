package kotlin.reflect.jvm.internal.impl.load.java;

public final class UtilsKt {
    @org.jetbrains.annotations.Nullable
    public static final kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultValue lexicalCastFrom(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.KotlinType r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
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
        r0 = "$this$lexicalCastFrom";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0);
        r0 = "value";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0);
        r0 = r4.getConstructor();
        r0 = r0.getDeclarationDescriptor();
        r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
        r2 = 0;
        if (r1 == 0) goto L_0x0048;
    L_0x0017:
        r0 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor) r0;
        r1 = r0.getKind();
        r3 = kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.ENUM_CLASS;
        if (r1 != r3) goto L_0x0048;
    L_0x0021:
        r4 = r0.getUnsubstitutedInnerClassesScope();
        r5 = kotlin.reflect.jvm.internal.impl.name.Name.identifier(r5);
        r0 = "Name.identifier(value)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0);
        r0 = kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation.FROM_BACKEND;
        r4 = r4.getContributedClassifier(r5, r0);
        r5 = r4 instanceof kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
        if (r5 == 0) goto L_0x0047;
    L_0x0038:
        r4 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor) r4;
        r5 = r4.getKind();
        r0 = kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.ENUM_ENTRY;
        if (r5 != r0) goto L_0x0047;
    L_0x0042:
        r2 = new kotlin.reflect.jvm.internal.impl.load.java.EnumEntry;
        r2.<init>(r4);
    L_0x0047:
        return r2;
    L_0x0048:
        r4 = kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.makeNotNullable(r4);
        r0 = kotlin.reflect.jvm.internal.impl.utils.NumbersKt.extractRadix(r5);
        r1 = r0.component1();
        r0 = r0.component2();
        r3 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isBoolean(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r3 == 0) goto L_0x0067;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x005e:
        r4 = java.lang.Boolean.parseBoolean(r5);	 Catch:{ IllegalArgumentException -> 0x00bb }
        r5 = java.lang.Boolean.valueOf(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0067:
        r3 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isChar(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r3 == 0) goto L_0x0072;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x006d:
        r5 = kotlin.text.StringsKt___StringsKt.singleOrNull(r5);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0072:
        r3 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isByte(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r3 == 0) goto L_0x007d;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0078:
        r5 = kotlin.text.StringsKt__StringNumberConversionsKt.toByteOrNull(r1, r0);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x007d:
        r3 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isShort(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r3 == 0) goto L_0x0088;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0083:
        r5 = kotlin.text.StringsKt__StringNumberConversionsKt.toShortOrNull(r1, r0);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0088:
        r3 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isInt(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r3 == 0) goto L_0x0093;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x008e:
        r5 = kotlin.text.StringsKt__StringNumberConversionsKt.toIntOrNull(r1, r0);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0093:
        r3 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isLong(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r3 == 0) goto L_0x009e;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x0099:
        r5 = kotlin.text.StringsKt__StringNumberConversionsKt.toLongOrNull(r1, r0);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x009e:
        r0 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isFloat(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r0 == 0) goto L_0x00a9;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x00a4:
        r5 = kotlin.text.StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(r5);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x00a9:
        r0 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isDouble(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r0 == 0) goto L_0x00b4;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x00af:
        r5 = kotlin.text.StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(r5);	 Catch:{ IllegalArgumentException -> 0x00bb }
        goto L_0x00bc;	 Catch:{ IllegalArgumentException -> 0x00bb }
    L_0x00b4:
        r4 = kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isString(r4);	 Catch:{ IllegalArgumentException -> 0x00bb }
        if (r4 == 0) goto L_0x00bb;
    L_0x00ba:
        goto L_0x00bc;
    L_0x00bb:
        r5 = r2;
    L_0x00bc:
        if (r5 == 0) goto L_0x00c3;
    L_0x00be:
        r2 = new kotlin.reflect.jvm.internal.impl.load.java.Constant;
        r2.<init>(r5);
    L_0x00c3:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.UtilsKt.lexicalCastFrom(kotlin.reflect.jvm.internal.impl.types.KotlinType, java.lang.String):kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultValue");
    }
}
