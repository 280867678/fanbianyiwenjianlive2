package com.cxw.hv_yxfm.p026ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_yxfm.adapter.BaseRadioAdapter;
import com.cxw.hv_yxfm.bean.TypeListEntity;
import com.cxw.hv_yxfm.databinding.YxfmFragmentBaseListBinding;
import com.cxw.hv_yxfm.net.YxFmViewModel;
import com.cxw.hv_yxfm.p026ui.activity.RadioDetailActivity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment */
/* loaded from: classes6.dex */
public final class YxFmBaseListFragment extends BaseFragment<YxFmViewModel, YxfmFragmentBaseListBinding> {
    public static final OooO00o OooOOOO = new OooO00o(null);
    public int OooO;
    public int OooOO0 = 1;
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final String[] OooOO0o = {"erotic_long", "erotic_short", "passion_mic", "other"};
    public final Map<String, Object> OooOOO0 = new LinkedHashMap();
    public boolean OooOOO = true;

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<BaseRadioAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseRadioAdapter invoke() {
            return new BaseRadioAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final YxFmBaseListFragment OooO00o(int i) {
            YxFmBaseListFragment yxFmBaseListFragment = new YxFmBaseListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            yxFmBaseListFragment.setArguments(bundle);
            return yxFmBaseListFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends TypeListEntity>> {

        /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<TypeListEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(TypeListEntity typeListEntity) {
                C1907tw.OooO0o0(typeListEntity, "it");
                SmartRefreshLayout smartRefreshLayout = YxFmBaseListFragment.OooOOo0(YxFmBaseListFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    YxFmBaseListFragment.this.OooOo0O().OoooOoo(typeListEntity.getData());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    YxFmBaseListFragment.this.OooOo0O().OooO0Oo(typeListEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(TypeListEntity typeListEntity) {
                OooO0O0(typeListEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<TypeListEntity> v0Var) {
            YxFmBaseListFragment yxFmBaseListFragment = YxFmBaseListFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(yxFmBaseListFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            YxFmBaseListFragment.this.OooOO0 = 1;
            YxFmBaseListFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            YxFmBaseListFragment.this.OooOO0++;
            YxFmBaseListFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmBaseListFragment$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                YxFmBaseListFragment yxFmBaseListFragment = YxFmBaseListFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("RadioId", ((TypeListEntity.C1034T) item).getRadio_album_id())};
                FragmentActivity activity = yxFmBaseListFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, RadioDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_yxfm.bean.TypeListEntity.T");
        }
    }

    public static final /* synthetic */ YxfmFragmentBaseListBinding OooOOo0(YxFmBaseListFragment yxFmBaseListFragment) {
        return yxFmBaseListFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        YxfmFragmentBaseListBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final BaseRadioAdapter OooOo0O() {
        return (BaseRadioAdapter) this.OooOO0O.getValue();
    }

    public final void OooOo0o() {
        this.OooOOO0.clear();
        this.OooOOO0.put("type", "new");
        this.OooOOO0.put("category", this.OooOO0o[this.OooO - 1]);
        this.OooOOO0.put("child_category", "");
        this.OooOOO0.put("page", Integer.valueOf(this.OooOO0));
        this.OooOOO0.put(WebvttCueParser.TAG_VOICE, "radio_album_list");
        this.OooOOO0.put("page_size", 10);
        this.OooOOO0.put("is_best", 0);
        OooO().OooO0o0("https://yuepmaa.space/mainview", this.OooOOO0, -1, this.OooOOO);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
