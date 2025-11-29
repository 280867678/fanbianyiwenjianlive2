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
    private View f30658B;
    @DrawableRes

    /* renamed from: k */
    private int f30670k;
    @DrawableRes

    /* renamed from: l */
    private int f30671l;
    @DrawableRes

    /* renamed from: m */
    private int f30672m;
    @DrawableRes

    /* renamed from: n */
    private int f30673n;
    @DrawableRes

    /* renamed from: o */
    private int f30674o;
    @LayoutRes

    /* renamed from: p */
    private int f30675p;
    @LayoutRes

    /* renamed from: q */
    private int f30676q;
    @LayoutRes

    /* renamed from: r */
    private int f30677r;
    @LayoutRes

    /* renamed from: s */
    private int f30678s;
    @LayoutRes

    /* renamed from: t */
    private int f30679t;

    /* renamed from: u */
    private View f30680u;

    /* renamed from: v */
    private View f30681v;

    /* renamed from: w */
    private View f30682w;

    /* renamed from: x */
    private View f30683x;

    /* renamed from: y */
    private View f30684y;

    /* renamed from: z */
    private Context f30685z;
    @ColorInt

    /* renamed from: a */
    private int f30660a = 0;
    @ColorInt

    /* renamed from: b */
    private Integer f30661b = null;
    @DimenRes

    /* renamed from: c */
    private int f30662c = 16;

    /* renamed from: d */
    private CharSequence f30663d = "加载失败~点击重试";

    /* renamed from: e */
    private CharSequence f30664e = "加载失败~";

    /* renamed from: f */
    private CharSequence f30665f = "努力加载中~";

    /* renamed from: g */
    private CharSequence f30666g = "空空如也~";

    /* renamed from: h */
    private CharSequence f30667h = "网络断线啦~点击重试";

    /* renamed from: i */
    private CharSequence f30668i = "网络断线啦~";

    /* renamed from: j */
    private CharSequence f30669j = "没有登录~";

    /* renamed from: A */
    private String f30657A = null;

    /* renamed from: C */
    private LayoutParams f30659C = new LayoutParams();

    /* renamed from: a */
    public void m5006a(String str) {
        if (this.f30657A == null) {
            this.f30657A = str;
        }
    }

    /* renamed from: a */
    public void m5010a(View view) {
        this.f30658B = view;
    }

    public Builder(Context context) {
        this.f30685z = context;
    }

    /* renamed from: a */
    public Builder m5007a(CharSequence charSequence) {
        this.f30663d = charSequence;
        return this;
    }

    /* renamed from: a */
    public Builder m5011a(@ColorInt int i) {
        this.f30661b = Integer.valueOf(i);
        return this;
    }

    /* renamed from: b */
    public Builder m5003b(@ColorInt int i) {
        this.f30660a = i;
        return this;
    }

    /* renamed from: b */
    public Builder m5000b(String str) {
        return m5003b(Color.parseColor(str));
    }

    /* renamed from: b */
    public Builder m5001b(CharSequence charSequence) {
        this.f30665f = charSequence;
        return this;
    }

    /* renamed from: c */
    public Builder m4995c(CharSequence charSequence) {
        this.f30666g = charSequence;
        return this;
    }

    /* renamed from: d */
    public Builder m4991d(CharSequence charSequence) {
        this.f30667h = charSequence;
        return this;
    }

    /* renamed from: e */
    public Builder m4988e(CharSequence charSequence) {
        this.f30669j = charSequence;
        return this;
    }

    /* renamed from: c */
    public Builder m4997c(@DrawableRes int i) {
        this.f30670k = i;
        return this;
    }

    /* renamed from: d */
    public Builder m4993d(@DrawableRes int i) {
        this.f30671l = i;
        return this;
    }

    /* renamed from: e */
    public Builder m4990e(@DrawableRes int i) {
        this.f30672m = i;
        return this;
    }

    /* renamed from: f */
    public Builder m4987f(@DrawableRes int i) {
        this.f30673n = i;
        return this;
    }

    /* renamed from: g */
    public Builder m4985g(@DrawableRes int i) {
        this.f30674o = i;
        return this;
    }

    /* renamed from: h */
    public Builder m4984h(@LayoutRes int i) {
        this.f30675p = i;
        return this;
    }

    /* renamed from: i */
    public Builder m4983i(@LayoutRes int i) {
        this.f30676q = i;
        return this;
    }

    /* renamed from: j */
    public Builder m4982j(@LayoutRes int i) {
        this.f30677r = i;
        return this;
    }

    /* renamed from: k */
    public Builder m4981k(@LayoutRes int i) {
        this.f30678s = i;
        return this;
    }

    /* renamed from: l */
    public Builder m4980l(@LayoutRes int i) {
        this.f30679t = i;
        return this;
    }

    /* renamed from: b */
    public Builder m5002b(View view) {
        this.f30683x = view;
        return this;
    }

    /* renamed from: c */
    public Builder m4996c(View view) {
        this.f30684y = view;
        return this;
    }

    /* renamed from: d */
    public Builder m4992d(View view) {
        this.f30680u = view;
        return this;
    }

    /* renamed from: e */
    public Builder m4989e(View view) {
        this.f30681v = view;
        return this;
    }

    /* renamed from: f */
    public Builder m4986f(View view) {
        this.f30682w = view;
        return this;
    }

    /* renamed from: a */
    public Builder m5008a(LayoutParams dVar) {
        this.f30659C = dVar;
        return this;
    }

    /* renamed from: a */
    public LayoutParams m5012a() {
        return this.f30659C;
    }

    /* renamed from: a */
    public View m5005a(boolean z) {
        this.f30680u = m5009a(this.f30680u, this.f30675p, this.f30670k, this.f30663d);
        View view = this.f30680u;
        if ((view instanceof TextView) && !z) {
            ((TextView) view).setText(this.f30664e);
        }
        return this.f30680u;
    }

    /* renamed from: b */
    public View m5004b() {
        View a = m5009a(this.f30684y, this.f30679t, this.f30674o, this.f30669j);
        this.f30684y = a;
        return a;
    }

    /* renamed from: c */
    public View m4998c() {
        View a = m5009a(this.f30682w, this.f30677r, this.f30672m, this.f30666g);
        this.f30682w = a;
        return a;
    }

    /* renamed from: b */
    public View m4999b(boolean z) {
        this.f30683x = m5009a(this.f30683x, this.f30678s, this.f30673n, this.f30667h);
        View view = this.f30683x;
        if ((view instanceof TextView) && !z) {
            ((TextView) view).setText(this.f30668i);
        }
        return this.f30683x;
    }

    /* renamed from: d */
    public View m4994d() {
        View a = m5009a(this.f30681v, this.f30676q, this.f30671l, this.f30665f);
        this.f30681v = a;
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private View m5009a(View view, int i, int i2, CharSequence charSequence) {
        TextView textView;
        TextView textView2;
        if (view == null) {
            if (i != 0) {
                textView2 = LayoutInflater.from(this.f30685z).inflate(i, (ViewGroup) this.f30658B.getParent(), false);
            } else if (i2 != 0) {
                ImageView imageView = new ImageView(this.f30685z);
                imageView.setImageResource(i2);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(this.f30659C.f30694i, this.f30659C.f30695j));
                textView2 = imageView;
            } else {
                if (this.f30661b == null) {
                    String str = this.f30657A;
                    if (str != null) {
                        try {
                            this.f30661b = Integer.valueOf(Color.parseColor(C5713c.m4977a(str)));
                        } catch (Exception unused) {
                            this.f30661b = -1;
                        }
                    } else {
                        this.f30661b = -1;
                    }
                }
                TextView textView3 = new TextView(this.f30685z);
                textView3.setText(charSequence);
                textView3.setTextColor(this.f30661b.intValue());
                textView3.setTextSize(this.f30662c);
                textView3.setGravity(17);
                if (this.f30658B.getWidth() <= 0 || this.f30658B.getHeight() <= 0) {
                    textView3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    int a = C5714i.m4969a(this.f30658B.getContext(), 10.0f);
                    int i3 = a * 2;
                    textView3.setPadding(i3, a, i3, a);
                    textView2 = textView3;
                } else {
                    textView3.setLayoutParams(new ViewGroup.LayoutParams(this.f30658B.getWidth(), this.f30658B.getHeight()));
                    textView2 = textView3;
                }
            }
            int i4 = this.f30660a;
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
