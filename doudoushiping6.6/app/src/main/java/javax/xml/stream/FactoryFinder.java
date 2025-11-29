package javax.xml.stream;

import com.tencent.bugly.Bugly;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

/* loaded from: classes.dex */
class FactoryFinder {
    private static boolean debug;
    static Properties cacheProps = new Properties();
    static boolean firstTime = true;

    /* renamed from: ss */
    static SecuritySupport f59414ss = new SecuritySupport();

    FactoryFinder() {
    }

    static {
        boolean z = true;
        try {
            String systemProperty = f59414ss.getSystemProperty("jaxp.debug");
            if (systemProperty == null || Bugly.SDK_IS_DEV.equals(systemProperty)) {
                z = false;
            }
            debug = z;
        } catch (SecurityException unused) {
            debug = false;
        }
    }

    private static void dPrint(String str) {
        if (debug) {
            PrintStream printStream = System.err;
            printStream.println("JAXP: " + str);
        }
    }

    private static Class getProviderClass(String str, ClassLoader classLoader, boolean z) throws ClassNotFoundException {
        try {
            if (classLoader != null) {
                return classLoader.loadClass(str);
            }
            ClassLoader contextClassLoader = f59414ss.getContextClassLoader();
            if (contextClassLoader != null) {
                return contextClassLoader.loadClass(str);
            }
            throw new ClassNotFoundException();
        } catch (ClassNotFoundException e) {
            if (z) {
                return Class.forName(str, true, FactoryFinder.class.getClassLoader());
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object newInstance(String str, ClassLoader classLoader, boolean z) throws ConfigurationError {
        try {
            Class providerClass = getProviderClass(str, classLoader, z);
            Object newInstance = providerClass.newInstance();
            if (debug) {
                dPrint("created new instance of " + providerClass + " using ClassLoader: " + classLoader);
            }
            return newInstance;
        } catch (ClassNotFoundException e) {
            throw new ConfigurationError("Provider " + str + " not found", e);
        } catch (Exception e2) {
            throw new ConfigurationError("Provider " + str + " could not be instantiated: " + e2, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object find(String str, String str2) throws ConfigurationError {
        return find(str, null, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object find(String str, ClassLoader classLoader, String str2) throws ConfigurationError {
        String str3;
        dPrint("find factoryId =" + str);
        try {
            String systemProperty = f59414ss.getSystemProperty(str);
            if (systemProperty != null) {
                dPrint("found system property, value=" + systemProperty);
                return newInstance(systemProperty, null, true);
            }
        } catch (SecurityException e) {
            if (debug) {
                e.printStackTrace();
            }
        }
        try {
            if (firstTime) {
                synchronized (cacheProps) {
                    if (firstTime) {
                        str3 = f59414ss.getSystemProperty("java.home") + File.separator + "lib" + File.separator + "stax.properties";
                        File file = new File(str3);
                        firstTime = false;
                        if (f59414ss.doesFileExist(file)) {
                            dPrint("Read properties file " + file);
                            cacheProps.load(f59414ss.getFileInputStream(file));
                        } else {
                            str3 = f59414ss.getSystemProperty("java.home") + File.separator + "lib" + File.separator + "jaxp.properties";
                            File file2 = new File(str3);
                            if (f59414ss.doesFileExist(file2)) {
                                dPrint("Read properties file " + file2);
                                cacheProps.load(f59414ss.getFileInputStream(file2));
                            }
                        }
                    } else {
                        str3 = null;
                    }
                }
            } else {
                str3 = null;
            }
            String property = cacheProps.getProperty(str);
            if (property != null) {
                dPrint("found in " + str3 + " value=" + property);
                return newInstance(property, null, true);
            }
        } catch (Exception e2) {
            if (debug) {
                e2.printStackTrace();
            }
        }
        Object findJarServiceProvider = findJarServiceProvider(str);
        if (findJarServiceProvider != null) {
            return findJarServiceProvider;
        }
        if (str2 != null) {
            dPrint("loaded from fallback value: " + str2);
            return newInstance(str2, classLoader, true);
        }
        throw new ConfigurationError("Provider for " + str + " cannot be found", null);
    }

    private static Object findJarServiceProvider(String str) throws ConfigurationError {
        InputStream inputStream;
        BufferedReader bufferedReader;
        String str2 = "META-INF/services/" + str;
        ClassLoader contextClassLoader = f59414ss.getContextClassLoader();
        if (contextClassLoader != null) {
            inputStream = f59414ss.getResourceAsStream(contextClassLoader, str2);
            if (inputStream == null) {
                contextClassLoader = FactoryFinder.class.getClassLoader();
                inputStream = f59414ss.getResourceAsStream(contextClassLoader, str2);
            }
        } else {
            contextClassLoader = FactoryFinder.class.getClassLoader();
            inputStream = f59414ss.getResourceAsStream(contextClassLoader, str2);
        }
        if (inputStream == null) {
            return null;
        }
        if (debug) {
            dPrint("found jar resource=" + str2 + " using ClassLoader: " + contextClassLoader);
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        }
        try {
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            if (readLine != null && !"".equals(readLine)) {
                dPrint("found in resource, value=" + readLine);
                return newInstance(readLine, contextClassLoader, false);
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ConfigurationError extends Error {
        private Exception exception;

        ConfigurationError(String str, Exception exc) {
            super(str);
            this.exception = exc;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Exception getException() {
            return this.exception;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.exception;
        }
    }
}
