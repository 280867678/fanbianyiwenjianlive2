package com.google.android.exoplayer2.util;

import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.util.do */
/* loaded from: classes6.dex */
public final class FragmentC1329do extends Fragment {
    public RunnableC2007wn OooO0Oo;

    public C1934un OooO00o(Object obj) {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new RunnableC2007wn(obj);
        }
        return this.OooO0Oo.OooO0O0();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0OO(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0Oo(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0o0();
            this.OooO0Oo = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0o();
        }
    }
}
