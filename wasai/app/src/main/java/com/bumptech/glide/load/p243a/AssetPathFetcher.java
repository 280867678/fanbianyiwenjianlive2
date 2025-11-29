package com.bumptech.glide.load.p243a;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p243a.DataFetcher;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.a.b */
/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {

    /* renamed from: a */
    private final String f13729a;

    /* renamed from: b */
    private final AssetManager f13730b;

    /* renamed from: c */
    private T f13731c;

    /* renamed from: a */
    protected abstract T mo11082a(AssetManager assetManager, String str) throws IOException;

    /* renamed from: a */
    protected abstract void mo11080a(T t) throws IOException;

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: c */
    public void mo10701c() {
    }

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.f13730b = assetManager;
        this.f13729a = str;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super T> aVar) {
        try {
            this.f13731c = mo11082a(this.f13730b, this.f13729a);
            aVar.mo10726a((DataFetcher.AbstractC2739a<? super T>) ((T) this.f13731c));
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.mo10727a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: b */
    public void mo10702b() {
        T t = this.f13731c;
        if (t != null) {
            try {
                mo11080a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: d */
    public DataSource mo10700d() {
        return DataSource.LOCAL;
    }
}
