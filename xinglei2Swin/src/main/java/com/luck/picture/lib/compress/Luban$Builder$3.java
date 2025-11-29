package com.luck.picture.lib.compress;

import com.luck.picture.lib.compress.Luban.Builder;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

class Luban$Builder$3 extends InputStreamAdapter {
    final /* synthetic */ Builder this$0;
    final /* synthetic */ File val$file;

    public LocalMedia getMedia() {
        return null;
    }

    Luban$Builder$3(Builder builder, File file) {
        this.this$0 = builder;
        this.val$file = file;
    }

    public InputStream openInternal() throws IOException {
        return new FileInputStream(this.val$file);
    }

    public String getPath() {
        return this.val$file.getAbsolutePath();
    }
}
