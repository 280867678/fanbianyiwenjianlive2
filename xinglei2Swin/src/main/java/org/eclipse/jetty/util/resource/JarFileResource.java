package org.eclipse.jetty.util.resource;

import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.io.IOException;
import java.net.JarURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

class JarFileResource extends JarResource {
    private static final Logger LOG = Log.getLogger(JarFileResource.class);
    private boolean _directory;
    private JarEntry _entry;
    private boolean _exists;
    private File _file;
    private JarFile _jarFile;
    private String _jarUrl;
    private String[] _list;
    private String _path;

    public String encode(String str) {
        return str;
    }

    JarFileResource(URL url) {
        super(url);
    }

    JarFileResource(URL url, boolean z) {
        super(url, z);
    }

    public synchronized void release() {
        this._list = null;
        this._entry = null;
        this._file = null;
        if (!(getUseCaches() || this._jarFile == null)) {
            try {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Closing JarFile ");
                stringBuilder.append(this._jarFile.getName());
                logger.debug(stringBuilder.toString(), new Object[0]);
                this._jarFile.close();
            } catch (Throwable e) {
                LOG.ignore(e);
            }
        }
        this._jarFile = null;
        super.release();
    }

    protected boolean checkConnection() {
        try {
            super.checkConnection();
            return this._jarFile != null;
        } finally {
            if (this._jarConnection == null) {
                this._entry = null;
                this._file = null;
                this._jarFile = null;
                this._list = null;
            }
        }
    }

