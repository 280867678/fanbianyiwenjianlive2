package com.niming.weipa.ui.record_video.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.weipa.R;
import com.niming.weipa.utils.u;

/* loaded from: classes2.dex */
public class HatSeekbar extends FrameLayout {
    private FrameLayout o0;
    private SeekBar p0;
    private SeekBar q0;
    private FrameLayout r0;
    private TextView s0;
    private int t0;
    private int u0;
    private int v0;
    private b w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            int width = (HatSeekbar.this.q0.getWidth() - HatSeekbar.this.q0.getPaddingLeft()) - HatSeekbar.this.q0.getPaddingRight();
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) HatSeekbar.this.r0.getLayoutParams();
            StringBuilder sb = new StringBuilder();
            sb.append("width2 * progress = ");
            int i2 = width * i;
            sb.append(i2);
            u.a("HatSeekbar", sb.toString());
            layoutParams.setMarginStart(i2 / 100);
            HatSeekbar.this.r0.setLayoutParams(layoutParams);
            HatSeekbar hatSeekbar = HatSeekbar.this;
            hatSeekbar.v0 = (((hatSeekbar.t0 - HatSeekbar.this.u0) * i) / 100) + HatSeekbar.this.u0;
            TextView textView = HatSeekbar.this.s0;
            textView.setText(HatSeekbar.this.v0 + "");
            if (HatSeekbar.this.w0 != null) {
                HatSeekbar.this.w0.a(seekBar, i, z, HatSeekbar.this.v0);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(SeekBar seekBar, int i, boolean z, int i2);
    }

    public HatSeekbar(Context context) {
        this(context, null);
    }

    public int getCurrentPrice() {
        return this.v0;
    }

    public void setCurrentPrice(int i) {
        this.v0 = i;
    }

    public void setMaxPrice(int i) {
        this.t0 = i;
    }

    public void setMinPrice(int i) {
        this.u0 = i;
        TextView textView = this.s0;
        textView.setText(i + "");
    }

    public void setOnSeekBarChangeListener(b bVar) {
        this.w0 = bVar;
    }

    public HatSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public HatSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.HatSeekbar);
        this.t0 = obtainStyledAttributes.getInt(0, 100);
        obtainStyledAttributes.recycle();
    }

    private void a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(com.wechat.zeroone_twenty_five_0125.R.layout.layout_hat_seekbar, this);
        this.q0 = (SeekBar) inflate.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.seekbar);
        this.r0 = (FrameLayout) inflate.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.flHat);
        this.s0 = (TextView) inflate.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvNum);
        this.q0.getProgress();
        TextView textView = this.s0;
        textView.setText(this.u0 + "");
        this.q0.setOnSeekBarChangeListener(new a());
    }
}
