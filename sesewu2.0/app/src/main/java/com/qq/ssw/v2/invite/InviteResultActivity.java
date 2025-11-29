package com.qq.ssw.v2.invite;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.AbstractActivityC1951m;
import tencent.p191fc.BaseFragment;
import tencent.p192fd.C1961f0;
import tencent.p299ir.UltimateBarX;
import tencent.p330jr.BarConfig;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* compiled from: InviteResultActivity.kt */
/* renamed from: com.qq.ssw.v2.invite.InviteResultActivity */
/* loaded from: classes.dex */
public final class InviteResultActivity extends AbstractActivityC1951m<C1961f0> {

    /* renamed from: s */
    public static final /* synthetic */ int f2676s = 0;

    /* compiled from: InviteResultActivity.kt */
    /* renamed from: com.qq.ssw.v2.invite.InviteResultActivity$a */
    /* loaded from: classes.dex */
    public static final class C0467a extends Lambda implements AbstractC5675l<BarConfig, Unit> {

        /* renamed from: a */
        public static final C0467a f2677a = new C0467a();

        public C0467a() {
            super(1);
        }

        @Override // tencent.p672us.AbstractC5675l
        /* renamed from: a */
        public Unit mo49a(BarConfig bVar) {
            BarConfig bVar2 = bVar;
            C5964j.m2153e(bVar2, "$this$statusBarOnly");
            bVar2.m7691a();
            return Unit.f15028a;
        }
    }

    public InviteResultActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: C */
    public void mo8578C(FrameLayout frameLayout, ImageView imageView, TextView textView) {
        C5964j.m2153e(frameLayout, "navContainerUI");
        C5964j.m2153e(imageView, "navBackUI");
        C5964j.m2153e(textView, "navTitleUI");
        frameLayout.setBackgroundColor(getColor(R.color.self_color_000000));
        textView.setText("我的奖励");
        this.f9205q.setText("邀请列表");
        this.f9205q.setOnClickListener(new View.OnClickListener() { // from class: tencent.fd.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteResultActivity inviteResultActivity = InviteResultActivity.this;
                int i = InviteResultActivity.f2676s;
                C5964j.m2153e(inviteResultActivity, "this$0");
                C5964j.m2153e(inviteResultActivity, "activity");
                inviteResultActivity.startActivity(new Intent(inviteResultActivity, InviteUserListActivity.class));
            }
        });
        this.f9205q.setVisibility(0);
    }

    @Override // tencent.p191fc.AbstractActivityC1951m, tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, C0467a.f2677a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new C1961f0();
    }
}
