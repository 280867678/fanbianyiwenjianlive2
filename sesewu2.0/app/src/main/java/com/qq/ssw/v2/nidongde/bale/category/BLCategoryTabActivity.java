package com.qq.ssw.v2.nidongde.bale.category;

import android.os.Bundle;
import com.qq.ssw.v2.nidongde.bale.api.model.BLCategory;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p781yd.C6991i;

/* compiled from: BLCategoryTabActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.category.BLCategoryTabActivity */
/* loaded from: classes.dex */
public final class BLCategoryTabActivity extends SingleFragmentActivity<C6991i> {

    /* renamed from: o */
    public String f2713o = "";

    /* renamed from: p */
    public String f2714p = "";

    /* renamed from: q */
    public ArrayList<BLCategory> f2715q;

    public BLCategoryTabActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2713o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2714p = stringExtra2;
        ArrayList<BLCategory> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_3");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2715q = parcelableArrayListExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.bl_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C6991i mo8580z() {
        String str = this.f2713o;
        String str2 = this.f2714p;
        ArrayList<BLCategory> arrayList = this.f2715q;
        if (arrayList != null) {
            C5964j.m2153e(str, "tagId");
            C5964j.m2153e(str2, "sortId");
            C5964j.m2153e(arrayList, "sortIds");
            C6991i iVar = new C6991i();
            Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_2", str2);
            f.putParcelableArrayList("key_activity_param_3", arrayList);
            iVar.m936R0(f);
            return iVar;
        }
        C5964j.m2147k("sortIds");
        throw null;
    }
}
