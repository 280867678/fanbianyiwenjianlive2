package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: classes.dex */
public abstract class AbstractC3574b<T> implements AbstractC3576d<T> {

    /* renamed from: a */
    private final String f14210a;

    /* renamed from: b */
    private final AssetManager f14211b;

    /* renamed from: c */
    private T f14212c;

    public AbstractC3574b(AssetManager assetManager, String str) {
        this.f14211b = assetManager;
        this.f14210a = str;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: b */
    public void mo8355b() {
        T t = this.f14212c;
        if (t == null) {
            return;
        }
        try {
            mo14880c(t);
        } catch (IOException unused) {
        }
    }

    /* renamed from: c */
    protected abstract void mo14880c(T t);

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo14879d(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: e */
    public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super T> abstractC3577a) {
        try {
            T mo14879d = mo14879d(this.f14211b, this.f14210a);
            this.f14212c = mo14879d;
            abstractC3577a.mo14502d(mo14879d);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            abstractC3577a.mo14503c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public EnumC3568a getDataSource() {
        return EnumC3568a.LOCAL;
    }
}
