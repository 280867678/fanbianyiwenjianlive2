package com.gg.ssp.net.x.d.c;

import android.text.TextUtils;
import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.a.b.f;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.List;

/* compiled from: UrlEncodedBody */
public class h implements f {
    private byte[] a;
    private String b = "UTF-8";

    public h(List<e> list, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.b = str;
        }
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (e eVar : list) {
                String str2 = eVar.a;
                String b2 = eVar.b();
                if (!TextUtils.isEmpty(str2) && b2 != null) {
                    if (sb.length() > 0) {
                        sb.append("&");
                    }
                    sb.append(URLEncoder.encode(str2, this.b).replaceAll("\\+", "%20"));
                    sb.append("=");
                    sb.append(URLEncoder.encode(b2, this.b).replaceAll("\\+", "%20"));
                }
            }
        }
        this.a = sb.toString().getBytes(this.b);
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public long b() {
        return (long) this.a.length;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            f.c("ignored Content-Type: " + str);
        }
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public String a() {
        return "application/Xssp-www-form-urlencoded;charset=" + this.b;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(OutputStream outputStream) {
        outputStream.write(this.a);
        outputStream.flush();
    }
}
