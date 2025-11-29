package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.RunnableC2007wn;

/* loaded from: classes6.dex */
public final class SupportRequestBarManagerFragment extends Fragment {
    public RunnableC2007wn OooO0Oo;

    public C1934un OooO0Oo(Object obj) {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new RunnableC2007wn(obj);
        }
        return this.OooO0Oo.OooO0O0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0OO(getResources().getConfiguration());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0Oo(configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0o0();
            this.OooO0Oo = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC2007wn wnVar = this.OooO0Oo;
        if (wnVar != null) {
            wnVar.OooO0o();
        }
    }
}
