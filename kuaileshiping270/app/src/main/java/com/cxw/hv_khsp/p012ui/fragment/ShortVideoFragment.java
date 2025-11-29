package com.cxw.hv_khsp.p012ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ViewPagerLayoutManager;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.adapter.ShortVideoAdapter;
import com.cxw.hv_khsp.bean.PageEntity;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1732p;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment */
/* loaded from: classes4.dex */
public final class ShortVideoFragment extends BaseFragment<KhSpViewModel, BaseRefreshRvLayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public int OooOO0O = 1;

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2841OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public C2841OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, TtmlNode.TAG_P);
                SmartRefreshLayout smartRefreshLayout = ShortVideoFragment.OooOOo0(ShortVideoFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ShortVideoFragment.this.OooOo0o().OoooOoo(pageEntity.getRecords());
                } else if (pageEntity.getRecords().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ShortVideoFragment.this.OooOo0o().OooO0Oo(pageEntity.getRecords());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(shortVideoFragment, v0Var, new C2841OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1732p {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO00o(int i, boolean z) {
            ShortVideoFragment.this.OooOo(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0O0(boolean z, int i) {
            o000O00 o000o00;
            View Oooo0O0 = ShortVideoFragment.this.OooOo0o().Oooo0O0(i, R$id.video);
            if (Oooo0O0 != null && (o000o00 = o000O00.CURRENT_JZVD) != null) {
                if (Oooo0O0 != null) {
                    o0000OO0 o0000oo0 = ((TikTokPlayer) Oooo0O0).jzDataSource;
                    o0000OO0 o0000oo02 = o000o00.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo())) {
                        o000O00.releaseAllVideos();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0OO() {
            ShortVideoFragment.this.OooOo(0);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1439gr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            ShortVideoFragment.this.OooOO0O = 1;
            ShortVideoFragment.this.OooOoO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            ShortVideoFragment.this.OooOO0O++;
            ShortVideoFragment.this.OooOoO0();
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.ShortVideoFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<ShortVideoAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ShortVideoAdapter invoke() {
            return new ShortVideoAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ShortVideoFragment shortVideoFragment) {
        return shortVideoFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOo0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.o00O0O();
        o00oO0o.Oooo00o();
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(getContext(), 1);
        viewPagerLayoutManager.OooO0Oo(new OooO0O0());
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView, viewPagerLayoutManager, OooOo0o(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0O0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final void OooOo(int i) {
        View Oooo0O0 = OooOo0o().Oooo0O0(i, R$id.video);
        if (Oooo0O0 != null && o000O00.CURRENT_JZVD == null) {
            if (Oooo0O0 != null) {
                ((TikTokPlayer) Oooo0O0).startVideoAfterPreloading();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
        }
    }

    public final ShortVideoAdapter OooOo0o() {
        return (ShortVideoAdapter) this.OooOO0.getValue();
    }

    public final void OooOoO0() {
        this.OooO.clear();
        this.OooO.put("pageIndex", Integer.valueOf(this.OooOO0O));
        this.OooO.put("pageSize", 20);
        OooO().OooOOoo(this.OooO);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            o000O00.goOnPlayOnPause();
        } else {
            o000O00.goOnPlayOnResume();
        }
    }
}
