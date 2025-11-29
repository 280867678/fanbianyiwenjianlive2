package com.hjq.xtoast;

import android.view.View;
import com.hjq.xtoast.XToast;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class ViewClickWrapper implements View.OnClickListener {
    private final XToast.OnClickListener mListener;
    private final XToast<?> mToast;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewClickWrapper(XToast<?> xToast, XToast.OnClickListener onClickListener) {
        this.mToast = xToast;
        this.mListener = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.mListener.onClick(this.mToast, view);
    }
}
