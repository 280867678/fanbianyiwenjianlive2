package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.utils.AppUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.UserNickNameGradeView */
/* loaded from: classes2.dex */
public class UserNickNameGradeView extends LinearLayout {

    /* renamed from: b */
    public Context f6437b;

    /* renamed from: c */
    public TextView f6438c;

    /* renamed from: d */
    public UserGradeView f6439d;

    /* renamed from: e */
    public AnchorGradeView f6440e;

    /* renamed from: f */
    public ImageView f6441f;

    /* renamed from: g */
    public ImageView f6442g;

    public UserNickNameGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6437b = context;
        m16059a();
    }

    /* renamed from: a */
    public final void m16059a() {
        LinearLayout.inflate(this.f6437b, R$layout.fq_layout_user_nickname_grade, this);
        this.f6438c = (TextView) findViewById(R$id.tv_nick_name);
        this.f6439d = (UserGradeView) findViewById(R$id.grade_view);
        this.f6440e = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.f6441f = (ImageView) findViewById(R$id.iv_gender);
        this.f6442g = (ImageView) findViewById(R$id.iv_badge);
    }

    /* renamed from: b */
    public void m16054b(String str, @ColorRes int i, String str2, String str3, int i2) {
        this.f6438c.setTextColor(ContextCompat.getColor(this.f6437b, i));
        this.f6442g.setVisibility(AppUtils.isNobilityUser(i2) ? 0 : 8);
        this.f6442g.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i2));
        m16053b(str, str2, str3);
    }

    /* renamed from: b */
    public void m16053b(String str, String str2, String str3) {
        this.f6439d.setVisibility(0);
        this.f6440e.setVisibility(8);
        this.f6438c.setText(AppUtils.formatUserNickName(str));
        if (AppUtils.getGenderRes(str2) != -1) {
            this.f6441f.setImageResource(AppUtils.getGenderRes(str2));
        }
        this.f6439d.m16061a(str3);
    }

    /* renamed from: a */
    public void m16057a(String str, @ColorRes int i, String str2, String str3) {
        m16054b(str, i, str2, str3, -1);
    }

    /* renamed from: a */
    public void m16056a(String str, @ColorRes int i, String str2, String str3, int i2) {
        this.f6438c.setTextColor(ContextCompat.getColor(this.f6437b, i));
        this.f6442g.setVisibility(AppUtils.isNobilityUser(i2) ? 0 : 8);
        this.f6442g.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i2));
        m16055a(str, str2, str3);
    }

    /* renamed from: a */
    public void m16055a(String str, String str2, String str3) {
        this.f6439d.setVisibility(8);
        this.f6440e.setVisibility(0);
        this.f6438c.setText(AppUtils.formatUserNickName(str));
        if (AppUtils.getGenderRes(str2) != -1) {
            this.f6441f.setImageResource(AppUtils.getGenderRes(str2));
        }
        this.f6440e.m16615a(str3);
    }

    /* renamed from: a */
    public void m16058a(SpannableString spannableString, String str, String str2, int i) {
        int i2 = 8;
        this.f6439d.setVisibility(8);
        ImageView imageView = this.f6442g;
        if (AppUtils.isNobilityUser(i)) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        this.f6442g.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i));
        this.f6440e.setVisibility(0);
        this.f6438c.setText(spannableString);
        if (AppUtils.getGenderRes(str) != -1) {
            this.f6441f.setImageResource(AppUtils.getGenderRes(str));
        }
        this.f6440e.m16615a(str2);
    }
}
