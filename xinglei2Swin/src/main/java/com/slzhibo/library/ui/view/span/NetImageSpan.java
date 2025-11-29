package com.slzhibo.library.ui.view.span;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnGlideDownloadCallback;
import com.slzhibo.library.utils.GlideUtils;

public class NetImageSpan extends FDynamicDrawableSpan {
    private Bitmap mBitmap;
    private Drawable mDrawable;
    private String mUrl;

    protected Bitmap onGetBitmap() {
        return null;
    }

    public NetImageSpan(View view) {
        super(view);
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    protected int getDefaultDrawableResId() {
        return R.drawable.fq_ic_live_msg_placeholder_prefix;
    }

    protected Drawable onGetDrawable() {
        this.mUrl = GlideUtils.formatDownUrl(this.mUrl);
        this.mDrawable = GlideUtils.getLocalCacheFile2Drawable(this.mUrl);
        if (this.mDrawable == null) {
            GlideUtils.downloadFile2Drawable(getContext(), this.mUrl, new OnGlideDownloadCallback<Drawable>() {
                public void onLoadStarted(@Nullable Drawable drawable) {
                }

                public void onLoadSuccess(Drawable drawable) {
                    NetImageSpan.this.mDrawable = drawable;
                    NetImageSpan.this.updateCacheDrawable();
                    NetImageSpan.this.getView().postInvalidate();
                }

                public void onLoadFailed(@Nullable Drawable drawable) {
                    if (NetImageSpan.this.getContext() != null) {
                        drawable = NetImageSpan.this;
                        drawable.mDrawable = ContextCompat.getDrawable(drawable.getContext(), R.drawable.fq_ic_live_msg_placeholder_prefix);
                    }
                }
            });
        }
        return this.mDrawable;
    }
}
