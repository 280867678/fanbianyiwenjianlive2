package jaygoo.library.m3u8downloader.p475a;

import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.nanohttpd.protocols.http.AbstractC21424c;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* renamed from: jaygoo.library.m3u8downloader.a.b */
/* loaded from: classes.dex */
public class C18685b extends NanoHTTPD {

    /* renamed from: r */
    private static final int f59422r = 8686;

    /* renamed from: a */
    public String f59423a = null;

    /* renamed from: q */
    private NanoHTTPD f59424q;

    /* renamed from: s */
    private FileInputStream f59425s;

    public C18685b() {
        super(f59422r);
    }

    public C18685b(int i) {
        super(i);
    }

    /* renamed from: a */
    public String m14892a(String str) {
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
        this.f59423a = str2.substring(0, str2.lastIndexOf("/") + 1);
        return String.format("http://127.0.0.1:%d%s", Integer.valueOf(this.f66168n), str2);
    }

    /* renamed from: c */
    public void m14891c() {
        try {
            this.f59424q = (NanoHTTPD) C18685b.class.newInstance();
            this.f59424q.m1647a(5000, true);
        } catch (IOException unused) {
            System.exit(-1);
        } catch (Exception unused2) {
            System.exit(-1);
        }
    }

    /* renamed from: d */
    public void m14890d() {
        NanoHTTPD nanoHTTPD = this.f59424q;
        if (nanoHTTPD != null) {
            nanoHTTPD.m1618n();
            this.f59424q = null;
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
        File file = new File(valueOf);
        Status status = Status.NOT_FOUND;
        Response a = Response.m1548a(status, "text/html", "文件不存在：" + valueOf);
        if (file.exists()) {
            try {
                this.f59425s = new FileInputStream(file);
                try {
                    Response.m1549a(Status.OK, valueOf.contains(".m3u8") ? "video/x-mpegURL" : "video/mpeg", this.f59425s, this.f59425s.available());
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
