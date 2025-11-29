package com.bumptech.glide.load.data.mediastore;

import java.io.File;

/* loaded from: classes.dex */
public class FileService {
    /* renamed from: a */
    public boolean m32988a(File file) {
        return file.exists();
    }

    /* renamed from: b */
    public long m32986b(File file) {
        return file.length();
    }

    /* renamed from: a */
    public File m32987a(String str) {
        return new File(str);
    }
}
