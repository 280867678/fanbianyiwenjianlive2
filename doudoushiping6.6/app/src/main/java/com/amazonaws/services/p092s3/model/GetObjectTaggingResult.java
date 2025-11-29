package com.amazonaws.services.p092s3.model;

import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.GetObjectTaggingResult */
/* loaded from: classes2.dex */
public class GetObjectTaggingResult {

    /* renamed from: a */
    private String f8631a;

    /* renamed from: b */
    private List<Tag> f8632b;

    public GetObjectTaggingResult(List<Tag> list) {
        this.f8632b = list;
    }

    /* renamed from: a */
    public String m62896a() {
        return this.f8631a;
    }

    /* renamed from: a */
    public void m62895a(String str) {
        this.f8631a = str;
    }

    /* renamed from: b */
    public GetObjectTaggingResult m62892b(String str) {
        m62895a(str);
        return this;
    }

    /* renamed from: b */
    public List<Tag> m62893b() {
        return this.f8632b;
    }

    /* renamed from: a */
    public void m62894a(List<Tag> list) {
        this.f8632b = list;
    }

    /* renamed from: b */
    public GetObjectTaggingResult m62891b(List<Tag> list) {
        m62894a(list);
        return this;
    }
}
