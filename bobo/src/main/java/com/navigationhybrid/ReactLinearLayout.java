package com.navigationhybrid;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.navigationhybrid.ReactRootViewHolder;

public class ReactLinearLayout extends LinearLayout implements ReactRootViewHolder {
    protected static final String TAG = "ReactNative";
    private ReactView mReactRootView;
    private ReactRootViewHolder.VisibilityObserver mVisibilityObserver;

    public ReactLinearLayout(Context context) {
        super(context);
    }

    public ReactLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ReactLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public ReactLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof ReactView) {
            this.mReactRootView = (ReactView) view;
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ReactView reactView = this.mReactRootView;
        if (reactView != null) {
            removeView(reactView);
        }
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        ReactRootViewHolder.VisibilityObserver visibilityObserver = this.mVisibilityObserver;
        if (visibilityObserver != null) {
            visibilityObserver.inspectVisibility(i);
        }
    }

    @Override // com.navigationhybrid.ReactRootViewHolder
    public void setVisibilityObserver(ReactRootViewHolder.VisibilityObserver visibilityObserver) {
        this.mVisibilityObserver = visibilityObserver;
    }
}
