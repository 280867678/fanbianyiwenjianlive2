package com.amazonaws.mobileconnectors.cognitoidentityprovider;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoAccessToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoIdToken;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens.CognitoRefreshToken;

public class CognitoUserSession {
    private static final int SECS_CONVERSION = 1000;
    private static final String TAG = "CognitoUserSession";
    private final CognitoAccessToken accessToken;
    private final CognitoIdToken idToken;
    private final CognitoRefreshToken refreshToken;

    public CognitoUserSession(CognitoIdToken cognitoIdToken, CognitoAccessToken cognitoAccessToken, CognitoRefreshToken cognitoRefreshToken) {
        this.idToken = cognitoIdToken;
        this.accessToken = cognitoAccessToken;
        this.refreshToken = cognitoRefreshToken;
    }

    public CognitoIdToken getIdToken() {
        return this.idToken;
    }

    public CognitoAccessToken getAccessToken() {
        return this.accessToken;
    }

    public CognitoRefreshToken getRefreshToken() {
        return this.refreshToken;
    }

    public boolean isValid() {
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
        r0 = new java.util.Date;
        r0.<init>();
        r1 = 0;
        r2 = r4.idToken;	 Catch:{ Exception -> 0x0034 }
        if (r2 != 0) goto L_0x0012;	 Catch:{ Exception -> 0x0034 }
    L_0x000a:
        r0 = TAG;	 Catch:{ Exception -> 0x0034 }
        r2 = "CognitoUserSession is not valid because idToken is null.";	 Catch:{ Exception -> 0x0034 }
        android.util.Log.w(r0, r2);	 Catch:{ Exception -> 0x0034 }
        return r1;	 Catch:{ Exception -> 0x0034 }
    L_0x0012:
        r2 = r4.accessToken;	 Catch:{ Exception -> 0x0034 }
        if (r2 != 0) goto L_0x001e;	 Catch:{ Exception -> 0x0034 }
    L_0x0016:
        r0 = TAG;	 Catch:{ Exception -> 0x0034 }
        r2 = "CognitoUserSession is not valid because accessToken is null.";	 Catch:{ Exception -> 0x0034 }
        android.util.Log.w(r0, r2);	 Catch:{ Exception -> 0x0034 }
        return r1;	 Catch:{ Exception -> 0x0034 }
    L_0x001e:
        r2 = r4.idToken;	 Catch:{ Exception -> 0x0034 }
        r2 = r2.getExpiration();	 Catch:{ Exception -> 0x0034 }
        r2 = r0.before(r2);	 Catch:{ Exception -> 0x0034 }
        r3 = r4.accessToken;	 Catch:{ Exception -> 0x0034 }
        r3 = r3.getExpiration();	 Catch:{ Exception -> 0x0034 }
        r0 = r0.before(r3);	 Catch:{ Exception -> 0x0034 }
        r0 = r0 & r2;
        return r0;
    L_0x0034:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession.isValid():boolean");
    }

    public boolean isValidForThreshold() {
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
        r8 = this;
        r0 = 0;
        r1 = r8.idToken;	 Catch:{ Exception -> 0x004c }
        if (r1 != 0) goto L_0x000d;	 Catch:{ Exception -> 0x004c }
    L_0x0005:
        r1 = TAG;	 Catch:{ Exception -> 0x004c }
        r2 = "CognitoUserSession is not valid because idToken is null.";	 Catch:{ Exception -> 0x004c }
        android.util.Log.w(r1, r2);	 Catch:{ Exception -> 0x004c }
        return r0;	 Catch:{ Exception -> 0x004c }
    L_0x000d:
        r1 = r8.accessToken;	 Catch:{ Exception -> 0x004c }
        if (r1 != 0) goto L_0x0019;	 Catch:{ Exception -> 0x004c }
    L_0x0011:
        r1 = TAG;	 Catch:{ Exception -> 0x004c }
        r2 = "CognitoUserSession is not valid because accessToken is null.";	 Catch:{ Exception -> 0x004c }
        android.util.Log.w(r1, r2);	 Catch:{ Exception -> 0x004c }
        return r0;	 Catch:{ Exception -> 0x004c }
    L_0x0019:
        r1 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x004c }
        r3 = com.amazonaws.SDKGlobalConfiguration.getGlobalTimeOffset();	 Catch:{ Exception -> 0x004c }
        r3 = r3 * 1000;	 Catch:{ Exception -> 0x004c }
        r3 = (long) r3;	 Catch:{ Exception -> 0x004c }
        r1 = r1 - r3;	 Catch:{ Exception -> 0x004c }
        r3 = r8.idToken;	 Catch:{ Exception -> 0x004c }
        r3 = r3.getExpiration();	 Catch:{ Exception -> 0x004c }
        r3 = r3.getTime();	 Catch:{ Exception -> 0x004c }
        r3 = r3 - r1;	 Catch:{ Exception -> 0x004c }
        r5 = r8.accessToken;	 Catch:{ Exception -> 0x004c }
        r5 = r5.getExpiration();	 Catch:{ Exception -> 0x004c }
        r5 = r5.getTime();	 Catch:{ Exception -> 0x004c }
        r5 = r5 - r1;	 Catch:{ Exception -> 0x004c }
        r1 = com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoIdentityProviderClientConfig.getRefreshThreshold();	 Catch:{ Exception -> 0x004c }
        r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));	 Catch:{ Exception -> 0x004c }
        if (r7 <= 0) goto L_0x004c;	 Catch:{ Exception -> 0x004c }
    L_0x0043:
        r1 = com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoIdentityProviderClientConfig.getRefreshThreshold();	 Catch:{ Exception -> 0x004c }
        r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1));
        if (r3 <= 0) goto L_0x004c;
    L_0x004b:
        r0 = 1;
    L_0x004c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession.isValidForThreshold():boolean");
    }

    public java.lang.String getUsername() {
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
        r2 = this;
        r0 = r2.accessToken;
        r1 = 0;
        if (r0 == 0) goto L_0x000a;
    L_0x0005:
        r0 = r0.getUsername();	 Catch:{ Exception -> 0x000a }
        return r0;
    L_0x000a:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession.getUsername():java.lang.String");
    }
}
