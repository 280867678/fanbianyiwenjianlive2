package org.eclipse.jetty.util.resource;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.text.Typography;
import org.eclipse.jetty.util.B64Code;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public abstract class Resource implements ResourceFactory {
    private static final Logger LOG = Log.getLogger(Resource.class);
    public static boolean __defaultUseCaches = true;
    volatile Object _associate;

    public abstract Resource addPath(String str) throws IOException, MalformedURLException;

    public abstract boolean delete() throws SecurityException;

    public abstract boolean exists();

    public URL getAlias() {
        return null;
    }

    public abstract File getFile() throws IOException;

    public abstract InputStream getInputStream() throws IOException;

    public abstract String getName();

    public abstract OutputStream getOutputStream() throws IOException, SecurityException;

    public abstract URL getURL();

    public abstract boolean isContainedIn(Resource resource) throws MalformedURLException;

    public abstract boolean isDirectory();

    public abstract long lastModified();

    public abstract long length();

    public abstract String[] list();

    public abstract void release();

    public abstract boolean renameTo(Resource resource) throws SecurityException;

    public static void setDefaultUseCaches(boolean z) {
        __defaultUseCaches = z;
    }

    public static boolean getDefaultUseCaches() {
        return __defaultUseCaches;
    }

    public static Resource newResource(URI uri) throws IOException {
        return newResource(uri.toURL());
    }

    public static Resource newResource(URL url) throws IOException {
        return newResource(url, __defaultUseCaches);
    }

    static Resource newResource(URL url, boolean z) {
        if (url == null) {
            return null;
        }
        String toExternalForm = url.toExternalForm();
        if (toExternalForm.startsWith("file:")) {
            try {
                return new FileResource(url);
            } catch (Throwable e) {
                LOG.debug(Log.EXCEPTION, e);
                return new BadResource(url, e.toString());
            }
        } else if (toExternalForm.startsWith("jar:file:")) {
            return new JarFileResource(url, z);
        } else {
            if (toExternalForm.startsWith("jar:")) {
                return new JarResource(url, z);
            }
            return new URLResource(url, null, z);
        }
    }

    public static Resource newResource(String str) throws MalformedURLException, IOException {
        return newResource(str, __defaultUseCaches);
    }

    public static Resource newResource(String str, boolean z) throws MalformedURLException, IOException {
        try {
            return newResource(new URL(str));
        } catch (MalformedURLException e) {
            if (str.startsWith("ftp:") || str.startsWith("file:") || str.startsWith("jar:")) {
                z = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Bad Resource: ");
                stringBuilder.append(str);
                z.warn(stringBuilder.toString(), new Object[0]);
                throw e;
            }
            try {
                if (str.startsWith("./")) {
                    str = str.substring(2);
                }
                str = new File(str).getCanonicalFile();
                URL toURL = toURL(str);
                URLConnection openConnection = toURL.openConnection();
                openConnection.setUseCaches(z);
                return new FileResource(toURL, openConnection, str);
            } catch (Throwable e2) {
                LOG.debug(Log.EXCEPTION, e2);
                throw e;
            }
        }
    }

    public static Resource newResource(File file) throws MalformedURLException, IOException {
        file = file.getCanonicalFile();
        URL toURL = toURL(file);
        return new FileResource(toURL, toURL.openConnection(), file);
    }

    public static org.eclipse.jetty.util.resource.Resource newSystemResource(java.lang.String r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Thread.currentThread();
        r0 = r0.getContextClassLoader();
        r1 = 1;
        r2 = "/";
        r3 = 0;
        if (r0 == 0) goto L_0x0025;
    L_0x000e:
        r4 = r0.getResource(r6);	 Catch:{ IllegalArgumentException -> 0x0025 }
        if (r4 != 0) goto L_0x0023;	 Catch:{ IllegalArgumentException -> 0x0025 }
    L_0x0014:
        r5 = r6.startsWith(r2);	 Catch:{ IllegalArgumentException -> 0x0025 }
        if (r5 == 0) goto L_0x0023;	 Catch:{ IllegalArgumentException -> 0x0025 }
    L_0x001a:
        r4 = r6.substring(r1);	 Catch:{ IllegalArgumentException -> 0x0025 }
        r0 = r0.getResource(r4);	 Catch:{ IllegalArgumentException -> 0x0025 }
        goto L_0x0026;
    L_0x0023:
        r0 = r4;
        goto L_0x0026;
    L_0x0025:
        r0 = r3;
    L_0x0026:
        if (r0 != 0) goto L_0x0044;
    L_0x0028:
        r4 = org.eclipse.jetty.util.resource.Resource.class;
        r4 = r4.getClassLoader();
        if (r4 == 0) goto L_0x0044;
    L_0x0030:
        r0 = r4.getResource(r6);
        if (r0 != 0) goto L_0x0044;
    L_0x0036:
        r5 = r6.startsWith(r2);
        if (r5 == 0) goto L_0x0044;
    L_0x003c:
        r0 = r6.substring(r1);
        r0 = r4.getResource(r0);
    L_0x0044:
        if (r0 != 0) goto L_0x005a;
    L_0x0046:
        r0 = java.lang.ClassLoader.getSystemResource(r6);
        if (r0 != 0) goto L_0x005a;
    L_0x004c:
        r2 = r6.startsWith(r2);
        if (r2 == 0) goto L_0x005a;
    L_0x0052:
        r6 = r6.substring(r1);
        r0 = java.lang.ClassLoader.getSystemResource(r6);
    L_0x005a:
        if (r0 != 0) goto L_0x005d;
    L_0x005c:
        return r3;
    L_0x005d:
        r6 = newResource(r0);
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.resource.Resource.newSystemResource(java.lang.String):org.eclipse.jetty.util.resource.Resource");
    }

    public static Resource newClassPathResource(String str) {
        return newClassPathResource(str, true, false);
    }

    public static Resource newClassPathResource(String str, boolean z, boolean z2) {
        Class cls = Resource.class;
        URL resource = cls.getResource(str);
        if (resource == null) {
            resource = Loader.getResource(cls, str, z2);
        }
        if (resource == null) {
            return null;
        }
        return newResource(resource, z);
    }

    public static boolean isContainedIn(Resource resource, Resource resource2) throws MalformedURLException {
        return resource.isContainedIn(resource2);
    }

    protected void finalize() {
        release();
    }

    public URI getURI() {
        try {
            return getURL().toURI();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public Resource getResource(String str) {
        try {
            return addPath(str);
        } catch (String str2) {
            LOG.debug(str2);
            return null;
        }
    }

    public String encode(String str) {
        return URIUtil.encodePath(str);
    }

    public Object getAssociate() {
        return this._associate;
    }

    public void setAssociate(Object obj) {
        this._associate = obj;
    }

    public String getListHTML(String str, boolean z) throws IOException {
        str = URIUtil.canonicalPath(str);
        if (str != null) {
            if (isDirectory()) {
                String[] list = list();
                if (list == null) {
                    return null;
                }
                Arrays.sort(list);
                String decodePath = URIUtil.decodePath(str);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Directory: ");
                stringBuilder.append(deTag(decodePath));
                decodePath = stringBuilder.toString();
                stringBuilder = new StringBuilder(4096);
                stringBuilder.append("<HTML><HEAD>");
                stringBuilder.append("<LINK HREF=\"");
                stringBuilder.append("jetty-dir.css");
                stringBuilder.append("\" REL=\"stylesheet\" TYPE=\"text/css\"/><TITLE>");
                stringBuilder.append(decodePath);
                stringBuilder.append("</TITLE></HEAD><BODY>\n<H1>");
                stringBuilder.append(decodePath);
                stringBuilder.append("</H1>\n<TABLE BORDER=0>\n");
                if (z) {
                    stringBuilder.append("<TR><TD><A HREF=\"");
                    stringBuilder.append(URIUtil.addPaths(str, "../"));
                    stringBuilder.append("\">Parent Directory</A></TD><TD></TD><TD></TD></TR>\n");
                }
                str = hrefEncodeURI(str);
                z = DateFormat.getDateTimeInstance(2, 2);
                for (int i = 0; i < list.length; i++) {
                    Resource addPath = addPath(list[i]);
                    stringBuilder.append("\n<TR><TD><A HREF=\"");
                    String addPaths = URIUtil.addPaths(str, URIUtil.encodePath(list[i]));
                    stringBuilder.append(addPaths);
                    if (addPath.isDirectory()) {
                        String str2 = "/";
                        if (!addPaths.endsWith(str2)) {
                            stringBuilder.append(str2);
                        }
                    }
                    stringBuilder.append("\">");
                    stringBuilder.append(deTag(list[i]));
                    stringBuilder.append("&nbsp;");
                    stringBuilder.append("</A></TD><TD ALIGN=right>");
                    stringBuilder.append(addPath.length());
                    stringBuilder.append(" bytes&nbsp;</TD><TD>");
                    stringBuilder.append(z.format(new Date(addPath.lastModified())));
                    stringBuilder.append("</TD></TR>");
                }
                stringBuilder.append("</TABLE>\n");
                stringBuilder.append("</BODY></HTML>\n");
                return stringBuilder.toString();
            }
        }
        return null;
    }

    private static String hrefEncodeURI(String str) {
        StringBuffer stringBuffer;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == Typography.quote || charAt == '\'' || charAt == Typography.less || charAt == Typography.greater) {
                stringBuffer = new StringBuffer(str.length() << 1);
                break;
            }
        }
        stringBuffer = null;
        if (stringBuffer == null) {
            return str;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            charAt = str.charAt(i2);
            if (charAt == Typography.quote) {
                stringBuffer.append("%22");
            } else if (charAt == '\'') {
                stringBuffer.append("%27");
            } else if (charAt == Typography.less) {
                stringBuffer.append("%3C");
            } else if (charAt != Typography.greater) {
                stringBuffer.append(charAt);
            } else {
                stringBuffer.append("%3E");
            }
        }
        return stringBuffer.toString();
    }

    private static String deTag(String str) {
        return StringUtil.replace(StringUtil.replace(str, "<", "&lt;"), ">", "&gt;");
    }

    public void writeTo(OutputStream outputStream, long j, long j2) throws IOException {
        InputStream inputStream = getInputStream();
        try {
            inputStream.skip(j);
            if (j2 < 0) {
                IO.copy(inputStream, outputStream);
            } else {
                IO.copy(inputStream, outputStream, j2);
            }
            inputStream.close();
        } catch (Throwable th) {
            inputStream.close();
        }
    }

    public void copyTo(File file) throws IOException {
        if (file.exists()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(file);
            stringBuilder.append(" exists");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        writeTo(new FileOutputStream(file), 0, -1);
    }

    public String getWeakETag() {
        try {
            Appendable stringBuilder = new StringBuilder(32);
            stringBuilder.append("W/\"");
            String name = getName();
            long j = 0;
            for (int i = 0; i < name.length(); i++) {
                j = (j * 31) + ((long) name.charAt(i));
            }
            B64Code.encode(lastModified() ^ j, stringBuilder);
            B64Code.encode(length() ^ j, stringBuilder);
            stringBuilder.append(Typography.quote);
            return stringBuilder.toString();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public static URL toURL(File file) throws MalformedURLException {
        return file.toURI().toURL();
    }
}
