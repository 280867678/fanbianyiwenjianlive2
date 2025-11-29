package com.one.cucumber.video.p302b;

import android.net.Uri;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10624ag;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.nanohttpd.protocols.http.AbstractC21424c;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* renamed from: com.one.cucumber.video.b.a */
/* loaded from: classes4.dex */
public class C10818a extends NanoHTTPD {

    /* renamed from: r */
    private static final int f36860r = 8686;

    /* renamed from: q */
    private NanoHTTPD f36862q;

    /* renamed from: s */
    private FileInputStream f36863s;

    /* renamed from: a */
    public String f36861a = null;

    /* renamed from: t */
    private int f36864t = 1800000;

    /* renamed from: u */
    private int f36865u = 10000;

    public C10818a() {
        super(Integer.parseInt(C8915i.f29237c.replace("dd", "")) + 7800);
    }

    /* renamed from: a */
    public String m35695a(String str) {
        String str2;
        Uri parse = Uri.parse(str);
        if (parse.getScheme() != null) {
            str2 = parse.toString();
        } else {
            str2 = parse.getPath();
        }
        if (str2 == null) {
            return null;
        }
        this.f36861a = str2.substring(0, str2.lastIndexOf("/") + 1);
        C10624ag.m36660a("TCTT", "myPort=====================" + this.f66168n);
        return String.format("http://127.0.0.1:%d%s", Integer.valueOf(this.f66168n), str2);
    }

    /* renamed from: a */
    public void m35696a() {
        try {
            this.f36862q = (NanoHTTPD) C10818a.class.newInstance();
            this.f36862q.m1647a(5000, true);
        } catch (IOException unused) {
            System.exit(-1);
        } catch (Exception unused2) {
            System.exit(-1);
        }
    }

    /* renamed from: b */
    public void m35694b() {
        NanoHTTPD nanoHTTPD = this.f36862q;
        if (nanoHTTPD != null) {
            nanoHTTPD.m1618n();
            this.f36862q = null;
        }
    }

    @Override // org.nanohttpd.protocols.http.NanoHTTPD
    /* renamed from: a */
    public Response mo1635a(AbstractC21424c cVar) {
        return super.mo1635a(cVar);
    }

    @Override // org.nanohttpd.protocols.http.NanoHTTPD
    /* renamed from: b */
    public Response mo1630b(AbstractC21424c cVar) {
        String valueOf = String.valueOf(cVar.mo1578i());
        C10624ag.m36660a("TCT", "222222serve,url=" + valueOf);
        File file = new File(valueOf);
        Status status = Status.NOT_FOUND;
        Response a = Response.m1548a(status, "text/html", "文件不存在：" + valueOf);
        if (file.exists()) {
            try {
                this.f36863s = new FileInputStream(file);
                try {
                    Response.m1549a(Status.OK, valueOf.contains(".m3u8") ? "video/x-mpegURL" : "video/mpeg", this.f36863s, this.f36863s.available());
                } catch (IOException unused) {
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                Status status2 = Status.NOT_FOUND;
                return Response.m1548a(status2, "text/html", "文件不存在：" + valueOf);
            }
        }
        return a;
    }
}
