package com.kunminx.architecture.p032ui.callback;

import androidx.lifecycle.LiveData;
import java.util.HashMap;
import java.util.Map;

@Deprecated
/* renamed from: com.kunminx.architecture.ui.callback.ProtectedUnPeekLiveDataV4 */
/* loaded from: classes6.dex */
public class ProtectedUnPeekLiveDataV4<T> extends LiveData<T> {
    public boolean OooO00o;
    public final HashMap<Integer, Boolean> OooO0O0 = new HashMap<>();

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t) {
        if (t != null || this.OooO00o) {
            for (Map.Entry<Integer, Boolean> entry : this.OooO0O0.entrySet()) {
                entry.setValue(Boolean.FALSE);
            }
            super.setValue(t);
        }
    }
}
