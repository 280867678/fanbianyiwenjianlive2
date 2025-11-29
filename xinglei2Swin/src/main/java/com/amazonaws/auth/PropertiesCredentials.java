package com.amazonaws.auth;

public class PropertiesCredentials implements AWSCredentials {
    private final String accessKey;
    private final String secretAccessKey;

    public PropertiesCredentials(java.io.InputStream r1) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.amazonaws.auth.PropertiesCredentials.<init>(java.io.InputStream):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r3.<init>();
        r0 = new java.util.Properties;
        r0.<init>();
        r0.load(r4);
        r4.close();
        goto L_0x0010;
        r4 = "accessKey";
        r1 = r0.getProperty(r4);
        if (r1 == 0) goto L_0x002d;
        r1 = "secretKey";
        r2 = r0.getProperty(r1);
        if (r2 == 0) goto L_0x002d;
        r4 = r0.getProperty(r4);
        r3.accessKey = r4;
        r4 = r0.getProperty(r1);
        r3.secretAccessKey = r4;
        return;
        r4 = new java.lang.IllegalArgumentException;
        r0 = "The specified properties data doesn't contain the expected properties 'accessKey' and 'secretKey'.";
        r4.<init>(r0);
        throw r4;
    L_0x0035:
        r0 = move-exception;
        r4.close();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.auth.PropertiesCredentials.<init>(java.io.InputStream):void");
    }

    public PropertiesCredentials(java.io.File r6) throws java.io.IOException {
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
        r5 = this;
        r0 = "secretKey";
        r1 = "accessKey";
        r5.<init>();
        r2 = r6.exists();
        if (r2 == 0) goto L_0x005b;
    L_0x000d:
        r2 = new java.io.FileInputStream;
        r2.<init>(r6);
        r3 = new java.util.Properties;	 Catch:{ all -> 0x0056 }
        r3.<init>();	 Catch:{ all -> 0x0056 }
        r3.load(r2);	 Catch:{ all -> 0x0056 }
        r4 = r3.getProperty(r1);	 Catch:{ all -> 0x0056 }
        if (r4 == 0) goto L_0x0036;	 Catch:{ all -> 0x0056 }
    L_0x0020:
        r4 = r3.getProperty(r0);	 Catch:{ all -> 0x0056 }
        if (r4 == 0) goto L_0x0036;	 Catch:{ all -> 0x0056 }
    L_0x0026:
        r6 = r3.getProperty(r1);	 Catch:{ all -> 0x0056 }
        r5.accessKey = r6;	 Catch:{ all -> 0x0056 }
        r6 = r3.getProperty(r0);	 Catch:{ all -> 0x0056 }
        r5.secretAccessKey = r6;	 Catch:{ all -> 0x0056 }
        r2.close();	 Catch:{ IOException -> 0x0035 }
    L_0x0035:
        return;
    L_0x0036:
        r0 = new java.lang.IllegalArgumentException;	 Catch:{ all -> 0x0056 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0056 }
        r1.<init>();	 Catch:{ all -> 0x0056 }
        r3 = "The specified file (";	 Catch:{ all -> 0x0056 }
        r1.append(r3);	 Catch:{ all -> 0x0056 }
        r6 = r6.getAbsolutePath();	 Catch:{ all -> 0x0056 }
        r1.append(r6);	 Catch:{ all -> 0x0056 }
        r6 = ") doesn't contain the expected properties 'accessKey' and 'secretKey'.";	 Catch:{ all -> 0x0056 }
        r1.append(r6);	 Catch:{ all -> 0x0056 }
        r6 = r1.toString();	 Catch:{ all -> 0x0056 }
        r0.<init>(r6);	 Catch:{ all -> 0x0056 }
        throw r0;	 Catch:{ all -> 0x0056 }
    L_0x0056:
        r6 = move-exception;
        r2.close();	 Catch:{ IOException -> 0x005a }
    L_0x005a:
        throw r6;
    L_0x005b:
        r0 = new java.io.FileNotFoundException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "File doesn't exist:  ";
        r1.append(r2);
        r6 = r6.getAbsolutePath();
        r1.append(r6);
        r6 = r1.toString();
        r0.<init>(r6);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.auth.PropertiesCredentials.<init>(java.io.File):void");
    }

    public String getAWSAccessKeyId() {
        return this.accessKey;
    }

    public String getAWSSecretKey() {
        return this.secretAccessKey;
    }
}
