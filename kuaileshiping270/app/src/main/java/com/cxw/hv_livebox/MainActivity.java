package com.cxw.hv_livebox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_livebox.adapter.LivePlatformAdapter;
import com.cxw.hv_livebox.bean.LiveBoxEntity;
import com.cxw.hv_livebox.databinding.LiveboxActivityMainBinding;
import com.cxw.hv_livebox.net.LiveBoxViewModel;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;

@Router(path = "/LiveBox/MainActivity")
/* loaded from: classes4.dex */
public final class MainActivity extends BaseActivity<LiveBoxViewModel, LiveboxActivityMainBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends LiveBoxEntity>> {

        /* renamed from: com.cxw.hv_livebox.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2851OooO00o extends AbstractC1943uw implements AbstractC2015wv<LiveBoxEntity, C2122zs> {
            public C2851OooO00o() {
                super(1);
            }

            public final void OooO0O0(LiveBoxEntity liveBoxEntity) {
                C1907tw.OooO0o0(liveBoxEntity, "it");
                TextView textView = MainActivity.OooOO0O(MainActivity.this).OooO0O0;
                C1907tw.OooO0Oo(textView, "binding.lives");
                C2090yw ywVar = C2090yw.OooO00o;
                String format = String.format("直播列表(%s)", Arrays.copyOf(new Object[]{Integer.valueOf(liveBoxEntity.getPingtai().size())}, 1));
                C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
                textView.setText(format);
                MainActivity.this.OooOOO0().OoooOoo(liveBoxEntity.getPingtai());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(LiveBoxEntity liveBoxEntity) {
                OooO0O0(liveBoxEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<LiveBoxEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C2851OooO00o(), null, null, 12, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                LiveBoxEntity.Pingtai pingtai = (LiveBoxEntity.Pingtai) item;
                MainActivity mainActivity = MainActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("par", pingtai.getAddress()), C1976vs.OooO00o("name", pingtai.getTitle())};
                Intent intent = new Intent(mainActivity, LivesActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                mainActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_livebox.bean.LiveBoxEntity.Pingtai");
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<LivePlatformAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final LivePlatformAdapter invoke() {
            return new LivePlatformAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ LiveboxActivityMainBinding OooOO0O(MainActivity mainActivity) {
        return mainActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0OO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooO0O0("json.txt", 0);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOO0().OooooOo(new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LiveboxActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 3), OooOOO0(), false, 4, null);
    }

    public final LivePlatformAdapter OooOOO0() {
        return (LivePlatformAdapter) this.OooO0oO.getValue();
    }
}
