package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiWatermarkAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.TiWatermarkConfig;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiWatermarkFragment extends LazyFragment {
    private final List<TiWatermarkConfig.TiWatermark> items = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiWatermarkConfig.TiWatermark.NO_WATERMARK);
            TiWatermarkConfig watermarkList = TiConfigTools.getInstance().getWatermarkList();
            if (watermarkList == null || watermarkList.getWatermarks() == null || watermarkList.getWatermarks().size() == 0) {
                TiConfigTools.getInstance().getWaterMarkConfig(new TiConfigCallBack<List<TiWatermarkConfig.TiWatermark>>() { // from class: cn.tillusory.tiui.fragment.TiWatermarkFragment.1
                    public void success(List<TiWatermarkConfig.TiWatermark> list) {
                        TiWatermarkFragment.this.items.addAll(list);
                        TiWatermarkFragment.this.initRecyclerView();
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        Toast.makeText(TiWatermarkFragment.this.getContext(), exc.getMessage(), 0).show();
                    }
                });
                return;
            }
            this.items.addAll(watermarkList.getWatermarks());
            initRecyclerView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        TiWatermarkAdapter tiWatermarkAdapter = new TiWatermarkAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(tiWatermarkAdapter);
    }
}
