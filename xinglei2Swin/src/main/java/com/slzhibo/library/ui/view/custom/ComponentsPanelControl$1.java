package com.slzhibo.library.ui.view.custom;

import androidx.recyclerview.widget.RecyclerView.Adapter;
import io.reactivex.functions.Consumer;

class ComponentsPanelControl$1 implements Consumer<Adapter> {
    final /* synthetic */ ComponentsPanelControl this$0;

    ComponentsPanelControl$1(ComponentsPanelControl componentsPanelControl) {
        this.this$0 = componentsPanelControl;
    }

    public void accept(Adapter adapter) throws Exception {
        adapter.notifyDataSetChanged();
    }
}
