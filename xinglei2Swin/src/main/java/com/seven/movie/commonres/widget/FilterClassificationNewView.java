package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.adapter.FilterClassificationHorizontalAdapter;
import com.seven.movie.commonres.adapter.FilterClassificationVertcalAdapter;
import com.seven.movie.commonres.adapter.FilterClassificationVertcalAdapter.OnItemChildClickListener;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.ArrayList;
import java.util.List;

public class FilterClassificationNewView extends LinearLayout {
    private long lastClickTime;
    private FilterClassificationHorizontalAdapter mFilterClassificationHorizontalAdapter;
    private FilterClassificationVertcalAdapter mFilterClassificationVertcalAdapter;
    private List<SearchTypep> mTypepList;
    private int maxNum;
    private long offset;
    RecyclerView rvList;
    private SelectTypeListener selectListener;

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
        this.lastClickTime = 0;
        this.offset = 200;
        this.maxNum = 5;
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        getContext().obtainStyledAttributes(attributeSet, R$styleable.FilterClassification).recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.header_filter_classifcation_new, null, false);
        attributeSet.setLayoutParams(new LayoutParams(-1, -1));
        addView(attributeSet);
        this.rvList = (RecyclerView) attributeSet.findViewById(R$id.rv_list);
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
        this.mFilterClassificationHorizontalAdapter.setOnItemClickListener(new BaseQuickAdapter$OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                baseQuickAdapter = System.currentTimeMillis();
                if (baseQuickAdapter - FilterClassificationNewView.this.lastClickTime >= FilterClassificationNewView.this.offset) {
                    FilterClassificationNewView.this.lastClickTime = baseQuickAdapter;
                    if (((SearchTypep) FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i)).isSelect() != null || FilterClassificationNewView.this.isMaxNum() == null) {
                        ((SearchTypep) FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i)).setSelect(((SearchTypep) FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i)).isSelect() ^ 1);
                        if (FilterClassificationNewView.this.selectListener != null) {
                            FilterClassificationNewView.this.selectListener.onChangeSearchType((SearchTypep) FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.getData().get(i), i);
                        }
                        FilterClassificationNewView.this.mFilterClassificationHorizontalAdapter.notifyDataSetChanged();
                    } else {
                        baseQuickAdapter = new StringBuilder();
                        baseQuickAdapter.append("您最多可选择");
                        baseQuickAdapter.append(FilterClassificationNewView.this.maxNum);
                        baseQuickAdapter.append("个");
                        ToastUtils.showShort(baseQuickAdapter.toString());
                    }
                }
            }
        });
    }

    public void initVertcalRecyclerview(List<List<SearchTypep>> list) {
        this.rvList.setLayoutManager(provideLayoutManager());
        this.mFilterClassificationVertcalAdapter = new FilterClassificationVertcalAdapter();
        this.rvList.setAdapter(this.mFilterClassificationVertcalAdapter);
        this.mFilterClassificationVertcalAdapter.setNewData(list);
        this.mFilterClassificationVertcalAdapter.setOnItemFilterClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2) {
                baseQuickAdapter = System.currentTimeMillis();
                if (baseQuickAdapter - FilterClassificationNewView.this.lastClickTime >= FilterClassificationNewView.this.offset) {
                    FilterClassificationNewView.this.lastClickTime = baseQuickAdapter;
                    if (((SearchTypep) ((List) FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i)).get(i2)).isSelect() != null || FilterClassificationNewView.this.isVertcalMaxNum() == null) {
                        ((SearchTypep) ((List) FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i)).get(i2)).setSelect(((SearchTypep) ((List) FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i)).get(i2)).isSelect() ^ 1);
                        if (FilterClassificationNewView.this.selectListener != null) {
                            FilterClassificationNewView.this.selectListener.onChangeSearchType((SearchTypep) ((List) FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.getData().get(i)).get(i2), i);
                        }
                        FilterClassificationNewView.this.mFilterClassificationVertcalAdapter.notifyDataSetChanged();
                    } else {
                        baseQuickAdapter = new StringBuilder();
                        baseQuickAdapter.append("您最多可选择");
                        baseQuickAdapter.append(FilterClassificationNewView.this.maxNum);
                        baseQuickAdapter.append("个");
                        ToastUtils.showShort(baseQuickAdapter.toString());
                    }
                }
            }
        });
    }

    public boolean isMaxNum() {
        int i = 0;
        for (int i2 = 0; i2 < this.mFilterClassificationHorizontalAdapter.getData().size(); i2++) {
            if (((SearchTypep) this.mFilterClassificationHorizontalAdapter.getData().get(i2)).isSelect()) {
                i++;
            }
        }
        if (i == this.maxNum) {
            return true;
        }
        return false;
    }

    public boolean isVertcalMaxNum() {
        int i = 0;
        for (int i2 = 0; i2 < getSearchTypes(this.mFilterClassificationVertcalAdapter.getData()).size(); i2++) {
            if (((SearchTypep) getSearchTypes(this.mFilterClassificationVertcalAdapter.getData()).get(i2)).isSelect()) {
                i++;
            }
        }
        if (i == this.maxNum) {
            return true;
        }
        return false;
    }

    public List<List<SearchTypep>> getSearchType(List<SearchTypep> list) {
        List<List<SearchTypep>> arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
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
        List<SearchTypep> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            List list2 = (List) list.get(i);
            if (list2 != null && list2.size() > 0) {
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    arrayList.add(list2.get(i2));
                }
            }
        }
        return arrayList;
    }

    public LayoutManager provideLayoutManager() {
        return new LinearLayoutManager(getContext(), 0, false) {
            public boolean canScrollVertically() {
                return false;
            }
        };
    }

    public List<SearchTypep> getSelectData() {
        List list = this.mTypepList;
        if (list != null && list.size() > 9) {
            return FilterUtils.getSelectClassificationInfo(getSearchTypes(this.mFilterClassificationVertcalAdapter.getData()));
        }
        list = this.mTypepList;
        if (list == null || list.size() > 9) {
            return FilterUtils.getSelectClassificationInfo(new ArrayList());
        }
        return FilterUtils.getSelectClassificationInfo(this.mFilterClassificationHorizontalAdapter.getData());
    }

    public void setSelectListener(SelectTypeListener selectTypeListener) {
        this.selectListener = selectTypeListener;
    }
}
