package com.qq.ssw.v2.nidongde.p016sg.search;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p386ll.C3159i;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: SGSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.search.SGSearchActivity */
/* loaded from: classes.dex */
public final class SGSearchActivity extends SingleFragmentActivity<C3159i> {

    /* renamed from: p */
    public static final C0511a f2954p = new C0511a(null);

    /* renamed from: o */
    public int f2955o = -1;

    /* compiled from: SGSearchActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.sg.search.SGSearchActivity$a */
    /* loaded from: classes.dex */
    public static final class C0511a {
        public C0511a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public static Intent m11466a(C0511a aVar, Activity activity, int i, int i2) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            return outline.m3592x0(activity, "activity", activity, SGSearchActivity.class, "key_activity_param_1", i);
        }
    }

    public SGSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        EnumC4689a aVar = EnumC4689a.YaoJing;
        this.f2955o = getIntent().getIntExtra("key_activity_param_1", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = this.f2955o;
        EnumC4689a aVar = EnumC4689a.YaoJing;
        getWindow().setStatusBarColor(getColor(i == aVar.type ? R.color.yj_toolbar : R.color.wowo_toolbar));
        if (this.f2955o != aVar.type) {
            getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3159i mo8580z() {
        int i = this.f2955o;
        C3159i iVar = new C3159i();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        iVar.m936R0(bundle);
        return iVar;
    }
}
