package com.slzhibo.library.p018ui.view.widget.svga;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.slzhibo.library.p018ui.view.widget.svga.proto.MovieEntity;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p361j.p362f.C5804c;
import p509g.C6223e;
import p509g.p513h.Closeable;
import p509g.p514i.p515a.AbstractC6236a;
import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: SVGAParser.kt */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser */
/* loaded from: classes2.dex */
public final class SVGAParser {

    /* renamed from: a */
    public Context f9366a;

    /* renamed from: b */
    public volatile int f9367b;

    /* renamed from: c */
    public volatile int f9368c;

    /* renamed from: d */
    public FileDownloader f9369d;

    /* renamed from: g */
    public static final C3035b f9365g = new C3035b(null);

    /* renamed from: e */
    public static final AtomicInteger f9363e = new AtomicInteger(0);

    /* renamed from: f */
    public static ExecutorService f9364f = Executors.newCachedThreadPool(ThreadFactoryC3034a.f9376b);

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$FileDownloader */
    /* loaded from: classes2.dex */
    public static class FileDownloader {

        /* renamed from: a */
        public boolean f9370a;

        /* compiled from: SVGAParser.kt */
        /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$FileDownloader$a */
        /* loaded from: classes2.dex */
        public static final class RunnableC3033a implements Runnable {

            /* renamed from: c */
            public final /* synthetic */ URL f9372c;

            /* renamed from: d */
            public final /* synthetic */ Ref$BooleanRef f9373d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC6237b f9374e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC6237b f9375f;

