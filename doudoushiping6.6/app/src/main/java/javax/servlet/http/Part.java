package javax.servlet.http;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

/* loaded from: classes.dex */
public interface Part {
    /* renamed from: a */
    InputStream mo3050a() throws IOException;

    /* renamed from: a */
    void mo3048a(String str) throws IOException;

    /* renamed from: b */
    String mo3045b();

    /* renamed from: b */
    String mo3044b(String str);

    /* renamed from: c */
    String mo3043c();

    /* renamed from: c */
    Collection<String> mo3042c(String str);

    /* renamed from: d */
    long mo3041d();

    /* renamed from: e */
    void mo3039e() throws IOException;

    /* renamed from: f */
    Collection<String> mo3038f();
}