    protected synchronized void newConnection() throws IOException {
        super.newConnection();
        this._entry = null;
        this._file = null;
        this._jarFile = null;
        this._list = null;
        int indexOf = this._urlString.indexOf("!/") + 2;
        this._jarUrl = this._urlString.substring(0, indexOf);
        this._path = this._urlString.substring(indexOf);
        if (this._path.length() == 0) {
            this._path = null;
        }
        this._jarFile = this._jarConnection.getJarFile();
        this._file = new File(this._jarFile.getName());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean exists() {
        /*
        r8 = this;
        r0 = r8._exists;
        r1 = 1;
        if (r0 == 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r0 = r8._urlString;
        r2 = "!/";
        r0 = r0.endsWith(r2);
        r2 = 0;
        if (r0 == 0) goto L_0x002e;
    L_0x0011:
        r0 = r8._urlString;
        r1 = 4;
        r3 = r0.length();
        r3 = r3 + -2;
        r0 = r0.substring(r1, r3);
        r0 = org.eclipse.jetty.util.resource.Resource.newResource(r0);	 Catch:{ Exception -> 0x0027 }
        r0 = r0.exists();	 Catch:{ Exception -> 0x0027 }
        return r0;
    L_0x0027:
        r0 = move-exception;
        r1 = LOG;
        r1.ignore(r0);
        return r2;
    L_0x002e:
        r0 = r8.checkConnection();
        r3 = r8._jarUrl;
        if (r3 == 0) goto L_0x003d;
    L_0x0036:
        r3 = r8._path;
        if (r3 != 0) goto L_0x003d;
    L_0x003a:
        r8._directory = r0;
        return r1;
    L_0x003d:
        r3 = 0;
        if (r0 == 0) goto L_0x0043;
    L_0x0040:
        r3 = r8._jarFile;
        goto L_0x0062;
    L_0x0043:
        r0 = new java.net.URL;	 Catch:{ Exception -> 0x005c }
        r4 = r8._jarUrl;	 Catch:{ Exception -> 0x005c }
        r0.<init>(r4);	 Catch:{ Exception -> 0x005c }
        r0 = r0.openConnection();	 Catch:{ Exception -> 0x005c }
        r0 = (java.net.JarURLConnection) r0;	 Catch:{ Exception -> 0x005c }
        r4 = r8.getUseCaches();	 Catch:{ Exception -> 0x005c }
        r0.setUseCaches(r4);	 Catch:{ Exception -> 0x005c }
        r3 = r0.getJarFile();	 Catch:{ Exception -> 0x005c }
        goto L_0x0062;
    L_0x005c:
        r0 = move-exception;
        r4 = LOG;
        r4.ignore(r0);
    L_0x0062:
        if (r3 == 0) goto L_0x0101;
    L_0x0064:
        r0 = r8._entry;
        if (r0 != 0) goto L_0x0101;
    L_0x0068:
        r0 = r8._directory;
        if (r0 != 0) goto L_0x0101;
    L_0x006c:
        r0 = r3.entries();
    L_0x0070:
        r3 = r0.hasMoreElements();
        r4 = "/";
        if (r3 == 0) goto L_0x00d2;
    L_0x0078:
        r3 = r0.nextElement();
        r3 = (java.util.jar.JarEntry) r3;
        r5 = r3.getName();
        r6 = 92;
        r7 = 47;
        r5 = r5.replace(r6, r7);
        r6 = r8._path;
        r6 = r5.equals(r6);
        if (r6 == 0) goto L_0x009d;
    L_0x0092:
        r8._entry = r3;
        r0 = r8._path;
        r0 = r0.endsWith(r4);
        r8._directory = r0;
        goto L_0x00d2;
    L_0x009d:
        r3 = r8._path;
        r3 = r3.endsWith(r4);
        if (r3 == 0) goto L_0x00b0;
    L_0x00a5:
        r3 = r8._path;
        r3 = r5.startsWith(r3);
        if (r3 == 0) goto L_0x0070;
    L_0x00ad:
        r8._directory = r1;
        goto L_0x00d2;
    L_0x00b0:
        r3 = r8._path;
        r3 = r5.startsWith(r3);
        if (r3 == 0) goto L_0x0070;
    L_0x00b8:
        r3 = r5.length();
        r6 = r8._path;
        r6 = r6.length();
        if (r3 <= r6) goto L_0x0070;
    L_0x00c4:
        r3 = r8._path;
        r3 = r3.length();
        r3 = r5.charAt(r3);
        if (r3 != r7) goto L_0x0070;
    L_0x00d0:
        r8._directory = r1;
    L_0x00d2:
        r0 = r8._directory;
        if (r0 == 0) goto L_0x0101;
    L_0x00d6:
        r0 = r8._urlString;
        r0 = r0.endsWith(r4);
        if (r0 != 0) goto L_0x0101;
    L_0x00de:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r3 = r8._urlString;
        r0.append(r3);
        r0.append(r4);
        r0 = r0.toString();
        r8._urlString = r0;
        r0 = new java.net.URL;	 Catch:{ MalformedURLException -> 0x00fb }
        r3 = r8._urlString;	 Catch:{ MalformedURLException -> 0x00fb }
        r0.<init>(r3);	 Catch:{ MalformedURLException -> 0x00fb }
        r8._url = r0;	 Catch:{ MalformedURLException -> 0x00fb }
        goto L_0x0101;
    L_0x00fb:
        r0 = move-exception;
        r3 = LOG;
        r3.warn(r0);
    L_0x0101:
        r0 = r8._directory;
        if (r0 != 0) goto L_0x010b;
    L_0x0105:
        r0 = r8._entry;
        if (r0 == 0) goto L_0x010a;
    L_0x0109:
        goto L_0x010b;
    L_0x010a:
        r1 = 0;
    L_0x010b:
        r8._exists = r1;
        r0 = r8._exists;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.resource.JarFileResource.exists():boolean");
    }

    public boolean isDirectory() {
        if (!this._urlString.endsWith("/")) {
            if (!exists() || !this._directory) {
                return false;
            }
        }
        return true;
    }

    public long lastModified() {
        if (!checkConnection() || this._file == null) {
            return -1;
        }
        if (exists()) {
            JarEntry jarEntry = this._entry;
            if (jarEntry != null) {
                return jarEntry.getTime();
            }
        }
        return this._file.lastModified();
    }

    public synchronized String[] list() {
        if (isDirectory() && this._list == null) {
            List listEntries;
            try {
                listEntries = listEntries();
            } catch (Throwable e) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Retrying list:");
                stringBuilder.append(e);
                logger.warn(stringBuilder.toString(), new Object[0]);
                LOG.debug(e);
                release();
                listEntries = listEntries();
            }
            if (listEntries != null) {
                this._list = new String[listEntries.size()];
                listEntries.toArray(this._list);
            }
        }
        return this._list;
    }

    private List<String> listEntries() {
        checkConnection();
        List arrayList = new ArrayList(32);
        JarFile jarFile = this._jarFile;
        if (jarFile == null) {
            try {
                JarURLConnection jarURLConnection = (JarURLConnection) new URL(this._jarUrl).openConnection();
                jarURLConnection.setUseCaches(getUseCaches());
                jarFile = jarURLConnection.getJarFile();
            } catch (Throwable e) {
                e.printStackTrace();
                LOG.ignore(e);
            }
        }
        Enumeration entries = jarFile.entries();
        String str = this._urlString;
        str = str.substring(str.indexOf("!/") + 2);
        while (entries.hasMoreElements()) {
            String replace = ((JarEntry) entries.nextElement()).getName().replace(IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX);
            if (replace.startsWith(str)) {
                if (replace.length() != str.length()) {
                    Object substring = replace.substring(str.length());
                    int indexOf = substring.indexOf(47);
                    if (indexOf >= 0) {
                        if (indexOf != 0 || substring.length() != 1) {
                            if (indexOf == 0) {
                                substring = substring.substring(indexOf + 1, substring.length());
                            } else {
                                substring = substring.substring(0, indexOf + 1);
                            }
                            if (arrayList.contains(substring)) {
                            }
                        }
                    }
                    arrayList.add(substring);
                }
            }
        }
        return arrayList;
    }

    public long length() {
        if (isDirectory()) {
            return -1;
        }
        JarEntry jarEntry = this._entry;
        if (jarEntry != null) {
            return jarEntry.getSize();
        }
        return -1;
    }

    public static Resource getNonCachingResource(Resource resource) {
        if (resource instanceof JarFileResource) {
            return new JarFileResource(((JarFileResource) resource).getURL(), false);
        }
        return resource;
    }

    public boolean isContainedIn(Resource resource) throws MalformedURLException {
        String str = this._urlString;
        int indexOf = str.indexOf("!/");
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        if (str.startsWith("jar:")) {
            str = str.substring(4);
        }
        return new URL(str).sameFile(resource.getURL());
    }
}
