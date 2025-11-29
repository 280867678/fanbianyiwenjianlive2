package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.a0.j;
import com.bumptech.glide.load.engine.c0.d;
import com.bumptech.glide.load.engine.k;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.j.e;
import com.bumptech.glide.load.j.k;
import com.bumptech.glide.load.j.m;
import com.bumptech.glide.load.k.a;
import com.bumptech.glide.load.k.b;
import com.bumptech.glide.load.k.d;
import com.bumptech.glide.load.k.e;
import com.bumptech.glide.load.k.f;
import com.bumptech.glide.load.k.k;
import com.bumptech.glide.load.k.s;
import com.bumptech.glide.load.k.t;
import com.bumptech.glide.load.k.u;
import com.bumptech.glide.load.k.v;
import com.bumptech.glide.load.k.w;
import com.bumptech.glide.load.k.x;
import com.bumptech.glide.load.k.y.b;
import com.bumptech.glide.load.k.y.c;
import com.bumptech.glide.load.k.y.d;
import com.bumptech.glide.load.k.y.e;
import com.bumptech.glide.load.k.y.f;
import com.bumptech.glide.load.k.y.g;
import com.bumptech.glide.load.l.d.a;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.bitmap.d0;
import com.bumptech.glide.load.resource.bitmap.f0;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.r;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.load.resource.bitmap.y;
import com.bumptech.glide.manager.d;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.util.l;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Glide.java */
/* loaded from: classes.dex */
public class c implements ComponentCallbacks2 {
    private static final String A0 = "image_manager_disk_cache";
    private static final String B0 = "Glide";
    private static volatile c C0;
    private static volatile boolean D0;
    private final k o0;
    private final e p0;
    private final j q0;
    private final e r0;
    private final b t0;
    private final com.bumptech.glide.manager.k u0;
    private final d v0;
    private final a x0;
    @Nullable
    @GuardedBy("this")
    private com.bumptech.glide.load.engine.c0.b z0;
    private final List<i> w0 = new ArrayList();
    private MemoryCategory y0 = MemoryCategory.NORMAL;
    private final Registry s0 = new Registry();

