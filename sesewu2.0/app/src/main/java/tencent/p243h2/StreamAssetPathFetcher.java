package tencent.p243h2;

import android.content.res.AssetManager;
import java.io.InputStream;

/* renamed from: tencent.h2.m */
/* loaded from: classes.dex */
public class StreamAssetPathFetcher extends AssetPathFetcher<InputStream> {
    public StreamAssetPathFetcher(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo102a() {
        return InputStream.class;
    }

    @Override // tencent.p243h2.AssetPathFetcher
    /* renamed from: c */
    public void mo8355c(InputStream inputStream) {
        inputStream.close();
    }

    @Override // tencent.p243h2.AssetPathFetcher
    /* renamed from: d */
    public InputStream mo8354d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
