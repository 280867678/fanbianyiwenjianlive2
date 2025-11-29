package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.custom.YYLikeSeatView;
import com.slzhibo.library.p018ui.view.widget.progress.YYLikeSeatProgressView;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.YYLikeSeatView */
/* loaded from: classes2.dex */
public class YYLikeSeatView extends RelativeLayout {

    /* renamed from: b */
    public YYLikeSeatProgressView f6443b;

    /* renamed from: c */
    public TextView f6444c;

    /* renamed from: d */
    public boolean f6445d;

    /* renamed from: com.slzhibo.library.ui.view.custom.YYLikeSeatView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2388a {
        /* renamed from: a */
        void mo16046a(boolean z, String str);

        void onFinish();
    }

    public YYLikeSeatView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m16052a() {
        this.f6443b.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YYLikeSeatView.this.m16051a(view);
            }
        });
    }

    /* renamed from: b */
    public final void m16049b() {
        RelativeLayout.inflate(getContext(), R$layout.fq_yy_like_seat_view, this);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_achieve_bg_shape_white_round_corner));
        setPadding(ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(10.0f));
        this.f6444c = (TextView) findViewById(R$id.tv_name);
        this.f6443b = (YYLikeSeatProgressView) findViewById(R$id.progress);
    }

    /* renamed from: c */
    public void m16048c() {
        this.f6443b.m13404b();
    }

    /* renamed from: d */
    public void m16047d() {
        this.f6443b.m13405a(true);
    }

    public void setLikeCount(String str) {
        this.f6443b.setCurrentText(getResources().getString(R$string.fq_yy_click_like, str));
    }

    public void setListener(AbstractC2388a aVar) {
        this.f6443b.setListener(aVar);
    }

    public void setTargetName(String str) {
        this.f6444c.setText(getResources().getString(R$string.fq_yy_send_like, str));
    }

    public void setUserId(String str) {
        this.f6443b.setUserId(str);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f6443b.setVisibility(i);
    }

    public YYLikeSeatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public /* synthetic */ void m16051a(View view) {
        if (!this.f6445d) {
            this.f6443b.m13405a(false);
        }
    }

    public YYLikeSeatView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m16049b();
        m16052a();
    }

    /* renamed from: a */
    public void m16050a(boolean z) {
        this.f6445d = z;
    }
}
