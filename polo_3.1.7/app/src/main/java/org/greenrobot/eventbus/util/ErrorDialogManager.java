package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.os.Bundle;
import h.a.a.c;
import h.a.a.s.b;

/* loaded from: classes2.dex */
public class ErrorDialogManager {

    /* renamed from: a  reason: collision with root package name */
    public static b<?> f14967a;

    @TargetApi(11)
    /* loaded from: classes2.dex */
    public static class HoneycombManagerFragment extends Fragment {

        /* renamed from: b  reason: collision with root package name */
        public c f14968b;

        @Override // android.app.Fragment
        public void onPause() {
            this.f14968b.d(this);
            super.onPause();
        }

        @Override // android.app.Fragment
        public void onResume() {
            super.onResume();
            ErrorDialogManager.f14967a.f14707a.a();
            throw null;
        }
    }

    /* loaded from: classes2.dex */
    public static class SupportManagerFragment extends android.support.v4.app.Fragment {

        /* renamed from: b  reason: collision with root package name */
        public c f14969b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f14970c;

        @Override // android.support.v4.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            ErrorDialogManager.f14967a.f14707a.a();
            throw null;
        }

        @Override // android.support.v4.app.Fragment
        public void onPause() {
            this.f14969b.d(this);
            super.onPause();
        }

        @Override // android.support.v4.app.Fragment
        public void onResume() {
            super.onResume();
            if (this.f14970c) {
                this.f14970c = false;
            } else {
                ErrorDialogManager.f14967a.f14707a.a();
                throw null;
            }
        }
    }
}
