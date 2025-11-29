package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.support.p025v4.app.ActivityCompat;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.amap.api.p215b.p219d.PoiItem;
import com.amap.api.p215b.p222g.Inputtips;
import com.amap.api.p215b.p222g.InputtipsQuery;
import com.amap.api.p215b.p222g.Tip;
import com.amap.api.p215b.p225j.PoiResult;
import com.amap.api.p215b.p225j.PoiSearch;
import com.p416ut.device.AidConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.PoiBean;
import com.wasai.apk.bean.SearchPoiBean;
import com.wasai.apk.p426a.PositionRecyclerAdapter;
import com.wasai.apk.p426a.SearchPositionRecyclerAdapter;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ToastUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class SelectPositionActivity extends BaseActivity implements PoiSearch.AbstractC2398a {
    private String mCityName;
    @BindView
    RecyclerView mContentRv;
    private PositionRecyclerAdapter mPositionRecyclerAdapter;

    @Override // com.amap.api.p215b.p225j.PoiSearch.AbstractC2398a
    public void onPoiItemSearched(PoiItem cVar, int i) {
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_select_position_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initStart();
        startLocation();
    }

    private void initStart() {
        this.mPositionRecyclerAdapter = new PositionRecyclerAdapter(this);
        this.mContentRv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        this.mContentRv.setAdapter(this.mPositionRecyclerAdapter);
    }

    private void startLocation() {
        if (ActivityCompat.m24400b(getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ActivityCompat.m24400b(getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            showLoadingDialog();
            AMapLocationClient aMapLocationClient = new AMapLocationClient(getApplicationContext());
            AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
            aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
            aMapLocationClientOption.setOnceLocation(true);
            aMapLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.wasai.apk.activity.SelectPositionActivity.1
                @Override // com.amap.api.location.AMapLocationListener
                public void onLocationChanged(AMapLocation aMapLocation) {
                    if (aMapLocation == null) {
                        SelectPositionActivity.this.dismissLoadingDialog();
                    } else if (aMapLocation.getErrorCode() == 0) {
                        double latitude = aMapLocation.getLatitude();
                        double longitude = aMapLocation.getLongitude();
                        String cityCode = aMapLocation.getCityCode();
                        SelectPositionActivity.this.mCityName = aMapLocation.getCity();
                        if (latitude <= 0.0d || longitude <= 0.0d) {
                            String c = SharedPreferenceHelper.m4341c(SelectPositionActivity.this.getApplicationContext());
                            String d = SharedPreferenceHelper.m4336d(SelectPositionActivity.this.getApplicationContext());
                            if (TextUtils.isEmpty(c) || TextUtils.isEmpty(d) || Double.parseDouble(c) <= 0.0d || Double.parseDouble(d) <= 0.0d) {
                                SelectPositionActivity.this.dismissLoadingDialog();
                            } else {
                                SelectPositionActivity.this.startSearch(Double.parseDouble(c), Double.parseDouble(d), cityCode);
                            }
                        } else {
                            SelectPositionActivity.this.startSearch(latitude, longitude, cityCode);
                        }
                    } else {
                        C6047k.m3851a("定位失败 :" + aMapLocation.getErrorCode() + ", errInfo:" + aMapLocation.getErrorInfo());
                        String c2 = SharedPreferenceHelper.m4341c(SelectPositionActivity.this.getApplicationContext());
                        String d2 = SharedPreferenceHelper.m4336d(SelectPositionActivity.this.getApplicationContext());
                        if (TextUtils.isEmpty(c2) || TextUtils.isEmpty(d2) || Double.parseDouble(c2) <= 0.0d || Double.parseDouble(d2) <= 0.0d) {
                            SelectPositionActivity.this.dismissLoadingDialog();
                        } else {
                            SelectPositionActivity.this.startSearch(Double.parseDouble(c2), Double.parseDouble(d2), "");
                        }
                    }
                }
            });
            aMapLocationClient.setLocationOption(aMapLocationClientOption);
            aMapLocationClient.startLocation();
            return;
        }
        ToastUtil.m3822a(getApplicationContext(), (int) R.string.need_position_permission);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSearch(double d, double d2, String str) {
        PoiSearch.C2399b bVar = new PoiSearch.C2399b("", "餐饮服务|购物服务|生活服务|体育休闲服务|医疗保健服务|住宿服务|风景名胜|商务住宅|政府机构及社会团体|科教文化服务|交通设施服务|公司企业|道路附属设施|地名地址信息|公共设施", str);
        bVar.m12934b(20);
        bVar.m12940a(0);
        PoiSearch eVar = new PoiSearch(this, bVar);
        eVar.m12945a(this);
        eVar.m12944a(new PoiSearch.C2400c(new LatLonPoint(d, d2), AidConstants.EVENT_REQUEST_STARTED, true));
        eVar.m12946a();
    }

    @Override // com.amap.api.p215b.p225j.PoiSearch.AbstractC2398a
    public void onPoiSearched(PoiResult dVar, int i) {
        ArrayList<PoiItem> b;
        dismissLoadingDialog();
        if (!(i != 1000 || dVar == null || dVar.m12950a() == null || (b = dVar.m12947b()) == null || b.size() <= 0)) {
            ArrayList arrayList = new ArrayList();
            String str = "";
            for (PoiItem cVar : b) {
                PoiBean poiBean = new PoiBean();
                poiBean.title = cVar.m13028b();
                poiBean.detail = cVar.m13024c();
                poiBean.addCity = cVar.m13036a();
                arrayList.add(poiBean);
                if (TextUtils.isEmpty(str)) {
                    str = cVar.m13036a();
                }
            }
            PoiBean poiBean2 = new PoiBean();
            poiBean2.isSelected = true;
            poiBean2.title = getResources().getString(R.string.not_show);
            PoiBean poiBean3 = new PoiBean();
            poiBean3.title = str;
            arrayList.add(0, poiBean2);
            arrayList.add(1, poiBean3);
            this.mPositionRecyclerAdapter.m4989a(arrayList);
        }
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.cancel_tv) {
            finish();
        } else if (id == R.id.finish_tv) {
            String a = this.mPositionRecyclerAdapter.m4991a();
            if (TextUtils.isEmpty(a)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.position_invalidate);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("choose_position", a);
            setResult(-1, intent);
            finish();
        } else if (id == R.id.search_rl) {
            showSearchDialog();
        }
    }

    private void showSearchDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_search_position_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = point.x;
            attributes.height = point.y;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SelectPositionActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        final RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        final SearchPositionRecyclerAdapter aoVar = new SearchPositionRecyclerAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(aoVar);
        EditText editText = (EditText) view.findViewById(R.id.search_et);
        editText.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.SelectPositionActivity.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (!TextUtils.isEmpty(editable) && editable.length() > 0) {
                    SelectPositionActivity.this.startSearch(editable.toString(), aoVar, recyclerView);
                }
            }
        });
        aoVar.m4977a(new SearchPositionRecyclerAdapter.AbstractC4656b() { // from class: com.wasai.apk.activity.SelectPositionActivity.4
            @Override // com.wasai.apk.p426a.SearchPositionRecyclerAdapter.AbstractC4656b
            /* renamed from: a */
            public void mo4654a(String str) {
                if (!TextUtils.isEmpty(str)) {
                    Intent intent = new Intent();
                    intent.putExtra("choose_position", str);
                    SelectPositionActivity.this.setResult(-1, intent);
                    SelectPositionActivity.this.finish();
                    return;
                }
                ToastUtil.m3822a(SelectPositionActivity.this.getApplicationContext(), (int) R.string.position_invalidate);
            }
        });
        showSpan(editText);
    }

    private void showSpan(final EditText editText) {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.SelectPositionActivity.5
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager;
                if (editText.requestFocus() && (inputMethodManager = (InputMethodManager) SelectPositionActivity.this.getApplicationContext().getSystemService("input_method")) != null) {
                    inputMethodManager.showSoftInput(editText, 1);
                }
            }
        }, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSearch(final String str, final SearchPositionRecyclerAdapter aoVar, final RecyclerView recyclerView) {
        InputtipsQuery bVar = new InputtipsQuery(str, this.mCityName);
        bVar.m12982a(true);
        Inputtips aVar = new Inputtips(this, bVar);
        aVar.m12984a(new Inputtips.AbstractC2392a() { // from class: com.wasai.apk.activity.SelectPositionActivity.6
            @Override // com.amap.api.p215b.p222g.Inputtips.AbstractC2392a
            /* renamed from: a */
            public void mo4653a(List<Tip> list, int i) {
                if (i == 1000 && list != null && list.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Tip cVar : list) {
                        SearchPoiBean searchPoiBean = new SearchPoiBean();
                        searchPoiBean.name = cVar.m12977a();
                        searchPoiBean.address = cVar.m12974b();
                        searchPoiBean.searchText = str;
                        searchPoiBean.addCity = SelectPositionActivity.this.mCityName;
                        arrayList.add(searchPoiBean);
                    }
                    aoVar.m4974a(arrayList);
                    recyclerView.setVisibility(0);
                }
            }
        });
        aVar.m12985a();
    }
}
