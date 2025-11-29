package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    public final Uri f11439a;

    /* renamed from: b */
    public final ContentResolver f11440b;

    /* renamed from: c */
    public T f11441c;

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.f11440b = contentResolver;
        this.f11439a = uri;
    }

    /* renamed from: a */
    public abstract T mo32992a(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public final void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            this.f11441c = mo32992a(this.f11439a, this.f11440b);
            dataCallback.mo32635a((DataFetcher.DataCallback<? super T>) ((T) this.f11441c));
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            dataCallback.mo32636a((Exception) e);
        }
    }

    /* renamed from: a */
    public abstract void mo32990a(T t) throws IOException;

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        T t = this.f11441c;
        if (t != null) {
            try {
                mo32990a(t);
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
