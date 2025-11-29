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
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.load.p243a.InputStreamRewinder;
import com.bumptech.glide.load.p245b.Engine;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p245b.p247b.MemoryCache;
import com.bumptech.glide.load.p245b.p249d.BitmapPreFiller;
import com.bumptech.glide.load.p250c.AssetUriLoader;
import com.bumptech.glide.load.p250c.ByteArrayLoader;
import com.bumptech.glide.load.p250c.ByteBufferEncoder;
import com.bumptech.glide.load.p250c.ByteBufferFileLoader;
import com.bumptech.glide.load.p250c.DataUrlLoader;
import com.bumptech.glide.load.p250c.FileLoader;
import com.bumptech.glide.load.p250c.GlideUrl;
import com.bumptech.glide.load.p250c.MediaStoreFileLoader;
import com.bumptech.glide.load.p250c.ResourceLoader;
import com.bumptech.glide.load.p250c.StreamEncoder;
import com.bumptech.glide.load.p250c.StringLoader;
import com.bumptech.glide.load.p250c.UnitModelLoader;
import com.bumptech.glide.load.p250c.UriLoader;
import com.bumptech.glide.load.p250c.UrlUriLoader;
import com.bumptech.glide.load.p250c.p251a.HttpGlideUrlLoader;
import com.bumptech.glide.load.p250c.p251a.HttpUriLoader;
import com.bumptech.glide.load.p250c.p251a.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.p250c.p251a.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.p250c.p251a.UrlLoader;
import com.bumptech.glide.load.p252d.p253a.BitmapDrawableDecoder;
import com.bumptech.glide.load.p252d.p253a.BitmapDrawableEncoder;
import com.bumptech.glide.load.p252d.p253a.BitmapEncoder;
import com.bumptech.glide.load.p252d.p253a.ByteBufferBitmapDecoder;
import com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser;
import com.bumptech.glide.load.p252d.p253a.Downsampler;
import com.bumptech.glide.load.p252d.p253a.ExifInterfaceImageHeaderParser;
import com.bumptech.glide.load.p252d.p253a.ResourceBitmapDecoder;
import com.bumptech.glide.load.p252d.p253a.StreamBitmapDecoder;
import com.bumptech.glide.load.p252d.p253a.UnitBitmapDecoder;
import com.bumptech.glide.load.p252d.p253a.VideoDecoder;
import com.bumptech.glide.load.p252d.p254b.ByteBufferRewinder;
import com.bumptech.glide.load.p252d.p255c.ResourceDrawableDecoder;
import com.bumptech.glide.load.p252d.p255c.UnitDrawableDecoder;
import com.bumptech.glide.load.p252d.p256d.FileDecoder;
import com.bumptech.glide.load.p252d.p257e.ByteBufferGifDecoder;
import com.bumptech.glide.load.p252d.p257e.GifDrawable;
import com.bumptech.glide.load.p252d.p257e.GifDrawableEncoder;
import com.bumptech.glide.load.p252d.p257e.GifFrameResourceDecoder;
import com.bumptech.glide.load.p252d.p257e.StreamGifDecoder;
import com.bumptech.glide.load.p252d.p258f.BitmapBytesTranscoder;
import com.bumptech.glide.load.p252d.p258f.BitmapDrawableTranscoder;
import com.bumptech.glide.load.p252d.p258f.DrawableBytesTranscoder;
import com.bumptech.glide.load.p252d.p258f.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.p234b.GifDecoder;
import com.bumptech.glide.p235c.GlideModule;
import com.bumptech.glide.p235c.ManifestParser;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.RequestOptions;
import com.bumptech.glide.p237e.p238a.ImageViewTargetFactory;
import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.C2726k;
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

/* renamed from: com.bumptech.glide.c */
/* loaded from: classes.dex */
public class Glide implements ComponentCallbacks2 {

    /* renamed from: a */
    private static volatile Glide f13452a;

    /* renamed from: b */
    private static volatile boolean f13453b;

    /* renamed from: c */
    private final Engine f13454c;

    /* renamed from: d */
    private final BitmapPool f13455d;

    /* renamed from: e */
    private final MemoryCache f13456e;

