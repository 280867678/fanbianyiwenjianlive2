package com.bumptech.glide.load.resource.file;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.File;

/* loaded from: classes3.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    public boolean handles(@AbstractC0208af File file, @AbstractC0208af Options options) {
        return true;
    }

    public Resource<File> decode(@AbstractC0208af File file, int i, int i2, @AbstractC0208af Options options) {
        return new FileResource(file);
    }
}
