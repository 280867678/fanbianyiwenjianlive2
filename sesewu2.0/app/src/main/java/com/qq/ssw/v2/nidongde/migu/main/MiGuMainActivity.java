package com.qq.ssw.v2.nidongde.migu.main;

import android.os.Bundle;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuCategory;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p102cj.C1385f;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;

/* compiled from: MiGuMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.main.MiGuMainActivity */
/* loaded from: classes.dex */
public final class MiGuMainActivity extends SingleFragmentActivity<C1385f> {

    /* renamed from: o */
    public final ArrayList<MiGuCategory> f2895o = new ArrayList<>();

    public MiGuMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2895o.clear();
        try {
            ArrayList<MiGuCategory> arrayList = this.f2895o;
            ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
            C5964j.m2155c(parcelableArrayListExtra);
            arrayList.addAll(parcelableArrayListExtra);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1385f mo8580z() {
        ArrayList<MiGuCategory> arrayList = this.f2895o;
        C5964j.m2153e(arrayList, "data");
        C1385f fVar = new C1385f();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_activity_param_1", arrayList);
        fVar.m936R0(bundle);
        return fVar;
    }
}
