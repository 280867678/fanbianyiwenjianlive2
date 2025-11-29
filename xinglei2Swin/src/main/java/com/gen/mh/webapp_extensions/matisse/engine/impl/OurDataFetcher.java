package com.gen.mh.webapp_extensions.matisse.engine.impl;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataFetcher.DataCallback;
import com.bumptech.glide.load.model.GlideUrl;
import com.gen.mh.webapps.listener.RequestResultListener;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.Response;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Map.Entry;

class OurDataFetcher implements DataFetcher<InputStream> {
    private DataCallback<? super InputStream> callback;
    RequestResultListener listener = new RequestResultListener() {
        protected void onComplete(Response response, byte[] bArr) {
            if (response.statusCode == 200) {
                OurDataFetcher.this.stream = new ByteArrayInputStream(bArr);
                if (OurDataFetcher.this.callback != null) {
                    OurDataFetcher.this.callback.onDataReady(OurDataFetcher.this.stream);
                }
            }
        }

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

    public void loadData(@NonNull Priority priority, @NonNull DataCallback<? super InputStream> dataCallback) {
        this.request = new Request();
        for (Entry entry : this.url.getHeaders().entrySet()) {
            this.request.setRequestHeaders((String) entry.getKey(), (String) entry.getValue());
        }
        try {
            this.request.setUrl(this.url.toURL());
            this.request.setRequestListener(this.listener);
            this.request.start();
        } catch (Priority priority2) {
            priority2.printStackTrace();
        }
        this.callback = dataCallback;
    }

    public void cleanup() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.stream;	 Catch:{ IOException -> 0x0009 }
        if (r0 == 0) goto L_0x0009;	 Catch:{ IOException -> 0x0009 }
    L_0x0004:
        r0 = r1.stream;	 Catch:{ IOException -> 0x0009 }
        r0.close();	 Catch:{ IOException -> 0x0009 }
    L_0x0009:
        r0 = 0;
        r1.callback = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.matisse.engine.impl.OurDataFetcher.cleanup():void");
    }

    public void cancel() {
        Request request = this.request;
        if (request != null) {
            request.cancel();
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
