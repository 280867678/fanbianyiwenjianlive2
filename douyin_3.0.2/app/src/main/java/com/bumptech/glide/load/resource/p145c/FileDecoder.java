package com.bumptech.glide.load.resource.p145c;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.File;

/* renamed from: com.bumptech.glide.load.resource.c.a */
/* loaded from: classes.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull File file, @NonNull Options fVar) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<File> mo24533a(@NonNull File file, int i, int i2, @NonNull Options fVar) {
        return new FileResource(file);
    }
}