    /* renamed from: f */
    private final BitmapPreFiller f13457f;

    /* renamed from: g */
    private final GlideContext f13458g;

    /* renamed from: i */
    private final ArrayPool f13460i;

    /* renamed from: j */
    private final RequestManagerRetriever f13461j;

    /* renamed from: k */
    private final ConnectivityMonitorFactory f13462k;

    /* renamed from: l */
    private final List<RequestManager> f13463l = new ArrayList();

    /* renamed from: m */
    private MemoryCategory f13464m = MemoryCategory.NORMAL;

    /* renamed from: h */
    private final Registry f13459h = new Registry();

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    /* renamed from: a */
    public static Glide m11479a(Context context) {
        if (f13452a == null) {
            synchronized (Glide.class) {
                if (f13452a == null) {
                    m11467c(context);
                }
            }
        }
        return f13452a;
    }

    /* renamed from: c */
    private static void m11467c(Context context) {
        if (!f13453b) {
            f13453b = true;
            m11465d(context);
            f13453b = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* renamed from: d */
    private static void m11465d(Context context) {
        m11478a(context, new GlideBuilder());
    }

    /* renamed from: a */
    private static void m11478a(Context context, GlideBuilder dVar) {
        Context applicationContext = context.getApplicationContext();
        GeneratedAppGlideModule i = m11459i();
        List<GlideModule> emptyList = Collections.emptyList();
        if (i == null || i.m11458c()) {
            emptyList = new ManifestParser(applicationContext).m11456a();
        }
        if (i != null && !i.m11578a().isEmpty()) {
            Set<Class<?>> a = i.m11578a();
            Iterator<GlideModule> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                GlideModule next = it2.next();
                if (a.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it2.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<GlideModule> it3 = emptyList.iterator();
            while (it3.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it3.next().getClass());
            }
        }
        dVar.m11451a(i != null ? i.m11577b() : null);
        for (GlideModule cVar : emptyList) {
            cVar.mo11457a(applicationContext, dVar);
        }
        if (i != null) {
            i.mo11457a(applicationContext, dVar);
        }
        Glide a2 = dVar.m11452a(applicationContext);
        for (GlideModule cVar2 : emptyList) {
            cVar2.mo11453a(applicationContext, a2, a2.f13459h);
        }
        if (i != null) {
            i.mo11453a(applicationContext, a2, a2.f13459h);
        }
        applicationContext.registerComponentCallbacks(a2);
        f13452a = a2;
    }

    /* renamed from: i */
    private static GeneratedAppGlideModule m11459i() {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            m11472a(e);
            return null;
        } catch (InstantiationException e2) {
            m11472a(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            m11472a(e3);
            return null;
        } catch (InvocationTargetException e4) {
            m11472a(e4);
            return null;
        }
    }

    /* renamed from: a */
    private static void m11472a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Glide(Context context, Engine kVar, MemoryCache hVar, BitmapPool eVar, ArrayPool bVar, RequestManagerRetriever kVar2, ConnectivityMonitorFactory dVar, int i, RequestOptions hVar2, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, boolean z) {
        this.f13454c = kVar;
        this.f13455d = eVar;
        this.f13460i = bVar;
        this.f13456e = hVar;
        this.f13461j = kVar2;
        this.f13462k = dVar;
        this.f13457f = new BitmapPreFiller(hVar, eVar, (DecodeFormat) hVar2.m11368r().m10479a(Downsampler.f14222a));
        Resources resources = context.getResources();
        this.f13459h.m11187a((ImageHeaderParser) new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            this.f13459h.m11187a((ImageHeaderParser) new ExifInterfaceImageHeaderParser());
        }
        List<ImageHeaderParser> a = this.f13459h.m11188a();
        Downsampler lVar = new Downsampler(a, resources.getDisplayMetrics(), eVar, bVar);
        ByteBufferGifDecoder aVar = new ByteBufferGifDecoder(context, a, eVar, bVar);
        ResourceDecoder<ParcelFileDescriptor, Bitmap> b = VideoDecoder.m10596b(eVar);
        ByteBufferBitmapDecoder fVar = new ByteBufferBitmapDecoder(lVar);
        StreamBitmapDecoder vVar = new StreamBitmapDecoder(lVar, bVar);
        ResourceDrawableDecoder eVar2 = new ResourceDrawableDecoder(context);
        ResourceLoader.C2854c cVar = new ResourceLoader.C2854c(resources);
        ResourceLoader.C2855d dVar2 = new ResourceLoader.C2855d(resources);
        ResourceLoader.C2853b bVar2 = new ResourceLoader.C2853b(resources);
        ResourceLoader.C2852a aVar2 = new ResourceLoader.C2852a(resources);
        BitmapEncoder cVar2 = new BitmapEncoder(bVar);
        BitmapBytesTranscoder aVar3 = new BitmapBytesTranscoder();
        GifDrawableBytesTranscoder dVar3 = new GifDrawableBytesTranscoder();
        ContentResolver contentResolver = context.getContentResolver();
        this.f13459h.m11184a(ByteBuffer.class, new ByteBufferEncoder()).m11184a(InputStream.class, new StreamEncoder(bVar)).m11177a("Bitmap", ByteBuffer.class, Bitmap.class, fVar).m11177a("Bitmap", InputStream.class, Bitmap.class, vVar).m11177a("Bitmap", ParcelFileDescriptor.class, Bitmap.class, b).m11177a("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m10598a(eVar)).m11182a(Bitmap.class, Bitmap.class, UnitModelLoader.C2859a.m10705a()).m11177a("Bitmap", Bitmap.class, Bitmap.class, new UnitBitmapDecoder()).m11183a(Bitmap.class, (ResourceEncoder) cVar2).m11177a("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, fVar)).m11177a("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, vVar)).m11177a("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, b)).m11183a(BitmapDrawable.class, (ResourceEncoder) new BitmapDrawableEncoder(eVar, cVar2)).m11177a("Gif", InputStream.class, GifDrawable.class, new StreamGifDecoder(a, aVar, bVar)).m11177a("Gif", ByteBuffer.class, GifDrawable.class, aVar).m11183a(GifDrawable.class, (ResourceEncoder) new GifDrawableEncoder()).m11182a(GifDecoder.class, GifDecoder.class, UnitModelLoader.C2859a.m10705a()).m11177a("Bitmap", GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(eVar)).m11180a(Uri.class, Drawable.class, eVar2).m11180a(Uri.class, Bitmap.class, new ResourceBitmapDecoder(eVar2, eVar)).m11186a((DataRewinder.AbstractC2740a<?>) new ByteBufferRewinder.C2891a()).m11182a(File.class, ByteBuffer.class, new ByteBufferFileLoader.C2825b()).m11182a(File.class, InputStream.class, new FileLoader.C2835e()).m11180a(File.class, File.class, new FileDecoder()).m11182a(File.class, ParcelFileDescriptor.class, new FileLoader.C2831b()).m11182a(File.class, File.class, UnitModelLoader.C2859a.m10705a()).m11186a((DataRewinder.AbstractC2740a<?>) new InputStreamRewinder.C2745a(bVar)).m11182a(Integer.TYPE, InputStream.class, cVar).m11182a(Integer.TYPE, ParcelFileDescriptor.class, bVar2).m11182a(Integer.class, InputStream.class, cVar).m11182a(Integer.class, ParcelFileDescriptor.class, bVar2).m11182a(Integer.class, Uri.class, dVar2).m11182a(Integer.TYPE, AssetFileDescriptor.class, aVar2).m11182a(Integer.class, AssetFileDescriptor.class, aVar2).m11182a(Integer.TYPE, Uri.class, dVar2).m11182a(String.class, InputStream.class, new DataUrlLoader.C2828c()).m11182a(Uri.class, InputStream.class, new DataUrlLoader.C2828c()).m11182a(String.class, InputStream.class, new StringLoader.C2858c()).m11182a(String.class, ParcelFileDescriptor.class, new StringLoader.C2857b()).m11182a(String.class, AssetFileDescriptor.class, new StringLoader.C2856a()).m11182a(Uri.class, InputStream.class, new HttpUriLoader.C2814a()).m11182a(Uri.class, InputStream.class, new AssetUriLoader.C2812c(context.getAssets())).m11182a(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.C2811b(context.getAssets())).m11182a(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.C2815a(context)).m11182a(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.C2816a(context)).m11182a(Uri.class, InputStream.class, new UriLoader.C2864d(contentResolver)).m11182a(Uri.class, ParcelFileDescriptor.class, new UriLoader.C2862b(contentResolver)).m11182a(Uri.class, AssetFileDescriptor.class, new UriLoader.C2861a(contentResolver)).m11182a(Uri.class, InputStream.class, new UrlUriLoader.C2865a()).m11182a(URL.class, InputStream.class, new UrlLoader.C2817a()).m11182a(Uri.class, File.class, new MediaStoreFileLoader.C2841a(context)).m11182a(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.C2813a()).m11182a(byte[].class, ByteBuffer.class, new ByteArrayLoader.C2818a()).m11182a(byte[].class, InputStream.class, new ByteArrayLoader.C2822d()).m11182a(Uri.class, Uri.class, UnitModelLoader.C2859a.m10705a()).m11182a(Drawable.class, Drawable.class, UnitModelLoader.C2859a.m10705a()).m11180a(Drawable.class, Drawable.class, new UnitDrawableDecoder()).m11181a(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(resources)).m11181a(Bitmap.class, byte[].class, aVar3).m11181a(Drawable.class, byte[].class, new DrawableBytesTranscoder(eVar, aVar3, dVar3)).m11181a(GifDrawable.class, byte[].class, dVar3);
        this.f13458g = new GlideContext(context, bVar, this.f13459h, new ImageViewTargetFactory(), hVar2, map, list, kVar, z, i);
    }

