package com.cxw.hv_zy.p028ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;
import com.cxw.hv_zy.adapter.HomeNavInRecAdapter;
import com.cxw.hv_zy.bean.HomeNavInRecSection;
import com.cxw.hv_zy.bean.HomeNavRecEntity;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.net.ZYViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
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
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_zy.ui.HomeRecFragment */
/* loaded from: classes6.dex */
public final class HomeRecFragment extends BaseFragment<ZYViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0O = new OooO00o(null);
    public final ArrayList<HomeNavInRecSection> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooOO0O());

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO<T> implements Observer<AbstractC1948v0<? extends HomeNavRecEntity>> {

        /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<HomeNavRecEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(HomeNavRecEntity homeNavRecEntity) {
                C1907tw.OooO0o0(homeNavRecEntity, "h");
                HomeRecFragment.OooOOo(HomeRecFragment.this).OooO0OO.OooOOo0();
                HomeRecFragment.this.OooOo0();
                for (HomeNavRecEntity.Data data : homeNavRecEntity.getData()) {
                    HomeRecFragment.this.OooO.add(new HomeNavInRecSection(data.getStationId(), data.getStationName(), data.getCoverImg(), 0, null, null, 56, null));
                    int type = data.getType();
                    int i = 0;
                    if (type == 2) {
                        HomeRecFragment.this.OooO.add(new HomeNavInRecSection(0, null, null, data.getListMainVideoResp().getMainVideo().get(0).getVideoId(), data.getListMainVideoResp().getMainVideo().get(0).getTitle(), data.getListMainVideoResp().getMainVideo().get(0).getCoverImg().get(0), 7, null));
                        for (Video video : data.getListMainVideoResp().getList()) {
                            HomeRecFragment.this.OooO.add(new HomeNavInRecSection(0, null, null, video.getVideoId(), video.getTitle(), video.getCoverImg().get(0), 7, null));
                        }
                    } else if (type != 25) {
                        for (Video video2 : data.getVideoList()) {
                            HomeRecFragment.this.OooO.add(new HomeNavInRecSection(0, null, null, video2.getVideoId(), video2.getTitle(), video2.getCoverImg().get(0), 7, null));
                        }
                    } else {
                        for (HomeNavRecEntity.Data.VideoChoice videoChoice : data.getVideoChoiceList()) {
                            for (Video video3 : videoChoice.getVideoList()) {
                                HomeRecFragment.this.OooO.add(new HomeNavInRecSection(0, null, null, video3.getVideoId(), video3.getTitle(), video3.getCoverImg().get(i), 7, null));
                                i = 0;
                            }
                        }
                    }
                }
                HomeRecFragment.this.OooOo0O().OoooOoo(HomeRecFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HomeNavRecEntity homeNavRecEntity) {
                OooO0O0(homeNavRecEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO$OooO0O0 */
        /* loaded from: classes6.dex */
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

        public OooO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<HomeNavRecEntity> v0Var) {
            HomeRecFragment homeRecFragment = HomeRecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeRecFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HomeRecFragment OooO00o() {
            return new HomeRecFragment();
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeRecFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, ChoiceTopicActivity.class);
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

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeRecFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, FilmActivity.class);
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

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeRecFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, ActressActivity.class);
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

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 implements AbstractC1404fr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeRecFragment.this.OooO().OooOOO0();
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooOO0O */
    /* loaded from: classes6.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<HomeNavInRecAdapter> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeNavInRecAdapter invoke() {
            return new HomeNavInRecAdapter(R$layout.zy_item_section_title_layout, R$layout.zy_item_section_content_layout, HomeRecFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.HomeRecFragment$OooOOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeNavInRecSection homeNavInRecSection = (HomeNavInRecSection) item;
                if (homeNavInRecSection.isHeader()) {
                    HomeRecFragment homeRecFragment = HomeRecFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("keyId", Integer.valueOf(homeNavInRecSection.getStationId())), C1976vs.OooO00o("Title", homeNavInRecSection.getStationName())};
                    FragmentActivity activity = homeRecFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, BelongToVideoActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                HomeRecFragment homeRecFragment2 = HomeRecFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VideoId", Integer.valueOf(homeNavInRecSection.getVideoId()))};
                FragmentActivity activity2 = homeRecFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zy.bean.HomeNavInRecSection");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(HomeRecFragment homeRecFragment) {
        return homeRecFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o().observe(this, new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooOO0());
        OooO0oO.OooO0OO.OooOooO(false);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOOO0());
    }

    public final void OooOo0() {
        if (OooOo0O().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.zy_header_home_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                View findViewById = inflate.findViewById(R$id.topic);
                C1907tw.OooO0Oo(findViewById, "head.findViewById<ImageView>(R.id.topic)");
                C1768q.OooO0O0(findViewById, 0L, new OooO0O0(), 1, null);
                View findViewById2 = inflate.findViewById(R$id.film);
                C1907tw.OooO0Oo(findViewById2, "head.findViewById<ImageView>(R.id.film)");
                C1768q.OooO0O0(findViewById2, 0L, new OooO0OO(), 1, null);
                View findViewById3 = inflate.findViewById(R$id.actress);
                C1907tw.OooO0Oo(findViewById3, "head.findViewById<ImageView>(R.id.actress)");
                C1768q.OooO0O0(findViewById3, 0L, new OooO0o(), 1, null);
                HomeNavInRecAdapter OooOo0O = OooOo0O();
                C1907tw.OooO0Oo(inflate, TtmlNode.TAG_HEAD);
                BaseQuickAdapter.OooO0o(OooOo0O, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final HomeNavInRecAdapter OooOo0O() {
        return (HomeNavInRecAdapter) this.OooOO0.getValue();
    }
}
