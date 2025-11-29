package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.decoder.ProgressiveJpegConfig;
import com.facebook.imagepipeline.decoder.ProgressiveJpegParser;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;

class DecodeProducer$NetworkImagesProgressiveDecoder extends DecodeProducer$ProgressiveDecoder {
    private int mLastScheduledScanNumber = null;
    private final ProgressiveJpegConfig mProgressiveJpegConfig;
    private final ProgressiveJpegParser mProgressiveJpegParser;
    final /* synthetic */ DecodeProducer this$0;

    public DecodeProducer$NetworkImagesProgressiveDecoder(DecodeProducer decodeProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, ProgressiveJpegParser progressiveJpegParser, ProgressiveJpegConfig progressiveJpegConfig, boolean z, int i) {
        this.this$0 = decodeProducer;
        super(decodeProducer, consumer, producerContext, z, i);
        this.mProgressiveJpegParser = (ProgressiveJpegParser) Preconditions.checkNotNull(progressiveJpegParser);
        this.mProgressiveJpegConfig = (ProgressiveJpegConfig) Preconditions.checkNotNull(progressiveJpegConfig);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected synchronized boolean updateDecodeJob(com.facebook.imagepipeline.image.EncodedImage r4, int r5) {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = super.updateDecodeJob(r4, r5);	 Catch:{ all -> 0x0057 }
        r1 = com.facebook.imagepipeline.producers.BaseConsumer.isNotLast(r5);	 Catch:{ all -> 0x0057 }
        if (r1 != 0) goto L_0x0013;
    L_0x000b:
        r1 = 8;
        r1 = com.facebook.imagepipeline.producers.BaseConsumer.statusHasFlag(r5, r1);	 Catch:{ all -> 0x0057 }
        if (r1 == 0) goto L_0x0055;
    L_0x0013:
        r1 = 4;
        r5 = com.facebook.imagepipeline.producers.BaseConsumer.statusHasFlag(r5, r1);	 Catch:{ all -> 0x0057 }
        if (r5 != 0) goto L_0x0055;
    L_0x001a:
        r5 = com.facebook.imagepipeline.image.EncodedImage.isValid(r4);	 Catch:{ all -> 0x0057 }
        if (r5 == 0) goto L_0x0055;
    L_0x0020:
        r5 = r4.getImageFormat();	 Catch:{ all -> 0x0057 }
        r1 = com.facebook.imageformat.DefaultImageFormats.JPEG;	 Catch:{ all -> 0x0057 }
        if (r5 != r1) goto L_0x0055;
    L_0x0028:
        r5 = r3.mProgressiveJpegParser;	 Catch:{ all -> 0x0057 }
        r4 = r5.parseMoreData(r4);	 Catch:{ all -> 0x0057 }
        r5 = 0;
        if (r4 != 0) goto L_0x0033;
    L_0x0031:
        monitor-exit(r3);
        return r5;
    L_0x0033:
        r4 = r3.mProgressiveJpegParser;	 Catch:{ all -> 0x0057 }
        r4 = r4.getBestScanNumber();	 Catch:{ all -> 0x0057 }
        r1 = r3.mLastScheduledScanNumber;	 Catch:{ all -> 0x0057 }
        if (r4 > r1) goto L_0x003f;
    L_0x003d:
        monitor-exit(r3);
        return r5;
    L_0x003f:
        r1 = r3.mProgressiveJpegConfig;	 Catch:{ all -> 0x0057 }
        r2 = r3.mLastScheduledScanNumber;	 Catch:{ all -> 0x0057 }
        r1 = r1.getNextScanNumberToDecode(r2);	 Catch:{ all -> 0x0057 }
        if (r4 >= r1) goto L_0x0053;
    L_0x0049:
        r1 = r3.mProgressiveJpegParser;	 Catch:{ all -> 0x0057 }
        r1 = r1.isEndMarkerRead();	 Catch:{ all -> 0x0057 }
        if (r1 != 0) goto L_0x0053;
    L_0x0051:
        monitor-exit(r3);
        return r5;
    L_0x0053:
        r3.mLastScheduledScanNumber = r4;	 Catch:{ all -> 0x0057 }
    L_0x0055:
        monitor-exit(r3);
        return r0;
    L_0x0057:
        r4 = move-exception;
        monitor-exit(r3);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.DecodeProducer$NetworkImagesProgressiveDecoder.updateDecodeJob(com.facebook.imagepipeline.image.EncodedImage, int):boolean");
    }

    protected int getIntermediateImageEndOffset(EncodedImage encodedImage) {
        return this.mProgressiveJpegParser.getBestScanEndOffset();
    }

    protected QualityInfo getQualityInfo() {
        return this.mProgressiveJpegConfig.getQualityInfo(this.mProgressiveJpegParser.getBestScanNumber());
    }
}
