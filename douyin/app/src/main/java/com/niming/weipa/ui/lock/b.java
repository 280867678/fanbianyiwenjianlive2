package com.niming.weipa.ui.lock;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.basedb.h;
import com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: ValidateGesturePasswordFragment.java */
/* loaded from: classes2.dex */
public class b extends com.niming.weipa.base.a {
    private GestureLockLayout B0;
    private TextView C0;
    private TextView D0;
    private boolean E0;
    private Handler F0 = new Handler();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ValidateGesturePasswordFragment.java */
    /* renamed from: com.niming.weipa.ui.lock.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0324b implements Runnable {
        RunnableC0324b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.B0.a();
        }
    }

    private void t() {
        this.B0.setOnLockVerifyListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        this.F0.postDelayed(new RunnableC0324b(), 500L);
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.hp_fragment_validate_gesture_password;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        this.E0 = getArguments().getBoolean("isClosePassword");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public static b c(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isClosePassword", z);
        b bVar = new b();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        r();
        this.D0 = (TextView) view.findViewById(R.id.tv_other_validate);
        this.B0 = (GestureLockLayout) view.findViewById(R.id.l_gesture_view);
        this.C0 = (TextView) view.findViewById(R.id.tv_hint);
        this.B0.setMode(1);
        this.B0.setDotCount(3);
        this.B0.setTryTimes(3);
        this.B0.setAnswer(h.a().c(com.niming.weipa.b.a.k));
        t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ValidateGesturePasswordFragment.java */
    /* loaded from: classes2.dex */
    public class a implements GestureLockLayout.c {
        a() {
        }

        @Override // com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.c
        public void a(int i) {
        }

        @Override // com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.c
        public void a(boolean z) {
            if (!z) {
                b.this.C0.setText(R.string.be_gesture_password_error);
                b.this.u();
            } else if (b.this.E0) {
                h.a().d(com.niming.weipa.b.a.k);
                ((com.niming.framework.base.a) b.this).q0.finish();
            } else {
                h.a().d(com.niming.weipa.b.a.m);
                ((com.niming.framework.base.a) b.this).q0.finish();
            }
        }

        @Override // com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.c
        public void a() {
            b.this.B0.setTouchable(false);
        }
    }
}
