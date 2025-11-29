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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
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
import com.bumptech.glide.load.resource.bytes.ByteBufferRewinder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.drawable.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.file.FileDecoder;
import com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableEncoder;
import com.bumptech.glide.load.resource.gif.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.gif.StreamGifDecoder;
import com.bumptech.glide.load.resource.transcode.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.transcode.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.module.ManifestParser;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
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

/* loaded from: classes.dex */
public class Glide implements ComponentCallbacks2 {

    /* renamed from: a */
    public static volatile Glide f11176a;

    /* renamed from: b */
    public static volatile boolean f11177b;

    /* renamed from: c */
    public final Engine f11178c;

    /* renamed from: d */
    public final BitmapPool f11179d;

    /* renamed from: e */
    public final MemoryCache f11180e;

    /* renamed from: f */
    public final GlideContext f11181f;

    /* renamed from: h */
    public final ArrayPool f11183h;

    /* renamed from: i */
    public final RequestManagerRetriever f11184i;

    /* renamed from: j */
    public final ConnectivityMonitorFactory f11185j;

    /* renamed from: l */
    public final RequestOptionsFactory f11187l;

    /* renamed from: k */
    public final List<RequestManager> f11186k = new ArrayList();

    /* renamed from: m */
    public MemoryCategory f11188m = MemoryCategory.NORMAL;

    /* renamed from: g */
    public final Registry f11182g = new Registry();

    /* loaded from: classes.dex */
    public interface RequestOptionsFactory {
        @NonNull
        RequestOptions build();
    }

