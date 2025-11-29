package com.slzhibo.library.ui.view.custom;

import io.reactivex.functions.Consumer;

class ComponentsView$2 implements Consumer<Long> {
    final /* synthetic */ ComponentsView this$0;
    final /* synthetic */ int val$time;

    ComponentsView$2(ComponentsView componentsView, int i) {
        this.this$0 = componentsView;
        this.val$time = i;
    }

    public void accept(Long l) throws Exception {
        ComponentsView.access$500(this.this$0).setProgress((float) (((long) this.val$time) - l.longValue()));
    }
}
