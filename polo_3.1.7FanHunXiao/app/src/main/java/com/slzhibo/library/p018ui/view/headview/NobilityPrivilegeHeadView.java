package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.p018ui.activity.noble.NobleHiddenInRankListActivity;
import com.slzhibo.library.p018ui.activity.noble.NobleRecommendActivity;
import com.slzhibo.library.p018ui.view.headview.NobilityPrivilegeHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.view.headview.NobilityPrivilegeHeadView */
/* loaded from: classes2.dex */
public class NobilityPrivilegeHeadView extends RelativeLayout {

    /* renamed from: b */
    public ImageView f7890b;

    /* renamed from: c */
    public ImageView f7891c;

    /* renamed from: d */
    public ImageView f7892d;

    /* renamed from: e */
    public TextView f7893e;

    /* renamed from: f */
    public TextView f7894f;

    /* renamed from: g */
    public TextView f7895g;

    /* renamed from: h */
    public TextView f7896h;

    /* renamed from: i */
    public FrameLayout f7897i;

    /* renamed from: j */
    public CheckBox f7898j;

    /* renamed from: k */
    public View f7899k;

    /* renamed from: l */
    public View f7900l;

    /* renamed from: m */
    public LinearLayout f7901m;

    /* renamed from: n */
    public LinearLayout f7902n;

    /* renamed from: o */
    public LinearLayout f7903o;

    /* renamed from: p */
    public LinearLayout f7904p;

    /* renamed from: q */
    public Context f7905q;

    /* renamed from: r */
    public String f7906r;

    /* renamed from: s */
    public String f7907s;

    /* renamed from: t */
    public boolean f7908t;

    /* renamed from: u */
    public AbstractC2818a f7909u;

    /* renamed from: com.slzhibo.library.ui.view.headview.NobilityPrivilegeHeadView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2818a {
        /* renamed from: a */
        void mo4305a(boolean z);
    }

    public NobilityPrivilegeHeadView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14500a() {
        this.f7902n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.m14499a(view);
            }
        });
        this.f7903o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.m14495b(view);
            }
        });
        this.f7898j.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.m14493c(view);
            }
        });
    }

    /* renamed from: b */
    public final void m14496b() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_head_view_nobility_privilege, this);
        this.f7890b = (ImageView) findViewById(R$id.iv_top_bg);
        this.f7891c = (ImageView) findViewById(R$id.iv_top_badge);
        this.f7892d = (ImageView) findViewById(R$id.iv_avatar);
        this.f7893e = (TextView) findViewById(R$id.tv_badge_name);
        this.f7894f = (TextView) findViewById(R$id.tv_nick_name);
        this.f7895g = (TextView) findViewById(R$id.tv_end_time);
        this.f7897i = (FrameLayout) findViewById(R$id.fl_avatar_bg);
        this.f7896h = (TextView) findViewById(R$id.tv_lave);
        this.f7899k = findViewById(R$id.v_divider_2);
        this.f7900l = findViewById(R$id.v_divider_3);
        this.f7901m = (LinearLayout) findViewById(R$id.ll_tips_bg_1);
        this.f7902n = (LinearLayout) findViewById(R$id.ll_noble_rank_hidden);
        this.f7903o = (LinearLayout) findViewById(R$id.ll_noble_recommend);
        this.f7904p = (LinearLayout) findViewById(R$id.ll_setting_bg);
        this.f7898j = (CheckBox) findViewById(R$id.cb_box);
        findViewById(R$id.tv_renewal_fee).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.m14491d(view);
            }
        });
        m14500a();
    }

    /* renamed from: c */
    public /* synthetic */ void m14493c(View view) {
        AbstractC2818a aVar = this.f7909u;
        if (aVar != null) {
            aVar.mo4305a(this.f7898j.isChecked());
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m14491d(View view) {
        AppUtils.toNobilityOpenActivity(this.f7905q, null);
    }

    public AbstractC2818a getOnEnterHideListener() {
        return this.f7909u;
    }

    public void setOnEnterHideListener(AbstractC2818a aVar) {
        this.f7909u = aVar;
    }

    public NobilityPrivilegeHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7905q = context;
        m14496b();
    }

    /* renamed from: d */
    public void m14492d() {
        this.f7898j.toggle();
    }

    /* renamed from: c */
    public boolean m14494c() {
        return this.f7898j.isChecked();
    }

    /* renamed from: a */
    public /* synthetic */ void m14499a(View view) {
        Intent intent = new Intent(this.f7905q, NobleHiddenInRankListActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, this.f7908t);
        this.f7905q.startActivity(intent);
    }

    /* renamed from: a */
    public void m14498a(MyNobilityEntity myNobilityEntity) {
        this.f7908t = myNobilityEntity.isRankHideBoolean();
        this.f7906r = myNobilityEntity.recommendNumber;
        this.f7907s = myNobilityEntity.endTime;
        int string2int = NumberUtils.string2int(myNobilityEntity.nobilityType);
        this.f7890b.setImageResource(AppUtils.getNobilityCardBgDrawableRes(string2int));
        this.f7897i.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(string2int));
        this.f7891c.setImageResource(AppUtils.getNobilityBadgeDrawableRes(string2int));
        this.f7894f.setText(UserInfoManager.getInstance().getUserNickname());
        this.f7893e.setText(AppUtils.getNobilityBadgeName(this.f7905q, string2int));
        this.f7895g.setText(this.f7905q.getString(R$string.fq_nobility_expire_date, m14497a(myNobilityEntity.endTime)));
        GlideUtils.loadAvatar(getContext(), this.f7892d, UserInfoManager.getInstance().getAvatar(), R$drawable.fq_ic_placeholder_avatar);
        this.f7898j.setChecked(myNobilityEntity.isEnterHideBoolean());
        this.f7896h.setText(this.f7905q.getString(R$string.fq_nobility_top_live_lave, myNobilityEntity.recommendNumber));
        if (string2int == 1 || string2int == 2 || string2int == 3 || string2int == 4) {
            this.f7904p.setVisibility(8);
            return;
        }
        this.f7904p.setVisibility(0);
        if (string2int == 5) {
            this.f7901m.setVisibility(0);
        } else if (string2int == 6) {
            this.f7901m.setVisibility(0);
            this.f7902n.setVisibility(0);
            this.f7899k.setVisibility(0);
        } else if (string2int == 7) {
            this.f7901m.setVisibility(0);
            this.f7902n.setVisibility(0);
            this.f7903o.setVisibility(0);
            this.f7899k.setVisibility(0);
            this.f7900l.setVisibility(0);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m14495b(View view) {
        Intent intent = new Intent(this.f7905q, NobleRecommendActivity.class);
        intent.putExtra("recommend_number", this.f7906r);
        intent.putExtra("recommend_end_time", this.f7907s);
        this.f7905q.startActivity(intent);
    }

    /* renamed from: a */
    public final String m14497a(String str) {
        return C5991i.m1479c(str, "yyyy-MM-dd");
    }
}
