package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: com.google.android.exoplayer2.upstream.p */
/* loaded from: classes4.dex */
public final class C6794p extends HttpDataSource.AbstractC6736a {

    /* renamed from: a */
    private final String f22431a;

    /* renamed from: b */
    private final AbstractC6805x<? super AbstractC6782h> f22432b;

    /* renamed from: c */
    private final int f22433c;

    /* renamed from: d */
    private final int f22434d;

    /* renamed from: e */
    private final boolean f22435e;

    public C6794p(String str) {
        this(str, null);
    }

    public C6794p(String str, AbstractC6805x<? super AbstractC6782h> xVar) {
        this(str, xVar, 8000, 8000, false);
    }

    public C6794p(String str, AbstractC6805x<? super AbstractC6782h> xVar, int i, int i2, boolean z) {
        this.f22431a = str;
        this.f22432b = xVar;
        this.f22433c = i;
        this.f22434d = i2;
        this.f22435e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C6793o mo47861b(HttpDataSource.C6738c cVar) {
        return new C6793o(this.f22431a, null, this.f22432b, this.f22433c, this.f22434d, this.f22435e, cVar);
    }
}
