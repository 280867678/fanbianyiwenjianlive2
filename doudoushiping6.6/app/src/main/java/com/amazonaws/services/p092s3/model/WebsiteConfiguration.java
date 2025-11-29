package com.amazonaws.services.p092s3.model;

import java.util.LinkedList;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.WebsiteConfiguration */
/* loaded from: classes2.dex */
public class WebsiteConfiguration {

    /* renamed from: a */
    private String f8868a;

    /* renamed from: b */
    private String f8869b;

    /* renamed from: c */
    private String f8870c;

    /* renamed from: d */
    private List<RoutingRule> f8871d = new LinkedList();

    /* renamed from: a */
    public void m62377a(String str) {
        this.f8868a = str;
    }

    /* renamed from: a */
    public String m62378a() {
        return this.f8868a;
    }

    /* renamed from: b */
    public WebsiteConfiguration m62374b(String str) {
        this.f8868a = str;
        return this;
    }

    /* renamed from: c */
    public void m62371c(String str) {
        this.f8869b = str;
    }

    /* renamed from: b */
    public String m62375b() {
        return this.f8869b;
    }

    /* renamed from: d */
    public WebsiteConfiguration m62369d(String str) {
        this.f8869b = str;
        return this;
    }

    /* renamed from: e */
    public void m62368e(String str) {
        this.f8870c = str;
    }

    /* renamed from: c */
    public String m62372c() {
        return this.f8870c;
    }

    /* renamed from: f */
    public WebsiteConfiguration m62367f(String str) {
        this.f8870c = str;
        return this;
    }

    /* renamed from: a */
    public void m62376a(List<RoutingRule> list) {
        this.f8871d = list;
    }

    /* renamed from: d */
    public List<RoutingRule> m62370d() {
        return this.f8871d;
    }

    /* renamed from: b */
    public WebsiteConfiguration m62373b(List<RoutingRule> list) {
        this.f8871d = list;
        return this;
    }
}
