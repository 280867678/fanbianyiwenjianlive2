package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.os.Build;
import android.support.p019v4.app.ActivityCompat;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.listener.CoverOperationListener;
import com.gen.p172mh.webapp_extensions.views.ImageView;
import com.gen.p172mh.webapps.listener.AppResponse;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.gen.mh.webapp_extensions.views.CoverView */
/* loaded from: classes4.dex */
public class CoverView extends RelativeLayout {

    /* renamed from: a */
    public static int f15923a = 100001;

    /* renamed from: b */
    protected TextView f15924b;

    /* renamed from: c */
    protected ImageView f15925c;

    /* renamed from: d */
    protected ImageView f15926d;

    /* renamed from: e */
    protected ImageLoadingView f15927e;

    /* renamed from: f */
    protected TextView f15928f;

    /* renamed from: g */
    protected ImageView f15929g;

    /* renamed from: h */
    protected TextView f15930h;

    /* renamed from: i */
    protected TextView f15931i;

    /* renamed from: j */
    protected CoverOperationListener f15932j;

    public void setCoverOperationListener(CoverOperationListener coverOperationListener) {
        this.f15932j = coverOperationListener;
    }

    public CoverView(Context context, CoverOperationListener coverOperationListener) {
        super(context);
        this.f15932j = coverOperationListener;
        m52050g();
    }

