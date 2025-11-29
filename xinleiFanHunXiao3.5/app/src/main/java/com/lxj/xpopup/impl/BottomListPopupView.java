package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.C3278R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i == 0 ? C3278R.C3285layout._xpopup_bottom_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        this.recyclerView = (VerticalRecyclerView) findViewById(C3278R.C3283id.recyclerView);
        this.recyclerView.setupDivider(Boolean.valueOf(this.popupInfo.isDarkTheme));
        this.tv_title = (TextView) findViewById(C3278R.C3283id.tv_title);
        if (this.tv_title != null) {
            if (TextUtils.isEmpty(this.title)) {
                this.tv_title.setVisibility(8);
                findViewById(C3278R.C3283id.xpopup_divider).setVisibility(8);
            } else {
                this.tv_title.setText(this.title);
            }
        }
        List asList = Arrays.asList(this.data);
        int i = this.bindItemLayoutId;
        if (i == 0) {
            i = C3278R.C3285layout._xpopup_adapter_text_match;
        }
        final EasyAdapter<String> easyAdapter = new EasyAdapter<String>(asList, i) { // from class: com.lxj.xpopup.impl.BottomListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(@NonNull ViewHolder viewHolder, @NonNull String str, int i2) {
                viewHolder.setText(C3278R.C3283id.tv_text, str);
                int[] iArr = BottomListPopupView.this.iconIds;
                if (iArr == null || iArr.length <= i2) {
                    viewHolder.getView(C3278R.C3283id.iv_image).setVisibility(8);
                } else {
                    viewHolder.getView(C3278R.C3283id.iv_image).setVisibility(0);
                    viewHolder.getView(C3278R.C3283id.iv_image).setBackgroundResource(BottomListPopupView.this.iconIds[i2]);
                }
                BottomListPopupView.this.bindItemView(viewHolder, i2);
                BottomListPopupView bottomListPopupView = BottomListPopupView.this;
                if (bottomListPopupView.bindItemLayoutId == 0 && bottomListPopupView.popupInfo.isDarkTheme) {
                    ((TextView) viewHolder.getView(C3278R.C3283id.tv_text)).setTextColor(BottomListPopupView.this.getResources().getColor(C3278R.C3281color._xpopup_white_color));
                }
            }
        };
        easyAdapter.setOnItemClickListener(new MultiItemTypeAdapter.SimpleOnItemClickListener() { // from class: com.lxj.xpopup.impl.BottomListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
            public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i2) {
                BottomListPopupView.this.itemClick(i2, easyAdapter);
            }
        });
        this.recyclerView.setAdapter(easyAdapter);
        if (this.bindLayoutId == 0 && this.popupInfo.isDarkTheme) {
            applyDarkTheme();
        }
    }

    protected void bindItemView(ViewHolder viewHolder, int i) {
        if (this.checkedPosition != -1) {
            if (viewHolder.getView(C3278R.C3283id.check_view) != null) {
                viewHolder.getView(C3278R.C3283id.check_view).setVisibility(i == this.checkedPosition ? 0 : 8);
                ((CheckView) viewHolder.getView(C3278R.C3283id.check_view)).setColor(XPopup.getPrimaryColor());
            }
            ((TextView) viewHolder.getView(C3278R.C3283id.tv_text)).setTextColor(i == this.checkedPosition ? XPopup.getPrimaryColor() : getResources().getColor(C3278R.C3281color._xpopup_title_color));
        }
    }

    protected void itemClick(int i, EasyAdapter<String> easyAdapter) {
        OnSelectListener onSelectListener = this.selectListener;
        if (onSelectListener != null) {
            onSelectListener.onSelect(i, easyAdapter.getData().get(i));
        }
        if (this.checkedPosition != -1) {
            this.checkedPosition = i;
            easyAdapter.notifyDataSetChanged();
        }
        postDelayed(new Runnable() { // from class: com.lxj.xpopup.impl.BottomListPopupView.3
            @Override // java.lang.Runnable
            public void run() {
                if (BottomListPopupView.this.popupInfo.autoDismiss.booleanValue()) {
                    BottomListPopupView.this.dismiss();
                }
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        this.tv_title.setTextColor(getResources().getColor(C3278R.C3281color._xpopup_white_color));
        ((ViewGroup) this.tv_title.getParent()).setBackgroundResource(C3278R.C3282drawable._xpopup_round3_top_dark_bg);
        findViewById(C3278R.C3283id.xpopup_divider).setBackgroundColor(getResources().getColor(C3278R.C3281color._xpopup_list_dark_divider));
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