    /* renamed from: a */
    public BitmapPool m11482a() {
        return this.f13455d;
    }

    /* renamed from: b */
    public ArrayPool m11471b() {
        return this.f13460i;
    }

    /* renamed from: c */
    public Context m11468c() {
        return this.f13458g.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public ConnectivityMonitorFactory m11466d() {
        return this.f13462k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public GlideContext m11464e() {
        return this.f13458g;
    }

    /* renamed from: f */
    public void m11462f() {
        C2726k.m11209a();
        this.f13456e.m10974a();
        this.f13455d.mo11021a();
        this.f13460i.mo11040a();
    }

    /* renamed from: a */
    public void m11481a(int i) {
        C2726k.m11209a();
        this.f13456e.mo10973a(i);
        this.f13455d.mo11020a(i);
        this.f13460i.mo11039a(i);
    }

    /* renamed from: g */
    public RequestManagerRetriever m11461g() {
        return this.f13461j;
    }

    /* renamed from: e */
    private static RequestManagerRetriever m11463e(Context context) {
        C2725j.m11213a(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m11479a(context).m11461g();
    }

    /* renamed from: b */
    public static RequestManager m11470b(Context context) {
        return m11463e(context).m10438a(context);
    }

    /* renamed from: a */
    public static RequestManager m11480a(Activity activity) {
        return m11463e(activity).m10442a(activity);
    }

    /* renamed from: a */
    public static RequestManager m11477a(FragmentActivity fragmentActivity) {
        return m11463e(fragmentActivity).m10435a(fragmentActivity);
    }

    /* renamed from: a */
    public static RequestManager m11476a(Fragment fVar) {
        return m11463e(fVar.getActivity()).m10434a(fVar);
    }

    /* renamed from: a */
    public static RequestManager m11475a(View view) {
        return m11463e(view.getContext()).m10432a(view);
    }

    /* renamed from: h */
    public Registry m11460h() {
        return this.f13459h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m11474a(Target<?> hVar) {
        synchronized (this.f13463l) {
            for (RequestManager jVar : this.f13463l) {
                if (jVar.m11130b(hVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11473a(RequestManager jVar) {
        synchronized (this.f13463l) {
            if (!this.f13463l.contains(jVar)) {
                this.f13463l.add(jVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m11469b(RequestManager jVar) {
        synchronized (this.f13463l) {
            if (this.f13463l.contains(jVar)) {
                this.f13463l.remove(jVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m11481a(i);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m11462f();
    }
}
