package com.amazonaws.auth.policy;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class Condition {

    /* renamed from: a */
    protected String f6095a;

    /* renamed from: b */
    protected String f6096b;

    /* renamed from: c */
    protected List<String> f6097c;

    /* renamed from: a */
    public String m66138a() {
        return this.f6095a;
    }

    /* renamed from: a */
    public void m66137a(String str) {
        this.f6095a = str;
    }

    /* renamed from: b */
    public String m66134b() {
        return this.f6096b;
    }

    /* renamed from: b */
    public void m66133b(String str) {
        this.f6096b = str;
    }

    /* renamed from: c */
    public List<String> m66131c() {
        return this.f6097c;
    }

    /* renamed from: a */
    public void m66136a(List<String> list) {
        this.f6097c = list;
    }

    /* renamed from: c */
    public Condition m66130c(String str) {
        m66137a(str);
        return this;
    }

    /* renamed from: d */
    public Condition m66129d(String str) {
        m66133b(str);
        return this;
    }

    /* renamed from: a */
    public Condition m66135a(String... strArr) {
        m66136a(Arrays.asList(strArr));
        return this;
    }

    /* renamed from: b */
    public Condition m66132b(List<String> list) {
        m66136a(list);
        return this;
    }
}