    /* compiled from: Glide.java */
    /* loaded from: classes.dex */
    public interface a {
        @NonNull
        g a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(@NonNull Context context, @NonNull k kVar, @NonNull j jVar, @NonNull e eVar, @NonNull b bVar, @NonNull com.bumptech.glide.manager.k kVar2, @NonNull d dVar, int i, @NonNull a aVar, @NonNull Map<Class<?>, j<?, ?>> map, @NonNull List<f<Object>> list, boolean z, boolean z2) {
        com.bumptech.glide.load.g gVar;
        com.bumptech.glide.load.g gVar2;
        Object obj;
        this.o0 = kVar;
        this.p0 = eVar;
        this.t0 = bVar;
        this.q0 = jVar;
        this.u0 = kVar2;
        this.v0 = dVar;
        this.x0 = aVar;
        Resources resources = context.getResources();
        this.s0.a((ImageHeaderParser) new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            this.s0.a((ImageHeaderParser) new r());
        }
        List<ImageHeaderParser> a2 = this.s0.a();
        com.bumptech.glide.load.l.g.a aVar2 = new com.bumptech.glide.load.l.g.a(context, a2, eVar, bVar);
        com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> c2 = h0.c(eVar);
        o oVar = new o(this.s0.a(), resources.getDisplayMetrics(), eVar, bVar);
        if (!z2 || Build.VERSION.SDK_INT < 28) {
            gVar = new com.bumptech.glide.load.resource.bitmap.j(oVar);
            gVar2 = new d0(oVar, bVar);
        } else {
            gVar2 = new w();
            gVar = new com.bumptech.glide.load.resource.bitmap.k();
        }
        com.bumptech.glide.load.l.e.e eVar2 = new com.bumptech.glide.load.l.e.e(context);
        s.c cVar = new s.c(resources);
        s.d dVar2 = new s.d(resources);
        s.b bVar2 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        com.bumptech.glide.load.resource.bitmap.e eVar3 = new com.bumptech.glide.load.resource.bitmap.e(bVar);
        com.bumptech.glide.load.l.h.a aVar4 = new com.bumptech.glide.load.l.h.a();
        com.bumptech.glide.load.l.h.d dVar3 = new com.bumptech.glide.load.l.h.d();
        ContentResolver contentResolver = context.getContentResolver();
        this.s0.a(ByteBuffer.class, new com.bumptech.glide.load.k.c()).a(InputStream.class, new t(bVar)).a(Registry.l, ByteBuffer.class, Bitmap.class, gVar).a(Registry.l, InputStream.class, Bitmap.class, gVar2);
        if (m.c()) {
            obj = GifDecoder.class;
            this.s0.a(Registry.l, ParcelFileDescriptor.class, Bitmap.class, new y(oVar));
        } else {
            obj = GifDecoder.class;
        }
        this.s0.a(Registry.l, ParcelFileDescriptor.class, Bitmap.class, c2).a(Registry.l, AssetFileDescriptor.class, Bitmap.class, h0.a(eVar)).a(Bitmap.class, Bitmap.class, v.a.b()).a(Registry.l, Bitmap.class, Bitmap.class, new f0()).a(Bitmap.class, (h) eVar3).a(Registry.m, ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVar)).a(Registry.m, InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVar2)).a(Registry.m, ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, c2)).a(BitmapDrawable.class, (h) new com.bumptech.glide.load.resource.bitmap.b(eVar, eVar3)).a(Registry.k, InputStream.class, com.bumptech.glide.load.l.g.c.class, new com.bumptech.glide.load.l.g.j(a2, aVar2, bVar)).a(Registry.k, ByteBuffer.class, com.bumptech.glide.load.l.g.c.class, aVar2).a(com.bumptech.glide.load.l.g.c.class, (h) new com.bumptech.glide.load.l.g.d()).a((Class) obj, (Class) obj, (com.bumptech.glide.load.k.o) v.a.b()).a(Registry.l, obj, Bitmap.class, new com.bumptech.glide.load.l.g.h(eVar)).a(Uri.class, Drawable.class, eVar2).a(Uri.class, Bitmap.class, new a0(eVar2, eVar)).a((e.a<?>) new a.C0155a()).a(File.class, ByteBuffer.class, new d.b()).a(File.class, InputStream.class, new f.e()).a(File.class, File.class, new com.bumptech.glide.load.l.f.a()).a(File.class, ParcelFileDescriptor.class, new f.b()).a(File.class, File.class, v.a.b()).a((e.a<?>) new k.a(bVar));
        if (m.c()) {
            this.s0.a((e.a<?>) new m.a());
        }
        this.s0.a(Integer.TYPE, InputStream.class, cVar).a(Integer.TYPE, ParcelFileDescriptor.class, bVar2).a(Integer.class, InputStream.class, cVar).a(Integer.class, ParcelFileDescriptor.class, bVar2).a(Integer.class, Uri.class, dVar2).a(Integer.TYPE, AssetFileDescriptor.class, aVar3).a(Integer.class, AssetFileDescriptor.class, aVar3).a(Integer.TYPE, Uri.class, dVar2).a(String.class, InputStream.class, new e.c()).a(Uri.class, InputStream.class, new e.c()).a(String.class, InputStream.class, new u.c()).a(String.class, ParcelFileDescriptor.class, new u.b()).a(String.class, AssetFileDescriptor.class, new u.a()).a(Uri.class, InputStream.class, new c.a()).a(Uri.class, InputStream.class, new a.c(context.getAssets())).a(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets())).a(Uri.class, InputStream.class, new d.a(context)).a(Uri.class, InputStream.class, new e.a(context));
        if (Build.VERSION.SDK_INT >= 29) {
            this.s0.a(Uri.class, InputStream.class, new f.c(context));
            this.s0.a(Uri.class, ParcelFileDescriptor.class, new f.b(context));
        }
        this.s0.a(Uri.class, InputStream.class, new w.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver)).a(Uri.class, InputStream.class, new x.a()).a(URL.class, InputStream.class, new g.a()).a(Uri.class, File.class, new k.a(context)).a(com.bumptech.glide.load.k.g.class, InputStream.class, new b.a()).a(byte[].class, ByteBuffer.class, new b.a()).a(byte[].class, InputStream.class, new b.d()).a(Uri.class, Uri.class, v.a.b()).a(Drawable.class, Drawable.class, v.a.b()).a(Drawable.class, Drawable.class, new com.bumptech.glide.load.l.e.f()).a(Bitmap.class, BitmapDrawable.class, new com.bumptech.glide.load.l.h.b(resources)).a(Bitmap.class, byte[].class, aVar4).a(Drawable.class, byte[].class, new com.bumptech.glide.load.l.h.c(eVar, aVar4, dVar3)).a(com.bumptech.glide.load.l.g.c.class, byte[].class, dVar3);
        if (Build.VERSION.SDK_INT >= 23) {
            com.bumptech.glide.load.g<ByteBuffer, Bitmap> b2 = h0.b(eVar);
            this.s0.a(ByteBuffer.class, Bitmap.class, b2);
            this.s0.a(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, b2));
        }
        this.r0 = new e(context, bVar, this.s0, new com.bumptech.glide.request.k.k(), aVar, map, list, kVar, z, i);
    }

    @Nullable
    public static File a(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(B0, 6)) {
            Log.e(B0, "default disk cache dir is null");
        }
        return null;
    }

    @GuardedBy("Glide.class")
    private static void b(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        a(context, new d(), generatedAppGlideModule);
    }

    @Nullable
    public static File c(@NonNull Context context) {
        return a(context, "image_manager_disk_cache");
    }

    @VisibleForTesting
    public static synchronized void j() {
        synchronized (c.class) {
            if (C0 != null) {
                C0.f().getApplicationContext().unregisterComponentCallbacks(C0);
                C0.o0.b();
            }
            C0 = null;
        }
    }

    @NonNull
    public com.bumptech.glide.load.engine.z.e d() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.manager.d e() {
        return this.v0;
    }

    @NonNull
    public Context f() {
        return this.r0.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public e g() {
        return this.r0;
    }

    @NonNull
    public Registry h() {
        return this.s0;
    }

    @NonNull
    public com.bumptech.glide.manager.k i() {
        return this.u0;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        a(i);
    }

    @Nullable
    private static GeneratedAppGlideModule b(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable(B0, 5)) {
                Log.w(B0, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            a(e);
            return null;
        } catch (InstantiationException e2) {
            a(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            a(e3);
            return null;
        } catch (InvocationTargetException e4) {
            a(e4);
            return null;
        }
    }

    @NonNull
    private static com.bumptech.glide.manager.k d(@Nullable Context context) {
        com.bumptech.glide.util.k.a(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).i();
    }

    @NonNull
    public static i e(@NonNull Context context) {
        return d(context).a(context);
    }

    @NonNull
    public com.bumptech.glide.load.engine.z.b c() {
        return this.t0;
    }

    @NonNull
    public static c a(@NonNull Context context) {
        if (C0 == null) {
            GeneratedAppGlideModule b2 = b(context.getApplicationContext());
            synchronized (c.class) {
                if (C0 == null) {
                    a(context, b2);
                }
            }
        }
        return C0;
    }

    public void b() {
        l.b();
        this.q0.a();
        this.p0.a();
        this.t0.a();
    }

    @GuardedBy("Glide.class")
    private static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!D0) {
            D0 = true;
            b(context, generatedAppGlideModule);
            D0 = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(i iVar) {
        synchronized (this.w0) {
            if (this.w0.contains(iVar)) {
                this.w0.remove(iVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @VisibleForTesting
    @Deprecated
    public static synchronized void a(c cVar) {
        synchronized (c.class) {
            if (C0 != null) {
                j();
            }
            C0 = cVar;
        }
    }

    @VisibleForTesting
    public static void a(@NonNull Context context, @NonNull d dVar) {
        GeneratedAppGlideModule b2 = b(context);
        synchronized (c.class) {
            if (C0 != null) {
                j();
            }
            a(context, dVar, b2);
        }
    }

    @GuardedBy("Glide.class")
    private static void a(@NonNull Context context, @NonNull d dVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<com.bumptech.glide.l.c> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.a()) {
            emptyList = new com.bumptech.glide.l.e(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.b().isEmpty()) {
            Set<Class<?>> b2 = generatedAppGlideModule.b();
            Iterator<com.bumptech.glide.l.c> it = emptyList.iterator();
            while (it.hasNext()) {
                com.bumptech.glide.l.c next = it.next();
                if (b2.contains(next.getClass())) {
                    if (Log.isLoggable(B0, 3)) {
                        Log.d(B0, "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable(B0, 3)) {
            Iterator<com.bumptech.glide.l.c> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d(B0, "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.a(generatedAppGlideModule != null ? generatedAppGlideModule.c() : null);
        for (com.bumptech.glide.l.c cVar : emptyList) {
            cVar.a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, dVar);
        }
        c a2 = dVar.a(applicationContext);
        for (com.bumptech.glide.l.c cVar2 : emptyList) {
            try {
                cVar2.a(applicationContext, a2, a2.s0);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + cVar2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, a2, a2.s0);
        }
        applicationContext.registerComponentCallbacks(a2);
        C0 = a2;
    }

    private static void a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public synchronized void a(@NonNull d.a... aVarArr) {
        if (this.z0 == null) {
            this.z0 = new com.bumptech.glide.load.engine.c0.b(this.q0, this.p0, (DecodeFormat) this.x0.a().q().a(o.g));
        }
        this.z0.a(aVarArr);
    }

    public void a(int i) {
        l.b();
        for (i iVar : this.w0) {
            iVar.onTrimMemory(i);
        }
        this.q0.a(i);
        this.p0.a(i);
        this.t0.a(i);
    }

    public void a() {
        l.a();
        this.o0.a();
    }

    @NonNull
    public MemoryCategory a(@NonNull MemoryCategory memoryCategory) {
        l.b();
        this.q0.a(memoryCategory.getMultiplier());
        this.p0.a(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.y0;
        this.y0 = memoryCategory;
        return memoryCategory2;
    }

    @NonNull
    public static i a(@NonNull Activity activity) {
        return d(activity).a(activity);
    }

    @NonNull
    public static i a(@NonNull FragmentActivity fragmentActivity) {
        return d(fragmentActivity).a(fragmentActivity);
    }

    @NonNull
    public static i a(@NonNull Fragment fragment) {
        return d(fragment.getContext()).a(fragment);
    }

    @NonNull
    @Deprecated
    public static i a(@NonNull android.app.Fragment fragment) {
        return d(fragment.getActivity()).a(fragment);
    }

    @NonNull
    public static i a(@NonNull View view) {
        return d(view.getContext()).a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(@NonNull p<?> pVar) {
        synchronized (this.w0) {
            for (i iVar : this.w0) {
                if (iVar.b(pVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(i iVar) {
        synchronized (this.w0) {
            if (!this.w0.contains(iVar)) {
                this.w0.add(iVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }
}
