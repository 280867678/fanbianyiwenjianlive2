package com.lzy.okgo.p280b;

import com.lzy.okgo.p281c.StringConvert;
import okhttp3.C7483ad;

/* renamed from: com.lzy.okgo.b.e */
/* loaded from: classes2.dex */
public abstract class StringCallback extends AbsCallback<String> {
    private StringConvert convert = new StringConvert();

    @Override // com.lzy.okgo.p281c.Converter
    public String convertResponse(C7483ad adVar) throws Throwable {
        String a = this.convert.convertResponse(adVar);
        adVar.close();
        return a;
    }
}
