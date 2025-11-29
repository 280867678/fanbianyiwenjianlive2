package com.one.cucumber.p292ui.main.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import java.util.Locale;

/* renamed from: com.one.cucumber.ui.main.component.PlayLimitCountBar */
/* loaded from: classes4.dex */
public class PlayLimitCountBar extends ConstraintLayout implements View.OnClickListener {

    /* renamed from: j */
    private final TextView f32834j;

    /* renamed from: k */
    private final TextView f32835k;

    /* renamed from: l */
    private final ImageView f32836l;

    /* renamed from: m */
    private boolean f32837m;

    public PlayLimitCountBar(Context context) {
        this(context, null);
    }

    public PlayLimitCountBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayLimitCountBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_play_limit_count_bar, (ViewGroup) this, true);
        this.f32834j = (TextView) findViewById(C8607R.C8610id.tv_limit_count);
        this.f32835k = (TextView) findViewById(C8607R.C8610id.tv_label);
        this.f32836l = (ImageView) findViewById(C8607R.C8610id.iv_logo);
        findViewById(C8607R.C8610id.fl_root_zone).setOnClickListener(this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.PlayLimitCountBar);
            setVideoType(obtainStyledAttributes.getBoolean(C8607R.styleable.PlayLimitCountBar_longVideo, true));
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public void m39128b() {
        this.f32834j.setText(C8607R.string.view_count_zero);
    }

    public void setVideoType(boolean z) {
        this.f32837m = z;
        if (z) {
            this.f32835k.setText(C8607R.string.long_video);
            this.f32836l.setImageResource(C8607R.C8609drawable.long_video);
            return;
        }
        this.f32835k.setText(C8607R.string.short_video);
        this.f32836l.setImageResource(C8607R.C8609drawable.short_video);
    }

    /* renamed from: a */
    public void m39129a(UserInfoBean userInfoBean) {
        if (userInfoBean != null) {
            if ((userInfoBean.getIsFree() == 1 && C8942a.m41301a()) || userInfoBean.getExpiredDays() > 0 || userInfoBean.getDailyViewNum() >= 999 || userInfoBean.getDailyViewShortNum() >= 999) {
                this.f32834j.setText(C8607R.string.unlimited);
            } else if (this.f32837m) {
                this.f32834j.setText(String.format(Locale.CHINESE, "%d/%d", Integer.valueOf(userInfoBean.getLeftViewNum()), Integer.valueOf(userInfoBean.getDailyViewNum())));
            } else {
                this.f32834j.setText(String.format(Locale.CHINESE, "%d/%d", Integer.valueOf(userInfoBean.getLeftViewShortNum()), Integer.valueOf(userInfoBean.getDailyViewShortNum())));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.fl_root_zone) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29687d);
            C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b, C9025c.C9102z.C9119q.f30222b);
            C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9111i.f30147q);
            C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, "VIP");
            VipRechargeActivity.m38389a(getContext());
        }
    }
}
