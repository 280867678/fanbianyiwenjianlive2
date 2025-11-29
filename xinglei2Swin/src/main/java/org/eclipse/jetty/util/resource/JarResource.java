package org.eclipse.jetty.util.resource;

import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class JarResource extends URLResource {
    private static final Logger LOG = Log.getLogger(JarResource.class);
    protected JarURLConnection _jarConnection;

    public File getFile() throws IOException {
        return null;
    }

    JarResource(URL url) {
        super(url, null);
    }

    JarResource(URL url, boolean z) {
        super(url, null, z);
    }

    public synchronized void release() {
        this._jarConnection = null;
        super.release();
    }

    protected synchronized boolean checkConnection() {
        super.checkConnection();
        try {
            if (this._jarConnection != this._connection) {
                newConnection();
            }
        } catch (Throwable e) {
            LOG.ignore(e);
            this._jarConnection = null;
        }
        return this._jarConnection != null;
    }

    protected void newConnection() throws IOException {
        this._jarConnection = (JarURLConnection) this._connection;
    }

    public boolean exists() {
        if (this._urlString.endsWith("!/")) {
            return checkConnection();
        }
        return super.exists();
    }

    public InputStream getInputStream() throws IOException {
        checkConnection();
        if (!this._urlString.endsWith("!/")) {
            return new FilterInputStream(super.getInputStream()) {
                public void close() throws IOException {
                    this.in = IO.getClosedStream();
                }
            };
        }
        String str = this._urlString;
        return new URL(str.substring(4, str.length() - 2)).openStream();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void copyTo(java.io.File r15) throws java.io.IOException {
        /*
        r14 = this;
        r0 = r14.exists();
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = LOG;
        r0 = r0.isDebugEnabled();
        r1 = 0;
        if (r0 == 0) goto L_0x0030;
    L_0x0010:
        r0 = LOG;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Extract ";
        r2.append(r3);
        r2.append(r14);
        r3 = " to ";
        r2.append(r3);
        r2.append(r15);
        r2 = r2.toString();
        r3 = new java.lang.Object[r1];
        r0.debug(r2, r3);
    L_0x0030:
        r0 = r14.getURL();
        r0 = r0.toExternalForm();
        r0 = r0.trim();
        r2 = "!/";
        r2 = r0.indexOf(r2);
        if (r2 < 0) goto L_0x0046;
    L_0x0044:
        r3 = 4;
        goto L_0x0047;
    L_0x0046:
        r3 = 0;
    L_0x0047:
        if (r2 < 0) goto L_0x01bc;
    L_0x0049:
        r4 = new java.net.URL;
        r3 = r0.substring(r3, r2);
        r4.<init>(r3);
        r2 = r2 + 2;
        r3 = r0.length();
        r5 = 0;
        if (r2 >= r3) goto L_0x0060;
    L_0x005b:
        r0 = r0.substring(r2);
        goto L_0x0061;
    L_0x0060:
        r0 = r5;
    L_0x0061:
        r2 = "/";
        r3 = 1;
        if (r0 == 0) goto L_0x006e;
    L_0x0066:
        r6 = r0.endsWith(r2);
        if (r6 == 0) goto L_0x006e;
    L_0x006c:
        r6 = 1;
        goto L_0x006f;
    L_0x006e:
        r6 = 0;
    L_0x006f:
        r7 = LOG;
        r7 = r7.isDebugEnabled();
        if (r7 == 0) goto L_0x0097;
    L_0x0077:
        r7 = LOG;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = "Extracting entry = ";
        r8.append(r9);
        r8.append(r0);
        r9 = " from jar ";
        r8.append(r9);
        r8.append(r4);
        r8 = r8.toString();
        r9 = new java.lang.Object[r1];
        r7.debug(r8, r9);
    L_0x0097:
        r4 = r4.openConnection();
        r4 = r4.getInputStream();
        r7 = new java.util.jar.JarInputStream;
        r7.<init>(r4);
    L_0x00a4:
        r4 = r7.getNextJarEntry();
        if (r4 == 0) goto L_0x018a;
    L_0x00aa:
        r8 = r4.getName();
        if (r0 == 0) goto L_0x00dd;
    L_0x00b0:
        r9 = r8.startsWith(r0);
        if (r9 == 0) goto L_0x00dd;
    L_0x00b6:
        if (r6 != 0) goto L_0x00ca;
    L_0x00b8:
        r9 = r0.length();
        r9 = r9 + r3;
        r10 = r8.length();
        if (r9 != r10) goto L_0x00ca;
    L_0x00c3:
        r9 = r8.endsWith(r2);
        if (r9 == 0) goto L_0x00ca;
    L_0x00c9:
        r6 = 1;
    L_0x00ca:
        if (r6 == 0) goto L_0x00e8;
    L_0x00cc:
        r9 = r0.length();
        r8 = r8.substring(r9);
        r9 = "";
        r9 = r8.equals(r9);
        if (r9 != 0) goto L_0x00e5;
    L_0x00dc:
        goto L_0x00e8;
    L_0x00dd:
        if (r0 == 0) goto L_0x00e8;
    L_0x00df:
        r9 = r8.startsWith(r0);
        if (r9 != 0) goto L_0x00e8;
    L_0x00e5:
        r9 = r6;
        r6 = 0;
        goto L_0x00ea;
    L_0x00e8:
        r9 = r6;
        r6 = 1;
    L_0x00ea:
        if (r6 != 0) goto L_0x010d;
    L_0x00ec:
        r4 = LOG;
        r4 = r4.isDebugEnabled();
        if (r4 == 0) goto L_0x017f;
    L_0x00f4:
        r4 = LOG;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r10 = "Skipping entry: ";
        r6.append(r10);
        r6.append(r8);
        r6 = r6.toString();
        r8 = new java.lang.Object[r1];
        r4.debug(r6, r8);
        goto L_0x017f;
    L_0x010d:
        r6 = 92;
        r10 = 47;
        r6 = r8.replace(r6, r10);
        r6 = org.eclipse.jetty.util.URIUtil.canonicalPath(r6);
        if (r6 != 0) goto L_0x013c;
    L_0x011b:
        r4 = LOG;
        r4 = r4.isDebugEnabled();
        if (r4 == 0) goto L_0x017f;
    L_0x0123:
        r4 = LOG;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r10 = "Invalid entry: ";
        r6.append(r10);
        r6.append(r8);
        r6 = r6.toString();
        r8 = new java.lang.Object[r1];
        r4.debug(r6, r8);
        goto L_0x017f;
    L_0x013c:
        r6 = new java.io.File;
        r6.<init>(r15, r8);
        r8 = r4.isDirectory();
        if (r8 == 0) goto L_0x0151;
    L_0x0147:
        r4 = r6.exists();
        if (r4 != 0) goto L_0x017f;
    L_0x014d:
        r6.mkdirs();
        goto L_0x017f;
    L_0x0151:
        r8 = new java.io.File;
        r10 = r6.getParent();
        r8.<init>(r10);
        r10 = r8.exists();
        if (r10 != 0) goto L_0x0163;
    L_0x0160:
        r8.mkdirs();
    L_0x0163:
        r8 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0185 }
        r8.<init>(r6);	 Catch:{ all -> 0x0185 }
        org.eclipse.jetty.util.IO.copy(r7, r8);	 Catch:{ all -> 0x0182 }
        org.eclipse.jetty.util.IO.close(r8);
        r10 = r4.getTime();
        r12 = 0;
        r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1));
        if (r8 < 0) goto L_0x017f;
    L_0x0178:
        r10 = r4.getTime();
        r6.setLastModified(r10);
    L_0x017f:
        r6 = r9;
        goto L_0x00a4;
    L_0x0182:
        r15 = move-exception;
        r5 = r8;
        goto L_0x0186;
    L_0x0185:
        r15 = move-exception;
    L_0x0186:
        org.eclipse.jetty.util.IO.close(r5);
        throw r15;
    L_0x018a:
        if (r0 == 0) goto L_0x0196;
    L_0x018c:
        if (r0 == 0) goto L_0x01b8;
    L_0x018e:
        r1 = "META-INF/MANIFEST.MF";
        r0 = r0.equalsIgnoreCase(r1);
        if (r0 == 0) goto L_0x01b8;
    L_0x0196:
        r0 = r7.getManifest();
        if (r0 == 0) goto L_0x01b8;
    L_0x019c:
        r1 = new java.io.File;
        r2 = "META-INF";
        r1.<init>(r15, r2);
        r1.mkdir();
        r15 = new java.io.File;
        r2 = "MANIFEST.MF";
        r15.<init>(r1, r2);
        r1 = new java.io.FileOutputStream;
        r1.<init>(r15);
        r0.write(r1);
        r1.close();
    L_0x01b8:
        org.eclipse.jetty.util.IO.close(r7);
        return;
    L_0x01bc:
        r15 = new java.io.IOException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Not a valid jar url: ";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r15.<init>(r0);
        goto L_0x01d4;
    L_0x01d3:
        throw r15;
    L_0x01d4:
        goto L_0x01d3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.resource.JarResource.copyTo(java.io.File):void");
    }

    public static Resource newJarResource(Resource resource) throws IOException {
        if (resource instanceof JarResource) {
            return resource;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("jar:");
        stringBuilder.append(resource);
        stringBuilder.append("!/");
        return Resource.newResource(stringBuilder.toString());
    }
}
