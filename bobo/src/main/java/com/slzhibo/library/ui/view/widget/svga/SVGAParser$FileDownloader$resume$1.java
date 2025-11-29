package com.slzhibo.library.ui.view.widget.svga;

import android.net.http.HttpResponseCache;
import com.microsoft.appcenter.http.DefaultHttpClient;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGAParser.kt */
public final class SVGAParser$FileDownloader$resume$1 implements Runnable {
    final /* synthetic */ Ref.BooleanRef $cancelled;
    final /* synthetic */ Function1 $complete;
    final /* synthetic */ Function1 $failure;
    final /* synthetic */ URL $url;
    final /* synthetic */ SVGAParser.FileDownloader this$0;

    SVGAParser$FileDownloader$resume$1(SVGAParser.FileDownloader fileDownloader, URL url, Ref.BooleanRef booleanRef, Function1 function1, Function1 function12) {
        this.this$0 = fileDownloader;
        this.$url = url;
        this.$cancelled = booleanRef;
        this.$complete = function1;
        this.$failure = function12;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b3, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b7, code lost:
        kotlin.io.CloseableKt.closeFinally(r4, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ba, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bf, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c4, code lost:
        kotlin.io.CloseableKt.closeFinally(r5, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c7, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c8, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00cc, code lost:
        kotlin.io.CloseableKt.closeFinally(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00cf, code lost:
        throw r3;
     */
    public final void run() {
        try {
            LogUtils.INSTANCE.info("SVGAParser", "================ svga file download start ================");
            if (HttpResponseCache.getInstalled() == null && !this.this$0.getNoCache()) {
                LogUtils.INSTANCE.error("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                LogUtils.INSTANCE.error("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
            }
            URLConnection openConnection = this.$url.openConnection();
            if (!(openConnection instanceof HttpURLConnection)) {
                openConnection = null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            if (httpURLConnection != null) {
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setRequestMethod(DefaultHttpClient.METHOD_GET);
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                Throwable th = null;
                InputStream inputStream2 = inputStream;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Throwable th2 = null;
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                byte[] bArr = new byte[4096];
                while (true) {
                    if (this.$cancelled.element) {
                        LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                        break;
                    }
                    int read = inputStream2.read(bArr, 0, 4096);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, read);
                }
                if (this.$cancelled.element) {
                    LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                    CloseableKt.closeFinally(byteArrayOutputStream, th2);
                    CloseableKt.closeFinally(inputStream, th);
                    return;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
                Throwable th3 = null;
                LogUtils.INSTANCE.info("SVGAParser", "================ svga file download complete ================");
                this.$complete.invoke(byteArrayInputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(byteArrayInputStream, th3);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(byteArrayOutputStream, th2);
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStream, th);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.error("SVGAParser", "================ svga file download fail ================");
            LogUtils.INSTANCE.error("SVGAParser", "error: " + e.getMessage());
            e.printStackTrace();
            this.$failure.invoke(e);
        }
    }
}
