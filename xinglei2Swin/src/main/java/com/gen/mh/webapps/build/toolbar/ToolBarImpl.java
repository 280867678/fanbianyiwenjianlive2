package com.gen.mh.webapps.build.toolbar;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.mh.webapps.R;
import com.gen.mh.webapps.utils.Utils;

public class ToolBarImpl implements ToolBar {
    private Context context;
    ImageView ivBack;
    LinearLayout linearLayout;
    TextView tvTitle;

    public ToolBarImpl(Context context) {
        this.context = context;
        this.linearLayout = new LinearLayout(context);
        this.linearLayout.setOrientation(1);
        start();
    }

    public void start() {
        View view = new View(this.context);
        view.setLayoutParams(new LayoutParams(-1, Utils.getStatusBarHeight(this.context)));
        this.linearLayout.addView(view);
        view = new RelativeLayout(this.context);
        view.setLayoutParams(new LayoutParams(-1, (int) Utils.d2p(this.context, 46)));
        view.setPadding(40, 0, 40, 0);
        this.linearLayout.addView(view);
        this.ivBack = new ImageView(this.context);
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        this.ivBack.setLayoutParams(layoutParams);
        this.ivBack.setImageResource(R.drawable.webapp_toolbar_back_black);
        view.addView(this.ivBack);
        this.tvTitle = new TextView(this.context);
        layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.tvTitle.setLayoutParams(layoutParams);
        this.tvTitle.getPaint().setTypeface(Typeface.DEFAULT_BOLD);
        this.tvTitle.setFilters(new InputFilter[]{new LengthFilter(12)});
        this.tvTitle.setTextColor(-16777216);
        this.tvTitle.setTextSize(14.0f);
        view.addView(this.tvTitle);
        View imageView = new ImageView(this.context);
        LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        imageView.setLayoutParams(layoutParams2);
        view.addView(imageView);
        imageView.setOnClickListener(new ToolBarImpl$1(this));
        imageView.setVisibility(4);
        view = new View(this.context);
        view.setLayoutParams(new LayoutParams(-1, (int) Utils.d2p(this.context, 1)));
        view.setBackgroundColor(Color.parseColor("#f1f1f1"));
        this.linearLayout.addView(view);
    }

    public void setNavigationBarTitle(String str) {
        this.tvTitle.setText(str);
    }

    public View getView() {
        return this.linearLayout;
    }

    public void setNavigationBarColor(int i) {
        this.linearLayout.setBackgroundColor(i);
    }

    public void setTextColor(int i) {
        this.tvTitle.setTextColor(i);
    }

    public void hideHomeButton(boolean z) {
        this.ivBack.setVisibility(z ? true : false);
    }

    public void setBackClickListener(OnClickListener onClickListener) {
        this.ivBack.setOnClickListener(onClickListener);
    }

    public void release() {
        if (this.context != null) {
            this.context = null;
        }
        LinearLayout linearLayout = this.linearLayout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.linearLayout = null;
        }
        if (this.tvTitle != null) {
            this.tvTitle = null;
        }
        if (this.ivBack != null) {
            this.ivBack = null;
        }
    }
}
