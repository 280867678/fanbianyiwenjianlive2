package com.gg.ssp.net.x.d.c;

import android.text.TextUtils;
import java.io.OutputStream;

/* compiled from: StringBody */
public class g implements f {
    private byte[] a;
    private String b;
    private String c = "UTF-8";

    public g(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.c = str2;
        }
        this.a = str.getBytes(this.c);
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public long b() {
        return (long) this.a.length;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(String str) {
        this.b = str;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public String a() {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        return "application/json;charset=" + this.c;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(OutputStream outputStream) {
        outputStream.write(this.a);
        outputStream.flush();
    }
}
