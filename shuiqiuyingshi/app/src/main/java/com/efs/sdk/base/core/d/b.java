package com.efs.sdk.base.core.d;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public a f1209a;

    /* renamed from: b  reason: collision with root package name */
    public c f1210b = new c();
    public byte[] c;
    public File d;

    public b(String str, byte b2) {
        this.f1209a = new a(str, b2);
    }

    public final long a() {
        d();
        return this.f1209a.f;
    }

    public final boolean b() {
        return !"none".equals(this.f1209a.d);
    }

    public final void a(String str) {
        this.f1209a.d = str;
    }

    public final void a(int i) {
        this.f1209a.e = i;
        d();
    }

    public final void b(int i) {
        this.f1209a.c = i;
    }

    public final void a(byte[] bArr) {
        this.c = bArr;
        d();
    }

    public final void c() {
        this.f1210b.f1211a = true;
    }

    public static b a(ILogProtocol iLogProtocol) {
        b bVar;
        b bVar2 = null;
        try {
            bVar = new b(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
        } catch (Exception e) {
            e = e;
        }
        try {
            int bodyType = iLogProtocol.getBodyType();
            if (bodyType == 0) {
                bVar.b(0);
                bVar.a(iLogProtocol.generate());
            } else if (bodyType == 1) {
                bVar.b(1);
                bVar.d = new File(iLogProtocol.getFilePath());
            } else {
                Log.w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
            }
            return bVar;
        } catch (Exception e2) {
            e = e2;
            bVar2 = bVar;
            Log.e("efs.base", "log send error", e);
            return bVar2;
        }
    }

    private void d() {
        byte[] bArr;
        if (this.f1209a.c == 0 && (bArr = this.c) != null) {
            this.f1209a.f = bArr.length;
        } else if (this.f1209a.c != 1 || !this.d.exists()) {
        } else {
            this.f1209a.f = this.d.length();
        }
    }
}
