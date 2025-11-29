package com.cxw.hv_lf.p013ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lf.R$id;
import com.cxw.hv_lf.R$layout;
import com.cxw.hv_lf.adapter.ActorAdapter;
import com.cxw.hv_lf.bean.LfEntity;
import com.cxw.hv_lf.databinding.LfActivityActorBinding;
import com.cxw.hv_lf.net.LfViewModel;
import com.didi.drouter.annotation.Router;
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
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lljjcoder.Interface.OnCustomCityPickerItemClickListener;
import com.lljjcoder.bean.CustomCityData;
import com.lljjcoder.citywheel.CustomConfig;
import com.lljjcoder.style.citycustome.CustomCityPicker;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

@Router(path = "/M51Fl/MainActivity")
/* renamed from: com.cxw.hv_lf.ui.ActorActivity */
/* loaded from: classes4.dex */
public final class ActorActivity extends BaseActivity<LfViewModel, LfActivityActorBinding> {
    public int OooO0oO = 1;
    public String OooO0oo = "all";
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooOO0O());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOOO0.OooO0Oo);

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1404fr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorActivity.this.OooO0oO = 1;
            ActorActivity.this.OooO0o0().OooO0OO(ActorActivity.this.OooO0oo, ActorActivity.this.OooO0oO, Integer.parseInt(ActorActivity.this.OooOo00()));
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends TypeToken<List<? extends CustomCityData>> {
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends LfEntity>> {

        /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<LfEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(LfEntity lfEntity) {
                C1907tw.OooO0o0(lfEntity, ParcelUtils.INNER_BUNDLE_KEY);
                String.valueOf(lfEntity.get(0));
                SmartRefreshLayout smartRefreshLayout = ActorActivity.OooOO0O(ActorActivity.this).OooO0oO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ActorActivity.this.OooOo0().OoooOoo(lfEntity);
                } else if (lfEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ActorActivity.this.OooOo0().OooO0Oo(lfEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(LfEntity lfEntity) {
                OooO0O0(lfEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2849OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2849OooO0O0 OooO0Oo = new C2849OooO0O0();

            public C2849OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<LfEntity> v0Var) {
            ActorActivity actorActivity = ActorActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(actorActivity, v0Var, new OooO00o(), C2849OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO0OO */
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
                ActorActivity actorActivity = ActorActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Info", (LfEntity.ActorInfoItem) item)};
                Intent intent = new Intent(actorActivity, InfoActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                actorActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lf.bean.LfEntity.ActorInfoItem");
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ActorActivity.this.OooOo0O();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements AbstractC1332dr {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorActivity.this.OooO0oO++;
            ActorActivity.this.OooO0o0().OooO0OO(ActorActivity.this.OooO0oo, ActorActivity.this.OooO0oO, Integer.parseInt(ActorActivity.this.OooOo00()));
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooOO0O() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(ActorActivity.this.getIntent(), "Key", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO extends OnCustomCityPickerItemClickListener {
        public OooOOO(CustomConfig customConfig) {
        }

        @Override // com.lljjcoder.Interface.OnCustomCityPickerItemClickListener
        public void onSelected(CustomCityData customCityData, CustomCityData customCityData2, CustomCityData customCityData3) {
            C1907tw.OooO0o0(customCityData, "province");
            C1907tw.OooO0o0(customCityData2, "city");
            ActorActivity actorActivity = ActorActivity.this;
            String id = customCityData2.getId();
            C1907tw.OooO0Oo(id, "city.id");
            actorActivity.OooO0oo = id;
            TextView textView = ActorActivity.OooOO0O(ActorActivity.this).OooO0Oo;
            C1907tw.OooO0Oo(textView, "binding.province");
            textView.setText(customCityData2.getName());
            ActorActivity.OooOO0O(ActorActivity.this).OooO0oO.OooOO0();
        }
    }

    /* renamed from: com.cxw.hv_lf.ui.ActorActivity$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 extends AbstractC1943uw implements AbstractC1618lv<ActorAdapter> {
        public static final OooOOO0 OooO0Oo = new OooOOO0();

        public OooOOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorAdapter invoke() {
            return new ActorAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ LfActivityActorBinding OooOO0O(ActorActivity actorActivity) {
        return actorActivity.OooO0Oo();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0O0().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0Oo().OooO0oO.OooOO0();
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOo0().OooooOo(new OooO0OO());
        ImageView imageView = OooO0Oo().OooO0o;
        C1907tw.OooO0Oo(imageView, "binding.showCity");
        C1768q.OooO0O0(imageView, 0L, new OooO0o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        String str;
        LfActivityActorBinding OooO0Oo = OooO0Oo();
        TextView textView = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(textView, ImagesContract.LOCAL);
        String OooOo00 = OooOo00();
        int hashCode = OooOo00.hashCode();
        if (hashCode == 49) {
            if (OooOo00.equals("1")) {
                str = "51风流-";
            }
            str = "寻欢阁-";
        } else if (hashCode == 51) {
            if (OooOo00.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                str = "一品楼-";
            }
            str = "寻欢阁-";
        } else if (hashCode != 54) {
            if (hashCode == 55 && OooOo00.equals("7")) {
                str = "杏十八-";
            }
            str = "寻欢阁-";
        } else {
            if (OooOo00.equals("6")) {
                str = "楼凤宫-";
            }
            str = "寻欢阁-";
        }
        textView.setText(str);
        TextView textView2 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(textView2, "province");
        textView2.setText("全国");
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(this), OooOo0(), false, 4, null);
        OooO0Oo.OooO0oO.Oooo0(new OooO());
        OooO0Oo.OooO0oO.Oooo00o(new OooOO0());
    }

    /* JADX WARN: Finally extract failed */
    public final List<CustomCityData> OooOOoo() {
        StringBuilder sb = new StringBuilder();
        InputStream open = getAssets().open("city.json");
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(open);
            sb.append(C1512iv.OooO0OO(new InputStreamReader(bufferedInputStream, C1411fy.OooO00o)));
            C1408fv.OooO00o(bufferedInputStream, null);
            C1408fv.OooO00o(open, null);
            Object fromJson = new Gson().fromJson(sb.toString(), new OooO00o().getType());
            C1907tw.OooO0Oo(fromJson, "Gson().fromJson(sb.toStr…stomCityData>>() {}.type)");
            return (List) fromJson;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    public final ActorAdapter OooOo0() {
        return (ActorAdapter) this.OooOO0.getValue();
    }

    public final String OooOo00() {
        return (String) this.OooO.getValue();
    }

    public final void OooOo0O() {
        CustomConfig build = new CustomConfig.Builder().title("选择城市").visibleItemsCount(5).setCustomItemLayout(Integer.valueOf(R$layout.lf_item_text_layout)).setCustomItemTextViewId(Integer.valueOf(R$id.info)).setCityData(OooOOoo()).confirTextColor("#333333").cancelTextColor("#333333").setCityWheelType(CustomConfig.WheelType.PRO_CITY).provinceCyclic(false).cityCyclic(false).build();
        CustomCityPicker customCityPicker = new CustomCityPicker(this);
        customCityPicker.setCustomConfig(build);
        customCityPicker.setOnCustomCityPickerItemClickListener(new OooOOO(build));
        customCityPicker.showCityPicker();
    }
}
