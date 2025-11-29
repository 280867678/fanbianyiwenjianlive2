package org.eclipse.jetty.util.security;

import java.io.Serializable;
import java.security.MessageDigest;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public abstract class Credential implements Serializable {
    private static final Logger LOG = Log.getLogger(Credential.class);
    private static final long serialVersionUID = -7760551052768181572L;

    public static class Crypt extends Credential {
        public static final String __TYPE = "CRYPT:";
        private static final long serialVersionUID = -2027792997664744210L;
        private final String _cooked;

        public boolean check(java.lang.Object r1) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.eclipse.jetty.util.security.Credential.Crypt.check(java.lang.Object):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.addJump(MethodNode.java:370)
	at jadx.core.dex.nodes.MethodNode.initJumps(MethodNode.java:356)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:106)
	... 6 more
*/
            /*
            r0 = this;
            r0 = r4 instanceof char[];
            if (r0 == 0) goto L_0x000c;
        L_0x0004:
            r0 = new java.lang.String;
            r4 = (char[]) r4;
            r0.<init>(r4);
            r4 = r0;
            r0 = r4 instanceof java.lang.String;
            if (r0 != 0) goto L_0x0039;
            r0 = r4 instanceof org.eclipse.jetty.util.security.Password;
            if (r0 != 0) goto L_0x0039;
            r0 = org.eclipse.jetty.util.security.Credential.LOG;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Can't check ";
            r1.append(r2);
            r2 = r4.getClass();
            r1.append(r2);
            r2 = " against CRYPT";
            r1.append(r2);
            r1 = r1.toString();
            r2 = 0;
            r2 = new java.lang.Object[r2];
            r0.warn(r1, r2);
            r4 = r4.toString();
            r0 = r3._cooked;
            r4 = org.eclipse.jetty.util.security.UnixCrypt.crypt(r4, r0);
            r4 = r0.equals(r4);
            return r4;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.security.Credential.Crypt.check(java.lang.Object):boolean");
        }

        Crypt(String str) {
            if (str.startsWith(__TYPE)) {
                str = str.substring(6);
            }
            this._cooked = str;
        }

        public static String crypt(String str, String str2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(__TYPE);
            stringBuilder.append(UnixCrypt.crypt(str2, str));
            return stringBuilder.toString();
        }
    }

    public static class MD5 extends Credential {
        public static final String __TYPE = "MD5:";
        private static MessageDigest __md = null;
        public static final Object __md5Lock = new Object();
        private static final long serialVersionUID = 5533846540822684240L;
        private final byte[] _digest;

        public boolean check(java.lang.Object r1) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.eclipse.jetty.util.security.Credential.MD5.check(java.lang.Object):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.addJump(MethodNode.java:370)
	at jadx.core.dex.nodes.MethodNode.initJumps(MethodNode.java:356)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:106)
	... 6 more
*/
            /*
            r0 = this;
            r0 = 0;
            r1 = r6 instanceof char[];	 Catch:{ Exception -> 0x00b3 }
            if (r1 == 0) goto L_0x000d;	 Catch:{ Exception -> 0x00b3 }
        L_0x0005:
            r1 = new java.lang.String;	 Catch:{ Exception -> 0x00b3 }
            r6 = (char[]) r6;	 Catch:{ Exception -> 0x00b3 }
            r1.<init>(r6);	 Catch:{ Exception -> 0x00b3 }
            r6 = r1;	 Catch:{ Exception -> 0x00b3 }
            r1 = r6 instanceof org.eclipse.jetty.util.security.Password;	 Catch:{ Exception -> 0x00b3 }
            r2 = 1;	 Catch:{ Exception -> 0x00b3 }
            if (r1 != 0) goto L_0x006b;	 Catch:{ Exception -> 0x00b3 }
            r1 = r6 instanceof java.lang.String;	 Catch:{ Exception -> 0x00b3 }
            if (r1 == 0) goto L_0x0018;	 Catch:{ Exception -> 0x00b3 }
            goto L_0x006b;	 Catch:{ Exception -> 0x00b3 }
            r1 = r6 instanceof org.eclipse.jetty.util.security.Credential.MD5;	 Catch:{ Exception -> 0x00b3 }
            if (r1 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x00b3 }
            r6 = (org.eclipse.jetty.util.security.Credential.MD5) r6;	 Catch:{ Exception -> 0x00b3 }
            r1 = r5._digest;	 Catch:{ Exception -> 0x00b3 }
            r1 = r1.length;	 Catch:{ Exception -> 0x00b3 }
            r3 = r6._digest;	 Catch:{ Exception -> 0x00b3 }
            r3 = r3.length;	 Catch:{ Exception -> 0x00b3 }
            if (r1 == r3) goto L_0x0027;	 Catch:{ Exception -> 0x00b3 }
            return r0;	 Catch:{ Exception -> 0x00b3 }
            r1 = 0;	 Catch:{ Exception -> 0x00b3 }
            r3 = r5._digest;	 Catch:{ Exception -> 0x00b3 }
            r3 = r3.length;	 Catch:{ Exception -> 0x00b3 }
            if (r1 >= r3) goto L_0x003b;	 Catch:{ Exception -> 0x00b3 }
            r3 = r5._digest;	 Catch:{ Exception -> 0x00b3 }
            r3 = r3[r1];	 Catch:{ Exception -> 0x00b3 }
            r4 = r6._digest;	 Catch:{ Exception -> 0x00b3 }
            r4 = r4[r1];	 Catch:{ Exception -> 0x00b3 }
            if (r3 == r4) goto L_0x0038;	 Catch:{ Exception -> 0x00b3 }
            return r0;	 Catch:{ Exception -> 0x00b3 }
            r1 = r1 + 1;	 Catch:{ Exception -> 0x00b3 }
            goto L_0x0028;	 Catch:{ Exception -> 0x00b3 }
            return r2;	 Catch:{ Exception -> 0x00b3 }
            r1 = r6 instanceof org.eclipse.jetty.util.security.Credential;	 Catch:{ Exception -> 0x00b3 }
            if (r1 == 0) goto L_0x0047;	 Catch:{ Exception -> 0x00b3 }
            r6 = (org.eclipse.jetty.util.security.Credential) r6;	 Catch:{ Exception -> 0x00b3 }
            r6 = r6.check(r5);	 Catch:{ Exception -> 0x00b3 }
            return r6;	 Catch:{ Exception -> 0x00b3 }
            r1 = org.eclipse.jetty.util.security.Credential.LOG;	 Catch:{ Exception -> 0x00b3 }
            r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00b3 }
            r2.<init>();	 Catch:{ Exception -> 0x00b3 }
            r3 = "Can't check ";	 Catch:{ Exception -> 0x00b3 }
            r2.append(r3);	 Catch:{ Exception -> 0x00b3 }
            r6 = r6.getClass();	 Catch:{ Exception -> 0x00b3 }
            r2.append(r6);	 Catch:{ Exception -> 0x00b3 }
            r6 = " against MD5";	 Catch:{ Exception -> 0x00b3 }
            r2.append(r6);	 Catch:{ Exception -> 0x00b3 }
            r6 = r2.toString();	 Catch:{ Exception -> 0x00b3 }
            r2 = new java.lang.Object[r0];	 Catch:{ Exception -> 0x00b3 }
            r1.warn(r6, r2);	 Catch:{ Exception -> 0x00b3 }
            return r0;	 Catch:{ Exception -> 0x00b3 }
            r1 = __md5Lock;	 Catch:{ Exception -> 0x00b3 }
            monitor-enter(r1);	 Catch:{ Exception -> 0x00b3 }
            r3 = __md;	 Catch:{ all -> 0x00b0 }
            if (r3 != 0) goto L_0x007a;	 Catch:{ all -> 0x00b0 }
            r3 = "MD5";	 Catch:{ all -> 0x00b0 }
            r3 = java.security.MessageDigest.getInstance(r3);	 Catch:{ all -> 0x00b0 }
            __md = r3;	 Catch:{ all -> 0x00b0 }
            r3 = __md;	 Catch:{ all -> 0x00b0 }
            r3.reset();	 Catch:{ all -> 0x00b0 }
            r3 = __md;	 Catch:{ all -> 0x00b0 }
            r6 = r6.toString();	 Catch:{ all -> 0x00b0 }
            r4 = "ISO-8859-1";	 Catch:{ all -> 0x00b0 }
            r6 = r6.getBytes(r4);	 Catch:{ all -> 0x00b0 }
            r3.update(r6);	 Catch:{ all -> 0x00b0 }
            r6 = __md;	 Catch:{ all -> 0x00b0 }
            r6 = r6.digest();	 Catch:{ all -> 0x00b0 }
            monitor-exit(r1);	 Catch:{ all -> 0x00b0 }
            if (r6 == 0) goto L_0x00af;
            r1 = r6.length;	 Catch:{ Exception -> 0x00b3 }
            r3 = r5._digest;	 Catch:{ Exception -> 0x00b3 }
            r3 = r3.length;	 Catch:{ Exception -> 0x00b3 }
            if (r1 == r3) goto L_0x009e;	 Catch:{ Exception -> 0x00b3 }
            goto L_0x00af;	 Catch:{ Exception -> 0x00b3 }
            r1 = 0;	 Catch:{ Exception -> 0x00b3 }
            r3 = r6.length;	 Catch:{ Exception -> 0x00b3 }
            if (r1 >= r3) goto L_0x00ae;	 Catch:{ Exception -> 0x00b3 }
            r3 = r6[r1];	 Catch:{ Exception -> 0x00b3 }
            r4 = r5._digest;	 Catch:{ Exception -> 0x00b3 }
            r4 = r4[r1];	 Catch:{ Exception -> 0x00b3 }
            if (r3 == r4) goto L_0x00ab;
            return r0;
            r1 = r1 + 1;
            goto L_0x009f;
            return r2;
            return r0;
        L_0x00b0:
            r6 = move-exception;
            monitor-exit(r1);	 Catch:{ all -> 0x00b0 }
            throw r6;	 Catch:{ Exception -> 0x00b3 }
        L_0x00b3:
            r6 = move-exception;
            r1 = org.eclipse.jetty.util.security.Credential.LOG;
            r1.warn(r6);
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.security.Credential.MD5.check(java.lang.Object):boolean");
        }

        MD5(String str) {
            if (str.startsWith(__TYPE)) {
                str = str.substring(4);
            }
            this._digest = TypeUtil.parseBytes(str, 16);
        }

        public byte[] getDigest() {
            return this._digest;
        }

        public static String digest(String str) {
            try {
                synchronized (__md5Lock) {
                    if (__md == null) {
                        try {
                            __md = MessageDigest.getInstance("MD5");
                        } catch (String str2) {
                            Credential.LOG.warn(str2);
                            return null;
                        }
                    }
                    __md.reset();
                    __md.update(str2.getBytes("ISO-8859-1"));
                    str2 = __md.digest();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(__TYPE);
                stringBuilder.append(TypeUtil.toString(str2, 16));
                return stringBuilder.toString();
            } catch (String str22) {
                Credential.LOG.warn(str22);
                return null;
            }
        }
    }

    public abstract boolean check(Object obj);

    public static Credential getCredential(String str) {
        if (str.startsWith(Crypt.__TYPE)) {
            return new Crypt(str);
        }
        if (str.startsWith(MD5.__TYPE)) {
            return new MD5(str);
        }
        return new Password(str);
    }
}
