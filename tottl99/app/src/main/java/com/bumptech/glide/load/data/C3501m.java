package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.m */
/* loaded from: classes.dex */
public class C3501m extends AbstractC3483b<InputStream> {
    public C3501m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: a */
    public Class<InputStream> mo12949a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3483b
    /* renamed from: f */
    public void mo12955c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC3483b
    /* renamed from: g */
    public InputStream mo12957d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
