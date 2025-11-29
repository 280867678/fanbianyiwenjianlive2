package com.seven.movie.commonres.widget.filter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.seven.movie.commonres.R$dimen;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.CustomRecycleView;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener;
import java.util.ArrayList;
import java.util.List;

public class FilterLabelView extends LinearLayout implements FilterLabelDataSetHelper {
    ClickListener clickListener;
    int layoutPaddingHorizontal;
    private List<List<String>> lists;

    public FilterLabelView(Context context) {
        this(context, null);
    }

    public FilterLabelView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FilterLabelView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lists = new ArrayList();
        initData(attributeSet);
    }

    private void initData(AttributeSet attributeSet) {
        if (attributeSet != null) {
            attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.FilterLabelView);
            this.layoutPaddingHorizontal = attributeSet.getLayoutDimension(R$styleable.FilterLabelView_tab_padding_horizontal, getContext().getResources().getDimensionPixelSize(R$dimen.public_pad_horizontal_7_5dp));
            attributeSet.recycle();
            setOrientation(1);
        }
    }

    private void setupView() {
        for (int i = 0; i < this.lists.size(); i++) {
            View provideRecyclerView = provideRecyclerView();
            int i2 = this.layoutPaddingHorizontal;
            provideRecyclerView.setPadding(0, i2, 0, i2);
            provideRecyclerView.setLayoutManager(provideLayoutManager());
            provideRecyclerView.setAdapter(providerAdapter(i, (List) this.lists.get(i), provideRecyclerView));
            addView(provideRecyclerView);
        }
    }

    public CustomRecycleView provideRecyclerView() {
        return new CustomRecycleView(getContext());
    }

    public LayoutManager provideLayoutManager() {
        return new LinearLayoutManager(getContext(), 0, false) {
            public boolean canScrollVertically() {
                return false;
            }
        };
    }

    public Adapter providerAdapter(int i, List<String> list, CustomRecycleView customRecycleView) {
        Adapter filterLabelAdapter = new FilterLabelAdapter(R$layout.adapter_filter_item, list, i, customRecycleView);
        filterLabelAdapter.setOnClickListener(this.clickListener);
        return filterLabelAdapter;
    }

    public void setDataList(List<List<String>> list) {
        this.lists.clear();
        this.lists.addAll(list);
        setupView();
    }

    public void setOnTabClickListener(ClickListener clickListener) {
        this.clickListener = clickListener;
    }
}
