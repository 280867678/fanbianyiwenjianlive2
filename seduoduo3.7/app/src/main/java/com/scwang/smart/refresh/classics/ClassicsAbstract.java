package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.scwang.smart.drawable.PaintDrawable;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.C4599R;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract> extends SimpleComponent implements RefreshComponent {

    /* renamed from: d */
    public static final int f32599d = C4599R.C4600id.srl_classics_title;

    /* renamed from: e */
    public static final int f32600e = C4599R.C4600id.srl_classics_arrow;

    /* renamed from: f */
    public static final int f32601f = C4599R.C4600id.srl_classics_progress;

    /* renamed from: g */
    public TextView f32602g;

    /* renamed from: h */
    public ImageView f32603h;

    /* renamed from: i */
    public ImageView f32604i;

    /* renamed from: j */
    public RefreshKernel f32605j;

    /* renamed from: k */
    public PaintDrawable f32606k;

    /* renamed from: l */
    public PaintDrawable f32607l;

    /* renamed from: m */
    public boolean f32608m;

    /* renamed from: n */
    public boolean f32609n;

    /* renamed from: o */
    public int f32610o;

    /* renamed from: p */
    public int f32611p = TbsListener.ErrorCode.INFO_CODE_MINIQB;

    /* renamed from: q */
    public int f32612q = 20;

    /* renamed from: r */
    public int f32613r = 20;

    /* renamed from: s */
    public int f32614s = 0;

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32883b = SpinnerStyle.f32870a;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public void mo8499a(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.f32605j = refreshKernel;
        this.f32605j.mo8515a(this, this.f32610o);
    }

    /* renamed from: b */
    public T m8583b() {
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: b */
    public void mo8494b(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        mo8498a(refreshLayout, i, i2);
    }

    /* renamed from: c */
    public T m8581c(@ColorInt int i) {
        this.f32609n = true;
        this.f32610o = i;
        RefreshKernel refreshKernel = this.f32605j;
        if (refreshKernel != null) {
            refreshKernel.mo8515a(this, i);
        }
        return m8583b();
    }

    /* renamed from: d */
    public T m8580d(@ColorRes int i) {
        m8581c(ContextCompat.m40149a(getContext(), i));
        return m8583b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f32603h;
        ImageView imageView2 = this.f32604i;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Drawable drawable = this.f32604i.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f32614s == 0) {
            this.f32612q = getPaddingTop();
            this.f32613r = getPaddingBottom();
            if (this.f32612q == 0 || this.f32613r == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i3 = this.f32612q;
                if (i3 == 0) {
                    i3 = SmartUtil.m8480a(20.0f);
                }
                this.f32612q = i3;
                int i4 = this.f32613r;
                if (i4 == 0) {
                    i4 = SmartUtil.m8480a(20.0f);
                }
                this.f32613r = i4;
                setPadding(paddingLeft, this.f32612q, paddingRight, this.f32613r);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f32614s;
            if (size < i5) {
                int i6 = (size - i5) / 2;
                setPadding(getPaddingLeft(), i6, getPaddingRight(), i6);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f32612q, getPaddingRight(), this.f32613r);
        }
        super.onMeasure(i, i2);
        if (this.f32614s == 0) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                int measuredHeight = getChildAt(i7).getMeasuredHeight();
                if (this.f32614s < measuredHeight) {
                    this.f32614s = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f32609n) {
                m8581c(iArr[0]);
                this.f32609n = false;
            }
            if (!this.f32608m) {
                if (iArr.length > 1) {
                    mo8579a(iArr[1]);
                }
                this.f32608m = false;
            }
        }
    }

    /* renamed from: b */
    public T m8582b(@ColorRes int i) {
        mo8579a(ContextCompat.m40149a(getContext(), i));
        return m8583b();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public void mo8498a(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        ImageView imageView = this.f32604i;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Drawable drawable = this.f32604i.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public int mo8497a(@NonNull RefreshLayout refreshLayout, boolean z) {
        ImageView imageView = this.f32604i;
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.f32611p;
    }

    /* renamed from: a */
    public T mo8579a(@ColorInt int i) {
        this.f32608m = true;
        this.f32602g.setTextColor(i);
        PaintDrawable paintDrawable = this.f32606k;
        if (paintDrawable != null) {
            paintDrawable.m8584a(i);
            this.f32603h.invalidateDrawable(this.f32606k);
        }
        PaintDrawable paintDrawable2 = this.f32607l;
        if (paintDrawable2 != null) {
            paintDrawable2.m8584a(i);
            this.f32604i.invalidateDrawable(this.f32607l);
        }
        return m8583b();
    }
}
