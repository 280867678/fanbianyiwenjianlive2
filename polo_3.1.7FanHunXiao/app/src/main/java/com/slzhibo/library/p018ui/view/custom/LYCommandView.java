package com.slzhibo.library.p018ui.view.custom;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.NumberUtils;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LYCommandView */
/* loaded from: classes2.dex */
public class LYCommandView extends RelativeLayout {

    /* renamed from: b */
    public Context f6014b;

    /* renamed from: c */
    public TextView f6015c;

    /* renamed from: d */
    public ValueAnimator f6016d;

    /* renamed from: e */
    public ProgressBar f6017e;

    /* renamed from: f */
    public boolean f6018f;

    /* renamed from: com.slzhibo.library.ui.view.custom.LYCommandView$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2304a implements View.OnClickListener {
        public View$OnClickListenerC2304a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYCommandView.this.setVisibility(8);
            LYCommandView.this.f6018f = false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYCommandView$b */
    /* loaded from: classes2.dex */
    public class C2305b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final /* synthetic */ int f6020b;

        public C2305b(int i) {
            this.f6020b = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            LYCommandView.this.f6017e.setProgress(intValue);
            if (intValue == this.f6020b) {
                LYCommandView.this.setVisibility(8);
            }
        }
    }

    public LYCommandView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m16493b() {
        m16499a();
        ProgressBar progressBar = this.f6017e;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        setVisibility(8);
    }

    public LYCommandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LYCommandView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6018f = true;
        m16497a(context);
    }

    /* renamed from: a */
    public final void m16497a(Context context) {
        this.f6014b = context;
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_ly_command_view, this);
        setBackgroundResource(R$drawable.fq_ly_command_execution_bg);
        setPadding(ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(8.0f), ConvertUtils.m10356a(10.0f), ConvertUtils.m10356a(8.0f));
        this.f6015c = (TextView) findViewById(R$id.tv_command_name);
        this.f6017e = (ProgressBar) findViewById(R$id.progressBar);
        findViewById(R$id.iv_close).setOnClickListener(new View$OnClickListenerC2304a());
    }

    /* renamed from: a */
    public void m16494a(String str, String str2) {
        setVisibility(this.f6018f ? 0 : 8);
        m16499a();
        this.f6017e.setProgress(0);
        if (TextUtils.equals("0", str)) {
            this.f6015c.setText(R$string.fq_ly_command_tips_1);
            m16498a(NumberUtils.string2int(str2) * 1000);
            return;
        }
        this.f6015c.setText(this.f6014b.getString(R$string.fq_ly_command_tips_2, String.valueOf(NumberUtils.string2int(str, 0))));
    }

    /* renamed from: a */
    public final void m16498a(int i) {
        this.f6017e.setMax(i);
        this.f6016d = ObjectAnimator.ofInt(0, i).setDuration(i);
        this.f6016d.addUpdateListener(new C2305b(i));
        this.f6016d.start();
    }

    /* renamed from: a */
    public void m16499a() {
        ValueAnimator valueAnimator = this.f6016d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f6016d.cancel();
        }
    }
}
