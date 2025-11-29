package com.opensource.svgaplayer;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.util.Log;
import com.one.cucumber.constants.C8899c;
import com.opensource.svgaplayer.proto.MovieEntity;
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
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19575aq;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.p507io.C19491b;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;
import org.json.JSONObject;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u0003012B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u001a\u0010\u0018\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J*\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ \u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!H\u0002J\u000e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0003J\u001a\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u001a\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000eH\u0002J,\u0010,\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u001a\u0010,\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u001a\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010.\u001a\u0004\u0018\u00010!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010/\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAParser;", "", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fileDownloader", "Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "getFileDownloader", "()Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "setFileDownloader", "(Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;)V", "buildCacheDir", "Ljava/io/File;", "cacheKey", "", "buildCacheKey", "url", "Ljava/net/URL;", "str", "decodeFromAssets", "", "name", "callback", "Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "decodeFromCacheKey", "decodeFromInputStream", "inputStream", "Ljava/io/InputStream;", "closeInputStream", "", "decodeFromURL", "Lkotlin/Function0;", "inflate", "", "byteArray", "init", "context", "invokeCompleteCallback", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "invokeErrorCallback", C8899c.C8901b.f28960e, "Ljava/lang/Exception;", "isCached", "parse", "assetsName", "readAsBytes", "unzip", "Companion", "FileDownloader", "ParseCompletion", "library_release"})
/* renamed from: com.opensource.svgaplayer.g */
/* loaded from: classes3.dex */
public final class C11180g {

    /* renamed from: a */
    public static final C11181a f38224a = new C11181a(null);

    /* renamed from: d */
    private static ExecutorService f38225d = Executors.newCachedThreadPool();

    /* renamed from: e */
    private static C11180g f38226e = new C11180g(null);
    @AbstractC21186d

    /* renamed from: b */
    private C11182b f38227b = new C11182b();

    /* renamed from: c */
    private Context f38228c;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAParser$ParseCompletion;", "", "onComplete", "", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "onError", "library_release"})
    /* renamed from: com.opensource.svgaplayer.g$c */
    /* loaded from: classes4.dex */
    public interface AbstractC11184c {
        void onComplete(@AbstractC21186d C11190i iVar);

        void onError();
    }

