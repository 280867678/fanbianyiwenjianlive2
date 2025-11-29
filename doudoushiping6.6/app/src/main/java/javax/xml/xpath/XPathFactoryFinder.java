package javax.xml.xpath;

import com.fasterxml.jackson.core.C4781d;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Properties;

/* loaded from: classes.dex */
class XPathFactoryFinder {
    private static final Class SERVICE_CLASS;
    private static final String SERVICE_ID;
    private static Properties cacheProps;
    private static boolean debug;
    private static boolean firstTime;

    /* renamed from: ss */
    private static SecuritySupport f59419ss = new SecuritySupport();
    private final ClassLoader classLoader;

    static {
        debug = false;
        try {
            debug = f59419ss.getSystemProperty("jaxp.debug") != null;
        } catch (Exception unused) {
            debug = false;
        }
        cacheProps = new Properties();
        firstTime = true;
        SERVICE_CLASS = XPathFactory.class;
        SERVICE_ID = "META-INF/services/" + SERVICE_CLASS.getName();
    }

    private static void debugPrintln(String str) {
        if (debug) {
            PrintStream printStream = System.err;
            printStream.println("JAXP: " + str);
        }
    }

    public XPathFactoryFinder(ClassLoader classLoader) {
        this.classLoader = classLoader;
        if (debug) {
            debugDisplayClassLoader();
        }
    }

    private void debugDisplayClassLoader() {
        try {
            if (this.classLoader == f59419ss.getContextClassLoader()) {
                debugPrintln("using thread context class loader (" + this.classLoader + ") for search");
                return;
            }
        } catch (Throwable unused) {
        }
        if (this.classLoader == ClassLoader.getSystemClassLoader()) {
            debugPrintln("using system class loader (" + this.classLoader + ") for search");
            return;
        }
        debugPrintln("using class loader (" + this.classLoader + ") for search");
    }

    public XPathFactory newFactory(String str) {
        if (str != null) {
            XPathFactory _newFactory = _newFactory(str);
            if (_newFactory != null) {
                debugPrintln("factory '" + _newFactory.getClass().getName() + "' was found for " + str);
            } else {
                debugPrintln("unable to find a factory for " + str);
            }
            return _newFactory;
        }
        throw new NullPointerException();
    }

    private XPathFactory _newFactory(String str) {
        XPathFactory loadFromService;
        String str2 = SERVICE_CLASS.getName() + C16737c.f52579I + str;
        try {
            debugPrintln("Looking up system property '" + str2 + "'");
            String systemProperty = f59419ss.getSystemProperty(str2);
            if (systemProperty != null) {
                debugPrintln("The value is '" + systemProperty + "'");
                XPathFactory createInstance = createInstance(systemProperty);
                if (createInstance != null) {
                    return createInstance;
                }
            } else {
                debugPrintln("The property is undefined.");
            }
        } catch (Throwable th) {
            if (debug) {
                debugPrintln("failed to look up system property '" + str2 + "'");
                th.printStackTrace();
            }
        }
        String str3 = f59419ss.getSystemProperty("java.home") + File.separator + "lib" + File.separator + "jaxp.properties";
        try {
            if (firstTime) {
                synchronized (cacheProps) {
                    if (firstTime) {
                        File file = new File(str3);
                        firstTime = false;
                        if (f59419ss.doesFileExist(file)) {
                            debugPrintln("Read properties file " + file);
                            cacheProps.load(f59419ss.getFileInputStream(file));
                        }
                    }
                }
            }
            String property = cacheProps.getProperty(str2);
            debugPrintln("found " + property + " in $java.home/jaxp.properties");
            if (property != null) {
                XPathFactory createInstance2 = createInstance(property);
                if (createInstance2 != null) {
                    return createInstance2;
                }
            }
        } catch (Exception e) {
            if (debug) {
                e.printStackTrace();
            }
        }
        Iterator createServiceFileIterator = createServiceFileIterator();
        while (createServiceFileIterator.hasNext()) {
            URL url = (URL) createServiceFileIterator.next();
            debugPrintln("looking into " + url);
            try {
                loadFromService = loadFromService(str, url.toExternalForm(), f59419ss.getURLInputStream(url));
            } catch (IOException e2) {
                if (debug) {
                    debugPrintln("failed to read " + url);
                    e2.printStackTrace();
                }
            }
            if (loadFromService != null) {
                return loadFromService;
            }
        }
        if (str.equals("http://java.sun.com/jaxp/xpath/dom")) {
            debugPrintln("attempting to use the platform default W3C DOM XPath lib");
            return createInstance("com.sun.org.apache.xpath.internal.jaxp.XPathFactoryImpl");
        }
        debugPrintln("all things were tried, but none was found. bailing out.");
        return null;
    }

