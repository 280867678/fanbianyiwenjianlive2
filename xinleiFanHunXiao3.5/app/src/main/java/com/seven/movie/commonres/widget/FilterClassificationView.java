package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.FilterClassificationAdapter;
import com.seven.movie.commonres.listener.OnItemClickListener;
import com.seven.movie.commonres.recyclerview.decoration.RvDivider;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.List;

/* loaded from: classes10.dex */
public class FilterClassificationView extends LinearLayout {
    private long lastClickTime;
    private FilterClassificationAdapter mFilterClassificationAdapter;
    private GridViewPager mGridViewPager;
    private int maxNum;
    private long offset;
    private SelectTypeListener selectListener;

    /* loaded from: classes10.dex */
    public interface SelectTypeListener {
        void onChangeSearchType(SearchTypep searchTypep, int i);
    }

    public FilterClassificationView(Context context) {
        this(context, null);
    }

    public FilterClassificationView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FilterClassificationView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maxNum = 5;
        this.offset = 200L;
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.FilterClassification).recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.header_filter_classification, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(inflate);
        this.mGridViewPager = (GridViewPager) inflate.findViewById(C4053R.C4058id.gp_list);
    }

    public void setDatas(List<SearchTypep> list) {
        this.mFilterClassificationAdapter = new FilterClassificationAdapter(C4053R.C4060layout.item_filter_classification, list);
        this.mFilterClassificationAdapter.setItemDecoration(new RvDivider.Builder(getContext()).color(0).widthDp(10.0f).type(RvDivider.DividerType.TYPE_WITH_START_END).build());
        this.mGridViewPager.setGVPAdapter(this.mFilterClassificationAdapter);
        this.mFilterClassificationAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$FilterClassificationView$-qCBsTGZ5OLEqXo_5uhB9LKB61E
            @Override // com.seven.movie.commonres.listener.OnItemClickListener
            public final void onItemClick(View view, int i, Object obj) {
                FilterClassificationView.this.lambda$setDatas$0$FilterClassificationView(view, i, (SearchTypep) obj);
            }
        });
    }

    public /* synthetic */ void lambda$setDatas$0$FilterClassificationView(View view, int i, SearchTypep searchTypep) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastClickTime >= this.offset) {
            this.lastClickTime = currentTimeMillis;
            if (searchTypep.isSelect() || !isMaxNum()) {
                this.mFilterClassificationAdapter.getDatas().get(i).setSelect(!searchTypep.isSelect());
                SelectTypeListener selectTypeListener = this.selectListener;
                if (selectTypeListener != null) {
                    selectTypeListener.onChangeSearchType(this.mFilterClassificationAdapter.getDatas().get(i), i);
                }
                this.mGridViewPager.onDataChanged();
                return;
            }
            ToastUtils.showShort("您最多可选择" + this.maxNum + "个");
        }
    }

    public void setMaxNum(int i) {
        this.maxNum = i;
    }

    public boolean isMaxNum() {
        int i = 0;
        for (int i2 = 0; i2 < this.mFilterClassificationAdapter.getDatas().size(); i2++) {
            if (this.mFilterClassificationAdapter.getDatas().get(i2).isSelect()) {
                i++;
            }
        }
        return i == this.maxNum;
    }

    public List<SearchTypep> getDatas() {
        return this.mFilterClassificationAdapter.getDataList();
    }

    public List<SearchTypep> getSelectData() {
        return FilterUtils.getSelectClassificationInfo(getDatas());
    }

    public void setSelectListener(SelectTypeListener selectTypeListener) {
        this.selectListener = selectTypeListener;
    }
}
