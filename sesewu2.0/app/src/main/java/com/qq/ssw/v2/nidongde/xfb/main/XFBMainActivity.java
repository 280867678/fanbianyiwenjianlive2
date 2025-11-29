package com.qq.ssw.v2.nidongde.xfb.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p264hn.XFBApi;
import tencent.p295in.C2476f;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p782ye.XFBHandler;

/* compiled from: XFBMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xfb.main.XFBMainActivity */
/* loaded from: classes.dex */
public final class XFBMainActivity extends SingleFragmentActivity<C2476f> {

    /* renamed from: o */
    public int f3025o = EnumC4689a.XingFuBao_LaJiao_QiuKui.type;

    /* renamed from: p */
    public String f3026p = "";

    /* renamed from: q */
    public String f3027q = "";

    public XFBMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3025o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XingFuBao_LaJiao_QiuKui.type);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f3026p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f3027q = stringExtra2;
        XFBHandler.f26482a = EnumC4689a.m4489b(this.f3025o);
        Objects.requireNonNull(XFBApi.f10377a);
        C5964j.m2153e("http://127.0.0.1", "baseUrl");
        Retrofit.C1167b value = XFBApi.C2328a.f10380c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a("http://127.0.0.1");
        XFBApi.C2328a.f10379b = (XFBApi) bVar.m9604b().m9610b(XFBApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2476f mo8580z() {
        int i = this.f3025o;
        String str = this.f3026p;
        String str2 = this.f3027q;
        C5964j.m2153e(str, "channels");
        C5964j.m2153e(str2, "title");
        C2476f fVar = new C2476f();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putString("key_activity_param_3", str2);
        fVar.m936R0(e);
        return fVar;
    }
}
