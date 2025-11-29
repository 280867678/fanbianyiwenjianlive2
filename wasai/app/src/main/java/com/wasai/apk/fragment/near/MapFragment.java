package com.wasai.apk.fragment.near;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.support.p025v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.p237e.p238a.SimpleTarget;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.InfoBean;
import com.wasai.apk.bean.MapBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnMapSuccessListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.AudioVideoRequester;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class MapFragment extends BaseFragment implements AMapLocationListener, AMap.OnCameraChangeListener {
    private AMap mAMap;
    private AMapLocationClient mLocationClient;
    private MapView mMapView = null;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_map_layout;
    }

    @Override // com.amap.api.maps.AMap.OnCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition) {
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mMapView = (MapView) view.findViewById(R.id.map);
        this.mMapView.onCreate(bundle);
        initMap();
    }

    private void initMap() {
        if (this.mAMap == null) {
            this.mAMap = this.mMapView.getMap();
        }
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.myLocationType(0);
        myLocationStyle.radiusFillColor(this.mContext.getResources().getColor(R.color.transparent));
        myLocationStyle.strokeColor(this.mContext.getResources().getColor(R.color.transparent));
        this.mAMap.setMyLocationStyle(myLocationStyle);
        this.mAMap.setMyLocationEnabled(true);
        this.mAMap.getUiSettings().setMyLocationButtonEnabled(true);
        this.mAMap.getUiSettings().setZoomControlsEnabled(false);
        this.mAMap.setOnCameraChangeListener(this);
        this.mLocationClient = new AMapLocationClient(this.mContext.getApplicationContext());
        this.mLocationClient.setLocationListener(this);
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setOnceLocation(true);
        this.mLocationClient.setLocationOption(aMapLocationClientOption);
        this.mLocationClient.startLocation();
    }

    private void getNearbyList(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("lat", str);
        hashMap.put("lng", str2);
        OkHttpUtils.m387e().m380a(ChatApi.f21877bt).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<MapBean>>() { // from class: com.wasai.apk.fragment.near.MapFragment.1
            /* renamed from: a */
            public void onResponse(BaseListResponse<MapBean> baseListResponse, int i) {
                List<MapBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null) {
                    C6047k.m3851a("返回的number: " + list.size());
                    if (list.size() > 100) {
                        list = list.subList(0, 100);
                    }
                    MapFragment.this.dealMap(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealMap(final List<MapBean> list) {
        AMap aMap = this.mAMap;
        if (aMap != null) {
            aMap.clear();
            MyLocationStyle myLocationStyle = new MyLocationStyle();
            myLocationStyle.myLocationType(0);
            myLocationStyle.radiusFillColor(this.mContext.getResources().getColor(R.color.transparent));
            myLocationStyle.strokeColor(this.mContext.getResources().getColor(R.color.transparent));
            this.mAMap.setMyLocationStyle(myLocationStyle);
            this.mAMap.setMyLocationEnabled(true);
            if (list.size() > 0) {
                for (MapBean mapBean : list) {
                    if (mapBean.t_lat > 0.0d && mapBean.t_lng > 0.0d) {
                        final MarkerOptions markerOptions = new MarkerOptions();
                        markerOptions.position(new LatLng(mapBean.t_lat, mapBean.t_lng));
                        markerOptions.draggable(false);
                        markerOptions.title(String.valueOf(mapBean.t_user_id));
                        dealMarker(mapBean, false, new OnMapSuccessListener() { // from class: com.wasai.apk.fragment.near.MapFragment.6
                            @Override // com.wasai.apk.p431f.OnMapSuccessListener
                            /* renamed from: a */
                            public void mo4062a(View view) {
                                markerOptions.icon(BitmapDescriptorFactory.fromView(view));
                                MapFragment.this.mAMap.addMarker(markerOptions);
                            }

                            @Override // com.wasai.apk.p431f.OnMapSuccessListener
                            /* renamed from: b */
                            public void mo4061b(View view) {
                                markerOptions.icon(BitmapDescriptorFactory.fromView(view));
                                MapFragment.this.mAMap.addMarker(markerOptions);
                            }
                        });
                    }
                }
            }
            this.mAMap.setOnMarkerClickListener(new AMap.OnMarkerClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.7
                @Override // com.amap.api.maps.AMap.OnMarkerClickListener
                public boolean onMarkerClick(final Marker marker) {
                    if (marker != null) {
                        String title = marker.getTitle();
                        if (!TextUtils.isEmpty(title)) {
                            C6047k.m3851a("点击marker: " + title);
                            marker.setClickable(false);
                            MapBean mapBean2 = null;
                            for (MapBean mapBean3 : list) {
                                if (title.equals(String.valueOf(mapBean3.t_user_id))) {
                                    mapBean2 = mapBean3;
                                }
                            }
                            if (mapBean2 != null) {
                                MapFragment.this.dealMarker(mapBean2, true, new OnMapSuccessListener() { // from class: com.wasai.apk.fragment.near.MapFragment.7.1
                                    @Override // com.wasai.apk.p431f.OnMapSuccessListener
                                    /* renamed from: a */
                                    public void mo4062a(View view) {
                                        marker.setIcon(BitmapDescriptorFactory.fromView(view));
                                    }

                                    @Override // com.wasai.apk.p431f.OnMapSuccessListener
                                    /* renamed from: b */
                                    public void mo4061b(View view) {
                                        marker.setIcon(BitmapDescriptorFactory.fromView(view));
                                    }
                                });
                            }
                            MapFragment.this.showInfoDialog(title, marker, mapBean2);
                        }
                    }
                    return true;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealMarker(MapBean mapBean, boolean z, final OnMapSuccessListener dVar) {
        final View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_map_marker_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.content_iv);
        final ImageView imageView2 = (ImageView) inflate.findViewById(R.id.head_iv);
        if (mapBean.t_onLine == 0) {
            if (z) {
                imageView.setBackgroundResource(R.drawable.map_head_online_select);
            } else {
                imageView.setBackgroundResource(R.drawable.map_head_online_unselect);
            }
        } else if (mapBean.t_onLine == 1) {
            if (z) {
                imageView.setBackgroundResource(R.drawable.map_head_offline_select);
            } else {
                imageView.setBackgroundResource(R.drawable.map_head_offline_unselect);
            }
        }
        if (!TextUtils.isEmpty(mapBean.t_handImg)) {
            Glide.m11477a((FragmentActivity) this.mContext).m11127f().m11154a(mapBean.t_handImg).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.mContext)).m11385c(DevicesUtil.m3873a(this.mContext, 36.0f), DevicesUtil.m3873a(this.mContext, 36.0f)).m11166a((RequestBuilder) new SimpleTarget<Bitmap>() { // from class: com.wasai.apk.fragment.near.MapFragment.8
                @Override // com.bumptech.glide.p237e.p238a.Target
                /* renamed from: a */
                public /* bridge */ /* synthetic */ void mo3930a(Object obj, AbstractC2705d dVar2) {
                    m4063a((Bitmap) obj, (AbstractC2705d<? super Bitmap>) dVar2);
                }

                /* renamed from: a */
                public void m4063a(Bitmap bitmap, AbstractC2705d<? super Bitmap> dVar2) {
                    if (bitmap != null && dVar != null) {
                        imageView2.setImageBitmap(bitmap);
                        dVar.mo4062a(inflate);
                    }
                }
            });
        } else if (dVar != null) {
            imageView2.setImageResource(R.drawable.default_head_img);
            dVar.mo4061b(inflate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInfoDialog(String str, final Marker marker, final MapBean mapBean) {
        if (this.mContext != null) {
            Dialog dialog = new Dialog(this.mContext, R.style.DialogStyle);
            View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_map_info_layout, (ViewGroup) null);
            setInfoDialogView(inflate, str, dialog, marker);
            dialog.setContentView(inflate);
            Point point = new Point();
            this.mContext.getWindowManager().getDefaultDisplay().getSize(point);
            Window window = dialog.getWindow();
            if (window != null) {
                window.getAttributes().width = point.x;
                window.setGravity(80);
                window.setWindowAnimations(R.style.BottomPopupAnimation);
            }
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.fragment.near.MapFragment.9
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    Marker marker2 = marker;
                    if (marker2 != null) {
                        marker2.setClickable(true);
                        MapFragment.this.dealMarker(mapBean, false, new OnMapSuccessListener() { // from class: com.wasai.apk.fragment.near.MapFragment.9.1
                            @Override // com.wasai.apk.p431f.OnMapSuccessListener
                            /* renamed from: a */
                            public void mo4062a(View view) {
                                marker.setIcon(BitmapDescriptorFactory.fromView(view));
                            }

                            @Override // com.wasai.apk.p431f.OnMapSuccessListener
                            /* renamed from: b */
                            public void mo4061b(View view) {
                                marker.setIcon(BitmapDescriptorFactory.fromView(view));
                            }
                        });
                    }
                }
            });
        }
    }

    private void setInfoDialogView(View view, String str, Dialog dialog, Marker marker) {
        getUserData(str, String.valueOf(SharedPreferenceHelper.m4341c(getContext())), String.valueOf(SharedPreferenceHelper.m4336d(getContext())), view, dialog, marker);
    }

    private void getUserData(String str, String str2, String str3, final View view, final Dialog dialog, final Marker marker) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("coverSeeUserId", str);
        hashMap.put("lat", str2);
        hashMap.put("lng", str3);
        OkHttpUtils.m387e().m380a(ChatApi.f21878bu).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<InfoBean>>() { // from class: com.wasai.apk.fragment.near.MapFragment.10
            /* renamed from: a */
            public void onResponse(BaseResponse<InfoBean> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    marker.setClickable(true);
                    ToastUtil.m3822a(MapFragment.this.mContext, (int) R.string.system_error);
                    return;
                }
                InfoBean infoBean = baseResponse.m_object;
                if (infoBean != null) {
                    MapFragment.this.setInfo(view, infoBean, dialog);
                    return;
                }
                marker.setClickable(true);
                ToastUtil.m3822a(MapFragment.this.mContext, (int) R.string.system_error);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                marker.setClickable(true);
                ToastUtil.m3822a(MapFragment.this.mContext, (int) R.string.system_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInfo(View view, final InfoBean infoBean, final Dialog dialog) {
        View view2;
        FrameLayout frameLayout;
        TextView textView;
        TextView textView2;
        String str;
        ImageView imageView = (ImageView) view.findViewById(R.id.head_iv);
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R.id.state_fl);
        TextView textView3 = (TextView) view.findViewById(R.id.state_tv);
        TextView textView4 = (TextView) view.findViewById(R.id.distance_tv);
        TextView textView5 = (TextView) view.findViewById(R.id.nick_tv);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.verify_iv);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.sex_iv);
        TextView textView6 = (TextView) view.findViewById(R.id.age_tv);
        TextView textView7 = (TextView) view.findViewById(R.id.job_tv);
        TextView textView8 = (TextView) view.findViewById(R.id.id_tv);
        TextView textView9 = (TextView) view.findViewById(R.id.sign_tv);
        final TextView textView10 = (TextView) view.findViewById(R.id.focus_tv);
        final View findViewById = view.findViewById(R.id.focus_v);
        TextView textView11 = (TextView) view.findViewById(R.id.home_tv);
        TextView textView12 = (TextView) view.findViewById(R.id.message_tv);
        TextView textView13 = (TextView) view.findViewById(R.id.video_tv);
        View findViewById2 = view.findViewById(R.id.cover_v);
        View findViewById3 = view.findViewById(R.id.bottom_v);
        String str2 = infoBean.t_handImg;
        if (!TextUtils.isEmpty(str2)) {
            view2 = findViewById3;
            textView = textView3;
            frameLayout = frameLayout2;
            ImageLoadHelper.m4391b(this.mContext, str2, imageView, DevicesUtil.m3873a(this.mContext, 45.0f), DevicesUtil.m3873a(this.mContext, 45.0f));
        } else {
            view2 = findViewById3;
            frameLayout = frameLayout2;
            textView = textView3;
            imageView.setImageResource(R.drawable.default_head_img);
        }
        final String str3 = infoBean.t_nickName;
        textView5.setText(str3);
        final int i = infoBean.t_role;
        if (i == 1) {
            imageView2.setVisibility(0);
        }
        if (infoBean.t_sex == 0) {
            imageView3.setImageResource(R.drawable.female_white);
        } else {
            imageView3.setImageResource(R.drawable.male_white);
        }
        textView6.setText(String.valueOf(infoBean.t_age));
        textView7.setText(infoBean.t_vocation);
        if (infoBean.t_idcard > 0) {
            textView8.setText(this.mContext.getResources().getString(R.string.id_card) + infoBean.t_idcard);
        }
        if (!TextUtils.isEmpty(infoBean.t_autograph)) {
            textView9.setText(infoBean.t_autograph);
        } else {
            textView9.setText(this.mContext.getResources().getString(R.string.lazy));
        }
        if (infoBean.isFollow == 1) {
            textView10.setVisibility(8);
            findViewById.setVisibility(8);
        } else {
            textView10.setVisibility(0);
            findViewById.setVisibility(0);
        }
        int i2 = infoBean.t_onLine;
        if (i2 == 0) {
            frameLayout.setBackgroundResource(R.drawable.info_state_online);
            textView.setText(this.mContext.getResources().getString(R.string.free));
            frameLayout.setVisibility(0);
        } else if (i2 == 1) {
            frameLayout.setBackgroundResource(R.drawable.info_state_offline);
            textView.setText(this.mContext.getResources().getString(R.string.offline));
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
        }
        double doubleValue = new BigDecimal(infoBean.distance).setScale(3, 4).doubleValue();
        if (doubleValue <= 0.01d) {
            str = this.mContext.getResources().getString(R.string.distance) + 0.01d + this.mContext.getResources().getString(R.string.distance_one);
            textView2 = textView4;
        } else {
            str = this.mContext.getResources().getString(R.string.distance) + doubleValue + this.mContext.getResources().getString(R.string.distance_one);
            textView2 = textView4;
        }
        textView2.setText(str);
        textView10.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                MapFragment.this.saveFollow(infoBean.t_id, textView10, findViewById);
            }
        });
        textView11.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                int i3 = infoBean.t_id;
                if (i3 > 0) {
                    ActorUserInfoActivity.start(MapFragment.this.mContext, i3);
                }
            }
        });
        textView12.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                int i3 = infoBean.t_id;
                if (i3 > 0) {
                    IMHelper.m4422a(MapFragment.this.mContext, str3, i3);
                }
            }
        });
        textView13.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                int i3 = infoBean.t_id;
                if (i3 > 0) {
                    BaseActivity baseActivity = MapFragment.this.mContext;
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    new AudioVideoRequester(baseActivity, z, i3, infoBean.t_nickName, infoBean.t_handImg).m4060a();
                }
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                dialog.dismiss();
            }
        });
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.near.MapFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                dialog.dismiss();
            }
        });
        if (!this.mContext.isFinishing()) {
            dialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveFollow(int i, final TextView textView, final View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.fragment.near.MapFragment.5
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(MapFragment.this.mContext.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(MapFragment.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(MapFragment.this.mContext.getApplicationContext(), str);
                    textView.setVisibility(8);
                    view.setVisibility(8);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(MapFragment.this.mContext.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onSaveInstanceState(bundle);
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onDestroy();
        }
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.onDestroy();
        }
    }

    @Override // com.amap.api.location.AMapLocationListener
    public void onLocationChanged(AMapLocation aMapLocation) {
        if (aMapLocation != null && this.mAMap != null) {
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if (latitude > 0.0d && longitude > 0.0d) {
                    AMap aMap = this.mAMap;
                    aMap.moveCamera(CameraUpdateFactory.zoomTo(aMap.getMaxZoomLevel() - 4.0f));
                    this.mAMap.moveCamera(CameraUpdateFactory.changeLatLng(new LatLng(latitude, longitude)));
                    return;
                }
                return;
            }
            C6047k.m3851a("Map: 定位失败 :" + aMapLocation.getErrorCode() + ", errInfo:" + aMapLocation.getErrorInfo());
        }
    }

    @Override // com.amap.api.maps.AMap.OnCameraChangeListener
    public void onCameraChangeFinish(CameraPosition cameraPosition) {
        LatLng latLng;
        if (cameraPosition != null && (latLng = cameraPosition.target) != null) {
            double d = latLng.latitude;
            double d2 = latLng.longitude;
            if (d > 0.0d && d2 > 0.0d) {
                C6047k.m3851a("滑动完成: " + cameraPosition.target);
                getNearbyList(String.valueOf(d), String.valueOf(d2));
            }
        }
    }
}
