package com.google.android.exoplayer2.util;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.didi.drouter.router.ResultAgent;
import java.util.Collection;

/* renamed from: com.google.android.exoplayer2.util.e7 */
/* loaded from: classes6.dex */
public class C1349e7 extends C2027x6<C1349e7> {
    public final int OooO;
    public ResultAgent OooO0Oo;
    public boolean OooO0o;
    public Class<?> OooO0o0;
    public Fragment OooO0oO;
    public View OooO0oo;

    public C1349e7(@NonNull C1313d7 d7Var, @Nullable Collection<C1313d7> collection, AbstractC1386f7 f7Var) {
        this.OooO0Oo = new ResultAgent(d7Var, collection, this, f7Var);
        this.OooO = collection != null ? collection.size() : 0;
    }

    public boolean OooO() {
        return this.OooO0o;
    }

    public int OooO0oo() {
        return this.OooO;
    }
}
