package com.slzhibo.library.ui.view.custom;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;

class ComponentsPanelControl$PageChangeListener implements OnPageChangeListener {
    private boolean left;
    private boolean right;
    final /* synthetic */ ComponentsPanelControl this$0;

    private ComponentsPanelControl$PageChangeListener(ComponentsPanelControl componentsPanelControl) {
        this.this$0 = componentsPanelControl;
        this.left = false;
        this.right = false;
    }

    public void onPageScrolled(int i, float f, int i2) {
        if (ComponentsPanelControl.access$200(this.this$0) != 0) {
            if (ComponentsPanelControl.access$300(this.this$0) > i2) {
                this.right = true;
                this.left = false;
            } else if (ComponentsPanelControl.access$300(this.this$0) < i2) {
                this.right = false;
                this.left = true;
            } else if (ComponentsPanelControl.access$300(this.this$0) == i2) {
                this.left = false;
                this.right = false;
            }
        }
        ComponentsPanelControl.access$302(this.this$0, i2);
    }

    public void onPageSelected(int i) {
        ComponentsPanelControl.access$402(this.this$0, i);
        for (int i2 = 0; i2 < ComponentsPanelControl.access$500(this.this$0).getChildCount(); i2++) {
            ComponentsPanelControl.access$500(this.this$0).getChildAt(i2).setSelected(false);
        }
        ComponentsPanelControl.access$500(this.this$0).getChildAt(i).setSelected(true);
    }

    public void onPageScrollStateChanged(int i) {
        ComponentsPanelControl componentsPanelControl = this.this$0;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        ComponentsPanelControl.access$202(componentsPanelControl, z);
        if (i == 2) {
            this.left = false;
            this.right = false;
        }
    }
}
