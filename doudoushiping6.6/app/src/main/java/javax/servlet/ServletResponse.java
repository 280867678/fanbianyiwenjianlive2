package javax.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

/* loaded from: classes.dex */
public interface ServletResponse {
    /* renamed from: a */
    String mo4056a();

    /* renamed from: a */
    void mo4055a(int i);

    /* renamed from: a */
    void mo4053a(String str);

    /* renamed from: a */
    void mo4052a(Locale locale);

    /* renamed from: b */
    String mo4048b();

    /* renamed from: b */
    void mo4047b(int i);

    /* renamed from: b */
    void mo4046b(String str);

    /* renamed from: c */
    ServletOutputStream mo4045c() throws IOException;

    /* renamed from: d */
    PrintWriter mo4044d() throws IOException;

    /* renamed from: e */
    int mo4043e();

    /* renamed from: f */
    void mo4042f() throws IOException;

    /* renamed from: g */
    void mo4041g();

    /* renamed from: h */
    boolean mo4040h();

    /* renamed from: i */
    void mo4039i();

    /* renamed from: j */
    Locale mo4038j();
}
