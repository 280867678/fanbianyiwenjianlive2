package com.cxw.hv_lusir.p015ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lusir.adapter.VideoSortAdapter;
import com.cxw.hv_lusir.adapter.VideoSortTagAdapter;
import com.cxw.hv_lusir.bean.VideoSortEntity;
import com.cxw.hv_lusir.databinding.LusirFragmentVideoSortBinding;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.cxw.hv_lusir.p015ui.activity.SortDetailActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment */
/* loaded from: classes4.dex */
public final class VideoSortFragment extends BaseFragment<LuSirViewModel, LusirFragmentVideoSortBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0O0.OooO0Oo);
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                VideoSortFragment videoSortFragment = VideoSortFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Tag", (String) item), C1976vs.OooO00o("Type", Boolean.TRUE)};
                FragmentActivity activity = videoSortFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, SortDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends VideoSortEntity>> {

        /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2882OooO00o extends AbstractC1943uw implements AbstractC2015wv<VideoSortEntity, C2122zs> {
            public C2882OooO00o() {
                super(1);
            }

            public final void OooO0O0(VideoSortEntity videoSortEntity) {
                C1907tw.OooO0o0(videoSortEntity, "T");
                VideoSortFragment.this.OooOOoo().OoooOoo(videoSortEntity.getData().getCategory());
                VideoSortFragment.this.OooOo00().OoooOoo(videoSortEntity.getData().getTags());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VideoSortEntity videoSortEntity) {
                OooO0O0(videoSortEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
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

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<VideoSortEntity> v0Var) {
            VideoSortFragment videoSortFragment = VideoSortFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(videoSortFragment, v0Var, new C2882OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<VideoSortAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideoSortAdapter invoke() {
            return new VideoSortAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<VideoSortTagAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideoSortTagAdapter invoke() {
            return new VideoSortTagAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                VideoSortFragment videoSortFragment = VideoSortFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Tag", ((VideoSortEntity.C1011T.Category) item).getTags())};
                FragmentActivity activity = videoSortFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, SortDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lusir.bean.VideoSortEntity.T.Category");
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0oO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        final RecyclerView recyclerView = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "binding.rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOOoo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lusir.ui.fragment.VideoSortFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                Context context = RecyclerView.this.getContext();
                C1907tw.OooO0Oo(context, "context");
                rect.top = C1448h.OooO00o(context, 8);
                rect.left = C1257bp.OooO00o(4);
                rect.right = C1257bp.OooO00o(4);
            }
        });
        RecyclerView recyclerView2 = OooO0oO().OooO0OO;
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView2.getContext());
        flexboxLayoutManager.setFlexDirection(0);
        C2122zs zsVar = C2122zs.OooO00o;
        recyclerView2.setLayoutManager(flexboxLayoutManager);
        recyclerView2.setAdapter(OooOo00());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooOo0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOOoo().OooooOo(new OooO0o());
        OooOo00().OooooOo(new OooO());
    }

    public final VideoSortAdapter OooOOoo() {
        return (VideoSortAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0() {
        this.OooO.clear();
        this.OooO.put("code", "explore");
        this.OooO.put("mod", "search");
        OooO().OooO0o0(this.OooO, 2);
    }

    public final VideoSortTagAdapter OooOo00() {
        return (VideoSortTagAdapter) this.OooOO0O.getValue();
    }
}
