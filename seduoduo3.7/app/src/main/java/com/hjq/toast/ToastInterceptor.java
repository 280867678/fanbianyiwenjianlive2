package com.hjq.toast;

import android.widget.Toast;

/* loaded from: classes2.dex */
public class ToastInterceptor implements IToastInterceptor {
    @Override // com.hjq.toast.IToastInterceptor
    /* renamed from: a */
    public boolean mo8732a(Toast toast, CharSequence charSequence) {
        return charSequence == null || "".equals(charSequence.toString());
    }
}
