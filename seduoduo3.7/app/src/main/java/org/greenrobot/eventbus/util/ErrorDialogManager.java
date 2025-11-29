package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.os.Bundle;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes3.dex */
public class ErrorDialogManager {

    /* renamed from: a */
    public static ErrorDialogFragmentFactory<?> f44330a;

    @TargetApi(11)
    /* loaded from: classes3.dex */
    public static class HoneycombManagerFragment extends Fragment {

        /* renamed from: a */
        public EventBus f44331a;

        @Override // android.app.Fragment
        public void onPause() {
            this.f44331a.m404c(this);
            super.onPause();
        }

        @Override // android.app.Fragment
        public void onResume() {
            super.onResume();
            this.f44331a = ErrorDialogManager.f44330a.f44327a.m366a();
            this.f44331a.m407b(this);
        }
    }

    /* loaded from: classes3.dex */
    public static class SupportManagerFragment extends androidx.fragment.app.Fragment {

        /* renamed from: ba */
        public EventBus f44332ba;

        /* renamed from: ca */
        public boolean f44333ca;

        @Override // androidx.fragment.app.Fragment
        /* renamed from: c */
        public void mo362c(Bundle bundle) {
            super.mo362c(bundle);
            this.f44332ba = ErrorDialogManager.f44330a.f44327a.m366a();
            this.f44332ba.m407b(this);
            this.f44333ca = true;
        }

        @Override // androidx.fragment.app.Fragment
        /* renamed from: na */
        public void mo361na() {
            this.f44332ba.m404c(this);
            super.mo361na();
        }

        @Override // androidx.fragment.app.Fragment
        /* renamed from: oa */
        public void mo360oa() {
            super.mo360oa();
            if (this.f44333ca) {
                this.f44333ca = false;
                return;
            }
            this.f44332ba = ErrorDialogManager.f44330a.f44327a.m366a();
            this.f44332ba.m407b(this);
        }
    }
}
