package com.didi.drouter.page;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.util.AbstractC1846s6;

/* loaded from: classes6.dex */
public abstract class RouterPageAbs {

    /* renamed from: com.didi.drouter.page.RouterPageAbs$1 */
    /* loaded from: classes6.dex */
    public class C10421 implements LifecycleObserver {
        public final /* synthetic */ AbstractC1846s6 OooO0Oo;
        public final /* synthetic */ RouterPageAbs OooO0o0;

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            this.OooO0o0.OooO00o(this.OooO0Oo);
        }
    }

    /* loaded from: classes6.dex */
    public static class EmptyFragment extends Fragment {
        @Override // androidx.fragment.app.Fragment
        @Nullable
        @SuppressLint({"SetTextI18n"})
        public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
            TextView textView = new TextView(getContext());
            textView.setText("RouterEmptyFragment");
            return textView;
        }
    }

    public abstract void OooO00o(AbstractC1846s6 s6Var);
}
