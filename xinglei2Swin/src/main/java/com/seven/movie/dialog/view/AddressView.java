package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.entity.AddressEntity;
import com.seven.movie.commonres.entity.CityEntity;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonservice.dialog.service.AddressListener;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0006\u0010\u001a\u001a\u00020\tJ\b\u0010\u001b\u001a\u00020\u0017H\u0014J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X.¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/dialog/view/AddressView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "addressEntities", "", "Lcom/seven/movie/commonres/entity/AddressEntity;", "area", "", "getArea", "()Ljava/lang/String;", "setArea", "(Ljava/lang/String;)V", "callBack", "Lcom/seven/movie/commonservice/dialog/service/AddressListener;", "city", "getCity", "setCity", "province", "getProvince", "setProvince", "addressInfo", "", "getImplLayoutId", "", "getText", "init", "initView", "setOnCallBack", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AddressView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private List<? extends AddressEntity> addressEntities;
    @Nullable
    private String area = "东城区";
    private AddressListener callBack;
    @Nullable
    private String city;
    @Nullable
    private String province;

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public AddressView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        context = "北京市";
        this.province = context;
        this.city = context;
    }

    public static final /* synthetic */ AddressListener access$getCallBack$p(AddressView addressView) {
        addressView = addressView.callBack;
        if (addressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callBack");
        }
        return addressView;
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

    protected int getImplLayoutId() {
        return R.layout.m_address;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void setOnCallBack(@NotNull AddressListener addressListener) {
        Intrinsics.checkNotNullParameter(addressListener, "callBack");
        this.callBack = addressListener;
    }

    private final void initView() {
        AddressEntity addressEntity;
        String name;
        String str;
        List list;
        AddressEntity addressEntity2;
        CityEntity cityEntity;
        Object obj;
        String str2;
        Object obj2;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
        textView.setText(getText());
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / ((float) 3));
        ((WheelView) _$_findCachedViewById(R.id.wvAddressProvince)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(R.id.wvAddressCity)).width = screenWidth;
        ((WheelView) _$_findCachedViewById(R.id.wvAddressCityArea)).width = screenWidth;
        addressInfo();
        WheelView wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressProvince);
        String str3 = "wvAddressProvince";
        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressProvince);
        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
        wheelView.setOnWheelViewListener(new AddressView$initView$1(this));
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressProvince);
        List list2 = this.addressEntities;
        String str4 = "addressEntities";
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
        }
        wheelView.setItems(list2);
        List list3 = this.addressEntities;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
        }
        str3 = null;
        if (list3 != null) {
            addressEntity = (AddressEntity) list3.get(0);
            if (addressEntity != null) {
                name = addressEntity.getName();
                this.province = name;
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCity);
                str = "wvAddressCity";
                Intrinsics.checkNotNullExpressionValue(wheelView, str);
                wheelView.setOffset(2);
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCity);
                Intrinsics.checkNotNullExpressionValue(wheelView, str);
                wheelView.setOnWheelViewListener(new AddressView$initView$2(this));
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCity);
                list = this.addressEntities;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                if (list != null) {
                    addressEntity2 = (AddressEntity) list.get(0);
                    if (addressEntity2 != null) {
                        list = addressEntity2.getCity();
                        wheelView.setItems(list);
                        list3 = this.addressEntities;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        if (list3 != null) {
                            addressEntity = (AddressEntity) list3.get(0);
                            if (addressEntity != null) {
                                list3 = addressEntity.getCity();
                                cityEntity = (CityEntity) list3.get(0);
                                if (cityEntity != null) {
                                    str3 = cityEntity.getName();
                                }
                                this.city = str3;
                                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                                str3 = "wvAddressCityArea";
                                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                                wheelView.setOffset(2);
                                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                                wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                                list2 = this.addressEntities;
                                if (list2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                                }
                                obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                                str2 = "addressEntities[0].city[0]";
                                Intrinsics.checkNotNullExpressionValue(obj, str2);
                                wheelView.setItems(((CityEntity) obj).getArea());
                                list3 = this.addressEntities;
                                if (list3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                                }
                                obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                                Intrinsics.checkNotNullExpressionValue(obj2, str2);
                                this.area = (String) ((CityEntity) obj2).getArea().get(0);
                                ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                                ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
                            }
                        }
                        list3 = null;
                        cityEntity = (CityEntity) list3.get(0);
                        if (cityEntity != null) {
                            str3 = cityEntity.getName();
                        }
                        this.city = str3;
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        str3 = "wvAddressCityArea";
                        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                        wheelView.setOffset(2);
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                        wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        list2 = this.addressEntities;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                        str2 = "addressEntities[0].city[0]";
                        Intrinsics.checkNotNullExpressionValue(obj, str2);
                        wheelView.setItems(((CityEntity) obj).getArea());
                        list3 = this.addressEntities;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, str2);
                        this.area = (String) ((CityEntity) obj2).getArea().get(0);
                        ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                        ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
                    }
                }
                list = null;
                wheelView.setItems(list);
                list3 = this.addressEntities;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                if (list3 != null) {
                    addressEntity = (AddressEntity) list3.get(0);
                    if (addressEntity != null) {
                        list3 = addressEntity.getCity();
                        cityEntity = (CityEntity) list3.get(0);
                        if (cityEntity != null) {
                            str3 = cityEntity.getName();
                        }
                        this.city = str3;
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        str3 = "wvAddressCityArea";
                        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                        wheelView.setOffset(2);
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                        wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        list2 = this.addressEntities;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                        str2 = "addressEntities[0].city[0]";
                        Intrinsics.checkNotNullExpressionValue(obj, str2);
                        wheelView.setItems(((CityEntity) obj).getArea());
                        list3 = this.addressEntities;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, str2);
                        this.area = (String) ((CityEntity) obj2).getArea().get(0);
                        ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                        ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
                    }
                }
                list3 = null;
                cityEntity = (CityEntity) list3.get(0);
                if (cityEntity != null) {
                    str3 = cityEntity.getName();
                }
                this.city = str3;
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                str3 = "wvAddressCityArea";
                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                wheelView.setOffset(2);
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                list2 = this.addressEntities;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                str2 = "addressEntities[0].city[0]";
                Intrinsics.checkNotNullExpressionValue(obj, str2);
                wheelView.setItems(((CityEntity) obj).getArea());
                list3 = this.addressEntities;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                Intrinsics.checkNotNullExpressionValue(obj2, str2);
                this.area = (String) ((CityEntity) obj2).getArea().get(0);
                ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
            }
        }
        name = null;
        this.province = name;
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCity);
        str = "wvAddressCity";
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCity);
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOnWheelViewListener(new AddressView$initView$2(this));
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCity);
        list = this.addressEntities;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
        }
        if (list != null) {
            addressEntity2 = (AddressEntity) list.get(0);
            if (addressEntity2 != null) {
                list = addressEntity2.getCity();
                wheelView.setItems(list);
                list3 = this.addressEntities;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                if (list3 != null) {
                    addressEntity = (AddressEntity) list3.get(0);
                    if (addressEntity != null) {
                        list3 = addressEntity.getCity();
                        cityEntity = (CityEntity) list3.get(0);
                        if (cityEntity != null) {
                            str3 = cityEntity.getName();
                        }
                        this.city = str3;
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        str3 = "wvAddressCityArea";
                        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                        wheelView.setOffset(2);
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                        wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                        list2 = this.addressEntities;
                        if (list2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                        str2 = "addressEntities[0].city[0]";
                        Intrinsics.checkNotNullExpressionValue(obj, str2);
                        wheelView.setItems(((CityEntity) obj).getArea());
                        list3 = this.addressEntities;
                        if (list3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str4);
                        }
                        obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, str2);
                        this.area = (String) ((CityEntity) obj2).getArea().get(0);
                        ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                        ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
                    }
                }
                list3 = null;
                cityEntity = (CityEntity) list3.get(0);
                if (cityEntity != null) {
                    str3 = cityEntity.getName();
                }
                this.city = str3;
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                str3 = "wvAddressCityArea";
                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                wheelView.setOffset(2);
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                list2 = this.addressEntities;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                str2 = "addressEntities[0].city[0]";
                Intrinsics.checkNotNullExpressionValue(obj, str2);
                wheelView.setItems(((CityEntity) obj).getArea());
                list3 = this.addressEntities;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                Intrinsics.checkNotNullExpressionValue(obj2, str2);
                this.area = (String) ((CityEntity) obj2).getArea().get(0);
                ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
            }
        }
        list = null;
        wheelView.setItems(list);
        list3 = this.addressEntities;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
        }
        if (list3 != null) {
            addressEntity = (AddressEntity) list3.get(0);
            if (addressEntity != null) {
                list3 = addressEntity.getCity();
                cityEntity = (CityEntity) list3.get(0);
                if (cityEntity != null) {
                    str3 = cityEntity.getName();
                }
                this.city = str3;
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                str3 = "wvAddressCityArea";
                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                wheelView.setOffset(2);
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                Intrinsics.checkNotNullExpressionValue(wheelView, str3);
                wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
                list2 = this.addressEntities;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                obj = ((AddressEntity) list2.get(0)).getCity().get(0);
                str2 = "addressEntities[0].city[0]";
                Intrinsics.checkNotNullExpressionValue(obj, str2);
                wheelView.setItems(((CityEntity) obj).getArea());
                list3 = this.addressEntities;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str4);
                }
                obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
                Intrinsics.checkNotNullExpressionValue(obj2, str2);
                this.area = (String) ((CityEntity) obj2).getArea().get(0);
                ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
                ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
            }
        }
        list3 = null;
        cityEntity = (CityEntity) list3.get(0);
        if (cityEntity != null) {
            str3 = cityEntity.getName();
        }
        this.city = str3;
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
        str3 = "wvAddressCityArea";
        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
        wheelView.setOffset(2);
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
        Intrinsics.checkNotNullExpressionValue(wheelView, str3);
        wheelView.setOnWheelViewListener(new AddressView$initView$3(this));
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvAddressCityArea);
        list2 = this.addressEntities;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
        }
        obj = ((AddressEntity) list2.get(0)).getCity().get(0);
        str2 = "addressEntities[0].city[0]";
        Intrinsics.checkNotNullExpressionValue(obj, str2);
        wheelView.setItems(((CityEntity) obj).getArea());
        list3 = this.addressEntities;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str4);
        }
        obj2 = ((AddressEntity) list3.get(0)).getCity().get(0);
        Intrinsics.checkNotNullExpressionValue(obj2, str2);
        this.area = (String) ((CityEntity) obj2).getArea().get(0);
        ((TextView) _$_findCachedViewById(R.id.tvAddressCancel)).setOnClickListener(new AddressView$initView$4(this));
        ((TextView) _$_findCachedViewById(R.id.tvAddressOk)).setOnClickListener(new AddressView$initView$5(this));
    }

    private final void addressInfo() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.getContext();	 Catch:{ Exception -> 0x0046 }
        r1 = "context";	 Catch:{ Exception -> 0x0046 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);	 Catch:{ Exception -> 0x0046 }
        r0 = r0.getAssets();	 Catch:{ Exception -> 0x0046 }
        r1 = "province.json";	 Catch:{ Exception -> 0x0046 }
        r0 = r0.open(r1);	 Catch:{ Exception -> 0x0046 }
        r1 = "context.assets.open(\"province.json\")";	 Catch:{ Exception -> 0x0046 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);	 Catch:{ Exception -> 0x0046 }
        r1 = r0.available();	 Catch:{ Exception -> 0x0046 }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x0046 }
        r0.read(r1);	 Catch:{ Exception -> 0x0046 }
        r0.close();	 Catch:{ Exception -> 0x0046 }
        r0 = new com.google.gson.Gson;	 Catch:{ Exception -> 0x0046 }
        r0.<init>();	 Catch:{ Exception -> 0x0046 }
        r2 = new java.lang.String;	 Catch:{ Exception -> 0x0046 }
        r3 = kotlin.text.Charsets.UTF_8;	 Catch:{ Exception -> 0x0046 }
        r2.<init>(r1, r3);	 Catch:{ Exception -> 0x0046 }
        r1 = new com.seven.movie.dialog.view.AddressView$addressInfo$1;	 Catch:{ Exception -> 0x0046 }
        r1.<init>();	 Catch:{ Exception -> 0x0046 }
        r1 = r1.getType();	 Catch:{ Exception -> 0x0046 }
        r0 = r0.fromJson(r2, r1);	 Catch:{ Exception -> 0x0046 }
        r1 = "Gson().fromJson(String(b…AddressEntity>>(){}.type)";	 Catch:{ Exception -> 0x0046 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);	 Catch:{ Exception -> 0x0046 }
        r0 = (java.util.List) r0;	 Catch:{ Exception -> 0x0046 }
        r4.addressEntities = r0;	 Catch:{ Exception -> 0x0046 }
    L_0x0046:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.dialog.view.AddressView.addressInfo():void");
    }

    @NotNull
    public final String getText() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.province);
        stringBuilder.append(this.city);
        stringBuilder.append(this.area);
        return stringBuilder.toString();
    }
}
