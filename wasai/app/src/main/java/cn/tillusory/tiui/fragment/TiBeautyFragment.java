package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiBeautyAdapter;
import cn.tillusory.tiui.model.TiBeauty;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiBeautyFragment extends LazyFragment {
    private List<TiBeauty> beautyList = new ArrayList();
    private RecyclerView tiBeautyRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiBeautyRV = new RecyclerView(getContext());
        this.tiBeautyRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiBeautyRV);
        this.beautyList.clear();
        this.beautyList.addAll(Arrays.asList(TiBeauty.values()));
        TiBeautyAdapter tiBeautyAdapter = new TiBeautyAdapter(this.beautyList);
        this.tiBeautyRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiBeautyRV.setAdapter(tiBeautyAdapter);
    }
}
