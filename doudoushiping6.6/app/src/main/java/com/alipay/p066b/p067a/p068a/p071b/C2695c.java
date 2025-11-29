package com.alipay.p066b.p067a.p068a.p071b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.alipay.b.a.a.b.c */
/* loaded from: classes2.dex */
final class C2695c implements FileFilter {

    /* renamed from: a */
    final /* synthetic */ C2694b f5284a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2695c(C2694b bVar) {
        this.f5284a = bVar;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
