package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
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
import android.os.ParcelFileDescriptor;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import android.view.View;
import com.stub.StubApp;
import d.b.a.q.f;
import d.b.a.q.o.e;
import d.b.a.q.o.k;
import d.b.a.q.p.c0.b;
import d.b.a.q.p.c0.d;
import d.b.a.q.p.j;
import d.b.a.q.p.z.e;
import d.b.a.q.q.a;
import d.b.a.q.q.b;
import d.b.a.q.q.d;
import d.b.a.q.q.e;
import d.b.a.q.q.f;
import d.b.a.q.q.k;
import d.b.a.q.q.s;
import d.b.a.q.q.t;
import d.b.a.q.q.u;
import d.b.a.q.q.v;
import d.b.a.q.q.w;
import d.b.a.q.q.x;
import d.b.a.q.q.y.b;
import d.b.a.q.q.y.c;
import d.b.a.q.q.y.d;
import d.b.a.q.q.y.e;
import d.b.a.q.q.y.f;
import d.b.a.q.r.c.b0;
import d.b.a.q.r.c.i;
import d.b.a.q.r.c.m;
import d.b.a.q.r.c.o;
import d.b.a.q.r.c.x;
import d.b.a.q.r.c.z;
import d.b.a.q.r.d.a;
import d.b.a.q.r.g.a;
import d.b.a.q.r.g.h;
import d.b.a.r.d;
import d.b.a.r.l;
import d.b.a.u.g;
import d.b.a.u.k.n;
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
    private static final String l = "image_manager_disk_cache";
    private static final String m = "Glide";
    private static volatile c n;
    private static volatile boolean o;

    /* renamed from: a  reason: collision with root package name */
    private final j f6232a;

    /* renamed from: b  reason: collision with root package name */
    private final e f6233b;

    /* renamed from: c  reason: collision with root package name */
    private final d.b.a.q.p.a0.j f6234c;

    /* renamed from: d  reason: collision with root package name */
    private final b f6235d;

    /* renamed from: e  reason: collision with root package name */
    private final e f6236e;

    /* renamed from: g  reason: collision with root package name */
    private final d.b.a.q.p.z.b f6238g;

    /* renamed from: h  reason: collision with root package name */
    private final l f6239h;

    /* renamed from: i  reason: collision with root package name */
    private final d f6240i;

    /* renamed from: j  reason: collision with root package name */
    private final List<l> f6241j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private g f6242k = g.NORMAL;

    /* renamed from: f  reason: collision with root package name */
    private final j f6237f = new j();

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(@g0 Context context, @g0 j jVar, @g0 d.b.a.q.p.a0.j jVar2, @g0 e eVar, @g0 d.b.a.q.p.z.b bVar, @g0 l lVar, @g0 d dVar, int i2, @g0 g gVar, @g0 Map<Class<?>, m<?, ?>> map) {
        this.f6232a = jVar;
        this.f6233b = eVar;
        this.f6238g = bVar;
        this.f6234c = jVar2;
        this.f6239h = lVar;
        this.f6240i = dVar;
        this.f6235d = new b(jVar2, eVar, (d.b.a.q.b) gVar.o().a(o.DECODE_FORMAT));
        Resources resources = context.getResources();
        this.f6237f.a((f) new m());
        o oVar = new o(this.f6237f.a(), resources.getDisplayMetrics(), eVar, bVar);
        a aVar = new a(context, this.f6237f.a(), eVar, bVar);
        d.b.a.q.l<ParcelFileDescriptor, Bitmap> b2 = b0.b(eVar);
        i iVar = new i(oVar);
        x xVar = new x(oVar, bVar);
        d.b.a.q.r.e.e eVar2 = new d.b.a.q.r.e.e(context);
        s.c cVar = new s.c(resources);
        s.d dVar2 = new s.d(resources);
        s.b bVar2 = new s.b(resources);
        s.a aVar2 = new s.a(resources);
        d.b.a.q.r.c.e eVar3 = new d.b.a.q.r.c.e(bVar);
        d.b.a.q.r.h.a aVar3 = new d.b.a.q.r.h.a();
        d.b.a.q.r.h.d dVar3 = new d.b.a.q.r.h.d();
        ContentResolver contentResolver = context.getContentResolver();
        this.f6237f.a(ByteBuffer.class, new d.b.a.q.q.c()).a(InputStream.class, new t(bVar)).a(j.BUCKET_BITMAP, ByteBuffer.class, Bitmap.class, iVar).a(j.BUCKET_BITMAP, InputStream.class, Bitmap.class, xVar).a(j.BUCKET_BITMAP, ParcelFileDescriptor.class, Bitmap.class, b2).a(j.BUCKET_BITMAP, AssetFileDescriptor.class, Bitmap.class, b0.a(eVar)).a(Bitmap.class, Bitmap.class, v.a.b()).a(j.BUCKET_BITMAP, Bitmap.class, Bitmap.class, new z()).a(Bitmap.class, (d.b.a.q.m) eVar3).a(j.BUCKET_BITMAP_DRAWABLE, ByteBuffer.class, BitmapDrawable.class, new d.b.a.q.r.c.a(resources, iVar)).a(j.BUCKET_BITMAP_DRAWABLE, InputStream.class, BitmapDrawable.class, new d.b.a.q.r.c.a(resources, xVar)).a(j.BUCKET_BITMAP_DRAWABLE, ParcelFileDescriptor.class, BitmapDrawable.class, new d.b.a.q.r.c.a(resources, b2)).a(BitmapDrawable.class, (d.b.a.q.m) new d.b.a.q.r.c.b(eVar, eVar3)).a(j.BUCKET_GIF, InputStream.class, d.b.a.q.r.g.c.class, new d.b.a.q.r.g.j(this.f6237f.a(), aVar, bVar)).a(j.BUCKET_GIF, ByteBuffer.class, d.b.a.q.r.g.c.class, aVar).a(d.b.a.q.r.g.c.class, (d.b.a.q.m) new d.b.a.q.r.g.d()).a(d.b.a.p.a.class, d.b.a.p.a.class, v.a.b()).a(j.BUCKET_BITMAP, d.b.a.p.a.class, Bitmap.class, new h(eVar)).a(Uri.class, Drawable.class, eVar2).a(Uri.class, Bitmap.class, new d.b.a.q.r.c.v(eVar2, eVar)).a((e.a<?>) new a.C0178a()).a(File.class, ByteBuffer.class, new d.b()).a(File.class, InputStream.class, new f.e()).a(File.class, File.class, new d.b.a.q.r.f.a()).a(File.class, ParcelFileDescriptor.class, new f.b()).a(File.class, File.class, v.a.b()).a((e.a<?>) new k.a(bVar)).a(Integer.TYPE, InputStream.class, cVar).a(Integer.TYPE, ParcelFileDescriptor.class, bVar2).a(Integer.class, InputStream.class, cVar).a(Integer.class, ParcelFileDescriptor.class, bVar2).a(Integer.class, Uri.class, dVar2).a(Integer.TYPE, AssetFileDescriptor.class, aVar2).a(Integer.class, AssetFileDescriptor.class, aVar2).a(Integer.TYPE, Uri.class, dVar2).a(String.class, InputStream.class, new e.c()).a(Uri.class, InputStream.class, new e.c()).a(String.class, InputStream.class, new u.c()).a(String.class, ParcelFileDescriptor.class, new u.b()).a(String.class, AssetFileDescriptor.class, new u.a()).a(Uri.class, InputStream.class, new c.a()).a(Uri.class, InputStream.class, new a.c(context.getAssets())).a(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets())).a(Uri.class, InputStream.class, new d.a(context)).a(Uri.class, InputStream.class, new e.a(context)).a(Uri.class, InputStream.class, new w.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver)).a(Uri.class, InputStream.class, new x.a()).a(URL.class, InputStream.class, new f.a()).a(Uri.class, File.class, new k.a(context)).a(d.b.a.q.q.g.class, InputStream.class, new b.a()).a(byte[].class, ByteBuffer.class, new b.a()).a(byte[].class, InputStream.class, new b.d()).a(Uri.class, Uri.class, v.a.b()).a(Drawable.class, Drawable.class, v.a.b()).a(Drawable.class, Drawable.class, new d.b.a.q.r.e.f()).a(Bitmap.class, BitmapDrawable.class, new d.b.a.q.r.h.b(resources)).a(Bitmap.class, byte[].class, aVar3).a(Drawable.class, byte[].class, new d.b.a.q.r.h.c(eVar, aVar3, dVar3)).a(d.b.a.q.r.g.c.class, byte[].class, dVar3);
        this.f6236e = new e(context, bVar, this.f6237f, new d.b.a.u.k.i(), gVar, map, jVar, i2);
    }

    @h0
    public static File a(@g0 Context context, @g0 String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(m, 6)) {
            Log.e(m, "default disk cache dir is null");
        }
        return null;
    }

    @g0
    public static c b(@g0 Context context) {
        if (n == null) {
            synchronized (c.class) {
                if (n == null) {
                    a(context);
                }
            }
        }
        return n;
    }

    @h0
    public static File c(@g0 Context context) {
        return a(context, "image_manager_disk_cache");
    }

    private static void e(@g0 Context context) {
        b(context, new d());
    }

    @h0
    private static a j() {
        try {
            return (a) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable(m, 5)) {
                Log.w(m, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e2) {
            a(e2);
            return null;
        } catch (InstantiationException e3) {
            a(e3);
            return null;
        } catch (NoSuchMethodException e4) {
            a(e4);
            return null;
        } catch (InvocationTargetException e5) {
            a(e5);
            return null;
        }
    }

    @w0
    public static synchronized void k() {
        synchronized (c.class) {
            if (n != null) {
                StubApp.getOrigApplicationContext(n.f().getApplicationContext()).unregisterComponentCallbacks(n);
                n.f6232a.b();
            }
            n = null;
        }
    }

    @g0
    public d.b.a.q.p.z.e d() {
        return this.f6233b;
    }

    @g0
    public Context f() {
        return this.f6236e.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public e g() {
        return this.f6236e;
    }

    @g0
    public j h() {
        return this.f6237f;
    }

    @g0
    public l i() {
        return this.f6239h;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        a(i2);
    }

    @g0
    private static l d(@h0 Context context) {
        d.b.a.w.j.a(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).i();
    }

    @g0
    public static l f(@g0 Context context) {
        return d(context).a(context);
    }

    @g0
    public d.b.a.q.p.z.b c() {
        return this.f6238g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d.b.a.r.d e() {
        return this.f6240i;
    }

    private static void a(@g0 Context context) {
        if (!o) {
            o = true;
            e(context);
            o = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    private static void b(@g0 Context context, @g0 d dVar) {
        Context origApplicationContext = StubApp.getOrigApplicationContext(context.getApplicationContext());
        a j2 = j();
        List<d.b.a.s.c> emptyList = Collections.emptyList();
        if (j2 == null || j2.a()) {
            emptyList = new d.b.a.s.e(origApplicationContext).a();
        }
        if (j2 != null && !j2.b().isEmpty()) {
            Set<Class<?>> b2 = j2.b();
            Iterator<d.b.a.s.c> it = emptyList.iterator();
            while (it.hasNext()) {
                d.b.a.s.c next = it.next();
                if (b2.contains(next.getClass())) {
                    if (Log.isLoggable(m, 3)) {
                        Log.d(m, "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable(m, 3)) {
            Iterator<d.b.a.s.c> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d(m, "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.a(j2 != null ? j2.c() : null);
        for (d.b.a.s.c cVar : emptyList) {
            cVar.a(origApplicationContext, dVar);
        }
        if (j2 != null) {
            j2.a(origApplicationContext, dVar);
        }
        c a2 = dVar.a(origApplicationContext);
        for (d.b.a.s.c cVar2 : emptyList) {
            cVar2.a(origApplicationContext, a2, a2.f6237f);
        }
        if (j2 != null) {
            j2.a(origApplicationContext, a2, a2.f6237f);
        }
        origApplicationContext.registerComponentCallbacks(a2);
        n = a2;
    }

    @w0
    @Deprecated
    public static synchronized void a(c cVar) {
        synchronized (c.class) {
            if (n != null) {
                k();
            }
            n = cVar;
        }
    }

    @w0
    public static synchronized void a(@g0 Context context, @g0 d dVar) {
        synchronized (c.class) {
            if (n != null) {
                k();
            }
            b(context, dVar);
        }
    }

    private static void a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public void a(@g0 d.a... aVarArr) {
        this.f6235d.a(aVarArr);
    }

    public void a(int i2) {
        d.b.a.w.l.b();
        this.f6234c.a(i2);
        this.f6233b.a(i2);
        this.f6238g.a(i2);
    }

    public void a() {
        d.b.a.w.l.a();
        this.f6232a.a();
    }

    @g0
    public g a(@g0 g gVar) {
        d.b.a.w.l.b();
        this.f6234c.a(gVar.a());
        this.f6233b.a(gVar.a());
        g gVar2 = this.f6242k;
        this.f6242k = gVar;
        return gVar2;
    }

    @g0
    public static l a(@g0 Activity activity) {
        return d(activity).a(activity);
    }

    @g0
    public static l a(@g0 FragmentActivity fragmentActivity) {
        return d(fragmentActivity).a(fragmentActivity);
    }

    @g0
    public static l a(@g0 Fragment fragment) {
        return d(fragment.b()).a(fragment);
    }

    @g0
    @Deprecated
    public static l a(@g0 android.app.Fragment fragment) {
        return d(fragment.getActivity()).a(fragment);
    }

    public void b() {
        d.b.a.w.l.b();
        this.f6234c.a();
        this.f6233b.a();
        this.f6238g.a();
    }

    @g0
    public static l a(@g0 View view) {
        return d(view.getContext()).a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(@g0 n<?> nVar) {
        synchronized (this.f6241j) {
            for (l lVar : this.f6241j) {
                if (lVar.b(nVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(l lVar) {
        synchronized (this.f6241j) {
            if (this.f6241j.contains(lVar)) {
                this.f6241j.remove(lVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(l lVar) {
        synchronized (this.f6241j) {
            if (!this.f6241j.contains(lVar)) {
                this.f6241j.add(lVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }
}
