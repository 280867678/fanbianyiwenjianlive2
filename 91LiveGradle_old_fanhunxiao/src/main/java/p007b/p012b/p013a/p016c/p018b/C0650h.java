package p007b.p012b.p013a.p016c.p018b;

import java.io.IOException;
import java.nio.ByteOrder;
import java.util.Locale;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0592F;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.b.h */
public class C0650h implements C0592F.AbstractC0594b<byte[]> {

    /* renamed from: a */
    public int f223a;

    /* renamed from: b */
    public boolean f224b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0710p f225c;

    /* renamed from: d */
    public final /* synthetic */ C0592F f226d;

    /* renamed from: e */
    public final /* synthetic */ C0651i f227e;

    public C0650h(C0651i iVar, AbstractC0710p pVar, C0592F f) {
        this.f227e = iVar;
        this.f225c = pVar;
        this.f226d = f;
    }

    /* renamed from: a */
    public final void mo11345a() {
        if (this.f224b) {
            this.f226d.mo11250a(2, new C0649g(this));
            return;
        }
        C0651i iVar = this.f227e;
        iVar.f228k = false;
        iVar.mo11474a(this.f225c);
    }

    /* renamed from: a */
    public void mo11245a(byte[] bArr) {
        short a = C0651i.m193a(bArr, 0, ByteOrder.LITTLE_ENDIAN);
        boolean z = true;
        if (a != -29921) {
            this.f227e.mo11341b(new IOException(String.format(Locale.ENGLISH, "unknown format (magic number %x)", Short.valueOf(a))));
            this.f225c.mo11373a(new AbstractC0606c.C0607a());
            return;
        }
        this.f223a = bArr[3];
        if ((this.f223a & 2) == 0) {
            z = false;
        }
        this.f224b = z;
        if (this.f224b) {
            this.f227e.f229l.update(bArr, 0, bArr.length);
        }
        if ((this.f223a & 4) != 0) {
            this.f226d.mo11250a(2, new C0647e(this));
        } else {
            mo11347b();
        }
    }

    /* renamed from: b */
    public final void mo11347b() {
        C0592F f = new C0592F(this.f225c);
        C0648f fVar = new C0648f(this);
        int i = this.f223a;
        if ((i & 8) != 0) {
            f.mo11249a((byte) 0, fVar);
        } else if ((i & 16) != 0) {
            f.mo11249a((byte) 0, fVar);
        } else {
            mo11345a();
        }
    }
}
