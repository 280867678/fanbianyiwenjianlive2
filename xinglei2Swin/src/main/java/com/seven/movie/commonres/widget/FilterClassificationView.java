package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.Nullable;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.adapter.FilterClassificationAdapter;
import com.seven.movie.commonres.recyclerview.decoration.RvDivider.Builder;
import com.seven.movie.commonres.recyclerview.decoration.RvDivider.DividerType;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.List;

public class FilterClassificationView extends LinearLayout {
    private long lastClickTime;
    private FilterClassificationAdapter mFilterClassificationAdapter;
    private GridViewPager mGridViewPager;
    private int maxNum;
    private long offset;
    private SelectTypeListener selectListener;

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
        this.offset = 200;
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        getContext().obtainStyledAttributes(attributeSet, R$styleable.FilterClassification).recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.header_filter_classification, null, false);
        attributeSet.setLayoutParams(new LayoutParams(-1, -2));
        addView(attributeSet);
        this.mGridViewPager = (GridViewPager) attributeSet.findViewById(R$id.gp_list);
    }

    public void setDatas(List<SearchTypep> list) {
        this.mFilterClassificationAdapter = new FilterClassificationAdapter(R$layout.item_filter_classification, list);
        this.mFilterClassificationAdapter.setItemDecoration(new Builder(getContext()).color(0).widthDp(10.0f).type(DividerType.TYPE_WITH_START_END).build());
        this.mGridViewPager.setGVPAdapter(this.mFilterClassificationAdapter);
        this.mFilterClassificationAdapter.setOnItemClickListener(new -$$Lambda$FilterClassificationView$-qCBsTGZ5OLEqXo_5uhB9LKB61E());
    }

    public /* synthetic */ void lambda$setDatas$0$FilterClassificationView(View view, int i, SearchTypep searchTypep) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastClickTime >= this.offset) {
            this.lastClickTime = currentTimeMillis;
            if (searchTypep.isSelect() != null || isMaxNum() == null) {
                ((SearchTypep) this.mFilterClassificationAdapter.getDatas().get(i)).setSelect(searchTypep.isSelect() ^ 1);
                view = this.selectListener;
                if (view != null) {
                    view.onChangeSearchType((SearchTypep) this.mFilterClassificationAdapter.getDatas().get(i), i);
                }
                this.mGridViewPager.onDataChanged();
            } else {
                view = new StringBuilder();
                view.append("您最多可选择");
                view.append(this.maxNum);
                view.append("个");
                ToastUtils.showShort(view.toString());
            }
        }
    }

    public void setMaxNum(int i) {
        this.maxNum = i;
    }

    public boolean isMaxNum() {
        int i = 0;
        for (int i2 = 0; i2 < this.mFilterClassificationAdapter.getDatas().size(); i2++) {
            if (((SearchTypep) this.mFilterClassificationAdapter.getDatas().get(i2)).isSelect()) {
                i++;
            }
        }
        if (i == this.maxNum) {
            return true;
        }
        return false;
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
