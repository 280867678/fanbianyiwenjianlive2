package com.luck.picture.lib.compress;

import com.luck.picture.lib.compress.Luban.Builder;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

class Luban$Builder$4 extends InputStreamAdapter {
    final /* synthetic */ Builder this$0;
    final /* synthetic */ String val$string;

    public LocalMedia getMedia() {
        return null;
    }

    Luban$Builder$4(Builder builder, String str) {
        this.this$0 = builder;
        this.val$string = str;
    }

    public InputStream openInternal() throws IOException {
        return new FileInputStream(this.val$string);
    }

    public String getPath() {
        return this.val$string;
    }
}
