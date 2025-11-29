package com.tomatolive.library.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.e;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes2.dex */
public class FileFilterUtils implements FileFilter {
    private String fileSuffixName;

    public FileFilterUtils(String str) {
        this.fileSuffixName = str;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (e.f(file)) {
            return true;
        }
        return TextUtils.equals(e.e(file), this.fileSuffixName);
    }
}
