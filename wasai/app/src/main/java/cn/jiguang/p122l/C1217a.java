package cn.jiguang.p122l;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.p125o.C1229b;

/* renamed from: cn.jiguang.l.a */
/* loaded from: classes.dex */
public class C1217a implements ReportCallBack {

    /* renamed from: a */
    private String f6209a;

    /* renamed from: b */
    private final Context f6210b;

    /* renamed from: c */
    private final String f6211c;

    /* renamed from: d */
    private final String f6212d;

    public C1217a(String str, Context context, String str2, String str3) {
        this.f6209a = str;
        this.f6210b = context;
        this.f6211c = str2;
        this.f6212d = str3;
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i) {
        if (TextUtils.isEmpty(this.f6209a)) {
            this.f6209a = "";
        }
        Context context = this.f6210b;
        C1229b.m19169h(context, this.f6211c + this.f6209a);
        if (C1229b.m19165j(this.f6210b, this.f6211c) == 0) {
            C1229b.m19149r(this.f6210b, this.f6209a);
        }
        C1229b.m19169h(this.f6210b, this.f6212d);
    }
}
