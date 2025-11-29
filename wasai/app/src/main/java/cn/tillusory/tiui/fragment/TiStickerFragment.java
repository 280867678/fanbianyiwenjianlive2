package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiStickerAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.TiStickerConfig;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiStickerFragment extends LazyFragment {
    private final List<TiStickerConfig.TiSticker> items = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiStickerConfig.TiSticker.NO_STICKER);
            TiStickerConfig stickerConfig = TiConfigTools.getInstance().getStickerConfig();
            if (stickerConfig == null) {
                TiConfigTools.getInstance().getStickersConfig(new TiConfigCallBack<List<TiStickerConfig.TiSticker>>() { // from class: cn.tillusory.tiui.fragment.TiStickerFragment.1
                    public void success(List<TiStickerConfig.TiSticker> list) {
                        TiStickerFragment.this.items.addAll(list);
                        TiStickerFragment.this.initRecyclerView();
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        exc.printStackTrace();
                        Toast.makeText(TiStickerFragment.this.getContext(), exc.getMessage(), 1).show();
                    }
                });
                return;
            }
            this.items.addAll(stickerConfig.getStickers());
            initRecyclerView();
        }
    }

    public void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        TiStickerAdapter tiStickerAdapter = new TiStickerAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(tiStickerAdapter);
        tiStickerAdapter.notifyDataSetChanged();
    }
}
