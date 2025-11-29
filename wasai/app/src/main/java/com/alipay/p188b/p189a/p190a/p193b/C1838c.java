package com.alipay.p188b.p189a.p190a.p193b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.alipay.b.a.a.b.c */
/* loaded from: classes.dex */
final class C1838c implements FileFilter {

    /* renamed from: a */
    final /* synthetic */ C1837b f8106a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1838c(C1837b bVar) {
        this.f8106a = bVar;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
