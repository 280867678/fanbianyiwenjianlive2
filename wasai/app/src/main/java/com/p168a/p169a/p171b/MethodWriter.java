package com.p168a.p169a.p171b;

import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;

/* renamed from: com.a.a.b.g */
/* loaded from: classes.dex */
public class MethodWriter implements MethodVisitor {

    /* renamed from: a */
    MethodWriter f7429a;

    /* renamed from: b */
    final ClassWriter f7430b;

    /* renamed from: c */
    int f7431c;

    /* renamed from: d */
    int[] f7432d;

    /* renamed from: e */
    private int f7433e;

    /* renamed from: f */
    private final int f7434f;

    /* renamed from: g */
    private final int f7435g;

    /* renamed from: h */
    private ByteVector f7436h = new ByteVector();

    /* renamed from: i */
    private int f7437i;

    /* renamed from: j */
    private int f7438j;

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17367a() {
    }

    public MethodWriter(ClassWriter bVar, int i, String str, String str2, String str3, String[] strArr) {
        if (bVar.f7405l == null) {
            bVar.f7405l = this;
        } else {
            bVar.f7406m.f7429a = this;
        }
        bVar.f7406m = this;
        this.f7430b = bVar;
        this.f7433e = i;
        this.f7434f = bVar.m17383a(str);
        this.f7435g = bVar.m17383a(str2);
        if (strArr != null && strArr.length > 0) {
            this.f7431c = strArr.length;
            this.f7432d = new int[this.f7431c];
            for (int i2 = 0; i2 < this.f7431c; i2++) {
                this.f7432d[i2] = bVar.m17378b(strArr[i2]).f7416a;
            }
        }
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17366a(int i) {
        this.f7436h.m17395a(i);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17365a(int i, int i2) {
        this.f7436h.m17394a(i, i2);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: b */
    public void mo17357b(int i, int i2) {
        if (i2 < 4 && i != 169) {
            this.f7436h.m17395a(i < 54 ? ((i - 21) << 2) + 26 + i2 : ((i - 54) << 2) + 59 + i2);
        } else if (i2 >= 256) {
            this.f7436h.m17395a(196).m17390b(i, i2);
        } else {
            this.f7436h.m17394a(i, i2);
        }
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17363a(int i, String str) {
        this.f7436h.m17390b(i, this.f7430b.m17378b(str).f7416a);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17362a(int i, String str, String str2, String str3) {
        this.f7436h.m17390b(i, this.f7430b.m17381a(str, str2, str3).f7416a);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: b */
    public void mo17356b(int i, String str, String str2, String str3) {
        boolean z = i == 185;
        Item a = this.f7430b.m17380a(str, str2, str3, z);
        int i2 = a.f7418c;
        if (z) {
            if (i2 == 0) {
                i2 = Type.m17349b(str3);
                a.f7418c = i2;
            }
            this.f7436h.m17390b(185, a.f7416a).m17394a(i2 >> 2, 0);
            return;
        }
        this.f7436h.m17390b(i, a.f7416a);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17364a(int i, Label eVar) {
        if ((eVar.f7425a & 2) == 0 || eVar.f7426b - this.f7436h.f7393b >= -32768) {
            this.f7436h.m17395a(i);
            ByteVector aVar = this.f7436h;
            eVar.m17368a(this, aVar, aVar.f7393b - 1);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17360a(Label eVar) {
        eVar.m17369a(this, this.f7436h.f7393b, this.f7436h.f7392a);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: a */
    public void mo17359a(Object obj) {
        Item a = this.f7430b.m17384a(obj);
        int i = a.f7416a;
        if (a.f7417b == 5 || a.f7417b == 6) {
            this.f7436h.m17390b(20, i);
        } else if (i >= 256) {
            this.f7436h.m17390b(19, i);
        } else {
            this.f7436h.m17394a(18, i);
        }
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: c */
    public void mo17355c(int i, int i2) {
        this.f7436h.m17395a(MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL).m17394a(i, i2);
    }

    @Override // com.p168a.p169a.p171b.MethodVisitor
    /* renamed from: d */
    public void mo17354d(int i, int i2) {
        this.f7437i = i;
        this.f7438j = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m17358b() {
        int i;
        if (this.f7436h.f7393b > 0) {
            this.f7430b.m17383a("Code");
            i = this.f7436h.f7393b + 18 + 0 + 8;
        } else {
            i = 8;
        }
        if (this.f7431c <= 0) {
            return i;
        }
        this.f7430b.m17383a("Exceptions");
        return i + (this.f7431c * 2) + 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17361a(ByteVector aVar) {
        aVar.m17391b(this.f7433e & (-393217)).m17391b(this.f7434f).m17391b(this.f7435g);
        int i = this.f7436h.f7393b > 0 ? 1 : 0;
        if (this.f7431c > 0) {
            i++;
        }
        aVar.m17391b(i);
        if (this.f7436h.f7393b > 0) {
            aVar.m17391b(this.f7430b.m17383a("Code")).m17389c(this.f7436h.f7393b + 12 + 0);
            aVar.m17391b(this.f7437i).m17391b(this.f7438j);
            aVar.m17389c(this.f7436h.f7393b).m17392a(this.f7436h.f7392a, 0, this.f7436h.f7393b);
            aVar.m17391b(0);
            aVar.m17391b(0);
        }
        if (this.f7431c > 0) {
            aVar.m17391b(this.f7430b.m17383a("Exceptions")).m17389c((this.f7431c * 2) + 2);
            aVar.m17391b(this.f7431c);
            for (int i2 = 0; i2 < this.f7431c; i2++) {
                aVar.m17391b(this.f7432d[i2]);
            }
        }
    }
}
