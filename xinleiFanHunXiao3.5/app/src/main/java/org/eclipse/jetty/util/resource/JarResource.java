package org.eclipse.jetty.util.resource;

import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.Manifest;
import org.eclipse.jetty.util.C9742IO;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes12.dex */
public class JarResource extends URLResource {
    private static final Logger LOG = Log.getLogger(JarResource.class);
    protected JarURLConnection _jarConnection;

    @Override // org.eclipse.jetty.util.resource.URLResource, org.eclipse.jetty.util.resource.Resource
    public File getFile() throws IOException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JarResource(URL url) {
        super(url, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JarResource(URL url, boolean z) {
        super(url, null, z);
    }

    @Override // org.eclipse.jetty.util.resource.URLResource, org.eclipse.jetty.util.resource.Resource
    public synchronized void release() {
        this._jarConnection = null;
        super.release();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.resource.URLResource
    public synchronized boolean checkConnection() {
        super.checkConnection();
        try {
            if (this._jarConnection != this._connection) {
                newConnection();
            }
        } catch (IOException e) {
            LOG.ignore(e);
            this._jarConnection = null;
        }
        return this._jarConnection != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void newConnection() throws IOException {
        this._jarConnection = (JarURLConnection) this._connection;
    }

    @Override // org.eclipse.jetty.util.resource.URLResource, org.eclipse.jetty.util.resource.Resource
    public boolean exists() {
        if (this._urlString.endsWith("!/")) {
            return checkConnection();
        }
        return super.exists();
    }

    @Override // org.eclipse.jetty.util.resource.URLResource, org.eclipse.jetty.util.resource.Resource
    public InputStream getInputStream() throws IOException {
        checkConnection();
        if (!this._urlString.endsWith("!/")) {
            return new FilterInputStream(super.getInputStream()) { // from class: org.eclipse.jetty.util.resource.JarResource.1
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    ((FilterInputStream) this).in = C9742IO.getClosedStream();
                }
            };
        }
        String str = this._urlString;
        return new URL(str.substring(4, str.length() - 2)).openStream();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
        if (r8.equals("") == false) goto L_0x00e8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e3, code lost:
        if (r8.startsWith(r0) == false) goto L_0x00e5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e5, code lost:
        r6 = false;
     */
    @Override // org.eclipse.jetty.util.resource.Resource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void copyTo(File file) throws IOException {
        Manifest manifest;
        boolean z;
        Throwable th;
        if (exists()) {
            if (LOG.isDebugEnabled()) {
                Logger logger = LOG;
                logger.debug("Extract " + this + " to " + file, new Object[0]);
            }
            String trim = getURL().toExternalForm().trim();
            int indexOf = trim.indexOf("!/");
            int i = indexOf >= 0 ? 4 : 0;
            if (indexOf >= 0) {
                URL url = new URL(trim.substring(i, indexOf));
                int i2 = indexOf + 2;
                FileOutputStream fileOutputStream = null;
                String substring = i2 < trim.length() ? trim.substring(i2) : null;
                boolean z2 = substring != null && substring.endsWith("/");
                if (LOG.isDebugEnabled()) {
                    Logger logger2 = LOG;
                    logger2.debug("Extracting entry = " + substring + " from jar " + url, new Object[0]);
                }
                JarInputStream jarInputStream = new JarInputStream(url.openConnection().getInputStream());
                while (true) {
                    JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
                    if (nextJarEntry == null) {
                        break;
                    }
                    String name = nextJarEntry.getName();
                    if (substring == null || !name.startsWith(substring)) {
                        if (substring != null) {
                        }
                        z = true;
                    } else {
                        if (!z2 && substring.length() + 1 == name.length() && name.endsWith("/")) {
                            z2 = true;
                        }
                        if (z2) {
                            name = name.substring(substring.length());
                        }
                        z = true;
                    }
                    if (!z) {
                        if (LOG.isDebugEnabled()) {
                            Logger logger3 = LOG;
                            logger3.debug("Skipping entry: " + name, new Object[0]);
                        }
                    } else if (URIUtil.canonicalPath(name.replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX)) != null) {
                        File file2 = new File(file, name);
                        if (!nextJarEntry.isDirectory()) {
                            File file3 = new File(file2.getParent());
                            if (!file3.exists()) {
                                file3.mkdirs();
                            }
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                                try {
                                    C9742IO.copy(jarInputStream, fileOutputStream2);
                                    C9742IO.close(fileOutputStream2);
                                    if (nextJarEntry.getTime() >= 0) {
                                        file2.setLastModified(nextJarEntry.getTime());
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    C9742IO.close(fileOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else if (!file2.exists()) {
                            file2.mkdirs();
                        }
                    } else if (LOG.isDebugEnabled()) {
                        Logger logger4 = LOG;
                        logger4.debug("Invalid entry: " + name, new Object[0]);
                    }
                }
                if ((substring == null || (substring != null && substring.equalsIgnoreCase("META-INF/MANIFEST.MF"))) && (manifest = jarInputStream.getManifest()) != null) {
                    File file4 = new File(file, "META-INF");
                    file4.mkdir();
                    FileOutputStream fileOutputStream3 = new FileOutputStream(new File(file4, "MANIFEST.MF"));
                    manifest.write(fileOutputStream3);
                    fileOutputStream3.close();
                }
                C9742IO.close(jarInputStream);
                return;
            }
            throw new IOException("Not a valid jar url: " + trim);
        }
    }

    public static Resource newJarResource(Resource resource) throws IOException {
        if (resource instanceof JarResource) {
            return resource;
        }
        return Resource.newResource("jar:" + resource + "!/");
    }
}
