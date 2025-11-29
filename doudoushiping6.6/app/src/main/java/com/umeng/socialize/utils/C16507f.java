package com.umeng.socialize.utils;

import android.content.Context;
import android.os.Build;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.p418c.C16310c;

/* renamed from: com.umeng.socialize.utils.f */
/* loaded from: classes5.dex */
public class C16507f {

    /* renamed from: a */
    private String f51716a = "0";

    /* renamed from: b */
    private String f51717b = null;

    /* renamed from: c */
    private String f51718c = null;

    /* renamed from: d */
    private String f51719d = null;

    /* renamed from: e */
    private String f51720e = null;

    /* renamed from: f */
    private String f51721f = null;

    /* renamed from: g */
    private String f51722g = null;

    /* renamed from: h */
    private String f51723h = null;

    /* renamed from: i */
    private String f51724i = null;

    /* renamed from: j */
    private String f51725j;

    /* renamed from: k */
    private String f51726k;

    /* renamed from: l */
    private String f51727l;

    /* renamed from: m */
    private String f51728m;

    /* renamed from: n */
    private String f51729n;

    /* renamed from: o */
    private String f51730o;

    /* renamed from: p */
    private String f51731p;

    /* renamed from: q */
    private String f51732q;

    public C16507f(Context context) {
        this.f51725j = null;
        this.f51726k = null;
        this.f51727l = null;
        this.f51728m = null;
        this.f51729n = null;
        this.f51730o = null;
        this.f51731p = null;
        this.f51732q = null;
        this.f51725j = C16503b.m22595a(context);
        this.f51726k = C16503b.m22585f(context);
        this.f51727l = C16503b.m22591b(context)[0];
        this.f51728m = Build.MODEL;
        this.f51729n = "6.7.1";
        this.f51730o = "Android";
        this.f51731p = String.valueOf(System.currentTimeMillis());
        this.f51732q = C16310c.f50895i;
    }

    /* renamed from: a */
    public C16507f m22522a(String str) {
        this.f51717b = str;
        return this;
    }

    /* renamed from: b */
    public C16507f m22520b(String str) {
        this.f51718c = str;
        return this;
    }

    /* renamed from: c */
    public C16507f m22518c(String str) {
        this.f51719d = str;
        return this;
    }

    /* renamed from: d */
    public C16507f m22517d(String str) {
        this.f51720e = str;
        return this;
    }

    /* renamed from: a */
    public C16507f m22523a(SHARE_MEDIA share_media) {
        this.f51724i = share_media.toString();
        return this;
    }

    /* renamed from: e */
    public C16507f m22516e(String str) {
        this.f51721f = str;
        return this;
    }

    /* renamed from: f */
    public C16507f m22515f(String str) {
        this.f51723h = str;
        return this;
    }

    /* renamed from: g */
    public C16507f m22514g(String str) {
        this.f51722g = str;
        return this;
    }

    /* renamed from: a */
    public String m22524a() {
        return this.f51717b + this.f51718c + this.f51719d + "/" + this.f51720e + "/?" + m22519c();
    }

    /* renamed from: b */
    public String m22521b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f51717b);
        sb.append(this.f51718c);
        sb.append(this.f51719d);
        sb.append("/");
        sb.append(this.f51720e);
        sb.append("/?");
        String c = m22519c();
        C16504c.m22562i("base url: " + sb.toString());
        C16504c.m22562i("params: " + c);
        try {
            C16504c.m22562i("URLBuilder url=" + c);
            sb.append(c);
        } catch (Exception unused) {
            C16504c.m22563h("fail to encrypt query string");
            sb.append(c);
        }
        return sb.toString();
    }

    /* renamed from: c */
    private String m22519c() {
        StringBuilder sb = new StringBuilder();
        sb.append("via=");
        sb.append(this.f51724i.toLowerCase());
        sb.append("&opid=");
        sb.append(this.f51721f);
        sb.append("&ak=");
        sb.append(this.f51719d);
        sb.append("&pcv=");
        sb.append(this.f51732q);
        sb.append("&tp=");
        sb.append(this.f51716a);
        if (this.f51725j != null) {
            sb.append("&imei=");
            sb.append(this.f51725j);
        }
        if (this.f51726k != null) {
            sb.append("&mac=");
            sb.append(this.f51726k);
        }
        if (this.f51727l != null) {
            sb.append("&en=");
            sb.append(this.f51727l);
        }
        if (this.f51728m != null) {
            sb.append("&de=");
            sb.append(this.f51728m);
        }
        if (this.f51729n != null) {
            sb.append("&sdkv=");
            sb.append(this.f51729n);
        }
        if (this.f51730o != null) {
            sb.append("&os=");
            sb.append(this.f51730o);
        }
        if (this.f51731p != null) {
            sb.append("&dt=");
            sb.append(this.f51731p);
        }
        if (this.f51722g != null) {
            sb.append("&uid=");
            sb.append(this.f51722g);
        }
        if (this.f51720e != null) {
            sb.append("&ek=");
            sb.append(this.f51720e);
        }
        if (this.f51723h != null) {
            sb.append("&sid=");
            sb.append(this.f51723h);
        }
        return sb.toString();
    }
}
