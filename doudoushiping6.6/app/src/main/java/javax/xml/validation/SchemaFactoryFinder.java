package javax.xml.validation;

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
import javax.xml.XMLConstants;

/* loaded from: classes.dex */
class SchemaFactoryFinder {
    private static final Class SERVICE_CLASS;
    private static final String SERVICE_ID;
    private static boolean debug;
    private final ClassLoader classLoader;

    /* renamed from: ss */
    private static SecuritySupport f59417ss = new SecuritySupport();
    private static Properties cacheProps = new Properties();
    private static boolean firstTime = true;

    static {
        boolean z = true;
        try {
            if (f59417ss.getSystemProperty("jaxp.debug") == null) {
                z = false;
            }
            debug = z;
        } catch (Exception unused) {
            debug = false;
        }
        SERVICE_CLASS = SchemaFactory.class;
        SERVICE_ID = "META-INF/services/" + SERVICE_CLASS.getName();
    }

    private static void debugPrintln(String str) {
        if (debug) {
            PrintStream printStream = System.err;
            printStream.println("JAXP: " + str);
        }
    }

    public SchemaFactoryFinder(ClassLoader classLoader) {
        this.classLoader = classLoader;
        if (debug) {
            debugDisplayClassLoader();
        }
    }

    private void debugDisplayClassLoader() {
        try {
            if (this.classLoader == f59417ss.getContextClassLoader()) {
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

    public SchemaFactory newFactory(String str) {
        if (str != null) {
            SchemaFactory _newFactory = _newFactory(str);
            if (_newFactory != null) {
                debugPrintln("factory '" + _newFactory.getClass().getName() + "' was found for " + str);
            } else {
                debugPrintln("unable to find a factory for " + str);
            }
            return _newFactory;
        }
        throw new NullPointerException();
    }

    private SchemaFactory _newFactory(String str) {
        SchemaFactory loadFromService;
        String str2 = SERVICE_CLASS.getName() + C16737c.f52579I + str;
        try {
            debugPrintln("Looking up system property '" + str2 + "'");
            String systemProperty = f59417ss.getSystemProperty(str2);
            if (systemProperty != null) {
                debugPrintln("The value is '" + systemProperty + "'");
                SchemaFactory createInstance = createInstance(systemProperty);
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
        String str3 = f59417ss.getSystemProperty("java.home") + File.separator + "lib" + File.separator + "jaxp.properties";
        try {
            if (firstTime) {
                synchronized (cacheProps) {
                    if (firstTime) {
                        File file = new File(str3);
                        firstTime = false;
                        if (f59417ss.doesFileExist(file)) {
                            debugPrintln("Read properties file " + file);
                            cacheProps.load(f59417ss.getFileInputStream(file));
                        }
                    }
                }
            }
            String property = cacheProps.getProperty(str2);
            debugPrintln("found " + property + " in $java.home/jaxp.properties");
            if (property != null) {
                SchemaFactory createInstance2 = createInstance(property);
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
                loadFromService = loadFromService(str, url.toExternalForm(), f59417ss.getURLInputStream(url));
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
        if (str.equals(XMLConstants.W3C_XML_SCHEMA_NS_URI)) {
            debugPrintln("attempting to use the platform default XML Schema validator");
            return createInstance("com.sun.org.apache.xerces.internal.jaxp.validation.XMLSchemaFactory");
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
    public SchemaFactory createInstance(String str) {
        debugPrintln("createInstance(" + str + ")");
        Class createClass = createClass(str);
        if (createClass == null) {
            debugPrintln("failed to getClass(" + str + ")");
            return null;
        }
        debugPrintln("loaded " + str + " from " + which(createClass));
        try {
            return (SchemaFactory) createClass.newInstance();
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

    private SchemaFactory loadFromProperty(String str, String str2, InputStream inputStream) throws IOException {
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

    private SchemaFactory loadFromService(String str, String str2, InputStream inputStream) throws IOException {
        SchemaFactory schemaFactory;
        String str3;
        Class createClass;
        Class<?>[] clsArr = {"".getClass()};
        Object[] objArr = {str};
        debugPrintln("Reading " + str2);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            schemaFactory = null;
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
                    SchemaFactory schemaFactory2 = (SchemaFactory) createClass.newInstance();
                    if (((Boolean) createClass.getMethod("isSchemaLanguageSupported", clsArr).invoke(schemaFactory2, objArr)).booleanValue()) {
                        schemaFactory = schemaFactory2;
                        break;
                    }
                } catch (ClassCastException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
        }
        bufferedReader.close();
        return schemaFactory;
    }

    private Iterator createServiceFileIterator() {
        ClassLoader classLoader = this.classLoader;
        if (classLoader == null) {
            return new SingleIterator() { // from class: javax.xml.validation.SchemaFactoryFinder.1
                @Override // javax.xml.validation.SchemaFactoryFinder.SingleIterator
                protected Object value() {
                    return SchemaFactoryFinder.f59417ss.getResourceAsURL(SchemaFactoryFinder.class.getClassLoader(), SchemaFactoryFinder.SERVICE_ID);
                }
            };
        }
        try {
            final Enumeration resources = f59417ss.getResources(classLoader, SERVICE_ID);
            if (!resources.hasMoreElements()) {
                debugPrintln("no " + SERVICE_ID + " file was found");
            }
            return new Iterator() { // from class: javax.xml.validation.SchemaFactoryFinder.2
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
        URL resourceAsURL = f59417ss.getResourceAsURL(classLoader, str2);
        if (resourceAsURL != null) {
            return resourceAsURL.toString();
        }
        return null;
    }
}
