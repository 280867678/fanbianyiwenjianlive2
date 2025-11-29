package org.jaxen;

import org.jaxen.saxpath.SAXPathException;

public class JaxenException extends SAXPathException {
    static double javaVersion = 1.4d;
    private static final long serialVersionUID = 7132891439526672639L;

    static {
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
        r0 = "java.version";	 Catch:{ RuntimeException -> 0x0016 }
        r0 = java.lang.System.getProperty(r0);	 Catch:{ RuntimeException -> 0x0016 }
        r1 = 0;	 Catch:{ RuntimeException -> 0x0016 }
        r2 = 3;	 Catch:{ RuntimeException -> 0x0016 }
        r0 = r0.substring(r1, r2);	 Catch:{ RuntimeException -> 0x0016 }
        r0 = java.lang.Double.valueOf(r0);	 Catch:{ RuntimeException -> 0x0016 }
        r0 = r0.doubleValue();	 Catch:{ RuntimeException -> 0x0016 }
        javaVersion = r0;	 Catch:{ RuntimeException -> 0x0016 }
    L_0x0016:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.JaxenException.<clinit>():void");
    }

    public JaxenException(String str) {
        super(str);
    }

    public JaxenException(Throwable th) {
        super(th);
    }

    public JaxenException(String str, Throwable th) {
        super(str, th);
    }
}
