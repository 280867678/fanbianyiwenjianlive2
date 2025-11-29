package com.qq.ssw.v2.nidongde.comic_reader;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p348ke.C2900h;
import tencent.p703vs.C5964j;

/* compiled from: ComicReaderActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.comic_reader.ComicReaderActivity */
/* loaded from: classes.dex */
public final class ComicReaderActivity extends SingleFragmentActivity<C2900h> {

    /* renamed from: o */
    public int f2723o;

    /* renamed from: p */
    public String f2724p = "";

    public ComicReaderActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2723o = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2724p = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
        super.onCreate(bundle);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2900h mo8580z() {
        int i = this.f2723o;
        String str = this.f2724p;
        C5964j.m2153e(str, "param");
        C2900h hVar = new C2900h();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_2", str);
        hVar.m936R0(bundle);
        return hVar;
    }
}
