package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

class PostprocessorProducer$PostprocessorConsumer extends DelegatingConsumer<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> {
    @GuardedBy("PostprocessorConsumer.this")
    private boolean mIsClosed;
    @GuardedBy("PostprocessorConsumer.this")
    private boolean mIsDirty = false;
    @GuardedBy("PostprocessorConsumer.this")
    private boolean mIsPostProcessingRunning = false;
    private final ProducerListener mListener;
    private final Postprocessor mPostprocessor;
    private final String mRequestId;
    @GuardedBy("PostprocessorConsumer.this")
    @Nullable
    private CloseableReference<CloseableImage> mSourceImageRef = null;
    @GuardedBy("PostprocessorConsumer.this")
    private int mStatus = 0;
    final /* synthetic */ PostprocessorProducer this$0;

    public PostprocessorProducer$PostprocessorConsumer(final PostprocessorProducer postprocessorProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerListener producerListener, String str, Postprocessor postprocessor, ProducerContext producerContext) {
        this.this$0 = postprocessorProducer;
        super(consumer);
        this.mListener = producerListener;
        this.mRequestId = str;
        this.mPostprocessor = postprocessor;
        producerContext.addCallbacks(new BaseProducerContextCallbacks() {
            public void onCancellationRequested() {
                PostprocessorProducer$PostprocessorConsumer.this.maybeNotifyOnCancellation();
            }
        });
    }

    protected void onNewResultImpl(CloseableReference<CloseableImage> closeableReference, int i) {
        if (CloseableReference.isValid(closeableReference)) {
            updateSourceImageRef(closeableReference, i);
            return;
        }
        if (BaseConsumer.isLast(i) != null) {
            maybeNotifyOnNewResult(null, i);
        }
    }

    protected void onFailureImpl(Throwable th) {
        maybeNotifyOnFailure(th);
    }

    protected void onCancellationImpl() {
        maybeNotifyOnCancellation();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void updateSourceImageRef(@javax.annotation.Nullable com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage> r2, int r3) {
        /*
        r1 = this;
        monitor-enter(r1);
        r0 = r1.mIsClosed;	 Catch:{ all -> 0x0022 }
        if (r0 == 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r1);	 Catch:{ all -> 0x0022 }
        return;
    L_0x0007:
        r0 = r1.mSourceImageRef;	 Catch:{ all -> 0x0022 }
        r2 = com.facebook.common.references.CloseableReference.cloneOrNull(r2);	 Catch:{ all -> 0x0022 }
        r1.mSourceImageRef = r2;	 Catch:{ all -> 0x0022 }
        r1.mStatus = r3;	 Catch:{ all -> 0x0022 }
        r2 = 1;
        r1.mIsDirty = r2;	 Catch:{ all -> 0x0022 }
        r2 = r1.setRunningIfDirtyAndNotRunning();	 Catch:{ all -> 0x0022 }
        monitor-exit(r1);	 Catch:{ all -> 0x0022 }
        com.facebook.common.references.CloseableReference.closeSafely(r0);
        if (r2 == 0) goto L_0x0021;
    L_0x001e:
        r1.submitPostprocessing();
    L_0x0021:
        return;
    L_0x0022:
        r2 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x0022 }
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.PostprocessorProducer$PostprocessorConsumer.updateSourceImageRef(com.facebook.common.references.CloseableReference, int):void");
    }

    private void submitPostprocessing() {
        PostprocessorProducer.access$800(this.this$0).execute(new PostprocessorProducer$PostprocessorConsumer$2(this));
    }

    private void clearRunningAndStartIfDirty() {
        synchronized (this) {
            this.mIsPostProcessingRunning = false;
            boolean runningIfDirtyAndNotRunning = setRunningIfDirtyAndNotRunning();
        }
        if (runningIfDirtyAndNotRunning) {
            submitPostprocessing();
        }
    }

    private synchronized boolean setRunningIfDirtyAndNotRunning() {
        if (this.mIsClosed || !this.mIsDirty || this.mIsPostProcessingRunning || !CloseableReference.isValid(this.mSourceImageRef)) {
            return false;
        }
        this.mIsPostProcessingRunning = true;
        return true;
    }

    private void doPostprocessing(CloseableReference<CloseableImage> closeableReference, int i) {
        Preconditions.checkArgument(CloseableReference.isValid(closeableReference));
        if (shouldPostprocess((CloseableImage) closeableReference.get())) {
            ProducerListener producerListener = this.mListener;
            String str = this.mRequestId;
            String str2 = PostprocessorProducer.NAME;
            producerListener.onProducerStart(str, str2);
            CloseableReference closeableReference2 = null;
            try {
                closeableReference2 = postprocessInternal((CloseableImage) closeableReference.get());
                this.mListener.onProducerFinishWithSuccess(this.mRequestId, str2, getExtraMap(this.mListener, this.mRequestId, this.mPostprocessor));
                maybeNotifyOnNewResult(closeableReference2, i);
            } catch (CloseableReference<CloseableImage> closeableReference3) {
                this.mListener.onProducerFinishWithFailure(this.mRequestId, str2, closeableReference3, getExtraMap(this.mListener, this.mRequestId, this.mPostprocessor));
                maybeNotifyOnFailure(closeableReference3);
            } finally {
                CloseableReference.closeSafely(closeableReference2);
            }
        } else {
            maybeNotifyOnNewResult(closeableReference3, i);
        }
    }

    private Map<String, String> getExtraMap(ProducerListener producerListener, String str, Postprocessor postprocessor) {
        if (producerListener.requiresExtraMap(str) == null) {
            return null;
        }
        return ImmutableMap.of("Postprocessor", postprocessor.getName());
    }

    private boolean shouldPostprocess(CloseableImage closeableImage) {
        return closeableImage instanceof CloseableStaticBitmap;
    }

    private CloseableReference<CloseableImage> postprocessInternal(CloseableImage closeableImage) {
        CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) closeableImage;
        CloseableReference process = this.mPostprocessor.process(closeableStaticBitmap.getUnderlyingBitmap(), PostprocessorProducer.access$900(this.this$0));
        try {
            closeableImage = CloseableReference.of(new CloseableStaticBitmap(process, closeableImage.getQualityInfo(), closeableStaticBitmap.getRotationAngle(), closeableStaticBitmap.getExifOrientation()));
            return closeableImage;
        } finally {
            CloseableReference.closeSafely(process);
        }
    }

    private void maybeNotifyOnNewResult(CloseableReference<CloseableImage> closeableReference, int i) {
        boolean isLast = BaseConsumer.isLast(i);
        if ((!isLast && !isClosed()) || (isLast && close())) {
            getConsumer().onNewResult(closeableReference, i);
        }
    }

    private void maybeNotifyOnFailure(Throwable th) {
        if (close()) {
            getConsumer().onFailure(th);
        }
    }

    private void maybeNotifyOnCancellation() {
        if (close()) {
            getConsumer().onCancellation();
        }
    }

    private synchronized boolean isClosed() {
        return this.mIsClosed;
    }

    private boolean close() {
        synchronized (this) {
            if (this.mIsClosed) {
                return false;
            }
            CloseableReference closeableReference = this.mSourceImageRef;
            this.mSourceImageRef = null;
            this.mIsClosed = true;
            CloseableReference.closeSafely(closeableReference);
            return true;
        }
    }
}
