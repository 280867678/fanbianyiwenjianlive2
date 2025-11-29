package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002 \u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Field;", "V", "invoke"}, k = 3, mv = {1, 4, 0})
final class KPropertyImpl$_javaField$1 extends Lambda implements Function0<Field> {
    final /* synthetic */ KPropertyImpl this$0;

    KPropertyImpl$_javaField$1(KPropertyImpl kPropertyImpl) {
        this.this$0 = kPropertyImpl;
        super(0);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.reflect.Field invoke() {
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
        r10 = this;
        r0 = kotlin.reflect.jvm.internal.RuntimeTypeMapper.INSTANCE;
        r1 = r10.this$0;
        r1 = r1.getDescriptor();
        r0 = r0.mapPropertySignature(r1);
        r1 = r0 instanceof kotlin.reflect.jvm.internal.JvmPropertySignature.KotlinProperty;
        r2 = 0;
        if (r1 == 0) goto L_0x0073;
    L_0x0011:
        r0 = (kotlin.reflect.jvm.internal.JvmPropertySignature.KotlinProperty) r0;
        r1 = r0.getDescriptor();
        r3 = kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil.INSTANCE;
        r4 = r0.getProto();
        r5 = r0.getNameResolver();
        r6 = r0.getTypeTable();
        r7 = 0;
        r8 = 8;
        r9 = 0;
        r3 = kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil.getJvmFieldSignature$default(r3, r4, r5, r6, r7, r8, r9);
        if (r3 == 0) goto L_0x0087;
    L_0x002f:
        r4 = kotlin.reflect.jvm.internal.impl.load.java.JvmAbi.isPropertyWithBackingFieldInOuterClass(r1);
        if (r4 != 0) goto L_0x005a;
    L_0x0035:
        r0 = r0.getProto();
        r0 = kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil.isMovedFromInterfaceCompanion(r0);
        if (r0 == 0) goto L_0x0040;
    L_0x003f:
        goto L_0x005a;
    L_0x0040:
        r0 = r1.getContainingDeclaration();
        r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
        if (r1 == 0) goto L_0x004f;
    L_0x0048:
        r0 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor) r0;
        r0 = kotlin.reflect.jvm.internal.UtilKt.toJavaClass(r0);
        goto L_0x0068;
    L_0x004f:
        r0 = r10.this$0;
        r0 = r0.getContainer();
        r0 = r0.getJClass();
        goto L_0x0068;
    L_0x005a:
        r0 = r10.this$0;
        r0 = r0.getContainer();
        r0 = r0.getJClass();
        r0 = r0.getEnclosingClass();
    L_0x0068:
        if (r0 == 0) goto L_0x0087;
    L_0x006a:
        r1 = r3.getName();	 Catch:{ NoSuchFieldException -> 0x0087 }
        r2 = r0.getDeclaredField(r1);	 Catch:{ NoSuchFieldException -> 0x0087 }
        goto L_0x0087;
    L_0x0073:
        r1 = r0 instanceof kotlin.reflect.jvm.internal.JvmPropertySignature.JavaField;
        if (r1 == 0) goto L_0x007e;
    L_0x0077:
        r0 = (kotlin.reflect.jvm.internal.JvmPropertySignature.JavaField) r0;
        r2 = r0.getField();
        goto L_0x0087;
    L_0x007e:
        r1 = r0 instanceof kotlin.reflect.jvm.internal.JvmPropertySignature.JavaMethodProperty;
        if (r1 == 0) goto L_0x0083;
    L_0x0082:
        goto L_0x0087;
    L_0x0083:
        r0 = r0 instanceof kotlin.reflect.jvm.internal.JvmPropertySignature.MappedKotlinProperty;
        if (r0 == 0) goto L_0x0088;
    L_0x0087:
        return r2;
    L_0x0088:
        r0 = new kotlin.NoWhenBranchMatchedException;
        r0.<init>();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KPropertyImpl$_javaField$1.invoke():java.lang.reflect.Field");
    }
}
