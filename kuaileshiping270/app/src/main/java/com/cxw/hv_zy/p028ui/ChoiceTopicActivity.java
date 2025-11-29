package com.cxw.hv_zy.p028ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_zy.adapter.ChoiceTopicAdapter;
import com.cxw.hv_zy.bean.ChoiceTopicEntity;
import com.cxw.hv_zy.net.ZYViewModel;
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
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;

/* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity */
/* loaded from: classes6.dex */
public final class ChoiceTopicActivity extends BaseActivity<ZYViewModel, BaseTitleRvLayoutBinding> {
    public int OooO0oO = 1;
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0.OooO0Oo);

    /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChoiceTopicActivity.this.OooO0oO++;
            ChoiceTopicActivity.this.OooO0o0().OooO0Oo(ChoiceTopicActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ChoiceTopicEntity>> {

        /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C2998OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChoiceTopicEntity, C2122zs> {
            public C2998OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChoiceTopicEntity choiceTopicEntity) {
                C1907tw.OooO0o0(choiceTopicEntity, "c");
                SmartRefreshLayout smartRefreshLayout = ChoiceTopicActivity.OooOO0O(ChoiceTopicActivity.this).OooO0o;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ChoiceTopicActivity.this.OooOOOO().OoooOoo(choiceTopicEntity.getData());
                } else if (choiceTopicEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ChoiceTopicActivity.this.OooOOOO().OooO0Oo(choiceTopicEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChoiceTopicEntity choiceTopicEntity) {
                OooO0O0(choiceTopicEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ChoiceTopicEntity> v0Var) {
            ChoiceTopicActivity choiceTopicActivity = ChoiceTopicActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(choiceTopicActivity, v0Var, new C2998OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChoiceTopicActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO implements oOO0OoO0 {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ChoiceTopicEntity.Data data = (ChoiceTopicEntity.Data) item;
                ChoiceTopicActivity choiceTopicActivity = ChoiceTopicActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("choiceId", Integer.valueOf(data.getChoiceId())), C1976vs.OooO00o("Title", data.getChoiceTitle())};
                Intent intent = new Intent(choiceTopicActivity, BelongToVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                choiceTopicActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zy.bean.ChoiceTopicEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChoiceTopicActivity.this.OooO0oO = 1;
            ChoiceTopicActivity.this.OooO0o0().OooO0Oo(ChoiceTopicActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.ChoiceTopicActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ChoiceTopicAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ChoiceTopicAdapter invoke() {
            return new ChoiceTopicAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(ChoiceTopicActivity choiceTopicActivity) {
        return choiceTopicActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        OooOOOO().Ooooo0o(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText("精彩专题");
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOOO(), false, 4, null);
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
        OooO0Oo.OooO0o.Oooo00o(new OooO());
    }

    public final ChoiceTopicAdapter OooOOOO() {
        return (ChoiceTopicAdapter) this.OooO0oo.getValue();
    }
}
