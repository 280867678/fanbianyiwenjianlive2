package com.aliyun.player.videoview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.aliyun.player.nativeclass.DisplayViewHelper;

/* loaded from: classes3.dex */
public class AliDisplayView extends FrameLayout {
    public static final String TAG = AliDisplayView.class.getSimpleName();
    public DisplayViewHelper mDisplayViewHelper = null;
    public DisplayViewType mPreferDisplayViewType = null;
    public OnViewStatusListener mOutOnViewStatusListener = null;

    /* loaded from: classes3.dex */
    public enum DisplayViewType {
        Either,
        SurfaceView,
        TextureView
    }

    /* loaded from: classes3.dex */
    public interface OnViewStatusListener {
        void onSurfaceCreated();

        void onSurfaceDestroy();

        void onSurfaceSizeChanged();

        void onViewCreated(DisplayViewType displayViewType);
    }

    public AliDisplayView(Context context) {
        super(context);
        init();
    }

    private void init() {
        this.mDisplayViewHelper = new DisplayViewHelper(this);
    }

    public DisplayViewHelper getDisplayViewHelper() {
        return this.mDisplayViewHelper;
    }

    public OnViewStatusListener getOnViewStatusListener() {
        return this.mOutOnViewStatusListener;
    }

    public DisplayViewType getPreferDisplayViewType() {
        return this.mPreferDisplayViewType;
    }

    public void setOnViewStatusListener(OnViewStatusListener onViewStatusListener) {
        this.mOutOnViewStatusListener = onViewStatusListener;
    }

    public void setPreferDisplayView(DisplayViewType displayViewType) {
        this.mPreferDisplayViewType = displayViewType;
    }

    public void setSurfaceReuse(boolean z) {
        this.mDisplayViewHelper.setSurfaceReuse(z);
    }

    public AliDisplayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public AliDisplayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
