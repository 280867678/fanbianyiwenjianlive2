package org.eclipse.jetty.util.security;

import java.io.InputStream;
import java.security.KeyStore;
import org.eclipse.jetty.util.resource.Resource;

public class CertificateUtils {
    public static java.util.Collection<? extends java.security.cert.CRL> loadCRL(java.lang.String r1) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.util.NoSuchElementException
	at java.util.HashMap$HashIterator.nextNode(HashMap.java:1444)
	at java.util.HashMap$KeyIterator.next(HashMap.java:1466)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.applyRemove(BlockFinallyExtract.java:537)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.extractFinally(BlockFinallyExtract.java:176)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.processExceptionHandler(BlockFinallyExtract.java:81)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.visit(BlockFinallyExtract.java:52)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r1 == 0) goto L_0x0022;
    L_0x0003:
        r1 = org.eclipse.jetty.util.resource.Resource.newResource(r1);	 Catch:{ all -> 0x001b }
        r0 = r1.getInputStream();	 Catch:{ all -> 0x001b }
        r1 = "X.509";	 Catch:{ all -> 0x001b }
        r1 = java.security.cert.CertificateFactory.getInstance(r1);	 Catch:{ all -> 0x001b }
        r1 = r1.generateCRLs(r0);	 Catch:{ all -> 0x001b }
        if (r0 == 0) goto L_0x0023;
    L_0x0017:
        r0.close();
        goto L_0x0023;
    L_0x001b:
        r1 = move-exception;
        if (r0 == 0) goto L_0x0021;
    L_0x001e:
        r0.close();
    L_0x0021:
        throw r1;
    L_0x0022:
        r1 = r0;
    L_0x0023:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.security.CertificateUtils.loadCRL(java.lang.String):java.util.Collection<? extends java.security.cert.CRL>");
    }

    public static KeyStore getKeyStore(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        char[] cArr = null;
        if (inputStream == null) {
            if (str == null) {
                return null;
            }
        }
        if (inputStream == null) {
            try {
                inputStream = Resource.newResource(str).getInputStream();
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        }
        if (str3 != null) {
            str = KeyStore.getInstance(str2, str3);
        } else {
            str = KeyStore.getInstance(str2);
        }
        if (str4 != null) {
            cArr = str4.toCharArray();
        }
        str.load(inputStream, cArr);
        if (inputStream == null) {
            return str;
        }
        inputStream.close();
        return str;
    }
}
