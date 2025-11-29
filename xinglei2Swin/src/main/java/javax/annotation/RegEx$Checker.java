package javax.annotation;

import javax.annotation.meta.TypeQualifierValidator;

public class RegEx$Checker implements TypeQualifierValidator<RegEx> {
    public javax.annotation.meta.When forConstantValue(javax.annotation.RegEx r1, java.lang.Object r2) {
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
        r0 = this;
        r1 = r2 instanceof java.lang.String;
        if (r1 != 0) goto L_0x0007;
    L_0x0004:
        r1 = javax.annotation.meta.When.NEVER;
        return r1;
    L_0x0007:
        r2 = (java.lang.String) r2;	 Catch:{ PatternSyntaxException -> 0x000f }
        java.util.regex.Pattern.compile(r2);	 Catch:{ PatternSyntaxException -> 0x000f }
        r1 = javax.annotation.meta.When.ALWAYS;
        return r1;
    L_0x000f:
        r1 = javax.annotation.meta.When.NEVER;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.annotation.RegEx$Checker.forConstantValue(javax.annotation.RegEx, java.lang.Object):javax.annotation.meta.When");
    }
}
