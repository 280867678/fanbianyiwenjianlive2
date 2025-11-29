package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

abstract class DecodeProducer$ProgressiveDecoder extends DelegatingConsumer<EncodedImage, CloseableReference<CloseableImage>> {
    private static final int DECODE_EXCEPTION_MESSAGE_NUM_HEADER_BYTES = 10;
    private final String TAG = "ProgressiveDecoder";
    private final ImageDecodeOptions mImageDecodeOptions;
    @GuardedBy("this")
    private boolean mIsFinished;
    private final JobScheduler mJobScheduler;
    private final ProducerContext mProducerContext;
    private final ProducerListener mProducerListener;
    final /* synthetic */ DecodeProducer this$0;

    protected abstract int getIntermediateImageEndOffset(EncodedImage encodedImage);

    protected abstract QualityInfo getQualityInfo();

    public DecodeProducer$ProgressiveDecoder(final DecodeProducer decodeProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, final boolean z, int i) {
        this.this$0 = decodeProducer;
        super(consumer);
        this.mProducerContext = producerContext;
        this.mProducerListener = producerContext.getListener();
        this.mImageDecodeOptions = producerContext.getImageRequest().getImageDecodeOptions();
        this.mIsFinished = null;
        this.mJobScheduler = new JobScheduler(DecodeProducer.access$300(decodeProducer), new DecodeProducer$ProgressiveDecoder$1(this, decodeProducer, producerContext, i), this.mImageDecodeOptions.minDecodeIntervalMs);
        this.mProducerContext.addCallbacks(new BaseProducerContextCallbacks() {
            public void onIsIntermediateResultExpectedChanged() {
                if (DecodeProducer$ProgressiveDecoder.this.mProducerContext.isIntermediateResultExpected()) {
                    DecodeProducer$ProgressiveDecoder.this.mJobScheduler.scheduleJob();
                }
            }

            public void onCancellationRequested() {
                if (z) {
                    DecodeProducer$ProgressiveDecoder.this.handleCancellation();
                }
            }
        });
    }

