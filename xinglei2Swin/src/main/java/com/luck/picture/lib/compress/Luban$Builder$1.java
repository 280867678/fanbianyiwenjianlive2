package com.luck.picture.lib.compress;

import android.net.Uri;
import android.text.TextUtils;
import com.luck.picture.lib.compress.Luban.Builder;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

class Luban$Builder$1 extends InputStreamAdapter {
    final /* synthetic */ Builder this$0;
    final /* synthetic */ LocalMedia val$media;

    Luban$Builder$1(Builder builder, LocalMedia localMedia) {
        this.this$0 = builder;
        this.val$media = localMedia;
    }

    public InputStream openInternal() throws IOException {
        if (!PictureMimeType.isContent(this.val$media.getPath()) || this.val$media.isCut()) {
            InputStream inputStream;
            if (PictureMimeType.isHasHttp(this.val$media.getPath())) {
                inputStream = null;
            } else {
                inputStream = new FileInputStream(this.val$media.isCut() ? this.val$media.getCutPath() : this.val$media.getPath());
            }
            return inputStream;
        } else if (TextUtils.isEmpty(this.val$media.getAndroidQToPath())) {
            return Builder.access$1400(this.this$0).getContentResolver().openInputStream(Uri.parse(this.val$media.getPath()));
        } else {
            return new FileInputStream(this.val$media.getAndroidQToPath());
        }
    }

    public String getPath() {
        if (this.val$media.isCut()) {
            return this.val$media.getCutPath();
        }
        return TextUtils.isEmpty(this.val$media.getAndroidQToPath()) ? this.val$media.getPath() : this.val$media.getAndroidQToPath();
    }

    public LocalMedia getMedia() {
        return this.val$media;
    }
}
