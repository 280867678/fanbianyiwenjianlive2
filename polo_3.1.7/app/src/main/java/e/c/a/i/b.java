package e.c.a.i;

import com.blmvl.blvl.bean.ResponseJsonBean;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import e.c.a.k.b0;
import e.f.a.d.t;
import okhttp3.OkHttpClient;

/* compiled from: HttpClient.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    public static b f8533b;

    /* renamed from: a  reason: collision with root package name */
    public OkHttpClient f8534a;

    public static b b() {
        if (f8533b == null) {
            synchronized (b.class) {
                if (f8533b == null) {
                    f8533b = new b();
                }
            }
        }
        return f8533b;
    }

    public final String a() {
        return b0.D().f();
    }

    public GetRequest<ResponseJsonBean> a(String str, String str2) {
        return a(a(), str, str2);
    }

    public GetRequest<ResponseJsonBean> a(String str, String str2, String str3) {
        t.a("base_url--->" + str);
        return (GetRequest) OkGo.get(str + str2).tag(str3);
    }

    public void a(String str) {
        OkGo.cancelTag(this.f8534a, str);
    }

    public PostRequest<ResponseJsonBean> b(String str, String str2) {
        return b(a(), str, str2);
    }

    public PostRequest<ResponseJsonBean> b(String str, String str2, String str3) {
        t.a("base_url--->" + str + str2);
        return (PostRequest) OkGo.post(str + str2).tag(str3);
    }
}
