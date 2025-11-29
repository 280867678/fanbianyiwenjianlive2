package commons.validator.routines;

import java.lang.reflect.Method;

class DomainValidator$IDNHolder {
    private static final Method JAVA_NET_IDN_TO_ASCII = getMethod();

    private DomainValidator$IDNHolder() {
    }

    private static java.lang.reflect.Method getMethod() {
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
        r0 = "java.net.IDN";	 Catch:{ Exception -> 0x001b }
        r1 = commons.validator.routines.DomainValidator.class;	 Catch:{ Exception -> 0x001b }
        r1 = r1.getClassLoader();	 Catch:{ Exception -> 0x001b }
        r2 = 0;	 Catch:{ Exception -> 0x001b }
        r0 = java.lang.Class.forName(r0, r2, r1);	 Catch:{ Exception -> 0x001b }
        r1 = "toASCII";	 Catch:{ Exception -> 0x001b }
        r3 = 1;	 Catch:{ Exception -> 0x001b }
        r3 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x001b }
        r4 = java.lang.String.class;	 Catch:{ Exception -> 0x001b }
        r3[r2] = r4;	 Catch:{ Exception -> 0x001b }
        r0 = r0.getDeclaredMethod(r1, r3);	 Catch:{ Exception -> 0x001b }
        return r0;
    L_0x001b:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: commons.validator.routines.DomainValidator$IDNHolder.getMethod():java.lang.reflect.Method");
    }
}
