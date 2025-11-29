package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.seven.movie.lvideo.R;

/* loaded from: classes13.dex */
public class LVideoTabView extends FrameLayout {
    private TextView tvLvTabTitle;
    private View vLvTabSelected;

    public LVideoTabView(@NonNull Context context) {
        super(context);
        initView();
    }

    public LVideoTabView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_l_v_home_tab, (ViewGroup) this, true);
        this.tvLvTabTitle = (TextView) findViewById(R.id.tv_lv_tab_title);
        this.vLvTabSelected = findViewById(R.id.v_lv_tab_selected);
    }

    public void setTitle(@NonNull String str) {
        this.tvLvTabTitle.setText(str);
    }

    public void defaultStyle() {
        this.tvLvTabTitle.setTextColor(getResources().getColor(R.color.color_cc));
        this.tvLvTabTitle.setTextSize(2, 17.0f);
        this.vLvTabSelected.setVisibility(4);
    }

    public void selectedStyle() {
        this.tvLvTabTitle.setTextColor(getResources().getColor(R.color.white));
        this.tvLvTabTitle.setTextSize(2, 18.0f);
        this.vLvTabSelected.setVisibility(0);
    }
}
