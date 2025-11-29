package com.cxw.hv_mhsp.p017ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_mhsp.databinding.MhspFragmentHomeBinding;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.activity.SearchActivity;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1660n0;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.u50;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment */
/* loaded from: classes5.dex */
public final class HomeFragment extends BaseFragment<MhSpViewModel, MhspFragmentHomeBinding> {

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOoo().observe(this, new HomeFragment$createObserver$1(this));
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO().OooO0O0);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        a60 OooO0OO = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(new JSONObject().toString()));
        C1907tw.OooO0Oo(OooO0OO, "RequestBody.create(\n    …toString())\n            )");
        OooO().OooOOO(OooO0OO);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        ImageView imageView = OooO0oO().OooO0Oo;
        C1907tw.OooO0Oo(imageView, "binding.search");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
    }
}
