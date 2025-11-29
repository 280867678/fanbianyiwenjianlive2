package p477jc.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import java.io.InputStream;
import p477jc.glide.load.Options;
import p477jc.glide.load.data.mediastore.MediaStoreUtil;
import p477jc.glide.load.data.mediastore.ThumbFetcher;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.load.model.ModelLoaderFactory;
import p477jc.glide.load.model.MultiModelLoaderFactory;
import p477jc.glide.signature.ObjectKey;

/* renamed from: jc.glide.load.model.stream.MediaStoreImageThumbLoader */
/* loaded from: classes.dex */
public class MediaStoreImageThumbLoader implements ModelLoader<Uri, InputStream> {
    private final Context context;

    public MediaStoreImageThumbLoader(Context context) {
        this.context = context.getApplicationContext();
    }

    public ModelLoader.LoadData<InputStream> buildLoadData(@AbstractC0208af Uri uri, int i, int i2, @AbstractC0208af Options options) {
        if (MediaStoreUtil.isThumbnailSize(i, i2)) {
            return new ModelLoader.LoadData<>(new ObjectKey(uri), ThumbFetcher.buildImageFetcher(this.context, uri));
        }
        return null;
    }

    public boolean handles(@AbstractC0208af Uri uri) {
        return MediaStoreUtil.isMediaStoreImageUri(uri);
    }

    /* renamed from: jc.glide.load.model.stream.MediaStoreImageThumbLoader$Factory */
    /* loaded from: classes.dex */
    public static class Factory implements ModelLoaderFactory<Uri, InputStream> {
        private final Context context;

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        public Factory(Context context) {
            this.context = context;
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<Uri, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new MediaStoreImageThumbLoader(this.context);
        }
    }
}
