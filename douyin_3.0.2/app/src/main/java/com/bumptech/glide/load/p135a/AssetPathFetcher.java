package com.bumptech.glide.load.p135a;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p135a.DataFetcher;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.b */
/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    private static final String f11471a = "AssetPathFetcher";

    /* renamed from: b */
    private final String f11472b;

    /* renamed from: c */
    private final AssetManager f11473c;

    /* renamed from: d */
    private T f11474d;

    /* renamed from: a */
    protected abstract T mo25284a(AssetManager assetManager, String str) throws IOException;

    /* renamed from: a */
    protected abstract void mo25282a(T t) throws IOException;

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: c */
    public void mo9394c() {
    }

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.f11473c = assetManager;
        this.f11472b = str;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: a */
    public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super T> aVar) {
        try {
            this.f11474d = mo25284a(this.f11473c, this.f11472b);
            aVar.mo24792a((DataFetcher.AbstractC1760a<? super T>) ((T) this.f11474d));
        } catch (IOException e) {
            if (Log.isLoggable(f11471a, 3)) {
                Log.d(f11471a, "Failed to load data from asset manager", e);
            }
            aVar.mo24793a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: b */
    public void mo9395b() {
        T t = this.f11474d;
        if (t != null) {
            try {
                mo25282a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo9393d() {
        return DataSource.LOCAL;
    }
}
