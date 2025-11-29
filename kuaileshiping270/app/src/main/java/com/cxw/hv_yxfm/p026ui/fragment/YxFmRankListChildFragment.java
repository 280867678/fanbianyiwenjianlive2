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
import com.cxw.hv_yxfm.adapter.AnchorListAdapter;
import com.cxw.hv_yxfm.adapter.BaseRadioAdapter;
import com.cxw.hv_yxfm.bean.AnchorListEntity;
import com.cxw.hv_yxfm.bean.TypeListEntity;
import com.cxw.hv_yxfm.databinding.YxfmFragmentChildRankListBinding;
import com.cxw.hv_yxfm.net.YxFmViewModel;
import com.cxw.hv_yxfm.p026ui.activity.AuthorDetailActivity;
import com.cxw.hv_yxfm.p026ui.activity.RadioDetailActivity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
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
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment */
/* loaded from: classes6.dex */
public final class YxFmRankListChildFragment extends BaseFragment<YxFmViewModel, YxfmFragmentChildRankListBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooO;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final Map<String, Object> OooOO0o = new LinkedHashMap();

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO */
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

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final YxFmRankListChildFragment OooO00o(int i) {
            YxFmRankListChildFragment yxFmRankListChildFragment = new YxFmRankListChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            yxFmRankListChildFragment.setArguments(bundle);
            return yxFmRankListChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends TypeListEntity>> {

        /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<TypeListEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(TypeListEntity typeListEntity) {
                C1907tw.OooO0o0(typeListEntity, "it");
                YxFmRankListChildFragment.this.OooOo00().OoooOoo(typeListEntity.getData());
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
            YxFmRankListChildFragment yxFmRankListChildFragment = YxFmRankListChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(yxFmRankListChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends AnchorListEntity>> {

        /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO0OO$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AnchorListEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AnchorListEntity anchorListEntity) {
                C1907tw.OooO0o0(anchorListEntity, "it");
                YxFmRankListChildFragment.this.OooOOoo().OoooOoo(anchorListEntity.getData());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AnchorListEntity anchorListEntity) {
                OooO0O0(anchorListEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<AnchorListEntity> v0Var) {
            YxFmRankListChildFragment yxFmRankListChildFragment = YxFmRankListChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(yxFmRankListChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<AnchorListAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AnchorListAdapter invoke() {
            return new AnchorListAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooOO0 */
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
                YxFmRankListChildFragment yxFmRankListChildFragment = YxFmRankListChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", ((AnchorListEntity.C1032T) item).getHost_id())};
                FragmentActivity activity = yxFmRankListChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, AuthorDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_yxfm.bean.AnchorListEntity.T");
        }
    }

    /* renamed from: com.cxw.hv_yxfm.ui.fragment.YxFmRankListChildFragment$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                YxFmRankListChildFragment yxFmRankListChildFragment = YxFmRankListChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("RadioId", ((TypeListEntity.C1034T) item).getRadio_album_id())};
                FragmentActivity activity = yxFmRankListChildFragment.getActivity();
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

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO0O0());
        OooO().OooO0O0().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        RecyclerView recyclerView = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "binding.rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), this.OooO == 3 ? OooOOoo() : OooOo00(), false, 4, null);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooOo0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOOoo().OooooOo(new OooOO0());
        OooOo00().OooooOo(new OooOO0O());
    }

    public final AnchorListAdapter OooOOoo() {
        return (AnchorListAdapter) this.OooOO0O.getValue();
    }

    public final void OooOo0() {
        this.OooOO0o.clear();
        int i = this.OooO;
        if (i == 0) {
            this.OooOO0o.put("type", "recommand");
        } else if (i == 1) {
            this.OooOO0o.put("type", "hot");
        } else if (i == 2) {
            this.OooOO0o.put("type", "new");
        }
        if (this.OooO != 3) {
            this.OooOO0o.put(WebvttCueParser.TAG_VOICE, "rank_list");
        } else {
            this.OooOO0o.put(WebvttCueParser.TAG_VOICE, "rankhost_list");
        }
        OooO().OooO0o0("https://yuepmaa.space/mainview", this.OooOO0o, this.OooO, true);
    }

    public final BaseRadioAdapter OooOo00() {
        return (BaseRadioAdapter) this.OooOO0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
