package com.didi.drouter.router;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.util.AbstractC1386f7;
import com.google.android.exoplayer2.util.C1387f8;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes6.dex */
public class ActivityCompat2 {
    public static AtomicInteger OooO0OO = new AtomicInteger(0);
    public static SparseArray<Pair<WeakReference<Activity>, AbstractC1386f7.OooO00o>> OooO0Oo = new SparseArray<>();
    public int OooO00o;
    public OooO0O0 OooO0O0;

    /* loaded from: classes6.dex */
    public static class HolderFragmentV4 extends Fragment implements OooO0O0 {
        public ActivityCompat2 OooO0Oo = new ActivityCompat2(this);

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public void OooO00o(Activity activity) {
            FragmentTransaction beginTransaction = ((FragmentActivity) activity).getSupportFragmentManager().beginTransaction();
            beginTransaction.add(this, "DRouterEmptyFragment");
            beginTransaction.commitNow();
        }

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public void OooO0O0(Activity activity, int i, @NonNull Intent intent, int i2) {
            if (Build.VERSION.SDK_INT >= 16) {
                startActivityForResult(intent, i2, intent.getBundleExtra("DRouter_start_activity_options"));
            } else {
                startActivityForResult(intent, i2);
            }
        }

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public ActivityCompat2 OooO0OO() {
            return this.OooO0Oo;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i, int i2, Intent intent) {
            super.onActivityResult(i, i2, intent);
            this.OooO0Oo.OooO0Oo(getActivity(), i2, intent);
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(@Nullable Bundle bundle) {
            super.onCreate(bundle);
            this.OooO0Oo.OooO0o0(bundle);
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.OooO0Oo.OooO0o();
        }

        @Override // androidx.fragment.app.Fragment
        public void onSaveInstanceState(@NonNull Bundle bundle) {
            super.onSaveInstanceState(bundle);
            this.OooO0Oo.OooO0oO(bundle);
        }

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public void remove() {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
                beginTransaction.remove(this);
                beginTransaction.commit();
            }
        }
    }

    /* loaded from: classes6.dex */
    public interface OooO0O0 {
        void OooO00o(Activity activity);

        void OooO0O0(Activity activity, int i, @NonNull Intent intent, int i2);

        ActivityCompat2 OooO0OO();

        void remove();
    }

    /* loaded from: classes6.dex */
    public static class OooO0OO extends android.app.Fragment implements OooO0O0 {
        public ActivityCompat2 OooO0Oo = new ActivityCompat2(this);

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public void OooO00o(Activity activity) {
            android.app.FragmentManager fragmentManager = activity.getFragmentManager();
            android.app.FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.add(this, "DRouterEmptyFragment");
            if (Build.VERSION.SDK_INT >= 24) {
                beginTransaction.commitNow();
                return;
            }
            beginTransaction.commit();
            fragmentManager.executePendingTransactions();
        }

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public void OooO0O0(Activity activity, int i, @NonNull Intent intent, int i2) {
            if (Build.VERSION.SDK_INT >= 16) {
                startActivityForResult(intent, i2, intent.getBundleExtra("DRouter_start_activity_options"));
            } else {
                startActivityForResult(intent, i2);
            }
        }

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public ActivityCompat2 OooO0OO() {
            return this.OooO0Oo;
        }

        @Override // android.app.Fragment
        public void onActivityResult(int i, int i2, Intent intent) {
            super.onActivityResult(i, i2, intent);
            this.OooO0Oo.OooO0Oo(getActivity(), i2, intent);
        }

        @Override // android.app.Fragment
        public void onCreate(@Nullable Bundle bundle) {
            super.onCreate(bundle);
            this.OooO0Oo.OooO0o0(bundle);
        }

        @Override // android.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.OooO0Oo.OooO0o();
        }

        @Override // android.app.Fragment
        public void onSaveInstanceState(Bundle bundle) {
            super.onSaveInstanceState(bundle);
            this.OooO0Oo.OooO0oO(bundle);
        }

        @Override // com.didi.drouter.router.ActivityCompat2.OooO0O0
        public void remove() {
            android.app.FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                android.app.FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
                beginTransaction.remove(this);
                beginTransaction.commit();
            }
        }
    }

    public static void OooO0oo(@NonNull Activity activity, @NonNull Intent intent, int i, AbstractC1386f7.OooO00o oooO00o) {
        OooO0O0 oooO0O0;
        int incrementAndGet = OooO0OO.incrementAndGet();
        OooO0Oo.put(incrementAndGet, new Pair<>(new WeakReference(activity), oooO00o));
        if (activity instanceof FragmentActivity) {
            oooO0O0 = new HolderFragmentV4();
        } else {
            oooO0O0 = new OooO0OO();
        }
        C1387f8.OooO0o0().OooO0O0("HoldFragment start, put %s callback and page | isV4:", Integer.valueOf(incrementAndGet), Boolean.valueOf(oooO0O0 instanceof HolderFragmentV4));
        oooO0O0.OooO0OO().OooO00o = incrementAndGet;
        oooO0O0.OooO00o(activity);
        oooO0O0.OooO0O0(activity, incrementAndGet, intent, i);
    }

    public final void OooO0Oo(Activity activity, int i, Intent intent) {
        Object obj;
        AbstractC1386f7.OooO00o oooO00o;
        Pair<WeakReference<Activity>, AbstractC1386f7.OooO00o> pair = OooO0Oo.get(this.OooO00o);
        if (!(pair == null || (oooO00o = (AbstractC1386f7.OooO00o) pair.second) == null)) {
            C1387f8.OooO0o0().OooO0O0("HoldFragment ActivityResult callback success", new Object[0]);
            oooO00o.OooO0O0(i, intent);
        }
        if (pair == null || (obj = pair.first) == null || ((WeakReference) obj).get() != activity) {
            C1387f8.OooO0o0().OooO0OO("HoldFragment onActivityResult warn, for host activity changed, but still callback last host", new Object[0]);
        }
        C1387f8.OooO0o0().OooO0O0("HoldFragment remove %s callback and page", Integer.valueOf(this.OooO00o));
        OooO0Oo.remove(this.OooO00o);
        this.OooO0O0.remove();
    }

    public final void OooO0o() {
    }

    public void OooO0o0(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.OooO00o = bundle.getInt("cur");
        }
    }

    public final void OooO0oO(Bundle bundle) {
        bundle.putInt("cur", this.OooO00o);
    }

    public ActivityCompat2(OooO0O0 oooO0O0) {
        this.OooO0O0 = oooO0O0;
    }
}
