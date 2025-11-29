package com.navigationhybrid;

public interface ReactRootViewHolder {

    public interface VisibilityObserver {
        void inspectVisibility(int i);
    }

    void setVisibilityObserver(VisibilityObserver visibilityObserver);
}
