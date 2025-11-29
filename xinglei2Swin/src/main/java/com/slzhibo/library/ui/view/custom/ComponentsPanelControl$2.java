package com.slzhibo.library.ui.view.custom;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.slzhibo.library.model.ComponentsEntity;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

class ComponentsPanelControl$2 implements Function<View, ObservableSource<Adapter>> {
    final /* synthetic */ ComponentsPanelControl this$0;
    final /* synthetic */ boolean val$isRedDot;

    ComponentsPanelControl$2(ComponentsPanelControl componentsPanelControl, boolean z) {
        this.this$0 = componentsPanelControl;
        this.val$isRedDot = z;
    }

    public ObservableSource<Adapter> apply(View view) throws Exception {
        view = ((RecyclerView) view).getAdapter();
        if (view instanceof ComponentsPanelControl$GameAdapter) {
            for (ComponentsEntity componentsEntity : ((ComponentsPanelControl$GameAdapter) view).getData()) {
                if (componentsEntity.isCacheLotteryComponents()) {
                    componentsEntity.isRedDot = this.val$isRedDot;
                } else {
                    componentsEntity.isRedDot = false;
                }
            }
        }
        return Observable.just(view);
    }
}
