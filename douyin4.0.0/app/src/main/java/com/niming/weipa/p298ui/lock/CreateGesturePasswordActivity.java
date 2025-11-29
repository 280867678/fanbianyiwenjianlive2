package com.niming.weipa.p298ui.lock;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p298ui.lock.widget.gesture.GestureLockDisplayView;
import com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.lock.CreateGesturePasswordActivity */
/* loaded from: classes2.dex */
public class CreateGesturePasswordActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    private GestureLockLayout f31033a;

    /* renamed from: b */
    private GestureLockDisplayView f31034b;

    /* renamed from: c */
    private TextView f31035c;

    /* renamed from: d */
    private TextView f31036d;

    /* renamed from: e */
    private Handler f31037e = new Handler();

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.hp_activity_create_gesture_password;
    }

    /* renamed from: a */
    public static void m8749a(Activity activity) {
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
        this.f31033a = (GestureLockLayout) findViewById(R.id.l_gesture_view);
        this.f31034b = (GestureLockDisplayView) findViewById(R.id.l_display_view);
        this.f31035c = (TextView) findViewById(R.id.tv_setting_hint);
        this.f31036d = (TextView) findViewById(R.id.tv_replay);
        this.f31036d.setOnClickListener(this);
        this.f31034b.setDotCount(3);
        this.f31034b.setDotSelectedColor(ContextCompat.m39724c(this.activity, R.color.color_bright_blue));
        this.f31034b.setDotUnSelectedColor(ContextCompat.m39724c(this.activity, R.color.color_bright_blue));
        this.f31033a.setDotCount(3);
        this.f31033a.setMinCount(4);
        this.f31033a.setMode(0);
        this.f31035c.setText(R.string.be_gesture_password_draw);
        this.f31036d.setVisibility(4);
        m8750a();
    }

    /* renamed from: a */
    private void m8750a() {
        this.f31033a.setOnLockResetListener(new GestureLockLayout.AbstractC5926a() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.2
            @Override // com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout.AbstractC5926a
            /* renamed from: a */
            public void mo8709a(int i, int i2) {
                CreateGesturePasswordActivity.this.f31035c.setText(String.format(CreateGesturePasswordActivity.this.getString(R.string.be_gesture_password_limit_count), Integer.valueOf(i2)));
                CreateGesturePasswordActivity.this.m8745c();
            }

            @Override // com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout.AbstractC5926a
            /* renamed from: a */
            public void mo8708a(List<Integer> list) {
                CreateGesturePasswordActivity.this.f31035c.setText(R.string.be_gesture_password_sure);
                CreateGesturePasswordActivity.this.f31034b.setAnswer(list);
                CreateGesturePasswordActivity.this.f31036d.setVisibility(0);
                CreateGesturePasswordActivity.this.m8745c();
            }

            @Override // com.niming.weipa.p298ui.lock.widget.gesture.GestureLockLayout.AbstractC5926a
            /* renamed from: a */
            public void mo8707a(boolean z, List<Integer> list) {
                if (z) {
                    CreateGesturePasswordActivity.this.f31034b.setAnswer(list);
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29093k, list);
                    CreateGesturePasswordActivity.this.setResult(-1);
                    CreateGesturePasswordActivity.this.finish();
                    return;
                }
                CreateGesturePasswordActivity.this.f31034b.setAnswer(list);
                CreateGesturePasswordActivity.this.f31035c.setText(R.string.be_gesture_password_again);
                CreateGesturePasswordActivity.this.m8747b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8747b() {
        this.f31037e.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.3
            @Override // java.lang.Runnable
            public void run() {
                CreateGesturePasswordActivity.this.f31033a.m8725a();
                CreateGesturePasswordActivity.this.f31034b.setAnswer(new ArrayList());
                CreateGesturePasswordActivity.this.f31035c.setText(R.string.be_gesture_password_sure);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8745c() {
        this.f31037e.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.4
            @Override // java.lang.Runnable
            public void run() {
                CreateGesturePasswordActivity.this.f31033a.m8725a();
                CreateGesturePasswordActivity.this.f31034b.setAnswer(new ArrayList());
            }
        }, 500L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_replay) {
            this.f31037e.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.lock.CreateGesturePasswordActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    CreateGesturePasswordActivity.this.f31033a.m8725a();
                    CreateGesturePasswordActivity.this.f31033a.setAnswer(new int[0]);
                    CreateGesturePasswordActivity.this.f31034b.setAnswer(new ArrayList());
                    CreateGesturePasswordActivity.this.f31035c.setText(R.string.be_gesture_password_draw);
                    CreateGesturePasswordActivity.this.f31036d.setVisibility(4);
                }
            }, 500L);
        }
    }
}
