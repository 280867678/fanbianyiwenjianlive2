package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;

/* renamed from: com.gen.mh.webapps.pugins.a */
/* loaded from: classes4.dex */
public class C5761a extends Plugin {
    public C5761a() {
        super("close");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51441i("close");
        getWebViewFragment().close();
        bVar.response(null);
    }
}