    private Class createClass(String str) {
        try {
            if (this.classLoader != null) {
                return this.classLoader.loadClass(str);
            }
            return Class.forName(str);
        } catch (Throwable th) {
            if (!debug) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public XPathFactory createInstance(String str) {
        debugPrintln("createInstance(" + str + ")");
        Class createClass = createClass(str);
        if (createClass == null) {
            debugPrintln("failed to getClass(" + str + ")");
            return null;
        }
        debugPrintln("loaded " + str + " from " + which(createClass));
        try {
            return (XPathFactory) createClass.newInstance();
        } catch (ClassCastException e) {
            debugPrintln("could not instantiate " + createClass.getName());
            if (debug) {
                e.printStackTrace();
            }
            return null;
        } catch (IllegalAccessException e2) {
            debugPrintln("could not instantiate " + createClass.getName());
            if (debug) {
                e2.printStackTrace();
            }
            return null;
        } catch (InstantiationException e3) {
            debugPrintln("could not instantiate " + createClass.getName());
            if (debug) {
                e3.printStackTrace();
            }
            return null;
        }
    }

    private XPathFactory loadFromService(String str, String str2, InputStream inputStream) throws IOException {
        XPathFactory xPathFactory;
        String str3;
        Class createClass;
        Class<?>[] clsArr = {"".getClass()};
        Object[] objArr = {str};
        debugPrintln("Reading " + str2);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            xPathFactory = null;
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            int indexOf = readLine.indexOf("#");
            if (indexOf != -1) {
                str3 = indexOf != 0 ? readLine.substring(0, indexOf) : "";
            } else {
                str3 = readLine;
            }
            String trim = str3.trim();
            if (!(trim.length() == 0 || (createClass = createClass(trim)) == null)) {
                try {
                    XPathFactory xPathFactory2 = (XPathFactory) createClass.newInstance();
                    if (((Boolean) createClass.getMethod("isObjectModelSupported", clsArr).invoke(xPathFactory2, objArr)).booleanValue()) {
                        xPathFactory = xPathFactory2;
                        break;
                    }
                } catch (ClassCastException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
        }
        bufferedReader.close();
        return xPathFactory;
    }

    /* loaded from: classes.dex */
    private static abstract class SingleIterator implements Iterator {
        private boolean seen;

        protected abstract Object value();

        private SingleIterator() {
            this.seen = false;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.seen;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!this.seen) {
                this.seen = true;
                return value();
            }
            throw new NoSuchElementException();
        }
    }

    private XPathFactory loadFromProperty(String str, String str2, InputStream inputStream) throws IOException {
        debugPrintln("Reading " + str2);
        Properties properties = new Properties();
        properties.load(inputStream);
        inputStream.close();
        String property = properties.getProperty(str);
        if (property != null) {
            debugPrintln("found " + str + " = " + property);
            return createInstance(property);
        }
        debugPrintln(str + " is not in the property file");
        return null;
    }

    private Iterator createServiceFileIterator() {
        ClassLoader classLoader = this.classLoader;
        if (classLoader == null) {
            return new SingleIterator() { // from class: javax.xml.xpath.XPathFactoryFinder.1
                @Override // javax.xml.xpath.XPathFactoryFinder.SingleIterator
                protected Object value() {
                    return XPathFactoryFinder.f59419ss.getResourceAsURL(XPathFactoryFinder.class.getClassLoader(), XPathFactoryFinder.SERVICE_ID);
                }
            };
        }
        try {
            final Enumeration resources = f59419ss.getResources(classLoader, SERVICE_ID);
            if (!resources.hasMoreElements()) {
                debugPrintln("no " + SERVICE_ID + " file was found");
            }
            return new Iterator() { // from class: javax.xml.xpath.XPathFactoryFinder.2
                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return resources.hasMoreElements();
                }

                @Override // java.util.Iterator
                public Object next() {
                    return resources.nextElement();
                }
            };
        } catch (IOException e) {
            debugPrintln("failed to enumerate resources " + SERVICE_ID);
            if (debug) {
                e.printStackTrace();
            }
            return new ArrayList().iterator();
        }
    }

    private static String which(Class cls) {
        return which(cls.getName(), cls.getClassLoader());
    }

    private static String which(String str, ClassLoader classLoader) {
        String str2 = str.replace('.', C4781d.f14060a) + ".class";
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        URL resourceAsURL = f59419ss.getResourceAsURL(classLoader, str2);
        if (resourceAsURL != null) {
            return resourceAsURL.toString();
        }
        return null;
    }
}
