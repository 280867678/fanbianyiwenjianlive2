package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.gg.ssp.video.a.e;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import com.slzhibo.library.utils.LogManager;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 52\u00020\u0001:\u0003567B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J \u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001a\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J*\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ \u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0002J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003J\u001a\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001a\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J,\u0010.\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007J\u001a\u0010.\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u001a\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0012\u00100\u001a\u0004\u0018\u00010%2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0016\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\rJ\u0018\u00104\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fileDownloader", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;", "getFileDownloader", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;", "setFileDownloader", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;)V", "mContext", "mFrameHeight", "", "mFrameWidth", "_decodeFromCacheKey", "", "cacheKey", "", "callback", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$ParseCompletion;", "_decodeFromInputStream", "inputStream", "Ljava/io/InputStream;", "decodeFromAssets", "name", "decodeFromCacheKey", "decodeFromInputStream", "closeInputStream", "", "decodeFromURL", "Lkotlin/Function0;", "url", "Ljava/net/URL;", "doError", "error", "inflate", "", "byteArray", "init", "invokeCompleteCallback", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "invokeErrorCallback", e.a, "Ljava/lang/Exception;", "parse", "assetsName", "readAsBytes", "setFrameSize", "frameWidth", "frameHeight", "unzip", "Companion", "FileDownloader", "ParseCompletion", "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
public final class SVGAParser {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SVGAParser";
    private static SVGAParser mShareParser = new SVGAParser(null);
    private static final AtomicInteger threadNum = new AtomicInteger(0);
    private static ExecutorService threadPoolExecutor = Executors.newCachedThreadPool(SVGAParser$Companion$threadPoolExecutor$1.INSTANCE);
    @NotNull
    private FileDownloader fileDownloader;
    private Context mContext;
    private volatile int mFrameHeight;
    private volatile int mFrameWidth;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$ParseCompletion;", "", "onComplete", "", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "onError", "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
    /* compiled from: SVGAParser.kt */
    public interface ParseCompletion {
        void onComplete(@NotNull SVGAVideoEntity sVGAVideoEntity);

        void onError();
    }

    public SVGAParser(@Nullable Context context) {
        this.mContext = context != null ? context.getApplicationContext() : null;
        SVGACache.INSTANCE.onCreate(context);
        this.fileDownloader = new FileDownloader();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J`\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f2%\u0010\u0014\u001a!\u0012\u0017\u0012\u00150\u0015j\u0002`\u0016¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$FileDownloader;", "", "()V", "noCache", "", "getNoCache", "()Z", "setNoCache", "(Z)V", "resume", "Lkotlin/Function0;", "", "url", "Ljava/net/URL;", "complete", "Lkotlin/Function1;", "Ljava/io/InputStream;", "Lkotlin/ParameterName;", "name", "inputStream", "failure", "Ljava/lang/Exception;", "Lkotlin/Exception;", e.a, "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
    /* compiled from: SVGAParser.kt */
    public static class FileDownloader {
        private boolean noCache;

        public final boolean getNoCache() {
            return this.noCache;
        }

        public final void setNoCache(boolean z) {
            this.noCache = z;
        }

        @NotNull
        public Function0<Unit> resume(@NotNull URL url, @NotNull Function1<? super InputStream, Unit> function1, @NotNull Function1<? super Exception, Unit> function12) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(function1, "complete");
            Intrinsics.checkParameterIsNotNull(function12, "failure");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            SVGAParser$FileDownloader$resume$cancelBlock$1 sVGAParser$FileDownloader$resume$cancelBlock$1 = new SVGAParser$FileDownloader$resume$cancelBlock$1(booleanRef);
            SVGAParser.Companion.getThreadPoolExecutor$TomatoLiveLibrary_release().execute(new SVGAParser$FileDownloader$resume$1(this, url, booleanRef, function1, function12));
            return sVGAParser$FileDownloader$resume$cancelBlock$1;
        }
    }

    @NotNull
    public final FileDownloader getFileDownloader() {
        return this.fileDownloader;
    }

