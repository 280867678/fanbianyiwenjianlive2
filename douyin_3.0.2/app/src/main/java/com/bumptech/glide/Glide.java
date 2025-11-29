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
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.engine.p140b.MemoryCache;
import com.bumptech.glide.load.engine.p142d.BitmapPreFiller;
import com.bumptech.glide.load.engine.p142d.PreFillType;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.load.p135a.InputStreamRewinder;
import com.bumptech.glide.load.p135a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p137b.AssetUriLoader;
import com.bumptech.glide.load.p137b.ByteArrayLoader;
import com.bumptech.glide.load.p137b.ByteBufferEncoder;
import com.bumptech.glide.load.p137b.ByteBufferFileLoader;
import com.bumptech.glide.load.p137b.DataUrlLoader;
import com.bumptech.glide.load.p137b.FileLoader;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.load.p137b.MediaStoreFileLoader;
import com.bumptech.glide.load.p137b.ResourceLoader;
import com.bumptech.glide.load.p137b.StreamEncoder;
import com.bumptech.glide.load.p137b.StringLoader;
import com.bumptech.glide.load.p137b.UnitModelLoader;
import com.bumptech.glide.load.p137b.UriLoader;
import com.bumptech.glide.load.p137b.UrlUriLoader;
import com.bumptech.glide.load.p137b.p138a.HttpGlideUrlLoader;
import com.bumptech.glide.load.p137b.p138a.HttpUriLoader;
import com.bumptech.glide.load.p137b.p138a.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.p137b.p138a.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.p137b.p138a.QMediaStoreUriLoader;
import com.bumptech.glide.load.p137b.p138a.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableEncoder;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ExifInterfaceImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.InputStreamBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.ParcelFileDescriptorBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ResourceBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.StreamBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.UnitBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.p143a.ByteBufferRewinder;
import com.bumptech.glide.load.resource.p144b.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.p144b.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.p145c.FileDecoder;
import com.bumptech.glide.load.resource.p146d.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
import com.bumptech.glide.load.resource.p146d.GifDrawableEncoder;
import com.bumptech.glide.load.resource.p146d.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.p146d.StreamGifDecoder;
import com.bumptech.glide.load.resource.p147e.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.p147e.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.p147e.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.p147e.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.p132b.GlideModule;
import com.bumptech.glide.p132b.ManifestParser;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p148a.ImageViewTargetFactory;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;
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
    private static final String f11236a = "image_manager_disk_cache";

    /* renamed from: b */
    private static final String f11237b = "Glide";

    /* renamed from: c */
    private static volatile Glide f11238c;

    /* renamed from: d */
    private static volatile boolean f11239d;

    /* renamed from: e */
    private final Engine f11240e;

    /* renamed from: f */
    private final BitmapPool f11241f;

    /* renamed from: g */
    private final MemoryCache f11242g;

    /* renamed from: h */
    private final GlideContext f11243h;

    /* renamed from: j */
    private final ArrayPool f11245j;

    /* renamed from: k */
    private final RequestManagerRetriever f11246k;

    /* renamed from: l */
    private final ConnectivityMonitorFactory f11247l;

    /* renamed from: n */
    private final AbstractC1742a f11249n;
    @Nullable
    @GuardedBy("this")

    /* renamed from: p */
    private BitmapPreFiller f11251p;

    /* renamed from: m */
    private final List<RequestManager> f11248m = new ArrayList();

    /* renamed from: o */
    private MemoryCategory f11250o = MemoryCategory.NORMAL;

    /* renamed from: i */
    private final Registry f11244i = new Registry();

    /* compiled from: Glide.java */
    /* renamed from: com.bumptech.glide.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1742a {
        @NonNull
        /* renamed from: a */
        RequestOptions mo25447a();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Nullable
    /* renamed from: a */
    public static File m25522a(@NonNull Context context) {
        return m25518a(context, "image_manager_disk_cache");
    }

    @Nullable
    /* renamed from: a */
    public static File m25518a(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(f11237b, 6)) {
            Log.e(f11237b, "default disk cache dir is null");
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public static Glide m25507b(@NonNull Context context) {
        if (f11238c == null) {
            GeneratedAppGlideModule d = m25501d(context.getApplicationContext());
            synchronized (Glide.class) {
                if (f11238c == null) {
                    m25521a(context, d);
                }
            }
        }
        return f11238c;
    }

    @GuardedBy("Glide.class")
    /* renamed from: a */
    private static void m25521a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f11239d) {
            f11239d = true;
            m25506b(context, generatedAppGlideModule);
            f11239d = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @VisibleForTesting
    @Deprecated
    /* renamed from: a */
    public static synchronized void m25513a(Glide cVar) {
        synchronized (Glide.class) {
            if (f11238c != null) {
                m25526a();
            }
            f11238c = cVar;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m25520a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        GeneratedAppGlideModule d = m25501d(context);
        synchronized (Glide.class) {
            if (f11238c != null) {
                m25526a();
            }
            m25519a(context, dVar, d);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static synchronized void m25526a() {
        synchronized (Glide.class) {
            if (f11238c != null) {
                f11238c.m25502d().getApplicationContext().unregisterComponentCallbacks(f11238c);
                f11238c.f11240e.m24868b();
            }
            f11238c = null;
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: b */
    private static void m25506b(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        m25519a(context, new GlideBuilder(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    /* renamed from: a */
    private static void m25519a(@NonNull Context context, @NonNull GlideBuilder dVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<GlideModule> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo9656c()) {
            emptyList = new ManifestParser(applicationContext).m25529a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo25632a().isEmpty()) {
            Set<Class<?>> a = generatedAppGlideModule.mo25632a();
            Iterator<GlideModule> it = emptyList.iterator();
            while (it.hasNext()) {
                GlideModule next = it.next();
                if (a.contains(next.getClass())) {
                    if (Log.isLoggable(f11237b, 3)) {
                        Log.d(f11237b, "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable(f11237b, 3)) {
            Iterator<GlideModule> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d(f11237b, "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.m25457a(generatedAppGlideModule != null ? generatedAppGlideModule.mo25631b() : null);
        for (GlideModule cVar : emptyList) {
            cVar.mo9657a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo9657a(applicationContext, dVar);
        }
        Glide a2 = dVar.m25468a(applicationContext);
        for (GlideModule cVar2 : emptyList) {
            try {
                cVar2.mo9658a(applicationContext, a2, a2.f11244i);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + cVar2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo9658a(applicationContext, a2, a2.f11244i);
        }
        applicationContext.registerComponentCallbacks(a2);
        f11238c = a2;
    }

    @Nullable
    /* renamed from: d */
    private static GeneratedAppGlideModule m25501d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable(f11237b, 5)) {
                Log.w(f11237b, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            m25510a(e);
            return null;
        } catch (InstantiationException e2) {
            m25510a(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            m25510a(e3);
            return null;
        } catch (InvocationTargetException e4) {
            m25510a(e4);
            return null;
        }
    }

    /* renamed from: a */
    private static void m25510a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Glide(@NonNull Context context, @NonNull Engine kVar, @NonNull MemoryCache jVar, @NonNull BitmapPool eVar, @NonNull ArrayPool bVar, @NonNull RequestManagerRetriever kVar2, @NonNull ConnectivityMonitorFactory dVar, int i, @NonNull AbstractC1742a aVar, @NonNull Map<Class<?>, TransitionOptions<?, ?>> map, @NonNull List<RequestListener<Object>> list, boolean z, boolean z2) {
        ResourceDecoder gVar;
        ResourceDecoder gVar2;
        ResourceDrawableDecoder eVar2;
        this.f11240e = kVar;
        this.f11241f = eVar;
        this.f11245j = bVar;
        this.f11242g = jVar;
        this.f11246k = kVar2;
        this.f11247l = dVar;
        this.f11249n = aVar;
        Resources resources = context.getResources();
        this.f11244i.m25628a((ImageHeaderParser) new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            this.f11244i.m25628a((ImageHeaderParser) new ExifInterfaceImageHeaderParser());
        }
        List<ImageHeaderParser> a = this.f11244i.m25629a();
        ByteBufferGifDecoder aVar2 = new ByteBufferGifDecoder(context, a, eVar, bVar);
        ResourceDecoder<ParcelFileDescriptor, Bitmap> b = VideoDecoder.m24703b(eVar);
        Downsampler oVar = new Downsampler(this.f11244i.m25629a(), resources.getDisplayMetrics(), eVar, bVar);
        if (!z2 || Build.VERSION.SDK_INT < 28) {
            gVar = new ByteBufferBitmapDecoder(oVar);
            gVar2 = new StreamBitmapDecoder(oVar, bVar);
        } else {
            gVar2 = new InputStreamBitmapImageDecoderResourceDecoder();
            gVar = new ByteBufferBitmapImageDecoderResourceDecoder();
        }
        ResourceDrawableDecoder eVar3 = new ResourceDrawableDecoder(context);
        ResourceLoader.C1823c cVar = new ResourceLoader.C1823c(resources);
        ResourceLoader.C1824d dVar2 = new ResourceLoader.C1824d(resources);
        ResourceLoader.C1822b bVar2 = new ResourceLoader.C1822b(resources);
        ResourceLoader.C1821a aVar3 = new ResourceLoader.C1821a(resources);
        BitmapEncoder eVar4 = new BitmapEncoder(bVar);
        BitmapBytesTranscoder aVar4 = new BitmapBytesTranscoder();
        GifDrawableBytesTranscoder dVar3 = new GifDrawableBytesTranscoder();
        ContentResolver contentResolver = context.getContentResolver();
        this.f11244i.m25615b(ByteBuffer.class, new ByteBufferEncoder()).m25615b(InputStream.class, new StreamEncoder(bVar)).m25618a(Registry.f11167b, ByteBuffer.class, Bitmap.class, gVar).m25618a(Registry.f11167b, InputStream.class, Bitmap.class, gVar2);
        if (ParcelFileDescriptorRewinder.m25288c()) {
            eVar2 = eVar3;
            this.f11244i.m25618a(Registry.f11167b, ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(oVar));
        } else {
            eVar2 = eVar3;
        }
        this.f11244i.m25618a(Registry.f11167b, ParcelFileDescriptor.class, Bitmap.class, b).m25618a(Registry.f11167b, AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m24705a(eVar)).m25623a(Bitmap.class, Bitmap.class, UnitModelLoader.C1828a.m25151b()).m25618a(Registry.f11167b, Bitmap.class, Bitmap.class, new UnitBitmapDecoder()).m25614b(Bitmap.class, (ResourceEncoder) eVar4).m25618a(Registry.f11168c, ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, gVar)).m25618a(Registry.f11168c, InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, gVar2)).m25618a(Registry.f11168c, ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, b)).m25614b(BitmapDrawable.class, (ResourceEncoder) new BitmapDrawableEncoder(eVar, eVar4)).m25618a(Registry.f11166a, InputStream.class, GifDrawable.class, new StreamGifDecoder(a, aVar2, bVar)).m25618a(Registry.f11166a, ByteBuffer.class, GifDrawable.class, aVar2).m25614b(GifDrawable.class, (ResourceEncoder) new GifDrawableEncoder()).m25623a(GifDecoder.class, GifDecoder.class, UnitModelLoader.C1828a.m25151b()).m25618a(Registry.f11167b, GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(eVar)).m25622a(Uri.class, Drawable.class, eVar2).m25622a(Uri.class, Bitmap.class, new ResourceBitmapDecoder(eVar2, eVar)).m25627a((DataRewinder.AbstractC1761a<?>) new ByteBufferRewinder.C1918a()).m25623a(File.class, ByteBuffer.class, new ByteBufferFileLoader.C1795b()).m25623a(File.class, InputStream.class, new FileLoader.C1805e()).m25622a(File.class, File.class, new FileDecoder()).m25623a(File.class, ParcelFileDescriptor.class, new FileLoader.C1801b()).m25623a(File.class, File.class, UnitModelLoader.C1828a.m25151b()).m25627a((DataRewinder.AbstractC1761a<?>) new InputStreamRewinder.C1766a(bVar));
        if (ParcelFileDescriptorRewinder.m25288c()) {
            this.f11244i.m25627a((DataRewinder.AbstractC1761a<?>) new ParcelFileDescriptorRewinder.C1767a());
        }
        this.f11244i.m25623a(Integer.TYPE, InputStream.class, cVar).m25623a(Integer.TYPE, ParcelFileDescriptor.class, bVar2).m25623a(Integer.class, InputStream.class, cVar).m25623a(Integer.class, ParcelFileDescriptor.class, bVar2).m25623a(Integer.class, Uri.class, dVar2).m25623a(Integer.TYPE, AssetFileDescriptor.class, aVar3).m25623a(Integer.class, AssetFileDescriptor.class, aVar3).m25623a(Integer.TYPE, Uri.class, dVar2).m25623a(String.class, InputStream.class, new DataUrlLoader.C1798c()).m25623a(Uri.class, InputStream.class, new DataUrlLoader.C1798c()).m25623a(String.class, InputStream.class, new StringLoader.C1827c()).m25623a(String.class, ParcelFileDescriptor.class, new StringLoader.C1826b()).m25623a(String.class, AssetFileDescriptor.class, new StringLoader.C1825a()).m25623a(Uri.class, InputStream.class, new HttpUriLoader.C1780a()).m25623a(Uri.class, InputStream.class, new AssetUriLoader.C1778c(context.getAssets())).m25623a(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.C1777b(context.getAssets())).m25623a(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.C1781a(context)).m25623a(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.C1782a(context));
        if (Build.VERSION.SDK_INT >= 29) {
            this.f11244i.m25623a(Uri.class, InputStream.class, new QMediaStoreUriLoader.C1785c(context));
            this.f11244i.m25623a(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.C1784b(context));
        }
        this.f11244i.m25623a(Uri.class, InputStream.class, new UriLoader.C1833d(contentResolver)).m25623a(Uri.class, ParcelFileDescriptor.class, new UriLoader.C1831b(contentResolver)).m25623a(Uri.class, AssetFileDescriptor.class, new UriLoader.C1830a(contentResolver)).m25623a(Uri.class, InputStream.class, new UrlUriLoader.C1834a()).m25623a(URL.class, InputStream.class, new UrlLoader.C1787a()).m25623a(Uri.class, File.class, new MediaStoreFileLoader.C1810a(context)).m25623a(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.C1779a()).m25623a(byte[].class, ByteBuffer.class, new ByteArrayLoader.C1788a()).m25623a(byte[].class, InputStream.class, new ByteArrayLoader.C1792d()).m25623a(Uri.class, Uri.class, UnitModelLoader.C1828a.m25151b()).m25623a(Drawable.class, Drawable.class, UnitModelLoader.C1828a.m25151b()).m25622a(Drawable.class, Drawable.class, new UnitDrawableDecoder()).m25621a(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(resources)).m25621a(Bitmap.class, byte[].class, aVar4).m25621a(Drawable.class, byte[].class, new DrawableBytesTranscoder(eVar, aVar4, dVar3)).m25621a(GifDrawable.class, byte[].class, dVar3);
        if (Build.VERSION.SDK_INT >= 23) {
            ResourceDecoder<ByteBuffer, Bitmap> c = VideoDecoder.m24702c(eVar);
            this.f11244i.m25622a(ByteBuffer.class, Bitmap.class, c);
            this.f11244i.m25622a(ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, c));
        }
        this.f11243h = new GlideContext(context, bVar, this.f11244i, new ImageViewTargetFactory(), aVar, map, list, kVar, z, i);
    }

    @NonNull
    /* renamed from: b */
    public BitmapPool m25508b() {
        return this.f11241f;
    }

    @NonNull
    /* renamed from: c */
    public ArrayPool m25504c() {
        return this.f11245j;
    }

    @NonNull
    /* renamed from: d */
    public Context m25502d() {
        return this.f11243h.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ConnectivityMonitorFactory m25500e() {
        return this.f11247l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: f */
    public GlideContext m25498f() {
        return this.f11243h;
    }

    /* renamed from: a */
    public synchronized void m25509a(@NonNull PreFillType.C1885a... aVarArr) {
        if (this.f11251p == null) {
            this.f11251p = new BitmapPreFiller(this.f11242g, this.f11241f, (DecodeFormat) this.f11249n.mo25447a().m24452A().m24791a(Downsampler.f12201b));
        }
        this.f11251p.m24955a(aVarArr);
    }

    /* renamed from: g */
    public void m25497g() {
        C1996l.m24184a();
        this.f11242g.mo25005c();
        this.f11241f.mo25068b();
        this.f11245j.mo25095a();
    }

    /* renamed from: a */
    public void m25525a(int i) {
        C1996l.m24184a();
        for (RequestManager iVar : this.f11248m) {
            iVar.onTrimMemory(i);
        }
        this.f11242g.mo25010a(i);
        this.f11241f.mo25072a(i);
        this.f11245j.mo25094a(i);
    }

    /* renamed from: h */
    public void m25496h() {
        C1996l.m24169b();
        this.f11240e.m24875a();
    }

    @NonNull
    /* renamed from: i */
    public RequestManagerRetriever m25495i() {
        return this.f11246k;
    }

    @NonNull
    /* renamed from: a */
    public MemoryCategory m25514a(@NonNull MemoryCategory memoryCategory) {
        C1996l.m24184a();
        this.f11242g.mo25011a(memoryCategory.getMultiplier());
        this.f11241f.mo25073a(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f11250o;
        this.f11250o = memoryCategory;
        return memoryCategory2;
    }

    @NonNull
    /* renamed from: e */
    private static RequestManagerRetriever m25499e(@Nullable Context context) {
        C1995k.m24188a(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m25507b(context).m25495i();
    }

    @NonNull
    /* renamed from: c */
    public static RequestManager m25503c(@NonNull Context context) {
        return m25499e(context).m24498a(context);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m25524a(@NonNull Activity activity) {
        return m25499e(activity).m24502a(activity);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m25515a(@NonNull FragmentActivity fragmentActivity) {
        return m25499e(fragmentActivity).m24490a(fragmentActivity);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m25516a(@NonNull Fragment fragment) {
        return m25499e(fragment.getContext()).m24491a(fragment);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static RequestManager m25523a(@NonNull android.app.Fragment fragment) {
        return m25499e(fragment.getActivity()).m24501a(fragment);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m25517a(@NonNull View view) {
        return m25499e(view.getContext()).m24494a(view);
    }

    @NonNull
    /* renamed from: j */
    public Registry m25494j() {
        return this.f11244i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m25511a(@NonNull Target<?> pVar) {
        synchronized (this.f11248m) {
            for (RequestManager iVar : this.f11248m) {
                if (iVar.m25343b(pVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25512a(RequestManager iVar) {
        synchronized (this.f11248m) {
            if (!this.f11248m.contains(iVar)) {
                this.f11248m.add(iVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25505b(RequestManager iVar) {
        synchronized (this.f11248m) {
            if (this.f11248m.contains(iVar)) {
                this.f11248m.remove(iVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m25525a(i);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m25497g();
    }
}
