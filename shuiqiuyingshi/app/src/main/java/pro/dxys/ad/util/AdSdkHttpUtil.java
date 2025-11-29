package pro.dxys.ad.util;

import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.eclipse.jetty.http.HttpMethods;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.util.AdSdkHttpUtil;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lpro/dxys/ad/util/AdSdkHttpUtil;", "", "<init>", "()V", "Companion", "OnLis", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkHttpUtil {
    public static final Companion Companion = new Companion(null);
    private static final Handler handler = new Handler(Looper.getMainLooper());
    public static String e3 = "vcjhgutfkhu";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lpro/dxys/ad/util/AdSdkHttpUtil$Companion;", "", "", IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, "Lpro/dxys/ad/util/AdSdkHttpUtil$OnLis;", "onLis", "", "req", "(Ljava/lang/String;Lpro/dxys/ad/util/AdSdkHttpUtil$OnLis;)V", "", "type", NotificationCompat.CATEGORY_STATUS, "upload", "(II)V", "urlStr", "json", "postJson", "(Ljava/lang/String;Ljava/lang/String;Lpro/dxys/ad/util/AdSdkHttpUtil$OnLis;)V", "e3", "Ljava/lang/String;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "<init>", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void postJson(final String str, final String str2, final OnLis onLis) {
            Intrinsics.checkNotNullParameter(onLis, "onLis");
            try {
                new Thread(new Runnable() { // from class: pro.dxys.ad.util.AdSdkHttpUtil$Companion$postJson$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            StringBuilder sb = new StringBuilder();
                            URLConnection openConnection = new URL(str).openConnection();
                            if (openConnection == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                            }
                            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                            httpURLConnection.setRequestMethod(HttpMethods.POST);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=utf-8");
                            httpURLConnection.connect();
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8"));
                            bufferedWriter.write(str2);
                            bufferedWriter.close();
                            if (httpURLConnection.getResponseCode() != 200) {
                                onLis.onFailed();
                                return;
                            }
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    AdSdkHttpUtil.OnLis onLis2 = onLis;
                                    String sb2 = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(sb2, "result.toString()");
                                    onLis2.onResult(sb2);
                                    return;
                                }
                                sb.append(readLine);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                            onLis.onFailed();
                        }
                    }
                }).start();
            } catch (Throwable th) {
                th.printStackTrace();
                onLis.onFailed();
            }
        }

        public final void req(final String url, final OnLis onLis) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(onLis, "onLis");
            new Thread(new Runnable() { // from class: pro.dxys.ad.util.AdSdkHttpUtil$Companion$req$1
                @Override // java.lang.Runnable
                public final void run() {
                    Handler handler;
                    Handler handler2;
                    Handler handler3;
                    try {
                        URLConnection openConnection = new URL(url).openConnection();
                        if (openConnection == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.connect();
                        if (httpURLConnection.getResponseCode() != 200) {
                            handler2 = AdSdkHttpUtil.handler;
                            handler2.post(new Runnable() { // from class: pro.dxys.ad.util.AdSdkHttpUtil$Companion$req$1.3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    onLis.onFailed();
                                }
                            });
                            return;
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                final String sb2 = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(sb2, "response.toString()");
                                handler3 = AdSdkHttpUtil.handler;
                                handler3.post(new Runnable() { // from class: pro.dxys.ad.util.AdSdkHttpUtil$Companion$req$1.2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        onLis.onResult(sb2);
                                    }
                                });
                                return;
                            }
                            sb.append(readLine);
                        }
                    } catch (Throwable th) {
                        AdSdkLogger.Companion.e("pro.dxys.ad.util.AdSdkHttpUtil.Companion.req:请求错误");
                        th.printStackTrace();
                        handler = AdSdkHttpUtil.handler;
                        handler.post(new Runnable() { // from class: pro.dxys.ad.util.AdSdkHttpUtil$Companion$req$1.4
                            @Override // java.lang.Runnable
                            public final void run() {
                                onLis.onFailed();
                            }
                        });
                    }
                }
            }).start();
        }

        public final void upload(int i, int i2) {
            AdSdk.Companion companion;
            try {
                AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
                if (sConfig == null || sConfig.getIstongji() != 1) {
                    return;
                }
                String str = "{\"fumiId\":\"" + companion.getAdId() + "\",\"type\":\"" + String.valueOf(i) + "\",\"status\":\"" + String.valueOf(i2) + "\"}";
                AdSdkHttpUtil.Companion.postJson(companion.getBaseUrl() + "system/data/statistics/add", str, new OnLis() { // from class: pro.dxys.ad.util.AdSdkHttpUtil$Companion$upload$1$1
                    @Override // pro.dxys.ad.util.AdSdkHttpUtil.OnLis
                    public void onFailed() {
                    }

                    @Override // pro.dxys.ad.util.AdSdkHttpUtil.OnLis
                    public void onResult(String result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                    }
                });
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lpro/dxys/ad/util/AdSdkHttpUtil$OnLis;", "", "", "result", "", "onResult", "(Ljava/lang/String;)V", "onFailed", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public interface OnLis {
        void onFailed();

        void onResult(String str);
    }
}
