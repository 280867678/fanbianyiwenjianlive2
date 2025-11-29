package org.greenrobot.eventbus.util;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import org.greenrobot.eventbus.C7786c;

/* renamed from: org.greenrobot.eventbus.util.ErrorDialogManager$SupportManagerFragment */
/* loaded from: classes2.dex */
public class C7811x89eb0db5 extends Fragment {

    /* renamed from: a */
    private C7786c f30816a;

    /* renamed from: b */
    private boolean f30817b;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f30816a.m162r(this);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f30817b) {
            this.f30817b = false;
            return;
        }
        throw null;
    }
}
