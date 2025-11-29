package org.eclipse.jetty.util.resource;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class FileResource extends URLResource {
    private static final Logger LOG = Log.getLogger(FileResource.class);
    private static boolean __checkAliases = true;
    private transient URL _alias = null;
    private transient boolean _aliasChecked = false;
    private File _file;

    public String encode(String str) {
        return str;
    }

    public static void setCheckAliases(boolean z) {
        __checkAliases = z;
    }

    public static boolean getCheckAliases() {
        return __checkAliases;
    }

    public FileResource(URL url) throws IOException, URISyntaxException {
        super(url, null);
        try {
            this._file = new File(new URI(url.toString()));
        } catch (URL url2) {
            throw url2;
        } catch (Throwable e) {
            LOG.ignore(e);
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("file:");
                stringBuilder.append(URIUtil.encodePath(url2.toString().substring(5)));
                URI uri = new URI(stringBuilder.toString());
                if (uri.getAuthority() == null) {
                    this._file = new File(uri);
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("//");
                    stringBuilder2.append(uri.getAuthority());
                    stringBuilder2.append(URIUtil.decodePath(url2.getFile()));
                    this._file = new File(stringBuilder2.toString());
                }
            } catch (Throwable e2) {
                LOG.ignore(e2);
                checkConnection();
                Permission permission = this._connection.getPermission();
                this._file = new File(permission == null ? url2.getFile() : permission.getName());
            }
        }
        String str = "/";
        if (this._file.isDirectory() != null) {
            if (this._urlString.endsWith(str) == null) {
                url2 = new StringBuilder();
                url2.append(this._urlString);
                url2.append(str);
                this._urlString = url2.toString();
            }
        } else if (this._urlString.endsWith(str) != null) {
            url2 = this._urlString;
            this._urlString = url2.substring(0, url2.length() - 1);
        }
    }

    FileResource(URL url, URLConnection uRLConnection, File file) {
        super(url, uRLConnection);
        this._file = file;
        if (this._file.isDirectory() != null) {
            uRLConnection = "/";
            if (this._urlString.endsWith(uRLConnection) == null) {
                url = new StringBuilder();
                url.append(this._urlString);
                url.append(uRLConnection);
                this._urlString = url.toString();
            }
        }
    }

    public Resource addPath(String str) throws IOException, MalformedURLException {
        str = URIUtil.canonicalPath(str);
        String str2 = "/";
        if (str2.equals(str)) {
            return this;
        }
        Resource resource;
        String str3;
        if (!isDirectory()) {
            resource = (FileResource) super.addPath(str);
            str3 = resource._urlString;
        } else if (str != null) {
            str3 = URIUtil.addPaths(this._urlString, URIUtil.encodePath(str.startsWith(str2) ? str.substring(1) : str));
            resource = (URLResource) Resource.newResource(str3);
        } else {
            throw new MalformedURLException();
        }
        String encodePath = URIUtil.encodePath(str);
        int length = resource.toString().length() - encodePath.length();
        int lastIndexOf = resource._urlString.lastIndexOf(encodePath, length);
        if (length != lastIndexOf && (!(length - 1 == lastIndexOf && str.endsWith(str2) == null && resource.isDirectory() != null) && (resource instanceof BadResource) == null)) {
            FileResource fileResource = (FileResource) resource;
            fileResource._alias = new URL(str3);
            fileResource._aliasChecked = true;
        }
        return resource;
    }

    public URL getAlias() {
        if (__checkAliases && !this._aliasChecked) {
            try {
                String absolutePath = this._file.getAbsolutePath();
                String canonicalPath = this._file.getCanonicalPath();
                if (!(absolutePath.length() == canonicalPath.length() && absolutePath.equals(canonicalPath))) {
                    this._alias = Resource.toURL(new File(canonicalPath));
                }
                this._aliasChecked = true;
                if (this._alias != null && LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ALIAS abs=");
                    stringBuilder.append(absolutePath);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                    Logger logger2 = LOG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("ALIAS can=");
                    stringBuilder2.append(canonicalPath);
                    logger2.debug(stringBuilder2.toString(), new Object[0]);
                }
            } catch (Throwable e) {
                LOG.warn(Log.EXCEPTION, e);
                return getURL();
            }
        }
        return this._alias;
    }

    public boolean exists() {
        return this._file.exists();
    }

    public long lastModified() {
        return this._file.lastModified();
    }

    public boolean isDirectory() {
        return this._file.isDirectory();
    }

    public long length() {
        return this._file.length();
    }

    public String getName() {
        return this._file.getAbsolutePath();
    }

    public File getFile() {
        return this._file;
    }

    public InputStream getInputStream() throws IOException {
        return new FileInputStream(this._file);
    }

    public OutputStream getOutputStream() throws IOException, SecurityException {
        return new FileOutputStream(this._file);
    }

    public boolean delete() throws SecurityException {
        return this._file.delete();
    }

    public boolean renameTo(Resource resource) throws SecurityException {
        return resource instanceof FileResource ? this._file.renameTo(((FileResource) resource)._file) : null;
    }

    public String[] list() {
        String[] list = this._file.list();
        if (list == null) {
            return null;
        }
        int length = list.length;
        while (true) {
            int i = length - 1;
            if (length <= 0) {
                return list;
            }
            if (new File(this._file, list[i]).isDirectory()) {
                String str = "/";
                if (!list[i].endsWith(str)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(list[i]);
                    stringBuilder.append(str);
                    list[i] = stringBuilder.toString();
                }
            }
            length = i;
        }
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (obj instanceof FileResource) {
                File file = ((FileResource) obj)._file;
                File file2 = this._file;
                if (file != file2) {
                    if (file2 == null || file2.equals(file) == null) {
                        z = false;
                    }
                }
                return z;
            }
        }
        return false;
    }

    public int hashCode() {
        File file = this._file;
        return file == null ? super.hashCode() : file.hashCode();
    }

    public void copyTo(File file) throws IOException {
        if (isDirectory()) {
            IO.copyDir(getFile(), file);
        } else if (file.exists()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(file);
            stringBuilder.append(" exists");
            throw new IllegalArgumentException(stringBuilder.toString());
        } else {
            IO.copy(getFile(), file);
        }
    }
}
