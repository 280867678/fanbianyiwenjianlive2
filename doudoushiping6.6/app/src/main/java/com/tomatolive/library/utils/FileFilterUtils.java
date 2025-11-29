package com.tomatolive.library.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.C3706w;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes5.dex */
public class FileFilterUtils implements FileFilter {
    private String fileSuffixName;

    public FileFilterUtils(String str) {
        this.fileSuffixName = str;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (C3706w.m58073b(file)) {
            return true;
        }
        return TextUtils.equals(C3706w.m58010y(file), this.fileSuffixName);
    }
}
