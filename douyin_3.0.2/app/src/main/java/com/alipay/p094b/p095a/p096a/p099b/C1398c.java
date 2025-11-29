package com.alipay.p094b.p095a.p096a.p099b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.alipay.b.a.a.b.c */
/* loaded from: classes.dex */
final class C1398c implements FileFilter {

    /* renamed from: a */
    final /* synthetic */ C1397b f9512a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1398c(C1397b bVar) {
        this.f9512a = bVar;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
