package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiHairAdapter;
import cn.tillusory.tiui.model.TiHair;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiHairFragment extends LazyFragment {
    private List<TiHair> hairList = new ArrayList();
    private RecyclerView tiHairRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiHairRV = new RecyclerView(getContext());
        this.tiHairRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiHairRV);
        this.hairList.clear();
        this.hairList.addAll(Arrays.asList(TiHair.values()));
        TiHairAdapter tiHairAdapter = new TiHairAdapter(this.hairList);
        this.tiHairRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiHairRV.setAdapter(tiHairAdapter);
    }
}
