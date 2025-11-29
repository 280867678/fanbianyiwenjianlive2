package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.p018ui.view.headview.PKRankHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;
import p067e.p304t.p305a.p432i.C5970b0;

/* renamed from: com.slzhibo.library.ui.view.headview.PKRankHeadView */
/* loaded from: classes2.dex */
public class PKRankHeadView extends LinearLayout {

    /* renamed from: A */
    public TextView f7911A;

    /* renamed from: B */
    public ImageView f7912B;

    /* renamed from: C */
    public ImageView f7913C;

    /* renamed from: D */
    public ImageView f7914D;

    /* renamed from: E */
    public UserGradeView f7915E;

    /* renamed from: F */
    public FrameLayout f7916F;

    /* renamed from: G */
    public LinearLayout f7917G;

    /* renamed from: H */
    public TextView f7918H;

    /* renamed from: I */
    public List<AnchorEntity> f7919I;

    /* renamed from: J */
    public OnUserCardCallback f7920J;

    /* renamed from: b */
    public ImageView f7921b;

    /* renamed from: c */
    public TextView f7922c;

    /* renamed from: d */
    public LinearLayout f7923d;

    /* renamed from: e */
    public TextView f7924e;

    /* renamed from: f */
    public ImageView f7925f;

    /* renamed from: g */
    public ImageView f7926g;

    /* renamed from: h */
    public ImageView f7927h;

    /* renamed from: i */
    public UserGradeView f7928i;

    /* renamed from: j */
    public FrameLayout f7929j;

    /* renamed from: k */
    public LinearLayout f7930k;

    /* renamed from: l */
    public TextView f7931l;

    /* renamed from: m */
    public ImageView f7932m;

    /* renamed from: n */
    public TextView f7933n;

    /* renamed from: o */
    public LinearLayout f7934o;

    /* renamed from: p */
    public TextView f7935p;

    /* renamed from: q */
    public ImageView f7936q;

    /* renamed from: r */
    public ImageView f7937r;

    /* renamed from: s */
    public ImageView f7938s;

    /* renamed from: t */
    public UserGradeView f7939t;

    /* renamed from: u */
    public FrameLayout f7940u;

    /* renamed from: v */
    public LinearLayout f7941v;

    /* renamed from: w */
    public TextView f7942w;

    /* renamed from: x */
    public ImageView f7943x;

    /* renamed from: y */
    public TextView f7944y;

    /* renamed from: z */
    public LinearLayout f7945z;

    public PKRankHeadView(Context context) {
        super(context);
        m14488a(context);
    }

