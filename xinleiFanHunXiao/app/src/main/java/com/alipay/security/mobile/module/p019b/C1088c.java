package com.alipay.security.mobile.module.p019b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.alipay.security.mobile.module.b.c */
/* loaded from: classes.dex */
final class C1088c implements FileFilter {

    /* renamed from: a */
    final /* synthetic */ C1087b f750a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1088c(C1087b bVar) {
        this.f750a = bVar;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
