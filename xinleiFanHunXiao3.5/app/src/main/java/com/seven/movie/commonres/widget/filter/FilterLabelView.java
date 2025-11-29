package com.seven.movie.commonres.widget.filter;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.CustomRecycleView;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class FilterLabelView extends LinearLayout implements FilterLabelDataSetHelper {
    FilterLabelAdapter.ClickListener clickListener;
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
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.FilterLabelView);
            this.layoutPaddingHorizontal = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.FilterLabelView_tab_padding_horizontal, getContext().getResources().getDimensionPixelSize(C4053R.dimen.public_pad_horizontal_7_5dp));
            obtainStyledAttributes.recycle();
            setOrientation(1);
        }
    }

    private void setupView() {
        for (int i = 0; i < this.lists.size(); i++) {
            CustomRecycleView provideRecyclerView = provideRecyclerView();
            int i2 = this.layoutPaddingHorizontal;
            provideRecyclerView.setPadding(0, i2, 0, i2);
            provideRecyclerView.setLayoutManager(provideLayoutManager());
            provideRecyclerView.setAdapter(providerAdapter(i, this.lists.get(i), provideRecyclerView));
            addView(provideRecyclerView);
        }
    }

    @Override // com.seven.movie.commonres.widget.filter.FilterLabelDataSetHelper
    public CustomRecycleView provideRecyclerView() {
        return new CustomRecycleView(getContext());
    }

    @Override // com.seven.movie.commonres.widget.filter.FilterLabelDataSetHelper
    public RecyclerView.LayoutManager provideLayoutManager() {
        return new LinearLayoutManager(getContext(), 0, false) { // from class: com.seven.movie.commonres.widget.filter.FilterLabelView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
    }

    @Override // com.seven.movie.commonres.widget.filter.FilterLabelDataSetHelper
    public RecyclerView.Adapter providerAdapter(int i, List<String> list, CustomRecycleView customRecycleView) {
        FilterLabelAdapter filterLabelAdapter = new FilterLabelAdapter(C4053R.C4060layout.adapter_filter_item, list, i, customRecycleView);
        filterLabelAdapter.setOnClickListener(this.clickListener);
        return filterLabelAdapter;
    }

    @Override // com.seven.movie.commonres.widget.filter.FilterLabelDataSetHelper
    public void setDataList(List<List<String>> list) {
        this.lists.clear();
        this.lists.addAll(list);
        setupView();
    }

    @Override // com.seven.movie.commonres.widget.filter.FilterLabelDataSetHelper
    public void setOnTabClickListener(FilterLabelAdapter.ClickListener clickListener) {
        this.clickListener = clickListener;
    }
}
