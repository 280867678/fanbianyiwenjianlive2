package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.C3278R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i == 0 ? C3278R.C3285layout._xpopup_center_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        this.recyclerView = (RecyclerView) findViewById(C3278R.C3283id.recyclerView);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView instanceof VerticalRecyclerView) {
            ((VerticalRecyclerView) recyclerView).setupDivider(Boolean.valueOf(this.popupInfo.isDarkTheme));
        } else {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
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
        final EasyAdapter<String> easyAdapter = new EasyAdapter<String>(asList, i) { // from class: com.lxj.xpopup.impl.CenterListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(@NonNull ViewHolder viewHolder, @NonNull String str, int i2) {
                viewHolder.setText(C3278R.C3283id.tv_text, str);
                int[] iArr = CenterListPopupView.this.iconIds;
                int i3 = 0;
                if (iArr == null || iArr.length <= i2) {
                    viewHolder.getView(C3278R.C3283id.iv_image).setVisibility(8);
                } else {
                    viewHolder.getView(C3278R.C3283id.iv_image).setVisibility(0);
                    viewHolder.getView(C3278R.C3283id.iv_image).setBackgroundResource(CenterListPopupView.this.iconIds[i2]);
                }
                if (CenterListPopupView.this.checkedPosition != -1) {
                    if (viewHolder.getView(C3278R.C3283id.check_view) != null) {
                        View view = viewHolder.getView(C3278R.C3283id.check_view);
                        if (i2 != CenterListPopupView.this.checkedPosition) {
                            i3 = 8;
                        }
                        view.setVisibility(i3);
                        ((CheckView) viewHolder.getView(C3278R.C3283id.check_view)).setColor(XPopup.getPrimaryColor());
                    }
                    TextView textView = (TextView) viewHolder.getView(C3278R.C3283id.tv_text);
                    CenterListPopupView centerListPopupView = CenterListPopupView.this;
                    textView.setTextColor(i2 == centerListPopupView.checkedPosition ? XPopup.getPrimaryColor() : centerListPopupView.getResources().getColor(C3278R.C3281color._xpopup_title_color));
                } else {
                    if (viewHolder.getView(C3278R.C3283id.check_view) != null) {
                        viewHolder.getView(C3278R.C3283id.check_view).setVisibility(8);
                    }
                    ((TextView) viewHolder.getView(C3278R.C3283id.tv_text)).setGravity(17);
                }
                if (((CenterPopupView) CenterListPopupView.this).bindItemLayoutId == 0 && CenterListPopupView.this.popupInfo.isDarkTheme) {
                    ((TextView) viewHolder.getView(C3278R.C3283id.tv_text)).setTextColor(CenterListPopupView.this.getResources().getColor(C3278R.C3281color._xpopup_white_color));
                }
            }
        };
        easyAdapter.setOnItemClickListener(new MultiItemTypeAdapter.SimpleOnItemClickListener() { // from class: com.lxj.xpopup.impl.CenterListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
            public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i2) {
                if (CenterListPopupView.this.selectListener != null && i2 >= 0 && i2 < easyAdapter.getData().size()) {
                    CenterListPopupView.this.selectListener.onSelect(i2, (String) easyAdapter.getData().get(i2));
                }
                CenterListPopupView centerListPopupView = CenterListPopupView.this;
                if (centerListPopupView.checkedPosition != -1) {
                    centerListPopupView.checkedPosition = i2;
                    easyAdapter.notifyDataSetChanged();
                }
                if (CenterListPopupView.this.popupInfo.autoDismiss.booleanValue()) {
                    CenterListPopupView.this.dismiss();
                }
            }
        });
        this.recyclerView.setAdapter(easyAdapter);
        if (this.bindLayoutId == 0 && this.popupInfo.isDarkTheme) {
            applyDarkTheme();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        this.tv_title.setTextColor(getResources().getColor(C3278R.C3281color._xpopup_white_color));
        ((ViewGroup) this.tv_title.getParent()).setBackgroundResource(C3278R.C3282drawable._xpopup_round3_dark_bg);
        findViewById(C3278R.C3283id.xpopup_divider).setBackgroundColor(getResources().getColor(C3278R.C3281color._xpopup_list_dark_divider));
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? (int) (super.getMaxWidth() * 0.8f) : i;
    }
}
