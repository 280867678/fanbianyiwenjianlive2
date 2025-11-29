package com.cxw.hv_zlt.p027ui.fragment;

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
import com.cxw.hv_zlt.bean.AuthorVideosEntity;
import com.cxw.hv_zlt.bean.Vod;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.activity.PlayShortVideoActivity;
import com.cxw.hv_zlt.p027ui.activity.PlayVideoActivity;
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

/* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment */
/* loaded from: classes6.dex */
public final class ActressDetailFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO = new OooO00o(null);
    public int OooOO0O;
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0o = 1;
    public String OooOOO0 = "";

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO */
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

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ActressDetailFragment OooO00o(int i, String str) {
            C1907tw.OooO0o0(str, "authorId");
            ActressDetailFragment actressDetailFragment = new ActressDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putString("AuthorId", str);
            C2122zs zsVar = C2122zs.OooO00o;
            actressDetailFragment.setArguments(bundle);
            return actressDetailFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends AuthorVideosEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<AuthorVideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(AuthorVideosEntity authorVideosEntity) {
                C1907tw.OooO0o0(authorVideosEntity, "alv");
                SmartRefreshLayout smartRefreshLayout = ActressDetailFragment.OooOOo0(ActressDetailFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ActressDetailFragment.this.OooOo0o().OoooOoo(authorVideosEntity.getVideoData().getList());
                } else if (authorVideosEntity.getVideoData().getHasNextPage() == 0) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ActressDetailFragment.this.OooOo0o().OooO0Oo(authorVideosEntity.getVideoData().getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AuthorVideosEntity authorVideosEntity) {
                OooO0O0(authorVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2990OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2990OooO0O0 OooO0Oo = new C2990OooO0O0();

            public C2990OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<AuthorVideosEntity> v0Var) {
            ActressDetailFragment actressDetailFragment = ActressDetailFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(actressDetailFragment, v0Var, new OooO00o(), C2990OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressDetailFragment.this.OooOO0o = 1;
            ActressDetailFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressDetailFragment.this.OooOO0o++;
            ActressDetailFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ActressDetailFragment$OooOO0 */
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
                Vod vod = (Vod) item;
                if (ActressDetailFragment.this.OooOO0O == 0) {
                    ActressDetailFragment actressDetailFragment = ActressDetailFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", vod.getVideo_uuid())};
                    FragmentActivity activity = actressDetailFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, PlayVideoActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                ActressDetailFragment actressDetailFragment2 = ActressDetailFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", vod.getVideo_uuid())};
                FragmentActivity activity2 = actressDetailFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayShortVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ActressDetailFragment actressDetailFragment) {
        return actressDetailFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0OO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0o(), false, 4, null);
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
        this.OooO.clear();
        this.OooO.put("page", Integer.valueOf(this.OooOO0o));
        this.OooO.put("source_location", 0);
        this.OooO.put("is_redDot", 0);
        this.OooO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 20);
        this.OooO.put("sort", "desc");
        this.OooO.put("order_desc", "utime");
        this.OooO.put("aggs_type", 2);
        this.OooO.put("video_type", Integer.valueOf(this.OooOO0O + 1));
        this.OooO.put("author_uuid", this.OooOOO0);
        OooO().OooOOOO(this.OooO);
    }

    public final BaseVideosAdapter OooOo0o() {
        return (BaseVideosAdapter) this.OooOO0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.OooOO0O = arguments.getInt("PageIndex");
            String string = arguments.getString("AuthorId");
            if (string == null) {
                string = "";
            }
            this.OooOOO0 = string;
        }
    }
}
