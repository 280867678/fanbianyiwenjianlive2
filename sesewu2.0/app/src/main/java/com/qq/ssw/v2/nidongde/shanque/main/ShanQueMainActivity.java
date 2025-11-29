package com.qq.ssw.v2.nidongde.shanque.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1534i0;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p479ol.ShanQueApi;
import tencent.p510pl.C4355f;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.main.ShanQueMainActivity */
/* loaded from: classes.dex */
public final class ShanQueMainActivity extends SingleFragmentActivity<C4355f> {
    public ShanQueMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        ShanQueApi.C4185a aVar = ShanQueApi.f16501a;
        String str = C1534i0.f7608a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = ShanQueApi.C4185a.f16504c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        ShanQueApi.C4185a.f16503b = (ShanQueApi) bVar.m9604b().m9610b(ShanQueApi.class);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4355f mo8580z() {
        return new C4355f();
    }
}