            public RunnableC3033a(URL url, Ref$BooleanRef ref$BooleanRef, AbstractC6237b bVar, AbstractC6237b bVar2) {
                this.f9372c = url;
                this.f9373d = ref$BooleanRef;
                this.f9374e = bVar;
                this.f9375f = bVar2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5804c.f19144a.m2733c("SVGAParser", "================ svga file download start ================");
                    if (HttpResponseCache.getInstalled() == null && !FileDownloader.this.m13342a()) {
                        C5804c.f19144a.m2734b("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                        C5804c.f19144a.m2734b("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                    }
                    URLConnection openConnection = this.f9372c.openConnection();
                    th = 0;
                    if (!(openConnection instanceof HttpURLConnection)) {
                        openConnection = th;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    if (httpURLConnection != null) {
                        httpURLConnection.setConnectTimeout(20000);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.connect();
                        ByteArrayOutputStream inputStream = httpURLConnection.getInputStream();
                        inputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                if (this.f9373d.element) {
                                    C5804c.f19144a.m2732d("SVGAParser", "================ svga file download canceled ================");
                                    break;
                                }
                                int read = inputStream.read(bArr, 0, 4096);
                                if (read == -1) {
                                    break;
                                }
                                inputStream.write(bArr, 0, read);
                            }
                            if (this.f9373d.element) {
                                C5804c.f19144a.m2732d("SVGAParser", "================ svga file download canceled ================");
                                Closeable.m385a(inputStream, th);
                                return;
                            }
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(inputStream.toByteArray());
                            C5804c.f19144a.m2733c("SVGAParser", "================ svga file download complete ================");
                            this.f9374e.invoke(byteArrayInputStream);
                            C6223e eVar = C6223e.f20863a;
                            Closeable.m385a(byteArrayInputStream, th);
                            C6223e eVar2 = C6223e.f20863a;
                            Closeable.m385a(inputStream, th);
                            C6223e eVar3 = C6223e.f20863a;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                Closeable.m385a(inputStream, th);
                            }
                        }
                    }
                } catch (Exception e) {
                    C5804c.f19144a.m2734b("SVGAParser", "================ svga file download fail ================");
                    C5804c cVar = C5804c.f19144a;
                    cVar.m2734b("SVGAParser", "error: " + e.getMessage());
                    e.printStackTrace();
                    this.f9375f.invoke(e);
                }
            }
        }

        /* renamed from: a */
        public final boolean m13342a() {
            return this.f9370a;
        }

        /* renamed from: a */
        public AbstractC6236a<C6223e> m13341a(URL url, AbstractC6237b<? super InputStream, C6223e> bVar, AbstractC6237b<? super Exception, C6223e> bVar2) {
            Intrinsics.m373b(url, "url");
            Intrinsics.m373b(bVar, "complete");
            Intrinsics.m373b(bVar2, "failure");
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = false;
            SVGAParser$FileDownloader$resume$cancelBlock$1 sVGAParser$FileDownloader$resume$cancelBlock$1 = new SVGAParser$FileDownloader$resume$cancelBlock$1(ref$BooleanRef);
            SVGAParser.f9365g.m13340a().execute(new RunnableC3033a(url, ref$BooleanRef, bVar, bVar2));
            return sVGAParser$FileDownloader$resume$cancelBlock$1;
        }
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$a */
    /* loaded from: classes2.dex */
    public static final class ThreadFactoryC3034a implements ThreadFactory {

        /* renamed from: b */
        public static final ThreadFactoryC3034a f9376b = new ThreadFactoryC3034a();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SVGAParser-Thread-" + SVGAParser.f9363e.getAndIncrement());
        }
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$b */
    /* loaded from: classes2.dex */
    public static final class C3035b {
        public C3035b() {
        }

        /* renamed from: a */
        public final ExecutorService m13340a() {
            return SVGAParser.f9364f;
        }

        public /* synthetic */ C3035b(DefaultConstructorMarker bVar) {
            this();
        }
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3036c {
        /* renamed from: a */
        void mo1607a();

        /* renamed from: a */
        void mo1606a(SVGAVideoEntity sVGAVideoEntity);
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC3037d implements Runnable {

        /* renamed from: c */
        public final /* synthetic */ String f9378c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC3036c f9379d;

        public RunnableC3037d(String str, AbstractC3036c cVar) {
            this.f9378c = str;
            this.f9379d = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AssetManager assets;
            InputStream open;
            Context context = SVGAParser.this.f9366a;
            if (context != null && (assets = context.getAssets()) != null && (open = assets.open(this.f9378c)) != null) {
                SVGAParser sVGAParser = SVGAParser.this;
                Intrinsics.m377a((Object) open, "it");
                SVGACache sVGACache = SVGACache.f9342c;
                sVGAParser.m13353a(open, sVGACache.m13391c("file:///assets/" + this.f9378c), this.f9379d, true);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$e */
    /* loaded from: classes2.dex */
    public static final class RunnableC3038e implements Runnable {

        /* renamed from: c */
        public final /* synthetic */ String f9381c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC3036c f9382d;

        public RunnableC3038e(String str, AbstractC3036c cVar) {
            this.f9381c = str;
            this.f9382d = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SVGACache.f9342c.m13398a()) {
                SVGAParser.this.m13344c(this.f9381c, this.f9382d);
            } else {
                SVGAParser.this.m13351a(this.f9381c, this.f9382d);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$f */
    /* loaded from: classes2.dex */
    public static final class RunnableC3039f implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ AbstractC3036c f9383b;

        /* renamed from: c */
        public final /* synthetic */ SVGAVideoEntity f9384c;

        public RunnableC3039f(AbstractC3036c cVar, SVGAVideoEntity sVGAVideoEntity) {
            this.f9383b = cVar;
            this.f9384c = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C5804c.f19144a.m2733c("SVGAParser", "================ parser complete ================");
            AbstractC3036c cVar = this.f9383b;
            if (cVar != null) {
                cVar.mo1606a(this.f9384c);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAParser$g */
    /* loaded from: classes2.dex */
    public static final class RunnableC3040g implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ AbstractC3036c f9385b;

        public RunnableC3040g(AbstractC3036c cVar) {
            this.f9385b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC3036c cVar = this.f9385b;
            if (cVar != null) {
                cVar.mo1607a();
            }
        }
    }

    static {
        new SVGAParser(null);
    }

    public SVGAParser(Context context) {
        this.f9366a = context != null ? context.getApplicationContext() : null;
        SVGACache.f9342c.m13397a(context);
        this.f9369d = new FileDownloader();
    }

    /* renamed from: d */
    public final void m13343d(String str, AbstractC3036c cVar) {
        Intrinsics.m373b(str, "error");
        C5804c.f19144a.m2733c("SVGAParser", str);
        m13352a(new Exception(str), cVar);
    }

    /* renamed from: c */
    public final void m13344c(String str, AbstractC3036c cVar) {
        File cacheDir;
        C5804c.f19144a.m2733c("SVGAParser", "================ decode from cache ================");
        C5804c.f19144a.m2736a("SVGAParser", "decodeFromCacheKey called with cacheKey : " + str);
        if (this.f9366a == null) {
            C5804c.f19144a.m2734b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.f9366a;
            sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath());
            sb.append("/");
            sb.append(str);
            sb.append("/");
            File file = new File(sb.toString());
            File file2 = new File(file, "movie.binary");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                try {
                    C5804c.f19144a.m2733c("SVGAParser", "binary change to entity");
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    C5804c.f19144a.m2733c("SVGAParser", "binary change to entity success");
                    MovieEntity decode = MovieEntity.ADAPTER.decode(fileInputStream);
                    Intrinsics.m377a((Object) decode, "MovieEntity.ADAPTER.decode(it)");
                    m13357a(new SVGAVideoEntity(decode, file, this.f9367b, this.f9368c), cVar);
                    C6223e eVar = C6223e.f20863a;
                    Closeable.m385a(fileInputStream, null);
                } catch (Exception e) {
                    C5804c.f19144a.m2735a("SVGAParser", "binary change to entity fail", e);
                    file.delete();
                    file2.delete();
                    throw e;
                }
            }
            File file3 = new File(file, "movie.spec");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 != null) {
                try {
                    C5804c.f19144a.m2733c("SVGAParser", "spec change to entity");
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = fileInputStream2.read(bArr, 0, bArr.length);
                        if (read == -1) {
                            JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                            C5804c.f19144a.m2733c("SVGAParser", "spec change to entity success");
                            m13357a(new SVGAVideoEntity(jSONObject, file, this.f9367b, this.f9368c), cVar);
                            C6223e eVar2 = C6223e.f20863a;
                            Closeable.m385a(byteArrayOutputStream, null);
                            C6223e eVar3 = C6223e.f20863a;
                            Closeable.m385a(fileInputStream2, null);
                            return;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } catch (Exception e2) {
                    C5804c.f19144a.m2735a("SVGAParser", "spec change to entity fail", e2);
                    file.delete();
                    file3.delete();
                    throw e2;
                }
            }
        } catch (Exception e3) {
            m13352a(e3, cVar);
        }
    }

    /* renamed from: b */
    public final void m13346b(String str, AbstractC3036c cVar) {
        Intrinsics.m373b(str, "name");
        if (this.f9366a == null) {
            C5804c.f19144a.m2734b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            C5804c.f19144a.m2733c("SVGAParser", "================ decode from assets ================");
            f9364f.execute(new RunnableC3037d(str, cVar));
        } catch (Exception e) {
            m13352a(e, cVar);
        }
    }

    /* renamed from: a */
    public final AbstractC6236a<C6223e> m13350a(URL url, AbstractC3036c cVar) {
        Intrinsics.m373b(url, "url");
        if (this.f9366a == null) {
            C5804c.f19144a.m2734b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        C5804c.f19144a.m2733c("SVGAParser", "================ decode from url ================");
        String a = SVGACache.f9342c.m13394a(url);
        if (SVGACache.f9342c.m13389e(a)) {
            C5804c.f19144a.m2733c("SVGAParser", "this url cached");
            f9364f.execute(new RunnableC3038e(a, cVar));
            return null;
        }
        C5804c.f19144a.m2733c("SVGAParser", "no cached, prepare to download");
        return this.f9369d.m13341a(url, new SVGAParser$decodeFromURL$2(this, a, cVar), new SVGAParser$decodeFromURL$3(this, cVar));
    }

    /* renamed from: a */
    public final void m13351a(String str, AbstractC3036c cVar) {
        Intrinsics.m373b(str, "cacheKey");
        File d = SVGACache.f9342c.m13390d(str);
        try {
            C5804c.f19144a.m2733c("SVGAParser", "cache.binary change to entity");
            FileInputStream fileInputStream = new FileInputStream(d);
            try {
                try {
                    byte[] a = m13356a(fileInputStream);
                    if (a != null) {
                        C5804c.f19144a.m2733c("SVGAParser", "cache.inflate start");
                        byte[] a2 = m13349a(a);
                        if (a2 != null) {
                            C5804c.f19144a.m2733c("SVGAParser", "cache.inflate success");
                            MovieEntity decode = MovieEntity.ADAPTER.decode(a2);
                            Intrinsics.m377a((Object) decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                            SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(str), this.f9367b, this.f9368c);
                            sVGAVideoEntity.m13334a(new SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(sVGAVideoEntity, this, str, cVar));
                        } else {
                            m13343d("cache.inflate(bytes) cause exception", cVar);
                        }
                    } else {
                        m13343d("cache.readAsBytes(inputStream) cause exception", cVar);
                    }
                } catch (Exception e) {
                    m13352a(e, cVar);
                }
                C6223e eVar = C6223e.f20863a;
                Closeable.m385a(fileInputStream, null);
            } finally {
                fileInputStream.close();
            }
        } catch (Exception e2) {
            C5804c.f19144a.m2735a("SVGAParser", "cache.binary change to entity fail", e2);
            if (!d.exists()) {
                d = null;
            }
            if (d != null) {
                d.delete();
            }
            m13352a(e2, cVar);
        }
    }

    /* renamed from: a */
    public final void m13354a(InputStream inputStream, String str, AbstractC3036c cVar) {
        Intrinsics.m373b(inputStream, "inputStream");
        Intrinsics.m373b(str, "cacheKey");
        f9364f.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, str, cVar));
    }

    /* renamed from: a */
    public static /* synthetic */ void m13361a(SVGAParser sVGAParser, InputStream inputStream, String str, AbstractC3036c cVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.m13353a(inputStream, str, cVar, z);
    }

    /* renamed from: a */
    public final void m13353a(InputStream inputStream, String str, AbstractC3036c cVar, boolean z) {
        Intrinsics.m373b(inputStream, "inputStream");
        Intrinsics.m373b(str, "cacheKey");
        if (this.f9366a == null) {
            C5804c.f19144a.m2734b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        C5804c.f19144a.m2733c("SVGAParser", "================ decode from input stream ================");
        f9364f.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, cVar, z));
    }

    /* renamed from: a */
    public final void m13357a(SVGAVideoEntity sVGAVideoEntity, AbstractC3036c cVar) {
        new Handler(Looper.getMainLooper()).post(new RunnableC3039f(cVar, sVGAVideoEntity));
    }

    /* renamed from: a */
    public final void m13352a(Exception exc, AbstractC3036c cVar) {
        exc.printStackTrace();
        C5804c.f19144a.m2734b("SVGAParser", "================ parser error ================");
        C5804c.f19144a.m2735a("SVGAParser", "error", exc);
        new Handler(Looper.getMainLooper()).post(new RunnableC3040g(cVar));
    }

    /* renamed from: a */
    public final byte[] m13356a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = inputStream.read(bArr, 0, 2048);
                if (read <= 0) {
                    th = null;
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: a */
    public final byte[] m13349a(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int inflate = inflater.inflate(bArr2, 0, 2048);
                if (inflate <= 0) {
                    inflater.end();
                    th = null;
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, inflate);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public final void m13355a(InputStream inputStream, String str) {
        C5804c.f19144a.m2733c("SVGAParser", "================ unzip prepare ================");
        File b = SVGACache.f9342c.m13392b(str);
        b.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    Intrinsics.m377a((Object) name, "zipItem.name");
                    if (!StringsKt__StringsKt.m73a((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                        String name2 = nextEntry.getName();
                        Intrinsics.m377a((Object) name2, "zipItem.name");
                        if (!StringsKt__StringsKt.m73a((CharSequence) name2, (CharSequence) "/", false, 2, (Object) null)) {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(b, nextEntry.getName()));
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int read = zipInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            C6223e eVar = C6223e.f20863a;
                            Closeable.m385a(fileOutputStream, null);
                            C5804c.f19144a.m2734b("SVGAParser", "================ unzip complete ================");
                            zipInputStream.closeEntry();
                        }
                    }
                } else {
                    C6223e eVar2 = C6223e.f20863a;
                    Closeable.m385a(zipInputStream, null);
                    C6223e eVar3 = C6223e.f20863a;
                    Closeable.m385a(bufferedInputStream, null);
                    return;
                }
            }
        } catch (Exception e) {
            C5804c.f19144a.m2734b("SVGAParser", "================ unzip error ================");
            C5804c.f19144a.m2735a("SVGAParser", "error", e);
            b.delete();
            throw e;
        }
    }
}
