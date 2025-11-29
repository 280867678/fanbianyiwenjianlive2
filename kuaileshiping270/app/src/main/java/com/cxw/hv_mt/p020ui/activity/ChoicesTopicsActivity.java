package com.cxw.hv_mt.p020ui.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BaseTitleRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.adapter.ChoicesTopicsAdapter;
import com.cxw.hv_mt.bean.ChoicesTopicsEntity;
import com.cxw.hv_mt.bean.ChoicesTopicsSection;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.net.MtViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity */
/* loaded from: classes5.dex */
public final class ChoicesTopicsActivity extends BaseActivity<MtViewModel, BaseTitleRvLayoutBinding> {
    public List<ChoicesTopicsSection> OooO0oO = new ArrayList();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ChoicesTopicsAdapter> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ChoicesTopicsAdapter invoke() {
            return new ChoicesTopicsAdapter(R$layout.mt_item_topic_section_title_layout, R$layout.mt_item_base_section_content_layout, ChoicesTopicsActivity.this.OooO0oO);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ChoicesTopicsEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2931OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChoicesTopicsEntity, C2122zs> {
            public C2931OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChoicesTopicsEntity choicesTopicsEntity) {
                C1907tw.OooO0o0(choicesTopicsEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                ChoicesTopicsActivity.OooOO0O(ChoicesTopicsActivity.this).OooO0o.OooOOo0();
                for (ChoicesTopicsEntity.Data data : choicesTopicsEntity.getList()) {
                    ChoicesTopicsActivity.this.OooO0oO.add(new ChoicesTopicsSection(data.getChoiceTitle(), data.getChoiceId(), 0, null, null, 28, null));
                    for (CoverTitleEntity coverTitleEntity : data.getVideoList()) {
                        ChoicesTopicsActivity.this.OooO0oO.add(new ChoicesTopicsSection(null, 0, coverTitleEntity.getVideoId(), coverTitleEntity.getTitle(), coverTitleEntity.getCoverImg().get(0), 3, null));
                    }
                }
                ChoicesTopicsActivity.this.OooOOO().OoooOoo(ChoicesTopicsActivity.this.OooO0oO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChoicesTopicsEntity choicesTopicsEntity) {
                OooO0O0(choicesTopicsEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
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
        public final void onChanged(AbstractC1948v0<ChoicesTopicsEntity> v0Var) {
            ChoicesTopicsActivity choicesTopicsActivity = ChoicesTopicsActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(choicesTopicsActivity, v0Var, new C2931OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChoicesTopicsActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO0OO */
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
                ChoicesTopicsSection choicesTopicsSection = (ChoicesTopicsSection) item;
                if (choicesTopicsSection.isHeader()) {
                    ChoicesTopicsActivity choicesTopicsActivity = ChoicesTopicsActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("choiceId", Integer.valueOf(choicesTopicsSection.getChoiceId())), C1976vs.OooO00o("NavName", choicesTopicsSection.getChoiceTitle())};
                    Intent intent = new Intent(choicesTopicsActivity, TopicDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    choicesTopicsActivity.startActivity(intent);
                    return;
                }
                ChoicesTopicsActivity choicesTopicsActivity2 = ChoicesTopicsActivity.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VideoId", Integer.valueOf(choicesTopicsSection.getVideoId()))};
                Intent intent2 = new Intent(choicesTopicsActivity2, PlayVideoActivity.class);
                C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                choicesTopicsActivity2.startActivity(intent2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.ChoicesTopicsSection");
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.activity.ChoicesTopicsActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChoicesTopicsActivity.this.OooO0oO.clear();
            ChoicesTopicsActivity.this.OooO0o0().OooO0OO();
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(ChoicesTopicsActivity choicesTopicsActivity) {
        return choicesTopicsActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOo0().observe(this, new OooO00o());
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
        OooOOO().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText("精选专题");
        OooO0Oo.OooO0Oo.setBackgroundColor(Color.parseColor("#15151C"));
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 3), OooOOO(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
    }

    public final ChoicesTopicsAdapter OooOOO() {
        return (ChoicesTopicsAdapter) this.OooO0oo.getValue();
    }
}
