package com.hex.wanshiwu.abs.ui;

import android.os.Handler;
import android.os.Looper;
import org.jdeferred.android.AndroidDeferredManager;

/* renamed from: com.hex.wanshiwu.abs.ui.VUiKit */
/* loaded from: classes2.dex */
public class VUiKit {

    /* renamed from: a */
    public static final AndroidDeferredManager f28527a = new AndroidDeferredManager();

    /* renamed from: b */
    public static final Handler f28528b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static AndroidDeferredManager m14977a() {
        return f28527a;
    }
}