    /* renamed from: a */
    public final void m14488a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_pk_rank, this);
        this.f7921b = (ImageView) findViewById(R$id.iv_avatar_1);
        this.f7922c = (TextView) findViewById(R$id.tv_nick_name_1);
        this.f7923d = (LinearLayout) findViewById(R$id.ll_mystery_bg_1);
        this.f7924e = (TextView) findViewById(R$id.tv_mystery_me_1);
        this.f7925f = (ImageView) findViewById(R$id.iv_gender_1);
        this.f7928i = (UserGradeView) findViewById(R$id.grade_view_1);
        this.f7926g = (ImageView) findViewById(R$id.iv_badge_1);
        this.f7927h = (ImageView) findViewById(R$id.iv_guard_1);
        this.f7929j = (FrameLayout) findViewById(R$id.fl_sex_grade_bg_1);
        this.f7930k = (LinearLayout) findViewById(R$id.ll_grade_bg_1);
        this.f7931l = (TextView) findViewById(R$id.tv_contribution_1);
        this.f7932m = (ImageView) findViewById(R$id.iv_avatar_2);
        this.f7933n = (TextView) findViewById(R$id.tv_nick_name_2);
        this.f7934o = (LinearLayout) findViewById(R$id.ll_mystery_bg_2);
        this.f7935p = (TextView) findViewById(R$id.tv_mystery_me_2);
        this.f7936q = (ImageView) findViewById(R$id.iv_gender_2);
        this.f7939t = (UserGradeView) findViewById(R$id.grade_view_2);
        this.f7937r = (ImageView) findViewById(R$id.iv_badge_2);
        this.f7938s = (ImageView) findViewById(R$id.iv_guard_2);
        this.f7940u = (FrameLayout) findViewById(R$id.fl_sex_grade_bg_2);
        this.f7941v = (LinearLayout) findViewById(R$id.ll_grade_bg_2);
        this.f7942w = (TextView) findViewById(R$id.tv_contribution_2);
        this.f7943x = (ImageView) findViewById(R$id.iv_avatar_3);
        this.f7944y = (TextView) findViewById(R$id.tv_nick_name_3);
        this.f7945z = (LinearLayout) findViewById(R$id.ll_mystery_bg_3);
        this.f7911A = (TextView) findViewById(R$id.tv_mystery_me_3);
        this.f7912B = (ImageView) findViewById(R$id.iv_gender_3);
        this.f7915E = (UserGradeView) findViewById(R$id.grade_view_3);
        this.f7913C = (ImageView) findViewById(R$id.iv_badge_3);
        this.f7914D = (ImageView) findViewById(R$id.iv_guard_3);
        this.f7916F = (FrameLayout) findViewById(R$id.fl_sex_grade_bg_3);
        this.f7917G = (LinearLayout) findViewById(R$id.ll_grade_bg_3);
        this.f7918H = (TextView) findViewById(R$id.tv_contribution_3);
        this.f7921b.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKRankHeadView.this.m14487a(view);
            }
        });
        this.f7932m.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKRankHeadView.this.m14484b(view);
            }
        });
        this.f7943x.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKRankHeadView.this.m14483c(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m14484b(View view) {
        OnUserCardCallback mVar;
        List<AnchorEntity> list = this.f7919I;
        if (list != null && list.size() >= 2 && (mVar = this.f7920J) != null) {
            mVar.mo4233a(this.f7919I.get(1));
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m14483c(View view) {
        OnUserCardCallback mVar;
        List<AnchorEntity> list = this.f7919I;
        if (list != null && list.size() >= 3 && (mVar = this.f7920J) != null) {
            mVar.mo4233a(this.f7919I.get(2));
        }
    }

    public OnUserCardCallback getOnUserCardCallback() {
        return this.f7920J;
    }

    public void setOnUserCardCallback(OnUserCardCallback mVar) {
        this.f7920J = mVar;
    }

    public PKRankHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14488a(context);
    }

    /* renamed from: a */
    public /* synthetic */ void m14487a(View view) {
        OnUserCardCallback mVar;
        List<AnchorEntity> list = this.f7919I;
        if (list != null && list.size() >= 1 && (mVar = this.f7920J) != null) {
            mVar.mo4233a(this.f7919I.get(0));
        }
    }

    /* renamed from: a */
    public void m14485a(List<AnchorEntity> list) {
        this.f7919I = list;
        if (list == null || list.isEmpty()) {
            m14486a(this.f7921b, this.f7922c, this.f7923d, this.f7924e, this.f7925f, this.f7926g, this.f7928i, this.f7929j, this.f7930k, this.f7931l, this.f7927h, null);
            m14486a(this.f7932m, this.f7933n, this.f7934o, this.f7935p, this.f7936q, this.f7937r, this.f7939t, this.f7940u, this.f7941v, this.f7942w, this.f7938s, null);
            m14486a(this.f7943x, this.f7944y, this.f7945z, this.f7911A, this.f7912B, this.f7913C, this.f7915E, this.f7916F, this.f7917G, this.f7918H, this.f7914D, null);
        } else if (list.size() >= 3) {
            m14486a(this.f7921b, this.f7922c, this.f7923d, this.f7924e, this.f7925f, this.f7926g, this.f7928i, this.f7929j, this.f7930k, this.f7931l, this.f7927h, list.get(0));
            m14486a(this.f7932m, this.f7933n, this.f7934o, this.f7935p, this.f7936q, this.f7937r, this.f7939t, this.f7940u, this.f7941v, this.f7942w, this.f7938s, list.get(1));
            m14486a(this.f7943x, this.f7944y, this.f7945z, this.f7911A, this.f7912B, this.f7913C, this.f7915E, this.f7916F, this.f7917G, this.f7918H, this.f7914D, list.get(2));
        } else if (list.size() >= 2) {
            m14486a(this.f7921b, this.f7922c, this.f7923d, this.f7924e, this.f7925f, this.f7926g, this.f7928i, this.f7929j, this.f7930k, this.f7931l, this.f7927h, list.get(0));
            m14486a(this.f7932m, this.f7933n, this.f7934o, this.f7935p, this.f7936q, this.f7937r, this.f7939t, this.f7940u, this.f7941v, this.f7942w, this.f7938s, list.get(1));
            m14486a(this.f7943x, this.f7944y, this.f7945z, this.f7911A, this.f7912B, this.f7913C, this.f7915E, this.f7916F, this.f7917G, this.f7918H, this.f7914D, null);
        } else {
            m14486a(this.f7921b, this.f7922c, this.f7923d, this.f7924e, this.f7925f, this.f7926g, this.f7928i, this.f7929j, this.f7930k, this.f7931l, this.f7927h, list.get(0));
            m14486a(this.f7932m, this.f7933n, this.f7934o, this.f7935p, this.f7936q, this.f7937r, this.f7939t, this.f7940u, this.f7941v, this.f7942w, this.f7938s, null);
            m14486a(this.f7943x, this.f7944y, this.f7945z, this.f7911A, this.f7912B, this.f7913C, this.f7915E, this.f7916F, this.f7917G, this.f7918H, this.f7914D, null);
        }
    }

    /* renamed from: a */
    public final void m14486a(ImageView imageView, TextView textView, LinearLayout linearLayout, TextView textView2, ImageView imageView2, ImageView imageView3, UserGradeView userGradeView, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView3, ImageView imageView4, AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            imageView.setImageResource(R$drawable.fq_ic_pk_rank_sofa);
            textView.setText("-");
            frameLayout.setVisibility(4);
            textView3.setVisibility(4);
            return;
        }
        frameLayout.setVisibility(0);
        textView3.setVisibility(0);
        int i = 8;
        if (anchorEntity.isRankHideBoolean()) {
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
            if (TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                i = 0;
            }
            textView2.setVisibility(i);
            textView.setText(R$string.fq_mystery_man);
            textView3.setText(getContext().getString(R$string.fq_sl_money_reward, anchorEntity.f4623fp));
            return;
        }
        linearLayout2.setVisibility(0);
        linearLayout.setVisibility(8);
        textView.setText(C5970b0.m1622a(anchorEntity.name, 7));
        GlideUtils.loadAvatar(getContext(), imageView, anchorEntity.avatar);
        userGradeView.m16061a(anchorEntity.expGrade);
        imageView2.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        imageView3.setVisibility(AppUtils.isNobilityUser(anchorEntity.nobilityType) ? 0 : 8);
        imageView3.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(anchorEntity.nobilityType));
        if (AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType))) {
            i = 0;
        }
        imageView4.setVisibility(i);
        imageView4.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) ? R$drawable.fq_ic_live_msg_year_guard_big : R$drawable.fq_ic_live_msg_mouth_guard_big);
        textView3.setText(getContext().getString(R$string.fq_sl_money_reward, anchorEntity.f4623fp));
    }
}
