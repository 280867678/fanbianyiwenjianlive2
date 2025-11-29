package com.cxw.hv_khsp.p012ui.activity;

import android.content.Intent;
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
import com.cxw.hv_khsp.adapter.ChannelAdapter;
import com.cxw.hv_khsp.bean.ChannelEntity;
import com.cxw.hv_khsp.net.KhSpViewModel;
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
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;

/* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity */
/* loaded from: classes4.dex */
public final class ChannelActivity extends BaseActivity<KhSpViewModel, BaseTitleRvLayoutBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ChannelAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ChannelAdapter invoke() {
            return new ChannelAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ChannelEntity>> {

        /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2832OooO00o extends AbstractC1943uw implements AbstractC2015wv<ChannelEntity, C2122zs> {
            public C2832OooO00o() {
                super(1);
            }

            public final void OooO0O0(ChannelEntity channelEntity) {
                C1907tw.OooO0o0(channelEntity, "c");
                ChannelActivity.OooOO0O(ChannelActivity.this).OooO0o.OooOOo0();
                ChannelActivity.this.OooOOO0().OoooOoo(channelEntity);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ChannelEntity channelEntity) {
                OooO0O0(channelEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<ChannelEntity> v0Var) {
            ChannelActivity channelActivity = ChannelActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(channelActivity, v0Var, new C2832OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChannelActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements oOO {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ChannelEntity.ChannelEntityItem channelEntityItem = (ChannelEntity.ChannelEntityItem) item;
                ChannelActivity channelActivity = ChannelActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ChannelId", channelEntityItem.getChannelId()), C1976vs.OooO00o("Title", channelEntityItem.getChannelName())};
                Intent intent = new Intent(channelActivity, InfoFlowActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                channelActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.ChannelEntity.ChannelEntityItem");
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ChannelActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ChannelActivity.this.OooO0o0().OooOOO();
        }
    }

    public static final /* synthetic */ BaseTitleRvLayoutBinding OooOO0O(ChannelActivity channelActivity) {
        return channelActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO00o());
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
        OooOOO0().OooooOo(new OooO0OO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        BaseTitleRvLayoutBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText("频道");
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 4), OooOOO0(), false, 4, null);
        OooO0Oo.OooO0o.OooOooO(false);
        OooO0Oo.OooO0o.Oooo0(new OooO0o());
    }

    public final ChannelAdapter OooOOO0() {
        return (ChannelAdapter) this.OooO0oO.getValue();
    }
}
