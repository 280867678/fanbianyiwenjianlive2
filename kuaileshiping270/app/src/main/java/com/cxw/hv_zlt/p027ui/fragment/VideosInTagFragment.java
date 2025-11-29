package com.cxw.hv_zlt.p027ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aliyun.utils.DeviceInfoUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.adapter.VideosAdapter;
import com.cxw.hv_zlt.bean.PageVideosEntity;
import com.cxw.hv_zlt.bean.Vod;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.activity.ActressDetailActivity;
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
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment */
/* loaded from: classes6.dex */
public final class VideosInTagFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOOo = new OooO00o(null);
    public final Map<String, Object> OooO = new LinkedHashMap();
    public int OooOO0 = 1;
    public int OooOO0O = 1;
    public String OooOO0o = "";
    public String OooOOO0 = "";
    public String OooOOO = "";
    public final AbstractC1615ls OooOOOO = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO */
    /* loaded from: classes6.dex */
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

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final VideosInTagFragment OooO00o(String str, String str2, String str3, int i) {
            C1907tw.OooO0o0(str, "categoryName");
            C1907tw.OooO0o0(str2, "tag");
            C1907tw.OooO0o0(str3, "uuid");
            VideosInTagFragment videosInTagFragment = new VideosInTagFragment();
            Bundle bundle = new Bundle();
            bundle.putString("CategoryName", str);
            bundle.putString("Tag", str2);
            bundle.putString(DeviceInfoUtils.UUID_PROP, str3);
            bundle.putInt("SelectType", i);
            C2122zs zsVar = C2122zs.OooO00o;
            videosInTagFragment.setArguments(bundle);
            return videosInTagFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends PageVideosEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageVideosEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageVideosEntity pageVideosEntity) {
                C1907tw.OooO0o0(pageVideosEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                SmartRefreshLayout smartRefreshLayout = VideosInTagFragment.OooOOo0(VideosInTagFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    VideosInTagFragment.this.OooOo0O().OoooOoo(pageVideosEntity.getList());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    VideosInTagFragment.this.OooOo0O().OooO0Oo(pageVideosEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageVideosEntity pageVideosEntity) {
                OooO0O0(pageVideosEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2995OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2995OooO0O0 OooO0Oo = new C2995OooO0O0();

            public C2995OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<PageVideosEntity> v0Var) {
            VideosInTagFragment videosInTagFragment = VideosInTagFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(videosInTagFragment, v0Var, new OooO00o(), C2995OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideosInTagFragment.this.OooOO0 = 1;
            VideosInTagFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            VideosInTagFragment.this.OooOO0++;
            VideosInTagFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooOO0 */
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
                VideosInTagFragment videosInTagFragment = VideosInTagFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", ((Vod) item).getVideo_uuid())};
                FragmentActivity activity = videosInTagFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.VideosInTagFragment$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O implements oOO0OoO0 {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Vod vod = (Vod) item;
                VideosInTagFragment videosInTagFragment = VideosInTagFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("AuthorId", vod.getAuthor_uuid()), C1976vs.OooO00o("AuthorName", vod.getAuthor_name()), C1976vs.OooO00o("AuthorImg", vod.getAuthor_img())};
                FragmentActivity activity = videosInTagFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActressDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.Vod");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(VideosInTagFragment videosInTagFragment) {
        return videosInTagFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO().observe(this, new OooO0O0());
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
        OooOo0O().Ooooo0o(new OooOO0O());
    }

    public final VideosAdapter OooOo0O() {
        return (VideosAdapter) this.OooOOOO.getValue();
    }

    public final void OooOo0o() {
        this.OooO.clear();
        this.OooO.put("category_name", this.OooOOO0);
        this.OooO.put("page", Integer.valueOf(this.OooOO0));
        this.OooO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 20);
        this.OooO.put("select_type", Integer.valueOf(this.OooOO0O));
        this.OooO.put("tags", this.OooOOO);
        this.OooO.put("select_uuid", this.OooOO0o);
        OooO().OooOoO0(this.OooO);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(DeviceInfoUtils.UUID_PROP);
            String str = "";
            if (string == null) {
                string = str;
            }
            this.OooOO0o = string;
            String string2 = arguments.getString("CategoryName");
            if (string2 == null) {
                string2 = str;
            }
            this.OooOOO0 = string2;
            String string3 = arguments.getString("Tag");
            if (string3 != null) {
                str = string3;
            }
            this.OooOOO = str;
            this.OooOO0O = arguments.getInt("SelectType");
        }
    }
}
