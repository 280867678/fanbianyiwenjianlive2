package org.greenrobot.eventbus.util;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import org.greenrobot.eventbus.C8162c;

/* renamed from: org.greenrobot.eventbus.util.ErrorDialogManager$SupportManagerFragment */
/* loaded from: classes2.dex */
public class C8187x89eb0db5 extends Fragment {

    /* renamed from: a */
    private C8162c f31714a;

    /* renamed from: b */
    private boolean f31715b;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f31714a.m162r(this);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f31715b) {
            this.f31715b = false;
            return;
        }
        throw null;
    }
}
