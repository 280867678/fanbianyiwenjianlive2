package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.b */
/* loaded from: classes.dex */
public abstract class AbstractC3501b<T> implements AbstractC3503d<T> {

    /* renamed from: a */
    private final String f14037a;

    /* renamed from: b */
    private final AssetManager f14038b;

    /* renamed from: c */
    private T f14039c;

    public AbstractC3501b(AssetManager assetManager, String str) {
        this.f14038b = assetManager;
        this.f14037a = str;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: b */
    public void mo7546b() {
        T t = this.f14039c;
        if (t == null) {
            return;
        }
        try {
            mo13969c(t);
        } catch (IOException unused) {
        }
    }

    /* renamed from: c */
    protected abstract void mo13969c(T t);

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public void cancel() {
    }

    /* renamed from: d */
    protected abstract T mo13968d(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: e */
    public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super T> abstractC3504a) {
        try {
            T mo13968d = mo13968d(this.f14038b, this.f14037a);
            this.f14039c = mo13968d;
            abstractC3504a.mo13591d(mo13968d);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            abstractC3504a.mo13592c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public EnumC3495a getDataSource() {
        return EnumC3495a.LOCAL;
    }
}
