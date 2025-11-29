package com.bumptech.glide.integration.okhttp3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.Preconditions;
import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.c50;
import com.google.android.exoplayer2.util.c60;
import com.google.android.exoplayer2.util.d50;
import com.google.android.exoplayer2.util.z50;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes3.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, d50 {
    public static final String TAG = "OkHttpFetcher";
    public volatile c50 call;
    public DataFetcher.DataCallback<? super InputStream> callback;
    public final c50.OooO00o client;
    public c60 responseBody;
    public InputStream stream;
    public final GlideUrl url;

    public OkHttpStreamFetcher(c50.OooO00o oooO00o, GlideUrl glideUrl) {
        this.client = oooO00o;
        this.url = glideUrl;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        c50 c50Var = this.call;
        if (c50Var != null) {
            c50Var.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        try {
            if (this.stream != null) {
                this.stream.close();
            }
        } catch (IOException unused) {
        }
        c60 c60Var = this.responseBody;
        if (c60Var != null) {
            c60Var.close();
        }
        this.callback = null;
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

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super InputStream> dataCallback) {
        z50.OooO00o oooO00o = new z50.OooO00o();
        oooO00o.OooO(this.url.toStringUrl());
        for (Map.Entry<String, String> entry : this.url.getHeaders().entrySet()) {
            oooO00o.OooO00o(entry.getKey(), entry.getValue());
        }
        z50 OooO0O0 = oooO00o.OooO0O0();
        this.callback = dataCallback;
        this.call = this.client.OooO0o(OooO0O0);
        this.call.OooO0OO(this);
    }

    @Override // com.google.android.exoplayer2.util.d50
    public void onFailure(@NonNull c50 c50Var, @NonNull IOException iOException) {
        Log.isLoggable(TAG, 3);
        this.callback.onLoadFailed(iOException);
    }

    @Override // com.google.android.exoplayer2.util.d50
    public void onResponse(@NonNull c50 c50Var, @NonNull b60 b60Var) {
        this.responseBody = b60Var.OooO00o();
        if (b60Var.OooOO0O()) {
            InputStream obtain = ContentLengthInputStream.obtain(this.responseBody.OooO0O0(), ((c60) Preconditions.checkNotNull(this.responseBody)).OooO0oo());
            this.stream = obtain;
            this.callback.onDataReady(obtain);
            return;
        }
        this.callback.onLoadFailed(new HttpException(b60Var.OooOO0o(), b60Var.OooO0OO()));
    }
}
