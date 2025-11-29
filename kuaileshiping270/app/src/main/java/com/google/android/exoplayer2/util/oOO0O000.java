package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.diff.BrvahListUpdateCallback;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class oOO0O000<T> {
    public final Executor OooO00o = new OooO00o();
    public final BaseQuickAdapter<T, ?> OooO0O0;
    public final oOO0O0<T> OooO0OO;

    /* loaded from: classes3.dex */
    public static final class OooO00o implements Executor {
        public final Handler OooO0Oo = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C1907tw.OooO0o(runnable, "command");
            this.OooO0Oo.post(runnable);
        }
    }

    public oOO0O000(BaseQuickAdapter<T, ?> baseQuickAdapter, oOO0O0<T> ooo0o0) {
        C1907tw.OooO0o(baseQuickAdapter, "adapter");
        C1907tw.OooO0o(ooo0o0, "config");
        this.OooO0O0 = baseQuickAdapter;
        this.OooO0OO = ooo0o0;
        new BrvahListUpdateCallback(baseQuickAdapter);
        this.OooO0OO.OooO0O0();
        new CopyOnWriteArrayList();
    }
}
