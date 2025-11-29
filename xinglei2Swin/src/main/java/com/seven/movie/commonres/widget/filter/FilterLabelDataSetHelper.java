package com.seven.movie.commonres.widget.filter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.seven.movie.commonres.widget.CustomRecycleView;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener;
import java.util.List;

public interface FilterLabelDataSetHelper {
    LayoutManager provideLayoutManager();

    RecyclerView provideRecyclerView();

    Adapter providerAdapter(int i, List<String> list, CustomRecycleView customRecycleView);

    void setDataList(List<List<String>> list);

    void setOnTabClickListener(ClickListener clickListener);
}
