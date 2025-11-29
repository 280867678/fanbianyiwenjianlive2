package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiInteractionAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiInteractionConfig;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.hwangjr.rxbus.RxBus;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiInteractionFragment extends LazyFragment {
    private final List<TiInteractionConfig.TiInteraction> items = new ArrayList();
    private TiInteractionAdapter tiInteractionAdapter;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiInteractionConfig.TiInteraction.NO_INTERACTION);
            TiInteractionConfig interactionList = TiConfigTools.getInstance().getInteractionList();
            if (interactionList == null || interactionList.getInteractions() == null || interactionList.getInteractions().size() == 0) {
                TiConfigTools.getInstance().getInteractionConfig(new TiConfigCallBack<List<TiInteractionConfig.TiInteraction>>() { // from class: cn.tillusory.tiui.fragment.TiInteractionFragment.1
                    public void success(List<TiInteractionConfig.TiInteraction> list) {
                        TiInteractionFragment.this.items.addAll(list);
                        TiInteractionFragment.this.initRecyclerView();
                        RxBus.get().post(RxBusAction.ACTION_SHOW_INTERACTION, ((TiInteractionConfig.TiInteraction) TiInteractionFragment.this.items.get(TiSelectedPosition.POSITION_INTERACTION)).getHint());
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        Toast.makeText(TiInteractionFragment.this.getContext(), exc.getMessage(), 0).show();
                    }
                });
                return;
            }
            this.items.addAll(interactionList.getInteractions());
            initRecyclerView();
            RxBus.get().post(RxBusAction.ACTION_SHOW_INTERACTION, this.items.get(TiSelectedPosition.POSITION_INTERACTION).getHint());
        }
    }

    public void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        this.tiInteractionAdapter = new TiInteractionAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(this.tiInteractionAdapter);
        this.tiInteractionAdapter.notifyDataSetChanged();
    }
}
