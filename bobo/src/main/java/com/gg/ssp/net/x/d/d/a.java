package com.gg.ssp.net.x.d.d;

import android.text.TextUtils;
import com.RNFetchBlob.RNFetchBlobConst;
import com.gg.ssp.net.x.n.db.annotation.Column;
import com.gg.ssp.net.x.n.db.annotation.Table;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import java.net.HttpCookie;
import java.net.URI;

@Table(name = "cookie", onCreated = "CREATE UNIQUE INDEX index_cookie_unique ON cookie(\"name\",\"domain\",\"path\")")
/* compiled from: CookieEntity */
final class a {
    private static final long a = (System.currentTimeMillis() + 3110400000000L);
    @Column(name = "uri")
    private String b;
    @Column(name = "name")
    private String c;
    @Column(name = CommonProperties.VALUE)
    private String d;
    @Column(name = "comment")
    private String e;
    @Column(name = "commentURL")
    private String f;
    @Column(name = "discard")
    private boolean g;
    @Column(name = "domain")
    private String h;
    @Column(name = "expiry")
    private long i = a;
    @Column(name = RNFetchBlobConst.RNFB_RESPONSE_PATH)
    private String j;
    @Column(name = "portList")
    private String k;
    @Column(name = "secure")
    private boolean l;
    @Column(name = "version")
    private int m = 1;

    public a() {
    }

    public a(URI uri, HttpCookie httpCookie) {
        String str;
        if (uri == null) {
            str = null;
        } else {
            str = uri.toString();
        }
        this.b = str;
        this.c = httpCookie.getName();
        this.d = httpCookie.getValue();
        this.e = httpCookie.getComment();
        this.f = httpCookie.getCommentURL();
        this.g = httpCookie.getDiscard();
        this.h = httpCookie.getDomain();
        long maxAge = httpCookie.getMaxAge();
        if (maxAge > 0) {
            this.i = (maxAge * 1000) + System.currentTimeMillis();
            if (this.i < 0) {
                this.i = a;
            }
        } else {
            this.i = -1;
        }
        this.j = httpCookie.getPath();
        if (!TextUtils.isEmpty(this.j) && this.j.length() > 1 && this.j.endsWith("/")) {
            String str2 = this.j;
            this.j = str2.substring(0, str2.length() - 1);
        }
        this.k = httpCookie.getPortlist();
        this.l = httpCookie.getSecure();
        this.m = httpCookie.getVersion();
    }

    public HttpCookie a() {
        HttpCookie httpCookie = new HttpCookie(this.c, this.d);
        httpCookie.setComment(this.e);
        httpCookie.setCommentURL(this.f);
        httpCookie.setDiscard(this.g);
        httpCookie.setDomain(this.h);
        long j2 = this.i;
        if (j2 == -1) {
            httpCookie.setMaxAge(-1);
        } else {
            httpCookie.setMaxAge((j2 - System.currentTimeMillis()) / 1000);
        }
        httpCookie.setPath(this.j);
        httpCookie.setPortlist(this.k);
        httpCookie.setSecure(this.l);
        httpCookie.setVersion(this.m);
        return httpCookie;
    }

    public boolean b() {
        long j2 = this.i;
        return j2 != -1 && j2 < System.currentTimeMillis();
    }
}
