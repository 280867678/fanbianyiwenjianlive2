package com.qq.ssw.v2.nidongde.wqsq.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p233gn.WQSQVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: WQSQVideoActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.video.WQSQVideoActivity */
/* loaded from: classes.dex */
public final class WQSQVideoActivity extends SingleFragmentActivity<WQSQVideosFragment> {

    /* renamed from: o */
    public int f3022o;

    /* renamed from: p */
    public String f3023p;

    public WQSQVideoActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11418C(Context context, String str, int i) {
        C5964j.m2153e(context, UContent.f3484Q);
        C5964j.m2153e(str, "dataFrom");
        Intent intent = new Intent(context, WQSQVideoActivity.class);
        intent.putExtra("key_activity_param_1", str);
        intent.putExtra("key_activity_param_2", i);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f3023p = stringExtra;
        this.f3022o = getIntent().getIntExtra("key_activity_param_2", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public WQSQVideosFragment mo8580z() {
        String str = this.f3023p;
        if (str != null) {
            return WQSQVideosFragment.m8398p1(str, new WQSQNavInfo(this.f3022o, "", 0));
        }
        C5964j.m2147k("dataFrom");
        throw null;
    }
}
