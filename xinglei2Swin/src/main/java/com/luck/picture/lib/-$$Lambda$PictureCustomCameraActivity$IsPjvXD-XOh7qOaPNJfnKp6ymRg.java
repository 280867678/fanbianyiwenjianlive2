package com.luck.picture.lib;

import android.widget.ImageView;
import com.luck.picture.lib.camera.listener.ImageCallbackListener;
import java.io.File;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PictureCustomCameraActivity$IsPjvXD-XOh7qOaPNJfnKp6ymRg implements ImageCallbackListener {
    private final /* synthetic */ PictureCustomCameraActivity f$0;

    public /* synthetic */ -$$Lambda$PictureCustomCameraActivity$IsPjvXD-XOh7qOaPNJfnKp6ymRg(PictureCustomCameraActivity pictureCustomCameraActivity) {
        this.f$0 = pictureCustomCameraActivity;
    }

    public final void onLoadImage(File file, ImageView imageView) {
        this.f$0.lambda$initView$0$PictureCustomCameraActivity(file, imageView);
    }
}
