package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import com.slzhibo.library.utils.LogManager;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 52\u00020\u0001:\u0003567B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J \u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J*\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ \u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0002J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003J\u001a\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J,\u0010.\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u001a\u0010.\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u001a\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0012\u00100\u001a\u0004\u0018\u00010%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\rJ\u0018\u00104\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fileDownloader", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;", "getFileDownloader", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;", "setFileDownloader", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;)V", "mContext", "mFrameHeight", "", "mFrameWidth", "_decodeFromCacheKey", "", "cacheKey", "", "callback", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$ParseCompletion;", "_decodeFromInputStream", "inputStream", "Ljava/io/InputStream;", "decodeFromAssets", "name", "decodeFromCacheKey", "decodeFromInputStream", "closeInputStream", "", "decodeFromURL", "Lkotlin/Function0;", "url", "Ljava/net/URL;", "doError", "error", "inflate", "", "byteArray", "init", "invokeCompleteCallback", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "invokeErrorCallback", "e", "Ljava/lang/Exception;", "parse", "assetsName", "readAsBytes", "setFrameSize", "frameWidth", "frameHeight", "unzip", "Companion", "FileDownloader", "ParseCompletion", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGAParser {
    public static final SVGAParser$Companion Companion = new SVGAParser$Companion(null);
    private static final String TAG = "SVGAParser";
    private static SVGAParser mShareParser = new SVGAParser(null);
    private static final AtomicInteger threadNum = new AtomicInteger(0);
    private static ExecutorService threadPoolExecutor = Executors.newCachedThreadPool(SVGAParser$Companion$threadPoolExecutor$1.INSTANCE);
    @NotNull
    private SVGAParser$FileDownloader fileDownloader;
    private Context mContext;
    private volatile int mFrameHeight;
    private volatile int mFrameWidth;

    public SVGAParser(@Nullable Context context) {
        this.mContext = context != null ? context.getApplicationContext() : null;
        SVGACache.INSTANCE.onCreate(context);
        this.fileDownloader = new SVGAParser$FileDownloader();
    }

    @NotNull
    public final SVGAParser$FileDownloader getFileDownloader() {
        return this.fileDownloader;
    }

    public final void setFileDownloader(@NotNull SVGAParser$FileDownloader sVGAParser$FileDownloader) {
        Intrinsics.checkNotNullParameter(sVGAParser$FileDownloader, "<set-?>");
        this.fileDownloader = sVGAParser$FileDownloader;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context.getApplicationContext();
        SVGACache.INSTANCE.onCreate(this.mContext);
    }

    public final void setFrameSize(int i, int i2) {
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
    }

    public final void decodeFromAssets(@NotNull String str, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        Intrinsics.checkNotNullParameter(str, "name");
        Context context = this.mContext;
        String str2 = TAG;
        if (context == null) {
            LogUtils.INSTANCE.error(str2, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            LogUtils.INSTANCE.info(str2, "================ decode from assets ================");
            threadPoolExecutor.execute(new SVGAParser$decodeFromAssets$1(this, str, sVGAParser$ParseCompletion));
        } catch (String str3) {
            invokeErrorCallback(str3, sVGAParser$ParseCompletion);
            sVGAParser$ParseCompletion = new StringBuilder();
            sVGAParser$ParseCompletion.append("e = ");
            sVGAParser$ParseCompletion.append(str3.getLocalizedMessage());
            LogManager.t(sVGAParser$ParseCompletion.toString());
        }
    }

    @Nullable
    public final Function0<Unit> decodeFromURL(@NotNull URL url, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.mContext;
        String str = TAG;
        if (context == null) {
            LogUtils.INSTANCE.error(str, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        LogUtils.INSTANCE.info(str, "================ decode from url ================");
        String buildCacheKey = SVGACache.INSTANCE.buildCacheKey(url);
        if (SVGACache.INSTANCE.isCached(buildCacheKey)) {
            LogUtils.INSTANCE.info(str, "this url cached");
            threadPoolExecutor.execute(new SVGAParser$decodeFromURL$1(this, buildCacheKey, sVGAParser$ParseCompletion));
            return null;
        }
        LogUtils.INSTANCE.info(str, "no cached, prepare to download");
        return this.fileDownloader.resume(url, new SVGAParser$decodeFromURL$2(this, buildCacheKey, sVGAParser$ParseCompletion), new SVGAParser$decodeFromURL$3(this, sVGAParser$ParseCompletion));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void _decodeFromCacheKey(@org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.Nullable com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion r11) {
        /*
        r9 = this;
        r0 = "SVGAParser";
        r1 = "cacheKey";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1);
        r1 = com.slzhibo.library.ui.view.widget.svga.SVGACache.INSTANCE;
        r1 = r1.buildSvgaFile(r10);
        r2 = 0;
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x007f }
        r4 = "cache.binary change to entity";
        r3.info(r0, r4);	 Catch:{ Exception -> 0x007f }
        r3 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x007f }
        r3.<init>(r1);	 Catch:{ Exception -> 0x007f }
        r4 = r9.readAsBytes(r3);	 Catch:{ Exception -> 0x0069 }
        if (r4 == 0) goto L_0x005e;
    L_0x0020:
        r5 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0069 }
        r6 = "cache.inflate start";
        r5.info(r0, r6);	 Catch:{ Exception -> 0x0069 }
        r4 = r9.inflate(r4);	 Catch:{ Exception -> 0x0069 }
        if (r4 == 0) goto L_0x0058;
    L_0x002d:
        r5 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0069 }
        r6 = "cache.inflate success";
        r5.info(r0, r6);	 Catch:{ Exception -> 0x0069 }
        r5 = new com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;	 Catch:{ Exception -> 0x0069 }
        r6 = com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity.ADAPTER;	 Catch:{ Exception -> 0x0069 }
        r4 = r6.decode(r4);	 Catch:{ Exception -> 0x0069 }
        r6 = "MovieEntity.ADAPTER.decode(inflateBytes)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6);	 Catch:{ Exception -> 0x0069 }
        r4 = (com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity) r4;	 Catch:{ Exception -> 0x0069 }
        r6 = new java.io.File;	 Catch:{ Exception -> 0x0069 }
        r6.<init>(r10);	 Catch:{ Exception -> 0x0069 }
        r7 = r9.mFrameWidth;	 Catch:{ Exception -> 0x0069 }
        r8 = r9.mFrameHeight;	 Catch:{ Exception -> 0x0069 }
        r5.<init>(r4, r6, r7, r8);	 Catch:{ Exception -> 0x0069 }
        r4 = new com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1;	 Catch:{ Exception -> 0x0069 }
        r4.<init>(r5, r9, r10, r11);	 Catch:{ Exception -> 0x0069 }
        r5.prepare$TomatoLiveLibrary_zmRelease(r4);	 Catch:{ Exception -> 0x0069 }
        goto L_0x0063;
    L_0x0058:
        r10 = "cache.inflate(bytes) cause exception";
        r9.doError(r10, r11);	 Catch:{ Exception -> 0x0069 }
        goto L_0x0063;
    L_0x005e:
        r10 = "cache.readAsBytes(inputStream) cause exception";
        r9.doError(r10, r11);	 Catch:{ Exception -> 0x0069 }
    L_0x0063:
        r3.close();	 Catch:{ all -> 0x0078 }
        goto L_0x006e;
    L_0x0067:
        r10 = move-exception;
        goto L_0x0074;
    L_0x0069:
        r10 = move-exception;
        r9.invokeErrorCallback(r10, r11);	 Catch:{ all -> 0x0067 }
        goto L_0x0063;
    L_0x006e:
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0078 }
        kotlin.io.CloseableKt.closeFinally(r3, r2);	 Catch:{ Exception -> 0x007f }
        goto L_0x0097;
    L_0x0074:
        r3.close();	 Catch:{ all -> 0x0078 }
        throw r10;	 Catch:{ all -> 0x0078 }
    L_0x0078:
        r10 = move-exception;
        throw r10;	 Catch:{ all -> 0x007a }
    L_0x007a:
        r4 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r10);	 Catch:{ Exception -> 0x007f }
        throw r4;	 Catch:{ Exception -> 0x007f }
    L_0x007f:
        r10 = move-exception;
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r4 = "cache.binary change to entity fail";
        r3.error(r0, r4, r10);
        r0 = r1.exists();
        if (r0 == 0) goto L_0x008e;
    L_0x008d:
        goto L_0x008f;
    L_0x008e:
        r1 = r2;
    L_0x008f:
        if (r1 == 0) goto L_0x0094;
    L_0x0091:
        r1.delete();
    L_0x0094:
        r9.invokeErrorCallback(r10, r11);
    L_0x0097:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser._decodeFromCacheKey(java.lang.String, com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion):void");
    }

    public final void doError(@NotNull String str, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        Intrinsics.checkNotNullParameter(str, "error");
        LogUtils.INSTANCE.info(TAG, str);
        invokeErrorCallback(new Exception(str), sVGAParser$ParseCompletion);
    }

    public final void _decodeFromInputStream(@NotNull InputStream inputStream, @NotNull String str, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        threadPoolExecutor.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, str, sVGAParser$ParseCompletion));
    }

    public static /* synthetic */ void decodeFromInputStream$default(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.decodeFromInputStream(inputStream, str, sVGAParser$ParseCompletion, z);
    }

    public final void decodeFromInputStream(@NotNull InputStream inputStream, @NotNull String str, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion, boolean z) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        Context context = this.mContext;
        String str2 = TAG;
        if (context == null) {
            LogUtils.INSTANCE.error(str2, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        LogUtils.INSTANCE.info(str2, "================ decode from input stream ================");
        threadPoolExecutor.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, sVGAParser$ParseCompletion, z));
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromAssets(assetsName, callback)", imports = {}))
    public final void parse(@NotNull String str, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        Intrinsics.checkNotNullParameter(str, "assetsName");
        decodeFromAssets(str, sVGAParser$ParseCompletion);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromURL(url, callback)", imports = {}))
    public final void parse(@NotNull URL url, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        Intrinsics.checkNotNullParameter(url, "url");
        decodeFromURL(url, sVGAParser$ParseCompletion);
    }

    public static /* synthetic */ void parse$default(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser$ParseCompletion sVGAParser$ParseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.parse(inputStream, str, sVGAParser$ParseCompletion, z);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)", imports = {}))
    public final void parse(@NotNull InputStream inputStream, @NotNull String str, @Nullable SVGAParser$ParseCompletion sVGAParser$ParseCompletion, boolean z) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        decodeFromInputStream(inputStream, str, sVGAParser$ParseCompletion, z);
    }

    private final void invokeCompleteCallback(SVGAVideoEntity sVGAVideoEntity, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        new Handler(Looper.getMainLooper()).post(new SVGAParser$invokeCompleteCallback$1(sVGAParser$ParseCompletion, sVGAVideoEntity));
    }

    private final void invokeErrorCallback(Exception exception, SVGAParser$ParseCompletion sVGAParser$ParseCompletion) {
        exception.printStackTrace();
        LogUtils logUtils = LogUtils.INSTANCE;
        String str = TAG;
        logUtils.error(str, "================ parser error ================");
        LogUtils.INSTANCE.error(str, "error", exception);
        new Handler(Looper.getMainLooper()).post(new SVGAParser$invokeErrorCallback$1(sVGAParser$ParseCompletion));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void decodeFromCacheKey(java.lang.String r10, com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion r11) {
        /*
        r9 = this;
        r0 = "/";
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r2 = "SVGAParser";
        r3 = "================ decode from cache ================";
        r1.info(r2, r3);
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "decodeFromCacheKey called with cacheKey : ";
        r3.append(r4);
        r3.append(r10);
        r3 = r3.toString();
        r1.debug(r2, r3);
        r1 = r9.mContext;
        if (r1 != 0) goto L_0x002e;
    L_0x0025:
        r10 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r11 = "在配置 SVGAParser context 前, 无法解析 SVGA 文件。";
        r10.error(r2, r11);
        return;
    L_0x002e:
        r1 = new java.io.File;	 Catch:{ Exception -> 0x0129 }
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0129 }
        r3.<init>();	 Catch:{ Exception -> 0x0129 }
        r4 = r9.mContext;	 Catch:{ Exception -> 0x0129 }
        r5 = 0;
        if (r4 == 0) goto L_0x0045;
    L_0x003a:
        r4 = r4.getCacheDir();	 Catch:{ Exception -> 0x0129 }
        if (r4 == 0) goto L_0x0045;
    L_0x0040:
        r4 = r4.getAbsolutePath();	 Catch:{ Exception -> 0x0129 }
        goto L_0x0046;
    L_0x0045:
        r4 = r5;
    L_0x0046:
        r3.append(r4);	 Catch:{ Exception -> 0x0129 }
        r3.append(r0);	 Catch:{ Exception -> 0x0129 }
        r3.append(r10);	 Catch:{ Exception -> 0x0129 }
        r3.append(r0);	 Catch:{ Exception -> 0x0129 }
        r10 = r3.toString();	 Catch:{ Exception -> 0x0129 }
        r1.<init>(r10);	 Catch:{ Exception -> 0x0129 }
        r10 = new java.io.File;	 Catch:{ Exception -> 0x0129 }
        r0 = "movie.binary";
        r10.<init>(r1, r0);	 Catch:{ Exception -> 0x0129 }
        r0 = r10.isFile();	 Catch:{ Exception -> 0x0129 }
        if (r0 == 0) goto L_0x0067;
    L_0x0066:
        goto L_0x0068;
    L_0x0067:
        r10 = r5;
    L_0x0068:
        if (r10 == 0) goto L_0x00b2;
    L_0x006a:
        r0 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x00a3 }
        r3 = "binary change to entity";
        r0.info(r2, r3);	 Catch:{ Exception -> 0x00a3 }
        r0 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x00a3 }
        r0.<init>(r10);	 Catch:{ Exception -> 0x00a3 }
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x009c }
        r4 = "binary change to entity success";
        r3.info(r2, r4);	 Catch:{ all -> 0x009c }
        r3 = new com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;	 Catch:{ all -> 0x009c }
        r4 = com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity.ADAPTER;	 Catch:{ all -> 0x009c }
        r4 = r4.decode(r0);	 Catch:{ all -> 0x009c }
        r6 = "MovieEntity.ADAPTER.decode(it)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6);	 Catch:{ all -> 0x009c }
        r4 = (com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity) r4;	 Catch:{ all -> 0x009c }
        r6 = r9.mFrameWidth;	 Catch:{ all -> 0x009c }
        r7 = r9.mFrameHeight;	 Catch:{ all -> 0x009c }
        r3.<init>(r4, r1, r6, r7);	 Catch:{ all -> 0x009c }
        r9.invokeCompleteCallback(r3, r11);	 Catch:{ all -> 0x009c }
        r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x009c }
        kotlin.io.CloseableKt.closeFinally(r0, r5);	 Catch:{ Exception -> 0x00a3 }
        goto L_0x00b2;
    L_0x009c:
        r3 = move-exception;
        throw r3;	 Catch:{ all -> 0x009e }
    L_0x009e:
        r4 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r3);	 Catch:{ Exception -> 0x00a3 }
        throw r4;	 Catch:{ Exception -> 0x00a3 }
    L_0x00a3:
        r0 = move-exception;
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0129 }
        r4 = "binary change to entity fail";
        r3.error(r2, r4, r0);	 Catch:{ Exception -> 0x0129 }
        r1.delete();	 Catch:{ Exception -> 0x0129 }
        r10.delete();	 Catch:{ Exception -> 0x0129 }
        throw r0;	 Catch:{ Exception -> 0x0129 }
    L_0x00b2:
        r10 = new java.io.File;	 Catch:{ Exception -> 0x0129 }
        r0 = "movie.spec";
        r10.<init>(r1, r0);	 Catch:{ Exception -> 0x0129 }
        r0 = r10.isFile();	 Catch:{ Exception -> 0x0129 }
        if (r0 == 0) goto L_0x00c0;
    L_0x00bf:
        goto L_0x00c1;
    L_0x00c0:
        r10 = r5;
    L_0x00c1:
        if (r10 == 0) goto L_0x012d;
    L_0x00c3:
        r0 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x011a }
        r3 = "spec change to entity";
        r0.info(r2, r3);	 Catch:{ Exception -> 0x011a }
        r0 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x011a }
        r0.<init>(r10);	 Catch:{ Exception -> 0x011a }
        r3 = new java.io.ByteArrayOutputStream;	 Catch:{ all -> 0x0113 }
        r3.<init>();	 Catch:{ all -> 0x0113 }
        r4 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        r4 = new byte[r4];	 Catch:{ all -> 0x010c }
    L_0x00d8:
        r6 = r4.length;	 Catch:{ all -> 0x010c }
        r7 = 0;
        r6 = r0.read(r4, r7, r6);	 Catch:{ all -> 0x010c }
        r8 = -1;
        if (r6 != r8) goto L_0x0108;
    L_0x00e1:
        r4 = r3.toString();	 Catch:{ all -> 0x010c }
        r6 = new org.json.JSONObject;	 Catch:{ all -> 0x010c }
        r6.<init>(r4);	 Catch:{ all -> 0x010c }
        r4 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x010c }
        r7 = "spec change to entity success";
        r4.info(r2, r7);	 Catch:{ all -> 0x010c }
        r4 = new com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;	 Catch:{ all -> 0x010c }
        r7 = r9.mFrameWidth;	 Catch:{ all -> 0x010c }
        r8 = r9.mFrameHeight;	 Catch:{ all -> 0x010c }
        r4.<init>(r6, r1, r7, r8);	 Catch:{ all -> 0x010c }
        r9.invokeCompleteCallback(r4, r11);	 Catch:{ all -> 0x010c }
        r4 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x010c }
        kotlin.io.CloseableKt.closeFinally(r3, r5);	 Catch:{ all -> 0x0113 }
        r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0113 }
        kotlin.io.CloseableKt.closeFinally(r0, r5);	 Catch:{ Exception -> 0x011a }
        goto L_0x012d;
    L_0x0108:
        r3.write(r4, r7, r6);	 Catch:{ all -> 0x010c }
        goto L_0x00d8;
    L_0x010c:
        r4 = move-exception;
        throw r4;	 Catch:{ all -> 0x010e }
    L_0x010e:
        r5 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r4);	 Catch:{ all -> 0x0113 }
        throw r5;	 Catch:{ all -> 0x0113 }
    L_0x0113:
        r3 = move-exception;
        throw r3;	 Catch:{ all -> 0x0115 }
    L_0x0115:
        r4 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r3);	 Catch:{ Exception -> 0x011a }
        throw r4;	 Catch:{ Exception -> 0x011a }
    L_0x011a:
        r0 = move-exception;
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ Exception -> 0x0129 }
        r4 = "spec change to entity fail";
        r3.error(r2, r4, r0);	 Catch:{ Exception -> 0x0129 }
        r1.delete();	 Catch:{ Exception -> 0x0129 }
        r10.delete();	 Catch:{ Exception -> 0x0129 }
        throw r0;	 Catch:{ Exception -> 0x0129 }
    L_0x0129:
        r10 = move-exception;
        r9.invokeErrorCallback(r10, r11);
    L_0x012d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser.decodeFromCacheKey(java.lang.String, com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final byte[] readAsBytes(java.io.InputStream r6) {
        /*
        r5 = this;
        r0 = new java.io.ByteArrayOutputStream;
        r0.<init>();
        r1 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        r2 = new byte[r1];	 Catch:{ all -> 0x001d }
    L_0x0009:
        r3 = 0;
        r4 = r6.read(r2, r3, r1);	 Catch:{ all -> 0x001d }
        if (r4 > 0) goto L_0x0019;
    L_0x0010:
        r6 = r0.toByteArray();	 Catch:{ all -> 0x001d }
        r1 = 0;
        kotlin.io.CloseableKt.closeFinally(r0, r1);
        return r6;
    L_0x0019:
        r0.write(r2, r3, r4);	 Catch:{ all -> 0x001d }
        goto L_0x0009;
    L_0x001d:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x001f }
    L_0x001f:
        r1 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r0, r6);
        goto L_0x0025;
    L_0x0024:
        throw r1;
    L_0x0025:
        goto L_0x0024;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser.readAsBytes(java.io.InputStream):byte[]");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final byte[] inflate(byte[] r6) {
        /*
        r5 = this;
        r0 = new java.util.zip.Inflater;
        r0.<init>();
        r1 = r6.length;
        r2 = 0;
        r0.setInput(r6, r2, r1);
        r6 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        r1 = new byte[r6];
        r3 = new java.io.ByteArrayOutputStream;
        r3.<init>();
    L_0x0013:
        r4 = r0.inflate(r1, r2, r6);	 Catch:{ all -> 0x0029 }
        if (r4 > 0) goto L_0x0025;
    L_0x0019:
        r0.end();	 Catch:{ all -> 0x0029 }
        r6 = r3.toByteArray();	 Catch:{ all -> 0x0029 }
        r0 = 0;
        kotlin.io.CloseableKt.closeFinally(r3, r0);
        return r6;
    L_0x0025:
        r3.write(r1, r2, r4);	 Catch:{ all -> 0x0029 }
        goto L_0x0013;
    L_0x0029:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x002b }
    L_0x002b:
        r0 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r6);
        goto L_0x0031;
    L_0x0030:
        throw r0;
    L_0x0031:
        goto L_0x0030;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser.inflate(byte[]):byte[]");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void unzip(java.io.InputStream r10, java.lang.String r11) {
        /*
        r9 = this;
        r0 = "zipItem.name";
        r1 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r2 = "SVGAParser";
        r3 = "================ unzip prepare ================";
        r1.info(r2, r3);
        r1 = com.slzhibo.library.ui.view.widget.svga.SVGACache.INSTANCE;
        r11 = r1.buildCacheDir(r11);
        r11.mkdirs();
        r1 = new java.io.BufferedInputStream;	 Catch:{ Exception -> 0x0094 }
        r1.<init>(r10);	 Catch:{ Exception -> 0x0094 }
        r10 = new java.util.zip.ZipInputStream;	 Catch:{ all -> 0x008d }
        r10.<init>(r1);	 Catch:{ all -> 0x008d }
    L_0x001f:
        r3 = r10.getNextEntry();	 Catch:{ all -> 0x0086 }
        r4 = 0;
        if (r3 == 0) goto L_0x007b;
    L_0x0026:
        r5 = r3.getName();	 Catch:{ all -> 0x0086 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0);	 Catch:{ all -> 0x0086 }
        r6 = "../";
        r7 = 2;
        r8 = 0;
        r5 = kotlin.text.StringsKt.contains$default(r5, r6, r8, r7, r4);	 Catch:{ all -> 0x0086 }
        if (r5 == 0) goto L_0x0038;
    L_0x0037:
        goto L_0x001f;
    L_0x0038:
        r5 = r3.getName();	 Catch:{ all -> 0x0086 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0);	 Catch:{ all -> 0x0086 }
        r6 = "/";
        r5 = kotlin.text.StringsKt.contains$default(r5, r6, r8, r7, r4);	 Catch:{ all -> 0x0086 }
        if (r5 == 0) goto L_0x0048;
    L_0x0047:
        goto L_0x001f;
    L_0x0048:
        r5 = new java.io.File;	 Catch:{ all -> 0x0086 }
        r3 = r3.getName();	 Catch:{ all -> 0x0086 }
        r5.<init>(r11, r3);	 Catch:{ all -> 0x0086 }
        r3 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0086 }
        r3.<init>(r5);	 Catch:{ all -> 0x0086 }
        r5 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        r5 = new byte[r5];	 Catch:{ all -> 0x0074 }
    L_0x005a:
        r6 = r10.read(r5);	 Catch:{ all -> 0x0074 }
        if (r6 > 0) goto L_0x0070;
    L_0x0060:
        r5 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0074 }
        kotlin.io.CloseableKt.closeFinally(r3, r4);	 Catch:{ all -> 0x0086 }
        r3 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;	 Catch:{ all -> 0x0086 }
        r4 = "================ unzip complete ================";
        r3.error(r2, r4);	 Catch:{ all -> 0x0086 }
        r10.closeEntry();	 Catch:{ all -> 0x0086 }
        goto L_0x001f;
    L_0x0070:
        r3.write(r5, r8, r6);	 Catch:{ all -> 0x0074 }
        goto L_0x005a;
    L_0x0074:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x0076 }
    L_0x0076:
        r4 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r3, r0);	 Catch:{ all -> 0x0086 }
        throw r4;	 Catch:{ all -> 0x0086 }
    L_0x007b:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0086 }
        kotlin.io.CloseableKt.closeFinally(r10, r4);	 Catch:{ all -> 0x008d }
        r10 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x008d }
        kotlin.io.CloseableKt.closeFinally(r1, r4);	 Catch:{ Exception -> 0x0094 }
        return;
    L_0x0086:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x0088 }
    L_0x0088:
        r3 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r10, r0);	 Catch:{ all -> 0x008d }
        throw r3;	 Catch:{ all -> 0x008d }
    L_0x008d:
        r10 = move-exception;
        throw r10;	 Catch:{ all -> 0x008f }
    L_0x008f:
        r0 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r1, r10);	 Catch:{ Exception -> 0x0094 }
        throw r0;	 Catch:{ Exception -> 0x0094 }
    L_0x0094:
        r10 = move-exception;
        r0 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r1 = "================ unzip error ================";
        r0.error(r2, r1);
        r0 = com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils.INSTANCE;
        r1 = "error";
        r0.error(r2, r1, r10);
        r11.delete();
        goto L_0x00a8;
    L_0x00a7:
        throw r10;
    L_0x00a8:
        goto L_0x00a7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.SVGAParser.unzip(java.io.InputStream, java.lang.String):void");
    }
}
