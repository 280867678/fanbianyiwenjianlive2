package com.lljjcoder.style.citythreelist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lljjcoder.style.citylist.bean.CityInfoBean;
import com.lljjcoder.style.citylist.utils.CityListLoader;
import com.lljjcoder.style.citypickerview.C2495R;
import com.lljjcoder.style.citythreelist.CityAdapter;
import com.lljjcoder.widget.RecycleViewDividerForList;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class CityActivity extends Activity {
    public TextView mCityNameTv;
    public RecyclerView mCityRecyclerView;
    public ImageView mImgBack;
    public CityInfoBean mProInfo = null;
    public String cityName = "";
    public CityBean cityBean = new CityBean();
    public CityBean area = new CityBean();

    private void initView() {
        this.mImgBack = (ImageView) findViewById(C2495R.C2498id.img_left);
        this.mCityNameTv = (TextView) findViewById(C2495R.C2498id.cityname_tv);
        this.mImgBack.setVisibility(0);
        this.mImgBack.setOnClickListener(new View.OnClickListener() { // from class: com.lljjcoder.style.citythreelist.CityActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CityActivity.this.finish();
            }
        });
        this.mCityNameTv = (TextView) findViewById(C2495R.C2498id.cityname_tv);
        RecyclerView recyclerView = (RecyclerView) findViewById(C2495R.C2498id.city_recyclerview);
        this.mCityRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.mCityRecyclerView.addItemDecoration(new RecycleViewDividerForList((Context) this, 0, true));
    }

    private void setData(CityInfoBean cityInfoBean) {
        if (cityInfoBean != null && cityInfoBean.getCityList().size() > 0) {
            TextView textView = this.mCityNameTv;
            textView.setText("" + cityInfoBean.getName());
            final ArrayList<CityInfoBean> cityList = cityInfoBean.getCityList();
            if (cityList != null) {
                CityAdapter cityAdapter = new CityAdapter(this, cityList);
                this.mCityRecyclerView.setAdapter(cityAdapter);
                cityAdapter.setOnItemClickListener(new CityAdapter.OnItemSelectedListener() { // from class: com.lljjcoder.style.citythreelist.CityActivity.1
                    @Override // com.lljjcoder.style.citythreelist.CityAdapter.OnItemSelectedListener
                    public void onItemSelected(View view, int i) {
                        CityActivity.this.cityBean.setId(((CityInfoBean) cityList.get(i)).getId());
                        CityActivity.this.cityBean.setName(((CityInfoBean) cityList.get(i)).getName());
                        Intent intent = new Intent(CityActivity.this, AreaActivity.class);
                        intent.putExtra(CityListLoader.BUNDATA, (Parcelable) cityList.get(i));
                        CityActivity.this.startActivityForResult(intent, 1001);
                    }
                });
            }
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 1001 && intent != null) {
            this.area = (CityBean) intent.getParcelableExtra("area");
            Intent intent2 = new Intent();
            intent2.putExtra("city", this.cityBean);
            intent2.putExtra("area", this.area);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2495R.C2500layout.activity_citylist);
        this.mProInfo = (CityInfoBean) getIntent().getParcelableExtra(CityListLoader.BUNDATA);
        initView();
        setData(this.mProInfo);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
