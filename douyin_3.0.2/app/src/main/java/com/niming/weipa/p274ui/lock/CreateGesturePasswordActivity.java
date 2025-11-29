package com.niming.weipa.p274ui.lock;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p274ui.lock.widget.gesture.GestureLockDisplayView;
import com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.lock.CreateGesturePasswordActivity */
/* loaded from: classes2.dex */
public class CreateGesturePasswordActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    private GestureLockLayout f28022a;

    /* renamed from: b */
    private GestureLockDisplayView f28023b;

    /* renamed from: c */
    private TextView f28024c;

    /* renamed from: d */
    private TextView f28025d;

    /* renamed from: e */
    private Handler f28026e = new Handler();

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.hp_activity_create_gesture_password;
    }

    /* renamed from: a */
    public static void m7739a(Activity activity) {
        activity.startActivityForResult(new Intent(activity, CreateGesturePasswordActivity.class), 100);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        TitleView titleView = (TitleView) findViewById(R.id.v_title);
        initTitle(titleView, getString(R.string.be_gesture_password));
        titleView.getBackLayout().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CreateGesturePasswordActivity.this.setResult(0);
                CreateGesturePasswordActivity.this.finish();
            }
        });
        this.f28022a = (GestureLockLayout) findViewById(R.id.l_gesture_view);
        this.f28023b = (GestureLockDisplayView) findViewById(R.id.l_display_view);
        this.f28024c = (TextView) findViewById(R.id.tv_setting_hint);
        this.f28025d = (TextView) findViewById(R.id.tv_replay);
        this.f28025d.setOnClickListener(this);
        this.f28023b.setDotCount(3);
        this.f28023b.setDotSelectedColor(ContextCompat.m35928c(this.activity, R.color.color_bright_blue));
        this.f28023b.setDotUnSelectedColor(ContextCompat.m35928c(this.activity, R.color.color_bright_blue));
        this.f28022a.setDotCount(3);
        this.f28022a.setMinCount(4);
        this.f28022a.setMode(0);
        this.f28024c.setText(R.string.be_gesture_password_draw);
        this.f28025d.setVisibility(4);
        m7740a();
    }

    /* renamed from: a */
    private void m7740a() {
        this.f28022a.setOnLockResetListener(new GestureLockLayout.AbstractC5167a() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.2
            @Override // com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout.AbstractC5167a
            /* renamed from: a */
            public void mo7699a(int i, int i2) {
                CreateGesturePasswordActivity.this.f28024c.setText(String.format(CreateGesturePasswordActivity.this.getString(R.string.be_gesture_password_limit_count), Integer.valueOf(i2)));
                CreateGesturePasswordActivity.this.m7735c();
            }

            @Override // com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout.AbstractC5167a
            /* renamed from: a */
            public void mo7698a(List<Integer> list) {
                CreateGesturePasswordActivity.this.f28024c.setText(R.string.be_gesture_password_sure);
                CreateGesturePasswordActivity.this.f28023b.setAnswer(list);
                CreateGesturePasswordActivity.this.f28025d.setVisibility(0);
                CreateGesturePasswordActivity.this.m7735c();
            }

            @Override // com.niming.weipa.p274ui.lock.widget.gesture.GestureLockLayout.AbstractC5167a
            /* renamed from: a */
            public void mo7697a(boolean z, List<Integer> list) {
                if (z) {
                    CreateGesturePasswordActivity.this.f28023b.setAnswer(list);
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26855k, list);
                    CreateGesturePasswordActivity.this.setResult(-1);
                    CreateGesturePasswordActivity.this.finish();
                    return;
                }
                CreateGesturePasswordActivity.this.f28023b.setAnswer(list);
                CreateGesturePasswordActivity.this.f28024c.setText(R.string.be_gesture_password_again);
                CreateGesturePasswordActivity.this.m7737b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7737b() {
        this.f28026e.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.3
            @Override // java.lang.Runnable
            public void run() {
                CreateGesturePasswordActivity.this.f28022a.m7715a();
                CreateGesturePasswordActivity.this.f28023b.setAnswer(new ArrayList());
                CreateGesturePasswordActivity.this.f28024c.setText(R.string.be_gesture_password_sure);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7735c() {
        this.f28026e.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.4
            @Override // java.lang.Runnable
            public void run() {
                CreateGesturePasswordActivity.this.f28022a.m7715a();
                CreateGesturePasswordActivity.this.f28023b.setAnswer(new ArrayList());
            }
        }, 500L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_replay) {
            this.f28026e.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    CreateGesturePasswordActivity.this.f28022a.m7715a();
                    CreateGesturePasswordActivity.this.f28022a.setAnswer(new int[0]);
                    CreateGesturePasswordActivity.this.f28023b.setAnswer(new ArrayList());
                    CreateGesturePasswordActivity.this.f28024c.setText(R.string.be_gesture_password_draw);
                    CreateGesturePasswordActivity.this.f28025d.setVisibility(4);
                }
            }, 500L);
        }
    }
}
