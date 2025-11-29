package com.lljjcoder.style.citythreelist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lljjcoder.style.citylist.bean.CityInfoBean;
import com.lljjcoder.style.citylist.utils.CityListLoader;
import com.lljjcoder.style.citypickerview.C2495R;
import com.lljjcoder.style.citythreelist.CityAdapter;
import com.lljjcoder.widget.RecycleViewDividerForList;
import java.util.List;

/* loaded from: classes6.dex */
public class ProvinceActivity extends Activity {
    public static final int RESULT_DATA = 1001;
    public TextView mCityNameTv;
    public RecyclerView mCityRecyclerView;
    public CityBean provinceBean = new CityBean();

    private void initView() {
        TextView textView = (TextView) findViewById(C2495R.C2498id.cityname_tv);
        this.mCityNameTv = textView;
        textView.setText("选择省份");
        RecyclerView recyclerView = (RecyclerView) findViewById(C2495R.C2498id.city_recyclerview);
        this.mCityRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.mCityRecyclerView.addItemDecoration(new RecycleViewDividerForList((Context) this, 0, true));
    }

    private void setData() {
        final List<CityInfoBean> proListData = CityListLoader.getInstance().getProListData();
        if (proListData != null) {
            CityAdapter cityAdapter = new CityAdapter(this, proListData);
            this.mCityRecyclerView.setAdapter(cityAdapter);
            cityAdapter.setOnItemClickListener(new CityAdapter.OnItemSelectedListener() { // from class: com.lljjcoder.style.citythreelist.ProvinceActivity.1
                @Override // com.lljjcoder.style.citythreelist.CityAdapter.OnItemSelectedListener
                public void onItemSelected(View view, int i) {
                    ProvinceActivity.this.provinceBean.setId(((CityInfoBean) proListData.get(i)).getId());
                    ProvinceActivity.this.provinceBean.setName(((CityInfoBean) proListData.get(i)).getName());
                    Intent intent = new Intent(ProvinceActivity.this, CityActivity.class);
                    intent.putExtra(CityListLoader.BUNDATA, (Parcelable) proListData.get(i));
                    ProvinceActivity.this.startActivityForResult(intent, 1001);
                }
            });
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && intent != null) {
            Intent intent2 = new Intent();
            intent2.putExtra("province", this.provinceBean);
            intent2.putExtra("city", (CityBean) intent.getParcelableExtra("city"));
            intent2.putExtra("area", (CityBean) intent.getParcelableExtra("area"));
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2495R.C2500layout.activity_citylist);
        initView();
        setData();
    }
}
