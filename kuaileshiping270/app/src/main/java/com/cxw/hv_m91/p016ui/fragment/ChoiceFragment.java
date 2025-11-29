package com.cxw.hv_m91.p016ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.PaintCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.adapter.ChoiceAdapter;
import com.cxw.hv_m91.databinding.M91FragmentChoiceBinding;
import com.cxw.hv_m91.net.M91ViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1274c5;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1419g5;
import com.google.android.exoplayer2.util.C1590l1;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1989w4;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.c60;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.google.android.exoplayer2.util.oOOO00;
import com.google.android.exoplayer2.util.oOOOoo00;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment */
/* loaded from: classes4.dex */
public final class ChoiceFragment extends BaseFragment<M91ViewModel, M91FragmentChoiceBinding> {
    public LinearLayoutManager OooO;
    public int OooOO0o;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public String OooOO0O = "";
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(new OooOOO());
    public final AbstractC1615ls OooOOO = C1687ns.OooO0O0(new OooOOOO());
    public final AbstractC1615ls OooOOOO = C1687ns.OooO0O0(new OooOO0());

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements oOOO00 {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOOO00
        public final void OooO00o() {
            ChoiceFragment.this.OooO().OooOo0o(ChoiceFragment.this.OooOO0O);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends C1989w4>> {

        /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2899OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1989w4, C2122zs> {
            public C2899OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1989w4 w4Var) {
                C1907tw.OooO0o0(w4Var, "c");
                ChoiceFragment.this.OooOO0O = w4Var.OooO00o();
                SmartRefreshLayout smartRefreshLayout = ChoiceFragment.OooOOo(ChoiceFragment.this).OooO0OO;
                C1907tw.OooO0Oo(smartRefreshLayout, "binding.srl");
                if (smartRefreshLayout.OooOoO()) {
                    ChoiceFragment.OooOOo(ChoiceFragment.this).OooO0OO.OooOOo0();
                    ChoiceAdapter OooOoo = ChoiceFragment.this.OooOoo();
                    List<C1989w4.OooO00o> OooO0O0 = w4Var.OooO0O0();
                    ArrayList arrayList = new ArrayList();
                    for (T t : OooO0O0) {
                        String OooO0O02 = ((C1989w4.OooO00o) t).OooO0O0();
                        if (!(OooO0O02 == null || OooO0O02.length() == 0)) {
                            arrayList.add(t);
                        }
                    }
                    OooOoo.OoooOoo(arrayList);
                    ChoiceFragment.this.OooO().Oooo(ChoiceFragment.this.OooOoo().getItem(0).OooO0O0());
                } else if (w4Var.OooO0O0().isEmpty()) {
                    oOOOoo00.OooOOoo(ChoiceFragment.this.OooOoo().OooOoo0(), false, 1, null);
                } else if (ChoiceFragment.this.OooOoo().OooOoo0().OooOOOo()) {
                    ChoiceFragment.this.OooOoo().OooOoo0().OooOOo0();
                    ChoiceAdapter OooOoo2 = ChoiceFragment.this.OooOoo();
                    List<C1989w4.OooO00o> OooO0O03 = w4Var.OooO0O0();
                    ArrayList arrayList2 = new ArrayList();
                    for (T t2 : OooO0O03) {
                        String OooO0O04 = ((C1989w4.OooO00o) t2).OooO0O0();
                        if (!(OooO0O04 == null || OooO0O04.length() == 0)) {
                            arrayList2.add(t2);
                        }
                    }
                    OooOoo2.OooO0Oo(arrayList2);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1989w4 w4Var) {
                OooO0O0(w4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<C1989w4> v0Var) {
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(choiceFragment, v0Var, new C2899OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends C1274c5>> {

        /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1274c5, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1274c5 c5Var) {
                C1907tw.OooO0o0(c5Var, WebvttCueParser.TAG_VOICE);
                ChoiceFragment.this.OooO().OooOooO(c5Var.OooO00o());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1274c5 c5Var) {
                OooO0O0(c5Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2900OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2900OooO0O0 OooO0Oo = new C2900OooO0O0();

            public C2900OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<C1274c5> v0Var) {
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(choiceFragment, v0Var, new OooO00o(), C2900OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends c60>> {

        /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0OO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<c60, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(c60 c60Var) {
                TikTokPlayer tikTokPlayer;
                C1907tw.OooO0o0(c60Var, PaintCompat.EM_STRING);
                C1419g5.OooO00o.OooO00o(ChoiceFragment.this.OooOooO(), c60Var);
                C1590l1.OooO00o(ChoiceFragment.this.OooOooo(), ChoiceFragment.this.OooOooO(), "hv.m3u8");
                View findViewByPosition = ChoiceFragment.OooOo00(ChoiceFragment.this).findViewByPosition(ChoiceFragment.this.OooOO0o);
                if (findViewByPosition != null && (tikTokPlayer = (TikTokPlayer) findViewByPosition.findViewById(R$id.vod)) != null) {
                    tikTokPlayer.startVideoAfterPreloading();
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(c60 c60Var) {
                OooO0O0(c60Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<? extends c60> v0Var) {
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(choiceFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            M91ViewModel.OooOo(ChoiceFragment.this.OooO(), null, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            return ChoiceFragment.this.OooOooO() + "hv.m3u8";
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<ChoiceAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ChoiceAdapter invoke() {
            return new ChoiceAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            File filesDir = ChoiceFragment.this.OooO0oo().getFilesDir();
            C1907tw.OooO0Oo(filesDir, "mActivity.filesDir");
            sb.append(filesDir.getPath());
            sb.append(File.separator);
            sb.append("Sv");
            sb.append(File.separator);
            return sb.toString();
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 implements oOO0OoO0 {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.ChoiceEntity.Item");
            }
            ((C1989w4.OooO00o) item).OooO0o0().OooO00o();
            throw null;
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ChoiceFragment$OooOOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            return ChoiceFragment.this.OooOooO() + "hv.zip";
        }
    }

    public static final /* synthetic */ M91FragmentChoiceBinding OooOOo(ChoiceFragment choiceFragment) {
        return choiceFragment.OooO0oO();
    }

    public static final /* synthetic */ LinearLayoutManager OooOo00(ChoiceFragment choiceFragment) {
        LinearLayoutManager linearLayoutManager = choiceFragment.OooO;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        C1907tw.OooOo00("layoutManager");
        throw null;
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0oO().observe(this, new OooO00o());
        OooO().OoooO0O().observe(this, new OooO0O0());
        OooO().OooOO0O().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        OooOoOO();
        M91FragmentChoiceBinding OooO0oO = OooO0oO();
        this.OooO = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        LinearLayoutManager linearLayoutManager = this.OooO;
        if (linearLayoutManager != null) {
            CustomViewExtKt.OooO0Oo(recyclerView, linearLayoutManager, OooOoo(), false, 4, null);
            final PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
            pagerSnapHelper.attachToRecyclerView(OooO0oO.OooO0O0);
            OooO0oO.OooO0O0.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.cxw.hv_m91.ui.fragment.ChoiceFragment$initView$$inlined$with$lambda$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    C1907tw.OooO0o0(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i);
                    if (i == 0) {
                        ChoiceFragment choiceFragment = this;
                        View findSnapView = PagerSnapHelper.this.findSnapView(ChoiceFragment.OooOo00(choiceFragment));
                        C1907tw.OooO0OO(findSnapView);
                        choiceFragment.OooOO0o = recyclerView2.getChildAdapterPosition(findSnapView);
                        this.OooO().Oooo(this.OooOoo().OooOOoo().get(this.OooOO0o).OooO0O0());
                    }
                }
            });
            OooO0oO.OooO0O0.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.cxw.hv_m91.ui.fragment.ChoiceFragment$initView$$inlined$with$lambda$2
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public void onChildViewAttachedToWindow(View view) {
                    C1907tw.OooO0o0(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public void onChildViewDetachedFromWindow(View view) {
                    o000O00 o000o00;
                    C1907tw.OooO0o0(view, "view");
                    View findViewById = view.findViewById(R$id.vod);
                    C1907tw.OooO0Oo(findViewById, "view.findViewById(R.id.vod)");
                    o000O00 o000o002 = (o000O00) findViewById;
                    o000O00 o000o003 = o000O00.CURRENT_JZVD;
                    if (o000o003 != null) {
                        o0000OO0 o0000oo0 = o000o002.jzDataSource;
                        o0000OO0 o0000oo02 = o000o003.jzDataSource;
                        C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                        if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo()) && (o000o00 = o000O00.CURRENT_JZVD) != null && o000o00.screen != 1) {
                            ChoiceFragment.this.OooOoOO();
                            o000O00.releaseAllVideos();
                        }
                    }
                }
            });
            OooO0oO.OooO0OO.Oooo0(new OooO0o());
            OooOoo().OooOoo0().OooOo0o(new OooO());
            return;
        }
        C1907tw.OooOo00("layoutManager");
        throw null;
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOoo().Ooooo0o(new OooOOO0());
    }

    public final void OooOoOO() {
        File file = new File(OooOooo());
        File file2 = new File(OooOoo0());
        if (file.isFile() && file.exists()) {
            file.delete();
        }
        if (file2.isFile() && file2.exists()) {
            file2.delete();
        }
    }

    public final ChoiceAdapter OooOoo() {
        return (ChoiceAdapter) this.OooOO0.getValue();
    }

    public final String OooOoo0() {
        return (String) this.OooOOOO.getValue();
    }

    public final String OooOooO() {
        return (String) this.OooOOO0.getValue();
    }

    public final String OooOooo() {
        return (String) this.OooOOO.getValue();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        OooOoOO();
        o000O00.releaseAllVideos();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            o000O00.releaseAllVideos();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        o000O00.releaseAllVideos();
    }
}
