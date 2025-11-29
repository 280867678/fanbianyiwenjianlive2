package com.bumptech.glide.load.p142a;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p142a.DataFetcher;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.b */
/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    private static final String f13215a = "AssetPathFetcher";

    /* renamed from: b */
    private final String f13216b;

    /* renamed from: c */
    private final AssetManager f13217c;

    /* renamed from: d */
    private T f13218d;

    /* renamed from: a */
    protected abstract T mo28417a(AssetManager assetManager, String str) throws IOException;

    /* renamed from: a */
    protected abstract void mo28415a(T t) throws IOException;

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: c */
    public void mo11774c() {
    }

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.f13217c = assetManager;
        this.f13216b = str;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: a */
    public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super T> aVar) {
        try {
            this.f13218d = mo28417a(this.f13217c, this.f13216b);
            aVar.mo27925a((DataFetcher.AbstractC2044a<? super T>) ((T) this.f13218d));
        } catch (IOException e) {
            if (Log.isLoggable(f13215a, 3)) {
                Log.d(f13215a, "Failed to load data from asset manager", e);
            }
            aVar.mo27926a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: b */
    public void mo11775b() {
        T t = this.f13218d;
        if (t != null) {
            try {
                mo28415a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo11773d() {
        return DataSource.LOCAL;
    }
}
