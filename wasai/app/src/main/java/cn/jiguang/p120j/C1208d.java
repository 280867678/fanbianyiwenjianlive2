package cn.jiguang.p120j;

import android.annotation.SuppressLint;
import android.content.Context;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1232d;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.j.d */
/* loaded from: classes.dex */
public class C1208d extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1208d f6188c;

    /* renamed from: a */
    private Context f6189a;

    /* renamed from: b */
    private String[] f6190b;

    /* renamed from: a */
    public static C1208d m19283a() {
        if (f6188c == null) {
            synchronized (C1208d.class) {
                if (f6188c == null) {
                    f6188c = new C1208d();
                }
            }
        }
        return f6188c;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6189a = context;
        return "JAppPermission";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        C0972a.m20678b("JAppPermission", "for googlePlay:false");
        return C1199a.m19304a().m19303a(1300);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        String str2;
        String str3;
        if (C1199a.m19304a().m19303a(1300)) {
            try {
                this.f6190b = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
                if (this.f6190b == null || this.f6190b.length <= 0) {
                    str2 = "JAppPermission";
                    str3 = "collect failed";
                } else {
                    str2 = "JAppPermission";
                    str3 = "collect success:" + Arrays.toString(this.f6190b);
                }
                C0972a.m20678b(str2, str3);
            } catch (Throwable th) {
                this.f6190b = null;
                C0972a.m20675e("JAppPermission", "collect throwable:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1300)) {
            String[] strArr = this.f6190b;
            if (strArr == null || strArr.length == 0) {
                C0972a.m20675e("JAppPermission", "there are no data to report");
                return;
            }
            int length = strArr.length;
            StringBuilder sb = new StringBuilder("[");
            String b = C1232d.m19111b(context);
            long c = C1232d.m19106c(context);
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                String str2 = this.f6190b[i];
                sb.append(i2 == 0 ? "\"" : ",\"");
                sb.append(str2);
                sb.append("\"");
                i++;
                i2++;
                if (i2 >= 50 || sb.length() > 1000 || i == length) {
                    sb.append("]");
                    String format = String.format(Locale.ENGLISH, "{\"total\":%d,\"page\":%d,\"senderid\":\"%s\",\"uid\":%s,\"permission_list\":%s}", Integer.valueOf(length), Integer.valueOf(i3), b, Long.valueOf(c), sb.toString());
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("data", format);
                    } catch (JSONException e) {
                        C0972a.m20675e("JAppPermission", "package json exception:" + e.getMessage());
                    }
                    C1232d.m19122a(context, jSONObject, "android_permissions");
                    C1232d.m19127a(context, (Object) jSONObject);
                    super.mo18961d(context, str);
                    i3++;
                    sb = new StringBuilder("[");
                    i2 = 0;
                }
            }
            this.f6190b = null;
        }
    }
}
