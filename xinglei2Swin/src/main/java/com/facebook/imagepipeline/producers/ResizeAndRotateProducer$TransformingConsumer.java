package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.TriState;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.transcoder.ImageTranscodeResult;
import com.facebook.imagepipeline.transcoder.ImageTranscoder;
import com.facebook.imagepipeline.transcoder.ImageTranscoderFactory;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

class ResizeAndRotateProducer$TransformingConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private final ImageTranscoderFactory mImageTranscoderFactory;
    private boolean mIsCancelled = false;
    private final boolean mIsResizingEnabled;
    private final JobScheduler mJobScheduler;
    private final ProducerContext mProducerContext;
    final /* synthetic */ ResizeAndRotateProducer this$0;

    ResizeAndRotateProducer$TransformingConsumer(final ResizeAndRotateProducer resizeAndRotateProducer, final Consumer<EncodedImage> consumer, ProducerContext producerContext, boolean z, ImageTranscoderFactory imageTranscoderFactory) {
        this.this$0 = resizeAndRotateProducer;
        super(consumer);
        this.mProducerContext = producerContext;
        this.mIsResizingEnabled = z;
        this.mImageTranscoderFactory = imageTranscoderFactory;
        this.mJobScheduler = new JobScheduler(ResizeAndRotateProducer.access$300(resizeAndRotateProducer), new ResizeAndRotateProducer$TransformingConsumer$1(this, resizeAndRotateProducer), 100);
        this.mProducerContext.addCallbacks(new BaseProducerContextCallbacks() {
            public void onIsIntermediateResultExpectedChanged() {
                if (ResizeAndRotateProducer$TransformingConsumer.this.mProducerContext.isIntermediateResultExpected()) {
                    ResizeAndRotateProducer$TransformingConsumer.this.mJobScheduler.scheduleJob();
                }
            }

            public void onCancellationRequested() {
                ResizeAndRotateProducer$TransformingConsumer.this.mJobScheduler.clearJob();
                ResizeAndRotateProducer$TransformingConsumer.this.mIsCancelled = true;
                consumer.onCancellation();
            }
        });
    }

    protected void onNewResultImpl(@Nullable EncodedImage encodedImage, int i) {
        if (!this.mIsCancelled) {
            boolean isLast = BaseConsumer.isLast(i);
            if (encodedImage == null) {
                if (isLast) {
                    getConsumer().onNewResult(0, 1);
                }
                return;
            }
            TriState access$700 = ResizeAndRotateProducer.access$700(this.mProducerContext.getImageRequest(), encodedImage, (ImageTranscoder) Preconditions.checkNotNull(this.mImageTranscoderFactory.createImageTranscoder(encodedImage.getImageFormat(), this.mIsResizingEnabled)));
            if (!isLast && access$700 == TriState.UNSET) {
                return;
            }
            if (access$700 != TriState.YES) {
                if (!(this.mProducerContext.getImageRequest().getRotationOptions().canDeferUntilRendered() || encodedImage.getRotationAngle() == 0 || encodedImage.getRotationAngle() == -1)) {
                    encodedImage = moveImage(encodedImage);
                    encodedImage.setRotationAngle(0);
                }
                getConsumer().onNewResult(encodedImage, i);
            } else if (this.mJobScheduler.updateJob(encodedImage, i) != null) {
                if (isLast || this.mProducerContext.isIntermediateResultExpected() != null) {
                    this.mJobScheduler.scheduleJob();
                }
            }
        }
    }

    private EncodedImage moveImage(EncodedImage encodedImage) {
        EncodedImage cloneOrNull = EncodedImage.cloneOrNull(encodedImage);
        encodedImage.close();
        return cloneOrNull;
    }

    private void doTransform(EncodedImage encodedImage, int i, ImageTranscoder imageTranscoder) {
        String str = "ResizeAndRotateProducer";
        this.mProducerContext.getListener().onProducerStart(this.mProducerContext.getId(), str);
        ImageRequest imageRequest = this.mProducerContext.getImageRequest();
        OutputStream newOutputStream = ResizeAndRotateProducer.access$800(this.this$0).newOutputStream();
        Map map = null;
        try {
            ImageTranscodeResult transcode = imageTranscoder.transcode(encodedImage, newOutputStream, imageRequest.getRotationOptions(), imageRequest.getResizeOptions(), null, Integer.valueOf(85));
            if (transcode.getTranscodeStatus() != 2) {
                map = getExtraMap(encodedImage, imageRequest.getResizeOptions(), transcode, imageTranscoder.getIdentifier());
                encodedImage = CloseableReference.of(newOutputStream.toByteBuffer());
                try {
                    imageTranscoder = new EncodedImage(encodedImage);
                    imageTranscoder.setImageFormat(DefaultImageFormats.JPEG);
                    imageTranscoder.parseMetaData();
                    this.mProducerContext.getListener().onProducerFinishWithSuccess(this.mProducerContext.getId(), str, map);
                    if (transcode.getTranscodeStatus() != 1) {
                        i |= 16;
                    }
                    getConsumer().onNewResult(imageTranscoder, i);
                    EncodedImage.closeSafely(imageTranscoder);
                    CloseableReference.closeSafely(encodedImage);
                    newOutputStream.close();
                } catch (Throwable th) {
                    CloseableReference.closeSafely(encodedImage);
                }
            } else {
                throw new RuntimeException("Error while transcoding the image");
            }
        } catch (EncodedImage encodedImage2) {
            try {
                this.mProducerContext.getListener().onProducerFinishWithFailure(this.mProducerContext.getId(), str, encodedImage2, map);
                if (BaseConsumer.isLast(i) != 0) {
                    getConsumer().onFailure(encodedImage2);
                }
                newOutputStream.close();
            } catch (Throwable th2) {
                newOutputStream.close();
            }
        }
    }

    private Map<String, String> getExtraMap(EncodedImage encodedImage, @Nullable ResizeOptions resizeOptions, @Nullable ImageTranscodeResult imageTranscodeResult, @Nullable String str) {
        if (!this.mProducerContext.getListener().requiresExtraMap(this.mProducerContext.getId())) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(encodedImage.getWidth());
        String str2 = "x";
        stringBuilder.append(str2);
        stringBuilder.append(encodedImage.getHeight());
        String stringBuilder2 = stringBuilder.toString();
        if (resizeOptions != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(resizeOptions.width);
            stringBuilder3.append(str2);
            stringBuilder3.append(resizeOptions.height);
            resizeOptions = stringBuilder3.toString();
        } else {
            resizeOptions = "Unspecified";
        }
        Map hashMap = new HashMap();
        hashMap.put("Image format", String.valueOf(encodedImage.getImageFormat()));
        hashMap.put("Original size", stringBuilder2);
        hashMap.put("Requested size", resizeOptions);
        hashMap.put("queueTime", String.valueOf(this.mJobScheduler.getQueuedTime()));
        hashMap.put("Transcoder id", str);
        hashMap.put("Transcoding result", String.valueOf(imageTranscodeResult));
        return ImmutableMap.copyOf(hashMap);
    }
}
