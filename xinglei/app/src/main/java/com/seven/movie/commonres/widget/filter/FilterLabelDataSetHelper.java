package com.seven.movie.commonres.widget.filter;

import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.widget.CustomRecycleView;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter;
import java.util.List;

/* loaded from: classes10.dex */
public interface FilterLabelDataSetHelper {
    RecyclerView.LayoutManager provideLayoutManager();

    RecyclerView provideRecyclerView();

    RecyclerView.Adapter providerAdapter(int i, List<String> list, CustomRecycleView customRecycleView);

    void setDataList(List<List<String>> list);

    void setOnTabClickListener(FilterLabelAdapter.ClickListener clickListener);
}
