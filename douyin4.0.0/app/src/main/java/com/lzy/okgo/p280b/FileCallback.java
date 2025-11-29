package com.lzy.okgo.p280b;

import com.lzy.okgo.p281c.FileConvert;
import java.io.File;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.b.d */
/* loaded from: classes2.dex */
public abstract class FileCallback extends AbsCallback<File> {

    /* renamed from: a */
    private FileConvert f28258a;

    public FileCallback() {
        this(null);
    }

    public FileCallback(String str) {
        this(null, str);
    }

    public FileCallback(String str, String str2) {
        this.f28258a = new FileConvert(str, str2);
        this.f28258a.m12753a(this);
    }

    /* renamed from: a */
    public File convertResponse(C7483ad adVar) throws Throwable {
        File a = this.f28258a.convertResponse(adVar);
        adVar.close();
        return a;
    }
}
