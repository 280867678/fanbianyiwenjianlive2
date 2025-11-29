package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.custom.AnchorGradeView;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;

/* renamed from: com.slzhibo.library.ui.view.headview.RankingHeadView */
/* loaded from: classes2.dex */
public class RankingHeadView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: b */
    public ImageView f7947b;

    /* renamed from: c */
    public ImageView f7948c;

    /* renamed from: d */
    public ImageView f7949d;

    /* renamed from: e */
    public TextView f7950e;

    /* renamed from: f */
    public TextView f7951f;

    /* renamed from: g */
    public UserGradeView f7952g;

    /* renamed from: h */
    public AnchorGradeView f7953h;

    /* renamed from: i */
    public ImageView f7954i;

    /* renamed from: j */
    public ImageView f7955j;

    /* renamed from: k */
    public LinearLayout f7956k;

    /* renamed from: l */
    public LinearLayout f7957l;

    /* renamed from: m */
    public TextView f7958m;

    /* renamed from: n */
    public RelativeLayout f7959n;

    /* renamed from: o */
    public List<AnchorEntity> f7960o;

    /* renamed from: p */
    public OnUserCardCallback f7961p;

    public RankingHeadView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14480a() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_head_view_ranking, this);
        this.f7947b = (ImageView) findViewById(R$id.iv_avatar);
        this.f7948c = (ImageView) findViewById(R$id.iv_gender_sex);
        this.f7949d = (ImageView) findViewById(R$id.iv_live);
        this.f7950e = (TextView) findViewById(R$id.tv_nick_name);
        this.f7951f = (TextView) findViewById(R$id.tv_num);
        this.f7952g = (UserGradeView) findViewById(R$id.grade_view);
        this.f7953h = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.f7954i = (ImageView) findViewById(R$id.iv_attention);
        this.f7955j = (ImageView) findViewById(R$id.iv_badge);
        this.f7956k = (LinearLayout) findViewById(R$id.ll_mystery_bg);
        this.f7957l = (LinearLayout) findViewById(R$id.ll_grade_bg);
        this.f7958m = (TextView) findViewById(R$id.tv_me);
        this.f7959n = (RelativeLayout) findViewById(R$id.rl_content_bg);
        this.f7947b.setOnClickListener(this);
        this.f7954i.setOnClickListener(this);
    }

    public OnUserCardCallback getOnUserCardCallback() {
        return this.f7961p;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnUserCardCallback mVar;
        OnUserCardCallback mVar2;
        if (this.f7960o != null) {
            if (view.getId() == R$id.iv_avatar) {
                if (this.f7960o.size() >= 1 && (mVar2 = this.f7961p) != null) {
                    mVar2.mo4233a(this.f7960o.get(0));
                }
            } else if (view.getId() == R$id.iv_attention && this.f7960o.size() >= 1 && (mVar = this.f7961p) != null) {
                mVar.mo4234a(view, this.f7960o.get(0));
            }
        }
    }

    public void setOnUserCardCallback(OnUserCardCallback mVar) {
        this.f7961p = mVar;
    }

    public RankingHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RankingHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14480a();
    }

    /* renamed from: a */
    public void m14478a(List<AnchorEntity> list, int i) {
        this.f7960o = list;
        if (list != null && list.size() > 0) {
            int i2 = 0;
            AnchorEntity anchorEntity = list.get(0);
            int i3 = 8;
            if (i != 5 || !anchorEntity.isRankHideBoolean()) {
                this.f7959n.setBackground(new ColorDrawable(ContextCompat.getColor(getContext(), R$color.fq_color_transparent)));
                this.f7957l.setVisibility(0);
                this.f7956k.setVisibility(4);
                GlideUtils.loadAvatar(getContext(), this.f7947b, anchorEntity.avatar);
                this.f7954i.setVisibility(i == 4 ? 0 : 4);
                this.f7954i.setSelected(anchorEntity.isAttention());
                this.f7950e.setText(anchorEntity.nickname);
                this.f7951f.setText(m14479a(i, i == 4 ? anchorEntity.income : anchorEntity.expend));
                this.f7955j.setVisibility(AppUtils.isNobilityUser(anchorEntity.nobilityType) ? 0 : 8);
                this.f7955j.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(anchorEntity.nobilityType));
                this.f7953h.setVisibility(i == 4 ? 0 : 8);
                UserGradeView userGradeView = this.f7952g;
                if (i != 4) {
                    i3 = 0;
                }
                userGradeView.setVisibility(i3);
                this.f7953h.m16615a(anchorEntity.expGrade);
                this.f7952g.m16061a(anchorEntity.expGrade);
                this.f7948c.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
                if (i == 4) {
                    ImageView imageView = this.f7949d;
                    if (!AppUtils.isLiving(anchorEntity.liveStatus)) {
                        i2 = 4;
                    }
                    imageView.setVisibility(i2);
                    GlideUtils.loadLivingGif(getContext(), this.f7949d);
                    return;
                }
                this.f7949d.setVisibility(4);
                return;
            }
            this.f7959n.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_shape_nobility_stealth_top_bg));
            this.f7956k.setVisibility(0);
            this.f7954i.setVisibility(4);
            this.f7957l.setVisibility(8);
            this.f7947b.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
            TextView textView = this.f7958m;
            if (!TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                i2 = 8;
            }
            textView.setVisibility(i2);
            this.f7950e.setText(R$string.fq_mystery_man);
            this.f7949d.setVisibility(4);
            this.f7951f.setText(m14479a(i, i == 4 ? anchorEntity.income : anchorEntity.expend));
        }
    }

    /* renamed from: a */
    public final String m14479a(int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (i == 4) {
            sb.append(getContext().getString(R$string.fq_sl_money_gain, str));
        } else {
            sb.append(getContext().getString(R$string.fq_sl_money_reward, str));
        }
        return sb.toString();
    }
}
