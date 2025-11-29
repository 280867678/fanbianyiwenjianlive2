package com.seven.movie.commonservice.net.domain;

import java.util.List;

public class Domain {
    private List<String> API_URL;
    private List<String> BLOG_URL;
    private List<String> DOMAIN_URL;
    private List<String> HTML_URL;

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<java.lang.String> getUrlWithKey(java.lang.String r6) {
        /*
        r5 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r6.hashCode();
        r2 = 3;
        r3 = 2;
        r4 = 1;
        switch(r1) {
            case -757514412: goto L_0x002e;
            case -81139318: goto L_0x0024;
            case 122355506: goto L_0x001a;
            case 446737083: goto L_0x0010;
            default: goto L_0x000f;
        };
    L_0x000f:
        goto L_0x0038;
    L_0x0010:
        r1 = "HTML_URL";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0038;
    L_0x0018:
        r6 = 1;
        goto L_0x0039;
    L_0x001a:
        r1 = "BLOG_URL";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0038;
    L_0x0022:
        r6 = 2;
        goto L_0x0039;
    L_0x0024:
        r1 = "API_URL";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0038;
    L_0x002c:
        r6 = 3;
        goto L_0x0039;
    L_0x002e:
        r1 = "DOMAIN_URL";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0038;
    L_0x0036:
        r6 = 0;
        goto L_0x0039;
    L_0x0038:
        r6 = -1;
    L_0x0039:
        if (r6 == 0) goto L_0x0051;
    L_0x003b:
        if (r6 == r4) goto L_0x004c;
    L_0x003d:
        if (r6 == r3) goto L_0x0047;
    L_0x003f:
        if (r6 == r2) goto L_0x0042;
    L_0x0041:
        goto L_0x0055;
    L_0x0042:
        r0 = r5.getAPI_URL();
        goto L_0x0055;
    L_0x0047:
        r0 = r5.getBLOG_URL();
        goto L_0x0055;
    L_0x004c:
        r0 = r5.getHTML_URL();
        goto L_0x0055;
    L_0x0051:
        r0 = r5.getDOMAIN_URL();
    L_0x0055:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.net.domain.Domain.getUrlWithKey(java.lang.String):java.util.List<java.lang.String>");
    }

    public List<String> getDOMAIN_URL() {
        return this.DOMAIN_URL;
    }

    public void setDOMAIN_URL(List<String> list) {
        this.DOMAIN_URL = list;
    }

    public List<String> getHTML_URL() {
        return this.HTML_URL;
    }

    public void setHTML_URL(List<String> list) {
        this.HTML_URL = list;
    }

    public List<String> getBLOG_URL() {
        return this.BLOG_URL;
    }

    public void setBLOG_URL(List<String> list) {
        this.BLOG_URL = list;
    }

    public List<String> getAPI_URL() {
        return this.API_URL;
    }

    public void setAPI_URL(List<String> list) {
        this.API_URL = list;
    }
}
