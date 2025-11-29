package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3845ba;
import com.p117c.p118a.p119a.C3903i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.authoring.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7234a implements AbstractC7259h {

    /* renamed from: j_ */
    String f23868j_;

    /* renamed from: k_ */
    List<C7250c> f23869k_ = new ArrayList();

    /* renamed from: l_ */
    Map<AbstractC7412b, long[]> f23870l_ = new HashMap();

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: d */
    public C3845ba mo45734d() {
        return null;
    }

    public AbstractC7234a(String str) {
        this.f23868j_ = str;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: e */
    public long mo45741e() {
        long j = 0;
        for (long j2 : mo45731m()) {
            j += j2;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: f */
    public String mo45740f() {
        return this.f23868j_;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: g */
    public List<C7250c> mo45739g() {
        return this.f23869k_;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: h */
    public Map<AbstractC7412b, long[]> mo45738h() {
        return this.f23870l_;
    }
}
