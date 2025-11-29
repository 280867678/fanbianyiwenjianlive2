package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import com.microsoft.appcenter.http.DefaultHttpClient;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
/* compiled from: SVGADynamicEntity.kt */
final class SVGADynamicEntity$setDynamicImage$1 implements Runnable {
    final /* synthetic */ String $forKey;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ String $url;
    final /* synthetic */ SVGADynamicEntity this$0;

    SVGADynamicEntity$setDynamicImage$1(SVGADynamicEntity sVGADynamicEntity, String str, Handler handler, String str2) {
        this.this$0 = sVGADynamicEntity;
        this.$url = str;
        this.$handler = handler;
        this.$forKey = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004a, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004e, code lost:
        kotlin.io.CloseableKt.closeFinally(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0051, code lost:
        throw r3;
     */
    public final void run() {
        URLConnection openConnection = new URL(this.$url).openConnection();
        if (!(openConnection instanceof HttpURLConnection)) {
            openConnection = null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setRequestMethod(DefaultHttpClient.METHOD_GET);
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                Throwable th = null;
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                if (decodeStream != null) {
                    Boolean.valueOf(this.$handler.post(new SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$2(decodeStream, this)));
                }
                CloseableKt.closeFinally(inputStream, th);
            } catch (Exception e) {
                try {
                    e.printStackTrace();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable unused) {
                }
            }
            try {
                httpURLConnection.disconnect();
                return;
            } catch (Throwable unused2) {
                return;
            }
        } else {
            return;
        }
        throw th;
    }
}
