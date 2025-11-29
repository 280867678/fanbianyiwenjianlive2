package com.google.zxing;

import com.google.zxing.common.C7057a;
import com.google.zxing.common.C7061b;

/* renamed from: com.google.zxing.a */
/* loaded from: classes4.dex */
public abstract class AbstractC7000a {

    /* renamed from: a */
    private final AbstractC7100e f23007a;

    /* renamed from: a */
    public abstract AbstractC7000a mo46742a(AbstractC7100e eVar);

    /* renamed from: a */
    public abstract C7057a mo46750a(int i, C7057a aVar) throws NotFoundException;

    /* renamed from: b */
    public abstract C7061b mo46738b() throws NotFoundException;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7000a(AbstractC7100e eVar) {
        this.f23007a = eVar;
    }

    /* renamed from: a */
    public final AbstractC7100e m47100a() {
        return this.f23007a;
    }

    /* renamed from: c */
    public final int m47099c() {
        return this.f23007a.m46565g();
    }

    /* renamed from: d */
    public final int m47098d() {
        return this.f23007a.m46564h();
    }
}
