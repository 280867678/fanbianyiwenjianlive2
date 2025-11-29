package cn.tillusory.tiui.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.widget.Toast;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiGestureAdapter;
import cn.tillusory.tiui.custom.TiConfigCallBack;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiGestureConfig;
import cn.tillusory.tiui.model.TiSelectedPosition;
import com.hwangjr.rxbus.RxBus;
import com.shizhefei.fragment.LazyFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiGestureFragment extends LazyFragment {
    private final List<TiGestureConfig.TiGesture> items = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onCreateViewLazy(Bundle bundle) {
        super.onCreateViewLazy(bundle);
        setContentView(C1559R.C1562layout.fragment_ti_sticker);
        if (getContext() != null) {
            this.items.clear();
            this.items.add(TiGestureConfig.TiGesture.NO_Gesture);
            TiGestureConfig gestureList = TiConfigTools.getInstance().getGestureList();
            if (gestureList == null || gestureList.getGestures() == null || gestureList.getGestures().size() == 0) {
                TiConfigTools.getInstance().getGestureConfig(new TiConfigCallBack<List<TiGestureConfig.TiGesture>>() { // from class: cn.tillusory.tiui.fragment.TiGestureFragment.1
                    public void success(List<TiGestureConfig.TiGesture> list) {
                        TiGestureFragment.this.items.addAll(list);
                        TiGestureFragment.this.initRecyclerView();
                    }

                    @Override // cn.tillusory.tiui.custom.TiConfigCallBack
                    public void fail(Exception exc) {
                        Toast.makeText(TiGestureFragment.this.getContext(), exc.getMessage(), 0).show();
                    }
                });
                return;
            }
            this.items.addAll(gestureList.getGestures());
            initRecyclerView();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onFragmentStartLazy() {
        super.onFragmentStartLazy();
        RxBus.get().post(RxBusAction.ACTION_SHOW_GESTURE, this.items.get(TiSelectedPosition.POSITION_GESTURE).getHint());
    }

    public void initRecyclerView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(C1559R.C1561id.tiRecyclerView);
        TiGestureAdapter tiGestureAdapter = new TiGestureAdapter(this.items);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        recyclerView.setAdapter(tiGestureAdapter);
        tiGestureAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shizhefei.fragment.LazyFragment
    public void onDestroyViewLazy() {
        super.onDestroyViewLazy();
    }
}
