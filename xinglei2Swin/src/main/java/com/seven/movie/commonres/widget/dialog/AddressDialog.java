package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.entity.AddressEntity;
import com.seven.movie.commonres.entity.CityEntity;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class AddressDialog extends Dialog {
    public List<AddressEntity> addressEntities;
    public String area = "东城区";
    public String city;
    CallBack onCallBack;
    public String province;
    public TextView tvTile;
    public WheelView wvArea;
    public WheelView wvCity;
    public WheelView wvProvince;

    public interface CallBack {
        void onSelect(String str, String str2, String str3);
    }

    public void setOnCallBack(CallBack callBack) {
        this.onCallBack = callBack;
    }

    public AddressDialog(@NonNull Context context) {
        super(context, R$style.dialog_wallet);
        context = "北京市";
        this.province = context;
        this.city = context;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_address);
        bundle = getWindow();
        LayoutParams attributes = bundle.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        bundle.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        initView();
    }

    private void initView() {
        this.wvProvince = (WheelView) findViewById(R$id.wv_address_province);
        this.wvCity = (WheelView) findViewById(R$id.wv_address_city);
        this.wvArea = (WheelView) findViewById(R$id.wv_address_city_area);
        this.tvTile = (TextView) findViewById(R$id.tv_title);
        this.tvTile.setText(getText());
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / 3.0f);
        this.wvProvince.setWidth(screenWidth);
        this.wvCity.setWidth(screenWidth);
        this.wvArea.setWidth(screenWidth);
        addressInfo();
        this.wvProvince.setOffset(2);
        this.wvProvince.setOnWheelViewListener(new OnWheelViewListener<AddressEntity>() {
            public void onSelected(int i, AddressEntity addressEntity) {
                AddressDialog.this.province = addressEntity.getName();
                AddressDialog.this.city = ((CityEntity) addressEntity.getCity().get(0)).getName();
                AddressDialog.this.area = (String) ((CityEntity) addressEntity.getCity().get(0)).getArea().get(0);
                AddressDialog.this.wvCity.setItems(addressEntity.getCity());
                AddressDialog.this.wvCity.setSeletion(0);
                AddressDialog.this.wvArea.setItems(((CityEntity) addressEntity.getCity().get(0)).getArea());
                AddressDialog.this.wvArea.setSeletion(0);
                i = AddressDialog.this;
                i.tvTile.setText(i.getText());
            }

            public String setText(AddressEntity addressEntity) {
                return addressEntity != null ? addressEntity.getName() : "";
            }
        });
        List list = this.addressEntities;
        if (list != null) {
            this.wvProvince.setItems(list);
            this.province = ((AddressEntity) this.addressEntities.get(0)).getName();
        }
        this.wvCity.setOffset(2);
        this.wvCity.setOnWheelViewListener(new OnWheelViewListener<CityEntity>() {
            public void onSelected(int i, CityEntity cityEntity) {
                AddressDialog.this.city = cityEntity.getName();
                AddressDialog.this.wvArea.setItems(cityEntity.getArea());
                AddressDialog.this.wvArea.setSeletion(0);
                AddressDialog.this.area = (String) cityEntity.getArea().get(0);
                i = AddressDialog.this;
                i.tvTile.setText(i.getText());
            }

            public String setText(CityEntity cityEntity) {
                return cityEntity != null ? cityEntity.getName() : "";
            }
        });
        this.wvCity.setItems(((AddressEntity) this.addressEntities.get(0)).getCity());
        this.city = ((CityEntity) ((AddressEntity) this.addressEntities.get(0)).getCity().get(0)).getName();
        this.wvArea.setOffset(2);
        this.wvArea.setOnWheelViewListener(new OnWheelViewListener<String>() {
            public String setText(String str) {
                return str;
            }

            public void onSelected(int i, String str) {
                i = AddressDialog.this;
                i.area = str;
                i.tvTile.setText(i.getText());
            }
        });
        this.wvArea.setItems(((CityEntity) ((AddressEntity) this.addressEntities.get(0)).getCity().get(0)).getArea());
        this.area = (String) ((CityEntity) ((AddressEntity) this.addressEntities.get(0)).getCity().get(0)).getArea().get(0);
        findViewById(R$id.tv_address_cancel).setOnClickListener(new -$$Lambda$AddressDialog$cZO-ITcduor-d0d_G_B8fXqPAkg());
        findViewById(R$id.tv_address_ok).setOnClickListener(new -$$Lambda$AddressDialog$ez_ok-oBPGAFD2aeUPUhG52Z870());
    }

    public /* synthetic */ void lambda$initView$0$AddressDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$AddressDialog(View view) {
        view = this.onCallBack;
        if (view != null) {
            view.onSelect(this.province, this.city, this.area);
            dismiss();
        }
    }

    public void addressInfo() {
        try {
            InputStream open = getContext().getAssets().open("province.json");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            this.addressEntities = (List) new Gson().fromJson(new String(bArr, "utf8"), new TypeToken<ArrayList<AddressEntity>>() {
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getText() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.province);
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder.append(str);
        stringBuilder.append(this.city);
        stringBuilder.append(str);
        stringBuilder.append(this.area);
        return stringBuilder.toString();
    }
}
