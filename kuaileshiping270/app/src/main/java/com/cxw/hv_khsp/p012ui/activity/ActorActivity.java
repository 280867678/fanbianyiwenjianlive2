package com.cxw.hv_khsp.p012ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.adapter.ActorsAdapter;
import com.cxw.hv_khsp.adapter.AreaAdapter;
import com.cxw.hv_khsp.bean.ActorEntity;
import com.cxw.hv_khsp.databinding.KhspActivityClassifyBinding;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1408fv;
import com.google.android.exoplayer2.util.C1411fy;
import com.google.android.exoplayer2.util.C1512iv;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity */
/* loaded from: classes4.dex */
public final class ActorActivity extends BaseActivity<KhSpViewModel, KhspActivityClassifyBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO0O0());
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooOO0O.OooO0Oo);
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooOO0.OooO0Oo);

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ActorEntity.ActorEntityItem actorEntityItem = (ActorEntity.ActorEntityItem) item;
                ActorActivity actorActivity = ActorActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", actorEntityItem.getActorId()), C1976vs.OooO00o("Title", actorEntityItem.getActorName())};
                Intent intent = new Intent(actorActivity, InfoFlowActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                actorActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.ActorEntity.ActorEntityItem");
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends TypeToken<List<? extends ActorEntity.ActorEntityItem>> {
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Map<String, ? extends List<? extends ActorEntity.ActorEntityItem>>> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final Map<String, List<ActorEntity.ActorEntityItem>> invoke() {
            List OooOOOO = ActorActivity.this.OooOOOO();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : OooOOOO) {
                String name = ((ActorEntity.ActorEntityItem) obj).getActorFigureMap().getArea().get(0).getName();
                Object obj2 = linkedHashMap.get(name);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(name, obj2);
                }
                ((List) obj2).add(obj);
            }
            return linkedHashMap;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ActorActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ActorActivity.this.OooOOo0().OoooOoo((Collection) ActorActivity.this.OooOOOo().get((String) item));
                ActorActivity.this.OooOOo().Ooooooo(i);
                ActorActivity.this.OooOOo().notifyDataSetChanged();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ActorsAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorsAdapter invoke() {
            return new ActorsAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.activity.ActorActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<AreaAdapter> {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final AreaAdapter invoke() {
            return new AreaAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooOOo().OoooOoo(OooOOOo().keySet());
        OooOOo0().OoooOoo(OooOOOo().get(OooOOOO().get(0).getActorFigureMap().getArea().get(0).getName()));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
        OooOOo().OooooOo(new OooO0o());
        OooOOo0().OooooOo(new OooO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        KhspActivityClassifyBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "labelRv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOOo(), false, 4, null);
        RecyclerView recyclerView2 = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView2, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(this, 3), OooOOo0(), false, 4, null);
        OooO0Oo.OooO0o.OooOooO(false);
        OooO0Oo.OooO0o.OooOooo(false);
    }

    /* JADX WARN: Finally extract failed */
    public final List<ActorEntity.ActorEntityItem> OooOOOO() {
        StringBuilder sb = new StringBuilder();
        InputStream open = getAssets().open("actors.json");
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(open);
            sb.append(C1512iv.OooO0OO(new InputStreamReader(bufferedInputStream, C1411fy.OooO00o)));
            C1408fv.OooO00o(bufferedInputStream, null);
            C1408fv.OooO00o(open, null);
            Object fromJson = new Gson().fromJson(sb.toString(), new OooO00o().getType());
            C1907tw.OooO0Oo(fromJson, "Gson().fromJson(\n       …tem>>() {}.type\n        )");
            return (List) fromJson;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    public final Map<String, List<ActorEntity.ActorEntityItem>> OooOOOo() {
        return (Map) this.OooO0oO.getValue();
    }

    public final AreaAdapter OooOOo() {
        return (AreaAdapter) this.OooO0oo.getValue();
    }

    public final ActorsAdapter OooOOo0() {
        return (ActorsAdapter) this.OooO.getValue();
    }
}
