package com.qq.ssw.v2.nidongde.papa51.category;

import android.os.Bundle;
import com.qq.ssw.v2.nidongde.papa51.api.model.Papa_Pa_Id;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p725wj.C6224j;

/* compiled from: PaPa51CategoryTabActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.category.PaPa51CategoryTabActivity */
/* loaded from: classes.dex */
public final class PaPa51CategoryTabActivity extends SingleFragmentActivity<C6224j> {

    /* renamed from: o */
    public String f2905o = "";

    /* renamed from: p */
    public String f2906p = "";

    /* renamed from: q */
    public ArrayList<Papa_Pa_Id> f2907q;

    public PaPa51CategoryTabActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2905o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2906p = stringExtra2;
        ArrayList<Papa_Pa_Id> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_3");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2907q = parcelableArrayListExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.bl_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C6224j mo8580z() {
        String str = this.f2905o;
        String str2 = this.f2906p;
        ArrayList<Papa_Pa_Id> arrayList = this.f2907q;
        if (arrayList != null) {
            C5964j.m2153e(str, "pa_id");
            C5964j.m2153e(str2, "vc_id");
            C5964j.m2153e(arrayList, "pa_ids");
            C6224j jVar = new C6224j();
            Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_2", str2);
            f.putParcelableArrayList("key_activity_param_3", arrayList);
            jVar.m936R0(f);
            return jVar;
        }
        C5964j.m2147k("pa_ids");
        throw null;
    }
}
