package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiFilterAdapter;
import cn.tillusory.tiui.custom.TiSharePreferences;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiBeautyFilter;
import com.hwangjr.rxbus.RxBus;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiFilterFragment extends LazyFragment {
    private final List<TiBeautyFilter> filterList = new ArrayList();
    private RecyclerView tiFilterRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiFilterRV = new RecyclerView(getContext());
        this.tiFilterRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiFilterRV);
        int filterSelectPosition = TiSharePreferences.getInstance().getFilterSelectPosition();
        this.filterList.clear();
        this.filterList.addAll(Arrays.asList(TiBeautyFilter.values()));
        TiFilterAdapter tiFilterAdapter = new TiFilterAdapter(this.filterList, filterSelectPosition);
        this.tiFilterRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiFilterRV.setAdapter(tiFilterAdapter);
        RxBus.get().post(RxBusAction.ACTION_FILTER_SELECTION, this.filterList.get(filterSelectPosition).getFilterName());
    }
}
