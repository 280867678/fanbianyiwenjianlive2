package com.android.p331dx.dex.code;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.type.Type;
import java.util.HashSet;

/* renamed from: com.android.dx.dex.code.DalvCode */
/* loaded from: classes.dex */
public final class DalvCode {

    /* renamed from: a */
    public final int f9630a;

    /* renamed from: b */
    public OutputFinisher f9631b;

    /* renamed from: c */
    public CatchBuilder f9632c;

    /* renamed from: d */
    public CatchTable f9633d;

    /* renamed from: e */
    public PositionList f9634e;

    /* renamed from: f */
    public LocalList f9635f;

    /* renamed from: g */
    public DalvInsnList f9636g;

    /* renamed from: com.android.dx.dex.code.DalvCode$AssignIndicesCallback */
    /* loaded from: classes.dex */
    public interface AssignIndicesCallback {
        /* renamed from: a */
        int mo34278a(Constant constant);
    }

    public DalvCode(int i, OutputFinisher outputFinisher, CatchBuilder catchBuilder) {
        if (outputFinisher == null) {
            throw new NullPointerException("unprocessedInsns == null");
        } else if (catchBuilder != null) {
            this.f9630a = i;
            this.f9631b = outputFinisher;
            this.f9632c = catchBuilder;
            this.f9633d = null;
            this.f9634e = null;
            this.f9635f = null;
            this.f9636g = null;
        } else {
            throw new NullPointerException("unprocessedCatches == null");
        }
    }

    /* renamed from: a */
    public final void m34550a() {
        if (this.f9636g == null) {
            this.f9636g = this.f9631b.m34421c();
            this.f9634e = PositionList.m34407a(this.f9636g, this.f9630a);
            this.f9635f = LocalList.m34478a(this.f9636g);
            this.f9633d = this.f9632c.build();
            this.f9631b = null;
            this.f9632c = null;
        }
    }

    /* renamed from: b */
    public HashSet<Type> m34548b() {
        return this.f9632c.mo34383a();
    }

    /* renamed from: c */
    public CatchTable m34547c() {
        m34550a();
        return this.f9633d;
    }

    /* renamed from: d */
    public HashSet<Constant> m34546d() {
        return this.f9631b.m34413e();
    }

    /* renamed from: e */
    public DalvInsnList m34545e() {
        m34550a();
        return this.f9636g;
    }

    /* renamed from: f */
    public LocalList m34544f() {
        m34550a();
        return this.f9635f;
    }

    /* renamed from: g */
    public PositionList m34543g() {
        m34550a();
        return this.f9634e;
    }

    /* renamed from: h */
    public boolean m34542h() {
        return this.f9632c.mo34378b();
    }

    /* renamed from: i */
    public boolean m34541i() {
        return this.f9631b.m34411f();
    }

    /* renamed from: j */
    public boolean m34540j() {
        return this.f9630a != 1 && this.f9631b.m34410g();
    }

    /* renamed from: a */
    public void m34549a(AssignIndicesCallback assignIndicesCallback) {
        this.f9631b.m34433a(assignIndicesCallback);
    }
}
