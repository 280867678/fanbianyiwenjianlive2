package com.niming.weipa.ui.focus_on.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.niming.framework.b.g;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.CityBean;
import com.niming.weipa.model.CityModel;
import com.niming.weipa.ui.focus_on.widget.f;
import com.niming.weipa.ui.focus_on.widget.q;
import com.niming.weipa.utils.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChooseLouFenAddressActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020\"H\u0002J\u0012\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016R.\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006,"}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/ChooseLouFenAddressActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "cityDataList", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/CityBean;", "Lkotlin/collections/ArrayList;", "getCityDataList", "()Ljava/util/ArrayList;", "setCityDataList", "(Ljava/util/ArrayList;)V", "isAddCountry", "", "()Z", "setAddCountry", "(Z)V", "isShowHotCity", "setShowHotCity", "province", "", "getProvince", "()Ljava/lang/String;", "setProvince", "(Ljava/lang/String;)V", "provinceAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getProvinceAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setProvinceAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "sonCityAdapter", "getSonCityAdapter", "setSonCityAdapter", "finishResult", "", "city", "getViewRes", "", "initRvProvince", "initRvSonCity", "initView", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ChooseLouFenAddressActivity extends BaseActivity {
    @Nullable
    private ArrayList<CityBean> o0;
    @NotNull
    private com.chad.library.adapter.base.a p0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private com.chad.library.adapter.base.a q0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private String r0 = "";
    private boolean s0 = true;
    private boolean t0 = true;
    private HashMap u0;
    public static final a x0 = new a(null);
    private static int v0 = 11;
    private static int w0 = 12;

    /* compiled from: ChooseLouFenAddressActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final int a() {
            return ChooseLouFenAddressActivity.v0;
        }

        public final int b() {
            return ChooseLouFenAddressActivity.w0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i) {
            ChooseLouFenAddressActivity.v0 = i;
        }

        public final void b(int i) {
            ChooseLouFenAddressActivity.w0 = i;
        }

        public static /* synthetic */ void a(a aVar, Activity activity, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            aVar.a(activity, str, z, z2);
        }

        @JvmStatic
        public final void a(@NotNull Activity activity, @NotNull String searchTypeJson, boolean z, boolean z2) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(searchTypeJson, "searchTypeJson");
            Intent intent = new Intent(activity, ChooseLouFenAddressActivity.class);
            intent.putExtra("searchTypeJson", searchTypeJson);
            intent.putExtra("isShowHotCity", z);
            intent.putExtra("isAddCountry", z2);
            activity.startActivityForResult(intent, a());
        }
    }

    /* compiled from: ChooseLouFenAddressActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<CityBean, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b() {
            super(1);
            ChooseLouFenAddressActivity.this = r1;
        }

        public final void a(@NotNull CityBean it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            List<CityBean.SearchSonCityBean> sonCity = it.getSon_city();
            if ((it.getSearch_son_city() == null || it.getSearch_son_city().size() == 0) && (it.getSon_city() == null || it.getSon_city().size() == 0)) {
                ChooseLouFenAddressActivity chooseLouFenAddressActivity = ChooseLouFenAddressActivity.this;
                String province = it.getProvince();
                Intrinsics.checkExpressionValueIsNotNull(province, "it.province");
                chooseLouFenAddressActivity.a(province, "");
                return;
            }
            if (it.getSon_city() == null || it.getSon_city().size() == 0) {
                sonCity = it.getSearch_son_city();
            } else if (it.getSearch_son_city() == null || it.getSearch_son_city().size() == 0) {
                sonCity = it.getSon_city();
            }
            ChooseLouFenAddressActivity.this.h().getData().clear();
            Intrinsics.checkExpressionValueIsNotNull(sonCity, "sonCity");
            if (!sonCity.isEmpty()) {
                ArrayList a2 = j.a(new CityModel[0]);
                for (CityBean.SearchSonCityBean city : sonCity) {
                    Intrinsics.checkExpressionValueIsNotNull(city, "city");
                    a2.add(new CityModel(city.getCity(), false));
                }
                ChooseLouFenAddressActivity.this.h().a((Collection) a2);
            }
            ChooseLouFenAddressActivity chooseLouFenAddressActivity2 = ChooseLouFenAddressActivity.this;
            String province2 = it.getProvince();
            Intrinsics.checkExpressionValueIsNotNull(province2, "it.province");
            chooseLouFenAddressActivity2.b(province2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CityBean cityBean) {
            a(cityBean);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ChooseLouFenAddressActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<String, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c() {
            super(1);
            ChooseLouFenAddressActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ChooseLouFenAddressActivity chooseLouFenAddressActivity = ChooseLouFenAddressActivity.this;
            chooseLouFenAddressActivity.a(chooseLouFenAddressActivity.d(), it);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Activity activity, @NotNull String str, boolean z, boolean z2) {
        x0.a(activity, str, z, z2);
    }

    private final void m() {
        ArrayList<CityBean> arrayList = this.o0;
        if (arrayList == null || arrayList.size() != 0) {
            RecyclerView rvProvince = (RecyclerView) a(R.id.rvProvince);
            Intrinsics.checkExpressionValueIsNotNull(rvProvince, "rvProvince");
            rvProvince.setLayoutManager(new LinearLayoutManager(this.activity));
            RecyclerView rvProvince2 = (RecyclerView) a(R.id.rvProvince);
            Intrinsics.checkExpressionValueIsNotNull(rvProvince2, "rvProvince");
            rvProvince2.setAdapter(this.p0);
            q qVar = new q();
            qVar.a(new b());
            this.p0.a(CityBean.class, qVar, (i.f) null);
            ArrayList<CityBean> arrayList2 = this.o0;
            if (arrayList2 != null) {
                this.p0.a((Collection) arrayList2);
                n();
            }
        }
    }

    private final void n() {
        RecyclerView rvSonCity = (RecyclerView) a(R.id.rvSonCity);
        Intrinsics.checkExpressionValueIsNotNull(rvSonCity, "rvSonCity");
        rvSonCity.setLayoutManager(new LinearLayoutManager(this.activity));
        RecyclerView rvSonCity2 = (RecyclerView) a(R.id.rvSonCity);
        Intrinsics.checkExpressionValueIsNotNull(rvSonCity2, "rvSonCity");
        rvSonCity2.setAdapter(this.q0);
        f fVar = new f();
        fVar.a(new c());
        this.q0.a(CityModel.class, fVar, (i.f) null);
    }

    public View a(int i) {
        if (this.u0 == null) {
            this.u0 = new HashMap();
        }
        View view = (View) this.u0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.u0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@Nullable ArrayList<CityBean> arrayList) {
        this.o0 = arrayList;
    }

    public void b() {
        HashMap hashMap = this.u0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final String d() {
        return this.r0;
    }

    @NotNull
    public final com.chad.library.adapter.base.a g() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_choose_lou_fen_address;
    }

    @NotNull
    public final com.chad.library.adapter.base.a h() {
        return this.q0;
    }

    public final boolean i() {
        return this.t0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("searchTypeJson");
        boolean z = true;
        this.s0 = getIntent().getBooleanExtra("isShowHotCity", true);
        this.t0 = getIntent().getBooleanExtra("isAddCountry", true);
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "stringExtra");
        if (stringExtra.length() != 0) {
            z = false;
        }
        if (!z) {
            List a2 = g.a(stringExtra, CityBean.class);
            if (a2 != null) {
                this.o0 = (ArrayList) a2;
                if (this.t0) {
                    CityBean cityBean = new CityBean();
                    cityBean.setProvince("全部");
                    ArrayList<CityBean> arrayList = this.o0;
                    if (arrayList != null) {
                        arrayList.add(0, cityBean);
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.CityBean> /* = java.util.ArrayList<com.niming.weipa.model.CityBean> */");
            }
        }
        initTitle((TitleView) a(R.id.titleView), "选择地区");
        if (this.s0) {
            TextView tvAllCity = (TextView) a(R.id.tvAllCity);
            Intrinsics.checkExpressionValueIsNotNull(tvAllCity, "tvAllCity");
            tvAllCity.setVisibility(0);
        } else {
            TextView tvAllCity2 = (TextView) a(R.id.tvAllCity);
            Intrinsics.checkExpressionValueIsNotNull(tvAllCity2, "tvAllCity");
            tvAllCity2.setVisibility(8);
        }
        m();
    }

    public final boolean j() {
        return this.s0;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.p0 = aVar;
    }

    public final void b(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.q0 = aVar;
    }

    @Nullable
    public final ArrayList<CityBean> c() {
        return this.o0;
    }

    public final void a(@NotNull String province, @NotNull String city) {
        Intrinsics.checkParameterIsNotNull(province, "province");
        Intrinsics.checkParameterIsNotNull(city, "city");
        Intent intent = new Intent(this.activity, ChooseLouFenAddressActivity.class);
        intent.putExtra("province", province);
        intent.putExtra("city", city);
        setResult(w0, intent);
        this.activity.finish();
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.r0 = str;
    }

    public final void c(boolean z) {
        this.s0 = z;
    }

    public final void b(boolean z) {
        this.t0 = z;
    }
}
