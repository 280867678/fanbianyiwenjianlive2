package com.umeng.socialize.net.p430a;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.socialize.Config;
import com.umeng.socialize.media.C16383h;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.base.SocializeRequest;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.utils.C16506e;

/* renamed from: com.umeng.socialize.net.a.a */
/* loaded from: classes5.dex */
public class C16388a extends SocializeRequest {

    /* renamed from: q */
    private static final String f51231q = "/share/multi_add/";

    /* renamed from: r */
    private static final int f51232r = 9;

    /* renamed from: s */
    private String f51233s;

    /* renamed from: t */
    private String f51234t;

    /* renamed from: u */
    private String f51235u;

    /* renamed from: v */
    private String f51236v;

    /* renamed from: w */
    private String f51237w;

    /* renamed from: x */
    private String f51238x;

    /* renamed from: y */
    private String f51239y;

    /* renamed from: z */
    private UMediaObject f51240z;

    public C16388a(Context context, String str, String str2) {
        super(context, "", C16389b.class, 9, URequest.RequestMethod.POST);
        this.f51454i = context;
        this.f51234t = str;
        this.f51239y = str2;
    }

    /* renamed from: a */
    public void m23001a(String str) {
        this.f51234t = str;
    }

    /* renamed from: b */
    public void m23000b(String str) {
        this.f51235u = str;
    }

    /* renamed from: c */
    public void m22999c(String str) {
        this.f51236v = str;
    }

    /* renamed from: d */
    public void m22998d(String str) {
        this.f51239y = str;
    }

    /* renamed from: e */
    public void m22997e(String str) {
        this.f51233s = str;
    }

    /* renamed from: a */
    public void m23002a(UMediaObject uMediaObject) {
        if (uMediaObject instanceof UMImage) {
            this.f51240z = uMediaObject;
        } else if (uMediaObject instanceof C16386k) {
            C16386k kVar = (C16386k) uMediaObject;
            this.f51237w = kVar.m23072e();
            this.f51238x = kVar.mo23075b();
            this.f51239y = kVar.m23078a();
            this.f51240z = kVar.mo23018c();
        } else if (uMediaObject instanceof C16384i) {
            C16384i iVar = (C16384i) uMediaObject;
            this.f51237w = iVar.m23072e();
            this.f51238x = iVar.mo23075b();
            this.f51239y = iVar.m23078a();
            this.f51240z = iVar.mo23018c();
        } else if (uMediaObject instanceof C16385j) {
            C16385j jVar = (C16385j) uMediaObject;
            this.f51237w = jVar.m23072e();
            this.f51238x = jVar.mo23075b();
            this.f51239y = jVar.m23078a();
            this.f51240z = jVar.mo23018c();
        } else if (uMediaObject instanceof C16383h) {
            C16383h hVar = (C16383h) uMediaObject;
            this.f51237w = hVar.m23072e();
            this.f51238x = hVar.mo23075b();
            this.f51239y = hVar.m23078a();
            this.f51240z = hVar.mo23018c();
        }
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest, com.umeng.socialize.net.utils.URequest
    /* renamed from: d */
    public void mo22825d() {
        super.mo22825d();
        Object[] objArr = new Object[2];
        objArr[0] = this.f51234t;
        String str = this.f51233s;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        String format = String.format("{\"%s\":\"%s\"}", objArr);
        String a = C16506e.m22542a(this.f51454i);
        m22831a(C16443b.f51507s, Config.Descriptor);
        m22831a("to", format);
        m22831a("sns", format);
        m22831a(C16443b.f51503o, a);
        m22831a("type", this.f51236v);
        m22831a(C16443b.f51474K, this.f51233s);
        m22831a("ct", this.f51239y);
        if (!TextUtils.isEmpty(this.f51238x)) {
            m22831a("url", this.f51238x);
        }
        if (!TextUtils.isEmpty(this.f51237w)) {
            m22831a("title", this.f51237w);
        }
        m22965b(this.f51240z);
    }

    @Override // com.umeng.socialize.net.base.SocializeRequest
    /* renamed from: e */
    protected String mo22963e() {
        return f51231q + C16506e.m22542a(this.f51454i) + "/" + Config.EntityKey + "/";
    }
}
