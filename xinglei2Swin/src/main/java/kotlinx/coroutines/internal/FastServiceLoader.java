package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\u0004H\bJ1\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\bH\u0002¢\u0006\u0002\u0010\u0010J*\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0012\"\u0004\b\u0000\u0010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0000¢\u0006\u0002\b\u0014J/\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0012\"\u0004\b\u0000\u0010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\b2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J,\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e*\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u0002H\u001e0!H\b¢\u0006\u0002\u0010\"R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lkotlinx/coroutines/internal/FastServiceLoader;", "", "()V", "PREFIX", "", "createInstanceOf", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "baseClass", "Ljava/lang/Class;", "serviceClass", "getProviderInstance", "S", "name", "loader", "Ljava/lang/ClassLoader;", "service", "(Ljava/lang/String;Ljava/lang/ClassLoader;Ljava/lang/Class;)Ljava/lang/Object;", "load", "", "loadMainDispatcherFactory", "loadMainDispatcherFactory$kotlinx_coroutines_core", "loadProviders", "loadProviders$kotlinx_coroutines_core", "parse", "url", "Ljava/net/URL;", "parseFile", "r", "Ljava/io/BufferedReader;", "use", "R", "Ljava/util/jar/JarFile;", "block", "Lkotlin/Function1;", "(Ljava/util/jar/JarFile;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FastServiceLoader {
    public static final FastServiceLoader INSTANCE = new FastServiceLoader();
    private static final String PREFIX = "META-INF/services/";

    private FastServiceLoader() {
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.List<kotlinx.coroutines.internal.MainDispatcherFactory> loadMainDispatcherFactory$kotlinx_coroutines_core() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = kotlinx.coroutines.internal.MainDispatcherFactory.class;
        r1 = kotlinx.coroutines.internal.FastServiceLoaderKt.getANDROID_DETECTED();
        if (r1 != 0) goto L_0x0011;
    L_0x0008:
        r1 = r0.getClassLoader();
        r0 = r7.load(r0, r1);
        return r0;
    L_0x0011:
        r1 = new java.util.ArrayList;	 Catch:{ all -> 0x0061 }
        r2 = 2;	 Catch:{ all -> 0x0061 }
        r1.<init>(r2);	 Catch:{ all -> 0x0061 }
        r2 = "kotlinx.coroutines.android.AndroidDispatcherFactory";	 Catch:{ all -> 0x0061 }
        r3 = 0;
        r4 = 1;
        r5 = 0;
        r6 = r0.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x0037 }
        r2 = java.lang.Class.forName(r2, r4, r6);	 Catch:{ ClassNotFoundException -> 0x0037 }
        r6 = new java.lang.Class[r5];	 Catch:{ ClassNotFoundException -> 0x0037 }
        r2 = r2.getDeclaredConstructor(r6);	 Catch:{ ClassNotFoundException -> 0x0037 }
        r6 = new java.lang.Object[r5];	 Catch:{ ClassNotFoundException -> 0x0037 }
        r2 = r2.newInstance(r6);	 Catch:{ ClassNotFoundException -> 0x0037 }
        r2 = r0.cast(r2);	 Catch:{ ClassNotFoundException -> 0x0037 }
        r2 = (kotlinx.coroutines.internal.MainDispatcherFactory) r2;	 Catch:{ ClassNotFoundException -> 0x0037 }
        goto L_0x0038;
    L_0x0037:
        r2 = r3;
    L_0x0038:
        if (r2 == 0) goto L_0x003d;
    L_0x003a:
        r1.add(r2);	 Catch:{ all -> 0x0061 }
    L_0x003d:
        r2 = "kotlinx.coroutines.test.internal.TestMainDispatcherFactory";	 Catch:{ all -> 0x0061 }
        r6 = r0.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x005a }
        r2 = java.lang.Class.forName(r2, r4, r6);	 Catch:{ ClassNotFoundException -> 0x005a }
        r4 = new java.lang.Class[r5];	 Catch:{ ClassNotFoundException -> 0x005a }
        r2 = r2.getDeclaredConstructor(r4);	 Catch:{ ClassNotFoundException -> 0x005a }
        r4 = new java.lang.Object[r5];	 Catch:{ ClassNotFoundException -> 0x005a }
        r2 = r2.newInstance(r4);	 Catch:{ ClassNotFoundException -> 0x005a }
        r2 = r0.cast(r2);	 Catch:{ ClassNotFoundException -> 0x005a }
        r2 = (kotlinx.coroutines.internal.MainDispatcherFactory) r2;	 Catch:{ ClassNotFoundException -> 0x005a }
        goto L_0x005b;
    L_0x005a:
        r2 = r3;
    L_0x005b:
        if (r2 == 0) goto L_0x0069;
    L_0x005d:
        r1.add(r2);	 Catch:{ all -> 0x0061 }
        goto L_0x0069;
    L_0x0061:
        r1 = r0.getClassLoader();
        r1 = r7.load(r0, r1);
    L_0x0069:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.FastServiceLoader.loadMainDispatcherFactory$kotlinx_coroutines_core():java.util.List<kotlinx.coroutines.internal.MainDispatcherFactory>");
    }

    private final kotlinx.coroutines.internal.MainDispatcherFactory createInstanceOf(java.lang.Class<kotlinx.coroutines.internal.MainDispatcherFactory> r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = 1;
        r1 = r3.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x001d }
        r4 = java.lang.Class.forName(r4, r0, r1);	 Catch:{ ClassNotFoundException -> 0x001d }
        r0 = 0;	 Catch:{ ClassNotFoundException -> 0x001d }
        r1 = new java.lang.Class[r0];	 Catch:{ ClassNotFoundException -> 0x001d }
        r4 = r4.getDeclaredConstructor(r1);	 Catch:{ ClassNotFoundException -> 0x001d }
        r0 = new java.lang.Object[r0];	 Catch:{ ClassNotFoundException -> 0x001d }
        r4 = r4.newInstance(r0);	 Catch:{ ClassNotFoundException -> 0x001d }
        r3 = r3.cast(r4);	 Catch:{ ClassNotFoundException -> 0x001d }
        r3 = (kotlinx.coroutines.internal.MainDispatcherFactory) r3;	 Catch:{ ClassNotFoundException -> 0x001d }
        goto L_0x001e;
    L_0x001d:
        r3 = 0;
    L_0x001e:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.FastServiceLoader.createInstanceOf(java.lang.Class, java.lang.String):kotlinx.coroutines.internal.MainDispatcherFactory");
    }

    private final <S> java.util.List<S> load(java.lang.Class<S> r1, java.lang.ClassLoader r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r0.loadProviders$kotlinx_coroutines_core(r1, r2);	 Catch:{ all -> 0x0005 }
        goto L_0x000d;
    L_0x0005:
        r1 = java.util.ServiceLoader.load(r1, r2);
        r1 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r1);
    L_0x000d:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.FastServiceLoader.load(java.lang.Class, java.lang.ClassLoader):java.util.List<S>");
    }

    @NotNull
    public final <S> List<S> loadProviders$kotlinx_coroutines_core(@NotNull Class<S> cls, @NotNull ClassLoader classLoader) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(cls.getName());
        Iterable<URL> list = Collections.list(classLoader.getResources(stringBuilder.toString()));
        Intrinsics.checkExpressionValueIsNotNull(list, "java.util.Collections.list(this)");
        Collection arrayList = new ArrayList();
        for (URL parse : list) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, INSTANCE.parse(parse));
        }
        Iterable<String> toSet = CollectionsKt___CollectionsKt.toSet(arrayList);
        if ((toSet.isEmpty() ^ 1) != 0) {
            Object arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(toSet, 10));
            for (String providerInstance : toSet) {
                arrayList2.add(INSTANCE.getProviderInstance(providerInstance, classLoader, cls));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
    }

    private final <S> S getProviderInstance(String str, ClassLoader classLoader, Class<S> cls) {
        str = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(str) != null) {
            return cls.cast(str.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        classLoader = new StringBuilder();
        classLoader.append("Expected service of class ");
        classLoader.append(cls);
        classLoader.append(", but found ");
        classLoader.append(str);
        throw new IllegalArgumentException(classLoader.toString().toString());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<java.lang.String> parse(java.net.URL r6) {
        /*
        r5 = this;
        r0 = r6.toString();
        r1 = 0;
        r2 = 2;
        r3 = 0;
        r4 = "jar";
        r4 = kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r0, r4, r1, r2, r3);
        if (r4 == 0) goto L_0x005d;
    L_0x000f:
        r6 = "jar:file:";
        r6 = kotlin.text.StringsKt__StringsKt.substringAfter$default(r0, r6, r3, r2, r3);
        r4 = 33;
        r6 = kotlin.text.StringsKt__StringsKt.substringBefore$default(r6, r4, r3, r2, r3);
        r4 = "!/";
        r0 = kotlin.text.StringsKt__StringsKt.substringAfter$default(r0, r4, r3, r2, r3);
        r2 = new java.util.jar.JarFile;
        r2.<init>(r6, r1);
        r6 = new java.io.BufferedReader;	 Catch:{ all -> 0x0051 }
        r1 = new java.io.InputStreamReader;	 Catch:{ all -> 0x0051 }
        r4 = new java.util.zip.ZipEntry;	 Catch:{ all -> 0x0051 }
        r4.<init>(r0);	 Catch:{ all -> 0x0051 }
        r0 = r2.getInputStream(r4);	 Catch:{ all -> 0x0051 }
        r4 = "UTF-8";
        r1.<init>(r0, r4);	 Catch:{ all -> 0x0051 }
        r6.<init>(r1);	 Catch:{ all -> 0x0051 }
        r0 = INSTANCE;	 Catch:{ all -> 0x004a }
        r0 = r0.parseFile(r6);	 Catch:{ all -> 0x004a }
        kotlin.io.CloseableKt.closeFinally(r6, r3);	 Catch:{ all -> 0x0051 }
        r2.close();	 Catch:{ all -> 0x0048 }
        return r0;
    L_0x0048:
        r6 = move-exception;
        throw r6;
    L_0x004a:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x004c }
    L_0x004c:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r6, r0);	 Catch:{ all -> 0x0051 }
        throw r1;	 Catch:{ all -> 0x0051 }
    L_0x0051:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0053 }
    L_0x0053:
        r0 = move-exception;
        r2.close();	 Catch:{ all -> 0x0058 }
        throw r0;
    L_0x0058:
        r0 = move-exception;
        kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r6, r0);
        throw r6;
    L_0x005d:
        r0 = new java.io.BufferedReader;
        r1 = new java.io.InputStreamReader;
        r6 = r6.openStream();
        r1.<init>(r6);
        r0.<init>(r1);
        r6 = INSTANCE;	 Catch:{ all -> 0x0075 }
        r6 = r6.parseFile(r0);	 Catch:{ all -> 0x0075 }
        kotlin.io.CloseableKt.closeFinally(r0, r3);
        return r6;
    L_0x0075:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x0077 }
    L_0x0077:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r6);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.FastServiceLoader.parse(java.net.URL):java.util.List<java.lang.String>");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final <R> R use(@org.jetbrains.annotations.NotNull java.util.jar.JarFile r3, kotlin.jvm.functions.Function1<? super java.util.jar.JarFile, ? extends R> r4) {
        /*
        r2 = this;
        r0 = 1;
        r4 = r4.invoke(r3);	 Catch:{ all -> 0x0011 }
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r3.close();	 Catch:{ all -> 0x000f }
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        return r4;
    L_0x000f:
        r3 = move-exception;
        throw r3;
    L_0x0011:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x0013 }
    L_0x0013:
        r1 = move-exception;
        kotlin.jvm.internal.InlineMarker.finallyStart(r0);
        r3.close();	 Catch:{ all -> 0x001e }
        kotlin.jvm.internal.InlineMarker.finallyEnd(r0);
        throw r1;
    L_0x001e:
        r3 = move-exception;
        kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r4, r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.FastServiceLoader.use(java.util.jar.JarFile, kotlin.jvm.functions.Function1):R");
    }

    private final List<String> parseFile(BufferedReader bufferedReader) {
        Iterable linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return CollectionsKt___CollectionsKt.toList(linkedHashSet);
            }
            CharSequence substringBefore$default = StringsKt__StringsKt.substringBefore$default(readLine, "#", null, 2, null);
            if (substringBefore$default != null) {
                Object obj;
                Object obj2 = StringsKt__StringsKt.trim(substringBefore$default).toString();
                Object obj3 = null;
                for (int i = 0; i < obj2.length(); i++) {
                    Object obj4;
                    char charAt = obj2.charAt(i);
                    if (charAt != '.') {
                        if (!Character.isJavaIdentifierPart(charAt)) {
                            obj4 = null;
                            if (obj4 == null) {
                                obj = null;
                                break;
                            }
                        }
                    }
                    obj4 = 1;
                    if (obj4 == null) {
                        obj = null;
                        break;
                    }
                }
                obj = 1;
                if (obj != null) {
                    if (obj2.length() > 0) {
                        obj3 = 1;
                    }
                    if (obj3 != null) {
                        linkedHashSet.add(obj2);
                    }
                } else {
                    bufferedReader = new StringBuilder();
                    bufferedReader.append("Illegal service provider class name: ");
                    bufferedReader.append(obj2);
                    throw new IllegalArgumentException(bufferedReader.toString().toString());
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }
}
