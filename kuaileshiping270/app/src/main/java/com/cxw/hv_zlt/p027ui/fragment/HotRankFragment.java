package com.cxw.hv_zlt.p027ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.R$mipmap;
import com.cxw.hv_zlt.adapter.HotRankBaseRvItemBinder;
import com.cxw.hv_zlt.adapter.HotRankTopicItemBinder;
import com.cxw.hv_zlt.bean.Album;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.cxw.hv_zlt.bean.HotRankSectionToolbarEntity;
import com.cxw.hv_zlt.bean.NavMenu;
import com.cxw.hv_zlt.bean.Topic;
import com.cxw.hv_zlt.bean.VodList;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1560k6;
import com.google.android.exoplayer2.util.C1595l6;
import com.google.android.exoplayer2.util.C1630m6;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.fragment.HotRankFragment */
/* loaded from: classes6.dex */
public final class HotRankFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    public final List<Object> OooOO0 = new ArrayList();
    public final Map<String, Object> OooOO0O = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HotRankFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends HotRankEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.fragment.HotRankFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2993OooO00o extends AbstractC1943uw implements AbstractC2015wv<HotRankEntity, C2122zs> {
            public C2993OooO00o() {
                super(1);
            }

            public final void OooO0O0(HotRankEntity hotRankEntity) {
                C1907tw.OooO0o0(hotRankEntity, "h");
                HotRankFragment.OooOOo0(HotRankFragment.this).OooO0OO.OooOOo0();
                HotRankFragment.this.OooOO0.add(new Album(hotRankEntity.getAlbum()));
                HotRankFragment.this.OooOO0.add(new NavMenu(hotRankEntity.getRankList()));
                HotRankFragment.this.OooOO0.add(new HotRankSectionToolbarEntity("今日最热视频", R$mipmap.zlt_ic_hot));
                HotRankFragment.this.OooOO0.add(new VodList(hotRankEntity.getDayHot()));
                HotRankFragment.this.OooOO0.add(new HotRankSectionToolbarEntity("VIP专区", R$mipmap.zlt_ic_vip));
                HotRankFragment.this.OooOO0.add(new VodList(hotRankEntity.getMember()));
                HotRankFragment.this.OooOO0.add(new HotRankSectionToolbarEntity("点播专区", R$mipmap.zlt_ic_dibbling));
                HotRankFragment.this.OooOO0.add(new VodList(hotRankEntity.getClick()));
                HotRankFragment.this.OooOO0.add(new HotRankSectionToolbarEntity("发现精彩", R$mipmap.zlt_ic_topic));
                HotRankFragment.this.OooOO0.add(new Topic(hotRankEntity.getTopic()));
                HotRankFragment.this.OooOo0().OoooOoo(HotRankFragment.this.OooOO0);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HotRankEntity hotRankEntity) {
                OooO0O0(hotRankEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.fragment.HotRankFragment$OooO00o$OooO0O0 */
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

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<HotRankEntity> v0Var) {
            HotRankFragment hotRankFragment = HotRankFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(hotRankFragment, v0Var, new C2993OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HotRankFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HotRankFragment.this.OooOO0.clear();
            HotRankFragment.this.OooOo0O();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.HotRankFragment$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<BaseBinderAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseBinderAdapter invoke() {
            return new BaseBinderAdapter(null, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(HotRankFragment hotRankFragment) {
        return hotRankFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseBinderAdapter OooOo0 = OooOo0();
        OooOo0.Ooooooo(Album.class, new C1595l6(), null);
        OooOo0.Ooooooo(NavMenu.class, new C1560k6(), null);
        OooOo0.Ooooooo(HotRankSectionToolbarEntity.class, new C1630m6(), null);
        OooOo0.Ooooooo(VodList.class, new HotRankBaseRvItemBinder(), null);
        OooOo0.Ooooooo(Topic.class, new HotRankTopicItemBinder(), null);
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        OooO0oO.OooO0OO.OooOooO(false);
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final BaseBinderAdapter OooOo0() {
        return (BaseBinderAdapter) this.OooO.getValue();
    }

    public final void OooOo0O() {
        this.OooOO0O.clear();
        this.OooOO0O.put("page", 1);
        this.OooOO0O.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        OooO().OooOOoo(this.OooOO0O);
    }
}
