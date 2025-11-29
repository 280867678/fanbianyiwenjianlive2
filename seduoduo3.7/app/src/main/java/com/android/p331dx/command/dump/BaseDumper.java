package com.android.p331dx.command.dump;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.p332cf.code.ConcreteMethod;
import com.android.p331dx.p332cf.iface.Member;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.IndentingWriter;
import com.android.p331dx.util.TwoColumnOutput;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringWriter;

/* renamed from: com.android.dx.command.dump.BaseDumper */
/* loaded from: classes.dex */
public abstract class BaseDumper implements ParseObserver {

    /* renamed from: a */
    public final byte[] f9568a;

    /* renamed from: b */
    public final boolean f9569b;

    /* renamed from: c */
    public final PrintStream f9570c;

    /* renamed from: d */
    public final int f9571d;

    /* renamed from: e */
    public final int f9572e;

    /* renamed from: f */
    public int f9573f;

    /* renamed from: g */
    public String f9574g;

    /* renamed from: h */
    public int f9575h;

    /* renamed from: i */
    public Args f9576i;

    /* renamed from: j */
    public final DexOptions f9577j;

    /* renamed from: a */
    public static int m34612a(ConcreteMethod concreteMethod, boolean z) {
        return concreteMethod.mo34641e().m33743d().m33731r();
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34602a(ByteArray byteArray, int i, String str, String str2) {
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34600a(ByteArray byteArray, int i, String str, String str2, Member member) {
    }

    /* renamed from: b */
    public final int m34609b() {
        if (!this.f9569b) {
            return 0;
        }
        int i = this.f9572e;
        return (i * 2) + 5 + (i / 2);
    }

    /* renamed from: c */
    public final int m34608c() {
        return (this.f9571d - (this.f9569b ? m34609b() + 1 : 0)) - (this.f9573f * 2);
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34604a(int i) {
        this.f9573f += i;
        this.f9574g = this.f9569b ? "|" : "";
        for (int i2 = 0; i2 < this.f9573f; i2++) {
            this.f9574g += "  ";
        }
    }

    @Override // com.android.p331dx.p332cf.iface.ParseObserver
    /* renamed from: a */
    public void mo34603a(ByteArray byteArray, int i, int i2, String str) {
        m34611a(m34610a(m34614a() ? m34613a(byteArray.m33343i(i), i2) : "", str));
        this.f9575h += i2;
    }

    /* renamed from: a */
    public final void m34611a(String str) {
        this.f9570c.print(str);
    }

    /* renamed from: a */
    public final boolean m34614a() {
        return this.f9569b;
    }

    /* renamed from: a */
    public final String m34613a(int i, int i2) {
        return Hex.m33313a(this.f9568a, i, i2, i, this.f9572e, 4);
    }

    /* renamed from: a */
    public final String m34610a(String str, String str2) {
        int b = m34609b();
        int c = m34608c();
        try {
            if (b != 0) {
                return TwoColumnOutput.m33261a(str, b, this.f9574g, str2, c);
            }
            int length = str2.length();
            StringWriter stringWriter = new StringWriter(length * 2);
            IndentingWriter indentingWriter = new IndentingWriter(stringWriter, c, this.f9574g);
            indentingWriter.write(str2);
            if (length == 0 || str2.charAt(length - 1) != '\n') {
                indentingWriter.write(10);
            }
            indentingWriter.flush();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
