package com.qq.ssw.v2.nidongde.lutube.p013av;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p444nh.LSJUtil;
import tencent.p568rh.LTAVActorVideosFragment;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTAVActorVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.av.LTAVActorVideosActivity */
/* loaded from: classes.dex */
public final class LTAVActorVideosActivity extends SingleFragmentActivity<LTAVActorVideosFragment> {

    /* renamed from: o */
    public String f2839o;

    /* renamed from: p */
    public String f2840p;

    /* renamed from: q */
    public int f2841q;

    public LTAVActorVideosActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2839o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_title");
        C5964j.m2155c(stringExtra2);
        this.f2840p = stringExtra2;
        this.f2841q = getIntent().getIntExtra("key_activity_param_platform", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor((LSJUtil.m6735y() || LSJUtil.m6737w()) ? R.color.white : R.color.nana_action_bar_bg));
        if (LSJUtil.m6735y() || LSJUtil.m6737w()) {
            getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public LTAVActorVideosFragment mo8580z() {
        String str = this.f2839o;
        if (str != null) {
            String str2 = this.f2840p;
            if (str2 != null) {
                int i = this.f2841q;
                C5964j.m2153e(str, "collectionId");
                C5964j.m2153e(str2, "title");
                LTAVActorVideosFragment gVar = new LTAVActorVideosFragment();
                Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_title", str2);
                f.putInt("key_activity_param_platform", i);
                gVar.m936R0(f);
                return gVar;
            }
            C5964j.m2147k("title");
            throw null;
        }
        C5964j.m2147k("id");
        throw null;
    }
}
