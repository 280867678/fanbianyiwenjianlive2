package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.scwang.smart.refresh.header.classics.R$id;
import com.scwang.smart.refresh.header.classics.R$layout;
import com.scwang.smart.refresh.header.classics.R$string;
import com.scwang.smart.refresh.header.classics.R$styleable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.pq */
/* loaded from: classes3.dex */
public class C1758pq extends AbstractC1685nq<C1758pq> implements AbstractC1901tq {
    public static String Oooo0;
    public static String Oooo00o;
    public static String Oooo0O0;
    public static String Oooo0OO;
    public static String Oooo0o;
    public static String Oooo0o0;
    public static String Oooo0oO;
    public static String Oooo0oo;
    public DateFormat OooOo;
    public Date OooOo0;
    public String OooOo00;
    public TextView OooOo0O;
    public SharedPreferences OooOo0o;
    public String OooOoO;
    public boolean OooOoO0;
    public String OooOoOO;
    public String OooOoo;
    public String OooOoo0;
    public String OooOooO;
    public String OooOooo;
    public String Oooo000;
    public String Oooo00O;

    /* renamed from: com.google.android.exoplayer2.util.pq$OooO00o */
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
                OooO00o[EnumC2047xq.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC2047xq.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC2047xq.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[EnumC2047xq.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[EnumC2047xq.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[EnumC2047xq.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public C1758pq(Context context) {
        this(context, null);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1685nq, com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1793qq
    public int OooOOO0(@NonNull AbstractC1974vq vqVar, boolean z) {
        if (z) {
            this.OooO0oO.setText(this.OooOooO);
            if (this.OooOo0 != null) {
                OooOo0O(new Date());
            }
        } else {
            this.OooO0oO.setText(this.OooOooo);
        }
        return super.OooOOO0(vqVar, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.exoplayer2.util.AbstractC1579kr, com.google.android.exoplayer2.util.AbstractC1473hr
    public void OooOOOo(@NonNull AbstractC1974vq vqVar, @NonNull EnumC2047xq xqVar, @NonNull EnumC2047xq xqVar2) {
        ImageView imageView = this.OooO0oo;
        TextView textView = this.OooOo0O;
        int i = 8;
        switch (OooO00o.OooO00o[xqVar2.ordinal()]) {
            case 1:
                if (this.OooOoO0) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.OooO0oO.setText(this.OooOoOO);
                imageView.setVisibility(8);
                return;
            case 5:
                this.OooO0oO.setText(this.OooOoo);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.OooO0oO.setText(this.Oooo00O);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                if (this.OooOoO0) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.OooO0oO.setText(this.OooOoo0);
                return;
            default:
                return;
        }
        this.OooO0oO.setText(this.OooOoO);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: OooOo0 */
    public C1758pq OooOOoo(@ColorInt int i) {
        this.OooOo0O.setTextColor((16777215 & i) | (-872415232));
        super.OooOOoo(i);
        return this;
    }

    public C1758pq OooOo0O(Date date) {
        this.OooOo0 = date;
        this.OooOo0O.setText(this.OooOo.format(date));
        if (this.OooOo0o != null && !isInEditMode()) {
            this.OooOo0o.edit().putLong(this.OooOo00, date.getTime()).apply();
        }
        return this;
    }

    public C1758pq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        FragmentManager supportFragmentManager;
        this.OooOo00 = "LAST_UPDATE_TIME";
        this.OooOoO0 = true;
        View.inflate(context, R$layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.OooO0oo = imageView;
        TextView textView = (TextView) findViewById(R$id.srl_classics_update);
        this.OooOo0O = textView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.OooO = imageView2;
        this.OooO0oO = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextTimeMarginTop, animationInterpolatorC1650mr.OooO0OO(0.0f));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlDrawableMarginRight, animationInterpolatorC1650mr.OooO0OO(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.OooOOOo = obtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlFinishDuration, this.OooOOOo);
        this.OooOoO0 = obtainStyledAttributes.getBoolean(R$styleable.ClassicsHeader_srlEnableLastTime, this.OooOoO0);
        this.OooO0o0 = C2084yq.OooO[obtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.OooO0o0.OooO00o)];
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableArrow)) {
            this.OooO0oo.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.OooO0oo.getDrawable() == null) {
            C1649mq mqVar = new C1649mq();
            this.OooOO0O = mqVar;
            mqVar.OooO00o(-10066330);
            this.OooO0oo.setImageDrawable(this.OooOO0O);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableProgress)) {
            this.OooO.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.OooO.getDrawable() == null) {
            C1613lq lqVar = new C1613lq();
            this.OooOO0o = lqVar;
            lqVar.OooO00o(-10066330);
            this.OooO.setImageDrawable(this.OooOO0o);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.OooO0oO.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTitle, animationInterpolatorC1650mr.OooO0OO(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTime)) {
            this.OooOo0O.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTime, animationInterpolatorC1650mr.OooO0OO(12.0f)));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlPrimaryColor)) {
            super.OooOo00(obtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlAccentColor)) {
            OooOOoo(obtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextPulling)) {
            this.OooOoO = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = Oooo00o;
            if (str != null) {
                this.OooOoO = str;
            } else {
                this.OooOoO = context.getString(R$string.srl_header_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextLoading)) {
            this.OooOoo0 = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = Oooo0O0;
            if (str2 != null) {
                this.OooOoo0 = str2;
            } else {
                this.OooOoo0 = context.getString(R$string.srl_header_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRelease)) {
            this.OooOoo = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = Oooo0OO;
            if (str3 != null) {
                this.OooOoo = str3;
            } else {
                this.OooOoo = context.getString(R$string.srl_header_release);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFinish)) {
            this.OooOooO = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = Oooo0o0;
            if (str4 != null) {
                this.OooOooO = str4;
            } else {
                this.OooOooO = context.getString(R$string.srl_header_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFailed)) {
            this.OooOooo = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = Oooo0o;
            if (str5 != null) {
                this.OooOooo = str5;
            } else {
                this.OooOooo = context.getString(R$string.srl_header_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSecondary)) {
            this.Oooo00O = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = Oooo0oo;
            if (str6 != null) {
                this.Oooo00O = str6;
            } else {
                this.Oooo00O = context.getString(R$string.srl_header_secondary);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRefreshing)) {
            this.OooOoOO = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = Oooo0;
            if (str7 != null) {
                this.OooOoOO = str7;
            } else {
                this.OooOoOO = context.getString(R$string.srl_header_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextUpdate)) {
            this.Oooo000 = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = Oooo0oO;
            if (str8 != null) {
                this.Oooo000 = str8;
            } else {
                this.Oooo000 = context.getString(R$string.srl_header_update);
            }
        }
        this.OooOo = new SimpleDateFormat(this.Oooo000, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.OooOoO0 ? 0 : 8);
        this.OooO0oO.setText(isInEditMode() ? this.OooOoOO : this.OooOoO);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                OooOo0O(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.OooOo00 += context.getClass().getName();
        this.OooOo0o = context.getSharedPreferences("ClassicsHeader", 0);
        OooOo0O(new Date(this.OooOo0o.getLong(this.OooOo00, System.currentTimeMillis())));
    }
}
