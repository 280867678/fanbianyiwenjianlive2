package com.facebook.imagepipeline.producers;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;

class PostprocessorProducer$SingleUsePostprocessorConsumer extends DelegatingConsumer<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> {
    final /* synthetic */ PostprocessorProducer this$0;

    private PostprocessorProducer$SingleUsePostprocessorConsumer(PostprocessorProducer postprocessorProducer, PostprocessorProducer$PostprocessorConsumer postprocessorProducer$PostprocessorConsumer) {
        this.this$0 = postprocessorProducer;
        super(postprocessorProducer$PostprocessorConsumer);
    }

    protected void onNewResultImpl(CloseableReference<CloseableImage> closeableReference, int i) {
        if (!BaseConsumer.isNotLast(i)) {
            getConsumer().onNewResult(closeableReference, i);
        }
    }
}
