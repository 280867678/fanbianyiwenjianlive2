package com.jess.arms.http;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataFetcher.DataCallback;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.Preconditions;
import com.mh.movie.cipher.CryptoUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map.Entry;
import okhttp3.Call;
import okhttp3.Call$Factory;
import okhttp3.Callback;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class OkHttpStreamFetcher implements DataFetcher<InputStream>, Callback {
    public static final String IS_NEED_ENCODE = "mback";
    private static final String TAG = "OkHttpFetcher";
    private volatile Call call;
    private DataCallback<? super InputStream> callback;
    private final Call$Factory client;
    private String imgUrl;
    private ResponseBody responseBody;
    private InputStream stream;
    private final GlideUrl url;

    public void cleanup() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.jess.arms.http.OkHttpStreamFetcher.cleanup():void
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
        r0 = r1.stream;
        if (r0 == 0) goto L_0x000b;
        r0 = r1.stream;
        r0.close();
        goto L_0x000b;
        r0 = r1.responseBody;
        if (r0 == 0) goto L_0x0012;
        r0.close();
        r0 = 0;
        r1.callback = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jess.arms.http.OkHttpStreamFetcher.cleanup():void");
    }

    public OkHttpStreamFetcher(Call$Factory call$Factory, GlideUrl glideUrl) {
        this.client = call$Factory;
        this.url = glideUrl;
    }

    public void loadData(@NonNull Priority priority, @NonNull DataCallback<? super InputStream> dataCallback) {
        this.callback = dataCallback;
        this.imgUrl = this.url.toStringUrl();
        if (this.imgUrl.contains(".") == null) {
            dataCallback.onLoadFailed(new Exception("request image url is error !"));
            return;
        }
        priority = new Request$Builder().url(this.imgUrl);
        dataCallback = this.url.getHeaders().entrySet().iterator();
        while (dataCallback.hasNext()) {
            Entry entry = (Entry) dataCallback.next();
            priority.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        this.call = this.client.newCall(priority.build());
        this.call.enqueue(this);
    }

    public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
        call = TAG;
        if (Log.isLoggable(call, 3)) {
            Log.d(call, "OkHttp failed to obtain result", iOException);
        }
        this.callback.onLoadFailed(iOException);
    }

    public void onResponse(@NonNull Call call, @NonNull Response response) {
        this.responseBody = response.body();
        if (response.isSuccessful() != null) {
            call = response.request().url().uri().toString();
            if (call.contains("mback/") == null) {
                if (call.endsWith("#SearchImg") == null) {
                    this.stream = ContentLengthInputStream.obtain(this.responseBody.byteStream(), ((ResponseBody) Preconditions.checkNotNull(this.responseBody)).contentLength());
                    this.callback.onDataReady(this.stream);
                    return;
                }
            }
            try {
                call = this.responseBody.bytes();
                this.stream = ContentLengthInputStream.obtain(new ByteArrayInputStream(call), CryptoUtils.decodeImage(call));
                this.callback.onDataReady(this.stream);
                return;
            } catch (Call call2) {
                call2.printStackTrace();
                return;
            }
        }
        this.callback.onLoadFailed(new HttpException(response.message(), response.code()));
    }

    public void cancel() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
