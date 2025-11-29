package com.lzy.okgo.p256b;

import com.lzy.okgo.p257c.StringConvert;
import okhttp3.C6415ad;

/* renamed from: com.lzy.okgo.b.e */
/* loaded from: classes2.dex */
public abstract class StringCallback extends AbsCallback<String> {
    private StringConvert convert = new StringConvert();

    @Override // com.lzy.okgo.p257c.Converter
    public String convertResponse(C6415ad adVar) throws Throwable {
        String a = this.convert.convertResponse(adVar);
        adVar.close();
        return a;
    }
}
