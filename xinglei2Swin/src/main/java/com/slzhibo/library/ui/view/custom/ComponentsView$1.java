package com.slzhibo.library.ui.view.custom;

import io.reactivex.functions.Action;

class ComponentsView$1 implements Action {
    final /* synthetic */ ComponentsView this$0;

    ComponentsView$1(ComponentsView componentsView) {
        this.this$0 = componentsView;
    }

    public void run() throws Exception {
        ComponentsView.access$002(this.this$0, false);
        ComponentsView.access$102(this.this$0, -1);
        ComponentsView.access$200(this.this$0).setVisibility(4);
        ComponentsView.access$300(this.this$0).setVisibility(0);
        if (ComponentsView.access$400(this.this$0) != null) {
            ComponentsView.access$400(this.this$0).onBoomCountDownEnd();
        }
    }
}
