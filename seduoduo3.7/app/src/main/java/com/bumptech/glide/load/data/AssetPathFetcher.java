package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    public final String f11415a;

    /* renamed from: b */
    public final AssetManager f11416b;

    /* renamed from: c */
    public T f11417c;

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.f11416b = assetManager;
        this.f11415a = str;
    }

    /* renamed from: a */
    public abstract T mo32996a(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            this.f11417c = mo32996a(this.f11416b, this.f11415a);
            dataCallback.mo32635a((DataFetcher.DataCallback<? super T>) ((T) this.f11417c));
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            dataCallback.mo32636a((Exception) e);
        }
    }

    /* renamed from: a */
    public abstract void mo32994a(T t) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        T t = this.f11417c;
        if (t != null) {
            try {
                mo32994a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
