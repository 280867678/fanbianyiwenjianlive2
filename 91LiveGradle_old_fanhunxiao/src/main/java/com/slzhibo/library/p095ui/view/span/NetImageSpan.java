package com.slzhibo.library.p095ui.view.span;

import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.support.p002v4.content.ContextCompat;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.p095ui.interfaces.OnGlideDownloadCallback;
import com.slzhibo.library.utils.GlideUtils;

/* renamed from: com.slzhibo.library.ui.view.span.NetImageSpan */
public class NetImageSpan extends FDynamicDrawableSpan {
    private Drawable mDrawable;
    private String mUrl;

    public NetImageSpan(View view) {
        super(view);
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.span.FDynamicDrawableSpan
    public int getDefaultDrawableResId() {
        return R$drawable.fq_ic_live_msg_placeholder_prefix;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.span.FDynamicDrawableSpan
    public Drawable onGetDrawable() {
        this.mUrl = GlideUtils.formatDownUrl(this.mUrl);
        this.mDrawable = GlideUtils.getLocalCacheFile2Drawable(this.mUrl);
        if (this.mDrawable == null) {
            GlideUtils.downloadFile2Drawable(getContext(), this.mUrl, new OnGlideDownloadCallback<Drawable>() {
                /* class com.slzhibo.library.p095ui.view.span.NetImageSpan.C40531 */

                @Override // com.slzhibo.library.p095ui.interfaces.OnGlideDownloadCallback
                public void onLoadStarted(@Nullable Drawable drawable) {
                }

                public void onLoadSuccess(Drawable drawable) {
                    NetImageSpan.this.mDrawable = drawable;
                    NetImageSpan.this.updateCacheDrawable();
                    NetImageSpan.this.getView().postInvalidate();
                }

                @Override // com.slzhibo.library.p095ui.interfaces.OnGlideDownloadCallback
                public void onLoadFailed(@Nullable Drawable drawable) {
                    if (NetImageSpan.this.getContext() != null) {
                        NetImageSpan netImageSpan = NetImageSpan.this;
                        netImageSpan.mDrawable = ContextCompat.getDrawable(netImageSpan.getContext(), R$drawable.fq_ic_live_msg_placeholder_prefix);
                    }
                }
            });
        }
        return this.mDrawable;
    }
}
