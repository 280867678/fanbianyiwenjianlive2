package com.pedaily.p308yc.ycdialoglib.p309a;

import android.content.Context;
import java.util.List;

/* renamed from: com.pedaily.yc.ycdialoglib.a.a */
/* loaded from: classes4.dex */
public class C11241a {

    /* renamed from: a */
    public static final int f38433a = 0;

    /* renamed from: b */
    public static final int f38434b = 1;

    /* renamed from: c */
    private DialogC11242b f38435c;

    public C11241a(Context context) {
        this.f38435c = new DialogC11242b(context);
    }

    /* renamed from: a */
    public C11241a m34198a(String str) {
        this.f38435c.m34189a(str);
        return this;
    }

    /* renamed from: a */
    public C11241a m34201a(int i) {
        this.f38435c.m34191a(i);
        return this;
    }

    /* renamed from: a */
    public C11241a m34196a(boolean z, String str) {
        this.f38435c.m34187a(z, str);
        return this;
    }

    /* renamed from: b */
    public C11241a m34195b(int i) {
        this.f38435c.m34184d(i);
        return this;
    }

    /* renamed from: a */
    public C11241a m34200a(int i, AbstractC11251e eVar) {
        this.f38435c.m34190a(i, eVar);
        return this;
    }

    /* renamed from: c */
    public C11241a m34194c(int i) {
        this.f38435c.m34186b(i);
        return this;
    }

    /* renamed from: d */
    public C11241a m34193d(int i) {
        this.f38435c.m34185c(i);
        return this;
    }

    /* renamed from: a */
    public C11241a m34197a(List<C11244c> list, AbstractC11251e eVar) {
        this.f38435c.m34188a(list, eVar);
        return this;
    }

    /* renamed from: a */
    public C11241a m34199a(AbstractC11251e eVar) {
        this.f38435c.setItemClick(eVar);
        return this;
    }

    /* renamed from: a */
    public void m34202a() {
        this.f38435c.show();
    }
}
