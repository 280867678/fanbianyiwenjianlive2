package com.slzhibo.library.p018ui.view.custom;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.custom.AnchorLiveEndView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p356d.RxTextView;
import p067e.p304t.p305a.p432i.SoftKeyBoardListener;
import p481f.p482a.p483a0.Function;

/* renamed from: com.slzhibo.library.ui.view.custom.AnchorLiveEndView */
/* loaded from: classes2.dex */
public class AnchorLiveEndView extends LinearLayout {

    /* renamed from: b */
    public final Context f5923b;

    /* renamed from: c */
    public RelativeLayout f5924c;

    /* renamed from: d */
    public TextView f5925d;

    /* renamed from: e */
    public EditText f5926e;

    /* renamed from: f */
    public long f5927f = 0;

    /* renamed from: g */
    public AbstractC2288d f5928g;

    /* renamed from: com.slzhibo.library.ui.view.custom.AnchorLiveEndView$a */
    /* loaded from: classes2.dex */
    public class C2285a extends SimpleRxObserver<Boolean> {
        public C2285a() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            AnchorLiveEndView.this.f5925d.setEnabled(bool.booleanValue());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.AnchorLiveEndView$b */
    /* loaded from: classes2.dex */
    public class C2286b implements Function<CharSequence, Boolean> {
        public C2286b(AnchorLiveEndView anchorLiveEndView) {
        }

        /* renamed from: a */
        public Boolean apply(CharSequence charSequence) throws Exception {
            return Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.AnchorLiveEndView$c */
    /* loaded from: classes2.dex */
    public class C2287c implements SoftKeyBoardListener.AbstractC6067b {
        public C2287c() {
        }

        @Override // p067e.p304t.p305a.p432i.SoftKeyBoardListener.AbstractC6067b
        /* renamed from: a */
        public void mo1087a(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) AnchorLiveEndView.this.f5924c.getLayoutParams();
            marginLayoutParams.topMargin = 0;
            AnchorLiveEndView.this.f5924c.setLayoutParams(marginLayoutParams);
        }

        @Override // p067e.p304t.p305a.p432i.SoftKeyBoardListener.AbstractC6067b
        /* renamed from: b */
        public void mo1086b(int i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) AnchorLiveEndView.this.f5924c.getLayoutParams();
            marginLayoutParams.topMargin = -((i * 2) / 3);
            AnchorLiveEndView.this.f5924c.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.AnchorLiveEndView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2288d {
        /* renamed from: a */
        void m16606a();

        /* renamed from: a */
        void m16605a(String str);
    }

    public AnchorLiveEndView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5923b = context;
        m16614a();
    }

    /* renamed from: c */
    public /* synthetic */ void m16609c(View view) {
        AbstractC2288d dVar = this.f5928g;
        if (dVar != null) {
            dVar.m16605a(this.f5926e.getText().toString().trim());
        }
    }

    public long getStartLiveTimeMillis() {
        return this.f5927f;
    }

    public void setOnLiveEndClosedListener(AbstractC2288d dVar) {
        this.f5928g = dVar;
    }

    public void setStartLiveTimeMillis(long j) {
        this.f5927f = j;
    }

    /* renamed from: a */
    public final void m16614a() {
        setOrientation(1);
        setBackground(new ColorDrawable(Color.parseColor("#CC000000")));
        LinearLayout.inflate(this.f5923b, R$layout.fq_layout_anchor_live_end_view, this);
        ImageView imageView = (ImageView) findViewById(R$id.iv_anchor_head);
        TextView textView = (TextView) findViewById(R$id.tv_live_end_text);
        TextView textView2 = (TextView) findViewById(R$id.tv_live_end_tips);
        TextView textView3 = (TextView) findViewById(R$id.tv_gold);
        TextView textView4 = (TextView) findViewById(R$id.tv_personal);
        TextView textView5 = (TextView) findViewById(R$id.tv_time);
        TextView textView6 = (TextView) findViewById(R$id.tv_nick_name);
        this.f5925d = (TextView) findViewById(R$id.tv_submit);
        this.f5926e = (EditText) findViewById(R$id.et_problem_desc);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_gender);
        ImageView imageView3 = (ImageView) findViewById(R$id.iv_badge);
        AnchorGradeView anchorGradeView = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.f5924c = (RelativeLayout) findViewById(R$id.rl_top_title_bg);
        findViewById(R$id.iv_end_back).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.m16613a(view);
            }
        });
        findViewById(R$id.tv_home).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.m16611b(view);
            }
        });
        this.f5925d.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.m16609c(view);
            }
        });
        RxTextView.m2837a(this.f5926e).m484c(new C2286b(this)).mo118a(new C2285a());
        Context context = this.f5923b;
        if (context instanceof Activity) {
            SoftKeyBoardListener.m1090a((Activity) context, new C2287c());
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16611b(View view) {
        AbstractC2288d dVar = this.f5928g;
        if (dVar != null) {
            dVar.m16606a();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16613a(View view) {
        AbstractC2288d dVar = this.f5928g;
        if (dVar != null) {
            dVar.m16606a();
        }
    }
}
