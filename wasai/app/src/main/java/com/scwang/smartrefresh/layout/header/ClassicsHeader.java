package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.app.FragmentManager;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.C3788a;
import com.scwang.smartrefresh.layout.p392a.RefreshHeader;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p393b.RefreshState;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p395d.ArrowDrawable;
import com.scwang.smartrefresh.layout.p395d.InternalClassics;
import com.scwang.smartrefresh.layout.p395d.ProgressDrawable;
import com.scwang.smartrefresh.layout.p397f.DensityUtil;
import com.tencent.qcloud.tim.uikit.component.PopupList;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements RefreshHeader {

    /* renamed from: a */
    public static String f17792a;

    /* renamed from: b */
    public static String f17793b;

    /* renamed from: c */
    public static String f17794c;

    /* renamed from: d */
    public static String f17795d;

    /* renamed from: e */
    public static String f17796e;

    /* renamed from: f */
    public static String f17797f;

    /* renamed from: g */
    public static String f17798g;

    /* renamed from: h */
    public static String f17799h;

    /* renamed from: i */
    protected String f17800i;

    /* renamed from: j */
    protected Date f17801j;

    /* renamed from: k */
    protected TextView f17802k;

    /* renamed from: l */
    protected SharedPreferences f17803l;

    /* renamed from: m */
    protected DateFormat f17804m;

    /* renamed from: n */
    protected boolean f17805n;

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FragmentManager supportFragmentManager;
        List<Fragment> d;
        this.f17800i = "LAST_UPDATE_TIME";
        this.f17805n = true;
        if (f17792a == null) {
            f17792a = context.getString(C3788a.C3789a.srl_header_pulling);
        }
        if (f17793b == null) {
            f17793b = context.getString(C3788a.C3789a.srl_header_refreshing);
        }
        if (f17794c == null) {
            f17794c = context.getString(C3788a.C3789a.srl_header_loading);
        }
        if (f17795d == null) {
            f17795d = context.getString(C3788a.C3789a.srl_header_release);
        }
        if (f17796e == null) {
            f17796e = context.getString(C3788a.C3789a.srl_header_finish);
        }
        if (f17797f == null) {
            f17797f = context.getString(C3788a.C3789a.srl_header_failed);
        }
        if (f17798g == null) {
            f17798g = context.getString(C3788a.C3789a.srl_header_update);
        }
        if (f17799h == null) {
            f17799h = context.getString(C3788a.C3789a.srl_header_secondary);
        }
        this.f17802k = new TextView(context);
        this.f17802k.setTextColor(-8618884);
        this.f17804m = new SimpleDateFormat(f17798g, Locale.getDefault());
        ImageView imageView = this.f17749p;
        TextView textView = this.f17802k;
        ImageView imageView2 = this.f17750q;
        LinearLayout linearLayout = this.f17751r;
        DensityUtil bVar = new DensityUtil();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3788a.C3790b.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = obtainStyledAttributes.getDimensionPixelSize(C3788a.C3790b.ClassicsHeader_srlTextTimeMarginTop, bVar.m6488b(0.0f));
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C3788a.C3790b.ClassicsFooter_srlDrawableMarginRight, bVar.m6488b(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f17745B = obtainStyledAttributes.getInt(C3788a.C3790b.ClassicsHeader_srlFinishDuration, this.f17745B);
        this.f17805n = obtainStyledAttributes.getBoolean(C3788a.C3790b.ClassicsHeader_srlEnableLastTime, this.f17805n);
        this.f17742w = SpinnerStyle.values()[obtainStyledAttributes.getInt(C3788a.C3790b.ClassicsHeader_srlClassicsSpinnerStyle, this.f17742w.ordinal())];
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsHeader_srlDrawableArrow)) {
            this.f17749p.setImageDrawable(obtainStyledAttributes.getDrawable(C3788a.C3790b.ClassicsHeader_srlDrawableArrow));
        } else {
            this.f17753t = new ArrowDrawable();
            this.f17753t.m6500a(-10066330);
            this.f17749p.setImageDrawable(this.f17753t);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsHeader_srlDrawableProgress)) {
            this.f17750q.setImageDrawable(obtainStyledAttributes.getDrawable(C3788a.C3790b.ClassicsHeader_srlDrawableProgress));
        } else {
            this.f17754u = new ProgressDrawable();
            this.f17754u.m6500a(-10066330);
            this.f17750q.setImageDrawable(this.f17754u);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsHeader_srlTextSizeTitle)) {
            this.f17748o.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C3788a.C3790b.ClassicsHeader_srlTextSizeTitle, DensityUtil.m6490a(16.0f)));
        } else {
            this.f17748o.setTextSize(16.0f);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsHeader_srlTextSizeTime)) {
            this.f17802k.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C3788a.C3790b.ClassicsHeader_srlTextSizeTime, DensityUtil.m6490a(12.0f)));
        } else {
            this.f17802k.setTextSize(12.0f);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsHeader_srlPrimaryColor)) {
            m6501c(obtainStyledAttributes.getColor(C3788a.C3790b.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsHeader_srlAccentColor)) {
            mo6467b(obtainStyledAttributes.getColor(C3788a.C3790b.ClassicsHeader_srlAccentColor, 0));
        }
        obtainStyledAttributes.recycle();
        textView.setId(4);
        textView.setVisibility(this.f17805n ? 0 : 8);
        linearLayout.addView(textView, layoutParams3);
        this.f17748o.setText(isInEditMode() ? f17793b : f17792a);
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && (d = supportFragmentManager.mo24664d()) != null && d.size() > 0) {
                m6468a(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f17800i += context.getClass().getName();
        this.f17803l = context.getSharedPreferences("ClassicsHeader", 0);
        m6468a(new Date(this.f17803l.getLong(this.f17800i, System.currentTimeMillis())));
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalClassics, com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public int mo6459a(RefreshLayout iVar, boolean z) {
        if (z) {
            this.f17748o.setText(f17796e);
            if (this.f17801j != null) {
                m6468a(new Date());
            }
        } else {
            this.f17748o.setText(f17797f);
        }
        return super.mo6459a(iVar, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p396e.OnStateChangedListener
    /* renamed from: a */
    public void mo6460a(RefreshLayout iVar, RefreshState bVar, RefreshState bVar2) {
        ImageView imageView = this.f17749p;
        TextView textView = this.f17802k;
        int i = 8;
        switch (bVar2) {
            case None:
                if (this.f17805n) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case PullDownToRefresh:
                break;
            case Refreshing:
            case RefreshReleased:
                this.f17748o.setText(f17793b);
                imageView.setVisibility(8);
                return;
            case ReleaseToRefresh:
                this.f17748o.setText(f17795d);
                imageView.animate().rotation(180.0f);
                return;
            case ReleaseToTwoLevel:
                this.f17748o.setText(f17799h);
                imageView.animate().rotation(0.0f);
                return;
            case Loading:
                imageView.setVisibility(8);
                if (this.f17805n) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f17748o.setText(f17794c);
                return;
            default:
                return;
        }
        this.f17748o.setText(f17792a);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: a */
    public ClassicsHeader m6468a(Date date) {
        this.f17801j = date;
        this.f17802k.setText(this.f17804m.format(date));
        if (this.f17803l != null && !isInEditMode()) {
            this.f17803l.edit().putLong(this.f17800i, date.getTime()).apply();
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader mo6467b(int i) {
        this.f17802k.setTextColor((16777215 & i) | PopupList.DEFAULT_NORMAL_BACKGROUND_COLOR);
        return (ClassicsHeader) super.mo6467b(i);
    }
}
