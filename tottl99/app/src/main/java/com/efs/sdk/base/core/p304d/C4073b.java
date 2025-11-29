package com.efs.sdk.base.core.p304d;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.d.b */
/* loaded from: classes.dex */
public final class C4073b {

    /* renamed from: a */
    public C4072a f15245a;

    /* renamed from: b */
    public C4074c f15246b = new C4074c();

    /* renamed from: c */
    public byte[] f15247c;

    /* renamed from: d */
    public File f15248d;

    public C4073b(String str, byte b) {
        this.f15245a = new C4072a(str, b);
    }

    /* renamed from: a */
    public static C4073b m17819a(ILogProtocol iLogProtocol) {
        C4073b c4073b;
        C4073b c4073b2 = null;
        try {
            c4073b = new C4073b(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
        } catch (Exception e) {
            e = e;
        }
        try {
            int bodyType = iLogProtocol.getBodyType();
            if (bodyType == 0) {
                c4073b.mo14487b(0);
                c4073b.mo14486a(iLogProtocol.generate());
            } else if (bodyType != 1) {
                Log.m17872w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
            } else {
                c4073b.mo14487b(1);
                c4073b.f15248d = new File(iLogProtocol.getFilePath());
            }
            return c4073b;
        } catch (Exception e2) {
            e = e2;
            c4073b2 = c4073b;
            Log.m17861e("efs.base", "log send error", e);
            return c4073b2;
        }
    }

    /* renamed from: d */
    private void m17820d() {
        byte[] bArr;
        C4072a c4072a = this.f15245a;
        int i = c4072a.f15240c;
        if (i == 0 && (bArr = this.f15247c) != null) {
            c4072a.f15243f = bArr.length;
        } else if (i != 1 || !this.f15248d.exists()) {
        } else {
            this.f15245a.f15243f = this.f15248d.length();
        }
    }

    /* renamed from: a */
    public final long mo14483a() {
        m17820d();
        return this.f15245a.f15243f;
    }

    /* renamed from: a */
    public final void mo14484a(int i) {
        this.f15245a.f15242e = i;
        m17820d();
    }

    /* renamed from: a */
    public final void mo14485a(String str) {
        this.f15245a.f15241d = str;
    }

    /* renamed from: a */
    public final void mo14486a(byte[] bArr) {
        this.f15247c = bArr;
        m17820d();
    }

    /* renamed from: b */
    public final void mo14487b(int i) {
        this.f15245a.f15240c = i;
    }

    /* renamed from: b */
    public final boolean mo14488b() {
        return !Constants.CP_NONE.equals(this.f15245a.f15241d);
    }

    /* renamed from: c */
    public final void mo14489c() {
        this.f15246b.f15249a = true;
    }
}
