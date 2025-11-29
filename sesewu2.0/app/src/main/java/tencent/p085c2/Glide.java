package tencent.p085c2;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.GeneratedAppGlideModule;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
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
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tencent.p023a3.ImageViewTargetFactory;
import tencent.p085c2.GlideBuilder;
import tencent.p085c2.GlideExperiments;
import tencent.p118d3.C1479j;
import tencent.p118d3.LruCache;
import tencent.p149e2.GifDecoder;
import tencent.p212g2.ResourceDecoder;
import tencent.p243h2.InputStreamRewinder;
import tencent.p305j2.Engine;
import tencent.p336k2.ArrayPool;
import tencent.p336k2.BitmapPool;
import tencent.p336k2.BitmapPoolAdapter;
import tencent.p336k2.LruArrayPool;
import tencent.p336k2.LruBitmapPool;
import tencent.p367l2.C3025g;
import tencent.p367l2.LruResourceCache;
import tencent.p367l2.MemoryCache;
import tencent.p367l2.MemorySizeCalculator;
import tencent.p398m2.GlideExecutor;
import tencent.p429n2.AssetUriLoader;
import tencent.p429n2.ByteArrayLoader;
import tencent.p429n2.ByteBufferEncoder;
import tencent.p429n2.ByteBufferFileLoader;
import tencent.p429n2.DataUrlLoader;
import tencent.p429n2.FileLoader;
import tencent.p429n2.GlideUrl;
import tencent.p429n2.MediaStoreFileLoader;
import tencent.p429n2.ResourceLoader;
import tencent.p429n2.StreamEncoder;
import tencent.p429n2.StringLoader;
import tencent.p429n2.UnitModelLoader;
import tencent.p429n2.UriLoader;
import tencent.p429n2.UrlUriLoader;
import tencent.p460o2.HttpGlideUrlLoader;
import tencent.p460o2.MediaStoreImageThumbLoader;
import tencent.p460o2.MediaStoreVideoThumbLoader;
import tencent.p460o2.QMediaStoreUriLoader;
import tencent.p460o2.UrlLoader;
import tencent.p522q2.BitmapDrawableDecoder;
import tencent.p522q2.BitmapDrawableEncoder;
import tencent.p522q2.BitmapEncoder;
import tencent.p522q2.ByteBufferBitmapDecoder;
import tencent.p522q2.ByteBufferBitmapImageDecoderResourceDecoder;
import tencent.p522q2.DefaultImageHeaderParser;
import tencent.p522q2.Downsampler;
import tencent.p522q2.ExifInterfaceImageHeaderParser;
import tencent.p522q2.InputStreamBitmapImageDecoderResourceDecoder;
import tencent.p522q2.ParcelFileDescriptorBitmapDecoder;
import tencent.p522q2.ResourceBitmapDecoder;
import tencent.p522q2.StreamBitmapDecoder;
import tencent.p522q2.UnitBitmapDecoder;
import tencent.p522q2.VideoDecoder;
import tencent.p553r2.ByteBufferRewinder;
import tencent.p583s1.outline;
import tencent.p584s2.ResourceDrawableDecoder;
import tencent.p584s2.UnitDrawableDecoder;
import tencent.p615t2.FileDecoder;
import tencent.p646u2.ByteBufferGifDecoder;
import tencent.p646u2.GifDrawable;
import tencent.p646u2.GifDrawableEncoder;
import tencent.p646u2.GifFrameResourceDecoder;
import tencent.p646u2.StreamGifDecoder;
import tencent.p677v2.BitmapBytesTranscoder;
import tencent.p677v2.BitmapDrawableTranscoder;
import tencent.p677v2.DrawableBytesTranscoder;
import tencent.p677v2.GifDrawableBytesTranscoder;
import tencent.p708w2.ConnectivityMonitorFactory;
import tencent.p708w2.DefaultConnectivityMonitorFactory;
import tencent.p708w2.RequestManagerRetriever;
import tencent.p739x2.GlideModule;
import tencent.p739x2.ManifestParser;
import tencent.p768y0.Fragment;
import tencent.p770y2.ImageHeaderParserRegistry;
import tencent.p801z2.RequestListener;

/* renamed from: tencent.c2.c */
/* loaded from: classes.dex */
public class Glide implements ComponentCallbacks2 {

    /* renamed from: i */
    public static volatile Glide f6415i;

    /* renamed from: j */
    public static volatile boolean f6416j;

