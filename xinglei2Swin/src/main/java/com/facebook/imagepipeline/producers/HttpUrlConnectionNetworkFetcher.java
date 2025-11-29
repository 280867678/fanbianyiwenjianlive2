package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.internal.VisibleForTesting;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.producers.NetworkFetcher.Callback;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class HttpUrlConnectionNetworkFetcher extends BaseNetworkFetcher<FetchState> {
    public static final int HTTP_DEFAULT_TIMEOUT = 30000;
    public static final int HTTP_PERMANENT_REDIRECT = 308;
    public static final int HTTP_TEMPORARY_REDIRECT = 307;
    private static final int MAX_REDIRECTS = 5;
    private static final int NUM_NETWORK_THREADS = 3;
    private final ExecutorService mExecutorService;
    private int mHttpConnectionTimeout;

    private static boolean isHttpRedirect(int i) {
        if (!(i == 307 || i == 308)) {
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    private static boolean isHttpSuccess(int i) {
        return i >= 200 && i < 300;
    }

    @com.facebook.common.internal.VisibleForTesting
    void fetchSync(com.facebook.imagepipeline.producers.FetchState r1, com.facebook.imagepipeline.producers.NetworkFetcher.Callback r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher.fetchSync(com.facebook.imagepipeline.producers.FetchState, com.facebook.imagepipeline.producers.NetworkFetcher$Callback):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        r3 = r3.getUri();
        r1 = 5;
        r3 = r2.downloadFrom(r3, r1);
        if (r3 == 0) goto L_0x0017;
        r0 = r3.getInputStream();
        r1 = -1;
        r4.onResponse(r0, r1);
        goto L_0x0017;
    L_0x0015:
        r1 = move-exception;
        goto L_0x0026;
        if (r0 == 0) goto L_0x001e;
        r0.close();
        goto L_0x001e;
        if (r3 == 0) goto L_0x0035;
        goto L_0x0032;
    L_0x0021:
        r4 = move-exception;
        r3 = r0;
        goto L_0x0037;
    L_0x0024:
        r1 = move-exception;
        r3 = r0;
        r4.onFailure(r1);
        if (r0 == 0) goto L_0x0030;
        r0.close();
        goto L_0x0030;
        if (r3 == 0) goto L_0x0035;
        r3.disconnect();
        return;
        r4 = move-exception;
        if (r0 == 0) goto L_0x003e;
        r0.close();
        goto L_0x003e;
        if (r3 == 0) goto L_0x0043;
        r3.disconnect();
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher.fetchSync(com.facebook.imagepipeline.producers.FetchState, com.facebook.imagepipeline.producers.NetworkFetcher$Callback):void");
    }

    public HttpUrlConnectionNetworkFetcher() {
        this(Executors.newFixedThreadPool(3));
    }

    public HttpUrlConnectionNetworkFetcher(int i) {
        this(Executors.newFixedThreadPool(3));
        this.mHttpConnectionTimeout = i;
    }

    @VisibleForTesting
    HttpUrlConnectionNetworkFetcher(ExecutorService executorService) {
        this.mExecutorService = executorService;
    }

    public FetchState createFetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        return new FetchState(consumer, producerContext);
    }

    public void fetch(FetchState fetchState, final Callback callback) {
        final Future submit = this.mExecutorService.submit(new HttpUrlConnectionNetworkFetcher$1(this, fetchState, callback));
        fetchState.getContext().addCallbacks(new BaseProducerContextCallbacks() {
            public void onCancellationRequested() {
                if (submit.cancel(false)) {
                    callback.onCancellation();
                }
            }
        });
    }

    private HttpURLConnection downloadFrom(Uri uri, int i) throws IOException {
        HttpURLConnection openConnectionTo = openConnectionTo(uri);
        openConnectionTo.setConnectTimeout(this.mHttpConnectionTimeout);
        int responseCode = openConnectionTo.getResponseCode();
        if (isHttpSuccess(responseCode)) {
            return openConnectionTo;
        }
        if (isHttpRedirect(responseCode)) {
            Uri uri2;
            String headerField = openConnectionTo.getHeaderField("Location");
            openConnectionTo.disconnect();
            if (headerField == null) {
                uri2 = null;
            } else {
                uri2 = Uri.parse(headerField);
            }
            headerField = uri.getScheme();
            if (i > 0 && uri2 != null && !uri2.getScheme().equals(headerField)) {
                return downloadFrom(uri2, i - 1);
            }
            if (i == 0) {
                uri = error("URL %s follows too many redirects", new Object[]{uri.toString()});
            } else {
                uri = error("URL %s returned %d without a valid redirect", new Object[]{uri.toString(), Integer.valueOf(responseCode)});
            }
            throw new IOException(uri);
        }
        openConnectionTo.disconnect();
        throw new IOException(String.format("Image URL %s returned HTTP code %d", new Object[]{uri.toString(), Integer.valueOf(responseCode)}));
    }

    @VisibleForTesting
    static HttpURLConnection openConnectionTo(Uri uri) throws IOException {
        return (HttpURLConnection) UriUtil.uriToUrl(uri).openConnection();
    }

    private static String error(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }
}
