package org.eclipse.jetty.util.resource;

import java.io.File;
import java.io.FilePermission;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class URLResource extends Resource {
    private static final Logger LOG = Log.getLogger(URLResource.class);
    protected URLConnection _connection;
    protected InputStream _in;
    protected URL _url;
    protected String _urlString;
    transient boolean _useCaches;

    public boolean isContainedIn(Resource resource) throws MalformedURLException {
        return false;
    }

    public String[] list() {
        return null;
    }

    protected URLResource(URL url, URLConnection uRLConnection) {
        this._in = null;
        this._useCaches = Resource.__defaultUseCaches;
        this._url = url;
        this._urlString = this._url.toString();
        this._connection = uRLConnection;
    }

    protected URLResource(URL url, URLConnection uRLConnection, boolean z) {
        this(url, uRLConnection);
        this._useCaches = z;
    }

    protected synchronized boolean checkConnection() {
        if (this._connection == null) {
            try {
                this._connection = this._url.openConnection();
                this._connection.setUseCaches(this._useCaches);
            } catch (Throwable e) {
                LOG.ignore(e);
            }
        }
        return this._connection != null;
    }

    public synchronized void release() {
        if (this._in != null) {
            try {
                this._in.close();
            } catch (Throwable e) {
                LOG.ignore(e);
            }
            this._in = null;
        }
        if (this._connection != null) {
            this._connection = null;
        }
    }

    public boolean exists() {
        try {
            synchronized (this) {
                if (checkConnection() && this._in == null) {
                    this._in = this._connection.getInputStream();
                }
            }
        } catch (Throwable e) {
            LOG.ignore(e);
        }
        return this._in != null;
    }

    public boolean isDirectory() {
        return exists() && this._url.toString().endsWith("/");
    }

    public long lastModified() {
        return checkConnection() ? this._connection.getLastModified() : -1;
    }

    public long length() {
        return checkConnection() ? (long) this._connection.getContentLength() : -1;
    }

    public URL getURL() {
        return this._url;
    }

    public File getFile() throws IOException {
        if (checkConnection()) {
            Permission permission = this._connection.getPermission();
            if (permission instanceof FilePermission) {
                return new File(permission.getName());
            }
        }
        try {
            return new File(this._url.getFile());
        } catch (Throwable e) {
            LOG.ignore(e);
            return null;
        }
    }

    public String getName() {
        return this._url.toExternalForm();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.io.InputStream getInputStream() throws java.io.IOException {
        /*
        r2 = this;
        monitor-enter(r2);
        r0 = r2.checkConnection();	 Catch:{ all -> 0x002a }
        if (r0 == 0) goto L_0x0022;
    L_0x0007:
        r0 = 0;
        r1 = r2._in;	 Catch:{ all -> 0x001e }
        if (r1 == 0) goto L_0x0014;
    L_0x000c:
        r1 = r2._in;	 Catch:{ all -> 0x001e }
        r2._in = r0;	 Catch:{ all -> 0x001e }
        r2._connection = r0;	 Catch:{ all -> 0x002a }
        monitor-exit(r2);
        return r1;
    L_0x0014:
        r1 = r2._connection;	 Catch:{ all -> 0x001e }
        r1 = r1.getInputStream();	 Catch:{ all -> 0x001e }
        r2._connection = r0;	 Catch:{ all -> 0x002a }
        monitor-exit(r2);
        return r1;
    L_0x001e:
        r1 = move-exception;
        r2._connection = r0;	 Catch:{ all -> 0x002a }
        throw r1;	 Catch:{ all -> 0x002a }
    L_0x0022:
        r0 = new java.io.IOException;	 Catch:{ all -> 0x002a }
        r1 = "Invalid resource";
        r0.<init>(r1);	 Catch:{ all -> 0x002a }
        throw r0;	 Catch:{ all -> 0x002a }
    L_0x002a:
        r0 = move-exception;
        monitor-exit(r2);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.resource.URLResource.getInputStream():java.io.InputStream");
    }

    public OutputStream getOutputStream() throws IOException, SecurityException {
        throw new IOException("Output not supported");
    }

    public boolean delete() throws SecurityException {
        throw new SecurityException("Delete not supported");
    }

    public boolean renameTo(Resource resource) throws SecurityException {
        throw new SecurityException("RenameTo not supported");
    }

    public Resource addPath(String str) throws IOException, MalformedURLException {
        if (str == null) {
            return null;
        }
        return Resource.newResource(URIUtil.addPaths(this._url.toExternalForm(), URIUtil.canonicalPath(str)));
    }

    public String toString() {
        return this._urlString;
    }

    public int hashCode() {
        return this._urlString.hashCode();
    }

    public boolean equals(Object obj) {
        return (!(obj instanceof URLResource) || this._urlString.equals(((URLResource) obj)._urlString) == null) ? null : true;
    }

    public boolean getUseCaches() {
        return this._useCaches;
    }
}
