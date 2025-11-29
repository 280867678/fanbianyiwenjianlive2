package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiPortraitAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.TiPortraitConfig;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiPortraitFragment extends LazyFragment {
    private List<TiPortraitConfig.TiPortrait> items = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiPortraitConfig.TiPortrait.NO_Portrait);
            TiPortraitConfig portraitList = TiConfigTools.getInstance().getPortraitList();
            if (portraitList != null) {
                this.items.addAll(portraitList.getPortraits());
                initRecyclerView();
                return;
            }
            TiConfigTools.getInstance().getPortraitConfig(new TiConfigCallBack<List<TiPortraitConfig.TiPortrait>>() { // from class: cn.tillusory.tiui.fragment.TiPortraitFragment.1
                public void success(List<TiPortraitConfig.TiPortrait> list) {
                    TiPortraitFragment.this.items.addAll(list);
                    TiPortraitFragment.this.initRecyclerView();
                }

                @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                public void fail(Exception exc) {
                    Toast.makeText(TiPortraitFragment.this.getContext(), exc.getMessage(), 0).show();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRecyclerView() {
        TiPortraitAdapter tiPortraitAdapter = new TiPortraitAdapter(this.items);
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(tiPortraitAdapter);
        tiPortraitAdapter.notifyDataSetChanged();
    }
}