    /* renamed from: a */
    public final BitmapPool f6417a;

    /* renamed from: b */
    public final MemoryCache f6418b;

    /* renamed from: c */
    public final GlideContext f6419c;

    /* renamed from: d */
    public final Registry f6420d;

    /* renamed from: e */
    public final ArrayPool f6421e;

    /* renamed from: f */
    public final RequestManagerRetriever f6422f;

    /* renamed from: g */
    public final ConnectivityMonitorFactory f6423g;

    /* renamed from: h */
    public final List<RequestManager> f6424h = new ArrayList();

    /* compiled from: Glide.java */
    /* renamed from: tencent.c2.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1225a {
    }

    public Glide(Context context, Engine lVar, MemoryCache iVar, BitmapPool dVar, ArrayPool bVar, RequestManagerRetriever pVar, ConnectivityMonitorFactory dVar2, int i, AbstractC1225a aVar, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, GlideExperiments fVar) {
        ResourceDecoder qVar;
        ResourceDecoder qVar2;
        this.f6417a = dVar;
        this.f6421e = bVar;
        this.f6418b = iVar;
        this.f6422f = pVar;
        this.f6423g = dVar2;
        Resources resources = context.getResources();
        Registry hVar = new Registry();
        this.f6420d = hVar;
        DefaultImageHeaderParser lVar2 = new DefaultImageHeaderParser();
        ImageHeaderParserRegistry bVar2 = hVar.f6465g;
        synchronized (bVar2) {
            bVar2.f26248a.add(lVar2);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            ExifInterfaceImageHeaderParser qVar3 = new ExifInterfaceImageHeaderParser();
            ImageHeaderParserRegistry bVar3 = hVar.f6465g;
            synchronized (bVar3) {
                bVar3.f26248a.add(qVar3);
            }
        }
        List<ImageHeaderParser> e = hVar.m9544e();
        ByteBufferGifDecoder aVar2 = new ByteBufferGifDecoder(context, e, dVar, bVar);
        VideoDecoder d0Var = new VideoDecoder(dVar, new VideoDecoder.C4435g());
        Downsampler nVar = new Downsampler(hVar.m9544e(), resources.getDisplayMetrics(), dVar, bVar);
        if (!fVar.f6452a.containsKey(GlideBuilder.C1227b.class) || i2 < 28) {
            qVar = new ByteBufferBitmapDecoder(nVar);
            qVar2 = new StreamBitmapDecoder(nVar, bVar);
        } else {
            qVar2 = new InputStreamBitmapImageDecoderResourceDecoder();
            qVar = new ByteBufferBitmapImageDecoderResourceDecoder();
        }
        ResourceDrawableDecoder dVar3 = new ResourceDrawableDecoder(context);
        ResourceLoader.C3373c cVar = new ResourceLoader.C3373c(resources);
        ResourceLoader.C3374d dVar4 = new ResourceLoader.C3374d(resources);
        ResourceLoader.C3372b bVar4 = new ResourceLoader.C3372b(resources);
        ResourceLoader.C3371a aVar3 = new ResourceLoader.C3371a(resources);
        BitmapEncoder cVar2 = new BitmapEncoder(bVar);
        BitmapBytesTranscoder aVar4 = new BitmapBytesTranscoder();
        GifDrawableBytesTranscoder dVar5 = new GifDrawableBytesTranscoder();
        ContentResolver contentResolver = context.getContentResolver();
        hVar.m9548a(ByteBuffer.class, new ByteBufferEncoder());
        hVar.m9548a(InputStream.class, new StreamEncoder(bVar));
        hVar.m9545d("Bitmap", ByteBuffer.class, Bitmap.class, qVar);
        hVar.m9545d("Bitmap", InputStream.class, Bitmap.class, qVar2);
        hVar.m9545d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(nVar));
        hVar.m9545d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, d0Var);
        hVar.m9545d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new VideoDecoder(dVar, new VideoDecoder.C4431c(null)));
        UnitModelLoader.C3378a<?> aVar5 = UnitModelLoader.C3378a.f14256a;
        hVar.m9546c(Bitmap.class, Bitmap.class, aVar5);
        hVar.m9545d("Bitmap", Bitmap.class, Bitmap.class, new UnitBitmapDecoder());
        hVar.m9547b(Bitmap.class, cVar2);
        hVar.m9545d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, qVar));
        hVar.m9545d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, qVar2));
        hVar.m9545d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, d0Var));
        hVar.m9547b(BitmapDrawable.class, new BitmapDrawableEncoder(dVar, cVar2));
        hVar.m9545d("Gif", InputStream.class, GifDrawable.class, new StreamGifDecoder(e, aVar2, bVar));
        hVar.m9545d("Gif", ByteBuffer.class, GifDrawable.class, aVar2);
        hVar.m9547b(GifDrawable.class, new GifDrawableEncoder());
        hVar.m9546c(GifDecoder.class, GifDecoder.class, aVar5);
        hVar.m9545d("Bitmap", GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(dVar));
        hVar.m9545d("legacy_append", Uri.class, Drawable.class, dVar3);
        hVar.m9545d("legacy_append", Uri.class, Bitmap.class, new ResourceBitmapDecoder(dVar3, dVar));
        hVar.m9541h(new ByteBufferRewinder.C4726a());
        hVar.m9546c(File.class, ByteBuffer.class, new ByteBufferFileLoader.C3345b());
        hVar.m9546c(File.class, InputStream.class, new FileLoader.C3355e());
        hVar.m9545d("legacy_append", File.class, File.class, new FileDecoder());
        hVar.m9546c(File.class, ParcelFileDescriptor.class, new FileLoader.C3351b());
        hVar.m9546c(File.class, File.class, aVar5);
        hVar.m9541h(new InputStreamRewinder.C2228a(bVar));
        hVar.m9541h(new ParcelFileDescriptorRewinder.C0277a());
        Class cls = Integer.TYPE;
        hVar.m9546c(cls, InputStream.class, cVar);
        hVar.m9546c(cls, ParcelFileDescriptor.class, bVar4);
        hVar.m9546c(Integer.class, InputStream.class, cVar);
        hVar.m9546c(Integer.class, ParcelFileDescriptor.class, bVar4);
        hVar.m9546c(Integer.class, Uri.class, dVar4);
        hVar.m9546c(cls, AssetFileDescriptor.class, aVar3);
        hVar.m9546c(Integer.class, AssetFileDescriptor.class, aVar3);
        hVar.m9546c(cls, Uri.class, dVar4);
        hVar.m9546c(String.class, InputStream.class, new DataUrlLoader.C3348c());
        hVar.m9546c(Uri.class, InputStream.class, new DataUrlLoader.C3348c());
        hVar.m9546c(String.class, InputStream.class, new StringLoader.C3377c());
        hVar.m9546c(String.class, ParcelFileDescriptor.class, new StringLoader.C3376b());
        hVar.m9546c(String.class, AssetFileDescriptor.class, new StringLoader.C3375a());
        hVar.m9546c(Uri.class, InputStream.class, new AssetUriLoader.C3337c(context.getAssets()));
        hVar.m9546c(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.C3336b(context.getAssets()));
        hVar.m9546c(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.C3645a(context));
        hVar.m9546c(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.C3646a(context));
        if (i2 >= 29) {
            hVar.m9546c(Uri.class, InputStream.class, new QMediaStoreUriLoader.C3649c(context));
            hVar.m9546c(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.C3648b(context));
        }
        hVar.m9546c(Uri.class, InputStream.class, new UriLoader.C3383d(contentResolver));
        hVar.m9546c(Uri.class, ParcelFileDescriptor.class, new UriLoader.C3381b(contentResolver));
        hVar.m9546c(Uri.class, AssetFileDescriptor.class, new UriLoader.C3380a(contentResolver));
        hVar.m9546c(Uri.class, InputStream.class, new UrlUriLoader.C3384a());
        hVar.m9546c(URL.class, InputStream.class, new UrlLoader.C3651a());
        hVar.m9546c(Uri.class, File.class, new MediaStoreFileLoader.C3360a(context));
        hVar.m9546c(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.C3644a());
        hVar.m9546c(byte[].class, ByteBuffer.class, new ByteArrayLoader.C3338a());
        hVar.m9546c(byte[].class, InputStream.class, new ByteArrayLoader.C3342d());
        hVar.m9546c(Uri.class, Uri.class, aVar5);
        hVar.m9546c(Drawable.class, Drawable.class, aVar5);
        hVar.m9545d("legacy_append", Drawable.class, Drawable.class, new UnitDrawableDecoder());
        hVar.m9540i(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(resources));
        hVar.m9540i(Bitmap.class, byte[].class, aVar4);
        hVar.m9540i(Drawable.class, byte[].class, new DrawableBytesTranscoder(dVar, aVar4, dVar5));
        hVar.m9540i(GifDrawable.class, byte[].class, dVar5);
        VideoDecoder d0Var2 = new VideoDecoder(dVar, new VideoDecoder.C4432d());
        hVar.m9545d("legacy_append", ByteBuffer.class, Bitmap.class, d0Var2);
        hVar.m9545d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, d0Var2));
        this.f6419c = new GlideContext(context, bVar, hVar, new ImageViewTargetFactory(), aVar, map, list, lVar, fVar, i);
    }

    /* renamed from: a */
    public static void m9553a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        List<GlideModule> list;
        if (!f6416j) {
            f6416j = true;
            GlideBuilder dVar = new GlideBuilder();
            Context applicationContext = context.getApplicationContext();
            List emptyList = Collections.emptyList();
            if (generatedAppGlideModule == null || generatedAppGlideModule.mo1630c()) {
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Loading Glide modules");
                }
                ArrayList arrayList = new ArrayList();
                try {
                    ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                    if (applicationInfo.metaData != null) {
                        if (Log.isLoggable("ManifestParser", 2)) {
                            Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                        }
                        for (String str : applicationInfo.metaData.keySet()) {
                            if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                                arrayList.add(ManifestParser.m1628a(str));
                                if (Log.isLoggable("ManifestParser", 3)) {
                                    Log.d("ManifestParser", "Loaded Glide module: " + str);
                                }
                            }
                        }
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Finished loading Glide modules");
                        }
                    } else if (Log.isLoggable("ManifestParser", 3)) {
                        Log.d("ManifestParser", "Got null app info metadata");
                    }
                    list = arrayList;
                } catch (PackageManager.NameNotFoundException e) {
                    throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
                }
            } else {
                list = emptyList;
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.mo12050d().isEmpty()) {
                Set<Class<?>> d = generatedAppGlideModule.mo12050d();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    GlideModule cVar = (GlideModule) it.next();
                    if (d.contains(cVar.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + cVar);
                        }
                        it.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                for (GlideModule cVar2 : list) {
                    StringBuilder T = outline.m3646T("Discovered GlideModule from manifest: ");
                    T.append(cVar2.getClass());
                    Log.d("Glide", T.toString());
                }
            }
            dVar.f6438n = generatedAppGlideModule != null ? generatedAppGlideModule.mo12049e() : null;
            for (GlideModule cVar3 : list) {
                cVar3.mo1629a(applicationContext, dVar);
            }
            if (generatedAppGlideModule != null) {
                generatedAppGlideModule.mo1629a(applicationContext, dVar);
            }
            if (dVar.f6431g == null) {
                int a = GlideExecutor.m7074a();
                if (!TextUtils.isEmpty("source")) {
                    dVar.f6431g = new GlideExecutor(new ThreadPoolExecutor(a, a, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new GlideExecutor.ThreadFactoryC3212a("source", GlideExecutor.AbstractC3214b.f13646b, false)));
                } else {
                    throw new IllegalArgumentException(outline.m3662D("Name must be non-null and non-empty, but given: ", "source"));
                }
            }
            if (dVar.f6432h == null) {
                int i = GlideExecutor.f13640c;
                if (!TextUtils.isEmpty("disk-cache")) {
                    dVar.f6432h = new GlideExecutor(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new GlideExecutor.ThreadFactoryC3212a("disk-cache", GlideExecutor.AbstractC3214b.f13646b, true)));
                } else {
                    throw new IllegalArgumentException(outline.m3662D("Name must be non-null and non-empty, but given: ", "disk-cache"));
                }
            }
            if (dVar.f6439o == null) {
                int i2 = GlideExecutor.m7074a() >= 4 ? 2 : 1;
                if (!TextUtils.isEmpty("animation")) {
                    dVar.f6439o = new GlideExecutor(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new GlideExecutor.ThreadFactoryC3212a("animation", GlideExecutor.AbstractC3214b.f13646b, true)));
                } else {
                    throw new IllegalArgumentException(outline.m3662D("Name must be non-null and non-empty, but given: ", "animation"));
                }
            }
            if (dVar.f6434j == null) {
                dVar.f6434j = new MemorySizeCalculator(new MemorySizeCalculator.C3027a(applicationContext));
            }
            if (dVar.f6435k == null) {
                dVar.f6435k = new DefaultConnectivityMonitorFactory();
            }
            if (dVar.f6428d == null) {
                int i3 = dVar.f6434j.f13063a;
                if (i3 > 0) {
                    dVar.f6428d = new LruBitmapPool(i3);
                } else {
                    dVar.f6428d = new BitmapPoolAdapter();
                }
            }
            if (dVar.f6429e == null) {
                dVar.f6429e = new LruArrayPool(dVar.f6434j.f13066d);
            }
            if (dVar.f6430f == null) {
                dVar.f6430f = new LruResourceCache(dVar.f6434j.f13064b);
            }
            if (dVar.f6433i == null) {
                dVar.f6433i = new C3025g(applicationContext);
            }
            if (dVar.f6427c == null) {
                dVar.f6427c = new Engine(dVar.f6430f, dVar.f6433i, dVar.f6432h, dVar.f6431g, new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, GlideExecutor.f13639b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new GlideExecutor.ThreadFactoryC3212a("source-unlimited", GlideExecutor.AbstractC3214b.f13646b, false))), dVar.f6439o, false);
            }
            List<RequestListener<Object>> list2 = dVar.f6440p;
            if (list2 == null) {
                dVar.f6440p = Collections.emptyList();
            } else {
                dVar.f6440p = Collections.unmodifiableList(list2);
            }
            GlideExperiments.C1230a aVar = dVar.f6426b;
            Objects.requireNonNull(aVar);
            GlideExperiments fVar = new GlideExperiments(aVar);
            Glide cVar4 = new Glide(applicationContext, dVar.f6427c, dVar.f6430f, dVar.f6428d, dVar.f6429e, new RequestManagerRetriever(dVar.f6438n, fVar), dVar.f6435k, dVar.f6436l, dVar.f6437m, dVar.f6425a, dVar.f6440p, fVar);
            for (GlideModule cVar5 : list) {
                try {
                    cVar5.mo1626b(applicationContext, cVar4, cVar4.f6420d);
                } catch (AbstractMethodError e2) {
                    StringBuilder T2 = outline.m3646T("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                    T2.append(cVar5.getClass().getName());
                    throw new IllegalStateException(T2.toString(), e2);
                }
            }
            if (generatedAppGlideModule != null) {
                generatedAppGlideModule.mo1626b(applicationContext, cVar4, cVar4.f6420d);
            }
            applicationContext.registerComponentCallbacks(cVar4);
            f6415i = cVar4;
            f6416j = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    /* renamed from: b */
    public static Glide m9552b(Context context) {
        if (f6415i == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e) {
                m9550d(e);
                throw null;
            } catch (InstantiationException e2) {
                m9550d(e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                m9550d(e3);
                throw null;
            } catch (InvocationTargetException e4) {
                m9550d(e4);
                throw null;
            }
            synchronized (Glide.class) {
                if (f6415i == null) {
                    m9553a(context, generatedAppGlideModule);
                }
            }
        }
        return f6415i;
    }

    /* renamed from: c */
    public static RequestManagerRetriever m9551c(Context context) {
        Objects.requireNonNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m9552b(context).f6422f;
    }

    /* renamed from: d */
    public static void m9550d(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: e */
    public static RequestManager m9549e(Fragment mVar) {
        View view;
        RequestManagerRetriever c = m9551c(mVar.m968B());
        Objects.requireNonNull(c);
        Objects.requireNonNull(mVar.m968B(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C1479j.m9249h()) {
            return c.m1916c(mVar.m968B().getApplicationContext());
        }
        if (mVar.m898y() != null) {
            c.f23227f.mo1923a(mVar.m898y());
        }
        return c.m1911h(mVar.m968B(), mVar.m970A(), mVar, mVar.m929V() && !mVar.f26032y && (view = mVar.f25994P) != null && view.getWindowToken() != null && mVar.f25994P.getVisibility() == 0);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        C1479j.m9256a();
        ((LruCache) this.f6418b).m9259e(0L);
        this.f6417a.mo7529b();
        this.f6421e.mo7540b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        long j;
        C1479j.m9256a();
        synchronized (this.f6424h) {
            for (RequestManager jVar : this.f6424h) {
                Objects.requireNonNull(jVar);
            }
        }
        LruResourceCache hVar = (LruResourceCache) this.f6418b;
        Objects.requireNonNull(hVar);
        if (i >= 40) {
            hVar.m9259e(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (hVar) {
                j = hVar.f7204b;
            }
            hVar.m9259e(j / 2);
        }
        this.f6417a.mo7530a(i);
        this.f6421e.mo7541a(i);
    }
}
