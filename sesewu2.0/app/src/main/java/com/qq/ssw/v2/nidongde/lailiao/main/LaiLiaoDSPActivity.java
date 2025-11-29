package com.qq.ssw.v2.nidongde.lailiao.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p100ch.C1378n;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: LaiLiaoDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.main.LaiLiaoDSPActivity */
/* loaded from: classes.dex */
public final class LaiLiaoDSPActivity extends SingleFragmentActivity<C1378n> {

    /* renamed from: s */
    public static final C0495a f2821s = new C0495a(null);

    /* renamed from: o */
    public int f2822o = -1;

    /* renamed from: p */
    public String f2823p = "";

    /* renamed from: q */
    public String f2824q = "";

    /* renamed from: r */
    public int f2825r = 1;

    /* compiled from: LaiLiaoDSPActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.lailiao.main.LaiLiaoDSPActivity$a */
    /* loaded from: classes.dex */
    public static final class C0495a {
        public C0495a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final Intent m11557a(Activity activity, int i, int i2, String str, String str2, int i3) {
            C5964j.m2153e(activity, "activity");
            C5964j.m2153e(str, "requestParams");
            C5964j.m2153e(str2, "needPlayVideoId");
            Intent intent = new Intent(activity, LaiLiaoDSPActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", i2);
            intent.putExtra("key_activity_param_3", str);
            intent.putExtra("key_activity_param_4", str2);
            intent.putExtra("key_activity_param_5", i3);
            return intent;
        }
    }

    public LaiLiaoDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.KS_DSP;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.KS_DSP.type);
        this.f2822o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        String str = "";
        if (stringExtra == null) {
            stringExtra = str;
        }
        this.f2823p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_4");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.f2824q = str;
        this.f2825r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p100ch.LaiLiaoDSPActivity.f6852a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1378n mo8580z() {
        int i = this.f2822o;
        String str = this.f2823p;
        String str2 = this.f2824q;
        int i2 = this.f2825r;
        C5964j.m2153e(str, "requestParams");
        C5964j.m2153e(str2, "needPlayVideoId");
        C1378n nVar = new C1378n();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putString("key_activity_param_3", str2);
        e.putInt("key_activity_param_4", i2);
        nVar.m936R0(e);
        return nVar;
    }
}
