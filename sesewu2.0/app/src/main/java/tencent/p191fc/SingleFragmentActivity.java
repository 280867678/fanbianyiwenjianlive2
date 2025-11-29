package tencent.p191fc;

import android.os.Bundle;
import com.qq.ssw6.R;
import tencent.p112ct.SwipeBackActivity;
import tencent.p768y0.BackStackRecord;

/* renamed from: tencent.fc.k */
/* loaded from: classes.dex */
public abstract class SingleFragmentActivity<T extends BaseFragment> extends SwipeBackActivity {
    /* renamed from: A */
    public int mo8579A() {
        return R.layout.activity_single_fragment;
    }

    /* renamed from: B */
    public void mo8581B() {
    }

    @Override // tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(mo8579A());
        if (!Boolean.valueOf(((BaseFragment) m892p().m1084H(R.id.fragment_container)) != null).booleanValue()) {
            mo8581B();
            T z = mo8580z();
            BackStackRecord aVar = new BackStackRecord(m892p());
            aVar.m1113g(R.id.fragment_container, z, null, 1);
            aVar.mo977c();
        }
    }

    /* renamed from: z */
    public abstract T mo8580z();
}
