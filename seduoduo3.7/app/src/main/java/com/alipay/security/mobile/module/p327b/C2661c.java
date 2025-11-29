package com.alipay.security.mobile.module.p327b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.alipay.security.mobile.module.b.c */
/* loaded from: classes.dex */
public final class C2661c implements FileFilter {

    /* renamed from: a */
    public final /* synthetic */ C2660b f9037a;

    public C2661c(C2660b bVar) {
        this.f9037a = bVar;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
