package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVideoTabView */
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
        LayoutInflater.from(getContext()).inflate(C4721R.C4728layout.view_l_v_home_tab, (ViewGroup) this, true);
        this.tvLvTabTitle = (TextView) findViewById(C4721R.C4726id.tv_lv_tab_title);
        this.vLvTabSelected = findViewById(C4721R.C4726id.v_lv_tab_selected);
    }

    public void setTitle(@NonNull String str) {
        this.tvLvTabTitle.setText(str);
    }

    public void defaultStyle() {
        this.tvLvTabTitle.setTextColor(getResources().getColor(C4721R.C4724color.color_cc));
        this.tvLvTabTitle.setTextSize(2, 17.0f);
        this.vLvTabSelected.setVisibility(4);
    }

    public void selectedStyle() {
        this.tvLvTabTitle.setTextColor(getResources().getColor(C4721R.C4724color.white));
        this.tvLvTabTitle.setTextSize(2, 18.0f);
        this.vLvTabSelected.setVisibility(0);
    }
}
