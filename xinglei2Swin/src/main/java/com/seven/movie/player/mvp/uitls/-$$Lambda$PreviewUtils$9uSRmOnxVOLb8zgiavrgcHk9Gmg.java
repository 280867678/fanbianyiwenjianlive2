package com.seven.movie.player.mvp.uitls;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PreviewUtils$9uSRmOnxVOLb8zgiavrgcHk9Gmg implements Runnable {
    private final /* synthetic */ ImageView f$0;
    private final /* synthetic */ Bitmap f$1;

    public /* synthetic */ -$$Lambda$PreviewUtils$9uSRmOnxVOLb8zgiavrgcHk9Gmg(ImageView imageView, Bitmap bitmap) {
        this.f$0 = imageView;
        this.f$1 = bitmap;
    }

    public final void run() {
        this.f$0.setImageBitmap(this.f$1);
    }
}
