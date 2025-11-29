package org.greenrobot.eventbus.util;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import org.greenrobot.eventbus.C7759c;

/* renamed from: org.greenrobot.eventbus.util.ErrorDialogManager$SupportManagerFragment */
/* loaded from: classes2.dex */
public class C7862x89eb0db5 extends Fragment {

    /* renamed from: a */
    private C7759c f27967a;

    /* renamed from: b */
    private boolean f27968b;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f27967a.mo26427r(this);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f27968b) {
            this.f27968b = false;
            return;
        }
        throw null;
    }
}
