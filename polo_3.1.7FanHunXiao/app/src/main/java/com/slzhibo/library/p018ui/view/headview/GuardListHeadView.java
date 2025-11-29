package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.headview.GuardListHeadView */
/* loaded from: classes2.dex */
public class GuardListHeadView extends LinearLayout {

    /* renamed from: b */
    public Context f7806b;

    /* renamed from: c */
    public ImageView f7807c;

    /* renamed from: d */
    public ImageView f7808d;

    /* renamed from: e */
    public TextView f7809e;

    /* renamed from: f */
    public TextView f7810f;

    /* renamed from: g */
    public UserGradeView f7811g;

    public GuardListHeadView(Context context) {
        super(context);
        m14555a(context);
    }

    /* renamed from: a */
    public final void m14555a(Context context) {
        this.f7806b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_guard_list, this);
        this.f7807c = (ImageView) findViewById(R$id.iv_avatar);
        this.f7809e = (TextView) findViewById(R$id.tv_name);
        this.f7810f = (TextView) findViewById(R$id.tv_money);
        this.f7808d = (ImageView) findViewById(R$id.iv_gender);
        this.f7811g = (UserGradeView) findViewById(R$id.user_grade);
    }

    public GuardListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14555a(context);
    }

    /* renamed from: a */
    public void m14554a(List<AnchorEntity> list) {
        if (list != null && list.size() > 0) {
            AnchorEntity anchorEntity = list.get(0);
            if (NumberUtils.string2int(anchorEntity.contribution, 0) == 0) {
                this.f7809e.setTextColor(ContextCompat.getColor(this.f7806b, R$color.fq_text_gray));
                this.f7809e.setText(R$string.fq_text_list_empty_waiting);
                this.f7807c.setImageResource(R$drawable.fq_ic_guard_sofa);
                this.f7810f.setText("");
                this.f7808d.setVisibility(4);
                this.f7811g.setVisibility(4);
                return;
            }
            this.f7808d.setVisibility(0);
            this.f7811g.setVisibility(0);
            this.f7809e.setTextColor(ContextCompat.getColor(this.f7806b, R$color.fq_text_black));
            GlideUtils.loadAvatar(this.f7806b, this.f7807c, anchorEntity.avatar, R$drawable.fq_ic_placeholder_avatar);
            this.f7809e.setText(anchorEntity.nickname);
            this.f7808d.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
            this.f7810f.setText(this.f7806b.getString(R$string.fq_sl_money_reward, anchorEntity.contribution));
            this.f7811g.m16061a(anchorEntity.expGrade);
        }
    }
}
