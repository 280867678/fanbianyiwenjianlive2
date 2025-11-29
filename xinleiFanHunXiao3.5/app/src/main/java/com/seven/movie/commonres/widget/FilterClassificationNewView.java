package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.FilterClassificationHorizontalAdapter;
import com.seven.movie.commonres.adapter.FilterClassificationVertcalAdapter;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class FilterClassificationNewView extends LinearLayout {
    private long lastClickTime;
    private FilterClassificationHorizontalAdapter mFilterClassificationHorizontalAdapter;
    private FilterClassificationVertcalAdapter mFilterClassificationVertcalAdapter;
    private List<SearchTypep> mTypepList;
    private int maxNum;
    private long offset;
    RecyclerView rvList;
    private SelectTypeListener selectListener;

    /* loaded from: classes10.dex */
    public interface SelectTypeListener {
        void onChangeSearchType(SearchTypep searchTypep, int i);
    }

    public FilterClassificationNewView(Context context) {
        this(context, null);
    }

    public FilterClassificationNewView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FilterClassificationNewView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lastClickTime = 0L;
        this.offset = 200L;
        this.maxNum = 5;
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.FilterClassification).recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.header_filter_classifcation_new, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.rvList = (RecyclerView) inflate.findViewById(C4053R.C4058id.rv_list);
    }

    public void setData(List<SearchTypep> list) {
        this.mTypepList = list;
        if (list != null && list.size() > 0) {
            if (list.size() > 9) {
                initVertcalRecyclerview(getSearchType(list));
            } else {
                initHorizontalRecyclerview(list);
            }
        }
    }

    public void initHorizontalRecyclerview(List<SearchTypep> list) {
        this.rvList.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.mFilterClassificationHorizontalAdapter = new FilterClassificationHorizontalAdapter(1);
        this.rvList.setAdapter(this.mFilterClassificationHorizontalAdapter);
        this.mFilterClassificationHorizontalAdapter.setNewData(list);
        this.mFilterClassificationHorizontalAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.commonres.widget.FilterClassificationNewView.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - FilterClassificationNewView.this.lastClickTime >= FilterClassificationNewView.this.offset) {
                    FilterClassificationNewView.this.lastClickTime = currentTimeMillis;
                    if (FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i).isSelect() || !FilterClassificationNewView.this.isMaxNum()) {
                        FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i).setSelect(!FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i).isSelect());
                        if (FilterClassificationNewView.this.selectListener != null) {
                            FilterClassificationNewView.this.selectListener.onChangeSearchType(FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i), i);
                        }
                        FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.notifyDataSetChanged();
                        return;
                    }
                    ToastUtils.showShort("您最多可选择" + FilterClassificationNewView.this.maxNum + "个");
                }
            }
        });
    }

    public void initVertcalRecyclerview(List<List<SearchTypep>> list) {
        this.rvList.setLayoutManager(provideLayoutManager());
        this.mFilterClassificationVertcalAdapter = new FilterClassificationVertcalAdapter();
        this.rvList.setAdapter(this.mFilterClassificationVertcalAdapter);
        this.mFilterClassificationVertcalAdapter.setNewData(list);
        this.mFilterClassificationVertcalAdapter.setOnItemFilterClickListener(new FilterClassificationVertcalAdapter.OnItemChildClickListener() { // from class: com.seven.movie.commonres.widget.FilterClassificationNewView.2
            @Override // com.seven.movie.commonres.adapter.FilterClassificationVertcalAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - FilterClassificationNewView.this.lastClickTime >= FilterClassificationNewView.this.offset) {
                    FilterClassificationNewView.this.lastClickTime = currentTimeMillis;
                    if (FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i).get(i2).isSelect() || !FilterClassificationNewView.this.isVertcalMaxNum()) {
                        FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i).get(i2).setSelect(!FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i).get(i2).isSelect());
                        if (FilterClassificationNewView.this.selectListener != null) {
                            FilterClassificationNewView.this.selectListener.onChangeSearchType(FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i).get(i2), i);
                        }
                        FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.notifyDataSetChanged();
                        return;
                    }
                    ToastUtils.showShort("您最多可选择" + FilterClassificationNewView.this.maxNum + "个");
                }
            }
        });
    }

    public boolean isMaxNum() {
        int i = 0;
        for (int i2 = 0; i2 < this.mFilterClassificationHorizontalAdapter.getData().size(); i2++) {
            if (this.mFilterClassificationHorizontalAdapter.getData().get(i2).isSelect()) {
                i++;
            }
        }
        return i == this.maxNum;
    }

    public boolean isVertcalMaxNum() {
        int i = 0;
        for (int i2 = 0; i2 < getSearchTypes(this.mFilterClassificationVertcalAdapter.getData()).size(); i2++) {
            if (getSearchTypes(this.mFilterClassificationVertcalAdapter.getData()).get(i2).isSelect()) {
                i++;
            }
        }
        return i == this.maxNum;
    }

    public List<List<SearchTypep>> getSearchType(List<SearchTypep> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            arrayList2.add(list.get(i));
            i++;
            if (i % 3 == 0) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
        }
        return arrayList;
    }

    public List<SearchTypep> getSearchTypes(List<List<SearchTypep>> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            List<SearchTypep> list2 = list.get(i);
            if (list2 != null && list2.size() > 0) {
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    arrayList.add(list2.get(i2));
                }
            }
        }
        return arrayList;
    }

    public RecyclerView.LayoutManager provideLayoutManager() {
        return new LinearLayoutManager(getContext(), 0, false) { // from class: com.seven.movie.commonres.widget.FilterClassificationNewView.3
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
    }

    public List<SearchTypep> getSelectData() {
        List<SearchTypep> list = this.mTypepList;
        if (list != null && list.size() > 9) {
            return FilterUtils.getSelectClassificationInfo(getSearchTypes(this.mFilterClassificationVertcalAdapter.getData()));
        }
        List<SearchTypep> list2 = this.mTypepList;
        if (list2 == null || list2.size() > 9) {
            return FilterUtils.getSelectClassificationInfo(new ArrayList());
        }
        return FilterUtils.getSelectClassificationInfo(this.mFilterClassificationHorizontalAdapter.getData());
    }

    public void setSelectListener(SelectTypeListener selectTypeListener) {
        this.selectListener = selectTypeListener;
    }
}
