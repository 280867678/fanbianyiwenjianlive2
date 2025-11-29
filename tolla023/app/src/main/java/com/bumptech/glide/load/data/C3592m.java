package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.m */
/* loaded from: classes.dex */
public class C3592m extends AbstractC3574b<InputStream> {
    public C3592m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: a */
    public Class<InputStream> mo8356a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3574b
    /* renamed from: f */
    public void mo14880c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3574b
    /* renamed from: g */
    public InputStream mo14879d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
