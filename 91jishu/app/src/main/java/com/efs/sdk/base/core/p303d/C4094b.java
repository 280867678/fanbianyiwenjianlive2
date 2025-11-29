package com.efs.sdk.base.core.p303d;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.d.b */
/* loaded from: classes.dex */
public final class C4094b {

    /* renamed from: a */
    public C4093a f15256a;

    /* renamed from: b */
    public C4095c f15257b = new C4095c();

    /* renamed from: c */
    public byte[] f15258c;

    /* renamed from: d */
    public File f15259d;

    public C4094b(String str, byte b) {
        this.f15256a = new C4093a(str, b);
    }

    /* renamed from: a */
    public static C4094b m12606a(ILogProtocol iLogProtocol) {
        C4094b c4094b;
        C4094b c4094b2 = null;
        try {
            c4094b = new C4094b(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
        } catch (Exception e) {
            e = e;
        }
        try {
            int bodyType = iLogProtocol.getBodyType();
            if (bodyType == 0) {
                c4094b.m12602b(0);
                c4094b.m12604a(iLogProtocol.generate());
            } else if (bodyType != 1) {
                Log.m12563w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
            } else {
                c4094b.m12602b(1);
                c4094b.f15259d = new File(iLogProtocol.getFilePath());
            }
            return c4094b;
        } catch (Exception e2) {
            e = e2;
            c4094b2 = c4094b;
            Log.m12574e("efs.base", "log send error", e);
            return c4094b2;
        }
    }

    /* renamed from: d */
    private void m12600d() {
        byte[] bArr;
        C4093a c4093a = this.f15256a;
        int i = c4093a.f15251c;
        if (i == 0 && (bArr = this.f15258c) != null) {
            c4093a.f15254f = bArr.length;
        } else if (i != 1 || !this.f15259d.exists()) {
        } else {
            this.f15256a.f15254f = this.f15259d.length();
        }
    }

    /* renamed from: a */
    public final long m12608a() {
        m12600d();
        return this.f15256a.f15254f;
    }

    /* renamed from: a */
    public final void m12607a(int i) {
        this.f15256a.f15253e = i;
        m12600d();
    }

    /* renamed from: a */
    public final void m12605a(String str) {
        this.f15256a.f15252d = str;
    }

    /* renamed from: a */
    public final void m12604a(byte[] bArr) {
        this.f15258c = bArr;
        m12600d();
    }

    /* renamed from: b */
    public final void m12602b(int i) {
        this.f15256a.f15251c = i;
    }

    /* renamed from: b */
    public final boolean m12603b() {
        return !Constants.CP_NONE.equals(this.f15256a.f15252d);
    }

    /* renamed from: c */
    public final void m12601c() {
        this.f15257b.f15260a = true;
    }
}
