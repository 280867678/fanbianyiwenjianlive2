package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.entity.AddressEntity;
import com.seven.movie.commonres.entity.CityEntity;
import com.seven.movie.commonres.widget.WheelView;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class AddressDialog extends Dialog {
    public List<AddressEntity> addressEntities;
    CallBack onCallBack;
    public TextView tvTile;
    public WheelView wvArea;
    public WheelView wvCity;
    public WheelView wvProvince;
    public String province = "北京市";
    public String city = "北京市";
    public String area = "东城区";

    /* loaded from: classes10.dex */
    public interface CallBack {
        void onSelect(String str, String str2, String str3);
    }

    public void setOnCallBack(CallBack callBack) {
        this.onCallBack = callBack;
    }

    public AddressDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.dialog_wallet);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_address);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        initView();
    }

    private void initView() {
        this.wvProvince = (WheelView) findViewById(C4053R.C4058id.wv_address_province);
        this.wvCity = (WheelView) findViewById(C4053R.C4058id.wv_address_city);
        this.wvArea = (WheelView) findViewById(C4053R.C4058id.wv_address_city_area);
        this.tvTile = (TextView) findViewById(C4053R.C4058id.tv_title);
        this.tvTile.setText(getText());
        int screenWidth = (int) (DeviceUtils.getScreenWidth(getContext()) / 3.0f);
        this.wvProvince.setWidth(screenWidth);
        this.wvCity.setWidth(screenWidth);
        this.wvArea.setWidth(screenWidth);
        addressInfo();
        this.wvProvince.setOffset(2);
        this.wvProvince.setOnWheelViewListener(new WheelView.OnWheelViewListener<AddressEntity>() { // from class: com.seven.movie.commonres.widget.dialog.AddressDialog.1
            public void onSelected(int i, AddressEntity addressEntity) {
                AddressDialog.this.province = addressEntity.getName();
                AddressDialog.this.city = addressEntity.getCity().get(0).getName();
                AddressDialog.this.area = addressEntity.getCity().get(0).getArea().get(0);
                AddressDialog.this.wvCity.setItems(addressEntity.getCity());
                AddressDialog.this.wvCity.setSeletion(0);
                AddressDialog.this.wvArea.setItems(addressEntity.getCity().get(0).getArea());
                AddressDialog.this.wvArea.setSeletion(0);
                AddressDialog addressDialog = AddressDialog.this;
                addressDialog.tvTile.setText(addressDialog.getText());
            }

            public String setText(AddressEntity addressEntity) {
                return addressEntity != null ? addressEntity.getName() : "";
            }
        });
        List<AddressEntity> list = this.addressEntities;
        if (list != null) {
            this.wvProvince.setItems(list);
            this.province = this.addressEntities.get(0).getName();
        }
        this.wvCity.setOffset(2);
        this.wvCity.setOnWheelViewListener(new WheelView.OnWheelViewListener<CityEntity>() { // from class: com.seven.movie.commonres.widget.dialog.AddressDialog.2
            public void onSelected(int i, CityEntity cityEntity) {
                AddressDialog.this.city = cityEntity.getName();
                AddressDialog.this.wvArea.setItems(cityEntity.getArea());
                AddressDialog.this.wvArea.setSeletion(0);
                AddressDialog.this.area = cityEntity.getArea().get(0);
                AddressDialog addressDialog = AddressDialog.this;
                addressDialog.tvTile.setText(addressDialog.getText());
            }

            public String setText(CityEntity cityEntity) {
                return cityEntity != null ? cityEntity.getName() : "";
            }
        });
        this.wvCity.setItems(this.addressEntities.get(0).getCity());
        this.city = this.addressEntities.get(0).getCity().get(0).getName();
        this.wvArea.setOffset(2);
        this.wvArea.setOnWheelViewListener(new WheelView.OnWheelViewListener<String>() { // from class: com.seven.movie.commonres.widget.dialog.AddressDialog.3
            public String setText(String str) {
                return str;
            }

            public void onSelected(int i, String str) {
                AddressDialog addressDialog = AddressDialog.this;
                addressDialog.area = str;
                addressDialog.tvTile.setText(addressDialog.getText());
            }
        });
        this.wvArea.setItems(this.addressEntities.get(0).getCity().get(0).getArea());
        this.area = this.addressEntities.get(0).getCity().get(0).getArea().get(0);
        findViewById(C4053R.C4058id.tv_address_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$AddressDialog$cZO-ITcduor-d0d_G_B8fXqPAkg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressDialog.this.lambda$initView$0$AddressDialog(view);
            }
        });
        findViewById(C4053R.C4058id.tv_address_ok).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$AddressDialog$ez_ok-oBPGAFD2aeUPUhG52Z870
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressDialog.this.lambda$initView$1$AddressDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$AddressDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$AddressDialog(View view) {
        CallBack callBack = this.onCallBack;
        if (callBack != null) {
            callBack.onSelect(this.province, this.city, this.area);
            dismiss();
        }
    }

    public void addressInfo() {
        try {
            InputStream open = getContext().getAssets().open("province.json");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            this.addressEntities = (List) new Gson().fromJson(new String(bArr, "utf8"), new TypeToken<ArrayList<AddressEntity>>() { // from class: com.seven.movie.commonres.widget.dialog.AddressDialog.4
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getText() {
        return this.province + ConstantUtils.PLACEHOLDER_STR_ONE + this.city + ConstantUtils.PLACEHOLDER_STR_ONE + this.area;
    }
}
