package com.cxw.hv_xj.p023ui.activity;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.cxw.hv_xj.adapter.Grid2ColumnAdapter;
import com.cxw.hv_xj.bean.ClassifyEntity;
import com.cxw.hv_xj.bean.Vod;
import com.cxw.hv_xj.databinding.XjActivityBaseTitleAndRvBinding;
import com.cxw.hv_xj.net.XjViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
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
import com.google.android.exoplayer2.util.oOO;
import com.google.android.material.tabs.TabLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.Arrays;

/* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity */
/* loaded from: classes5.dex */
public final class ClassifyActivity extends BaseActivity<XjViewModel, XjActivityBaseTitleAndRvBinding> {
    public ClassifyEntity OooO0oO;
    public int OooOOO;
    public int OooOOO0;
    public int OooOOOO;
    public int OooOOOo;
    public int OooOOo0;
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public int OooO = 1;
    public String OooOO0 = "";
    public String OooOO0O = "";
    public String OooOO0o = "";

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ClassifyActivity.this.OooO++;
            ClassifyActivity.this.OooO0o0().OooOO0("listing-" + ClassifyActivity.this.OooOO0 + '-' + ClassifyActivity.this.OooOO0O + '-' + ClassifyActivity.this.OooOO0o + '-' + ClassifyActivity.this.OooOOO0 + '-' + ClassifyActivity.this.OooOOO + "-0-" + ClassifyActivity.this.OooOOOO + '-' + ClassifyActivity.this.OooOOOo + '-' + ClassifyActivity.this.OooOOo0 + '-' + ClassifyActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ClassifyEntity>> {

        /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2959OooO00o extends AbstractC1943uw implements AbstractC2015wv<ClassifyEntity, C2122zs> {
            public C2959OooO00o() {
                super(1);
            }

            public final void OooO0O0(ClassifyEntity classifyEntity) {
                C1907tw.OooO0o0(classifyEntity, "c");
                ClassifyActivity.this.OooO0oO = classifyEntity;
                ClassifyActivity.this.Oooo00o(classifyEntity);
                SmartRefreshLayout smartRefreshLayout = ClassifyActivity.OooOO0o(ClassifyActivity.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ClassifyActivity.this.Oooo00O().OoooOoo(classifyEntity.getVodrows());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ClassifyActivity.this.Oooo00O().OooO0Oo(classifyEntity.getVodrows());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ClassifyEntity classifyEntity) {
                OooO0O0(classifyEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                ClassifyActivity.OooOO0o(ClassifyActivity.this).OooO0o0.OooOOo0();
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
        public final void onChanged(AbstractC1948v0<ClassifyEntity> v0Var) {
            ClassifyActivity classifyActivity = ClassifyActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(classifyActivity, v0Var, new C2959OooO00o(), new OooO0O0(), null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ClassifyActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Vod vod = (Vod) item;
                ClassifyActivity classifyActivity = ClassifyActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", vod.getVodid()), C1976vs.OooO00o("Pic", vod.getCoverpic())};
                Intent intent = new Intent(classifyActivity, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                classifyActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_xj.bean.Vod");
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ClassifyActivity.this.OooO = 1;
            ClassifyActivity.this.OooO0o0().OooOO0("listing-" + ClassifyActivity.this.OooOO0 + '-' + ClassifyActivity.this.OooOO0O + '-' + ClassifyActivity.this.OooOO0o + '-' + ClassifyActivity.this.OooOOO0 + '-' + ClassifyActivity.this.OooOOO + "-0-" + ClassifyActivity.this.OooOOOO + '-' + ClassifyActivity.this.OooOOOo + '-' + ClassifyActivity.this.OooOOo0 + '-' + ClassifyActivity.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Grid2ColumnAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final Grid2ColumnAdapter invoke() {
            return new Grid2ColumnAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOO0 = i == 0 ? "0" : this.OooO0o0.getCategories().get(i - 1).getCateid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOOO */
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOO0o = i == 0 ? "0" : this.OooO0o0.getYears().get(i - 1).getYearid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOO0O = i == 0 ? "0" : this.OooO0o0.getAreas().get(i - 1).getAreaid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOOOO */
    /* loaded from: classes5.dex */
    public static final class OooOOOO extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOOO0 = i == 0 ? 0 : this.OooO0o0.getDefinitions().get(i - 1).getKeyid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOo */
    /* loaded from: classes5.dex */
    public static final class OooOo extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOOOo = i == 0 ? 0 : this.OooO0o0.getLangvoices().get(i - 1).getKeyid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$OooOo00 */
    /* loaded from: classes5.dex */
    public static final class OooOo00 extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOOO = i == 0 ? 0 : this.OooO0o0.getDurations().get(i - 1).getKeyid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$Oooo0 */
    /* loaded from: classes5.dex */
    public static final class Oooo0 extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo0(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOOo0 = i == 0 ? 0 : this.OooO0o0.getOrders().get(i - 1).getKeyid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_xj.ui.activity.ClassifyActivity$Oooo000 */
    /* loaded from: classes5.dex */
    public static final class Oooo000 extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public final /* synthetic */ ClassifyEntity OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Oooo000(ClassifyEntity classifyEntity) {
            super(1);
            this.OooO0o0 = classifyEntity;
        }

        public final void OooO0O0(int i) {
            ClassifyActivity.this.OooOOOO = i == 0 ? 0 : this.OooO0o0.getMosaics().get(i - 1).getKeyid();
            ClassifyActivity.this.OooO0o();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    public static final /* synthetic */ XjActivityBaseTitleAndRvBinding OooOO0o(ClassifyActivity classifyActivity) {
        return classifyActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0Oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
        Oooo00O().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        XjActivityBaseTitleAndRvBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText("影片分类");
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), Oooo00O(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_xj.ui.activity.ClassifyActivity$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    return;
                }
                if (childAdapterPosition % 2 == 0) {
                    rect.left = C1257bp.OooO0O0(3);
                    rect.right = C1257bp.OooO0O0(3);
                    return;
                }
                rect.right = C1257bp.OooO0O0(3);
                rect.left = C1257bp.OooO0O0(3);
            }
        });
        OooO0Oo.OooO0o0.Oooo0(new OooO0o());
        OooO0Oo.OooO0o0.Oooo00o(new OooO());
    }

    public final Grid2ColumnAdapter Oooo00O() {
        return (Grid2ColumnAdapter) this.OooO0oo.getValue();
    }

    public final void Oooo00o(ClassifyEntity classifyEntity) {
        if (Oooo00O().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.xj_item_classify_header_layout;
            RecyclerView recyclerView = OooO0Oo().OooO0Oo;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                TabLayout tabLayout = (TabLayout) inflate.findViewById(R$id.tl_category);
                TabLayout tabLayout2 = (TabLayout) inflate.findViewById(R$id.tl_areas);
                TabLayout tabLayout3 = (TabLayout) inflate.findViewById(R$id.tl_years);
                TabLayout tabLayout4 = (TabLayout) inflate.findViewById(R$id.tl_definitions);
                TabLayout tabLayout5 = (TabLayout) inflate.findViewById(R$id.tl_durations);
                TabLayout tabLayout6 = (TabLayout) inflate.findViewById(R$id.tl_mosaics);
                TabLayout tabLayout7 = (TabLayout) inflate.findViewById(R$id.tl_language);
                TabLayout tabLayout8 = (TabLayout) inflate.findViewById(R$id.tl_orders);
                C1907tw.OooO0Oo(tabLayout, "tlCategory");
                CustomViewExtKt.OooO00o(tabLayout, new OooOO0O(classifyEntity));
                C1907tw.OooO0Oo(tabLayout2, "tlAreas");
                CustomViewExtKt.OooO00o(tabLayout2, new OooOOO0(classifyEntity));
                C1907tw.OooO0Oo(tabLayout3, "tlYears");
                CustomViewExtKt.OooO00o(tabLayout3, new OooOOO(classifyEntity));
                C1907tw.OooO0Oo(tabLayout4, "tlDefinitions");
                CustomViewExtKt.OooO00o(tabLayout4, new OooOOOO(classifyEntity));
                C1907tw.OooO0Oo(tabLayout5, "tlDurations");
                CustomViewExtKt.OooO00o(tabLayout5, new OooOo00(classifyEntity));
                C1907tw.OooO0Oo(tabLayout7, "tlLanguage");
                CustomViewExtKt.OooO00o(tabLayout7, new OooOo(classifyEntity));
                C1907tw.OooO0Oo(tabLayout6, "tlMosaics");
                CustomViewExtKt.OooO00o(tabLayout6, new Oooo000(classifyEntity));
                C1907tw.OooO0Oo(tabLayout8, "tlOrders");
                CustomViewExtKt.OooO00o(tabLayout8, new Oooo0(classifyEntity));
                tabLayout.addTab(tabLayout.newTab().setText("全部"));
                tabLayout2.addTab(tabLayout2.newTab().setText("全部"));
                tabLayout3.addTab(tabLayout3.newTab().setText("全部"));
                tabLayout4.addTab(tabLayout4.newTab().setText("全部"));
                tabLayout5.addTab(tabLayout5.newTab().setText("全部"));
                tabLayout6.addTab(tabLayout6.newTab().setText("全部"));
                tabLayout7.addTab(tabLayout7.newTab().setText("全部"));
                tabLayout8.addTab(tabLayout8.newTab().setText("全部"));
                for (ClassifyEntity.Category category : classifyEntity.getCategories()) {
                    tabLayout.addTab(tabLayout.newTab().setText(category.getCatename()));
                }
                for (ClassifyEntity.Area area : classifyEntity.getAreas()) {
                    tabLayout2.addTab(tabLayout2.newTab().setText(area.getAreaname()));
                }
                for (ClassifyEntity.Year year : classifyEntity.getYears()) {
                    tabLayout3.addTab(tabLayout3.newTab().setText(year.getYearname()));
                }
                for (ClassifyEntity.Definition definition : classifyEntity.getDefinitions()) {
                    tabLayout4.addTab(tabLayout4.newTab().setText(definition.getValue()));
                }
                for (ClassifyEntity.Duration duration : classifyEntity.getDurations()) {
                    tabLayout5.addTab(tabLayout5.newTab().setText(duration.getValue()));
                }
                for (ClassifyEntity.Mosaic mosaic : classifyEntity.getMosaics()) {
                    tabLayout6.addTab(tabLayout6.newTab().setText(mosaic.getValue()));
                }
                for (ClassifyEntity.Langvoice langvoice : classifyEntity.getLangvoices()) {
                    tabLayout7.addTab(tabLayout7.newTab().setText(langvoice.getValue()));
                }
                for (ClassifyEntity.Order order : classifyEntity.getOrders()) {
                    tabLayout8.addTab(tabLayout8.newTab().setText(order.getValue()));
                }
                Grid2ColumnAdapter Oooo00O = Oooo00O();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OooO0o(Oooo00O, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }
}
