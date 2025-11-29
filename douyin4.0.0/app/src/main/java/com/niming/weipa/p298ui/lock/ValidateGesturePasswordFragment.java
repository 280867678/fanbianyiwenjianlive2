package com.niming.weipa.p298ui.lock;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.lock.b */
/* loaded from: classes2.dex */
public class ValidateGesturePasswordFragment extends AbstractC5212a {

    /* renamed from: j */
    private GestureLockLayout f31053j;

    /* renamed from: k */
    private TextView f31054k;

    /* renamed from: l */
    private TextView f31055l;

    /* renamed from: m */
    private boolean f31056m;

    /* renamed from: n */
    private Handler f31057n = new Handler();

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.hp_fragment_validate_gesture_password;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: c */
    public static ValidateGesturePasswordFragment m8734c(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isClosePassword", z);
        ValidateGesturePasswordFragment bVar = new ValidateGesturePasswordFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        this.f31056m = getArguments().getBoolean("isClosePassword");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        m11486n();
        this.f31055l = (TextView) view.findViewById(R.id.tv_other_validate);
        this.f31053j = (GestureLockLayout) view.findViewById(R.id.l_gesture_view);
        this.f31054k = (TextView) view.findViewById(R.id.tv_hint);
        this.f31053j.setMode(1);
        this.f31053j.setDotCount(3);
        this.f31053j.setTryTimes(3);
        this.f31053j.setAnswer(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k));
        m8730r();
    }

    /* renamed from: r */
    private void m8730r() {
        this.f31053j.setOnLockVerifyListener(new GestureLockLayout.AbstractC5927b() { // from class: com.niming.weipa.ui.lock.b.1
            @Override // com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout.AbstractC5927b
            /* renamed from: a */
            public void mo8705a(int i) {
            }

            @Override // com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout.AbstractC5927b
            /* renamed from: a */
            public void mo8704a(boolean z) {
                if (!z) {
                    ValidateGesturePasswordFragment.this.f31054k.setText(R.string.be_gesture_password_error);
                    ValidateGesturePasswordFragment.this.m8729s();
                } else if (ValidateGesturePasswordFragment.this.f31056m) {
                    ConfigUtil.m12047a().m12041b(AbstractC5211a.f29093k);
                    ValidateGesturePasswordFragment.this.f28719c.finish();
                } else {
                    ConfigUtil.m12047a().m12041b(AbstractC5211a.f29095m);
                    ValidateGesturePasswordFragment.this.f28719c.finish();
                }
            }

            @Override // com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout.AbstractC5927b
            /* renamed from: a */
            public void mo8706a() {
                ValidateGesturePasswordFragment.this.f31053j.setTouchable(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m8729s() {
        this.f31057n.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.b.2
            @Override // java.lang.Runnable
            public void run() {
                ValidateGesturePasswordFragment.this.f31053j.m8725a();
            }
        }, 500L);
    }
}
