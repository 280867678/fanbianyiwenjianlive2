package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.os.Bundle;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.p527s.ErrorDialogFragmentFactory;

/* loaded from: classes2.dex */
public class ErrorDialogManager {

    /* renamed from: a */
    public static ErrorDialogFragmentFactory<?> f21330a;

    @TargetApi(11)
    /* loaded from: classes2.dex */
    public static class HoneycombManagerFragment extends Fragment {

        /* renamed from: b */
        public EventBus f21331b;

        @Override // android.app.Fragment
        public void onPause() {
            this.f21331b.m308d(this);
            super.onPause();
        }

        @Override // android.app.Fragment
        public void onResume() {
            super.onResume();
            ErrorDialogManager.f21330a.f21003a.m273a();
            throw null;
        }
    }

    /* loaded from: classes2.dex */
    public static class SupportManagerFragment extends android.support.p001v4.app.Fragment {

        /* renamed from: b */
        public EventBus f21332b;

        /* renamed from: c */
        public boolean f21333c;

        @Override // android.support.p001v4.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            ErrorDialogManager.f21330a.f21003a.m273a();
            throw null;
        }

        @Override // android.support.p001v4.app.Fragment
        public void onPause() {
            this.f21332b.m308d(this);
            super.onPause();
        }

        @Override // android.support.p001v4.app.Fragment
        public void onResume() {
            super.onResume();
            if (this.f21333c) {
                this.f21333c = false;
            } else {
                ErrorDialogManager.f21330a.f21003a.m273a();
                throw null;
            }
        }
    }
}
