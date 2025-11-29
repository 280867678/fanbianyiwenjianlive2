package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.m */
/* loaded from: classes.dex */
public class C3519m extends AbstractC3501b<InputStream> {
    public C3519m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: a */
    public Class<InputStream> mo7547a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3501b
    /* renamed from: f */
    public void mo13969c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3501b
    /* renamed from: g */
    public InputStream mo13968d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
