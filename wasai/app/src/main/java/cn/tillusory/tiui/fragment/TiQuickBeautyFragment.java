package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiQuickBeautyAdapter;
import cn.tillusory.tiui.custom.TiSharePreferences;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiQuickBeauty;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiQuickBeautyFragment extends LazyFragment {
    private TiQuickBeautyAdapter adapter;
    private final List<TiQuickBeauty> quickBeautyList = new ArrayList();
    private RecyclerView tiQuickBeautyRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        int quickBeautySelectionPosition = TiSharePreferences.getInstance().getQuickBeautySelectionPosition();
        this.tiQuickBeautyRV = new RecyclerView(getContext());
        this.tiQuickBeautyRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RxBus.get().register(this);
        setContentView(this.tiQuickBeautyRV);
        this.quickBeautyList.clear();
        this.quickBeautyList.addAll(Arrays.asList(TiQuickBeauty.values()));
        this.adapter = new TiQuickBeautyAdapter(this.quickBeautyList, quickBeautySelectionPosition);
        this.tiQuickBeautyRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiQuickBeautyRV.setAdapter(this.adapter);
        RxBus.get().post(RxBusAction.ACTION_QUICK_BEAUTY_SELECTION, this.quickBeautyList.get(quickBeautySelectionPosition).getQuickBeautyVal());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onDestroyViewLazy() {
        super.onDestroyViewLazy();
        RxBus.get().unregister(this);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_RESET_BEAUTY)}, thread = EventThread.MAIN_THREAD)
    public void notifyChanged(Boolean bool) {
        TiQuickBeautyAdapter tiQuickBeautyAdapter = this.adapter;
        if (tiQuickBeautyAdapter != null) {
            tiQuickBeautyAdapter.setSelectedPosition(0);
        }
    }
}
