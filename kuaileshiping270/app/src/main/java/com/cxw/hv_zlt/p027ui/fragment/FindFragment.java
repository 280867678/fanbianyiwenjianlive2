package com.cxw.hv_zlt.p027ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zlt.adapter.FindActressRvItemBinder;
import com.cxw.hv_zlt.adapter.FindChoiceRvItemBinder;
import com.cxw.hv_zlt.bean.FindEntity;
import com.cxw.hv_zlt.bean.OriGod;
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
import com.google.android.exoplayer2.util.C1524j6;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_zlt.ui.fragment.FindFragment */
/* loaded from: classes6.dex */
public final class FindFragment extends BaseFragment<ZltViewModel, BaseRefreshRvLayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    public final List<Object> OooOO0O = new ArrayList();

    /* renamed from: com.cxw.hv_zlt.ui.fragment.FindFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends FindEntity>> {

        /* renamed from: com.cxw.hv_zlt.ui.fragment.FindFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2991OooO00o extends AbstractC1943uw implements AbstractC2015wv<FindEntity, C2122zs> {
            public C2991OooO00o() {
                super(1);
            }

            public final void OooO0O0(FindEntity findEntity) {
                C1907tw.OooO0o0(findEntity, "f");
                FindFragment.OooOOo0(FindFragment.this).OooO0OO.OooOOo0();
                FindFragment.this.OooOO0O.add(findEntity.getWeek());
                FindFragment.this.OooOO0O.add(new OriGod(findEntity.getOriGod()));
                FindFragment.this.OooOO0O.add(findEntity.getSelect());
                FindFragment.this.OooOo0().OoooOoo(FindFragment.this.OooOO0O);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(FindEntity findEntity) {
                OooO0O0(findEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zlt.ui.fragment.FindFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<FindEntity> v0Var) {
            FindFragment findFragment = FindFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(findFragment, v0Var, new C2991OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.FindFragment$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            FindFragment.this.OooOO0O.clear();
            FindFragment.this.OooOo0O();
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.fragment.FindFragment$OooO0OO */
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

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(FindFragment findFragment) {
        return findFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
        BaseBinderAdapter OooOo0 = OooOo0();
        OooOo0.Ooooooo(FindEntity.Week.class, new C1524j6(), null);
        OooOo0.Ooooooo(OriGod.class, new FindActressRvItemBinder(), null);
        OooOo0.Ooooooo(FindEntity.Select.class, new FindChoiceRvItemBinder(), null);
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0(), false, 4, null);
        OooO0oO.OooO0OO.OooOooO(false);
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
        return (BaseBinderAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0O() {
        this.OooO.clear();
        this.OooO.put("video_type", 1);
        this.OooO.put("page", 1);
        this.OooO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 20);
        OooO().OooOOo0(this.OooO);
    }
}
