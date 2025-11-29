package com.seven.movie.search.mvp.p101ui.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.search.C5441R;

/* renamed from: com.seven.movie.search.mvp.ui.adapter.HistoryAdapter */
/* loaded from: classes3.dex */
public class HistoryAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public HistoryAdapter(int i) {
        super(i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        super.onBindViewHolder((HistoryAdapter) baseViewHolder, i);
        if (getRecyclerView().getLayoutManager() instanceof GridLayoutManager) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) baseViewHolder.itemView.getLayoutParams();
            if (i % 2 == 0) {
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd((int) DeviceUtils.dpToPixel(this.mContext, 5.0f));
                return;
            }
            layoutParams.setMarginStart((int) DeviceUtils.dpToPixel(this.mContext, 5.0f));
            layoutParams.setMarginEnd(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        baseViewHolder.setText(C5441R.C5446id.tv_history, getRealData(str));
    }

    public String getRealData(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() <= 10) {
            return str;
        }
        stringBuffer.append(str.substring(0, 8));
        stringBuffer.append("...");
        return stringBuffer.toString();
    }
}