    public final void setFileDownloader(@NotNull FileDownloader fileDownloader2) {
        Intrinsics.checkParameterIsNotNull(fileDownloader2, "<set-?>");
        this.fileDownloader = fileDownloader2;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser$Companion;", "", "()V", "TAG", "", "mShareParser", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAParser;", "threadNum", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadPoolExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getThreadPoolExecutor$TomatoLiveLibrary_release", "()Ljava/util/concurrent/ExecutorService;", "setThreadPoolExecutor$TomatoLiveLibrary_release", "(Ljava/util/concurrent/ExecutorService;)V", "setThreadPoolExecutor", "", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "shareParser", "TomatoLiveLibrary_release"}, k = 1, mv = {1, 1, 15})
    /* compiled from: SVGAParser.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExecutorService getThreadPoolExecutor$TomatoLiveLibrary_release() {
            return SVGAParser.threadPoolExecutor;
        }

        public final void setThreadPoolExecutor$TomatoLiveLibrary_release(ExecutorService executorService) {
            SVGAParser.threadPoolExecutor = executorService;
        }

        public final void setThreadPoolExecutor(@NotNull ThreadPoolExecutor threadPoolExecutor) {
            Intrinsics.checkParameterIsNotNull(threadPoolExecutor, "executor");
            setThreadPoolExecutor$TomatoLiveLibrary_release(threadPoolExecutor);
        }

        @NotNull
        public final SVGAParser shareParser() {
            return SVGAParser.mShareParser;
        }
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.mContext = context.getApplicationContext();
        SVGACache.INSTANCE.onCreate(this.mContext);
    }

    public final void setFrameSize(int i, int i2) {
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
    }

    public final void decodeFromAssets(@NotNull String str, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            LogUtils.INSTANCE.info(TAG, "================ decode from assets ================");
            threadPoolExecutor.execute(new SVGAParser$decodeFromAssets$1(this, str, parseCompletion));
        } catch (Exception e) {
            invokeErrorCallback(e, parseCompletion);
            LogManager.t("e = " + e.getLocalizedMessage());
        }
    }

    @Nullable
    public final Function0<Unit> decodeFromURL(@NotNull URL url, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        LogUtils.INSTANCE.info(TAG, "================ decode from url ================");
        String buildCacheKey = SVGACache.INSTANCE.buildCacheKey(url);
        if (SVGACache.INSTANCE.isCached(buildCacheKey)) {
            LogUtils.INSTANCE.info(TAG, "this url cached");
            threadPoolExecutor.execute(new SVGAParser$decodeFromURL$1(this, buildCacheKey, parseCompletion));
            return null;
        }
        LogUtils.INSTANCE.info(TAG, "no cached, prepare to download");
        return this.fileDownloader.resume(url, new SVGAParser$decodeFromURL$2(this, buildCacheKey, parseCompletion), new SVGAParser$decodeFromURL$3(this, parseCompletion));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0085, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008a, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008d, code lost:
        throw r12;
     */
    public final void _decodeFromCacheKey(@NotNull String str, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        File buildSvgaFile = SVGACache.INSTANCE.buildSvgaFile(str);
        try {
            LogUtils.INSTANCE.info(TAG, "cache.binary change to entity");
            FileInputStream fileInputStream = new FileInputStream(buildSvgaFile);
            Throwable th = null;
            FileInputStream fileInputStream2 = fileInputStream;
            try {
                byte[] readAsBytes = readAsBytes(fileInputStream2);
                if (readAsBytes != null) {
                    LogUtils.INSTANCE.info(TAG, "cache.inflate start");
                    byte[] inflate = inflate(readAsBytes);
                    if (inflate != null) {
                        LogUtils.INSTANCE.info(TAG, "cache.inflate success");
                        MovieEntity decode = MovieEntity.ADAPTER.decode(inflate);
                        Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(str), this.mFrameWidth, this.mFrameHeight);
                        sVGAVideoEntity.prepare$TomatoLiveLibrary_release(new SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(sVGAVideoEntity, this, str, parseCompletion));
                    } else {
                        doError("cache.inflate(bytes) cause exception", parseCompletion);
                    }
                } else {
                    doError("cache.readAsBytes(inputStream) cause exception", parseCompletion);
                }
            } catch (Exception e) {
                invokeErrorCallback(e, parseCompletion);
            } catch (Throwable th2) {
                fileInputStream2.close();
                throw th2;
            }
            fileInputStream2.close();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, th);
        } catch (Exception e2) {
            LogUtils.INSTANCE.error(TAG, "cache.binary change to entity fail", e2);
            if (!buildSvgaFile.exists()) {
                buildSvgaFile = null;
            }
            if (buildSvgaFile != null) {
                buildSvgaFile.delete();
            }
            invokeErrorCallback(e2, parseCompletion);
        }
    }

    public final void doError(@NotNull String str, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "error");
        LogUtils.INSTANCE.info(TAG, str);
        invokeErrorCallback(new Exception(str), parseCompletion);
    }

    public final void _decodeFromInputStream(@NotNull InputStream inputStream, @NotNull String str, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        threadPoolExecutor.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, str, parseCompletion));
    }

    public static /* synthetic */ void decodeFromInputStream$default(SVGAParser sVGAParser, InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.decodeFromInputStream(inputStream, str, parseCompletion, z);
    }

    public final void decodeFromInputStream(@NotNull InputStream inputStream, @NotNull String str, @Nullable ParseCompletion parseCompletion, boolean z) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        LogUtils.INSTANCE.info(TAG, "================ decode from input stream ================");
        threadPoolExecutor.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, parseCompletion, z));
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromAssets(assetsName, callback)", imports = {}))
    public final void parse(@NotNull String str, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "assetsName");
        decodeFromAssets(str, parseCompletion);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromURL(url, callback)", imports = {}))
    public final void parse(@NotNull URL url, @Nullable ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        decodeFromURL(url, parseCompletion);
    }

    public static /* synthetic */ void parse$default(SVGAParser sVGAParser, InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.parse(inputStream, str, parseCompletion, z);
    }

    @Deprecated(message = "This method has been deprecated from 2.4.0.", replaceWith = @ReplaceWith(expression = "this.decodeFromInputStream(inputStream, cacheKey, callback, closeInputStream)", imports = {}))
    public final void parse(@NotNull InputStream inputStream, @NotNull String str, @Nullable ParseCompletion parseCompletion, boolean z) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        decodeFromInputStream(inputStream, str, parseCompletion, z);
    }

    /* access modifiers changed from: private */
    public final void invokeCompleteCallback(SVGAVideoEntity sVGAVideoEntity, ParseCompletion parseCompletion) {
        new Handler(Looper.getMainLooper()).post(new SVGAParser$invokeCompleteCallback$1(parseCompletion, sVGAVideoEntity));
    }

    /* access modifiers changed from: private */
    public final void invokeErrorCallback(Exception exc, ParseCompletion parseCompletion) {
        exc.printStackTrace();
        LogUtils.INSTANCE.error(TAG, "================ parser error ================");
        LogUtils.INSTANCE.error(TAG, "error", exc);
        new Handler(Looper.getMainLooper()).post(new SVGAParser$invokeErrorCallback$1(parseCompletion));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a5, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a9, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ac, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x012a, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x012f, code lost:
        kotlin.io.CloseableKt.closeFinally(r6, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0132, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0133, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0137, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x013a, code lost:
        throw r4;
     */
    public final void decodeFromCacheKey(String str, ParseCompletion parseCompletion) {
        File cacheDir;
        LogUtils.INSTANCE.info(TAG, "================ decode from cache ================");
        LogUtils.INSTANCE.debug(TAG, "decodeFromCacheKey called with cacheKey : " + str);
        if (this.mContext == null) {
            LogUtils.INSTANCE.error(TAG, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.mContext;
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
                    LogUtils.INSTANCE.info(TAG, "binary change to entity");
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    Throwable th = null;
                    LogUtils.INSTANCE.info(TAG, "binary change to entity success");
                    MovieEntity decode = MovieEntity.ADAPTER.decode(fileInputStream);
                    Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(it)");
                    invokeCompleteCallback(new SVGAVideoEntity(decode, file, this.mFrameWidth, this.mFrameHeight), parseCompletion);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, th);
                } catch (Exception e) {
                    LogUtils.INSTANCE.error(TAG, "binary change to entity fail", e);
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
                    LogUtils.INSTANCE.info(TAG, "spec change to entity");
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
                            JSONObject jSONObject = new JSONObject(byteArrayOutputStream2.toString());
                            LogUtils.INSTANCE.info(TAG, "spec change to entity success");
                            invokeCompleteCallback(new SVGAVideoEntity(jSONObject, file, this.mFrameWidth, this.mFrameHeight), parseCompletion);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(byteArrayOutputStream, th3);
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileInputStream2, th2);
                            return;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                } catch (Exception e2) {
                    LogUtils.INSTANCE.error(TAG, "spec change to entity fail", e2);
                    file.delete();
                    file3.delete();
                    throw e2;
                }
            }
        } catch (Exception e3) {
            invokeErrorCallback(e3, parseCompletion);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        throw r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        r8 = move-exception;
     */
    public final byte[] readAsBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = null;
        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        byte[] bArr = new byte[2048];
        while (true) {
            int read = inputStream.read(bArr, 0, 2048);
            if (read <= 0) {
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                return byteArray;
            }
            byteArrayOutputStream2.write(bArr, 0, read);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0035, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        throw r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0030, code lost:
        r8 = move-exception;
     */
    public final byte[] inflate(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = null;
        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        while (true) {
            int inflate = inflater.inflate(bArr2, 0, 2048);
            if (inflate <= 0) {
                inflater.end();
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                return byteArray;
            }
            byteArrayOutputStream2.write(bArr2, 0, inflate);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0095, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009a, code lost:
        kotlin.io.CloseableKt.closeFinally(r7, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009d, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a9, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ae, code lost:
        kotlin.io.CloseableKt.closeFinally(r5, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b1, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b2, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b7, code lost:
        kotlin.io.CloseableKt.closeFinally(r1, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ba, code lost:
        throw r14;
     */
    public final void unzip(InputStream inputStream, String str) {
        LogUtils.INSTANCE.info(TAG, "================ unzip prepare ================");
        File buildCacheDir = SVGACache.INSTANCE.buildCacheDir(str);
        buildCacheDir.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            Throwable th = null;
            ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
            Throwable th2 = null;
            ZipInputStream zipInputStream2 = zipInputStream;
            while (true) {
                ZipEntry nextEntry = zipInputStream2.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "zipItem.name");
                    if (!StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                        String name2 = nextEntry.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name2, "zipItem.name");
                        if (!StringsKt.contains$default((CharSequence) name2, (CharSequence) "/", false, 2, (Object) null)) {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(buildCacheDir, nextEntry.getName()));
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
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, th3);
                            LogUtils.INSTANCE.error(TAG, "================ unzip complete ================");
                            zipInputStream2.closeEntry();
                        }
                    }
                } else {
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, th2);
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, th);
                    return;
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.error(TAG, "================ unzip error ================");
            Exception exc = e;
            LogUtils.INSTANCE.error(TAG, "error", exc);
            buildCacheDir.delete();
            throw exc;
        }
    }
}
