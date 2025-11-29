package com.cgfay.scan.engine;

import com.cgfay.scan.listener.OnCaptureListener;
import com.cgfay.scan.listener.OnMediaSelectedListener;
import com.cgfay.scan.loader.MediaLoader;
import com.cgfay.scan.loader.impl.GlideMediaLoader;
import com.cgfay.scan.model.MimeType;
import java.util.Set;

/* loaded from: classes6.dex */
public final class MediaScanParam {
    private static final MediaScanParam mInstance = new MediaScanParam();
    public OnCaptureListener captureListener;
    public boolean enableSelectGif;
    public int expectedItemSize;
    public boolean longClickEnable;
    public MediaLoader mediaLoader;
    public OnMediaSelectedListener mediaSelectedListener;
    public Set<MimeType> mimeTypes;
    public boolean multiSelectEnable;
    public boolean showCapture;
    public boolean showImage;
    public boolean showVideo;
    public int spaceSize;
    public int spanCount = 3;
    public float thumbnailScale;

    private MediaScanParam() {
        reset();
    }

    public static MediaScanParam getInitialInstance() {
        MediaScanParam instance = getInstance();
        instance.reset();
        return instance;
    }

    private void reset() {
        this.showCapture = true;
        this.showImage = true;
        this.showVideo = true;
        this.enableSelectGif = true;
        this.longClickEnable = false;
        this.multiSelectEnable = false;
        this.spanCount = 3;
        this.thumbnailScale = 0.5f;
        this.mediaLoader = new GlideMediaLoader();
    }

    public static MediaScanParam getInstance() {
        return mInstance;
    }

    public boolean showImageOnly() {
        return this.showImage && !this.showVideo;
    }

    public boolean showVideoOnly() {
        return this.showVideo && !this.showImage;
    }

    public boolean isLongClickEnable() {
        return this.longClickEnable;
    }

    public boolean isMultiSelectEnable() {
        return this.multiSelectEnable;
    }
}
