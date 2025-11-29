package com.cxw.hv_zlt.p027ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.adapter.BaseVideosAdapter;
import com.cxw.hv_zlt.bean.HotRankTopicDetailEntity;
import com.cxw.hv_zlt.bean.Vod;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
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
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment */
/* loaded from: classes6.dex */
public final class HotRankTopicDetailChildFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO = new OooO00o(null);
    public int OooOO0o;
    public final Map<String, Object> OooO = new LinkedHashMap();
    public int OooOO0 = 1;
    public int OooOO0O = 1;
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<BaseVideosAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseVideosAdapter invoke() {
            return new BaseVideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HotRankTopicDetailChildFragment OooO00o(int i, int i2) {
            HotRankTopicDetailChildFragment hotRankTopicDetailChildFragment = new HotRankTopicDetailChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putInt("TopicId", i2);
            C2122zs zsVar = C2122zs.OooO00o;
            hotRankTopicDetailChildFragment.setArguments(bundle);
            return hotRankTopicDetailChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends HotRankTopicDetailEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<HotRankTopicDetailEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(HotRankTopicDetailEntity hotRankTopicDetailEntity) {
                C1907tw.OooO0o0(hotRankTopicDetailEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = HotRankTopicDetailChildFragment.OooOOo0(HotRankTopicDetailChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HotRankTopicDetailChildFragment.this.OooOo0O().OoooOoo(hotRankTopicDetailEntity.getVideolist());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HotRankTopicDetailChildFragment.this.OooOo0O().OooO0Oo(hotRankTopicDetailEntity.getVideolist());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HotRankTopicDetailEntity hotRankTopicDetailEntity) {
                OooO0O0(hotRankTopicDetailEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2984OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2984OooO0O0 OooO0Oo = new C2984OooO0O0();

            public C2984OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<HotRankTopicDetailEntity> v0Var) {
            HotRankTopicDetailChildFragment hotRankTopicDetailChildFragment = HotRankTopicDetailChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(hotRankTopicDetailChildFragment, v0Var, new OooO00o(), C2984OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankTopicDetailChildFragment.this.OooOO0 = 1;
            HotRankTopicDetailChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankTopicDetailChildFragment.this.OooOO0++;
            HotRankTopicDetailChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailChildFragment$OooOO0 */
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
                HotRankTopicDetailChildFragment hotRankTopicDetailChildFragment = HotRankTopicDetailChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", ((Vod) item).getVideo_uuid())};
                FragmentActivity activity = hotRankTopicDetailChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayShortVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(HotRankTopicDetailChildFragment hotRankTopicDetailChildFragment) {
        return hotRankTopicDetailChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOO0o().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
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

    public final BaseVideosAdapter OooOo0O() {
        return (BaseVideosAdapter) this.OooOOO0.getValue();
    }

    public final void OooOo0o() {
        this.OooO.clear();
        this.OooO.put("page", Integer.valueOf(this.OooOO0));
        this.OooO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        this.OooO.put("topictype", Integer.valueOf(this.OooOO0o + 1));
        this.OooO.put("topicid", Integer.valueOf(this.OooOO0O));
        OooO().OooOo00(this.OooO);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.OooOO0o = arguments.getInt("PageIndex");
            this.OooOO0O = arguments.getInt("TopicId");
        }
    }
}