    public Glide(@NonNull Context context, @NonNull Engine engine, @NonNull MemoryCache memoryCache, @NonNull BitmapPool bitmapPool, @NonNull ArrayPool arrayPool, @NonNull RequestManagerRetriever requestManagerRetriever, @NonNull ConnectivityMonitorFactory connectivityMonitorFactory, int i, @NonNull RequestOptionsFactory requestOptionsFactory, @NonNull Map<Class<?>, TransitionOptions<?, ?>> map, @NonNull List<RequestListener<Object>> list, GlideExperiments glideExperiments) {
        ResourceDecoder resourceDecoder;
        ResourceDecoder resourceDecoder2;
        ResourceDrawableDecoder resourceDrawableDecoder;
        this.f11178c = engine;
        this.f11179d = bitmapPool;
        this.f11183h = arrayPool;
        this.f11180e = memoryCache;
        this.f11184i = requestManagerRetriever;
        this.f11185j = connectivityMonitorFactory;
        this.f11187l = requestOptionsFactory;
        Resources resources = context.getResources();
        this.f11182g.m33173a((ImageHeaderParser) new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            this.f11182g.m33173a((ImageHeaderParser) new ExifInterfaceImageHeaderParser());
        }
        List<ImageHeaderParser> a = this.f11182g.m33174a();
        ByteBufferGifDecoder byteBufferGifDecoder = new ByteBufferGifDecoder(context, a, bitmapPool, arrayPool);
        ResourceDecoder<ParcelFileDescriptor, Bitmap> c = VideoDecoder.m32464c(bitmapPool);
        Downsampler downsampler = new Downsampler(this.f11182g.m33174a(), resources.getDisplayMetrics(), bitmapPool, arrayPool);
        if (!glideExperiments.m33185a(GlideBuilder.EnableImageDecoderForBitmaps.class) || Build.VERSION.SDK_INT < 28) {
            resourceDecoder = new ByteBufferBitmapDecoder(downsampler);
            resourceDecoder2 = new StreamBitmapDecoder(downsampler, arrayPool);
        } else {
            resourceDecoder2 = new InputStreamBitmapImageDecoderResourceDecoder();
            resourceDecoder = new ByteBufferBitmapImageDecoderResourceDecoder();
        }
        ResourceDrawableDecoder resourceDrawableDecoder2 = new ResourceDrawableDecoder(context);
        ResourceLoader.StreamFactory streamFactory = new ResourceLoader.StreamFactory(resources);
        ResourceLoader.UriFactory uriFactory = new ResourceLoader.UriFactory(resources);
        ResourceLoader.FileDescriptorFactory fileDescriptorFactory = new ResourceLoader.FileDescriptorFactory(resources);
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory = new ResourceLoader.AssetFileDescriptorFactory(resources);
        BitmapEncoder bitmapEncoder = new BitmapEncoder(arrayPool);
        BitmapBytesTranscoder bitmapBytesTranscoder = new BitmapBytesTranscoder();
        GifDrawableBytesTranscoder gifDrawableBytesTranscoder = new GifDrawableBytesTranscoder();
        ContentResolver contentResolver = context.getContentResolver();
        this.f11182g.m33170a(ByteBuffer.class, new ByteBufferEncoder()).m33170a(InputStream.class, new StreamEncoder(arrayPool)).m33163a("Bitmap", ByteBuffer.class, Bitmap.class, resourceDecoder).m33163a("Bitmap", InputStream.class, Bitmap.class, resourceDecoder2);
        if (ParcelFileDescriptorRewinder.m32998c()) {
            resourceDrawableDecoder = resourceDrawableDecoder2;
            this.f11182g.m33163a("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(downsampler));
        } else {
            resourceDrawableDecoder = resourceDrawableDecoder2;
        }
        Registry a2 = this.f11182g.m33163a("Bitmap", ParcelFileDescriptor.class, Bitmap.class, c).m33163a("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m32467a(bitmapPool)).m33167a(Bitmap.class, Bitmap.class, UnitModelLoader.Factory.m32610b()).m33163a("Bitmap", Bitmap.class, Bitmap.class, new UnitBitmapDecoder()).m33169a(Bitmap.class, (ResourceEncoder) bitmapEncoder).m33163a("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, resourceDecoder)).m33163a("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, resourceDecoder2)).m33163a("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, c)).m33169a(BitmapDrawable.class, (ResourceEncoder) new BitmapDrawableEncoder(bitmapPool, bitmapEncoder)).m33163a("Gif", InputStream.class, GifDrawable.class, new StreamGifDecoder(a, byteBufferGifDecoder, arrayPool)).m33163a("Gif", ByteBuffer.class, GifDrawable.class, byteBufferGifDecoder).m33169a(GifDrawable.class, (ResourceEncoder) new GifDrawableEncoder()).m33167a(GifDecoder.class, GifDecoder.class, UnitModelLoader.Factory.m32610b()).m33163a("Bitmap", GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(bitmapPool));
        ResourceDrawableDecoder resourceDrawableDecoder3 = resourceDrawableDecoder;
        a2.m33168a(Uri.class, Drawable.class, resourceDrawableDecoder3).m33168a(Uri.class, Bitmap.class, new ResourceBitmapDecoder(resourceDrawableDecoder3, bitmapPool)).m33172a((DataRewinder.Factory<?>) new ByteBufferRewinder.Factory()).m33167a(File.class, ByteBuffer.class, new ByteBufferFileLoader.Factory()).m33167a(File.class, InputStream.class, new FileLoader.StreamFactory()).m33168a(File.class, File.class, new FileDecoder()).m33167a(File.class, ParcelFileDescriptor.class, new FileLoader.FileDescriptorFactory()).m33167a(File.class, File.class, UnitModelLoader.Factory.m32610b()).m33172a((DataRewinder.Factory<?>) new InputStreamRewinder.Factory(arrayPool));
        if (ParcelFileDescriptorRewinder.m32998c()) {
            this.f11182g.m33172a((DataRewinder.Factory<?>) new ParcelFileDescriptorRewinder.Factory());
        }
        this.f11182g.m33167a(Integer.TYPE, InputStream.class, streamFactory).m33167a(Integer.TYPE, ParcelFileDescriptor.class, fileDescriptorFactory).m33167a(Integer.class, InputStream.class, streamFactory).m33167a(Integer.class, ParcelFileDescriptor.class, fileDescriptorFactory).m33167a(Integer.class, Uri.class, uriFactory).m33167a(Integer.TYPE, AssetFileDescriptor.class, assetFileDescriptorFactory).m33167a(Integer.class, AssetFileDescriptor.class, assetFileDescriptorFactory).m33167a(Integer.TYPE, Uri.class, uriFactory).m33167a(String.class, InputStream.class, new DataUrlLoader.StreamFactory()).m33167a(Uri.class, InputStream.class, new DataUrlLoader.StreamFactory()).m33167a(String.class, InputStream.class, new StringLoader.StreamFactory()).m33167a(String.class, ParcelFileDescriptor.class, new StringLoader.FileDescriptorFactory()).m33167a(String.class, AssetFileDescriptor.class, new StringLoader.AssetFileDescriptorFactory()).m33167a(Uri.class, InputStream.class, new AssetUriLoader.StreamFactory(context.getAssets())).m33167a(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.FileDescriptorFactory(context.getAssets())).m33167a(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.Factory(context)).m33167a(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.Factory(context));
        if (Build.VERSION.SDK_INT >= 29) {
            this.f11182g.m33167a(Uri.class, InputStream.class, new QMediaStoreUriLoader.InputStreamFactory(context));
            this.f11182g.m33167a(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.FileDescriptorFactory(context));
        }
        this.f11182g.m33167a(Uri.class, InputStream.class, new UriLoader.StreamFactory(contentResolver)).m33167a(Uri.class, ParcelFileDescriptor.class, new UriLoader.FileDescriptorFactory(contentResolver)).m33167a(Uri.class, AssetFileDescriptor.class, new UriLoader.AssetFileDescriptorFactory(contentResolver)).m33167a(Uri.class, InputStream.class, new UrlUriLoader.StreamFactory()).m33167a(URL.class, InputStream.class, new UrlLoader.StreamFactory()).m33167a(Uri.class, File.class, new MediaStoreFileLoader.Factory(context)).m33167a(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.Factory()).m33167a(byte[].class, ByteBuffer.class, new ByteArrayLoader.ByteBufferFactory()).m33167a(byte[].class, InputStream.class, new ByteArrayLoader.StreamFactory()).m33167a(Uri.class, Uri.class, UnitModelLoader.Factory.m32610b()).m33167a(Drawable.class, Drawable.class, UnitModelLoader.Factory.m32610b()).m33168a(Drawable.class, Drawable.class, new UnitDrawableDecoder()).m33166a(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(resources)).m33166a(Bitmap.class, byte[].class, bitmapBytesTranscoder).m33166a(Drawable.class, byte[].class, new DrawableBytesTranscoder(bitmapPool, bitmapBytesTranscoder, gifDrawableBytesTranscoder)).m33166a(GifDrawable.class, byte[].class, gifDrawableBytesTranscoder);
        if (Build.VERSION.SDK_INT >= 23) {
            ResourceDecoder<ByteBuffer, Bitmap> b = VideoDecoder.m32465b(bitmapPool);
            this.f11182g.m33168a(ByteBuffer.class, Bitmap.class, b);
            this.f11182g.m33168a(ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, b));
        }
        this.f11181f = new GlideContext(context, arrayPool, this.f11182g, new ImageViewTargetFactory(), requestOptionsFactory, map, list, engine, glideExperiments, i);
    }

    @NonNull
    /* renamed from: a */
    public static Glide m33215a(@NonNull Context context) {
        if (f11176a == null) {
            GeneratedAppGlideModule b = m33207b(context.getApplicationContext());
            synchronized (Glide.class) {
                if (f11176a == null) {
                    m33214a(context, b);
                }
            }
        }
        return f11176a;
    }

    /* renamed from: b */
    public static void m33206b(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        m33213a(context, new GlideBuilder(), generatedAppGlideModule);
    }

    @NonNull
    /* renamed from: c */
    public BitmapPool m33204c() {
        return this.f11179d;
    }

    /* renamed from: d */
    public ConnectivityMonitorFactory m33202d() {
        return this.f11185j;
    }

    @NonNull
    /* renamed from: e */
    public Context m33200e() {
        return this.f11181f.getBaseContext();
    }

    @NonNull
    /* renamed from: f */
    public GlideContext m33199f() {
        return this.f11181f;
    }

    @NonNull
    /* renamed from: g */
    public Registry m33198g() {
        return this.f11182g;
    }

    @NonNull
    /* renamed from: h */
    public RequestManagerRetriever m33197h() {
        return this.f11184i;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m33218a();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m33217a(i);
    }

    @Nullable
    /* renamed from: b */
    public static GeneratedAppGlideModule m33207b(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            m33209a(e);
            throw null;
        } catch (InstantiationException e2) {
            m33209a(e2);
            throw null;
        } catch (NoSuchMethodException e3) {
            m33209a(e3);
            throw null;
        } catch (InvocationTargetException e4) {
            m33209a(e4);
            throw null;
        }
    }

    @NonNull
    /* renamed from: c */
    public static RequestManagerRetriever m33203c(@Nullable Context context) {
        Preconditions.m32080a(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m33215a(context).m33197h();
    }

    @NonNull
    /* renamed from: d */
    public static RequestManager m33201d(@NonNull Context context) {
        return m33203c(context).m32329b(context);
    }

    /* renamed from: a */
    public static void m33214a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!f11177b) {
            f11177b = true;
            m33206b(context, generatedAppGlideModule);
            f11177b = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @NonNull
    /* renamed from: b */
    public ArrayPool m33208b() {
        return this.f11183h;
    }

    /* renamed from: b */
    public void m33205b(RequestManager requestManager) {
        synchronized (this.f11186k) {
            if (this.f11186k.contains(requestManager)) {
                this.f11186k.remove(requestManager);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    /* renamed from: a */
    public static void m33213a(@NonNull Context context, @NonNull GlideBuilder glideBuilder, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<GlideModule> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo32299a()) {
            emptyList = new ManifestParser(applicationContext).m32297a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo33220b().isEmpty()) {
            Set<Class<?>> b = generatedAppGlideModule.mo33220b();
            Iterator<GlideModule> it = emptyList.iterator();
            while (it.hasNext()) {
                GlideModule next = it.next();
                if (b.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<GlideModule> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        glideBuilder.m33195a(generatedAppGlideModule != null ? generatedAppGlideModule.mo33219c() : null);
        for (GlideModule glideModule : emptyList) {
            glideModule.mo32298a(applicationContext, glideBuilder);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo32298a(applicationContext, glideBuilder);
        }
        Glide a = glideBuilder.m33196a(applicationContext);
        for (GlideModule glideModule2 : emptyList) {
            try {
                glideModule2.mo14600a(applicationContext, a, a.f11182g);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + glideModule2.getClass().getName(), e);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo14600a(applicationContext, a, a.f11182g);
        }
        applicationContext.registerComponentCallbacks(a);
        f11176a = a;
    }

    /* renamed from: a */
    public static void m33209a(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: a */
    public void m33218a() {
        Util.m32061b();
        this.f11180e.mo32731a();
        this.f11179d.mo32781a();
        this.f11183h.mo32797a();
    }

    /* renamed from: a */
    public void m33217a(int i) {
        Util.m32061b();
        synchronized (this.f11186k) {
            for (RequestManager requestManager : this.f11186k) {
                requestManager.onTrimMemory(i);
            }
        }
        this.f11180e.trimMemory(i);
        this.f11179d.trimMemory(i);
        this.f11183h.trimMemory(i);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m33216a(@NonNull Activity activity) {
        return m33203c(activity).m32330b(activity);
    }

    @NonNull
    /* renamed from: a */
    public static RequestManager m33212a(@NonNull Fragment fragment) {
        return m33203c(fragment.m38707l()).m32335a(fragment);
    }

    /* renamed from: a */
    public boolean m33210a(@NonNull Target<?> target) {
        synchronized (this.f11186k) {
            for (RequestManager requestManager : this.f11186k) {
                if (requestManager.m33140b(target)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    public void m33211a(RequestManager requestManager) {
        synchronized (this.f11186k) {
            if (!this.f11186k.contains(requestManager)) {
                this.f11186k.add(requestManager);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }
}
