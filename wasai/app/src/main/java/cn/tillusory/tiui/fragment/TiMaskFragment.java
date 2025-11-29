package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiMaskAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.TiMaskConfig;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiMaskFragment extends LazyFragment {
    private final List<TiMaskConfig.TiMask> items = new ArrayList();
    private TiMaskAdapter tiMaskAdapter;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiMaskConfig.TiMask.NO_MASK);
            TiMaskConfig maskList = TiConfigTools.getInstance().getMaskList();
            if (maskList == null || maskList.getMasks().size() == 0) {
                TiConfigTools.getInstance().getMaskConfig(new TiConfigCallBack<List<TiMaskConfig.TiMask>>() { // from class: cn.tillusory.tiui.fragment.TiMaskFragment.1
                    public void success(List<TiMaskConfig.TiMask> list) {
                        TiMaskFragment.this.items.addAll(list);
                        TiMaskFragment.this.initRecyclerView();
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        exc.printStackTrace();
                        Toast.makeText(TiMaskFragment.this.getContext(), exc.getMessage(), 0).show();
                    }
                });
                return;
            }
            this.items.addAll(maskList.getMasks());
            initRecyclerView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        this.tiMaskAdapter = new TiMaskAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(this.tiMaskAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onDestroyViewLazy() {
        super.onDestroyViewLazy();
    }
}
