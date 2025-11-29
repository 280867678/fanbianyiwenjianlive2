package org.eclipse.jetty.util;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.eclipse.jetty.util.resource.Resource;

public class Loader {
    public static URL getResource(Class<?> cls, String str, boolean z) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        URL url = null;
        while (url == null && contextClassLoader != null) {
            url = contextClassLoader.getResource(str);
            contextClassLoader = (url == null && z) ? contextClassLoader.getParent() : null;
        }
        if (cls != null) {
            cls = cls.getClassLoader();
            while (url == null && cls != null) {
                url = cls.getResource(str);
                if (url == null && z) {
                    cls = cls.getParent();
                }
            }
            return url != null ? ClassLoader.getSystemResource(str) : url;
        }
        cls = null;
        while (url == null) {
            url = cls.getResource(str);
            cls = cls.getParent();
        }
        if (url != null) {
        }
    }

    public static Class loadClass(Class cls, String str) throws ClassNotFoundException {
        return loadClass(cls, str, false);
    }

    public static Class loadClass(Class cls, String str, boolean z) throws ClassNotFoundException {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        Class cls2 = null;
        Class cls3 = cls2;
        while (cls2 == null && contextClassLoader != null) {
            try {
                cls2 = contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException e) {
                if (cls3 == null) {
                    cls3 = e;
                }
            }
            contextClassLoader = (cls2 == null && z) ? contextClassLoader.getParent() : null;
        }
        if (cls != null) {
            cls = cls.getClassLoader();
            while (cls2 == null && cls != null) {
                try {
                    cls2 = cls.loadClass(str);
                } catch (ClassNotFoundException e2) {
                    if (cls3 == null) {
                        cls3 = e2;
                    }
                }
                if (cls2 == null && z) {
                    cls = cls.getParent();
                }
            }
            if (cls2 == null) {
                try {
                    cls2 = Class.forName(str);
                } catch (Class cls4) {
                    if (cls3 == null) {
                        cls3 = cls4;
                    }
                }
            }
            if (cls2 != null) {
                return cls2;
            }
            throw cls3;
        }
        cls4 = null;
        while (cls2 == null) {
            cls2 = cls4.loadClass(str);
            cls4 = cls4.getParent();
        }
        if (cls2 == null) {
            cls2 = Class.forName(str);
        }
        if (cls2 != null) {
            return cls2;
        }
        throw cls3;
    }

    public static ResourceBundle getResourceBundle(Class<?> cls, String str, boolean z, Locale locale) throws MissingResourceException {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        ResourceBundle resourceBundle = null;
        ResourceBundle resourceBundle2 = resourceBundle;
        while (resourceBundle == null && contextClassLoader != null) {
            try {
                resourceBundle = ResourceBundle.getBundle(str, locale, contextClassLoader);
            } catch (MissingResourceException e) {
                if (resourceBundle2 == null) {
                    resourceBundle2 = e;
                }
            }
            contextClassLoader = (resourceBundle == null && z) ? contextClassLoader.getParent() : null;
        }
        if (cls != null) {
            cls = cls.getClassLoader();
            while (resourceBundle == null && cls != null) {
                try {
                    resourceBundle = ResourceBundle.getBundle(str, locale, cls);
                } catch (MissingResourceException e2) {
                    if (resourceBundle2 == null) {
                        resourceBundle2 = e2;
                    }
                }
                if (resourceBundle == null && z) {
                    cls = cls.getParent();
                }
            }
            if (resourceBundle == null) {
                try {
                    resourceBundle = ResourceBundle.getBundle(str, locale);
                } catch (Class<?> cls2) {
                    if (resourceBundle2 == null) {
                        resourceBundle2 = cls2;
                    }
                }
            }
            if (resourceBundle != null) {
                return resourceBundle;
            }
            throw resourceBundle2;
        }
        cls2 = null;
        while (resourceBundle == null) {
            resourceBundle = ResourceBundle.getBundle(str, locale, cls2);
            cls2 = cls2.getParent();
        }
        if (resourceBundle == null) {
            resourceBundle = ResourceBundle.getBundle(str, locale);
        }
        if (resourceBundle != null) {
            return resourceBundle;
        }
        throw resourceBundle2;
    }

    public static String getClassPath(ClassLoader classLoader) throws Exception {
        StringBuilder stringBuilder = new StringBuilder();
        while (classLoader != null && (classLoader instanceof URLClassLoader)) {
            URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
            if (uRLs != null) {
                for (URL newResource : uRLs) {
                    File file = Resource.newResource(newResource).getFile();
                    if (file != null && file.exists()) {
                        if (stringBuilder.length() > 0) {
                            stringBuilder.append(File.pathSeparatorChar);
                        }
                        stringBuilder.append(file.getAbsolutePath());
                    }
                }
            }
            classLoader = classLoader.getParent();
        }
        return stringBuilder.toString();
    }
}
