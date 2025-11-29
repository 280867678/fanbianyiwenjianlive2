package com.niming.weipa.p274ui.lock;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout;

/* renamed from: com.niming.weipa.ui.lock.b */
/* loaded from: classes2.dex */
public class ValidateGesturePasswordFragment extends AbstractC4808a {

    /* renamed from: j */
    private GestureLockLayout f28042j;

    /* renamed from: k */
    private TextView f28043k;

    /* renamed from: l */
    private TextView f28044l;

    /* renamed from: m */
    private boolean f28045m;

    /* renamed from: n */
    private Handler f28046n = new Handler();

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.hp_fragment_validate_gesture_password;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: c */
    public static ValidateGesturePasswordFragment m7724c(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isClosePassword", z);
        ValidateGesturePasswordFragment bVar = new ValidateGesturePasswordFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f28045m = getArguments().getBoolean("isClosePassword");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        m9133o();
        this.f28044l = (TextView) view.findViewById(R.id.tv_other_validate);
        this.f28042j = (GestureLockLayout) view.findViewById(R.id.l_gesture_view);
        this.f28043k = (TextView) view.findViewById(R.id.tv_hint);
        this.f28042j.setMode(1);
        this.f28042j.setDotCount(3);
        this.f28042j.setTryTimes(3);
        this.f28042j.setAnswer(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k));
        m7720s();
    }

    /* renamed from: s */
    private void m7720s() {
        this.f28042j.setOnLockVerifyListener(new GestureLockLayout.AbstractC5168b() { // from class: com.niming.weipa.ui.lock.b.1
            @Override // com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout.AbstractC5168b
            /* renamed from: a */
            public void mo7695a(int i) {
            }

            @Override // com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout.AbstractC5168b
            /* renamed from: a */
            public void mo7694a(boolean z) {
                if (!z) {
                    ValidateGesturePasswordFragment.this.f28043k.setText(R.string.be_gesture_password_error);
                    ValidateGesturePasswordFragment.this.m7719t();
                } else if (ValidateGesturePasswordFragment.this.f28045m) {
                    ConfigUtil.m9667a().m9661b(AbstractC4806a.f26855k);
                    ValidateGesturePasswordFragment.this.f26512c.finish();
                } else {
                    ConfigUtil.m9667a().m9661b(AbstractC4806a.f26857m);
                    ValidateGesturePasswordFragment.this.f26512c.finish();
                }
            }

            @Override // com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout.AbstractC5168b
            /* renamed from: a */
            public void mo7696a() {
                ValidateGesturePasswordFragment.this.f28042j.setTouchable(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m7719t() {
        this.f28046n.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.b.2
            @Override // java.lang.Runnable
            public void run() {
                ValidateGesturePasswordFragment.this.f28042j.m7715a();
            }
        }, 500L);
    }
}
