package com.qq.ssw.v2.nidongde.novel_reader;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p583s1.outline;
import tencent.p632tj.NovelReaderFragment;
import tencent.p703vs.C5964j;
import tencent.p769y1.TxtConfig;

/* compiled from: NovelReaderActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.novel_reader.NovelReaderActivity */
/* loaded from: classes.dex */
public final class NovelReaderActivity extends SingleFragmentActivity<NovelReaderFragment> {

    /* renamed from: o */
    public int f2903o;

    /* renamed from: p */
    public String f2904p = "";

    public NovelReaderActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11504C(Activity activity, int i, String str) {
        Intent c = outline.m3635c(activity, "activity", str, "param", activity, NovelReaderActivity.class, "key_activity_param_1", i);
        c.putExtra("key_activity_param_2", str);
        return c;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f7119n.f7121b.setEnableGesture(false);
        this.f2903o = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2904p = stringExtra;
        TxtConfig.f26217n = false;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setStatusBarColor(getColor(R.color.novel_reader_bg));
        super.onCreate(bundle);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public NovelReaderFragment mo8580z() {
        int i = this.f2903o;
        String str = this.f2904p;
        C5964j.m2153e(str, "param");
        NovelReaderFragment dVar = new NovelReaderFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_2", str);
        dVar.m936R0(bundle);
        return dVar;
    }
}
