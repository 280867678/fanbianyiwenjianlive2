package com.niming.weipa.p298ui.focus_on.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.CityBean;
import com.niming.weipa.model.CityModel;
import com.niming.weipa.p298ui.focus_on.widget.CityChooseBindView;
import com.niming.weipa.p298ui.focus_on.widget.ProvinceChooseBindView;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020\"H\u0002J\u0012\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016R.\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006,"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/ChooseLouFenAddressActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "cityDataList", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/CityBean;", "Lkotlin/collections/ArrayList;", "getCityDataList", "()Ljava/util/ArrayList;", "setCityDataList", "(Ljava/util/ArrayList;)V", "isAddCountry", "", "()Z", "setAddCountry", "(Z)V", "isShowHotCity", "setShowHotCity", "province", "", "getProvince", "()Ljava/lang/String;", "setProvince", "(Ljava/lang/String;)V", "provinceAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getProvinceAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setProvinceAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "sonCityAdapter", "getSonCityAdapter", "setSonCityAdapter", "finishResult", "", "city", "getViewRes", "", "initRvProvince", "initRvSonCity", "initView", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity */
/* loaded from: classes2.dex */
public final class ChooseLouFenAddressActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5504a f29928a = new C5504a(null);

    /* renamed from: h */
    private static int f29929h = 11;

    /* renamed from: i */
    private static int f29930i = 12;
    @Nullable

    /* renamed from: b */
    private ArrayList<CityBean> f29931b;
    @NotNull

    /* renamed from: c */
    private BaseBinderAdapter f29932c = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: d */
    private BaseBinderAdapter f29933d = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: e */
    private String f29934e = "";

    /* renamed from: f */
    private boolean f29935f = true;

    /* renamed from: g */
    private boolean f29936g = true;

    /* renamed from: j */
    private HashMap f29937j;

    @JvmStatic
    /* renamed from: a */
    public static final void m10422a(@NotNull Activity activity, @NotNull String str, boolean z, boolean z2) {
        f29928a.m10400a(activity, str, z, z2);
    }

    /* renamed from: c */
    public View m10411c(int i) {
        if (this.f29937j == null) {
            this.f29937j = new HashMap();
        }
        View view = (View) this.f29937j.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29937j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_choose_lou_fen_address;
    }

    /* renamed from: i */
    public void m10405i() {
        HashMap hashMap = this.f29937j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: ChooseLouFenAddressActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/niming/weipa/model/CityBean;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5505b extends Lambda implements Function1<CityBean, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5505b() {
            super(1);
            ChooseLouFenAddressActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(CityBean cityBean) {
            m10396a(cityBean);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10396a(@NotNull CityBean it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            List<CityBean.SearchSonCityBean> sonCity = it.getSon_city();
            if ((it.getSearch_son_city() == null || it.getSearch_son_city().size() == 0) && (it.getSon_city() == null || it.getSon_city().size() == 0)) {
                ChooseLouFenAddressActivity chooseLouFenAddressActivity = ChooseLouFenAddressActivity.this;
                String province = it.getProvince();
                Intrinsics.checkExpressionValueIsNotNull(province, "it.province");
                chooseLouFenAddressActivity.m10419a(province, "");
                return;
            }
            if (it.getSon_city() == null || it.getSon_city().size() == 0) {
                sonCity = it.getSearch_son_city();
            } else if (it.getSearch_son_city() == null || it.getSearch_son_city().size() == 0) {
                sonCity = it.getSon_city();
            }
            ChooseLouFenAddressActivity.this.m10412c().m27247b().clear();
            Intrinsics.checkExpressionValueIsNotNull(sonCity, "sonCity");
            if (!sonCity.isEmpty()) {
                ArrayList a = CommonExt.m6539a(new CityModel[0]);
                for (CityBean.SearchSonCityBean city : sonCity) {
                    Intrinsics.checkExpressionValueIsNotNull(city, "city");
                    a.add(new CityModel(city.getCity(), false));
                }
                ChooseLouFenAddressActivity.this.m10412c().mo27079b((Collection) a);
            }
            ChooseLouFenAddressActivity chooseLouFenAddressActivity2 = ChooseLouFenAddressActivity.this;
            String province2 = it.getProvince();
            Intrinsics.checkExpressionValueIsNotNull(province2, "it.province");
            chooseLouFenAddressActivity2.m10420a(province2);
        }
    }

    /* compiled from: ChooseLouFenAddressActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5506c extends Lambda implements Function1<String, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5506c() {
            super(1);
            ChooseLouFenAddressActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m10395a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10395a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ChooseLouFenAddressActivity chooseLouFenAddressActivity = ChooseLouFenAddressActivity.this;
            chooseLouFenAddressActivity.m10419a(chooseLouFenAddressActivity.m10410d(), it);
        }
    }

    @Nullable
    /* renamed from: a */
    public final ArrayList<CityBean> m10424a() {
        return this.f29931b;
    }

    /* renamed from: a */
    public final void m10418a(@Nullable ArrayList<CityBean> arrayList) {
        this.f29931b = arrayList;
    }

    /* renamed from: a */
    public final void m10421a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29932c = aVar;
    }

    @NotNull
    /* renamed from: b */
    public final BaseBinderAdapter m10416b() {
        return this.f29932c;
    }

    /* renamed from: b */
    public final void m10414b(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29933d = aVar;
    }

    @NotNull
    /* renamed from: c */
    public final BaseBinderAdapter m10412c() {
        return this.f29933d;
    }

    /* renamed from: a */
    public final void m10420a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29934e = str;
    }

    @NotNull
    /* renamed from: d */
    public final String m10410d() {
        return this.f29934e;
    }

    /* renamed from: a */
    public final void m10417a(boolean z) {
        this.f29935f = z;
    }

    /* renamed from: e */
    public final boolean m10409e() {
        return this.f29935f;
    }

    /* renamed from: b */
    public final void m10413b(boolean z) {
        this.f29936g = z;
    }

    /* renamed from: f */
    public final boolean m10408f() {
        return this.f29936g;
    }

    /* compiled from: ChooseLouFenAddressActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/ChooseLouFenAddressActivity$Companion;", "", "()V", "CHOOSE_ADDRESS_REQUEST_CODE", "", "getCHOOSE_ADDRESS_REQUEST_CODE", "()I", "setCHOOSE_ADDRESS_REQUEST_CODE", "(I)V", "CHOOSE_ADDRESS_RESULT_CODE", "getCHOOSE_ADDRESS_RESULT_CODE", "setCHOOSE_ADDRESS_RESULT_CODE", TtmlNode.f19458L, "", "activity", "Landroid/app/Activity;", "searchTypeJson", "", "isShowHotCity", "", "isAddCountry", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5504a {
        private C5504a() {
        }

        public /* synthetic */ C5504a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m10402a() {
            return ChooseLouFenAddressActivity.f29929h;
        }

        /* renamed from: a */
        public final void m10401a(int i) {
            ChooseLouFenAddressActivity.f29929h = i;
        }

        /* renamed from: b */
        public final int m10398b() {
            return ChooseLouFenAddressActivity.f29930i;
        }

        /* renamed from: b */
        public final void m10397b(int i) {
            ChooseLouFenAddressActivity.f29930i = i;
        }

        @JvmStatic
        /* renamed from: a */
        public static /* synthetic */ void m10399a(C5504a aVar, Activity activity, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            aVar.m10400a(activity, str, z, z2);
        }

        @JvmStatic
        /* renamed from: a */
        public final void m10400a(@NotNull Activity activity, @NotNull String searchTypeJson, boolean z, boolean z2) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(searchTypeJson, "searchTypeJson");
            Intent intent = new Intent(activity, ChooseLouFenAddressActivity.class);
            intent.putExtra("searchTypeJson", searchTypeJson);
            intent.putExtra("isShowHotCity", z);
            intent.putExtra("isAddCountry", z2);
            activity.startActivityForResult(intent, m10402a());
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("searchTypeJson");
        boolean z = true;
        this.f29935f = getIntent().getBooleanExtra("isShowHotCity", true);
        this.f29936g = getIntent().getBooleanExtra("isAddCountry", true);
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "stringExtra");
        if (stringExtra.length() != 0) {
            z = false;
        }
        if (!z) {
            List b = JSONUtil.m12168b(stringExtra, CityBean.class);
            if (b != null) {
                this.f29931b = (ArrayList) b;
                if (this.f29936g) {
                    CityBean cityBean = new CityBean();
                    cityBean.setProvince("全部");
                    ArrayList<CityBean> arrayList = this.f29931b;
                    if (arrayList != null) {
                        arrayList.add(0, cityBean);
                    }
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.CityBean> /* = java.util.ArrayList<com.niming.weipa.model.CityBean> */");
            }
        }
        initTitle((TitleView) m10411c(C5205R.C5207id.titleView), "选择地区");
        if (this.f29935f) {
            TextView tvAllCity = (TextView) m10411c(C5205R.C5207id.tvAllCity);
            Intrinsics.checkExpressionValueIsNotNull(tvAllCity, "tvAllCity");
            tvAllCity.setVisibility(0);
        } else {
            TextView tvAllCity2 = (TextView) m10411c(C5205R.C5207id.tvAllCity);
            Intrinsics.checkExpressionValueIsNotNull(tvAllCity2, "tvAllCity");
            tvAllCity2.setVisibility(8);
        }
        m10404j();
    }

    /* renamed from: j */
    private final void m10404j() {
        ArrayList<CityBean> arrayList = this.f29931b;
        if (arrayList == null || arrayList.size() != 0) {
            RecyclerView rvProvince = (RecyclerView) m10411c(C5205R.C5207id.rvProvince);
            Intrinsics.checkExpressionValueIsNotNull(rvProvince, "rvProvince");
            rvProvince.setLayoutManager(new LinearLayoutManager(this.activity));
            RecyclerView rvProvince2 = (RecyclerView) m10411c(C5205R.C5207id.rvProvince);
            Intrinsics.checkExpressionValueIsNotNull(rvProvince2, "rvProvince");
            rvProvince2.setAdapter(this.f29932c);
            ProvinceChooseBindView qVar = new ProvinceChooseBindView();
            qVar.m9322a(new C5505b());
            this.f29932c.m27167a(CityBean.class, qVar, (DiffUtil.AbstractC1018e) null);
            ArrayList<CityBean> arrayList2 = this.f29931b;
            if (arrayList2 != null) {
                this.f29932c.mo27079b((Collection) arrayList2);
                m10403k();
            }
        }
    }

    /* renamed from: k */
    private final void m10403k() {
        RecyclerView rvSonCity = (RecyclerView) m10411c(C5205R.C5207id.rvSonCity);
        Intrinsics.checkExpressionValueIsNotNull(rvSonCity, "rvSonCity");
        rvSonCity.setLayoutManager(new LinearLayoutManager(this.activity));
        RecyclerView rvSonCity2 = (RecyclerView) m10411c(C5205R.C5207id.rvSonCity);
        Intrinsics.checkExpressionValueIsNotNull(rvSonCity2, "rvSonCity");
        rvSonCity2.setAdapter(this.f29933d);
        CityChooseBindView fVar = new CityChooseBindView();
        fVar.m9455a(new C5506c());
        this.f29933d.m27167a(CityModel.class, fVar, (DiffUtil.AbstractC1018e) null);
    }

    /* renamed from: a */
    public final void m10419a(@NotNull String province, @NotNull String city) {
        Intrinsics.checkParameterIsNotNull(province, "province");
        Intrinsics.checkParameterIsNotNull(city, "city");
        Intent intent = new Intent(this.activity, ChooseLouFenAddressActivity.class);
        intent.putExtra("province", province);
        intent.putExtra("city", city);
        setResult(f29930i, intent);
        this.activity.finish();
    }
}
