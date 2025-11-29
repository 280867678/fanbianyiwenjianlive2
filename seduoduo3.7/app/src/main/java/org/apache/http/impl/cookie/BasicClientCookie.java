package org.apache.http.impl.cookie;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.SetCookie;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicClientCookie implements SetCookie, ClientCookie, Cloneable, Serializable {

    /* renamed from: a */
    public final String f43819a;

    /* renamed from: b */
    public Map<String, String> f43820b = new HashMap();

    /* renamed from: c */
    public String f43821c;

    /* renamed from: d */
    public String f43822d;

    /* renamed from: e */
    public String f43823e;

    /* renamed from: f */
    public Date f43824f;

    /* renamed from: g */
    public String f43825g;

    /* renamed from: h */
    public boolean f43826h;

    /* renamed from: i */
    public int f43827i;

    /* renamed from: j */
    public Date f43828j;

    public BasicClientCookie(String str, String str2) {
        Args.m475a(str, "Name");
        this.f43819a = str;
        this.f43821c = str2;
    }

    @Override // org.apache.http.cookie.Cookie
    /* renamed from: A */
    public boolean mo898A() {
        return this.f43826h;
    }

    @Override // org.apache.http.cookie.Cookie
    /* renamed from: F */
    public String mo897F() {
        return this.f43825g;
    }

    @Override // org.apache.http.cookie.SetCookie
    /* renamed from: a */
    public void mo895a(String str) {
        if (str != null) {
            this.f43823e = str.toLowerCase(Locale.ROOT);
        } else {
            this.f43823e = null;
        }
    }

    @Override // org.apache.http.cookie.SetCookie
    /* renamed from: b */
    public void mo891b(Date date) {
        this.f43824f = date;
    }

    @Override // org.apache.http.cookie.SetCookie
    /* renamed from: c */
    public void mo890c(String str) {
        this.f43822d = str;
    }

    @Override // org.apache.http.cookie.Cookie
    /* renamed from: c */
    public int[] mo881c() {
        return null;
    }

    public Object clone() throws CloneNotSupportedException {
        BasicClientCookie basicClientCookie = (BasicClientCookie) super.clone();
        basicClientCookie.f43820b = new HashMap(this.f43820b);
        return basicClientCookie;
    }

    @Override // org.apache.http.cookie.Cookie
    /* renamed from: d */
    public String mo888d() {
        return this.f43823e;
    }

    @Override // org.apache.http.cookie.Cookie
    /* renamed from: e */
    public Date mo887e() {
        return this.f43824f;
    }

    /* renamed from: f */
    public Date m885f() {
        return this.f43828j;
    }

    @Override // org.apache.http.cookie.ClientCookie
    public String getAttribute(String str) {
        return this.f43820b.get(str);
    }

    @Override // org.apache.http.cookie.Cookie
    public String getName() {
        return this.f43819a;
    }

    @Override // org.apache.http.cookie.Cookie
    public String getValue() {
        return this.f43821c;
    }

    @Override // org.apache.http.cookie.Cookie
    public int getVersion() {
        return this.f43827i;
    }

    public String toString() {
        return "[version: " + Integer.toString(this.f43827i) + "][name: " + this.f43819a + "][value: " + this.f43821c + "][domain: " + this.f43823e + "][path: " + this.f43825g + "][expiry: " + this.f43824f + "]";
    }

    @Override // org.apache.http.cookie.SetCookie
    /* renamed from: b */
    public void mo892b(String str) {
        this.f43825g = str;
    }

    /* renamed from: c */
    public void m889c(Date date) {
        this.f43828j = date;
    }

    @Override // org.apache.http.cookie.ClientCookie
    /* renamed from: e */
    public boolean mo886e(String str) {
        return this.f43820b.containsKey(str);
    }

    @Override // org.apache.http.cookie.SetCookie
    /* renamed from: a */
    public void mo893a(boolean z) {
        this.f43826h = z;
    }

    @Override // org.apache.http.cookie.SetCookie
    /* renamed from: a */
    public void mo896a(int i) {
        this.f43827i = i;
    }

    @Override // org.apache.http.cookie.Cookie
    /* renamed from: a */
    public boolean mo884a(Date date) {
        Args.m475a(date, "Date");
        Date date2 = this.f43824f;
        return date2 != null && date2.getTime() <= date.getTime();
    }

    /* renamed from: a */
    public void m894a(String str, String str2) {
        this.f43820b.put(str, str2);
    }
}
