package com.qq.ssw.v2.nidongde.p010kh.collection;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p721wf.KHCollectionContentFragment;

/* compiled from: KHCollectionActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.collection.KHCollectionActivity */
/* loaded from: classes.dex */
public final class KHCollectionActivity extends SingleFragmentActivity<KHCollectionContentFragment> {

    /* renamed from: o */
    public String f2772o = "";

    /* renamed from: p */
    public String f2773p = "";

    /* renamed from: q */
    public int f2774q;

    public KHCollectionActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11574C(Activity activity, String str, String str2, int i) {
        C5964j.m2153e(activity, "activity");
        C5964j.m2153e(str, "navId");
        C5964j.m2153e(str2, "navTitle");
        Intent intent = new Intent(activity, KHCollectionActivity.class);
        intent.putExtra("key_activity_param_1", str);
        intent.putExtra("key_activity_param_2", str2);
        intent.putExtra("key_activity_param_3", i);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2772o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2773p = stringExtra2;
        this.f2774q = getIntent().getIntExtra("key_activity_param_3", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.kh_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public KHCollectionContentFragment mo8580z() {
        String str = this.f2772o;
        String str2 = this.f2773p;
        int i = this.f2774q;
        C5964j.m2153e(str, "channelId");
        C5964j.m2153e(str2, "navName");
        KHCollectionContentFragment hVar = new KHCollectionContentFragment();
        Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_2", str2);
        f.putInt("key_activity_param_3", i);
        hVar.m936R0(f);
        return hVar;
    }
}
