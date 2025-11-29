package com.jess.arms.http.imageloader;

import android.widget.ImageView;

/* loaded from: classes7.dex */
public class ImageConfig {
    protected int errorPic;
    protected ImageView imageView;
    protected int placeholder;
    protected String url;

    public String getUrl() {
        return this.url;
    }

    public ImageView getImageView() {
        return this.imageView;
    }

    public int getPlaceholder() {
        return this.placeholder;
    }

    public int getErrorPic() {
        return this.errorPic;
    }
}
