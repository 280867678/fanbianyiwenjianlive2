package com.qq.ssw.v2.nidongde.tom.video;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p418mm.TomCategoryWrapper;
import tencent.p511pm.C4366n;
import tencent.p703vs.C5964j;

/* compiled from: TomVideosTabActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.video.TomVideosTabActivity */
/* loaded from: classes.dex */
public final class TomVideosTabActivity extends SingleFragmentActivity<C4366n> {

    /* renamed from: o */
    public final ArrayList<TomCategoryWrapper> f2984o = new ArrayList<>();

    public TomVideosTabActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2984o.clear();
        try {
            this.f2984o.addAll(getIntent().getParcelableArrayListExtra("key_activity_param_1"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4366n mo8580z() {
        ArrayList<TomCategoryWrapper> arrayList = this.f2984o;
        C5964j.m2153e(arrayList, "data");
        C4366n nVar = new C4366n();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_activity_param_1", arrayList);
        nVar.m936R0(bundle);
        return nVar;
    }
}