    /* renamed from: g */
    private void m52050g() {
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        float d2p = Utils.d2p(getContext(), 1);
        this.f15924b = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (240.0f * d2p), -2);
        layoutParams.addRule(14, -1);
        layoutParams.addRule(13, -1);
        layoutParams.setMargins(0, 0, 0, 0);
        TextView textView = this.f15924b;
        int i = f15923a;
        f15923a = i + 1;
        textView.setId(i);
        this.f15924b.setTextColor(Color.parseColor("#303133"));
        this.f15924b.setLayoutParams(layoutParams);
        this.f15924b.setTextSize(17.0f);
        this.f15924b.setTypeface(Typeface.defaultFromStyle(1));
        this.f15924b.setGravity(17);
        this.f15924b.setText("");
        addView(this.f15924b);
        this.f15925c = new ImageView(getContext());
        int i2 = (int) (52.0f * d2p);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
        int i3 = (int) (d2p * 12.0f);
        layoutParams2.setMargins(0, 0, 0, i3);
        layoutParams2.addRule(14, -1);
        layoutParams2.addRule(2, this.f15924b.getId());
        this.f15925c.setLayoutParams(layoutParams2);
        this.f15925c.f16005b.setImageResource(C5201R.mipmap.app_logo);
        addView(this.f15925c);
        this.f15926d = new ImageView(getContext(), 30);
        ImageView imageView = this.f15926d;
        int i4 = f15923a;
        f15923a = i4 + 1;
        imageView.setId(i4);
        this.f15926d.f16005b.setImageResource(C5201R.mipmap.app_logo);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams3.setMargins(0, 0, 0, i3);
        layoutParams3.addRule(2, this.f15924b.getId());
        layoutParams3.addRule(14, -1);
        this.f15926d.setLayoutParams(layoutParams3);
        this.f15926d.setVisibility(8);
        this.f15926d.setOnFileDownloadListener(new ImageView.AbstractC5499a() { // from class: com.gen.mh.webapp_extensions.views.CoverView.1
            @Override // com.gen.p172mh.webapp_extensions.views.ImageView.AbstractC5499a
            /* renamed from: a */
            public void mo52031a(byte[] bArr) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(CoverView.this.f15932j.provideIconFile());
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
        addView(this.f15926d);
        this.f15927e = new ImageLoadingView(getContext());
        ImageLoadingView imageLoadingView = this.f15927e;
        int i5 = f15923a;
        f15923a = i5 + 1;
        imageLoadingView.setId(i5);
        int i6 = (int) (35.0f * d2p);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, i6);
        layoutParams4.addRule(14, -1);
        layoutParams4.addRule(3, this.f15924b.getId());
        layoutParams4.setMargins(0, (int) (30.0f * d2p), 0, 0);
        this.f15927e.setLayoutParams(layoutParams4);
        addView(this.f15927e);
        this.f15927e.setVisibility(8);
        this.f15928f = new TextView(getContext());
        TextView textView2 = this.f15928f;
        int i7 = f15923a;
        f15923a = i7 + 1;
        textView2.setId(i7);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) (280.0f * d2p), -2);
        layoutParams5.addRule(14, -1);
        layoutParams5.addRule(3, this.f15927e.getId());
        layoutParams5.setMargins(0, (int) (21.0f * d2p), 0, 0);
        this.f15928f.setTextColor(Color.parseColor("#303133"));
        this.f15928f.setTextSize(13.0f);
        this.f15928f.setGravity(17);
        this.f15928f.setLayoutParams(layoutParams5);
        addView(this.f15928f);
        this.f15929g = new android.widget.ImageView(getContext());
        this.f15929g.setImageResource(C5201R.mipmap.close);
        this.f15929g.setColorFilter(-13421773, PorterDuff.Mode.SRC_IN);
        this.f15929g.setScaleType(ImageView.ScaleType.CENTER);
        int i8 = (int) (40.0f * d2p);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(i8, i8);
        layoutParams6.addRule(11, -1);
        layoutParams6.setMargins(0, (int) (Utils.getStatusBarHeight(getContext()) + (24.0f * d2p)), (int) (16.0f * d2p), 0);
        this.f15929g.setLayoutParams(layoutParams6);
        this.f15929g.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.CoverView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CoverView.this.f15932j.onClose();
            }
        });
        addView(this.f15929g);
        this.f15930h = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams((int) (d2p * 120.0f), i6);
        layoutParams7.addRule(14, -1);
        layoutParams7.addRule(2, this.f15928f.getId());
        layoutParams7.setMargins(0, 25, 0, -25);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f15930h.setElevation(0.0f);
            this.f15930h.setStateListAnimator(null);
        }
        this.f15930h.setBackgroundResource(C5201R.C5203drawable.border);
        this.f15930h.setLayoutParams(layoutParams7);
        this.f15930h.setGravity(17);
        this.f15930h.setText(getContext().getString(C5201R.string.reload));
        this.f15930h.setVisibility(8);
        this.f15930h.setTextColor(ActivityCompat.getColorStateList(getContext(), C5201R.color.button));
        this.f15930h.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.CoverView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CoverView.this.f15932j.onRefresh();
            }
        });
        this.f15930h.setTextSize(13.0f);
        addView(this.f15930h);
        this.f15931i = new TextView(getContext());
        TextView textView3 = this.f15931i;
        int i9 = f15923a;
        f15923a = i9 + 1;
        textView3.setId(i9);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams8.addRule(14, -1);
        layoutParams8.addRule(12, -1);
        layoutParams8.setMargins(0, 0, 0, i8);
        this.f15931i.setVisibility(8);
        this.f15931i.setGravity(17);
        this.f15931i.setLayoutParams(layoutParams8);
        this.f15931i.setTextColor(Color.parseColor("#959595"));
        this.f15931i.setTextSize(2, 12.0f);
        addView(this.f15931i);
    }

    public void setCloseBtnShow(boolean z) {
        android.widget.ImageView imageView = this.f15929g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 4);
        }
    }

    public void setWAppIconShow(boolean z) {
        this.f15925c.setVisibility(z ? 0 : 4);
    }

    public void setIconFile(File file) {
        this.f15926d.setFile(file);
        this.f15926d.setVisibility(0);
        this.f15925c.setVisibility(8);
    }

    public void setTitle(String str) {
        if (this.f15930h.getVisibility() != 0) {
            this.f15924b.setText(str);
            this.f15924b.setVisibility(0);
        }
    }

    public void setIconUrl(String str) {
        this.f15926d.setUrl(str);
        this.f15926d.setVisibility(0);
    }

    /* renamed from: a */
    public void m52058a() {
        this.f15928f.setTextColor(Color.parseColor("#303133"));
        this.f15928f.setText(getContext().getString(C5201R.string.launching));
    }

    /* renamed from: b */
    public void m52055b() {
        this.f15931i.setVisibility(0);
        this.f15931i.setText(getContext().getString(C5201R.string.loading));
    }

    /* renamed from: c */
    public void m52054c() {
        this.f15928f.setTextColor(Color.parseColor("#303133"));
        this.f15928f.setText(getContext().getString(C5201R.string.launching));
        this.f15930h.setVisibility(8);
        String provideConfigData = this.f15932j.provideConfigData();
        if (provideConfigData == null || provideConfigData.length() <= 0) {
            this.f15927e.setDefault(true);
        } else {
            this.f15927e.m52036a(this.f15932j.provideAnimFile(), (AppResponse.LoadingImgBean) new Gson().fromJson(provideConfigData, (Class<Object>) AppResponse.LoadingImgBean.class));
        }
        this.f15927e.setVisibility(0);
    }

    /* renamed from: a */
    public void m52057a(SpannableString spannableString) {
        this.f15928f.setText(spannableString);
        this.f15930h.setVisibility(8);
    }

    /* renamed from: a */
    public void m52056a(String str) {
        m52052e();
        this.f15924b.setVisibility(4);
        this.f15927e.setVisibility(8);
        this.f15928f.setText(str);
        this.f15928f.setTextColor(Color.rgb(247, 57, 106));
        this.f15930h.setVisibility(0);
    }

    /* renamed from: d */
    public void m52053d() {
        this.f15927e.m52034c();
    }

    /* renamed from: e */
    public void m52052e() {
        this.f15927e.m52035b();
    }

    /* renamed from: f */
    public void m52051f() {
        this.f15930h.setAlpha(0.0f);
        this.f15927e.setAlpha(0.0f);
    }
}
