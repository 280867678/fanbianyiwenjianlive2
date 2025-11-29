package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import tencent.p298iq.ProgressDrawable;
import tencent.p329jq.ArrowDrawable;
import tencent.p391lq.C3196a;
import tencent.p453nq.RefreshHeader;
import tencent.p453nq.RefreshLayout;
import tencent.p484oq.RefreshState;
import tencent.p484oq.SpinnerStyle;
import tencent.p608sq.SmartUtil;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.FragmentManager;

/* loaded from: classes.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements RefreshHeader {

    /* renamed from: A */
    public String f3236A;

    /* renamed from: B */
    public String f3237B;

    /* renamed from: C */
    public String f3238C;

    /* renamed from: D */
    public String f3239D;

    /* renamed from: q */
    public String f3240q;

    /* renamed from: r */
    public Date f3241r;

    /* renamed from: s */
    public TextView f3242s;

    /* renamed from: t */
    public SharedPreferences f3243t;

    /* renamed from: u */
    public DateFormat f3244u;

    /* renamed from: v */
    public boolean f3245v;

    /* renamed from: w */
    public String f3246w;

    /* renamed from: x */
    public String f3247x;

    /* renamed from: y */
    public String f3248y;

    /* renamed from: z */
    public String f3249z;

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: d */
    public int mo6709d(RefreshLayout fVar, boolean z) {
        if (z) {
            this.f3215d.setText(this.f3236A);
            if (this.f3241r != null) {
                m11343n(new Date());
            }
        } else {
            this.f3215d.setText(this.f3237B);
        }
        return super.mo6709d(fVar, z);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p546qq.OnStateChangedListener
    /* renamed from: h */
    public void mo4476h(RefreshLayout fVar, RefreshState bVar, RefreshState bVar2) {
        ImageView imageView = this.f3216e;
        TextView textView = this.f3242s;
        int ordinal = bVar2.ordinal();
        int i = 8;
        if (ordinal == 0) {
            if (this.f3245v) {
                i = 0;
            }
            textView.setVisibility(i);
        } else if (ordinal != 1) {
            if (ordinal == 5) {
                this.f3215d.setText(this.f3249z);
                imageView.animate().rotation(180.0f);
                return;
            } else if (ordinal == 7) {
                this.f3215d.setText(this.f3239D);
                imageView.animate().rotation(0.0f);
                return;
            } else if (ordinal == 9 || ordinal == 11) {
                this.f3215d.setText(this.f3247x);
                imageView.setVisibility(8);
                return;
            } else if (ordinal == 12) {
                imageView.setVisibility(8);
                if (this.f3245v) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f3215d.setText(this.f3248y);
                return;
            } else {
                return;
            }
        }
        this.f3215d.setText(this.f3246w);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: j */
    public ClassicsHeader mo11344j(int i) {
        this.f3242s.setTextColor((16777215 & i) | (-872415232));
        super.mo11344j(i);
        return this;
    }

    /* renamed from: n */
    public ClassicsHeader m11343n(Date date) {
        this.f3241r = date;
        this.f3242s.setText(this.f3244u.format(date));
        if (this.f3243t != null && !isInEditMode()) {
            this.f3243t.edit().putLong(this.f3240q, date.getTime()).apply();
        }
        return this;
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        FragmentManager p;
        this.f3240q = "LAST_UPDATE_TIME";
        this.f3245v = true;
        View.inflate(context, R.layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.f3216e = imageView;
        TextView textView = (TextView) findViewById(R.id.srl_classics_update);
        this.f3242s = textView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.f3217f = imageView2;
        this.f3215d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3196a.f13557a);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(20, SmartUtil.m3442c(0.0f));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(4, SmartUtil.m3442c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(3, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(6, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(6, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(7, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(7, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(7, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(7, layoutParams2.height);
        this.f3224m = obtainStyledAttributes.getInt(9, this.f3224m);
        this.f3245v = obtainStyledAttributes.getBoolean(8, this.f3245v);
        this.f3376b = SpinnerStyle.f16585i[obtainStyledAttributes.getInt(1, this.f3376b.f16586a)];
        if (obtainStyledAttributes.hasValue(2)) {
            this.f3216e.setImageDrawable(obtainStyledAttributes.getDrawable(2));
        } else if (this.f3216e.getDrawable() == null) {
            ArrowDrawable aVar = new ArrowDrawable();
            this.f3219h = aVar;
            aVar.f10966a.setColor(-10066330);
            this.f3216e.setImageDrawable(this.f3219h);
        }
        if (obtainStyledAttributes.hasValue(5)) {
            this.f3217f.setImageDrawable(obtainStyledAttributes.getDrawable(5));
        } else if (this.f3217f.getDrawable() == null) {
            ProgressDrawable bVar = new ProgressDrawable();
            this.f3220i = bVar;
            bVar.f10966a.setColor(-10066330);
            this.f3217f.setImageDrawable(this.f3220i);
        }
        if (obtainStyledAttributes.hasValue(19)) {
            this.f3215d.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(19, SmartUtil.m3442c(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(18)) {
            this.f3242s.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(18, SmartUtil.m3442c(12.0f)));
        }
        if (obtainStyledAttributes.hasValue(10)) {
            m11346l(obtainStyledAttributes.getColor(10, 0));
        }
        if (obtainStyledAttributes.hasValue(0)) {
            int color = obtainStyledAttributes.getColor(0, 0);
            this.f3242s.setTextColor((16777215 & color) | (-872415232));
            super.mo11344j(color);
        }
        if (obtainStyledAttributes.hasValue(14)) {
            this.f3246w = obtainStyledAttributes.getString(14);
        } else {
            this.f3246w = context.getString(R.string.srl_header_pulling);
        }
        if (obtainStyledAttributes.hasValue(13)) {
            this.f3248y = obtainStyledAttributes.getString(13);
        } else {
            this.f3248y = context.getString(R.string.srl_header_loading);
        }
        if (obtainStyledAttributes.hasValue(16)) {
            this.f3249z = obtainStyledAttributes.getString(16);
        } else {
            this.f3249z = context.getString(R.string.srl_header_release);
        }
        if (obtainStyledAttributes.hasValue(12)) {
            this.f3236A = obtainStyledAttributes.getString(12);
        } else {
            this.f3236A = context.getString(R.string.srl_header_finish);
        }
        if (obtainStyledAttributes.hasValue(11)) {
            this.f3237B = obtainStyledAttributes.getString(11);
        } else {
            this.f3237B = context.getString(R.string.srl_header_failed);
        }
        if (obtainStyledAttributes.hasValue(17)) {
            this.f3239D = obtainStyledAttributes.getString(17);
        } else {
            this.f3239D = context.getString(R.string.srl_header_secondary);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            this.f3247x = obtainStyledAttributes.getString(15);
        } else {
            this.f3247x = context.getString(R.string.srl_header_refreshing);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.f3238C = obtainStyledAttributes.getString(21);
        } else {
            this.f3238C = context.getString(R.string.srl_header_update);
        }
        this.f3244u = new SimpleDateFormat(this.f3238C, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f3245v ? 0 : 8);
        this.f3215d.setText(isInEditMode() ? this.f3247x : this.f3246w);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof ActivityC6903p) && (p = ((ActivityC6903p) context).m892p()) != null && p.m1079M().size() > 0) {
                m11343n(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f3240q += context.getClass().getName();
        this.f3243t = context.getSharedPreferences("ClassicsHeader", 0);
        m11343n(new Date(this.f3243t.getLong(this.f3240q, System.currentTimeMillis())));
    }
}
