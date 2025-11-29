package com.slzhibo.library.ui.view.custom;

import android.view.View;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

class ComponentsPanelControl$3 implements OnItemClickListener {
    final /* synthetic */ ComponentsPanelControl this$0;

    ComponentsPanelControl$3(ComponentsPanelControl componentsPanelControl) {
        this.this$0 = componentsPanelControl;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ComponentsEntity componentsEntity = (ComponentsEntity) baseQuickAdapter.getItem(i);
        if (ComponentsPanelControl.access$100(this.this$0) != null) {
            ComponentsPanelControl.access$100(this.this$0).onItemClick(i, componentsEntity);
        }
    }
}
