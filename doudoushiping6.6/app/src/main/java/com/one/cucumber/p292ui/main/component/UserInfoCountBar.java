package com.one.cucumber.p292ui.main.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.UserFanUpFollowBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.favo.FavorActivity;
import com.one.cucumber.p292ui.mine.AttentionListActivity;
import com.one.cucumber.p292ui.mine.MyVideoActivity;
import com.one.cucumber.p292ui.usernotification.FansListActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10724x;

/* renamed from: com.one.cucumber.ui.main.component.UserInfoCountBar */
/* loaded from: classes4.dex */
public class UserInfoCountBar extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private final TextView f32838a;

    /* renamed from: b */
    private final TextView f32839b;

    /* renamed from: c */
    private final TextView f32840c;

    /* renamed from: d */
    private final TextView f32841d;

    /* renamed from: e */
    private UserInfoBean f32842e;

    public UserInfoCountBar(Context context) {
        this(context, null);
    }

    public UserInfoCountBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UserInfoCountBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_user_info_count_bar, (ViewGroup) this, true);
        this.f32841d = (TextView) findViewById(C8607R.C8610id.tv_like_count);
        this.f32838a = (TextView) findViewById(C8607R.C8610id.tv_focus_count);
        this.f32839b = (TextView) findViewById(C8607R.C8610id.tv_fans_count);
        this.f32840c = (TextView) findViewById(C8607R.C8610id.tv_upload_count);
        findViewById(C8607R.C8610id.layout_focus).setOnClickListener(this);
        findViewById(C8607R.C8610id.layout_fans).setOnClickListener(this);
        findViewById(C8607R.C8610id.layout_upload).setOnClickListener(this);
        findViewById(C8607R.C8610id.layout_like).setOnClickListener(this);
    }

    /* renamed from: a */
    public void m39127a() {
        this.f32838a.setText("");
        this.f32839b.setText("");
        this.f32840c.setText("");
        this.f32841d.setText("");
    }

    /* renamed from: a */
    public void m39126a(UserFanUpFollowBean userFanUpFollowBean) {
        if (userFanUpFollowBean != null) {
            this.f32838a.setText(C10724x.m36001a((float) userFanUpFollowBean.getAttentionCnt()));
            this.f32839b.setText(C10724x.m36001a((float) userFanUpFollowBean.getFansCnt()));
            this.f32840c.setText(C10724x.m36001a((float) userFanUpFollowBean.getUploadCnt()));
            this.f32841d.setText(C10724x.m36001a((float) userFanUpFollowBean.getLikeCnt()));
        }
    }

    /* renamed from: a */
    public void m39125a(UserInfoBean userInfoBean) {
        this.f32842e = userInfoBean;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.layout_focus) {
            if (m39124b() && this.f32842e != null) {
                AttentionListActivity.m39100a(getContext(), this.f32842e.getMyInviteCode());
            }
        } else if (id == C8607R.C8610id.layout_fans) {
            if (m39124b() && this.f32842e != null) {
                FansListActivity.m37913a(getContext(), this.f32842e.getMyInviteCode(), C9025c.C9052b.C9055c.f29878h);
            }
        } else if (id == C8607R.C8610id.layout_upload) {
            if (m39124b()) {
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30144n);
                C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29689f);
                MyVideoActivity.m38865a(getContext());
            }
        } else if (id == C8607R.C8610id.layout_like && m39124b()) {
            C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, "我的喜欢");
            FavorActivity.m39926a(getContext());
        }
    }

    /* renamed from: b */
    private boolean m39124b() {
        if (C10537c.m36867b(getContext())) {
            return true;
        }
        C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30132b);
        C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29684a);
        return false;
    }
}
