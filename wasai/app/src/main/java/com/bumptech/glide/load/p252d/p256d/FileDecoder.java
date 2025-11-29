package com.bumptech.glide.load.p252d.p256d;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import java.io.File;

/* renamed from: com.bumptech.glide.load.d.d.a */
/* loaded from: classes.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(File file, Options jVar) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<File> mo10475a(File file, int i, int i2, Options jVar) {
        return new FileResource(file);
    }
}
