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
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.engine.p147b.MemoryCache;
import com.bumptech.glide.load.engine.p149d.BitmapPreFiller;
import com.bumptech.glide.load.engine.p149d.PreFillType;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.load.p142a.InputStreamRewinder;
import com.bumptech.glide.load.p142a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p144b.AssetUriLoader;
import com.bumptech.glide.load.p144b.ByteArrayLoader;
import com.bumptech.glide.load.p144b.ByteBufferEncoder;
import com.bumptech.glide.load.p144b.ByteBufferFileLoader;
import com.bumptech.glide.load.p144b.DataUrlLoader;
import com.bumptech.glide.load.p144b.FileLoader;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.MediaStoreFileLoader;
import com.bumptech.glide.load.p144b.ResourceLoader;
import com.bumptech.glide.load.p144b.StreamEncoder;
import com.bumptech.glide.load.p144b.StringLoader;
import com.bumptech.glide.load.p144b.UnitModelLoader;
import com.bumptech.glide.load.p144b.UriLoader;
import com.bumptech.glide.load.p144b.UrlUriLoader;
import com.bumptech.glide.load.p144b.p145a.HttpGlideUrlLoader;
import com.bumptech.glide.load.p144b.p145a.HttpUriLoader;
import com.bumptech.glide.load.p144b.p145a.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.p144b.p145a.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.p144b.p145a.QMediaStoreUriLoader;
import com.bumptech.glide.load.p144b.p145a.UrlLoader;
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
import com.bumptech.glide.load.resource.p150a.ByteBufferRewinder;
import com.bumptech.glide.load.resource.p151b.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.p151b.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.p152c.FileDecoder;
import com.bumptech.glide.load.resource.p153d.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.p153d.GifDrawable;
import com.bumptech.glide.load.resource.p153d.GifDrawableEncoder;
import com.bumptech.glide.load.resource.p153d.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.p153d.StreamGifDecoder;
import com.bumptech.glide.load.resource.p154e.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.p154e.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.p154e.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.p154e.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.p139b.GlideModule;
import com.bumptech.glide.p139b.ManifestParser;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p155a.ImageViewTargetFactory;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;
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
    private static final String f12980a = "image_manager_disk_cache";

    /* renamed from: b */
    private static final String f12981b = "Glide";

    /* renamed from: c */
    private static volatile Glide f12982c;

    /* renamed from: d */
    private static volatile boolean f12983d;

    /* renamed from: e */
    private final Engine f12984e;

    /* renamed from: f */
    private final BitmapPool f12985f;

    /* renamed from: g */
    private final MemoryCache f12986g;

    /* renamed from: h */
    private final GlideContext f12987h;

    /* renamed from: j */
    private final ArrayPool f12989j;

    /* renamed from: k */
    private final RequestManagerRetriever f12990k;

    /* renamed from: l */
    private final ConnectivityMonitorFactory f12991l;

    /* renamed from: n */
    private final AbstractC2026a f12993n;
    @Nullable
    @GuardedBy("this")

    /* renamed from: p */
    private BitmapPreFiller f12995p;

    /* renamed from: m */
    private final List<RequestManager> f12992m = new ArrayList();

    /* renamed from: o */
    private MemoryCategory f12994o = MemoryCategory.NORMAL;

    /* renamed from: i */
    private final Registry f12988i = new Registry();

    /* compiled from: Glide.java */
    /* renamed from: com.bumptech.glide.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC2026a {
        @NonNull
        /* renamed from: a */
        RequestOptions mo28580a();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Nullable
    /* renamed from: a */
    public static File m28655a(@NonNull Context context) {
        return m28651a(context, "image_manager_disk_cache");
    }

    @Nullable
    /* renamed from: a */
    public static File m28651a(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(f12981b, 6)) {
            Log.e(f12981b, "default disk cache dir is null");
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public static Glide m28640b(@NonNull Context context) {
        if (f12982c == null) {
            GeneratedAppGlideModule d = m28634d(context.getApplicationContext());
            synchronized (Glide.class) {
                if (f12982c == null) {
                    m28654a(context, d);
                }
            }
        }
        return f12982c;
    }

    @GuardedBy("Glide.class")
    /* renamed from: a */
    private static void m28654a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f12983d) {
            f12983d = true;
            m28639b(context, generatedAppGlideModule);
            f12983d = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @VisibleForTesting
    @Deprecated
    /* renamed from: a */
    public static synchronized void m28646a(Glide cVar) {
        synchronized (Glide.class) {
            if (f12982c != null) {
                m28659a();
            }
            f12982c = cVar;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m28653a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        GeneratedAppGlideModule d = m28634d(context);
        synchronized (Glide.class) {
            if (f12982c != null) {
                m28659a();
            }
            m28652a(context, dVar, d);
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static synchronized void m28659a() {
        synchronized (Glide.class) {
            if (f12982c != null) {
                f12982c.m28635d().getApplicationContext().unregisterComponentCallbacks(f12982c);
                f12982c.f12984e.m28001b();
            }
            f12982c = null;
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: b */
    private static void m28639b(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        m28652a(context, new GlideBuilder(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    /* renamed from: a */
    private static void m28652a(@NonNull Context context, @NonNull GlideBuilder dVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<GlideModule> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo12036c()) {
            emptyList = new ManifestParser(applicationContext).m28662a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo28765a().isEmpty()) {
            Set<Class<?>> a = generatedAppGlideModule.mo28765a();
            Iterator<GlideModule> it = emptyList.iterator();
            while (it.hasNext()) {
                GlideModule next = it.next();
                if (a.contains(next.getClass())) {
                    if (Log.isLoggable(f12981b, 3)) {
                        Log.d(f12981b, "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable(f12981b, 3)) {
            Iterator<GlideModule> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d(f12981b, "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.m28590a(generatedAppGlideModule != null ? generatedAppGlideModule.mo28764b() : null);
        for (GlideModule cVar : emptyList) {
            cVar.mo12037a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo12037a(applicationContext, dVar);
        }
        Glide a2 = dVar.m28601a(applicationContext);
        for (GlideModule cVar2 : emptyList) {
            try {
                cVar2.mo12038a(applicationContext, a2, a2.f12988i);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + cVar2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo12038a(applicationContext, a2, a2.f12988i);
        }
        applicationContext.registerComponentCallbacks(a2);
        f12982c = a2;
    }

    @Nullable
    /* renamed from: d */
    private static GeneratedAppGlideModule m28634d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable(f12981b, 5)) {
                Log.w(f12981b, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            m28643a(e);
            return null;
        } catch (InstantiationException e2) {
            m28643a(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            m28643a(e3);
            return null;
        } catch (InvocationTargetException e4) {
            m28643a(e4);
            return null;
        }
    }

    /* renamed from: a */
    private static void m28643a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Glide(@NonNull Context context, @NonNull Engine kVar, @NonNull MemoryCache jVar, @NonNull BitmapPool eVar, @NonNull ArrayPool bVar, @NonNull RequestManagerRetriever kVar2, @NonNull ConnectivityMonitorFactory dVar, int i, @NonNull AbstractC2026a aVar, @NonNull Map<Class<?>, TransitionOptions<?, ?>> map, @NonNull List<RequestListener<Object>> list, boolean z, boolean z2) {
        ResourceDecoder gVar;
        ResourceDecoder gVar2;
        ResourceDrawableDecoder eVar2;
        this.f12984e = kVar;
        this.f12985f = eVar;
        this.f12989j = bVar;
        this.f12986g = jVar;
        this.f12990k = kVar2;
        this.f12991l = dVar;
        this.f12993n = aVar;
        Resources resources = context.getResources();
        this.f12988i.m28761a((ImageHeaderParser) new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            this.f12988i.m28761a((ImageHeaderParser) new ExifInterfaceImageHeaderParser());
        }
        List<ImageHeaderParser> a = this.f12988i.m28762a();
        ByteBufferGifDecoder aVar2 = new ByteBufferGifDecoder(context, a, eVar, bVar);
        ResourceDecoder<ParcelFileDescriptor, Bitmap> b = VideoDecoder.m27836b(eVar);
        Downsampler oVar = new Downsampler(this.f12988i.m28762a(), resources.getDisplayMetrics(), eVar, bVar);
        if (!z2 || Build.VERSION.SDK_INT < 28) {
            gVar = new ByteBufferBitmapDecoder(oVar);
            gVar2 = new StreamBitmapDecoder(oVar, bVar);
        } else {
            gVar2 = new InputStreamBitmapImageDecoderResourceDecoder();
            gVar = new ByteBufferBitmapImageDecoderResourceDecoder();
        }
        ResourceDrawableDecoder eVar3 = new ResourceDrawableDecoder(context);
        ResourceLoader.C2107c cVar = new ResourceLoader.C2107c(resources);
        ResourceLoader.C2108d dVar2 = new ResourceLoader.C2108d(resources);
        ResourceLoader.C2106b bVar2 = new ResourceLoader.C2106b(resources);
        ResourceLoader.C2105a aVar3 = new ResourceLoader.C2105a(resources);
        BitmapEncoder eVar4 = new BitmapEncoder(bVar);
        BitmapBytesTranscoder aVar4 = new BitmapBytesTranscoder();
        GifDrawableBytesTranscoder dVar3 = new GifDrawableBytesTranscoder();
        ContentResolver contentResolver = context.getContentResolver();
        this.f12988i.m28748b(ByteBuffer.class, new ByteBufferEncoder()).m28748b(InputStream.class, new StreamEncoder(bVar)).m28751a(Registry.f12911b, ByteBuffer.class, Bitmap.class, gVar).m28751a(Registry.f12911b, InputStream.class, Bitmap.class, gVar2);
        if (ParcelFileDescriptorRewinder.m28421c()) {
            eVar2 = eVar3;
            this.f12988i.m28751a(Registry.f12911b, ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(oVar));
        } else {
            eVar2 = eVar3;
        }
        this.f12988i.m28751a(Registry.f12911b, ParcelFileDescriptor.class, Bitmap.class, b).m28751a(Registry.f12911b, AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m27838a(eVar)).m28756a(Bitmap.class, Bitmap.class, UnitModelLoader.C2112a.m28284b()).m28751a(Registry.f12911b, Bitmap.class, Bitmap.class, new UnitBitmapDecoder()).m28747b(Bitmap.class, (ResourceEncoder) eVar4).m28751a(Registry.f12912c, ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, gVar)).m28751a(Registry.f12912c, InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, gVar2)).m28751a(Registry.f12912c, ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, b)).m28747b(BitmapDrawable.class, (ResourceEncoder) new BitmapDrawableEncoder(eVar, eVar4)).m28751a(Registry.f12910a, InputStream.class, GifDrawable.class, new StreamGifDecoder(a, aVar2, bVar)).m28751a(Registry.f12910a, ByteBuffer.class, GifDrawable.class, aVar2).m28747b(GifDrawable.class, (ResourceEncoder) new GifDrawableEncoder()).m28756a(GifDecoder.class, GifDecoder.class, UnitModelLoader.C2112a.m28284b()).m28751a(Registry.f12911b, GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(eVar)).m28755a(Uri.class, Drawable.class, eVar2).m28755a(Uri.class, Bitmap.class, new ResourceBitmapDecoder(eVar2, eVar)).m28760a((DataRewinder.AbstractC2045a<?>) new ByteBufferRewinder.C2203a()).m28756a(File.class, ByteBuffer.class, new ByteBufferFileLoader.C2079b()).m28756a(File.class, InputStream.class, new FileLoader.C2089e()).m28755a(File.class, File.class, new FileDecoder()).m28756a(File.class, ParcelFileDescriptor.class, new FileLoader.C2085b()).m28756a(File.class, File.class, UnitModelLoader.C2112a.m28284b()).m28760a((DataRewinder.AbstractC2045a<?>) new InputStreamRewinder.C2050a(bVar));
        if (ParcelFileDescriptorRewinder.m28421c()) {
            this.f12988i.m28760a((DataRewinder.AbstractC2045a<?>) new ParcelFileDescriptorRewinder.C2051a());
        }
        this.f12988i.m28756a(Integer.TYPE, InputStream.class, cVar).m28756a(Integer.TYPE, ParcelFileDescriptor.class, bVar2).m28756a(Integer.class, InputStream.class, cVar).m28756a(Integer.class, ParcelFileDescriptor.class, bVar2).m28756a(Integer.class, Uri.class, dVar2).m28756a(Integer.TYPE, AssetFileDescriptor.class, aVar3).m28756a(Integer.class, AssetFileDescriptor.class, aVar3).m28756a(Integer.TYPE, Uri.class, dVar2).m28756a(String.class, InputStream.class, new DataUrlLoader.C2082c()).m28756a(Uri.class, InputStream.class, new DataUrlLoader.C2082c()).m28756a(String.class, InputStream.class, new StringLoader.C2111c()).m28756a(String.class, ParcelFileDescriptor.class, new StringLoader.C2110b()).m28756a(String.class, AssetFileDescriptor.class, new StringLoader.C2109a()).m28756a(Uri.class, InputStream.class, new HttpUriLoader.C2064a()).m28756a(Uri.class, InputStream.class, new AssetUriLoader.C2062c(context.getAssets())).m28756a(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.C2061b(context.getAssets())).m28756a(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.C2065a(context)).m28756a(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.C2066a(context));
        if (Build.VERSION.SDK_INT >= 29) {
            this.f12988i.m28756a(Uri.class, InputStream.class, new QMediaStoreUriLoader.C2069c(context));
            this.f12988i.m28756a(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.C2068b(context));
        }
        this.f12988i.m28756a(Uri.class, InputStream.class, new UriLoader.C2117d(contentResolver)).m28756a(Uri.class, ParcelFileDescriptor.class, new UriLoader.C2115b(contentResolver)).m28756a(Uri.class, AssetFileDescriptor.class, new UriLoader.C2114a(contentResolver)).m28756a(Uri.class, InputStream.class, new UrlUriLoader.C2118a()).m28756a(URL.class, InputStream.class, new UrlLoader.C2071a()).m28756a(Uri.class, File.class, new MediaStoreFileLoader.C2094a(context)).m28756a(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.C2063a()).m28756a(byte[].class, ByteBuffer.class, new ByteArrayLoader.C2072a()).m28756a(byte[].class, InputStream.class, new ByteArrayLoader.C2076d()).m28756a(Uri.class, Uri.class, UnitModelLoader.C2112a.m28284b()).m28756a(Drawable.class, Drawable.class, UnitModelLoader.C2112a.m28284b()).m28755a(Drawable.class, Drawable.class, new UnitDrawableDecoder()).m28754a(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(resources)).m28754a(Bitmap.class, byte[].class, aVar4).m28754a(Drawable.class, byte[].class, new DrawableBytesTranscoder(eVar, aVar4, dVar3)).m28754a(GifDrawable.class, byte[].class, dVar3);
        if (Build.VERSION.SDK_INT >= 23) {
            ResourceDecoder<ByteBuffer, Bitmap> c = VideoDecoder.m27835c(eVar);
            this.f12988i.m28755a(ByteBuffer.class, Bitmap.class, c);
            this.f12988i.m28755a(ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, c));
        }
        this.f12987h = new GlideContext(context, bVar, this.f12988i, new ImageViewTargetFactory(), aVar, map, list, kVar, z, i);
    }

    @NonNull
    /* renamed from: b */
    public BitmapPool m28641b() {
        return this.f12985f;
    }

    @NonNull
    /* renamed from: c */
    public ArrayPool m28637c() {
        return this.f12989j;
    }

    @NonNull
    /* renamed from: d */
    public Context m28635d() {
        return this.f12987h.getBaseContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public ConnectivityMonitorFactory m28633e() {
        return this.f12991l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: f */
    public GlideContext m28631f() {
        return this.f12987h;
    }

    /* renamed from: a */
    public synchronized void m28642a(@NonNull PreFillType.C2170a... aVarArr) {
        if (this.f12995p == null) {
            this.f12995p = new BitmapPreFiller(this.f12986g, this.f12985f, (DecodeFormat) this.f12993n.mo28580a().m27585A().m27924a(Downsampler.f13945b));
        }
        this.f12995p.m28088a(aVarArr);
    }

    /* renamed from: g */
    public void m28630g() {
        C2281l.m27317a();
        this.f12986g.mo28138c();
        this.f12985f.mo28201b();
        this.f12989j.mo28228a();
    }

    /* renamed from: a */
    public void m28658a(int i) {
        C2281l.m27317a();
        for (RequestManager iVar : this.f12992m) {
            iVar.onTrimMemory(i);
        }
        this.f12986g.mo28143a(i);
        this.f12985f.mo28205a(i);
        this.f12989j.mo28227a(i);
    }

    /* renamed from: h */
    public void m28629h() {
        C2281l.m27302b();
        this.f12984e.m28008a();
    }

    @NonNull
    /* renamed from: i */
    public RequestManagerRetriever m28628i() {
        return this.f12990k;
    }

    @NonNull
    /* renamed from: a */
    public MemoryCategory m28647a(@NonNull MemoryCategory memoryCategory) {
        C2281l.m27317a();
        this.f12986g.mo28144a(memoryCategory.getMultiplier());
        this.f12985f.mo28206a(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f12994o;
        this.f12994o = memoryCategory;
        return memoryCategory2;
    }

    @NonNull
    /* renamed from: e */
    private static RequestManagerRetriever m28632e(@Nullable Context context) {
        C2280k.m27321a(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m28640b(context).m28628i();
    }

    @NonNull
    /* renamed from: c */
    public static RequestManager m28636c(@NonNull Context context) {
        return m28632e(context).m27631a(context);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m28657a(@NonNull Activity activity) {
        return m28632e(activity).m27635a(activity);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m28648a(@NonNull FragmentActivity fragmentActivity) {
        return m28632e(fragmentActivity).m27623a(fragmentActivity);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m28649a(@NonNull Fragment fragment) {
        return m28632e(fragment.getContext()).m27624a(fragment);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static RequestManager m28656a(@NonNull android.app.Fragment fragment) {
        return m28632e(fragment.getActivity()).m27634a(fragment);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m28650a(@NonNull View view) {
        return m28632e(view.getContext()).m27627a(view);
    }

    @NonNull
    /* renamed from: j */
    public Registry m28627j() {
        return this.f12988i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m28644a(@NonNull Target<?> pVar) {
        synchronized (this.f12992m) {
            for (RequestManager iVar : this.f12992m) {
                if (iVar.m28476b(pVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28645a(RequestManager iVar) {
        synchronized (this.f12992m) {
            if (!this.f12992m.contains(iVar)) {
                this.f12992m.add(iVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m28638b(RequestManager iVar) {
        synchronized (this.f12992m) {
            if (this.f12992m.contains(iVar)) {
                this.f12992m.remove(iVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m28658a(i);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m28630g();
    }
}
