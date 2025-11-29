package org.eclipse.jetty.util;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.eclipse.jetty.util.resource.Resource;

/* loaded from: classes10.dex */
public class Loader {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002e -> B:11:0x0020). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0020). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static URL getResource(Class<?> cls, String str, boolean z) {
        ClassLoader classLoader;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        URL url = null;
        while (url == null && contextClassLoader != null) {
            url = contextClassLoader.getResource(str);
            contextClassLoader = (url != null || !z) ? null : contextClassLoader.getParent();
        }
        if (cls != null) {
            classLoader = cls.getClassLoader();
            while (url == null && classLoader != null) {
                url = classLoader.getResource(str);
                if (url == null && z) {
                    classLoader = classLoader.getParent();
                }
            }
            return url != null ? ClassLoader.getSystemResource(str) : url;
        }
        classLoader = null;
        while (url == null) {
            url = classLoader.getResource(str);
            if (url == null) {
                classLoader = classLoader.getParent();
            }
            classLoader = null;
            while (url == null) {
            }
        }
        if (url != null) {
        }
    }

    public static Class loadClass(Class cls, String str) throws ClassNotFoundException {
        return loadClass(cls, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0039 -> B:14:0x0026). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003b -> B:14:0x0026). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Class loadClass(Class cls, String str, boolean z) throws ClassNotFoundException {
        ClassLoader classLoader;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        Class<?> cls2 = null;
        ClassNotFoundException e = null;
        while (cls2 == null && contextClassLoader != null) {
            try {
                cls2 = contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException e2) {
                e = e2;
                if (e == null) {
                }
            }
            contextClassLoader = (cls2 != null || !z) ? null : contextClassLoader.getParent();
        }
        if (cls != null) {
            classLoader = cls.getClassLoader();
            while (cls2 == null && classLoader != null) {
                try {
                } catch (ClassNotFoundException e3) {
                    e = e3;
                    if (e == null) {
                    }
                }
                cls2 = classLoader.loadClass(str);
                if (cls2 == null && z) {
                    classLoader = classLoader.getParent();
                }
            }
            if (cls2 == null) {
                try {
                    cls2 = Class.forName(str);
                } catch (ClassNotFoundException e4) {
                    e = e4;
                    if (e == null) {
                    }
                }
            }
            if (cls2 == null) {
                return cls2;
            }
            throw e;
        }
        classLoader = null;
        while (cls2 == null) {
            cls2 = classLoader.loadClass(str);
            if (cls2 == null) {
                classLoader = classLoader.getParent();
            }
            classLoader = null;
            while (cls2 == null) {
            }
        }
        if (cls2 == null) {
        }
        if (cls2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0039 -> B:14:0x0026). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003b -> B:14:0x0026). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ResourceBundle getResourceBundle(Class<?> cls, String str, boolean z, Locale locale) throws MissingResourceException {
        ClassLoader classLoader;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        ResourceBundle resourceBundle = null;
        MissingResourceException e = null;
        while (resourceBundle == null && contextClassLoader != null) {
            try {
                resourceBundle = ResourceBundle.getBundle(str, locale, contextClassLoader);
            } catch (MissingResourceException e2) {
                e = e2;
                if (e == null) {
                }
            }
            contextClassLoader = (resourceBundle != null || !z) ? null : contextClassLoader.getParent();
        }
        if (cls != null) {
            classLoader = cls.getClassLoader();
            while (resourceBundle == null && classLoader != null) {
                try {
                } catch (MissingResourceException e3) {
                    e = e3;
                    if (e == null) {
                    }
                }
                resourceBundle = ResourceBundle.getBundle(str, locale, classLoader);
                if (resourceBundle == null && z) {
                    classLoader = classLoader.getParent();
                }
            }
            if (resourceBundle == null) {
                try {
                    resourceBundle = ResourceBundle.getBundle(str, locale);
                } catch (MissingResourceException e4) {
                    e = e4;
                    if (e == null) {
                    }
                }
            }
            if (resourceBundle == null) {
                return resourceBundle;
            }
            throw e;
        }
        classLoader = null;
        while (resourceBundle == null) {
            resourceBundle = ResourceBundle.getBundle(str, locale, classLoader);
            if (resourceBundle == null) {
                classLoader = classLoader.getParent();
            }
            classLoader = null;
            while (resourceBundle == null) {
            }
        }
        if (resourceBundle == null) {
        }
        if (resourceBundle == null) {
        }
    }

    public static String getClassPath(ClassLoader classLoader) throws Exception {
        StringBuilder sb = new StringBuilder();
        while (classLoader != null && (classLoader instanceof URLClassLoader)) {
            URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
            if (uRLs != null) {
                for (URL url : uRLs) {
                    File file = Resource.newResource(url).getFile();
                    if (file != null && file.exists()) {
                        if (sb.length() > 0) {
                            sb.append(File.pathSeparatorChar);
                        }
                        sb.append(file.getAbsolutePath());
                    }
                }
            }
            classLoader = classLoader.getParent();
        }
        return sb.toString();
    }
}
