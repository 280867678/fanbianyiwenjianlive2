package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiMakeupAdapter;
import cn.tillusory.tiui.model.TiMakeupType;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiMakeupFragment extends LazyFragment {
    private List<TiMakeupType> makeupList = new ArrayList();
    RecyclerView tiMakeupRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiMakeupRV = new RecyclerView(getContext());
        this.tiMakeupRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiMakeupRV);
        this.makeupList.clear();
        this.makeupList.addAll(Arrays.asList(TiMakeupType.values()));
        TiMakeupAdapter tiMakeupAdapter = new TiMakeupAdapter(this.makeupList);
        this.tiMakeupRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiMakeupRV.setAdapter(tiMakeupAdapter);
    }
}
