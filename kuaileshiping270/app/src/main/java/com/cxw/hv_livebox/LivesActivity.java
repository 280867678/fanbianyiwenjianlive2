package com.cxw.hv_livebox;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_livebox.adapter.LivesAdapter;
import com.cxw.hv_livebox.bean.LiveListEntity;
import com.cxw.hv_livebox.databinding.LiveboxActivityLiveListBinding;
import com.cxw.hv_livebox.net.LiveBoxViewModel;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class LivesActivity extends BaseActivity<LiveBoxViewModel, LiveboxActivityLiveListBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public LiveListEntity OooO0oo;

    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends LiveListEntity>> {

        /* renamed from: com.cxw.hv_livebox.LivesActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2850OooO00o extends AbstractC1943uw implements AbstractC2015wv<LiveListEntity, C2122zs> {
            public C2850OooO00o() {
                super(1);
            }

            public final void OooO0O0(LiveListEntity liveListEntity) {
                C1907tw.OooO0o0(liveListEntity, "it");
                LivesActivity.this.OooO0oo = liveListEntity;
                LivesActivity.this.OooOOO().OoooOoo(LivesActivity.OooOO0O(LivesActivity.this).getZhubo());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(LiveListEntity liveListEntity) {
                OooO0O0(liveListEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<LiveListEntity> v0Var) {
            LivesActivity livesActivity = LivesActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(livesActivity, v0Var, new C2850OooO00o(), null, null, 12, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            LivesActivity livesActivity = LivesActivity.this;
            C1795qs[] qsVarArr = {C1976vs.OooO00o("PlayValue", LivesActivity.OooOO0O(livesActivity).getZhubo()), C1976vs.OooO00o("Position", Integer.valueOf(i))};
            Intent intent = new Intent(livesActivity, LivePlayActivity.class);
            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
            livesActivity.startActivity(intent);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            LivesActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<LivesAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final LivesAdapter invoke() {
            return new LivesAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ LiveListEntity OooOO0O(LivesActivity livesActivity) {
        LiveListEntity liveListEntity = livesActivity.OooO0oo;
        if (liveListEntity != null) {
            return liveListEntity;
        }
        C1907tw.OooOo00("mData");
        throw null;
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0Oo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        LiveBoxViewModel OooO0o0 = OooO0o0();
        String str = (String) C2048xr.OooO0O0(getIntent(), "par", null, 2, null);
        if (str == null) {
            str = "";
        }
        OooO0o0.OooO0O0(str, 1);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOO().OooooOo(new OooO0O0());
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LiveboxActivityLiveListBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(textView, "name");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "name", null, 2, null));
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOO(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_livebox.LivesActivity$initView$$inlined$with$lambda$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                rect.top = C1448h.OooO00o(LivesActivity.this, 4);
                if (childAdapterPosition % 2 == 0) {
                    rect.right = C1448h.OooO00o(LivesActivity.this, 2);
                } else {
                    rect.left = C1448h.OooO00o(LivesActivity.this, 2);
                }
            }
        });
    }

    public final LivesAdapter OooOOO() {
        return (LivesAdapter) this.OooO0oO.getValue();
    }
}
