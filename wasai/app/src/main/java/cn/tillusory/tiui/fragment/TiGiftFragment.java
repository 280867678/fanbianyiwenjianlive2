package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiGiftAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.TiGiftConfig;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiGiftFragment extends LazyFragment {
    private final List<TiGiftConfig.TiGift> items = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiGiftConfig.TiGift.NO_GIFT);
            TiGiftConfig gifList = TiConfigTools.getInstance().getGifList();
            if (gifList == null || gifList.getGifts() == null || gifList.getGifts().size() == 0) {
                TiConfigTools.getInstance().getGiftsConfig(new TiConfigCallBack<List<TiGiftConfig.TiGift>>() { // from class: cn.tillusory.tiui.fragment.TiGiftFragment.1
                    public void success(List<TiGiftConfig.TiGift> list) {
                        TiGiftFragment.this.items.addAll(list);
                        TiGiftFragment.this.initRecycleView();
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        exc.printStackTrace();
                        Toast.makeText(TiGiftFragment.this.getContext(), exc.getMessage(), 0).show();
                    }
                });
                return;
            }
            this.items.addAll(gifList.getGifts());
            initRecycleView();
        }
    }

    public void initRecycleView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        TiGiftAdapter tiGiftAdapter = new TiGiftAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(tiGiftAdapter);
        tiGiftAdapter.notifyDataSetChanged();
    }
}