    public C11180g(@AbstractC21187e Context context) {
        this.f38228c = context;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J`\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f2%\u0010\u0014\u001a!\u0012\u0017\u0012\u00150\u0015j\u0002`\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0018"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAParser$FileDownloader;", "", "()V", "noCache", "", "getNoCache", "()Z", "setNoCache", "(Z)V", "resume", "Lkotlin/Function0;", "", "url", "Ljava/net/URL;", "complete", "Lkotlin/Function1;", "Ljava/io/InputStream;", "Lkotlin/ParameterName;", "name", "inputStream", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", C8899c.C8901b.f28960e, "library_release"})
    /* renamed from: com.opensource.svgaplayer.g$b */
    /* loaded from: classes4.dex */
    public static class C11182b {

        /* renamed from: a */
        private boolean f38229a;

        /* renamed from: a */
        public final void m34333a(boolean z) {
            this.f38229a = z;
        }

        /* renamed from: a */
        public final boolean m34335a() {
            return this.f38229a;
        }

        @AbstractC21186d
        /* renamed from: a */
        public AbstractC19517a<C19193bi> m34334a(@AbstractC21186d URL url, @AbstractC21186d AbstractC19518b<? super InputStream, C19193bi> complete, @AbstractC21186d AbstractC19518b<? super Exception, C19193bi> failure) {
            C19563ae.m10736f(url, "url");
            C19563ae.m10736f(complete, "complete");
            C19563ae.m10736f(failure, "failure");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            SVGAParser$FileDownloader$resume$cancelBlock$1 sVGAParser$FileDownloader$resume$cancelBlock$1 = new SVGAParser$FileDownloader$resume$cancelBlock$1(booleanRef);
            C11180g.f38224a.m34339a().execute(new RunnableC11183a(url, booleanRef, complete, failure));
            return sVGAParser$FileDownloader$resume$cancelBlock$1;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "run"})
        /* renamed from: com.opensource.svgaplayer.g$b$a */
        /* loaded from: classes4.dex */
        public static final class RunnableC11183a implements Runnable {

            /* renamed from: b */
            final /* synthetic */ URL f38231b;

            /* renamed from: c */
            final /* synthetic */ Ref.BooleanRef f38232c;

            /* renamed from: d */
            final /* synthetic */ AbstractC19518b f38233d;

            /* renamed from: e */
            final /* synthetic */ AbstractC19518b f38234e;

            RunnableC11183a(URL url, Ref.BooleanRef booleanRef, AbstractC19518b bVar, AbstractC19518b bVar2) {
                this.f38231b = url;
                this.f38232c = booleanRef;
                this.f38233d = bVar;
                this.f38234e = bVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int read;
                try {
                    if (HttpResponseCache.getInstalled() == null && !C11182b.this.m34335a()) {
                        Log.e("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                        Log.e("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                    }
                    URLConnection openConnection = this.f38231b.openConnection();
                    if (!(openConnection instanceof HttpURLConnection)) {
                        openConnection = null;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                    if (httpURLConnection != null) {
                        httpURLConnection.setConnectTimeout(20000);
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.connect();
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Throwable th = null;
                        InputStream inputStream2 = inputStream;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Throwable th2 = null;
                        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                        byte[] bArr = new byte[4096];
                        while (!this.f38232c.element && (read = inputStream2.read(bArr, 0, 4096)) != -1) {
                            byteArrayOutputStream2.write(bArr, 0, read);
                        }
                        if (this.f38232c.element) {
                            C19491b.m10940a(byteArrayOutputStream, th2);
                            C19491b.m10940a(inputStream, th);
                            return;
                        }
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
                        Throwable th3 = null;
                        this.f38233d.invoke(byteArrayInputStream);
                        C19193bi biVar = C19193bi.f59810a;
                        C19491b.m10940a(byteArrayInputStream, th3);
                        C19193bi biVar2 = C19193bi.f59810a;
                        C19491b.m10940a(byteArrayOutputStream, th2);
                        C19193bi biVar3 = C19193bi.f59810a;
                        C19491b.m10940a(inputStream, th);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f38234e.invoke(e);
                }
            }
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C11182b m34372a() {
        return this.f38227b;
    }

    /* renamed from: a */
    public final void m34370a(@AbstractC21186d C11182b bVar) {
        C19563ae.m10736f(bVar, "<set-?>");
        this.f38227b = bVar;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m10020e = {"Lcom/opensource/svgaplayer/SVGAParser$Companion;", "", "()V", "mShareParser", "Lcom/opensource/svgaplayer/SVGAParser;", "threadPoolExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getThreadPoolExecutor$library_release", "()Ljava/util/concurrent/ExecutorService;", "setThreadPoolExecutor$library_release", "(Ljava/util/concurrent/ExecutorService;)V", "setThreadPoolExecutor", "", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "shareParser", "library_release"})
    /* renamed from: com.opensource.svgaplayer.g$a */
    /* loaded from: classes4.dex */
    public static final class C11181a {
        private C11181a() {
        }

        public /* synthetic */ C11181a(C19599u uVar) {
            this();
        }

        /* renamed from: a */
        public final ExecutorService m34339a() {
            return C11180g.f38225d;
        }

        /* renamed from: a */
        public final void m34338a(ExecutorService executorService) {
            C11180g.f38225d = executorService;
        }

        /* renamed from: a */
        public final void m34337a(@AbstractC21186d ThreadPoolExecutor executor) {
            C19563ae.m10736f(executor, "executor");
            m34338a((ExecutorService) executor);
        }

        @AbstractC21186d
        /* renamed from: b */
        public final C11180g m34336b() {
            return C11180g.f38226e;
        }
    }

    /* renamed from: a */
    public final void m34371a(@AbstractC21186d Context context) {
        C19563ae.m10736f(context, "context");
        this.f38228c = context;
    }

    /* renamed from: a */
    public final void m34353a(@AbstractC21186d String name, @AbstractC21187e AbstractC11184c cVar) {
        AssetManager assets;
        InputStream open;
        C19563ae.m10736f(name, "name");
        if (this.f38228c == null) {
            Log.e("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        try {
            Context context = this.f38228c;
            if (context != null && (assets = context.getAssets()) != null && (open = assets.open(name)) != null) {
                m34356a(open, m34345b("file:///assets/" + name), cVar, true);
            }
        } catch (Exception e) {
            m34355a(e, cVar);
        }
    }

    @AbstractC21187e
    /* renamed from: a */
    public final AbstractC19517a<C19193bi> m34351a(@AbstractC21186d URL url, @AbstractC21187e AbstractC11184c cVar) {
        C19563ae.m10736f(url, "url");
        if (!m34354a(m34352a(url))) {
            return this.f38227b.m34334a(url, new SVGAParser$decodeFromURL$2(this, url, cVar), new SVGAParser$decodeFromURL$3(this, cVar));
        }
        f38225d.execute(new RunnableC11186e(url, cVar));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "run"})
    /* renamed from: com.opensource.svgaplayer.g$e */
    /* loaded from: classes4.dex */
    public static final class RunnableC11186e implements Runnable {

        /* renamed from: b */
        final /* synthetic */ URL f38241b;

        /* renamed from: c */
        final /* synthetic */ AbstractC11184c f38242c;

        RunnableC11186e(URL url, AbstractC11184c cVar) {
            this.f38241b = url;
            this.f38242c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C11180g gVar = C11180g.this;
            gVar.m34340c(gVar.m34352a(this.f38241b), this.f38242c);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m34365a(C11180g gVar, InputStream inputStream, String str, AbstractC11184c cVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        gVar.m34356a(inputStream, str, cVar, z);
    }

    /* renamed from: a */
    public final void m34356a(@AbstractC21186d InputStream inputStream, @AbstractC21186d String cacheKey, @AbstractC21187e AbstractC11184c cVar, boolean z) {
        C19563ae.m10736f(inputStream, "inputStream");
        C19563ae.m10736f(cacheKey, "cacheKey");
        f38225d.execute(new RunnableC11185d(inputStream, cacheKey, cVar, z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "run"})
    /* renamed from: com.opensource.svgaplayer.g$d */
    /* loaded from: classes4.dex */
    public static final class RunnableC11185d implements Runnable {

        /* renamed from: b */
        final /* synthetic */ InputStream f38236b;

        /* renamed from: c */
        final /* synthetic */ String f38237c;

        /* renamed from: d */
        final /* synthetic */ AbstractC11184c f38238d;

        /* renamed from: e */
        final /* synthetic */ boolean f38239e;

        RunnableC11185d(InputStream inputStream, String str, AbstractC11184c cVar, boolean z) {
            this.f38236b = inputStream;
            this.f38237c = str;
            this.f38238d = cVar;
            this.f38239e = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    byte[] a = C11180g.this.m34358a(this.f38236b);
                    if (a != null) {
                        if (a.length > 4 && a[0] == 80 && a[1] == 75 && a[2] == 3 && a[3] == 4) {
                            if (!C11180g.this.m34341c(this.f38237c).exists()) {
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a);
                                th = null;
                                try {
                                    C11180g.this.m34357a(byteArrayInputStream, this.f38237c);
                                    C19193bi biVar = C19193bi.f59810a;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } finally {
                                        C19491b.m10940a(byteArrayInputStream, th);
                                    }
                                }
                            }
                            C11180g.this.m34340c(this.f38237c, this.f38238d);
                        } else {
                            byte[] a2 = C11180g.this.m34349a(a);
                            if (a2 != null) {
                                MovieEntity decode = MovieEntity.ADAPTER.decode(a2);
                                C19563ae.m10749b(decode, "MovieEntity.ADAPTER.decode(it)");
                                C11190i iVar = new C11190i(decode, new File(this.f38237c));
                                iVar.m34322a(new C11151x384fd0b9(iVar, this));
                            }
                        }
                    }
                    if (!this.f38239e) {
                        return;
                    }
                } catch (Exception e) {
                    C11180g.this.m34355a(e, this.f38238d);
                    if (!this.f38239e) {
                        return;
                    }
                }
                this.f38236b.close();
            } catch (Throwable th2) {
                if (this.f38239e) {
                    this.f38236b.close();
                }
                throw th2;
            }
        }
    }

    @AbstractC19199c(m14071a = "This method has been deprecated from 2.4.0.", m14070b = @AbstractC19146af(m14500a = "this.decodeFromAssets(assetsName, callback)", m14499b = {}))
    /* renamed from: b */
    public final void m34344b(@AbstractC21186d String assetsName, @AbstractC21187e AbstractC11184c cVar) {
        C19563ae.m10736f(assetsName, "assetsName");
        m34353a(assetsName, cVar);
    }

    @AbstractC19199c(m14071a = "This method has been deprecated from 2.4.0.", m14070b = @AbstractC19146af(m14500a = "this.decodeFromURL(url, callback)", m14499b = {}))
    /* renamed from: b */
    public final void m34343b(@AbstractC21186d URL url, @AbstractC21187e AbstractC11184c cVar) {
        C19563ae.m10736f(url, "url");
        m34351a(url, cVar);
    }

    @AbstractC19199c(m14071a = "This method has been deprecated from 2.4.0.", m14070b = @AbstractC19146af(m14500a = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)", m14499b = {}))
    /* renamed from: b */
    public static /* synthetic */ void m34347b(C11180g gVar, InputStream inputStream, String str, AbstractC11184c cVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        gVar.m34346b(inputStream, str, cVar, z);
    }

    @AbstractC19199c(m14071a = "This method has been deprecated from 2.4.0.", m14070b = @AbstractC19146af(m14500a = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)", m14499b = {}))
    /* renamed from: b */
    public final void m34346b(@AbstractC21186d InputStream inputStream, @AbstractC21186d String cacheKey, @AbstractC21187e AbstractC11184c cVar, boolean z) {
        C19563ae.m10736f(inputStream, "inputStream");
        C19563ae.m10736f(cacheKey, "cacheKey");
        m34356a(inputStream, cacheKey, cVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m34359a(C11190i iVar, AbstractC11184c cVar) {
        if (this.f38228c == null) {
            Log.e("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        Context context = this.f38228c;
        new Handler(context != null ? context.getMainLooper() : null).post(new RunnableC11187f(cVar, iVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "run"})
    /* renamed from: com.opensource.svgaplayer.g$f */
    /* loaded from: classes4.dex */
    public static final class RunnableC11187f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC11184c f38243a;

        /* renamed from: b */
        final /* synthetic */ C11190i f38244b;

        RunnableC11187f(AbstractC11184c cVar, C11190i iVar) {
            this.f38243a = cVar;
            this.f38244b = iVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC11184c cVar = this.f38243a;
            if (cVar != null) {
                cVar.onComplete(this.f38244b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m34355a(Exception exc, AbstractC11184c cVar) {
        exc.printStackTrace();
        if (this.f38228c == null) {
            Log.e("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        Context context = this.f38228c;
        new Handler(context != null ? context.getMainLooper() : null).post(new RunnableC11188g(cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 13}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "", "run"})
    /* renamed from: com.opensource.svgaplayer.g$g */
    /* loaded from: classes4.dex */
    public static final class RunnableC11188g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC11184c f38245a;

        RunnableC11188g(AbstractC11184c cVar) {
            this.f38245a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC11184c cVar = this.f38245a;
            if (cVar != null) {
                cVar.onError();
            }
        }
    }

    /* renamed from: a */
    private final boolean m34354a(String str) {
        return m34341c(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m34340c(String str, AbstractC11184c cVar) {
        File cacheDir;
        if (this.f38228c == null) {
            Log.e("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.f38228c;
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
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    Throwable th = null;
                    MovieEntity decode = MovieEntity.ADAPTER.decode(fileInputStream);
                    C19563ae.m10749b(decode, "MovieEntity.ADAPTER.decode(it)");
                    m34359a(new C11190i(decode, file), cVar);
                    C19193bi biVar = C19193bi.f59810a;
                    C19491b.m10940a(fileInputStream, th);
                } catch (Exception e) {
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
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    Throwable th2 = null;
                    FileInputStream fileInputStream3 = fileInputStream2;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Throwable th3 = null;
                    ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = fileInputStream3.read(bArr, 0, bArr.length);
                        if (read == -1) {
                            m34359a(new C11190i(new JSONObject(byteArrayOutputStream2.toString()), file), cVar);
                            C19193bi biVar2 = C19193bi.f59810a;
                            C19491b.m10940a(byteArrayOutputStream, th3);
                            C19193bi biVar3 = C19193bi.f59810a;
                            C19491b.m10940a(fileInputStream2, th2);
                            return;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                } catch (Exception e2) {
                    file.delete();
                    file3.delete();
                    throw e2;
                }
            }
        } catch (Exception e3) {
            m34355a(e3, cVar);
        }
    }

    /* renamed from: b */
    private final String m34345b(String str) {
        byte[] digest;
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        Charset forName = Charset.forName("UTF-8");
        C19563ae.m10749b(forName, "Charset.forName(charsetName)");
        if (str != null) {
            byte[] bytes = str.getBytes(forName);
            C19563ae.m10749b(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            String str2 = "";
            for (byte b : messageDigest.digest()) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                C19575aq aqVar = C19575aq.f60116a;
                Object[] objArr = {Byte.valueOf(b)};
                String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
                C19563ae.m10749b(format, "java.lang.String.format(format, *args)");
                sb.append(format);
                str2 = sb.toString();
            }
            return str2;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final String m34352a(URL url) {
        String url2 = url.toString();
        C19563ae.m10749b(url2, "url.toString()");
        return m34345b(url2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final File m34341c(String str) {
        File cacheDir;
        StringBuilder sb = new StringBuilder();
        Context context = this.f38228c;
        sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath());
        sb.append("/");
        sb.append(str);
        sb.append("/");
        return new File(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final byte[] m34358a(InputStream inputStream) {
        th = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[2048];
            while (true) {
                int read = inputStream.read(bArr, 0, 2048);
                if (read <= 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final byte[] m34349a(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        th = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int inflate = inflater.inflate(bArr2, 0, 2048);
                if (inflate <= 0) {
                    inflater.end();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, inflate);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m34357a(InputStream inputStream, String str) {
        int i;
        i = C11189h.f38246a;
        synchronized (Integer.valueOf(i)) {
            File c = m34341c(str);
            c.mkdirs();
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                Throwable th = null;
                try {
                    ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
                    Throwable th2 = null;
                    ZipInputStream zipInputStream2 = zipInputStream;
                    while (true) {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry != null) {
                            String name = nextEntry.getName();
                            C19563ae.m10749b(name, "zipItem.name");
                            if (!C19769o.m9595e((CharSequence) name, (CharSequence) "/", false, 2, (Object) null)) {
                                FileOutputStream fileOutputStream = new FileOutputStream(new File(c, nextEntry.getName()));
                                Throwable th3 = null;
                                FileOutputStream fileOutputStream2 = fileOutputStream;
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int read = zipInputStream2.read(bArr);
                                    if (read <= 0) {
                                        break;
                                    }
                                    fileOutputStream2.write(bArr, 0, read);
                                }
                                C19193bi biVar = C19193bi.f59810a;
                                C19491b.m10940a(fileOutputStream, th3);
                                zipInputStream2.closeEntry();
                            }
                        } else {
                            C19193bi biVar2 = C19193bi.f59810a;
                            C19491b.m10940a(zipInputStream, th2);
                            C19193bi biVar3 = C19193bi.f59810a;
                            C19491b.m10940a(bufferedInputStream, th);
                            C19193bi biVar4 = C19193bi.f59810a;
                        }
                    }
                } finally {
                    try {
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (Exception e) {
                c.delete();
                throw e;
            }
        }
    }
}
