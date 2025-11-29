package com.hex.wanshiwu.download.httpdownload;

import com.hex.wanshiwu.download.http.HttpService;

/* loaded from: classes2.dex */
public class DownInfo {

    /* renamed from: a */
    public String f28575a;

    /* renamed from: b */
    public String f28576b;

    /* renamed from: c */
    public String f28577c;

    /* renamed from: d */
    public long f28578d;

    /* renamed from: e */
    public long f28579e;

    /* renamed from: f */
    public HttpService f28580f;

    /* renamed from: g */
    public String f28581g;

    /* renamed from: h */
    public int f28582h = 6;

    /* renamed from: i */
    public DownState f28583i;

    /* renamed from: j */
    public String f28584j;

    /* renamed from: k */
    public String f28585k;

    public DownInfo(String str) {
        m14927f(str);
        m14935b(m14938a(str));
    }

    /* renamed from: a */
    public void m14939a(DownState downState) {
        this.f28583i = downState;
    }

    /* renamed from: b */
    public int m14937b() {
        return this.f28582h;
    }

    /* renamed from: c */
    public void m14933c(String str) {
        this.f28584j = str;
    }

    /* renamed from: d */
    public String m14932d() {
        return this.f28584j;
    }

    /* renamed from: e */
    public void m14929e(String str) {
        this.f28581g = str;
    }

    /* renamed from: f */
    public void m14927f(String str) {
        this.f28576b = str;
        m14935b(m14938a(str));
    }

    /* renamed from: g */
    public void m14925g(String str) {
        this.f28585k = str;
    }

    /* renamed from: h */
    public DownState m14924h() {
        return this.f28583i;
    }

    /* renamed from: i */
    public String m14923i() {
        return this.f28581g;
    }

    /* renamed from: j */
    public String m14922j() {
        return this.f28576b;
    }

    /* renamed from: k */
    public String m14921k() {
        return this.f28585k;
    }

    public String toString() {
        return "DownInfo{savePath='" + this.f28575a + "', url='" + this.f28576b + "', baseUrl='" + this.f28577c + "', countLength=" + this.f28578d + ", readLength=" + this.f28579e + ", service=" + this.f28580f + ", title='" + this.f28581g + "', DEFAULT_TIMEOUT=" + this.f28582h + ", state=" + this.f28583i + ", pakg='" + this.f28584j + "'}";
    }

    /* renamed from: a */
    public void m14940a(HttpService httpService) {
        this.f28580f = httpService;
    }

    /* renamed from: b */
    public void m14935b(String str) {
        this.f28577c = str;
    }

    /* renamed from: c */
    public long m14934c() {
        return this.f28578d;
    }

    /* renamed from: d */
    public void m14931d(String str) {
        this.f28575a = str;
    }

    /* renamed from: e */
    public long m14930e() {
        return this.f28579e;
    }

    /* renamed from: g */
    public HttpService m14926g() {
        return this.f28580f;
    }

    /* renamed from: a */
    public String m14942a() {
        return this.f28577c;
    }

    /* renamed from: b */
    public void m14936b(long j) {
        this.f28579e = j;
    }

    /* renamed from: f */
    public String m14928f() {
        return this.f28575a;
    }

    /* renamed from: a */
    public void m14941a(long j) {
        this.f28578d = j;
    }

    public DownInfo() {
    }

    /* renamed from: a */
    public final String m14938a(String str) {
        String str2;
        int indexOf = str.indexOf("://");
        if (indexOf != -1) {
            int i = indexOf + 3;
            str2 = str.substring(0, i);
            str = str.substring(i);
        } else {
            str2 = "";
        }
        int indexOf2 = str.indexOf("/");
        if (indexOf2 != -1) {
            str = str.substring(0, indexOf2 + 1);
        }
        return str2 + str;
    }
}