    public void onNewResultImpl(EncodedImage encodedImage, int i) {
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("DecodeProducer#onNewResultImpl");
            }
            boolean isLast = BaseConsumer.isLast(i);
            if (isLast && !EncodedImage.isValid(encodedImage)) {
                handleError(new ExceptionWithNoStacktrace("Encoded image is not valid."));
            } else if (updateDecodeJob(encodedImage, i) == null) {
                if (FrescoSystrace.isTracing() != null) {
                    FrescoSystrace.endSection();
                }
            } else {
                encodedImage = BaseConsumer.statusHasFlag(i, 4);
                if (!(!isLast && encodedImage == null && this.mProducerContext.isIntermediateResultExpected() == null)) {
                    this.mJobScheduler.scheduleJob();
                }
                if (FrescoSystrace.isTracing() != null) {
                    FrescoSystrace.endSection();
                }
            }
        } finally {
            if (FrescoSystrace.isTracing() != 0) {
                FrescoSystrace.endSection();
            }
        }
    }

    protected void onProgressUpdateImpl(float f) {
        super.onProgressUpdateImpl(f * 0.99f);
    }

    public void onFailureImpl(Throwable th) {
        handleError(th);
    }

    public void onCancellationImpl() {
        handleCancellation();
    }

    protected boolean updateDecodeJob(EncodedImage encodedImage, int i) {
        return this.mJobScheduler.updateJob(encodedImage, i);
    }

    private void doDecode(EncodedImage encodedImage, int i) {
        Throwable e;
        CloseableImage closeableImage;
        DecodeProducer$ProgressiveDecoder decodeProducer$ProgressiveDecoder = this;
        int i2 = i;
        String str = DecodeProducer.PRODUCER_NAME;
        if ((encodedImage.getImageFormat() == DefaultImageFormats.JPEG || !BaseConsumer.isNotLast(i)) && !isFinished()) {
            if (EncodedImage.isValid(encodedImage)) {
                ImageFormat imageFormat = encodedImage.getImageFormat();
                String str2 = "unknown";
                String name = imageFormat != null ? imageFormat.getName() : str2;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(encodedImage.getWidth());
                String str3 = "x";
                stringBuilder.append(str3);
                stringBuilder.append(encodedImage.getHeight());
                String stringBuilder2 = stringBuilder.toString();
                String valueOf = String.valueOf(encodedImage.getSampleSize());
                boolean isLast = BaseConsumer.isLast(i);
                Object obj = (!isLast || BaseConsumer.statusHasFlag(i2, 8)) ? null : 1;
                boolean statusHasFlag = BaseConsumer.statusHasFlag(i2, 4);
                ResizeOptions resizeOptions = decodeProducer$ProgressiveDecoder.mProducerContext.getImageRequest().getResizeOptions();
                if (resizeOptions != null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(resizeOptions.width);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(resizeOptions.height);
                    str2 = stringBuilder3.toString();
                }
                String str4 = str2;
                try {
                    int intermediateImageEndOffset;
                    QualityInfo qualityInfo;
                    CloseableImage decode;
                    long queuedTime = decodeProducer$ProgressiveDecoder.mJobScheduler.getQueuedTime();
                    str2 = String.valueOf(decodeProducer$ProgressiveDecoder.mProducerContext.getImageRequest().getSourceUri());
                    if (obj == null) {
                        if (!statusHasFlag) {
                            intermediateImageEndOffset = getIntermediateImageEndOffset(encodedImage);
                            if (obj == null) {
                                if (statusHasFlag) {
                                    qualityInfo = getQualityInfo();
                                    decodeProducer$ProgressiveDecoder.mProducerListener.onProducerStart(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str);
                                    decode = DecodeProducer.access$700(decodeProducer$ProgressiveDecoder.this$0).decode(encodedImage, intermediateImageEndOffset, qualityInfo, decodeProducer$ProgressiveDecoder.mImageDecodeOptions);
                                    if (encodedImage.getSampleSize() != 1) {
                                        i2 |= 16;
                                    }
                                    decodeProducer$ProgressiveDecoder.mProducerListener.onProducerFinishWithSuccess(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str, getExtraMap(decode, queuedTime, qualityInfo, isLast, name, stringBuilder2, str4, valueOf));
                                    handleResult(decode, i2);
                                }
                            }
                            qualityInfo = ImmutableQualityInfo.FULL_QUALITY;
                            decodeProducer$ProgressiveDecoder.mProducerListener.onProducerStart(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str);
                            decode = DecodeProducer.access$700(decodeProducer$ProgressiveDecoder.this$0).decode(encodedImage, intermediateImageEndOffset, qualityInfo, decodeProducer$ProgressiveDecoder.mImageDecodeOptions);
                            try {
                                if (encodedImage.getSampleSize() != 1) {
                                    i2 |= 16;
                                }
                                decodeProducer$ProgressiveDecoder.mProducerListener.onProducerFinishWithSuccess(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str, getExtraMap(decode, queuedTime, qualityInfo, isLast, name, stringBuilder2, str4, valueOf));
                                handleResult(decode, i2);
                            } catch (Exception e2) {
                                e = e2;
                                closeableImage = decode;
                                decodeProducer$ProgressiveDecoder.mProducerListener.onProducerFinishWithFailure(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str, e, getExtraMap(closeableImage, queuedTime, qualityInfo, isLast, name, stringBuilder2, str4, valueOf));
                                handleError(e);
                                EncodedImage.closeSafely(encodedImage);
                            }
                        }
                    }
                    intermediateImageEndOffset = encodedImage.getSize();
                    if (obj == null) {
                        if (statusHasFlag) {
                            qualityInfo = getQualityInfo();
                            decodeProducer$ProgressiveDecoder.mProducerListener.onProducerStart(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str);
                            decode = DecodeProducer.access$700(decodeProducer$ProgressiveDecoder.this$0).decode(encodedImage, intermediateImageEndOffset, qualityInfo, decodeProducer$ProgressiveDecoder.mImageDecodeOptions);
                            if (encodedImage.getSampleSize() != 1) {
                                i2 |= 16;
                            }
                            decodeProducer$ProgressiveDecoder.mProducerListener.onProducerFinishWithSuccess(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str, getExtraMap(decode, queuedTime, qualityInfo, isLast, name, stringBuilder2, str4, valueOf));
                            handleResult(decode, i2);
                        }
                    }
                    qualityInfo = ImmutableQualityInfo.FULL_QUALITY;
                    decodeProducer$ProgressiveDecoder.mProducerListener.onProducerStart(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str);
                    try {
                        decode = DecodeProducer.access$700(decodeProducer$ProgressiveDecoder.this$0).decode(encodedImage, intermediateImageEndOffset, qualityInfo, decodeProducer$ProgressiveDecoder.mImageDecodeOptions);
                        if (encodedImage.getSampleSize() != 1) {
                            i2 |= 16;
                        }
                        decodeProducer$ProgressiveDecoder.mProducerListener.onProducerFinishWithSuccess(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str, getExtraMap(decode, queuedTime, qualityInfo, isLast, name, stringBuilder2, str4, valueOf));
                        handleResult(decode, i2);
                    } catch (RuntimeException e3) {
                        EncodedImage encodedImage2 = e3.getEncodedImage();
                        FLog.w("ProgressiveDecoder", "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", new Object[]{e3.getMessage(), str2, encodedImage2.getFirstBytesAsHexString(10), Integer.valueOf(encodedImage2.getSize())});
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                        closeableImage = null;
                        decodeProducer$ProgressiveDecoder.mProducerListener.onProducerFinishWithFailure(decodeProducer$ProgressiveDecoder.mProducerContext.getId(), str, e, getExtraMap(closeableImage, queuedTime, qualityInfo, isLast, name, stringBuilder2, str4, valueOf));
                        handleError(e);
                        EncodedImage.closeSafely(encodedImage);
                    }
                } finally {
                    EncodedImage.closeSafely(encodedImage);
                }
            }
        }
    }

    private Map<String, String> getExtraMap(@Nullable CloseableImage closeableImage, long j, QualityInfo qualityInfo, boolean z, String str, String str2, String str3, String str4) {
        CloseableImage closeableImage2 = closeableImage;
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        if (!this.mProducerListener.requiresExtraMap(this.mProducerContext.getId())) {
            return null;
        }
        String valueOf = String.valueOf(j);
        String valueOf2 = String.valueOf(qualityInfo.isOfGoodEnoughQuality());
        String valueOf3 = String.valueOf(z);
        boolean z2 = closeableImage2 instanceof CloseableStaticBitmap;
        String str9 = DecodeProducer.SAMPLE_SIZE;
        String str10 = DecodeProducer.REQUESTED_IMAGE_SIZE;
        String str11 = DecodeProducer.EXTRA_IMAGE_FORMAT_NAME;
        String str12 = "encodedImageSize";
        String str13 = DecodeProducer.EXTRA_IS_FINAL;
        String str14 = DecodeProducer.EXTRA_HAS_GOOD_QUALITY;
        String str15 = "queueTime";
        if (z2) {
            Bitmap underlyingBitmap = ((CloseableStaticBitmap) closeableImage2).getUnderlyingBitmap();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(underlyingBitmap.getWidth());
            stringBuilder.append("x");
            stringBuilder.append(underlyingBitmap.getHeight());
            String stringBuilder2 = stringBuilder.toString();
            Map hashMap = new HashMap(8);
            hashMap.put(DecodeProducer.EXTRA_BITMAP_SIZE, stringBuilder2);
            hashMap.put(str15, valueOf);
            hashMap.put(str14, valueOf2);
            hashMap.put(str13, valueOf3);
            hashMap.put(str12, str6);
            hashMap.put(str11, str5);
            hashMap.put(str10, str7);
            hashMap.put(str9, str4);
            return ImmutableMap.copyOf(hashMap);
        }
        stringBuilder2 = str8;
        hashMap = new HashMap(7);
        hashMap.put(str15, valueOf);
        hashMap.put(str14, valueOf2);
        hashMap.put(str13, valueOf3);
        hashMap.put(str12, str6);
        hashMap.put(str11, str5);
        hashMap.put(str10, str7);
        hashMap.put(str9, stringBuilder2);
        return ImmutableMap.copyOf(hashMap);
    }

    private synchronized boolean isFinished() {
        return this.mIsFinished;
    }

    private void maybeFinish(boolean z) {
        synchronized (this) {
            if (z) {
                if (!this.mIsFinished) {
                    getConsumer().onProgressUpdate(1.0f);
                    this.mIsFinished = true;
                    this.mJobScheduler.clearJob();
                    return;
                }
            }
        }
    }

    private void handleResult(CloseableImage closeableImage, int i) {
        closeableImage = CloseableReference.of(closeableImage);
        try {
            maybeFinish(BaseConsumer.isLast(i));
            getConsumer().onNewResult(closeableImage, i);
        } finally {
            CloseableReference.closeSafely(closeableImage);
        }
    }

    private void handleError(Throwable th) {
        maybeFinish(true);
        getConsumer().onFailure(th);
    }

    private void handleCancellation() {
        maybeFinish(true);
        getConsumer().onCancellation();
    }
}
