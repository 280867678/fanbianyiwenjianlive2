package com.niming.weipa.ui.lock;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.basedb.h;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.ui.lock.widget.gesture.GestureLockDisplayView;
import com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CreateGesturePasswordActivity extends BaseActivity implements View.OnClickListener {
    private GestureLockLayout o0;
    private GestureLockDisplayView p0;
    private TextView q0;
    private TextView r0;
    private Handler s0 = new Handler();

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CreateGesturePasswordActivity.this.setResult(0);
            CreateGesturePasswordActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CreateGesturePasswordActivity.this.o0.a();
            CreateGesturePasswordActivity.this.p0.setAnswer(new ArrayList());
            CreateGesturePasswordActivity.this.q0.setText(R.string.be_gesture_password_sure);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CreateGesturePasswordActivity.this.o0.a();
            CreateGesturePasswordActivity.this.p0.setAnswer(new ArrayList());
        }
    }

    /* loaded from: classes2.dex */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CreateGesturePasswordActivity.this.o0.a();
            CreateGesturePasswordActivity.this.o0.setAnswer(new int[0]);
            CreateGesturePasswordActivity.this.p0.setAnswer(new ArrayList());
            CreateGesturePasswordActivity.this.q0.setText(R.string.be_gesture_password_draw);
            CreateGesturePasswordActivity.this.r0.setVisibility(4);
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.hp_activity_create_gesture_password;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        TitleView titleView = (TitleView) findViewById(R.id.v_title);
        initTitle(titleView, getString(R.string.be_gesture_password));
        titleView.getBackLayout().setOnClickListener(new a());
        this.o0 = (GestureLockLayout) findViewById(R.id.l_gesture_view);
        this.p0 = (GestureLockDisplayView) findViewById(R.id.l_display_view);
        this.q0 = (TextView) findViewById(R.id.tv_setting_hint);
        this.r0 = (TextView) findViewById(R.id.tv_replay);
        this.r0.setOnClickListener(this);
        this.p0.setDotCount(3);
        this.p0.setDotSelectedColor(androidx.core.content.c.a(this.activity, (int) R.color.color_bright_blue));
        this.p0.setDotUnSelectedColor(androidx.core.content.c.a(this.activity, (int) R.color.color_bright_blue));
        this.o0.setDotCount(3);
        this.o0.setMinCount(4);
        this.o0.setMode(0);
        this.q0.setText(R.string.be_gesture_password_draw);
        this.r0.setVisibility(4);
        b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_replay) {
            this.s0.postDelayed(new e(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements GestureLockLayout.b {
        b() {
        }

        @Override // com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.b
        public void a(int i, int i2) {
            CreateGesturePasswordActivity.this.q0.setText(String.format(CreateGesturePasswordActivity.this.getString(R.string.be_gesture_password_limit_count), Integer.valueOf(i2)));
            CreateGesturePasswordActivity.this.d();
        }

        @Override // com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.b
        public void a(List<Integer> list) {
            CreateGesturePasswordActivity.this.q0.setText(R.string.be_gesture_password_sure);
            CreateGesturePasswordActivity.this.p0.setAnswer(list);
            CreateGesturePasswordActivity.this.r0.setVisibility(0);
            CreateGesturePasswordActivity.this.d();
        }

        @Override // com.niming.weipa.ui.lock.widget.gesture.GestureLockLayout.b
        public void a(boolean z, List<Integer> list) {
            if (z) {
                CreateGesturePasswordActivity.this.p0.setAnswer(list);
                h.a().a(com.niming.weipa.b.a.k, list);
                CreateGesturePasswordActivity.this.setResult(-1);
                CreateGesturePasswordActivity.this.finish();
                return;
            }
            CreateGesturePasswordActivity.this.p0.setAnswer(list);
            CreateGesturePasswordActivity.this.q0.setText(R.string.be_gesture_password_again);
            CreateGesturePasswordActivity.this.c();
        }
    }

    public static void a(Activity activity) {
        activity.startActivityForResult(new Intent(activity, CreateGesturePasswordActivity.class), 100);
    }

    private void b() {
        this.o0.setOnLockResetListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.s0.postDelayed(new c(), 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.s0.postDelayed(new d(), 500L);
    }
}
