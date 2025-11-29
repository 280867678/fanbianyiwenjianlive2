package com.cxw.hv_lsj.p014ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lsj.adapter.ActorAdapter;
import com.cxw.hv_lsj.adapter.MoreExcitingAdapter;
import com.cxw.hv_lsj.bean.AuthorEntity;
import com.cxw.hv_lsj.bean.ChoiceEntity;
import com.cxw.hv_lsj.databinding.LsjFragmentRecBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.activity.ActorVodListActivity;
import com.cxw.hv_lsj.p014ui.activity.LabelDetailActivity;
import com.cxw.hv_lsj.p014ui.activity.NewVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment */
/* loaded from: classes4.dex */
public final class RecFragment extends BaseFragment<LsjViewModel, LsjFragmentRecBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<MoreExcitingAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final MoreExcitingAdapter invoke() {
            return new MoreExcitingAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends AuthorEntity>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2866OooO00o extends AbstractC1943uw implements AbstractC2015wv<AuthorEntity, C2122zs> {
            public C2866OooO00o() {
                super(1);
            }

            public final void OooO0O0(AuthorEntity authorEntity) {
                C1907tw.OooO0o0(authorEntity, ParcelUtils.INNER_BUNDLE_KEY);
                RecFragment.OooOOo0(RecFragment.this).OooO0o.OooOOo0();
                RecFragment.this.OooOo0().OoooOoo(authorEntity.getData());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(AuthorEntity authorEntity) {
                OooO0O0(authorEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<AuthorEntity> v0Var) {
            RecFragment recFragment = RecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(recFragment, v0Var, new C2866OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ChoiceEntity>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChoiceEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChoiceEntity choiceEntity) {
                C1907tw.OooO0o0(choiceEntity, "c");
                RecFragment.OooOOo0(RecFragment.this).OooO0o.OooOOo0();
                RecFragment.this.OooOo0O().OoooOoo(choiceEntity.getList());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChoiceEntity choiceEntity) {
                OooO0O0(choiceEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2867OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2867OooO0O0 OooO0Oo = new C2867OooO0O0();

            public C2867OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<ChoiceEntity> v0Var) {
            RecFragment recFragment = RecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(recFragment, v0Var, new OooO00o(), C2867OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            RecFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<ActorAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorAdapter invoke() {
            return new ActorAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AuthorEntity.Data data = (AuthorEntity.Data) item;
                RecFragment recFragment = RecFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", Integer.valueOf(data.getUserId())), C1976vs.OooO00o("NickName", data.getNickName())};
                FragmentActivity activity = recFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActorVodListActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.AuthorEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ChoiceEntity.Data data = (ChoiceEntity.Data) item;
                RecFragment recFragment = RecFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("TagName", data.getChoiceTitle()), C1976vs.OooO00o("ChoiceId", Integer.valueOf(data.getChoiceId()))};
                FragmentActivity activity = recFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, LabelDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.ChoiceEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOOO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = RecFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, NewVideoActivity.class);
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

    /* renamed from: com.cxw.hv_lsj.ui.fragment.RecFragment$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOOO0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            RecFragment recFragment = RecFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("LabelName", "金币专区"), C1976vs.OooO00o("HasPost", Boolean.FALSE)};
            FragmentActivity activity = recFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, LabelDetailActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    public static final /* synthetic */ LsjFragmentRecBinding OooOOo0(RecFragment recFragment) {
        return recFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0OO().observe(this, new OooO00o());
        OooO().OooO0Oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        LsjFragmentRecBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "authorRv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 5), OooOo0(), false, 4, null);
        final RecyclerView recyclerView2 = OooO0oO.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView2, "moreRv");
        CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(getContext(), 2), OooOo0O(), false, 4, null);
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lsj.ui.fragment.RecFragment$initView$1$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView3, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView3, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView3.getChildAdapterPosition(view);
                if (childAdapterPosition % 2 == 0) {
                    Context context = RecyclerView.this.getContext();
                    C1907tw.OooO0Oo(context, "context");
                    rect.right = C1448h.OooO00o(context, 2);
                } else {
                    Context context2 = RecyclerView.this.getContext();
                    C1907tw.OooO0Oo(context2, "context");
                    rect.left = C1448h.OooO00o(context2, 2);
                }
                if (childAdapterPosition != 0 && childAdapterPosition != 1) {
                    Context context3 = RecyclerView.this.getContext();
                    C1907tw.OooO0Oo(context3, "context");
                    rect.top = C1448h.OooO00o(context3, 4);
                }
            }
        });
        OooO0oO.OooO0o.Oooo0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0().OooooOo(new OooOO0());
        OooOo0O().OooooOo(new OooOO0O());
        ImageView imageView = OooO0oO().OooO0OO;
        C1907tw.OooO0Oo(imageView, "binding.gold");
        C1768q.OooO0O0(imageView, 0L, new OooOOO0(), 1, null);
        ImageView imageView2 = OooO0oO().OooO0o0;
        C1907tw.OooO0Oo(imageView2, "binding.newVod");
        C1768q.OooO0O0(imageView2, 0L, new OooOOO(), 1, null);
    }

    public final ActorAdapter OooOo0() {
        return (ActorAdapter) this.OooO.getValue();
    }

    public final MoreExcitingAdapter OooOo0O() {
        return (MoreExcitingAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0o() {
        OooO().OooOo00();
        OooO().OooOO0O(0);
    }
}
