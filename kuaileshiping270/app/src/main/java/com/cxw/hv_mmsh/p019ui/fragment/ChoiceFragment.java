package com.cxw.hv_mmsh.p019ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ResizableImageView;
import com.cxw.hv_mmsh.adapter.TopicAdapter;
import com.cxw.hv_mmsh.bean.TopicEntity;
import com.cxw.hv_mmsh.databinding.MmspFragmentChoiceBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.activity.LabelActivity;
import com.cxw.hv_mmsh.p019ui.activity.SearchActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment */
/* loaded from: classes5.dex */
public final class ChoiceFragment extends BaseFragment<MmSpViewModel, MmspFragmentChoiceBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ChoiceFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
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

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends TopicEntity>> {

        /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2929OooO00o extends AbstractC1943uw implements AbstractC2015wv<TopicEntity, C2122zs> {
            public C2929OooO00o() {
                super(1);
            }

            public final void OooO0O0(TopicEntity topicEntity) {
                C1907tw.OooO0o0(topicEntity, WebvttCueParser.TAG_VOICE);
                SmartRefreshLayout smartRefreshLayout = ChoiceFragment.OooOOo0(ChoiceFragment.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ChoiceFragment.this.OooOOoo().OoooOoo(topicEntity.getList());
                } else if (topicEntity.getList().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ChoiceFragment.this.OooOOoo().OooO0Oo(topicEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(TopicEntity topicEntity) {
                OooO0O0(topicEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<TopicEntity> v0Var) {
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(choiceFragment, v0Var, new C2929OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChoiceFragment.this.OooO().OooOO0o();
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<TopicAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final TopicAdapter invoke() {
            return new TopicAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                TopicEntity.Data data = (TopicEntity.Data) item;
                ChoiceFragment choiceFragment = ChoiceFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ChoiceId", Integer.valueOf(data.getChoiceId())), C1976vs.OooO00o("Type", 3), C1976vs.OooO00o("LabelName", data.getChoiceTitle())};
                FragmentActivity activity = choiceFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, LabelActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 3));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mmsh.bean.TopicEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOO0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("Type", 1)};
            FragmentActivity activity = choiceFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, LabelActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOO0O() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChoiceFragment choiceFragment = ChoiceFragment.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("Type", 2)};
            FragmentActivity activity = choiceFragment.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, LabelActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    public static final /* synthetic */ MmspFragmentChoiceBinding OooOOo0(ChoiceFragment choiceFragment) {
        return choiceFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOOo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MmspFragmentChoiceBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0O0);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
        RecyclerView recyclerView = OooO0oO.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOOoo(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmsh.ui.fragment.ChoiceFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                rect.top = C1257bp.OooO0O0(4);
                if (recyclerView2.getChildAdapterPosition(view) % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(2);
                } else {
                    rect.left = C1257bp.OooO0O0(2);
                }
            }
        });
        OooO0oO.OooO0o.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOOoo().OooooOo(new OooO0o());
        LinearLayout linearLayout = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO(), 1, null);
        ResizableImageView resizableImageView = OooO0oO().OooO0OO;
        C1907tw.OooO0Oo(resizableImageView, "binding.gold");
        C1768q.OooO0O0(resizableImageView, 0L, new OooOO0(), 1, null);
        ResizableImageView resizableImageView2 = OooO0oO().OooO0Oo;
        C1907tw.OooO0Oo(resizableImageView2, "binding.newVideo");
        C1768q.OooO0O0(resizableImageView2, 0L, new OooOO0O(), 1, null);
    }

    public final TopicAdapter OooOOoo() {
        return (TopicAdapter) this.OooO.getValue();
    }
}
