package com.gen.p172mh.webapps.build.p180a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.p172mh.webapps.C5682R;
import com.gen.p172mh.webapps.utils.Utils;

/* renamed from: com.gen.mh.webapps.build.a.b */
/* loaded from: classes4.dex */
public class C5716b implements AbstractC5715a {

    /* renamed from: a */
    LinearLayout f16679a;

    /* renamed from: b */
    TextView f16680b;

    /* renamed from: c */
    ImageView f16681c;

    /* renamed from: d */
    private Context f16682d;

    public C5716b(Context context) {
        this.f16682d = context;
        this.f16679a = new LinearLayout(context);
        this.f16679a.setOrientation(1);
        m51605c();
    }

    /* renamed from: c */
    public void m51605c() {
        View view = new View(this.f16682d);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, Utils.getStatusBarHeight(this.f16682d)));
        this.f16679a.addView(view);
        RelativeLayout relativeLayout = new RelativeLayout(this.f16682d);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) Utils.d2p(this.f16682d, 46)));
        relativeLayout.setPadding(40, 0, 40, 0);
        this.f16679a.addView(relativeLayout);
        this.f16681c = new ImageView(this.f16682d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        this.f16681c.setLayoutParams(layoutParams);
        this.f16681c.setImageResource(C5682R.C5684drawable.webapp_toolbar_back_black);
        relativeLayout.addView(this.f16681c);
        this.f16680b = new TextView(this.f16682d);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        this.f16680b.setLayoutParams(layoutParams2);
        this.f16680b.getPaint().setTypeface(Typeface.DEFAULT_BOLD);
        this.f16680b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
        this.f16680b.setTextColor(-16777216);
        this.f16680b.setTextSize(14.0f);
        relativeLayout.addView(this.f16680b);
        ImageView imageView = new ImageView(this.f16682d);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        imageView.setLayoutParams(layoutParams3);
        relativeLayout.addView(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapps.build.a.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        });
        imageView.setVisibility(4);
        View view2 = new View(this.f16682d);
        view2.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) Utils.d2p(this.f16682d, 1)));
        view2.setBackgroundColor(Color.parseColor("#f1f1f1"));
        this.f16679a.addView(view2);
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    /* renamed from: a */
    public void mo51609a(String str) {
        this.f16680b.setText(str);
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    /* renamed from: a */
    public View mo51611a() {
        return this.f16679a;
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    /* renamed from: a */
    public void mo51610a(int i) {
        this.f16679a.setBackgroundColor(i);
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    /* renamed from: b */
    public void mo51606b(int i) {
        this.f16680b.setTextColor(i);
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    /* renamed from: a */
    public void mo51608a(boolean z) {
        this.f16681c.setVisibility(z ? 4 : 0);
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    public void setBackClickListener(View.OnClickListener onClickListener) {
        this.f16681c.setOnClickListener(onClickListener);
    }

    @Override // com.gen.p172mh.webapps.build.p180a.AbstractC5715a
    /* renamed from: b */
    public void mo51607b() {
        if (this.f16682d != null) {
            this.f16682d = null;
        }
        LinearLayout linearLayout = this.f16679a;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.f16679a = null;
        }
        if (this.f16680b != null) {
            this.f16680b = null;
        }
        if (this.f16681c != null) {
            this.f16681c = null;
        }
    }
}
