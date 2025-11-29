package com.lzy.okgo.p256b;

import com.lzy.okgo.p257c.FileConvert;
import java.io.File;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.b.d */
/* loaded from: classes2.dex */
public abstract class FileCallback extends AbsCallback<File> {

    /* renamed from: a */
    private FileConvert f26074a;

    public FileCallback() {
        this(null);
    }

    public FileCallback(String str) {
        this(null, str);
    }

    public FileCallback(String str, String str2) {
        this.f26074a = new FileConvert(str, str2);
        this.f26074a.m10340a(this);
    }

    /* renamed from: a */
    public File convertResponse(C6415ad adVar) throws Throwable {
        File a = this.f26074a.convertResponse(adVar);
        adVar.close();
        return a;
    }
}
