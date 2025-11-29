package com.efs.sdk.base.core.p308d;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.d.b */
/* loaded from: classes.dex */
public final class C4167b {

    /* renamed from: a */
    public C4166a f15429a;

    /* renamed from: b */
    public C4168c f15430b = new C4168c();

    /* renamed from: c */
    public byte[] f15431c;

    /* renamed from: d */
    public File f15432d;

    public C4167b(String str, byte b) {
        this.f15429a = new C4166a(str, b);
    }

    /* renamed from: a */
    public static C4167b m13517a(ILogProtocol iLogProtocol) {
        C4167b c4167b;
        C4167b c4167b2 = null;
        try {
            c4167b = new C4167b(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
        } catch (Exception e) {
            e = e;
        }
        try {
            int bodyType = iLogProtocol.getBodyType();
            if (bodyType == 0) {
                c4167b.m13513b(0);
                c4167b.m13515a(iLogProtocol.generate());
            } else if (bodyType != 1) {
                Log.m13474w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
            } else {
                c4167b.m13513b(1);
                c4167b.f15432d = new File(iLogProtocol.getFilePath());
            }
            return c4167b;
        } catch (Exception e2) {
            e = e2;
            c4167b2 = c4167b;
            Log.m13485e("efs.base", "log send error", e);
            return c4167b2;
        }
    }

    /* renamed from: d */
    private void m13511d() {
        byte[] bArr;
        C4166a c4166a = this.f15429a;
        int i = c4166a.f15424c;
        if (i == 0 && (bArr = this.f15431c) != null) {
            c4166a.f15427f = bArr.length;
        } else if (i != 1 || !this.f15432d.exists()) {
        } else {
            this.f15429a.f15427f = this.f15432d.length();
        }
    }

    /* renamed from: a */
    public final long m13519a() {
        m13511d();
        return this.f15429a.f15427f;
    }

    /* renamed from: a */
    public final void m13518a(int i) {
        this.f15429a.f15426e = i;
        m13511d();
    }

    /* renamed from: a */
    public final void m13516a(String str) {
        this.f15429a.f15425d = str;
    }

    /* renamed from: a */
    public final void m13515a(byte[] bArr) {
        this.f15431c = bArr;
        m13511d();
    }

    /* renamed from: b */
    public final void m13513b(int i) {
        this.f15429a.f15424c = i;
    }

    /* renamed from: b */
    public final boolean m13514b() {
        return !Constants.CP_NONE.equals(this.f15429a.f15425d);
    }

    /* renamed from: c */
    public final void m13512c() {
        this.f15430b.f15433a = true;
    }
}
