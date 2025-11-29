package javax.servlet.http;

import java.io.IOException;
import java.util.Collection;
import javax.servlet.ServletResponse;

/* loaded from: classes.dex */
public interface HttpServletResponse extends ServletResponse {

    /* renamed from: A */
    public static final int f59360A = 409;

    /* renamed from: B */
    public static final int f59361B = 410;

    /* renamed from: C */
    public static final int f59362C = 411;

    /* renamed from: D */
    public static final int f59363D = 412;

    /* renamed from: E */
    public static final int f59364E = 413;

    /* renamed from: F */
    public static final int f59365F = 414;

    /* renamed from: G */
    public static final int f59366G = 415;

    /* renamed from: H */
    public static final int f59367H = 416;

    /* renamed from: I */
    public static final int f59368I = 417;

    /* renamed from: J */
    public static final int f59369J = 500;

    /* renamed from: K */
    public static final int f59370K = 501;

    /* renamed from: L */
    public static final int f59371L = 502;

    /* renamed from: M */
    public static final int f59372M = 503;

    /* renamed from: N */
    public static final int f59373N = 504;

    /* renamed from: O */
    public static final int f59374O = 505;

    /* renamed from: a */
    public static final int f59375a = 100;

    /* renamed from: b */
    public static final int f59376b = 101;

    /* renamed from: c */
    public static final int f59377c = 200;

    /* renamed from: d */
    public static final int f59378d = 201;

    /* renamed from: e */
    public static final int f59379e = 202;

    /* renamed from: f */
    public static final int f59380f = 203;

    /* renamed from: g */
    public static final int f59381g = 204;

    /* renamed from: h */
    public static final int f59382h = 205;

    /* renamed from: i */
    public static final int f59383i = 206;

    /* renamed from: j */
    public static final int f59384j = 300;

    /* renamed from: k */
    public static final int f59385k = 301;

    /* renamed from: l */
    public static final int f59386l = 302;

    /* renamed from: m */
    public static final int f59387m = 302;

    /* renamed from: n */
    public static final int f59388n = 303;

    /* renamed from: o */
    public static final int f59389o = 304;

    /* renamed from: p */
    public static final int f59390p = 305;

    /* renamed from: q */
    public static final int f59391q = 307;

    /* renamed from: r */
    public static final int f59392r = 400;

    /* renamed from: s */
    public static final int f59393s = 401;

    /* renamed from: t */
    public static final int f59394t = 402;

    /* renamed from: u */
    public static final int f59395u = 403;

    /* renamed from: v */
    public static final int f59396v = 404;

    /* renamed from: w */
    public static final int f59397w = 405;

    /* renamed from: x */
    public static final int f59398x = 406;

    /* renamed from: y */
    public static final int f59399y = 407;

    /* renamed from: z */
    public static final int f59400z = 408;

    /* renamed from: T_ */
    int mo3964T_();

    /* renamed from: a */
    void mo3963a(int i, String str) throws IOException;

    /* renamed from: a */
    void mo3962a(String str, int i);

    /* renamed from: a */
    void mo3961a(String str, long j);

    /* renamed from: a */
    void mo3960a(String str, String str2);

    /* renamed from: a */
    void mo3959a(Cookie cookie);

    /* renamed from: b */
    void mo3958b(int i, String str);

    /* renamed from: b */
    void mo3957b(String str, int i);

    /* renamed from: b */
    void mo3956b(String str, long j);

    /* renamed from: b */
    void mo3955b(String str, String str2);

    /* renamed from: c */
    void mo3954c(int i) throws IOException;

    /* renamed from: c */
    boolean mo3953c(String str);

    /* renamed from: d */
    String mo3951d(String str);

    /* renamed from: d */
    void mo3952d(int i);

    /* renamed from: e */
    String mo3950e(String str);

    /* renamed from: f */
    String mo3949f(String str);

    /* renamed from: g */
    String mo3948g(String str);

    /* renamed from: h */
    void mo3947h(String str) throws IOException;

    /* renamed from: i */
    String mo3946i(String str);

    /* renamed from: j */
    Collection<String> mo3945j(String str);

    /* renamed from: l */
    Collection<String> mo3944l();
}
