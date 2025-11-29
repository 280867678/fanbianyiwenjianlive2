package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView */
/* loaded from: classes2.dex */
public class LotteryAnchorTopHeadView extends LinearLayout {

    /* renamed from: b */
    public Context f7858b;

    /* renamed from: c */
    public TextView f7859c;

    /* renamed from: d */
    public TextView f7860d;

    /* renamed from: e */
    public TextView f7861e;

    /* renamed from: f */
    public TextView f7862f;

    /* renamed from: g */
    public TextView f7863g;

    /* renamed from: h */
    public TextView f7864h;

    /* renamed from: i */
    public ImageView f7865i;

    /* renamed from: j */
    public ImageView f7866j;

    /* renamed from: k */
    public ImageView f7867k;

    /* renamed from: l */
    public ImageView f7868l;

    /* renamed from: m */
    public ImageView f7869m;

    /* renamed from: n */
    public ImageView f7870n;

    /* renamed from: o */
    public List<AnchorEntity> f7871o;

    /* renamed from: p */
    public AbstractC2815d f7872p;

    /* renamed from: com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2812a implements View.OnClickListener {
        public View$OnClickListenerC2812a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryAnchorTopHeadView.this.f7871o != null && !LotteryAnchorTopHeadView.this.f7871o.isEmpty() && LotteryAnchorTopHeadView.this.f7871o.size() >= 1 && LotteryAnchorTopHeadView.this.f7872p != null) {
                LotteryAnchorTopHeadView.this.f7872p.mo3438a((AnchorEntity) LotteryAnchorTopHeadView.this.f7871o.get(0));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2813b implements View.OnClickListener {
        public View$OnClickListenerC2813b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryAnchorTopHeadView.this.f7871o != null && !LotteryAnchorTopHeadView.this.f7871o.isEmpty() && LotteryAnchorTopHeadView.this.f7871o.size() >= 2 && LotteryAnchorTopHeadView.this.f7872p != null) {
                LotteryAnchorTopHeadView.this.f7872p.mo3438a((AnchorEntity) LotteryAnchorTopHeadView.this.f7871o.get(1));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2814c implements View.OnClickListener {
        public View$OnClickListenerC2814c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryAnchorTopHeadView.this.f7871o != null && !LotteryAnchorTopHeadView.this.f7871o.isEmpty() && LotteryAnchorTopHeadView.this.f7871o.size() >= 3 && LotteryAnchorTopHeadView.this.f7872p != null) {
                LotteryAnchorTopHeadView.this.f7872p.mo3438a((AnchorEntity) LotteryAnchorTopHeadView.this.f7871o.get(2));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2815d {
        /* renamed from: a */
        void mo3438a(AnchorEntity anchorEntity);
    }

    public LotteryAnchorTopHeadView(Context context) {
        this(context, null);
    }

    private AnchorEntity getEmptyItem() {
        return new AnchorEntity();
    }

    public AbstractC2815d getOnAvatarClickListener() {
        return this.f7872p;
    }

    public void setOnAvatarClickListener(AbstractC2815d dVar) {
        this.f7872p = dVar;
    }

    public LotteryAnchorTopHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m14521a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_lottery_top_anchor, this);
        this.f7859c = (TextView) findViewById(R$id.tv_anchor_name);
        this.f7860d = (TextView) findViewById(R$id.tv_anchor_name_second);
        this.f7861e = (TextView) findViewById(R$id.tv_anchor_name_third);
        this.f7862f = (TextView) findViewById(R$id.tv_contribution);
        this.f7863g = (TextView) findViewById(R$id.tv_contribution_second);
        this.f7864h = (TextView) findViewById(R$id.tv_contribution_third);
        this.f7865i = (ImageView) findViewById(R$id.iv_avatar);
        this.f7866j = (ImageView) findViewById(R$id.iv_avatar_second);
        this.f7867k = (ImageView) findViewById(R$id.iv_avatar_third);
        this.f7868l = (ImageView) findViewById(R$id.iv_label_live);
        this.f7869m = (ImageView) findViewById(R$id.iv_label_live_second);
        this.f7870n = (ImageView) findViewById(R$id.iv_label_live_third);
        this.f7865i.setOnClickListener(new View$OnClickListenerC2812a());
        this.f7866j.setOnClickListener(new View$OnClickListenerC2813b());
        this.f7867k.setOnClickListener(new View$OnClickListenerC2814c());
    }

    public LotteryAnchorTopHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7858b = context;
        m14521a();
    }

    /* renamed from: a */
    public void m14518a(List<AnchorEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.f7871o = list;
            if (list.size() >= 3) {
                m14520a(this.f7865i, this.f7859c, this.f7862f, this.f7868l, list.get(0));
                m14520a(this.f7866j, this.f7860d, this.f7863g, this.f7869m, list.get(1));
                m14520a(this.f7867k, this.f7861e, this.f7864h, this.f7870n, list.get(2));
            } else if (list.size() >= 2) {
                m14520a(this.f7865i, this.f7859c, this.f7862f, this.f7868l, list.get(0));
                m14520a(this.f7866j, this.f7860d, this.f7863g, this.f7869m, list.get(1));
                m14520a(this.f7867k, this.f7861e, this.f7864h, this.f7870n, getEmptyItem());
            } else {
                m14520a(this.f7865i, this.f7859c, this.f7862f, this.f7868l, list.get(0));
                m14520a(this.f7866j, this.f7860d, this.f7863g, this.f7869m, getEmptyItem());
                m14520a(this.f7867k, this.f7861e, this.f7864h, this.f7870n, getEmptyItem());
            }
        }
    }

    /* renamed from: a */
    public final void m14520a(ImageView imageView, TextView textView, TextView textView2, ImageView imageView2, AnchorEntity anchorEntity) {
        if (TextUtils.isEmpty(anchorEntity.avatar)) {
            imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
        } else {
            Context context = this.f7858b;
            GlideUtils.loadAvatar(context, imageView, anchorEntity.avatar, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
        }
        if (TextUtils.isEmpty(anchorEntity.nickname)) {
            textView.setText(R$string.fq_text_list_empty_waiting);
        } else {
            textView.setText(C5970b0.m1622a(anchorEntity.nickname, 5));
        }
        int i = 0;
        if (TextUtils.isEmpty(anchorEntity.count)) {
            textView2.setText("");
        } else {
            long string2long = NumberUtils.string2long(anchorEntity.count);
            if (string2long > 10000) {
                textView2.setText(this.f7858b.getString(R$string.fq_number_unit_ten_thousand, AppUtils.formatTenThousandUnit(String.valueOf(string2long))));
            } else {
                textView2.setText(this.f7858b.getString(R$string.fq_number_unit_one, NumberUtils.formatThreeNumStr(String.valueOf(string2long))));
            }
        }
        if (TextUtils.isEmpty(anchorEntity.liveStatus)) {
            imageView2.setVisibility(4);
            return;
        }
        imageView2.setImageResource(R$drawable.fq_ic_lottery_top_head_living);
        if (!AppUtils.isLiving(anchorEntity.liveStatus)) {
            i = 4;
        }
        imageView2.setVisibility(i);
    }
}
