package cn.jiguang.p131u;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1229b;

/* renamed from: cn.jiguang.u.a */
/* loaded from: classes.dex */
public class C1257a implements ReportCallBack {

    /* renamed from: a */
    private Context f6353a;

    /* renamed from: b */
    private String f6354b;

    /* renamed from: c */
    private String f6355c;

    public C1257a(Context context, String str, String str2) {
        this.f6353a = context;
        this.f6354b = str;
        this.f6355c = str2;
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i) {
        C0972a.m20678b("DeviceReport", "report finish code:" + i);
        if (i == 0) {
            C1229b.m19169h(this.f6353a, this.f6355c);
            if (!TextUtils.isEmpty(this.f6354b)) {
                C1229b.m19141v(this.f6353a, this.f6354b);
            }
        }
    }
}
