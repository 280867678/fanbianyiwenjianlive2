package com.hex.wanshiwu.v2.nidongde.loufeng;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengListViewHolder */
/* loaded from: classes2.dex */
public class LouFengListViewHolder extends BaseViewHolder {
    public TextView contentUI;

    public LouFengListViewHolder(@NotNull View view) {
        super(view);
        this.contentUI = (TextView) view;
    }

    public void onBind(String str) {
        this.contentUI.setText(str);
    }
}
