package com.gen.p060mh.webapp_extensions.matisse.engine.impl;

import android.support.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.gen.p060mh.webapps.listener.RequestResultListener;
import com.gen.p060mh.webapps.utils.Request;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.OurDataFetcher */
class OurDataFetcher implements DataFetcher<InputStream> {
    private DataFetcher.DataCallback<? super InputStream> callback;
    RequestResultListener listener = new RequestResultListener() {
        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.OurDataFetcher.C14641 */

        /* access modifiers changed from: protected */
        @Override // com.gen.p060mh.webapps.listener.RequestResultListener
        public void onComplete(Request.Response response, byte[] bArr) {
            if (response.statusCode == 200) {
                OurDataFetcher.this.stream = new ByteArrayInputStream(bArr);
                if (OurDataFetcher.this.callback != null) {
                    OurDataFetcher.this.callback.onDataReady(OurDataFetcher.this.stream);
                }
            }
        }

        @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
        public void onFail(int i, String str) {
            if (OurDataFetcher.this.callback != null) {
                OurDataFetcher.this.callback.onLoadFailed(new HttpException(str, i));
            }
        }
    };
    Request request;
    private InputStream stream;
    private final GlideUrl url;

    public OurDataFetcher(GlideUrl glideUrl) {
        this.url = glideUrl;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super InputStream> dataCallback) {
        this.request = new Request();
        for (Map.Entry<String, String> entry : this.url.getHeaders().entrySet()) {
            this.request.setRequestHeaders(entry.getKey(), entry.getValue());
        }
        try {
            this.request.setUrl(this.url.toURL());
            this.request.setRequestListener(this.listener);
            this.request.start();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        this.callback = dataCallback;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        try {
            if (this.stream != null) {
                this.stream.close();
            }
        } catch (IOException unused) {
        }
        this.callback = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        Request request2 = this.request;
        if (request2 != null) {
            request2.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
