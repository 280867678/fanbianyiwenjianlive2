package com.cxw.hv_m91porn;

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
import com.cxw.hv_m91porn.adapter.VideosAdapter;
import com.cxw.hv_m91porn.bean.BaseResult;
import com.cxw.hv_m91porn.bean.M91PornEntity;
import com.cxw.hv_m91porn.databinding.M91pornFragmentVideosBinding;
import com.cxw.hv_m91porn.net.M91pornViewModel;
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
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1454h5;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public final class VideosFragment extends BaseFragment<M91pornViewModel, M91pornFragmentVideosBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooOO0O;
    public final String[] OooO = {"ori", "hot", "top", "long", "longer", "tf", "mf", "rf", "hd", "top", "md"};
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0o = 1;

    /* loaded from: classes7.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final VideosFragment OooO00o(int i) {
            VideosFragment videosFragment = new VideosFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            videosFragment.setArguments(bundle);
            return videosFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends String>> {

        /* loaded from: classes7.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<String, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(String str) {
                List<M91PornEntity> list;
                C1907tw.OooO0o0(str, WebvttCueParser.TAG_VOICE);
                BaseResult OooO00o = C1454h5.OooO00o(str);
                SmartRefreshLayout smartRefreshLayout = VideosFragment.OooOOo0(VideosFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosAdapter OooOo0o = VideosFragment.this.OooOo0o();
                    if (VideosFragment.this.OooOO0O == 0) {
                        list = C1454h5.OooO0O0(str);
                    } else {
                        C1907tw.OooO0Oo(OooO00o, "parseHot");
                        list = OooO00o.getM91PornEntityList();
                    }
                    OooOo0o.OoooOoo(list);
                    return;
                }
                int i = VideosFragment.this.OooOO0o;
                C1907tw.OooO0Oo(OooO00o, "parseHot");
                Integer totalPage = OooO00o.getTotalPage();
                C1907tw.OooO0Oo(totalPage, "parseHot.totalPage");
                if (i > totalPage.intValue()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosAdapter OooOo0o2 = VideosFragment.this.OooOo0o();
                    List<M91PornEntity> m91PornEntityList = OooO00o.getM91PornEntityList();
                    C1907tw.OooO0Oo(m91PornEntityList, "parseHot.m91PornEntityList");
                    OooOo0o2.OooO0Oo(m91PornEntityList);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(String str) {
                OooO0O0(str);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91porn.VideosFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C2904OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2904OooO0O0 OooO0Oo = new C2904OooO0O0();

            public C2904OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
                OooO0O0(yVar);
                return C2122zs.OooO00o;
            }
        }

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<String> v0Var) {
            VideosFragment videosFragment = VideosFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(videosFragment, v0Var, new OooO00o(), C2904OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideosFragment.this.OooOO0o = 1;
            VideosFragment.this.OooOo();
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideosFragment.this.OooOO0o++;
            VideosFragment.this.OooOo();
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                M91PornEntity m91PornEntity = (M91PornEntity) item;
                VideosFragment videosFragment = VideosFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("url", m91PornEntity.getVideoUrl()), C1976vs.OooO00o("VodImg", m91PornEntity.getImgUrl())};
                FragmentActivity activity = videosFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91porn.bean.M91PornEntity");
        }
    }

    public static final /* synthetic */ M91pornFragmentVideosBinding OooOOo0(VideosFragment videosFragment) {
        return videosFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        M91pornFragmentVideosBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0o(), false, 4, null);
        OooO0oO.OooO0OO.OooOooO(this.OooOO0O != 0);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooOO0());
    }

    public final void OooOo() {
        if (this.OooOO0O == 0) {
            OooO().OooO0OO();
        } else {
            OooO().OooO0O0(this.OooO[this.OooOO0O - 1], "basic", this.OooOO0o, -1);
        }
    }

    public final VideosAdapter OooOo0o() {
        return (VideosAdapter) this.OooOO0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOO0O = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
