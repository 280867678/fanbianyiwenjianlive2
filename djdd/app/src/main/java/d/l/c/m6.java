package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.g0;
import com.xiaomi.push.service.h0;
import d.l.a.a.a.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class m6 {

    /* renamed from: c  reason: collision with root package name */
    private static m6 f10643c;

    /* renamed from: a  reason: collision with root package name */
    private final Context f10644a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, n6> f10645b = new HashMap();

    private m6(Context context) {
        this.f10644a = context;
    }

    public static m6 a(Context context) {
        if (context == null) {
            c.d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f10643c == null) {
            synchronized (m6.class) {
                if (f10643c == null) {
                    f10643c = new m6(context);
                }
            }
        }
        return f10643c;
    }

    private boolean a(String str, String str2, String str3, String str4, long j2, String str5) {
        s6 s6Var = new s6();
        s6Var.d(str3);
        s6Var.c(str4);
        s6Var.a(j2);
        s6Var.b(str5);
        s6Var.a(true);
        s6Var.a("push_sdk_channel");
        s6Var.e(str2);
        c.m5604a("TinyData TinyDataManager.upload item:" + s6Var.d() + "   ts:" + System.currentTimeMillis());
        return a(s6Var, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n6 a() {
        n6 n6Var = this.f10645b.get("UPLOADER_PUSH_CHANNEL");
        if (n6Var != null) {
            return n6Var;
        }
        n6 n6Var2 = this.f10645b.get("UPLOADER_HTTP");
        if (n6Var2 != null) {
            return n6Var2;
        }
        return null;
    }

    /* renamed from: a  reason: collision with other method in class */
    Map<String, n6> m5840a() {
        return this.f10645b;
    }

    public void a(n6 n6Var, String str) {
        if (n6Var == null) {
            c.d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            c.d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m5840a().put(str, n6Var);
        }
    }

    public boolean a(s6 s6Var, String str) {
        if (TextUtils.isEmpty(str)) {
            c.m5604a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        } else if (g0.a(s6Var, false)) {
            return false;
        } else {
            if (TextUtils.isEmpty(s6Var.d())) {
                s6Var.f(g0.a());
            }
            s6Var.g(str);
            h0.a(this.f10644a, s6Var);
            return true;
        }
    }

    public boolean a(String str, String str2, long j2, String str3) {
        return a(this.f10644a.getPackageName(), this.f10644a.getPackageName(), str, str2, j2, str3);
    }
}
