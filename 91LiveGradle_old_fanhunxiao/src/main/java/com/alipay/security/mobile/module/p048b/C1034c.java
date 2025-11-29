package com.alipay.security.mobile.module.p048b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.security.mobile.module.b.c */
public final class C1034c implements FileFilter {
    C1034c(C1033b bVar) {
    }

    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
