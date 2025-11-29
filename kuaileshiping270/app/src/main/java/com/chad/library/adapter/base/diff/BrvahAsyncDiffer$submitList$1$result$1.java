package com.chad.library.adapter.base.diff;

import androidx.recyclerview.widget.DiffUtil;
import com.google.android.exoplayer2.util.oOO0O0;
import com.google.android.exoplayer2.util.oOO0O00O;

/* loaded from: classes3.dex */
public final class BrvahAsyncDiffer$submitList$1$result$1 extends DiffUtil.Callback {
    public final /* synthetic */ oOO0O00O OooO00o;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        oOO0O0 ooo0o0;
        Object obj = this.OooO00o.OooO0o0.get(i);
        Object obj2 = this.OooO00o.OooO0o.get(i2);
        if (obj != null && obj2 != null) {
            ooo0o0 = this.OooO00o.OooO0Oo.OooO0OO;
            return ooo0o0.OooO00o().areContentsTheSame(obj, obj2);
        } else if (obj == null && obj2 == null) {
            return true;
        } else {
            throw new AssertionError();
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int i, int i2) {
        oOO0O0 ooo0o0;
        Object obj = this.OooO00o.OooO0o0.get(i);
        Object obj2 = this.OooO00o.OooO0o.get(i2);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        ooo0o0 = this.OooO00o.OooO0Oo.OooO0OO;
        return ooo0o0.OooO00o().areItemsTheSame(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public Object getChangePayload(int i, int i2) {
        oOO0O0 ooo0o0;
        Object obj = this.OooO00o.OooO0o0.get(i);
        Object obj2 = this.OooO00o.OooO0o.get(i2);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        ooo0o0 = this.OooO00o.OooO0Oo.OooO0OO;
        return ooo0o0.OooO00o().getChangePayload(obj, obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.OooO00o.OooO0o.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.OooO00o.OooO0o0.size();
    }
}
