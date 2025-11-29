package com.luck.picture.lib.compress;

import com.luck.picture.lib.compress.Luban.Builder;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

class Luban$Builder$5 extends InputStreamAdapter {
    final /* synthetic */ Builder this$0;
    final /* synthetic */ String val$path;

    public LocalMedia getMedia() {
        return null;
    }

    Luban$Builder$5(Builder builder, String str) {
        this.this$0 = builder;
        this.val$path = str;
    }

    public InputStream openInternal() throws IOException {
        return new FileInputStream(this.val$path);
    }

    public String getPath() {
        return this.val$path;
    }
}
