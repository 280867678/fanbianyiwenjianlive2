package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.entity.AddressEntity;
import com.seven.movie.commonres.entity.CityEntity;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonservice.dialog.service.AddressListener;
import com.seven.movie.dialog.C4417R;
import com.slzhibo.library.analytics.AopConstants;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0006\u0010\u001a\u001a\u00020\tJ\b\u0010\u001b\u001a\u00020\u0017H\u0014J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/dialog/view/AddressView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "addressEntities", "", "Lcom/seven/movie/commonres/entity/AddressEntity;", "area", "", "getArea", "()Ljava/lang/String;", "setArea", "(Ljava/lang/String;)V", "callBack", "Lcom/seven/movie/commonservice/dialog/service/AddressListener;", AopConstants.CITY, "getCity", "setCity", AopConstants.PROVINCE, "getProvince", "setProvince", "addressInfo", "", "getImplLayoutId", "", "getText", "init", "initView", "setOnCallBack", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class AddressView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private List<? extends AddressEntity> addressEntities;
    private AddressListener callBack;
    @Nullable
    private String province = "北京市";
    @Nullable
    private String city = "北京市";
    @Nullable
    private String area = "东城区";

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final /* synthetic */ AddressListener access$getCallBack$p(AddressView addressView) {
        AddressListener addressListener = addressView.callBack;
        if (addressListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callBack");
        }
        return addressListener;
    }

    @Nullable
    public final String getProvince() {
        return this.province;
    }

    public final void setProvince(@Nullable String str) {
        this.province = str;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    public final void setCity(@Nullable String str) {
        this.city = str;
    }

    @Nullable
    public final String getArea() {
        return this.area;
    }

    public final void setArea(@Nullable String str) {
        this.area = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_address;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void setOnCallBack(@NotNull AddressListener callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.callBack = callBack;
    }

    private final void initView() {
        AddressEntity addressEntity;
        AddressEntity addressEntity2;
        AddressEntity addressEntity3;
        TextView tvTitle = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        tvTitle.setText(getText());
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / 3);
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressProvince)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCity)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCityArea)).width = screenWidth;
        addressInfo();
        WheelView wvAddressProvince = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressProvince);
        Intrinsics.checkNotNullExpressionValue(wvAddressProvince, "wvAddressProvince");
        wvAddressProvince.setOffset(2);
        WheelView wvAddressProvince2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressProvince);
        Intrinsics.checkNotNullExpressionValue(wvAddressProvince2, "wvAddressProvince");
        wvAddressProvince2.setOnWheelViewListener(new WheelView.OnWheelViewListener<AddressEntity>() { // from class: com.seven.movie.dialog.view.AddressView$initView$1
            public void onSelected(int i, @Nullable AddressEntity addressEntity4) {
                List<CityEntity> city;
                CityEntity cityEntity;
                List<CityEntity> city2;
                CityEntity cityEntity2;
                List<String> area;
                List<CityEntity> city3;
                CityEntity cityEntity3;
                List<String> list = null;
                AddressView.this.setProvince(addressEntity4 != null ? addressEntity4.getName() : null);
                AddressView.this.setCity((addressEntity4 == null || (city3 = addressEntity4.getCity()) == null || (cityEntity3 = city3.get(0)) == null) ? null : cityEntity3.getName());
                AddressView.this.setArea((addressEntity4 == null || (city2 = addressEntity4.getCity()) == null || (cityEntity2 = city2.get(0)) == null || (area = cityEntity2.getArea()) == null) ? null : area.get(0));
                ((WheelView) AddressView.this._$_findCachedViewById(C4417R.C4422id.wvAddressCity)).setItems(addressEntity4 != null ? addressEntity4.getCity() : null);
                ((WheelView) AddressView.this._$_findCachedViewById(C4417R.C4422id.wvAddressCity)).setSeletion(0);
                WheelView wheelView = (WheelView) AddressView.this._$_findCachedViewById(C4417R.C4422id.wvAddressCityArea);
                if (!(addressEntity4 == null || (city = addressEntity4.getCity()) == null || (cityEntity = city.get(0)) == null)) {
                    list = cityEntity.getArea();
                }
                wheelView.setItems(list);
                ((WheelView) AddressView.this._$_findCachedViewById(C4417R.C4422id.wvAddressCityArea)).setSeletion(0);
                TextView tvTitle2 = (TextView) AddressView.this._$_findCachedViewById(C4417R.C4422id.tvTitle);
                Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
                tvTitle2.setText(AddressView.this.getText());
            }

            @Nullable
            public String setText(@Nullable AddressEntity addressEntity4) {
                String name;
                return (addressEntity4 == null || (name = addressEntity4.getName()) == null) ? "" : name;
            }
        });
        WheelView wheelView = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressProvince);
        List<? extends AddressEntity> list = this.addressEntities;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressEntities");
        }
        wheelView.setItems(list);
        List<? extends AddressEntity> list2 = this.addressEntities;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressEntities");
        }
        String str = null;
        this.province = (list2 == null || (addressEntity3 = (AddressEntity) list2.get(0)) == null) ? null : addressEntity3.getName();
        WheelView wvAddressCity = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCity);
        Intrinsics.checkNotNullExpressionValue(wvAddressCity, "wvAddressCity");
        wvAddressCity.setOffset(2);
        WheelView wvAddressCity2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCity);
        Intrinsics.checkNotNullExpressionValue(wvAddressCity2, "wvAddressCity");
        wvAddressCity2.setOnWheelViewListener(new WheelView.OnWheelViewListener<CityEntity>() { // from class: com.seven.movie.dialog.view.AddressView$initView$2
            public void onSelected(int i, @Nullable CityEntity cityEntity) {
                List<String> area;
                String str2 = null;
                AddressView.this.setCity(cityEntity != null ? cityEntity.getName() : null);
                ((WheelView) AddressView.this._$_findCachedViewById(C4417R.C4422id.wvAddressCityArea)).setItems(cityEntity != null ? cityEntity.getArea() : null);
                ((WheelView) AddressView.this._$_findCachedViewById(C4417R.C4422id.wvAddressCityArea)).setSeletion(0);
                AddressView addressView = AddressView.this;
                if (!(cityEntity == null || (area = cityEntity.getArea()) == null)) {
                    str2 = area.get(0);
                }
                addressView.setArea(str2);
                TextView tvTitle2 = (TextView) AddressView.this._$_findCachedViewById(C4417R.C4422id.tvTitle);
                Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
                tvTitle2.setText(AddressView.this.getText());
            }

            @Nullable
            public String setText(@Nullable CityEntity cityEntity) {
                String name;
                return (cityEntity == null || (name = cityEntity.getName()) == null) ? "" : name;
            }
        });
        WheelView wheelView2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCity);
        List<? extends AddressEntity> list3 = this.addressEntities;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressEntities");
        }
        wheelView2.setItems((list3 == null || (addressEntity2 = (AddressEntity) list3.get(0)) == null) ? null : addressEntity2.getCity());
        List<? extends AddressEntity> list4 = this.addressEntities;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressEntities");
        }
        CityEntity cityEntity = ((list4 == null || (addressEntity = (AddressEntity) list4.get(0)) == null) ? null : addressEntity.getCity()).get(0);
        if (cityEntity != null) {
            str = cityEntity.getName();
        }
        this.city = str;
        WheelView wvAddressCityArea = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCityArea);
        Intrinsics.checkNotNullExpressionValue(wvAddressCityArea, "wvAddressCityArea");
        wvAddressCityArea.setOffset(2);
        WheelView wvAddressCityArea2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCityArea);
        Intrinsics.checkNotNullExpressionValue(wvAddressCityArea2, "wvAddressCityArea");
        wvAddressCityArea2.setOnWheelViewListener(new WheelView.OnWheelViewListener<String>() { // from class: com.seven.movie.dialog.view.AddressView$initView$3
            @Nullable
            public String setText(@Nullable String str2) {
                return str2 != null ? str2 : "";
            }

            public void onSelected(int i, @Nullable String str2) {
                AddressView.this.setArea(str2);
                TextView tvTitle2 = (TextView) AddressView.this._$_findCachedViewById(C4417R.C4422id.tvTitle);
                Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
                tvTitle2.setText(AddressView.this.getText());
            }
        });
        WheelView wheelView3 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvAddressCityArea);
        List<? extends AddressEntity> list5 = this.addressEntities;
        if (list5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressEntities");
        }
        CityEntity cityEntity2 = ((AddressEntity) list5.get(0)).getCity().get(0);
        Intrinsics.checkNotNullExpressionValue(cityEntity2, "addressEntities[0].city[0]");
        wheelView3.setItems(cityEntity2.getArea());
        List<? extends AddressEntity> list6 = this.addressEntities;
        if (list6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressEntities");
        }
        CityEntity cityEntity3 = ((AddressEntity) list6.get(0)).getCity().get(0);
        Intrinsics.checkNotNullExpressionValue(cityEntity3, "addressEntities[0].city[0]");
        this.area = cityEntity3.getArea().get(0);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvAddressCancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.AddressView$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvAddressOk)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.AddressView$initView$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressListener access$getCallBack$p = AddressView.access$getCallBack$p(AddressView.this);
                if (access$getCallBack$p != null) {
                    access$getCallBack$p.getAddress(AddressView.this.getProvince(), AddressView.this.getCity(), AddressView.this.getArea());
                }
                AddressView.this.dismiss();
            }
        });
    }

    private final void addressInfo() {
        try {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            InputStream open = context.getAssets().open("province.json");
            Intrinsics.checkNotNullExpressionValue(open, "context.assets.open(\"province.json\")");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            Object fromJson = new Gson().fromJson(new String(bArr, Charsets.UTF_8), new TypeToken<ArrayList<AddressEntity>>() { // from class: com.seven.movie.dialog.view.AddressView$addressInfo$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(fromJson, "Gson().fromJson(String(b…AddressEntity>>(){}.type)");
            this.addressEntities = (List) fromJson;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final String getText() {
        return this.province + this.city + this.area;
    }
}
