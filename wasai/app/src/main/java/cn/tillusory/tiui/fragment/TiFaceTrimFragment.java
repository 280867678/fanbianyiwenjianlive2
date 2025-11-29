package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.ViewGroup;
import cn.tillusory.tiui.adapter.TiFaceTrimAdapter;
import cn.tillusory.tiui.model.TiFaceTrim;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class TiFaceTrimFragment extends LazyFragment {
    private List<TiFaceTrim> faceTrimList = new ArrayList();
    private RecyclerView tiFaceTrimRV;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        this.tiFaceTrimRV = new RecyclerView(getContext());
        this.tiFaceTrimRV.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.tiFaceTrimRV);
        this.faceTrimList.clear();
        this.faceTrimList.addAll(Arrays.asList(TiFaceTrim.values()));
        TiFaceTrimAdapter tiFaceTrimAdapter = new TiFaceTrimAdapter(this.faceTrimList);
        this.tiFaceTrimRV.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.tiFaceTrimRV.setAdapter(tiFaceTrimAdapter);
    }
}
