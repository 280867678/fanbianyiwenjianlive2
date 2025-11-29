package com.gen.p172mh.webapps.server;

import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Utils;
import com.github.p182a.p183a.C5839a;
import com.github.p182a.p183a.C5840b;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;

/* renamed from: com.gen.mh.webapps.server.a */
/* loaded from: classes4.dex */
public class C5774a extends NanoHTTPD {

    /* renamed from: b */
    public static String f16803b = "/defaultshost";

    /* renamed from: c */
    public static String f16804c = "workhost";

    /* renamed from: a */
    IWebFragmentController f16805a;

    public C5774a(String str, int i, IWebFragmentController iWebFragmentController) {
        super(str, i);
        this.f16805a = iWebFragmentController;
    }

    @Override // fi.iki.elonen.NanoHTTPD
    /* renamed from: a */
    public NanoHTTPD.Response mo18205a(NanoHTTPD.AbstractC17475k kVar) {
        C5839a b = C5840b.m51427b().m51426b(Utils.getExtension(kVar.mo18118h()));
        String a = b == null ? "application/stream" : b.m51433a();
        byte[] loadData = Utils.loadData((this.f16805a.getDefaultsPath() + kVar.mo18118h()).replace(f16803b, ""), Utils.ENCODE_TYPE.DEFAULT, this.f16805a.getWACrypto());
        if (loadData == null) {
            loadData = new byte[0];
        }
        return m18210a(NanoHTTPD.Response.Status.OK, a, new ByteArrayInputStream(loadData));
    }
}
