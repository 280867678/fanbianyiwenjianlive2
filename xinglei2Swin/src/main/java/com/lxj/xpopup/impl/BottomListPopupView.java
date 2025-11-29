package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

public class BottomListPopupView extends BottomPopupView {
    protected int bindItemLayoutId;
    protected int bindLayoutId;
    protected int checkedPosition = -1;
    protected String[] data;
    protected int[] iconIds;
    VerticalRecyclerView recyclerView;
    protected OnSelectListener selectListener;
    protected CharSequence title;
    TextView tv_title;

    public BottomListPopupView(@NonNull Context context) {
        super(context);
    }

    public BottomListPopupView bindLayout(int i) {
        this.bindLayoutId = i;
        return this;
    }

    public BottomListPopupView bindItemLayout(int i) {
        this.bindItemLayoutId = i;
        return this;
    }

    protected int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i == 0 ? R.layout._xpopup_bottom_impl_list : i;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.recyclerView = (VerticalRecyclerView) findViewById(R.id.recyclerView);
        this.recyclerView.setupDivider(Boolean.valueOf(this.popupInfo.isDarkTheme));
        this.tv_title = (TextView) findViewById(R.id.tv_title);
        if (this.tv_title != null) {
            if (TextUtils.isEmpty(this.title)) {
                this.tv_title.setVisibility(8);
                findViewById(R.id.xpopup_divider).setVisibility(8);
            } else {
                this.tv_title.setText(this.title);
            }
        }
        List asList = Arrays.asList(this.data);
        int i = this.bindItemLayoutId;
        if (i == 0) {
            i = R.layout._xpopup_adapter_text_match;
        }
        final Adapter anonymousClass1 = new EasyAdapter<String>(asList, i) {
            protected void bind(@NonNull ViewHolder viewHolder, @NonNull String str, int i) {
                viewHolder.setText(R.id.tv_text, str);
                str = BottomListPopupView.this.iconIds;
                if (str == null || str.length <= i) {
                    viewHolder.getView(R.id.iv_image).setVisibility(8);
                } else {
                    viewHolder.getView(R.id.iv_image).setVisibility(0);
                    viewHolder.getView(R.id.iv_image).setBackgroundResource(BottomListPopupView.this.iconIds[i]);
                }
                BottomListPopupView.this.bindItemView(viewHolder, i);
                str = BottomListPopupView.this;
                if (str.bindItemLayoutId == 0 && str.popupInfo.isDarkTheme != null) {
                    ((TextView) viewHolder.getView(R.id.tv_text)).setTextColor(BottomListPopupView.this.getResources().getColor(R.color._xpopup_white_color));
                }
            }
        };
        anonymousClass1.setOnItemClickListener(new SimpleOnItemClickListener() {
            public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i) {
                BottomListPopupView.this.itemClick(i, anonymousClass1);
            }
        });
        this.recyclerView.setAdapter(anonymousClass1);
        if (this.bindLayoutId == 0 && this.popupInfo.isDarkTheme) {
            applyDarkTheme();
        }
    }

    protected void bindItemView(ViewHolder viewHolder, int i) {
        if (this.checkedPosition != -1) {
            if (viewHolder.getView(R.id.check_view) != null) {
                viewHolder.getView(R.id.check_view).setVisibility(i == this.checkedPosition ? 0 : 8);
                ((CheckView) viewHolder.getView(R.id.check_view)).setColor(XPopup.getPrimaryColor());
            }
            ((TextView) viewHolder.getView(R.id.tv_text)).setTextColor(i == this.checkedPosition ? XPopup.getPrimaryColor() : getResources().getColor(R.color._xpopup_title_color));
        }
    }

    protected void itemClick(int i, EasyAdapter<String> easyAdapter) {
        OnSelectListener onSelectListener = this.selectListener;
        if (onSelectListener != null) {
            onSelectListener.onSelect(i, (String) easyAdapter.getData().get(i));
        }
        if (this.checkedPosition != -1) {
            this.checkedPosition = i;
            easyAdapter.notifyDataSetChanged();
        }
        postDelayed(new BottomListPopupView$3(this), 100);
    }

    protected void applyDarkTheme() {
        super.applyDarkTheme();
        this.tv_title.setTextColor(getResources().getColor(R.color._xpopup_white_color));
        ((ViewGroup) this.tv_title.getParent()).setBackgroundResource(R.drawable._xpopup_round3_top_dark_bg);
        findViewById(R.id.xpopup_divider).setBackgroundColor(getResources().getColor(R.color._xpopup_list_dark_divider));
    }

    public BottomListPopupView setStringData(CharSequence charSequence, String[] strArr, int[] iArr) {
        this.title = charSequence;
        this.data = strArr;
        this.iconIds = iArr;
        return this;
    }

    public BottomListPopupView setOnSelectListener(OnSelectListener onSelectListener) {
        this.selectListener = onSelectListener;
        return this;
    }

    public BottomListPopupView setCheckedPosition(int i) {
        this.checkedPosition = i;
        return this;
    }
}
