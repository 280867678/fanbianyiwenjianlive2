package com.smartcity.commonbase.widget.pagestatus;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;

/* renamed from: com.smartcity.commonbase.widget.pagestatus.b */
/* loaded from: classes2.dex */
public class Builder {

    /* renamed from: B */
    private View f34291B;
    @DrawableRes

    /* renamed from: k */
    private int f34303k;
    @DrawableRes

    /* renamed from: l */
    private int f34304l;
    @DrawableRes

    /* renamed from: m */
    private int f34305m;
    @DrawableRes

    /* renamed from: n */
    private int f34306n;
    @DrawableRes

    /* renamed from: o */
    private int f34307o;
    @LayoutRes

    /* renamed from: p */
    private int f34308p;
    @LayoutRes

    /* renamed from: q */
    private int f34309q;
    @LayoutRes

    /* renamed from: r */
    private int f34310r;
    @LayoutRes

    /* renamed from: s */
    private int f34311s;
    @LayoutRes

    /* renamed from: t */
    private int f34312t;

    /* renamed from: u */
    private View f34313u;

    /* renamed from: v */
    private View f34314v;

    /* renamed from: w */
    private View f34315w;

    /* renamed from: x */
    private View f34316x;

    /* renamed from: y */
    private View f34317y;

    /* renamed from: z */
    private Context f34318z;
    @ColorInt

    /* renamed from: a */
    private int f34293a = 0;
    @ColorInt

    /* renamed from: b */
    private Integer f34294b = null;
    @DimenRes

    /* renamed from: c */
    private int f34295c = 16;

    /* renamed from: d */
    private CharSequence f34296d = "加载失败~点击重试";

    /* renamed from: e */
    private CharSequence f34297e = "加载失败~";

    /* renamed from: f */
    private CharSequence f34298f = "努力加载中~";

    /* renamed from: g */
    private CharSequence f34299g = "空空如也~";

    /* renamed from: h */
    private CharSequence f34300h = "网络断线啦~点击重试";

    /* renamed from: i */
    private CharSequence f34301i = "网络断线啦~";

    /* renamed from: j */
    private CharSequence f34302j = "没有登录~";

    /* renamed from: A */
    private String f34290A = null;

    /* renamed from: C */
    private LayoutParams f34292C = new LayoutParams();

    /* renamed from: a */
    public void m4922a(String str) {
        if (this.f34290A == null) {
            this.f34290A = str;
        }
    }

    /* renamed from: a */
    public void m4926a(View view) {
        this.f34291B = view;
    }

    public Builder(Context context) {
        this.f34318z = context;
    }

    /* renamed from: a */
    public Builder m4923a(CharSequence charSequence) {
        this.f34296d = charSequence;
        return this;
    }

    /* renamed from: a */
    public Builder m4927a(@ColorInt int i) {
        this.f34294b = Integer.valueOf(i);
        return this;
    }

    /* renamed from: b */
    public Builder m4919b(@ColorInt int i) {
        this.f34293a = i;
        return this;
    }

    /* renamed from: b */
    public Builder m4916b(String str) {
        return m4919b(Color.parseColor(str));
    }

    /* renamed from: b */
    public Builder m4917b(CharSequence charSequence) {
        this.f34298f = charSequence;
        return this;
    }

    /* renamed from: c */
    public Builder m4911c(CharSequence charSequence) {
        this.f34299g = charSequence;
        return this;
    }

    /* renamed from: d */
    public Builder m4907d(CharSequence charSequence) {
        this.f34300h = charSequence;
        return this;
    }

    /* renamed from: e */
    public Builder m4904e(CharSequence charSequence) {
        this.f34302j = charSequence;
        return this;
    }

    /* renamed from: c */
    public Builder m4913c(@DrawableRes int i) {
        this.f34303k = i;
        return this;
    }

    /* renamed from: d */
    public Builder m4909d(@DrawableRes int i) {
        this.f34304l = i;
        return this;
    }

    /* renamed from: e */
    public Builder m4906e(@DrawableRes int i) {
        this.f34305m = i;
        return this;
    }

    /* renamed from: f */
    public Builder m4903f(@DrawableRes int i) {
        this.f34306n = i;
        return this;
    }

    /* renamed from: g */
    public Builder m4901g(@DrawableRes int i) {
        this.f34307o = i;
        return this;
    }

    /* renamed from: h */
    public Builder m4900h(@LayoutRes int i) {
        this.f34308p = i;
        return this;
    }

