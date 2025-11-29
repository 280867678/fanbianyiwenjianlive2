package com.bumptech.glide.load.resource.file;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.File;

/* loaded from: classes.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull File file, @NonNull Options options) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<File> mo32372a(@NonNull File file, int i, int i2, @NonNull Options options) {
        return new FileResource(file);
    }
}
