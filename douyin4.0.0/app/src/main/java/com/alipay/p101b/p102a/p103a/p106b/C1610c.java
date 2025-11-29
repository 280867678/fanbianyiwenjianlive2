package com.alipay.p101b.p102a.p103a.p106b;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* renamed from: com.alipay.b.a.a.b.c */
/* loaded from: classes.dex */
final class C1610c implements FileFilter {

    /* renamed from: a */
    final /* synthetic */ C1609b f11042a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1610c(C1609b bVar) {
        this.f11042a = bVar;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
