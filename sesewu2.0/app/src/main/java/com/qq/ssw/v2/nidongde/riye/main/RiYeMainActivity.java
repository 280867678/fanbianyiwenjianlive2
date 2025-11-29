package com.qq.ssw.v2.nidongde.riye.main;

import android.os.Bundle;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p041al.RiYeUserExpiredEvent;
import tencent.p104cl.C1400b;
import tencent.p104cl.C1401c;
import tencent.p104cl.C1406i;
import tencent.p127dc.C1528f0;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p788yk.RiYeApi;

/* compiled from: RiYeMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.main.RiYeMainActivity */
/* loaded from: classes.dex */
public final class RiYeMainActivity extends SingleFragmentActivity<C1406i> {

    /* renamed from: p */
    public static final /* synthetic */ int f2944p = 0;

    /* renamed from: o */
    public CompositeDisposable f2945o = new CompositeDisposable();

    public RiYeMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        C6308c.m1725b().m1715l(this);
        this.f2945o.mo21f();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRiYeUserExpireEvent(RiYeUserExpiredEvent aVar) {
        C5964j.m2153e(aVar, "event");
        final String n = LSJUtil.m6746n();
        C1528f0.f7571c = n;
        Objects.requireNonNull(RiYeApi.f26581a);
        RiYeApi iVar = RiYeApi.C7046a.f26583b;
        if (iVar != null) {
            CompositeDisposable aVar2 = this.f2945o;
            C5964j.m2154d(n, "deviceId");
            aVar2.mo1729c(iVar.m521e(n).m3712c(C1401c.f6979a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.cl.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    String str = n;
                    RiYeUserInfo riYeUserInfo = (RiYeUserInfo) obj;
                    int i = RiYeMainActivity.f2944p;
                    if (riYeUserInfo.getUser_id() != null && riYeUserInfo.getToken() != null) {
                        C1528f0.f7571c = str;
                        C1528f0.f7572d = riYeUserInfo.getUser_id();
                        C1528f0.f7573e = riYeUserInfo.getToken();
                    }
                }
            }, C1400b.f6978a));
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1406i mo8580z() {
        return new C1406i();
    }
}
