package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiGreenScreenAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.TiGreenScreenConfig;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiGreenScreenFragment extends LazyFragment {
    private final List<TiGreenScreenConfig.TiGreenScreen> items = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiGreenScreenConfig.TiGreenScreen.NO_GreenScreen);
            this.items.add(new TiGreenScreenConfig.TiGreenScreen(TiGreenScreenAdapter.EDIT_GREEN_SCREEN, "", true));
            TiGreenScreenConfig greenScreenList = TiConfigTools.getInstance().getGreenScreenList();
            if (greenScreenList == null || greenScreenList.getGreenScreens() == null || greenScreenList.getGreenScreens().size() == 0) {
                TiConfigTools.getInstance().getGreenScreenConfig(new TiConfigCallBack<List<TiGreenScreenConfig.TiGreenScreen>>() { // from class: cn.tillusory.tiui.fragment.TiGreenScreenFragment.1
                    public void success(List<TiGreenScreenConfig.TiGreenScreen> list) {
                        TiGreenScreenFragment.this.items.addAll(list);
                        TiGreenScreenFragment.this.initRecyclerView();
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        Toast.makeText(TiGreenScreenFragment.this.getContext(), exc.getMessage(), 0).show();
                    }
                });
                return;
            }
            this.items.addAll(greenScreenList.getGreenScreens());
            initRecyclerView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        TiGreenScreenAdapter tiGreenScreenAdapter = new TiGreenScreenAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(tiGreenScreenAdapter);
    }
}
