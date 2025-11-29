package com.wasai.apk.fragment.near;

import android.os.Bundle;
import android.support.p025v4.app.ActivityCompat;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.NearBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.DistanceRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class DistanceFragment extends BaseFragment {
    private DistanceRecyclerAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private List<NearBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_distance_layout;
    }

    static /* synthetic */ int access$108(DistanceFragment distanceFragment) {
        int i = distanceFragment.mCurrentPage;
        distanceFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.video_rv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.near.DistanceFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                DistanceFragment.this.getVideoList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.near.DistanceFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                DistanceFragment distanceFragment = DistanceFragment.this;
                distanceFragment.getVideoList(iVar, false, distanceFragment.mCurrentPage + 1);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new DistanceRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        String c = SharedPreferenceHelper.m4341c(getContext());
        String d = SharedPreferenceHelper.m4336d(getContext());
        if (TextUtils.isEmpty(c) || TextUtils.isEmpty(d)) {
            startLocation();
        } else {
            getVideoList(this.mRefreshLayout, true, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVideoList(final RefreshLayout iVar, final boolean z, int i) {
        String c = SharedPreferenceHelper.m4341c(getContext());
        String d = SharedPreferenceHelper.m4336d(getContext());
        if (!TextUtils.isEmpty(c) && !TextUtils.isEmpty(c)) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", this.mContext.getUserId());
            hashMap.put("page", String.valueOf(i));
            hashMap.put("lat", c);
            hashMap.put("lng", d);
            OkHttpUtils.m387e().m380a(ChatApi.f21876bs).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<NearBean>>>() { // from class: com.wasai.apk.fragment.near.DistanceFragment.3
                /* renamed from: a */
                public void onResponse(BaseResponse<PageBean<NearBean>> baseResponse, int i2) {
                    List<NearBean> list;
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(DistanceFragment.this.getContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<NearBean> pageBean = baseResponse.m_object;
                        if (pageBean != null && (list = pageBean.data) != null) {
                            int size = list.size();
                            if (z) {
                                DistanceFragment.this.mCurrentPage = 1;
                                DistanceFragment.this.mFocusBeans.clear();
                                DistanceFragment.this.mFocusBeans.addAll(list);
                                DistanceFragment.this.mAdapter.m4849a(DistanceFragment.this.mFocusBeans);
                                if (DistanceFragment.this.mFocusBeans.size() > 0) {
                                    DistanceFragment.this.mRefreshLayout.m6557b(true);
                                }
                                iVar.mo6523o();
                                if (size >= 10) {
                                    iVar.mo6527i(true);
                                }
                            } else {
                                DistanceFragment.access$108(DistanceFragment.this);
                                DistanceFragment.this.mFocusBeans.addAll(list);
                                DistanceFragment.this.mAdapter.m4849a(DistanceFragment.this.mFocusBeans);
                                if (size >= 10) {
                                    iVar.mo6524n();
                                }
                            }
                            if (size < 10) {
                                iVar.mo6525m();
                            }
                        }
                    }
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i2) {
                    super.onError(eVar, exc, i2);
                    ToastUtil.m3822a(DistanceFragment.this.getContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                }
            });
        }
    }

    private void startLocation() {
        if (ActivityCompat.m24400b(this.mContext.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ActivityCompat.m24400b(this.mContext.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            AMapLocationClient aMapLocationClient = new AMapLocationClient(this.mContext.getApplicationContext());
            AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
            aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
            aMapLocationClientOption.setOnceLocation(true);
            aMapLocationClient.setLocationListener(new AMapLocationListener() { // from class: com.wasai.apk.fragment.near.DistanceFragment.4
                @Override // com.amap.api.location.AMapLocationListener
                public void onLocationChanged(AMapLocation aMapLocation) {
                    if (aMapLocation == null) {
                        return;
                    }
                    if (aMapLocation.getErrorCode() == 0) {
                        double latitude = aMapLocation.getLatitude();
                        double longitude = aMapLocation.getLongitude();
                        if (latitude > 0.0d && longitude > 0.0d) {
                            SharedPreferenceHelper.m4349a(DistanceFragment.this.mContext.getApplicationContext(), String.valueOf(latitude), String.valueOf(longitude));
                            DistanceFragment distanceFragment = DistanceFragment.this;
                            distanceFragment.getVideoList(distanceFragment.mRefreshLayout, true, 1);
                            return;
                        }
                        return;
                    }
                    C6047k.m3851a("Distance: 定位失败 :" + aMapLocation.getErrorCode() + ", errInfo:" + aMapLocation.getErrorInfo());
                }
            });
            aMapLocationClient.setLocationOption(aMapLocationClientOption);
            aMapLocationClient.startLocation();
            return;
        }
        C6047k.m3851a("distance没有权限:");
    }
}
