package p477jc.glide.load.data;

import android.content.res.AssetManager;
import android.support.annotation.AbstractC0208af;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: jc.glide.load.data.StreamAssetPathFetcher */
/* loaded from: classes.dex */
public class StreamAssetPathFetcher extends AssetPathFetcher<InputStream> {
    public StreamAssetPathFetcher(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p477jc.glide.load.data.AssetPathFetcher
    public InputStream loadResource(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void close(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // p477jc.glide.load.data.DataFetcher
    @AbstractC0208af
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }
}
