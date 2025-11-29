package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

@GwtIncompatible
/* loaded from: classes.dex */
public class FinalizableReferenceQueue implements Closeable {

    /* renamed from: a */
    public static final Logger f24413a = Logger.getLogger(FinalizableReferenceQueue.class.getName());

    /* renamed from: b */
    public static final Method f24414b = m19091a(m19090a(new SystemLoader(), new DecoupledLoader(), new DirectLoader()));

    /* renamed from: c */
    public final ReferenceQueue<Object> f24415c = new ReferenceQueue<>();

    /* renamed from: d */
    public final PhantomReference<Object> f24416d = new PhantomReference<>(this, this.f24415c);

    /* renamed from: e */
    public final boolean f24417e;

    /* loaded from: classes.dex */
    static class DirectLoader implements FinalizerLoader {
        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        /* renamed from: a */
        public Class<?> mo19087a() {
            try {
                return Class.forName("com.google.common.base.internal.Finalizer");
            } catch (ClassNotFoundException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface FinalizerLoader {
        /* renamed from: a */
        Class<?> mo19087a();
    }

    /* loaded from: classes.dex */
    static class SystemLoader implements FinalizerLoader {
        @VisibleForTesting

        /* renamed from: a */
        public static boolean f24418a;

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        /* renamed from: a */
        public Class<?> mo19087a() {
            if (f24418a) {
                return null;
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (systemClassLoader != null) {
                    try {
                        return systemClassLoader.loadClass("com.google.common.base.internal.Finalizer");
                    } catch (ClassNotFoundException unused) {
                    }
                }
                return null;
            } catch (SecurityException unused2) {
                FinalizableReferenceQueue.f24413a.info("Not allowed to access system class loader.");
                return null;
            }
        }
    }

    public FinalizableReferenceQueue() {
        boolean z = true;
        try {
            f24414b.invoke(null, FinalizableReference.class, this.f24415c, this.f24416d);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (Throwable th) {
            f24413a.log(Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", th);
            z = false;
        }
        this.f24417e = z;
    }

    /* renamed from: P */
    public void m19093P() {
        if (!this.f24417e) {
            while (true) {
                Reference<? extends Object> poll = this.f24415c.poll();
                if (poll != null) {
                    poll.clear();
                    try {
                        ((FinalizableReference) poll).m19094a();
                    } catch (Throwable th) {
                        f24413a.log(Level.SEVERE, "Error cleaning up after reference.", th);
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f24416d.enqueue();
        m19093P();
    }

    /* renamed from: a */
    public static Class<?> m19090a(FinalizerLoader... finalizerLoaderArr) {
        for (FinalizerLoader finalizerLoader : finalizerLoaderArr) {
            Class<?> a = finalizerLoader.mo19087a();
            if (a != null) {
                return a;
            }
        }
        throw new AssertionError();
    }

    /* loaded from: classes.dex */
    static class DecoupledLoader implements FinalizerLoader {
        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        /* renamed from: a */
        public Class<?> mo19087a() {
            try {
                return m19089a(m19088b()).loadClass("com.google.common.base.internal.Finalizer");
            } catch (Exception e) {
                FinalizableReferenceQueue.f24413a.log(Level.WARNING, "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.", (Throwable) e);
                return null;
            }
        }

        /* renamed from: b */
        public URL m19088b() throws IOException {
            String str = "com.google.common.base.internal.Finalizer".replace('.', '/') + ".class";
            URL resource = DecoupledLoader.class.getClassLoader().getResource(str);
            if (resource != null) {
                String url = resource.toString();
                if (url.endsWith(str)) {
                    return new URL(resource, url.substring(0, url.length() - str.length()));
                }
                throw new IOException("Unsupported path style: " + url);
            }
            throw new FileNotFoundException(str);
        }

        /* renamed from: a */
        public URLClassLoader m19089a(URL url) {
            return new URLClassLoader(new URL[]{url}, null);
        }
    }

    /* renamed from: a */
    public static Method m19091a(Class<?> cls) {
        try {
            return cls.getMethod("startFinalizer", Class.class, ReferenceQueue.class, PhantomReference.class);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }
}
