package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.scwang.smart.refresh.footer.classics.R$layout;
import com.scwang.smart.refresh.footer.classics.R$string;
import com.scwang.smart.refresh.footer.classics.R$styleable;

/* renamed from: com.google.android.exoplayer2.util.oq */
/* loaded from: classes3.dex */
public class C1722oq extends AbstractC1685nq<C1722oq> implements AbstractC1866sq {
    public static String OooOoo;
    public static String OooOoo0;
    public static String OooOooO;
    public static String OooOooo;
    public static String Oooo000;
    public static String Oooo00O;
    public static String Oooo00o;
    public String OooOo;
    public String OooOo0;
    public String OooOo00;
    public String OooOo0O;
    public String OooOo0o;
    public String OooOoO;
    public String OooOoO0;
    public boolean OooOoOO;

    /* renamed from: com.google.android.exoplayer2.util.oq$OooO00o */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC2047xq.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC2047xq.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC2047xq.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC2047xq.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC2047xq.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[EnumC2047xq.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[EnumC2047xq.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C1722oq(Context context) {
        this(context, null);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1866sq
    public boolean OooO0OO(boolean z) {
        if (this.OooOoOO == z) {
            return true;
        }
        this.OooOoOO = z;
        ImageView imageView = this.OooO0oo;
        if (z) {
            this.OooO0oO.setText(this.OooOoO);
            imageView.setVisibility(8);
            return true;
        }
        this.OooO0oO.setText(this.OooOo00);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1685nq, com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public int OooOOO0(@NonNull AbstractC1974vq vqVar, boolean z) {
        super.OooOOO0(vqVar, z);
        if (this.OooOoOO) {
            return 0;
        }
        this.OooO0oO.setText(z ? this.OooOo : this.OooOoO0);
        return this.OooOOOo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1473hr
    public void OooOOOo(@NonNull AbstractC1974vq vqVar, @NonNull EnumC2047xq xqVar, @NonNull EnumC2047xq xqVar2) {
        ImageView imageView = this.OooO0oo;
        if (!this.OooOoOO) {
            switch (OooO00o.OooO00o[xqVar2.ordinal()]) {
                case 1:
                    imageView.setVisibility(0);
                    break;
                case 2:
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(8);
                    this.OooO0oO.setText(this.OooOo0O);
                    return;
                case 5:
                    this.OooO0oO.setText(this.OooOo0);
                    imageView.animate().rotation(0.0f);
                    return;
                case 6:
                    this.OooO0oO.setText(this.OooOo0o);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.OooO0oO.setText(this.OooOo00);
            imageView.animate().rotation(180.0f);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1685nq, com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.OooO0o0 == C2084yq.OooO0o) {
            super.setPrimaryColors(iArr);
        }
    }

    public C1722oq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.OooOoOO = false;
        View.inflate(context, R$layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.OooO0oo = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.OooO = imageView2;
        this.OooO0oO = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, animationInterpolatorC1650mr.OooO0OO(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.OooOOOo = obtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlFinishDuration, this.OooOOOo);
        this.OooO0o0 = C2084yq.OooO[obtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.OooO0o0.OooO00o)];
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableArrow)) {
            this.OooO0oo.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.OooO0oo.getDrawable() == null) {
            C1649mq mqVar = new C1649mq();
            this.OooOO0O = mqVar;
            mqVar.OooO00o(-10066330);
            this.OooO0oo.setImageDrawable(this.OooOO0O);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableProgress)) {
            this.OooO.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.OooO.getDrawable() == null) {
            C1613lq lqVar = new C1613lq();
            this.OooOO0o = lqVar;
            lqVar.OooO00o(-10066330);
            this.OooO.setImageDrawable(this.OooOO0o);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.OooO0oO.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlTextSizeTitle, animationInterpolatorC1650mr.OooO0OO(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlPrimaryColor)) {
            super.OooOo00(obtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlAccentColor)) {
            super.OooOOoo(obtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextPulling)) {
            this.OooOo00 = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = OooOoo0;
            if (str != null) {
                this.OooOo00 = str;
            } else {
                this.OooOo00 = context.getString(R$string.srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRelease)) {
            this.OooOo0 = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = OooOoo;
            if (str2 != null) {
                this.OooOo0 = str2;
            } else {
                this.OooOo0 = context.getString(R$string.srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextLoading)) {
            this.OooOo0O = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = OooOooO;
            if (str3 != null) {
                this.OooOo0O = str3;
            } else {
                this.OooOo0O = context.getString(R$string.srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRefreshing)) {
            this.OooOo0o = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = OooOooo;
            if (str4 != null) {
                this.OooOo0o = str4;
            } else {
                this.OooOo0o = context.getString(R$string.srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFinish)) {
            this.OooOo = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = Oooo000;
            if (str5 != null) {
                this.OooOo = str5;
            } else {
                this.OooOo = context.getString(R$string.srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFailed)) {
            this.OooOoO0 = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = Oooo00O;
            if (str6 != null) {
                this.OooOoO0 = str6;
            } else {
                this.OooOoO0 = context.getString(R$string.srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextNothing)) {
            this.OooOoO = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = Oooo00o;
            if (str7 != null) {
                this.OooOoO = str7;
            } else {
                this.OooOoO = context.getString(R$string.srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.OooO0oO.setText(isInEditMode() ? this.OooOo0O : this.OooOo00);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }
}
