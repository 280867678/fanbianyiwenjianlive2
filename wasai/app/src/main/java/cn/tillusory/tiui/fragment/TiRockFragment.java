package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiRockAdapter;
import cn.tillusory.tiui.model.TiRock;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiRockFragment extends LazyFragment {
    private List<TiRock> rockList = new ArrayList();
    private RecyclerView tiRockRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiRockRV = new RecyclerView(getContext());
        this.tiRockRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiRockRV);
        this.rockList.clear();
        this.rockList.addAll(Arrays.asList(TiRock.values()));
        TiRockAdapter tiRockAdapter = new TiRockAdapter(this.rockList);
        this.tiRockRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiRockRV.setAdapter(tiRockAdapter);
    }
}
