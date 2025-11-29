package com.luck.picture.lib.compress;

import android.net.Uri;
import com.luck.picture.lib.compress.Luban.Builder;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.IOException;
import java.io.InputStream;

class Luban$Builder$2 extends InputStreamAdapter {
    final /* synthetic */ Builder this$0;
    final /* synthetic */ Uri val$uri;

    public LocalMedia getMedia() {
        return null;
    }

    Luban$Builder$2(Builder builder, Uri uri) {
        this.this$0 = builder;
        this.val$uri = uri;
    }

    public InputStream openInternal() throws IOException {
        return Builder.access$1400(this.this$0).getContentResolver().openInputStream(this.val$uri);
    }

    public String getPath() {
        return this.val$uri.getPath();
    }
}
