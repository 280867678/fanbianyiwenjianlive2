package com.zzhoujay.richtext.callback;

public interface ImageGetter extends DrawableGetter, Recyclable {
    void registerImageLoadNotify(ImageLoadNotify imageLoadNotify);
}
