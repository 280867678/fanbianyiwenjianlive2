package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.image.EncodedImage;

class AddImageTransformMetaDataProducer$AddImageTransformMetaDataConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private AddImageTransformMetaDataProducer$AddImageTransformMetaDataConsumer(Consumer<EncodedImage> consumer) {
        super(consumer);
    }

    protected void onNewResultImpl(EncodedImage encodedImage, int i) {
        if (encodedImage == null) {
            getConsumer().onNewResult(null, i);
            return;
        }
        if (!EncodedImage.isMetaDataAvailable(encodedImage)) {
            encodedImage.parseMetaData();
        }
        getConsumer().onNewResult(encodedImage, i);
    }
}
