package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;

class LocalVideoThumbnailProducer$1 extends StatefulProducerRunnable<CloseableReference<CloseableImage>> {
    final /* synthetic */ LocalVideoThumbnailProducer this$0;
    final /* synthetic */ ImageRequest val$imageRequest;
    final /* synthetic */ ProducerListener val$listener;
    final /* synthetic */ String val$requestId;

    LocalVideoThumbnailProducer$1(LocalVideoThumbnailProducer localVideoThumbnailProducer, Consumer consumer, ProducerListener producerListener, String str, String str2, ProducerListener producerListener2, String str3, ImageRequest imageRequest) {
        this.this$0 = localVideoThumbnailProducer;
        this.val$listener = producerListener2;
        this.val$requestId = str3;
        this.val$imageRequest = imageRequest;
        super(consumer, producerListener, str, str2);
    }

    protected void onSuccess(CloseableReference<CloseableImage> closeableReference) {
        super.onSuccess(closeableReference);
        this.val$listener.onUltimateProducerReached(this.val$requestId, LocalVideoThumbnailProducer.PRODUCER_NAME, closeableReference != null ? true : null);
    }

    protected void onFailure(Exception exception) {
        super.onFailure(exception);
        this.val$listener.onUltimateProducerReached(this.val$requestId, LocalVideoThumbnailProducer.PRODUCER_NAME, false);
    }

    protected CloseableReference<CloseableImage> getResult() throws Exception {
        String access$000 = LocalVideoThumbnailProducer.access$000(this.this$0, this.val$imageRequest);
        if (access$000 == null) {
            return null;
        }
        Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(access$000, LocalVideoThumbnailProducer.access$100(this.val$imageRequest));
        if (createVideoThumbnail == null) {
            return null;
        }
        return CloseableReference.of(new CloseableStaticBitmap(createVideoThumbnail, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
    }

    protected Map<String, String> getExtraMapOnSuccess(CloseableReference<CloseableImage> closeableReference) {
        return ImmutableMap.of("createdThumbnail", String.valueOf(closeableReference != null ? true : null));
    }

    protected void disposeResult(CloseableReference<CloseableImage> closeableReference) {
        CloseableReference.closeSafely(closeableReference);
    }
}
