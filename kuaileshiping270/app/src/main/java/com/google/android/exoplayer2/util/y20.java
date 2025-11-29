package com.google.android.exoplayer2.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlinx.coroutines.internal.MainDispatcherFactory;

/* loaded from: classes5.dex */
public final class y20 {
    public static final y20 OooO00o = new y20();

    public final <S> S OooO00o(String str, ClassLoader classLoader, Class<S> cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    public final <S> List<S> OooO0O0(Class<S> cls, ClassLoader classLoader) {
        try {
            return OooO0Oo(cls, classLoader);
        } catch (Throwable unused) {
            return C1832rt.OooOo(ServiceLoader.load(cls, classLoader));
        }
    }

    public final List<MainDispatcherFactory> OooO0OO() {
        MainDispatcherFactory mainDispatcherFactory;
        if (!z20.OooO00o()) {
            return OooO0O0(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            MainDispatcherFactory mainDispatcherFactory2 = null;
            try {
                mainDispatcherFactory = (MainDispatcherFactory) MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.android.AndroidDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                mainDispatcherFactory = null;
            }
            if (mainDispatcherFactory != null) {
                arrayList.add(mainDispatcherFactory);
            }
            try {
                mainDispatcherFactory2 = (MainDispatcherFactory) MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (mainDispatcherFactory2 == null) {
                return arrayList;
            }
            arrayList.add(mainDispatcherFactory2);
            return arrayList;
        } catch (Throwable unused3) {
            return OooO0O0(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
    }

    public final <S> List<S> OooO0Oo(Class<S> cls, ClassLoader classLoader) {
        ArrayList<URL> list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        C1907tw.OooO0Oo(list, "java.util.Collections.list(this)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            C1725ot.OooOO0o(arrayList, OooO00o.OooO0o0(url));
        }
        Set<String> OooOoOO = C1832rt.OooOoOO(arrayList);
        if (!OooOoOO.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(C1581kt.OooOO0O(OooOoOO, 10));
            for (String str : OooOoOO) {
                arrayList2.add(OooO00o.OooO00o(str, classLoader, cls));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
    }

    public final List<String> OooO0o(BufferedReader bufferedReader) {
        boolean z;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return C1832rt.OooOo(linkedHashSet);
            }
            String Ooooo0o = C1801qy.Ooooo0o(readLine, "#", null, 2, null);
            if (Ooooo0o != null) {
                String obj = C1801qy.OooooO0(Ooooo0o).toString();
                boolean z2 = false;
                int i = 0;
                while (true) {
                    if (i >= obj.length()) {
                        z = true;
                        break;
                    }
                    char charAt = obj.charAt(i);
                    if (!(charAt == '.' || Character.isJavaIdentifierPart(charAt))) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (z) {
                    if (obj.length() > 0) {
                        z2 = true;
                    }
                    if (z2) {
                        linkedHashSet.add(obj);
                    }
                } else {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + obj).toString());
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, java.lang.Object, java.lang.String] */
    public final List<String> OooO0o0(URL url) {
        String url2 = url.toString();
        th = 0;
        if (C1766py.OooOOo0(url2, "jar", false, 2, th)) {
            String Ooooo00 = C1801qy.Ooooo00(C1801qy.OoooOOO(url2, "jar:file:", th, 2, th), '!', th, 2, th);
            String OoooOOO = C1801qy.OoooOOO(url2, "!/", th, 2, th);
            JarFile jarFile = new JarFile(Ooooo00, false);
            try {
                List<String> OooO0o = OooO00o.OooO0o(new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(OoooOOO)), "UTF-8")));
                jarFile.close();
                return OooO0o;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        jarFile.close();
                        throw th2;
                    } catch (Throwable th3) {
                        C1509is.OooO00o(th, th3);
                        throw th;
                    }
                }
            }
        } else {
            try {
                return OooO00o.OooO0o(new BufferedReader(new InputStreamReader(url.openStream())));
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }
}
