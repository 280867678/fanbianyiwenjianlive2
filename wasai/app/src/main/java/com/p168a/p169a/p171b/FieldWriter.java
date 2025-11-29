package com.p168a.p169a.p171b;

/* renamed from: com.a.a.b.c */
/* loaded from: classes.dex */
public final class FieldWriter {

    /* renamed from: a */
    FieldWriter f7412a;

    /* renamed from: b */
    private final int f7413b;

    /* renamed from: c */
    private final int f7414c;

    /* renamed from: d */
    private final int f7415d;

    /* renamed from: a */
    public void m17376a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m17374b() {
        return 8;
    }

    public FieldWriter(ClassWriter bVar, int i, String str, String str2) {
        if (bVar.f7403j == null) {
            bVar.f7403j = this;
        } else {
            bVar.f7404k.f7412a = this;
        }
        bVar.f7404k = this;
        this.f7413b = i;
        this.f7414c = bVar.m17383a(str);
        this.f7415d = bVar.m17383a(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17375a(ByteVector aVar) {
        aVar.m17391b(this.f7413b & (-393217)).m17391b(this.f7414c).m17391b(this.f7415d);
        aVar.m17391b(0);
    }
}
