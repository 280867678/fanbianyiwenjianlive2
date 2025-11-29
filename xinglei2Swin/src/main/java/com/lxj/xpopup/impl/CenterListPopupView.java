package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

public class CenterListPopupView extends CenterPopupView {
    int checkedPosition = -1;
    String[] data;
    int[] iconIds;
    RecyclerView recyclerView;
    private OnSelectListener selectListener;
    CharSequence title;
    TextView tv_title;

    public CenterListPopupView(@NonNull Context context) {
        super(context);
    }

    public CenterListPopupView bindLayout(int i) {
        this.bindLayoutId = i;
        return this;
    }

    public CenterListPopupView bindItemLayout(int i) {
        this.bindItemLayoutId = i;
        return this;
    }

    protected int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i == 0 ? R.layout._xpopup_center_impl_list : i;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView instanceof VerticalRecyclerView) {
            ((VerticalRecyclerView) recyclerView).setupDivider(Boolean.valueOf(this.popupInfo.isDarkTheme));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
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
                str = CenterListPopupView.this.iconIds;
                int i2 = 0;
                if (str == null || str.length <= i) {
                    viewHolder.getView(R.id.iv_image).setVisibility(8);
                } else {
                    viewHolder.getView(R.id.iv_image).setVisibility(0);
                    viewHolder.getView(R.id.iv_image).setBackgroundResource(CenterListPopupView.this.iconIds[i]);
                }
                if (CenterListPopupView.this.checkedPosition != -1) {
                    if (viewHolder.getView(R.id.check_view) != null) {
                        str = viewHolder.getView(R.id.check_view);
                        if (i != CenterListPopupView.this.checkedPosition) {
                            i2 = 8;
                        }
                        str.setVisibility(i2);
                        ((CheckView) viewHolder.getView(R.id.check_view)).setColor(XPopup.getPrimaryColor());
                    }
                    TextView textView = (TextView) viewHolder.getView(R.id.tv_text);
                    FrameLayout frameLayout = CenterListPopupView.this;
                    textView.setTextColor(i == frameLayout.checkedPosition ? XPopup.getPrimaryColor() : frameLayout.getResources().getColor(R.color._xpopup_title_color));
                } else {
                    if (viewHolder.getView(R.id.check_view) != null) {
                        viewHolder.getView(R.id.check_view).setVisibility(8);
                    }
                    ((TextView) viewHolder.getView(R.id.tv_text)).setGravity(17);
                }
                if (CenterListPopupView.this.bindItemLayoutId == null && CenterListPopupView.this.popupInfo.isDarkTheme != null) {
                    ((TextView) viewHolder.getView(R.id.tv_text)).setTextColor(CenterListPopupView.this.getResources().getColor(R.color._xpopup_white_color));
                }
            }
        };
        anonymousClass1.setOnItemClickListener(new SimpleOnItemClickListener() {
            public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i) {
                if (CenterListPopupView.this.selectListener != null && i >= 0 && i < anonymousClass1.getData().size()) {
                    CenterListPopupView.this.selectListener.onSelect(i, (String) anonymousClass1.getData().get(i));
                }
                view = CenterListPopupView.this;
                if (view.checkedPosition != -1) {
                    view.checkedPosition = i;
                    anonymousClass1.notifyDataSetChanged();
                }
                if (CenterListPopupView.this.popupInfo.autoDismiss.booleanValue() != null) {
                    CenterListPopupView.this.dismiss();
                }
            }
        });
        this.recyclerView.setAdapter(anonymousClass1);
        if (this.bindLayoutId == 0 && this.popupInfo.isDarkTheme) {
            applyDarkTheme();
        }
    }

    protected void applyDarkTheme() {
        super.applyDarkTheme();
        this.tv_title.setTextColor(getResources().getColor(R.color._xpopup_white_color));
        ((ViewGroup) this.tv_title.getParent()).setBackgroundResource(R.drawable._xpopup_round3_dark_bg);
        findViewById(R.id.xpopup_divider).setBackgroundColor(getResources().getColor(R.color._xpopup_list_dark_divider));
    }

    public CenterListPopupView setStringData(CharSequence charSequence, String[] strArr, int[] iArr) {
        this.title = charSequence;
        this.data = strArr;
        this.iconIds = iArr;
        return this;
    }

    public CenterListPopupView setOnSelectListener(OnSelectListener onSelectListener) {
        this.selectListener = onSelectListener;
        return this;
    }

    public CenterListPopupView setCheckedPosition(int i) {
        this.checkedPosition = i;
        return this;
    }

    protected int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? (int) (((float) super.getMaxWidth()) * 0.8f) : i;
    }
}
