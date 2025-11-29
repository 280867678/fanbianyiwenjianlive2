package org.w3c.dom.bootstrap;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.StringTokenizer;
import java.util.Vector;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.DOMImplementationList;
import org.w3c.dom.DOMImplementationSource;

/* loaded from: classes.dex */
public final class DOMImplementationRegistry {
    private static final int DEFAULT_LINE_LENGTH = 80;
    private static final String FALLBACK_CLASS = "com.sun.org.apache.xerces.internal.dom.DOMXSImplementationSourceImpl";
    public static final String PROPERTY = "org.w3c.dom.DOMImplementationSourceList";
    private Vector sources;

    private DOMImplementationRegistry(Vector vector) {
        this.sources = vector;
    }

    public static DOMImplementationRegistry newInstance() throws ClassNotFoundException, InstantiationException, IllegalAccessException, ClassCastException {
        Class<?> cls;
        Vector vector = new Vector();
        ClassLoader classLoader = getClassLoader();
        String systemProperty = getSystemProperty(PROPERTY);
        if (systemProperty == null) {
            systemProperty = getServiceValue(classLoader);
        }
        if (systemProperty == null) {
            systemProperty = FALLBACK_CLASS;
        }
        if (systemProperty != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(systemProperty);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                if (classLoader != null) {
                    cls = classLoader.loadClass(nextToken);
                } else {
                    cls = Class.forName(nextToken);
                }
                vector.addElement((DOMImplementationSource) cls.newInstance());
            }
        }
        return new DOMImplementationRegistry(vector);
    }

    public DOMImplementation getDOMImplementation(String str) {
        int size = this.sources.size();
        for (int i = 0; i < size; i++) {
            DOMImplementation dOMImplementation = ((DOMImplementationSource) this.sources.elementAt(i)).getDOMImplementation(str);
            if (dOMImplementation != null) {
                return dOMImplementation;
            }
        }
        return null;
    }

    public DOMImplementationList getDOMImplementationList(String str) {
        final Vector vector = new Vector();
        int size = this.sources.size();
        for (int i = 0; i < size; i++) {
            DOMImplementationList dOMImplementationList = ((DOMImplementationSource) this.sources.elementAt(i)).getDOMImplementationList(str);
            for (int i2 = 0; i2 < dOMImplementationList.getLength(); i2++) {
                vector.addElement(dOMImplementationList.item(i2));
            }
        }
        return new DOMImplementationList() { // from class: org.w3c.dom.bootstrap.DOMImplementationRegistry.1
            @Override // org.w3c.dom.DOMImplementationList
            public DOMImplementation item(int i3) {
                if (i3 >= 0 && i3 < vector.size()) {
                    try {
                        return (DOMImplementation) vector.elementAt(i3);
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                }
                return null;
            }

            @Override // org.w3c.dom.DOMImplementationList
            public int getLength() {
                return vector.size();
            }
        };
    }

    public void addSource(DOMImplementationSource dOMImplementationSource) {
        if (dOMImplementationSource == null) {
            throw new NullPointerException();
        } else if (!this.sources.contains(dOMImplementationSource)) {
            this.sources.addElement(dOMImplementationSource);
        }
    }

    private static ClassLoader getClassLoader() {
        try {
            ClassLoader contextClassLoader = getContextClassLoader();
            return contextClassLoader != null ? contextClassLoader : DOMImplementationRegistry.class.getClassLoader();
        } catch (Exception unused) {
            return DOMImplementationRegistry.class.getClassLoader();
        }
    }

    private static String getServiceValue(ClassLoader classLoader) {
        BufferedReader bufferedReader;
        try {
            InputStream resourceAsStream = getResourceAsStream(classLoader, "META-INF/services/org.w3c.dom.DOMImplementationSourceList");
            if (resourceAsStream != null) {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"), 80);
                } catch (UnsupportedEncodingException unused) {
                    bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream), 80);
                }
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                if (readLine != null) {
                    if (readLine.length() > 0) {
                        return readLine;
                    }
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    private static boolean isJRE11() {
        try {
            Class.forName("java.security.AccessController");
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    private static ClassLoader getContextClassLoader() {
        if (isJRE11()) {
            return null;
        }
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.w3c.dom.bootstrap.DOMImplementationRegistry.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    return Thread.currentThread().getContextClassLoader();
                } catch (SecurityException unused) {
                    return null;
                }
            }
        });
    }

    private static String getSystemProperty(final String str) {
        return isJRE11() ? System.getProperty(str) : (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.w3c.dom.bootstrap.DOMImplementationRegistry.3
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(str);
            }
        });
    }

    private static InputStream getResourceAsStream(final ClassLoader classLoader, final String str) {
        if (!isJRE11()) {
            return (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.w3c.dom.bootstrap.DOMImplementationRegistry.4
                @Override // java.security.PrivilegedAction
                public Object run() {
                    ClassLoader classLoader2 = classLoader;
                    if (classLoader2 == null) {
                        return ClassLoader.getSystemResourceAsStream(str);
                    }
                    return classLoader2.getResourceAsStream(str);
                }
            });
        }
        if (classLoader == null) {
            return ClassLoader.getSystemResourceAsStream(str);
        }
        return classLoader.getResourceAsStream(str);
    }
}
