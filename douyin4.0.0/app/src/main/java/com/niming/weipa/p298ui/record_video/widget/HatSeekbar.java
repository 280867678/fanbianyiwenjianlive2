package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.record_video.widget.HatSeekbar */
/* loaded from: classes2.dex */
public class HatSeekbar extends FrameLayout {

    /* renamed from: a */
    private FrameLayout f31875a;

    /* renamed from: b */
    private SeekBar f31876b;

    /* renamed from: c */
    private SeekBar f31877c;

    /* renamed from: d */
    private FrameLayout f31878d;

    /* renamed from: e */
    private TextView f31879e;

    /* renamed from: f */
    private int f31880f;

    /* renamed from: g */
    private int f31881g;

    /* renamed from: h */
    private int f31882h;

    /* renamed from: i */
    private AbstractC6275a f31883i;

    /* renamed from: com.niming.weipa.ui.record_video.widget.HatSeekbar$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6275a {
        /* renamed from: a */
        void m7491a(SeekBar seekBar, int i, boolean z, int i2);
    }

    public HatSeekbar(Context context) {
        this(context, null);
    }

    public HatSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public HatSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m7501a(context);
        m7500a(context, attributeSet);
    }

    /* renamed from: a */
    private void m7500a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.HatSeekbar);
        this.f31880f = obtainStyledAttributes.getInt(0, 100);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m7501a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_hat_seekbar, this);
        this.f31877c = (SeekBar) inflate.findViewById(R.id.seekbar);
        this.f31878d = (FrameLayout) inflate.findViewById(R.id.flHat);
        this.f31879e = (TextView) inflate.findViewById(R.id.tvNum);
        this.f31877c.getProgress();
        TextView textView = this.f31879e;
        textView.setText(this.f31881g + "");
        this.f31877c.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.niming.weipa.ui.record_video.widget.HatSeekbar.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                int width = HatSeekbar.this.f31877c.getWidth() - HatSeekbar.this.f31877c.getPaddingLeft();
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) HatSeekbar.this.f31878d.getLayoutParams();
                StringBuilder sb = new StringBuilder();
                sb.append("width2 * progress = ");
                int paddingRight = (width - HatSeekbar.this.f31877c.getPaddingRight()) * i;
                sb.append(paddingRight);
                L.m6439a("HatSeekbar", sb.toString());
                layoutParams.setMarginStart(paddingRight / 100);
                HatSeekbar.this.f31878d.setLayoutParams(layoutParams);
                HatSeekbar hatSeekbar = HatSeekbar.this;
                hatSeekbar.f31882h = (((hatSeekbar.f31880f - HatSeekbar.this.f31881g) * i) / 100) + HatSeekbar.this.f31881g;
                TextView textView2 = HatSeekbar.this.f31879e;
                textView2.setText(HatSeekbar.this.f31882h + "");
                if (HatSeekbar.this.f31883i != null) {
                    HatSeekbar.this.f31883i.m7491a(seekBar, i, z, HatSeekbar.this.f31882h);
                }
            }
        });
    }

    public void setMaxPrice(int i) {
        this.f31880f = i;
    }

    public void setMinPrice(int i) {
        this.f31881g = i;
        TextView textView = this.f31879e;
        textView.setText(i + "");
    }

    public int getCurrentPrice() {
        return this.f31882h;
    }

    public void setCurrentPrice(int i) {
        this.f31882h = i;
    }

    public void setOnSeekBarChangeListener(AbstractC6275a aVar) {
        this.f31883i = aVar;
    }
}
