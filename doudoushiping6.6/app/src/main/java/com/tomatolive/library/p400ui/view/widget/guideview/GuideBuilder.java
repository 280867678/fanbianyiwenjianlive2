package com.tomatolive.library.p400ui.view.widget.guideview;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0228b;
import android.support.annotation.AbstractC0248v;
import android.support.annotation.AbstractC0250x;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.widget.guideview.GuideBuilder */
/* loaded from: classes5.dex */
public class GuideBuilder {
    private boolean mBuilt;
    private List<Component> mComponents = new ArrayList();
    private Configuration mConfiguration = new Configuration();
    private OnSlideListener mOnSlideListener;
    private OnVisibilityChangedListener mOnVisibilityChangedListener;

    /* renamed from: com.tomatolive.library.ui.view.widget.guideview.GuideBuilder$OnSlideListener */
    /* loaded from: classes5.dex */
    public interface OnSlideListener {
        void onSlideListener(SlideState slideState);
    }

    /* renamed from: com.tomatolive.library.ui.view.widget.guideview.GuideBuilder$OnVisibilityChangedListener */
    /* loaded from: classes5.dex */
    public interface OnVisibilityChangedListener {
        void onDismiss();

        void onShown();
    }

    /* renamed from: com.tomatolive.library.ui.view.widget.guideview.GuideBuilder$SlideState */
    /* loaded from: classes5.dex */
    public enum SlideState {
        UP,
        DOWN
    }

    public GuideBuilder setAlpha(@AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        if (!this.mBuilt) {
            if (i < 0 || i > 255) {
                i = 0;
            }
            this.mConfiguration.mAlpha = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setTargetView(View view) {
        if (!this.mBuilt) {
            this.mConfiguration.mTargetView = view;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighlightBitmap(Bitmap bitmap) {
        this.mConfiguration.mBitmap = bitmap;
        return this;
    }

    public GuideBuilder setTargetViewId(@AbstractC0248v int i) {
        if (!this.mBuilt) {
            this.mConfiguration.mTargetViewId = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighTargetCorner(int i) {
        if (!this.mBuilt) {
            if (i < 0) {
                this.mConfiguration.mCorner = 0;
            }
            this.mConfiguration.mCorner = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighTargetGraphStyle(int i) {
        if (!this.mBuilt) {
            this.mConfiguration.mGraphStyle = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setFullingColorId(@AbstractC0248v int i) {
        if (!this.mBuilt) {
            this.mConfiguration.mFullingColorId = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setAutoDismiss(boolean z) {
        if (!this.mBuilt) {
            this.mConfiguration.mAutoDismiss = z;
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public GuideBuilder setOverlayTarget(boolean z) {
        if (!this.mBuilt) {
            this.mConfiguration.mOverlayTarget = z;
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public GuideBuilder setEnterAnimationId(@AbstractC0228b int i) {
        if (!this.mBuilt) {
            this.mConfiguration.mEnterAnimationId = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setExitAnimationId(@AbstractC0228b int i) {
        if (!this.mBuilt) {
            this.mConfiguration.mExitAnimationId = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder addComponent(Component component) {
        if (!this.mBuilt) {
            this.mComponents.add(component);
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public GuideBuilder setOnVisibilityChangedListener(OnVisibilityChangedListener onVisibilityChangedListener) {
        if (!this.mBuilt) {
            this.mOnVisibilityChangedListener = onVisibilityChangedListener;
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public GuideBuilder setOnSlideListener(OnSlideListener onSlideListener) {
        if (!this.mBuilt) {
            this.mOnSlideListener = onSlideListener;
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public GuideBuilder setOutsideTouchable(boolean z) {
        this.mConfiguration.mOutsideTouchable = z;
        return this;
    }

    public GuideBuilder setHighTargetPadding(int i) {
        if (!this.mBuilt) {
            if (i < 0) {
                this.mConfiguration.mPadding = 0;
            }
            this.mConfiguration.mPadding = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighTargetPaddingLeft(int i) {
        if (!this.mBuilt) {
            if (i < 0) {
                this.mConfiguration.mPaddingLeft = 0;
            }
            this.mConfiguration.mPaddingLeft = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighTargetPaddingTop(int i) {
        if (!this.mBuilt) {
            if (i < 0) {
                this.mConfiguration.mPaddingTop = 0;
            }
            this.mConfiguration.mPaddingTop = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighTargetPaddingRight(int i) {
        if (!this.mBuilt) {
            if (i < 0) {
                this.mConfiguration.mPaddingRight = 0;
            }
            this.mConfiguration.mPaddingRight = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder setHighTargetPaddingBottom(int i) {
        if (!this.mBuilt) {
            if (i < 0) {
                this.mConfiguration.mPaddingBottom = 0;
            }
            this.mConfiguration.mPaddingBottom = i;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public Guide createGuide() {
        Guide guide = new Guide();
        guide.setComponents((Component[]) this.mComponents.toArray(new Component[this.mComponents.size()]));
        guide.setConfiguration(this.mConfiguration);
        guide.setCallback(this.mOnVisibilityChangedListener);
        guide.setOnSlideListener(this.mOnSlideListener);
        this.mComponents = null;
        this.mConfiguration = null;
        this.mOnVisibilityChangedListener = null;
        this.mBuilt = true;
        return guide;
    }
}