    /* renamed from: i */
    public Builder m4899i(@LayoutRes int i) {
        this.f34309q = i;
        return this;
    }

    /* renamed from: j */
    public Builder m4898j(@LayoutRes int i) {
        this.f34310r = i;
        return this;
    }

    /* renamed from: k */
    public Builder m4897k(@LayoutRes int i) {
        this.f34311s = i;
        return this;
    }

    /* renamed from: l */
    public Builder m4896l(@LayoutRes int i) {
        this.f34312t = i;
        return this;
    }

    /* renamed from: b */
    public Builder m4918b(View view) {
        this.f34316x = view;
        return this;
    }

    /* renamed from: c */
    public Builder m4912c(View view) {
        this.f34317y = view;
        return this;
    }

    /* renamed from: d */
    public Builder m4908d(View view) {
        this.f34313u = view;
        return this;
    }

    /* renamed from: e */
    public Builder m4905e(View view) {
        this.f34314v = view;
        return this;
    }

    /* renamed from: f */
    public Builder m4902f(View view) {
        this.f34315w = view;
        return this;
    }

    /* renamed from: a */
    public Builder m4924a(LayoutParams dVar) {
        this.f34292C = dVar;
        return this;
    }

    /* renamed from: a */
    public LayoutParams m4928a() {
        return this.f34292C;
    }

    /* renamed from: a */
    public View m4921a(boolean z) {
        this.f34313u = m4925a(this.f34313u, this.f34308p, this.f34303k, this.f34296d);
        View view = this.f34313u;
        if ((view instanceof TextView) && !z) {
            ((TextView) view).setText(this.f34297e);
        }
        return this.f34313u;
    }

    /* renamed from: b */
    public View m4920b() {
        View a = m4925a(this.f34317y, this.f34312t, this.f34307o, this.f34302j);
        this.f34317y = a;
        return a;
    }

    /* renamed from: c */
    public View m4914c() {
        View a = m4925a(this.f34315w, this.f34310r, this.f34305m, this.f34299g);
        this.f34315w = a;
        return a;
    }

    /* renamed from: b */
    public View m4915b(boolean z) {
        this.f34316x = m4925a(this.f34316x, this.f34311s, this.f34306n, this.f34300h);
        View view = this.f34316x;
        if ((view instanceof TextView) && !z) {
            ((TextView) view).setText(this.f34301i);
        }
        return this.f34316x;
    }

    /* renamed from: d */
    public View m4910d() {
        View a = m4925a(this.f34314v, this.f34309q, this.f34304l, this.f34298f);
        this.f34314v = a;
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private View m4925a(View view, int i, int i2, CharSequence charSequence) {
        TextView textView;
        TextView textView2;
        if (view == null) {
            if (i != 0) {
                textView2 = LayoutInflater.from(this.f34318z).inflate(i, (ViewGroup) this.f34291B.getParent(), false);
            } else if (i2 != 0) {
                ImageView imageView = new ImageView(this.f34318z);
                imageView.setImageResource(i2);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(this.f34292C.f34327i, this.f34292C.f34328j));
                textView2 = imageView;
            } else {
                if (this.f34294b == null) {
                    String str = this.f34290A;
                    if (str != null) {
                        try {
                            this.f34294b = Integer.valueOf(Color.parseColor(C6785c.m4893a(str)));
                        } catch (Exception unused) {
                            this.f34294b = -1;
                        }
                    } else {
                        this.f34294b = -1;
                    }
                }
                TextView textView3 = new TextView(this.f34318z);
                textView3.setText(charSequence);
                textView3.setTextColor(this.f34294b.intValue());
                textView3.setTextSize(this.f34295c);
                textView3.setGravity(17);
                if (this.f34291B.getWidth() <= 0 || this.f34291B.getHeight() <= 0) {
                    textView3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    int a = C6786i.m4885a(this.f34291B.getContext(), 10.0f);
                    int i3 = a * 2;
                    textView3.setPadding(i3, a, i3, a);
                    textView2 = textView3;
                } else {
                    textView3.setLayoutParams(new ViewGroup.LayoutParams(this.f34291B.getWidth(), this.f34291B.getHeight()));
                    textView2 = textView3;
                }
            }
            int i4 = this.f34293a;
            textView = textView2;
            if (i4 != 0) {
                textView2.setBackgroundColor(i4);
                textView = textView2;
            }
        } else {
            boolean z = view instanceof TextView;
            textView = view;
            if (z) {
                ((TextView) view).setText(charSequence);
                textView = view;
            }
        }
        textView.setVisibility(4);
        return textView;
    }
}
