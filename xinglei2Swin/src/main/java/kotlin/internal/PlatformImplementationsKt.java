package kotlin.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0001\u001a\"\u0010\b\u001a\u0002H\t\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\b¢\u0006\u0002\u0010\f\u001a\b\u0010\r\u001a\u00020\u0005H\u0002\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"IMPLEMENTATIONS", "Lkotlin/internal/PlatformImplementations;", "apiVersionIsAtLeast", "", "major", "", "minor", "patch", "castToBaseType", "T", "", "instance", "(Ljava/lang/Object;)Ljava/lang/Object;", "getJavaVersion", "kotlin-stdlib"}, k = 2, mv = {1, 4, 0})
public final class PlatformImplementationsKt {
    @NotNull
    @JvmField
    public static final PlatformImplementations IMPLEMENTATIONS = null;

    static {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: kotlin.internal.PlatformImplementationsKt.<clinit>():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = kotlin.internal.PlatformImplementations.class;
        r1 = getJavaVersion();
        r2 = "ClassCastException(\"Inst…baseTypeCL\").initCause(e)";
        r3 = ", base type classloader: ";
        r4 = "Instance classloader: ";
        r5 = "null cannot be cast to non-null type kotlin.internal.PlatformImplementations";
        r6 = "Class.forName(\"kotlin.in…entations\").newInstance()";
        r7 = 65544; // 0x10008 float:9.1847E-41 double:3.2383E-319;
        if (r1 < r7) goto L_0x00a8;
        r7 = "kotlin.internal.jdk8.JDK8PlatformImplementations";
        r7 = java.lang.Class.forName(r7);
        r7 = r7.newInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6);
        if (r7 == 0) goto L_0x002a;
        r7 = (kotlin.internal.PlatformImplementations) r7;
        goto L_0x0145;
    L_0x0028:
        r8 = move-exception;
        goto L_0x0030;
        r8 = new java.lang.NullPointerException;
        r8.<init>(r5);
        throw r8;
        r7 = r7.getClass();
        r7 = r7.getClassLoader();
        r9 = r0.getClassLoader();
        r10 = new java.lang.ClassCastException;
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r4);
        r11.append(r7);
        r11.append(r3);
        r11.append(r9);
        r7 = r11.toString();
        r10.<init>(r7);
        r7 = r10.initCause(r8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2);
        throw r7;
    L_0x005e:
        r7 = "kotlin.internal.JRE8PlatformImplementations";
        r7 = java.lang.Class.forName(r7);
        r7 = r7.newInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6);
        if (r7 == 0) goto L_0x0073;
        r7 = (kotlin.internal.PlatformImplementations) r7;
        goto L_0x0145;
        r8 = move-exception;
        goto L_0x0079;
        r8 = new java.lang.NullPointerException;
        r8.<init>(r5);
        throw r8;
        r7 = r7.getClass();
        r7 = r7.getClassLoader();
        r9 = r0.getClassLoader();
        r10 = new java.lang.ClassCastException;
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r4);
        r11.append(r7);
        r11.append(r3);
        r11.append(r9);
        r7 = r11.toString();
        r10.<init>(r7);
        r7 = r10.initCause(r8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2);
        throw r7;
        r7 = 65543; // 0x10007 float:9.1845E-41 double:3.23825E-319;
        if (r1 < r7) goto L_0x0140;
        r1 = "kotlin.internal.jdk7.JDK7PlatformImplementations";
        r1 = java.lang.Class.forName(r1);
        r1 = r1.newInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6);
        if (r1 == 0) goto L_0x00c3;
        r7 = r1;
        r7 = (kotlin.internal.PlatformImplementations) r7;
        goto L_0x0145;
        r7 = move-exception;
        goto L_0x00c9;
        r7 = new java.lang.NullPointerException;
        r7.<init>(r5);
        throw r7;
        r1 = r1.getClass();
        r1 = r1.getClassLoader();
        r8 = r0.getClassLoader();
        r9 = new java.lang.ClassCastException;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r4);
        r10.append(r1);
        r10.append(r3);
        r10.append(r8);
        r1 = r10.toString();
        r9.<init>(r1);
        r1 = r9.initCause(r7);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2);
        throw r1;
        r1 = "kotlin.internal.JRE7PlatformImplementations";
        r1 = java.lang.Class.forName(r1);
        r1 = r1.newInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6);
        if (r1 == 0) goto L_0x010c;
        r7 = r1;
        r7 = (kotlin.internal.PlatformImplementations) r7;
        goto L_0x0145;
        r5 = move-exception;
        goto L_0x0112;
        r6 = new java.lang.NullPointerException;
        r6.<init>(r5);
        throw r6;
        r1 = r1.getClass();
        r1 = r1.getClassLoader();
        r0 = r0.getClassLoader();
        r6 = new java.lang.ClassCastException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r7.append(r4);
        r7.append(r1);
        r7.append(r3);
        r7.append(r0);
        r0 = r7.toString();
        r6.<init>(r0);
        r0 = r6.initCause(r5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2);
        throw r0;
        r7 = new kotlin.internal.PlatformImplementations;
        r7.<init>();
        IMPLEMENTATIONS = r7;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.PlatformImplementationsKt.<clinit>():void");
    }

    @InlineOnly
    private static final /* synthetic */ <T> T castToBaseType(Object obj) {
        String str = ExifInterface.GPS_DIRECTION_TRUE;
        try {
            Intrinsics.reifiedOperationMarker(1, str);
            return obj;
        } catch (Throwable e) {
            obj = obj.getClass().getClassLoader();
            Intrinsics.reifiedOperationMarker(4, str);
            ClassLoader classLoader = Object.class.getClassLoader();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Instance classloader: ");
            stringBuilder.append(obj);
            stringBuilder.append(", base type classloader: ");
            stringBuilder.append(classLoader);
            obj = new ClassCastException(stringBuilder.toString()).initCause(e);
            Intrinsics.checkNotNullExpressionValue(obj, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
            throw obj;
        }
    }

    private static final int getJavaVersion() {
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
        r0 = "java.specification.version";
        r0 = java.lang.System.getProperty(r0);
        r7 = 65542; // 0x10006 float:9.1844E-41 double:3.2382E-319;
        if (r0 == 0) goto L_0x0064;
    L_0x000b:
        r2 = 46;
        r3 = 0;
        r4 = 0;
        r5 = 6;
        r6 = 0;
        r1 = r0;
        r8 = kotlin.text.StringsKt__StringsKt.indexOf$default(r1, r2, r3, r4, r5, r6);
        r9 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r8 >= 0) goto L_0x0021;
    L_0x001a:
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ NumberFormatException -> 0x0020 }
        r7 = r0 * r9;
    L_0x0020:
        return r7;
    L_0x0021:
        r2 = 46;
        r10 = r8 + 1;
        r4 = 0;
        r5 = 4;
        r6 = 0;
        r1 = r0;
        r3 = r10;
        r1 = kotlin.text.StringsKt__StringsKt.indexOf$default(r1, r2, r3, r4, r5, r6);
        if (r1 >= 0) goto L_0x0034;
    L_0x0030:
        r1 = r0.length();
    L_0x0034:
        r2 = 0;
        r3 = "null cannot be cast to non-null type java.lang.String";
        if (r0 == 0) goto L_0x005e;
    L_0x0039:
        r2 = r0.substring(r2, r8);
        r4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4);
        if (r0 == 0) goto L_0x0058;
    L_0x0044:
        r0 = r0.substring(r10, r1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4);
        r1 = java.lang.Integer.parseInt(r2);	 Catch:{ NumberFormatException -> 0x0057 }
        r1 = r1 * r9;	 Catch:{ NumberFormatException -> 0x0057 }
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ NumberFormatException -> 0x0057 }
        r7 = r1 + r0;
    L_0x0057:
        return r7;
    L_0x0058:
        r0 = new java.lang.NullPointerException;
        r0.<init>(r3);
        throw r0;
    L_0x005e:
        r0 = new java.lang.NullPointerException;
        r0.<init>(r3);
        throw r0;
    L_0x0064:
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.PlatformImplementationsKt.getJavaVersion():int");
    }

    @SinceKotlin(version = "1.2")
    @PublishedApi
    public static final boolean apiVersionIsAtLeast(int i, int i2, int i3) {
        return KotlinVersion.CURRENT.isAtLeast(i, i2, i3);
    }
}
