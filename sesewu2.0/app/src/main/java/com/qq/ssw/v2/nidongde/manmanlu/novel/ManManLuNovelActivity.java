package com.qq.ssw.v2.nidongde.manmanlu.novel;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p383li.C3124n;
import tencent.p542qm.EnumC4689a;

/* compiled from: ManManLuNovelActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.novel.ManManLuNovelActivity */
/* loaded from: classes.dex */
public final class ManManLuNovelActivity extends SingleFragmentActivity<C3124n> {
    public ManManLuNovelActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.ManManLu_Novel;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.ManManLu_Novel.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.novel_tool_bar_color));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3124n mo8580z() {
        return new C3124n();
    }
}
