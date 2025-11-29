package com.github.piasy.biv.view;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;

/* loaded from: classes7.dex */
public class ImageViewFactory {
    /* JADX INFO: Access modifiers changed from: protected */
    public View createAnimatedImageView(Context context, int i, int i2) {
        return null;
    }

    public boolean isAnimatedContent(int i) {
        return i == 1 || i == 2;
    }

    public void loadAnimatedContent(View view, int i, File file) {
    }

    public void loadThumbnailContent(View view, Uri uri) {
    }

    public final View createMainView(Context context, int i, int i2) {
        if (i == 1 || i == 2) {
            return createAnimatedImageView(context, i, i2);
        }
        return createStillImageView(context);
    }

    protected SubsamplingScaleImageView createStillImageView(Context context) {
        return new SubsamplingScaleImageView(context);
    }

    public void loadSillContent(View view, Uri uri) {
        if (view instanceof SubsamplingScaleImageView) {
            ((SubsamplingScaleImageView) view).setImage(ImageSource.uri(uri));
        }
    }

    public View createThumbnailView(Context context, ImageView.ScaleType scaleType, boolean z) {
        ImageView imageView = new ImageView(context);
        if (scaleType != null) {
            imageView.setScaleType(scaleType);
        }
        return imageView;
    }

    public void loadThumbnailContent(View view, File file) {
        if (view instanceof ImageView) {
            ((ImageView) view).setImageURI(Uri.fromFile(file));
        }
    }
}
