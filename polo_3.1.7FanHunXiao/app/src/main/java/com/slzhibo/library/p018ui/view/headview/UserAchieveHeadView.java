package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.headview.UserAchieveHeadView;
import com.slzhibo.library.utils.GlideUtils;

/* renamed from: com.slzhibo.library.ui.view.headview.UserAchieveHeadView */
/* loaded from: classes2.dex */
public class UserAchieveHeadView extends LinearLayout {

    /* renamed from: b */
    public ImageView f7970b;

    /* renamed from: c */
    public TextView f7971c;

    /* renamed from: d */
    public TextView f7972d;

    /* renamed from: e */
    public TextView f7973e;

    /* renamed from: f */
    public TextView f7974f;

    /* renamed from: g */
    public LinearLayout f7975g;

    /* renamed from: h */
    public AbstractC2821a f7976h;

    /* renamed from: com.slzhibo.library.ui.view.headview.UserAchieveHeadView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2821a {
        /* renamed from: a */
        void mo14463a();

        /* renamed from: b */
        void mo14462b();
    }

    public UserAchieveHeadView(Context context) {
        super(context);
        m14467a(context);
    }

    /* renamed from: a */
    public final void m14467a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_achieve_user, this);
        this.f7970b = (ImageView) findViewById(R$id.iv_avatar);
        this.f7971c = (TextView) findViewById(R$id.tv_anchor_nickname);
        this.f7972d = (TextView) findViewById(R$id.tv_achieve_count);
        this.f7973e = (TextView) findViewById(R$id.tv_anchor_achieve);
        this.f7974f = (TextView) findViewById(R$id.tv_user_achieve);
        this.f7975g = (LinearLayout) findViewById(R$id.ll_tag_bg);
        this.f7973e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserAchieveHeadView.this.m14466a(view);
            }
        });
        this.f7974f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.e.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserAchieveHeadView.this.m14464b(view);
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m14464b(View view) {
        if (this.f7976h != null) {
            this.f7974f.setSelected(true);
            this.f7973e.setSelected(false);
            m14468a();
            this.f7976h.mo14462b();
        }
    }

    public void setOnAchieveTagClickListener(AbstractC2821a aVar) {
        this.f7976h = aVar;
    }

    public UserAchieveHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14467a(context);
    }

    /* renamed from: a */
    public /* synthetic */ void m14466a(View view) {
        if (this.f7976h != null) {
            this.f7973e.setSelected(true);
            this.f7974f.setSelected(false);
            m14468a();
            this.f7976h.mo14463a();
        }
    }

    /* renamed from: a */
    public void m14465a(boolean z, String str, String str2, String str3) {
        this.f7975g.setVisibility(z ? 0 : 8);
        this.f7971c.setText(str);
        this.f7972d.setText(Html.fromHtml(getContext().getString(R$string.fq_achieve_already_get_achieve_count, str3)));
        this.f7973e.setSelected(z);
        this.f7974f.setSelected(!z);
        GlideUtils.loadAvatar(getContext(), this.f7970b, str2, 6, ContextCompat.getColor(getContext(), R$color.fq_colorWhite));
        m14468a();
    }

    /* renamed from: a */
    public final void m14468a() {
        this.f7973e.setTextColor(ContextCompat.getColor(getContext(), this.f7973e.isSelected() ? R$color.fq_colorWhite : R$color.fq_colorWhiteTransparent_99));
        this.f7974f.setTextColor(ContextCompat.getColor(getContext(), this.f7974f.isSelected() ? R$color.fq_colorWhite : R$color.fq_colorWhiteTransparent_99));
    }
}
