package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: classes.dex */
public abstract class AbstractC3483b<T> implements AbstractC3485d<T> {

    /* renamed from: a */
    private final String f14031a;

    /* renamed from: b */
    private final AssetManager f14032b;

    /* renamed from: c */
    private T f14033c;

    public AbstractC3483b(AssetManager assetManager, String str) {
        this.f14032b = assetManager;
        this.f14031a = str;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: b */
    public void mo12954b() {
        T t = this.f14033c;
        if (t == null) {
            return;
        }
        try {
            mo12955c(t);
        } catch (IOException unused) {
        }
    }

    /* renamed from: c */
    protected abstract void mo12955c(T t);

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo12957d(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: e */
    public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super T> abstractC3486a) {
        try {
            T mo12957d = mo12957d(this.f14032b, this.f14031a);
            this.f14033c = mo12957d;
            abstractC3486a.mo12966d(mo12957d);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            abstractC3486a.mo12965c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public EnumC3477a getDataSource() {
        return EnumC3477a.LOCAL;
    }
}
