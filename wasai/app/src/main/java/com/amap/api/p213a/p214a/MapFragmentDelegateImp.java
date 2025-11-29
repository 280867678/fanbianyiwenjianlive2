package com.amap.api.p213a.p214a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps.AMapOptions;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.CameraPosition;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

/* renamed from: com.amap.api.a.a.lr */
/* loaded from: classes.dex */
public class MapFragmentDelegateImp implements IMapFragmentDelegate {

    /* renamed from: a */
    public static volatile Context f10817a;

    /* renamed from: b */
    public int f10818b = 0;

    /* renamed from: c */
    private IAMap f10819c;

    /* renamed from: d */
    private int f10820d;

    /* renamed from: e */
    private AMapOptions f10821e;

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public boolean isReady() throws RemoteException {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onCreate(Bundle bundle) throws RemoteException {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onDestroyView() throws RemoteException {
    }

    public MapFragmentDelegateImp(int i) {
        this.f10820d = 0;
        this.f10820d = i % 3;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void setContext(Context context) {
        m13865a(context);
    }

    /* renamed from: a */
    private static void m13865a(Context context) {
        if (context != null) {
            f10817a = context.getApplicationContext();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void setOptions(AMapOptions aMapOptions) {
        this.f10821e = aMapOptions;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public IAMap getMap() throws RemoteException {
        if (this.f10819c == null) {
            if (f10817a == null) {
                Log.w("MapFragmentDelegateImp", "Context 为 null 请在地图调用之前 使用 MapsInitializer.initialize(Context paramContext) 来设置Context");
                return null;
            }
            int i = f10817a.getResources().getDisplayMetrics().densityDpi;
            if (i <= 120) {
                ConfigableConst.f10685a = 0.5f;
            } else if (i <= 160) {
                ConfigableConst.f10685a = 0.8f;
            } else if (i <= 240) {
                ConfigableConst.f10685a = 0.87f;
            } else if (i <= 320) {
                ConfigableConst.f10685a = 1.0f;
            } else if (i <= 480) {
                ConfigableConst.f10685a = 1.5f;
            } else if (i <= 640) {
                ConfigableConst.f10685a = 1.8f;
            } else {
                ConfigableConst.f10685a = 0.9f;
            }
            int i2 = this.f10820d;
            if (i2 == 0) {
                this.f10819c = new AMapGLSurfaceView(f10817a).m15885a();
            } else if (i2 == 1) {
                this.f10819c = new AMapGLTextureView(f10817a).m15634a();
            } else {
                this.f10819c = new AMapGLRenderer(f10817a).m16001a();
            }
        }
        return this.f10819c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onInflate(Activity activity, AMapOptions aMapOptions, Bundle bundle) throws RemoteException {
        setContext(activity.getApplicationContext());
        this.f10821e = aMapOptions;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws RemoteException {
        byte[] byteArray;
        if (f10817a == null && layoutInflater != null) {
            setContext(layoutInflater.getContext().getApplicationContext());
        }
        try {
            this.f10819c = getMap();
            this.f10819c.setVisibilityEx(this.f10818b);
            if (!(this.f10821e != null || bundle == null || (byteArray = bundle.getByteArray("MAP_OPTIONS")) == null)) {
                Parcel obtain = Parcel.obtain();
                obtain.unmarshall(byteArray, 0, byteArray.length);
                obtain.setDataPosition(0);
                this.f10821e = AMapOptions.CREATOR.createFromParcel(obtain);
            }
            m13864a(this.f10821e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.f10819c.getView();
    }

    /* renamed from: a */
    void m13864a(AMapOptions aMapOptions) throws RemoteException {
        if (aMapOptions != null && this.f10819c != null) {
            CameraPosition camera = aMapOptions.getCamera();
            if (camera != null) {
                this.f10819c.moveCamera(CameraUpdateFactory.newCameraPosition(camera));
            }
            UiSettings aMapUiSettings = this.f10819c.getAMapUiSettings();
            aMapUiSettings.setRotateGesturesEnabled(aMapOptions.getRotateGesturesEnabled());
            aMapUiSettings.setScrollGesturesEnabled(aMapOptions.getScrollGesturesEnabled());
            aMapUiSettings.setTiltGesturesEnabled(aMapOptions.getTiltGesturesEnabled());
            aMapUiSettings.setZoomControlsEnabled(aMapOptions.getZoomControlsEnabled());
            aMapUiSettings.setZoomGesturesEnabled(aMapOptions.getZoomGesturesEnabled());
            aMapUiSettings.setCompassEnabled(aMapOptions.getCompassEnabled());
            aMapUiSettings.setScaleControlsEnabled(aMapOptions.getScaleControlsEnabled());
            aMapUiSettings.setLogoPosition(aMapOptions.getLogoPosition());
            this.f10819c.setMapType(aMapOptions.getMapType());
            this.f10819c.setZOrderOnTop(aMapOptions.getZOrderOnTop());
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onResume() throws RemoteException {
        IAMap iAMap = this.f10819c;
        if (iAMap != null) {
            iAMap.onActivityResume();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onPause() throws RemoteException {
        IAMap iAMap = this.f10819c;
        if (iAMap != null) {
            iAMap.onActivityPause();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onDestroy() throws RemoteException {
        IAMap iAMap = this.f10819c;
        if (iAMap != null) {
            iAMap.clear();
            this.f10819c.destroy();
            this.f10819c = null;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onLowMemory() throws RemoteException {
        Log.d("onLowMemory", "onLowMemory run");
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void onSaveInstanceState(Bundle bundle) throws RemoteException {
        if (this.f10819c != null) {
            if (this.f10821e == null) {
                this.f10821e = new AMapOptions();
            }
            try {
                Parcel obtain = Parcel.obtain();
                this.f10821e = this.f10821e.camera(getMap().getCameraPosition());
                this.f10821e.writeToParcel(obtain, 0);
                bundle.putByteArray("MAP_OPTIONS", obtain.marshall());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate
    public void setVisibility(int i) {
        this.f10818b = i;
        IAMap iAMap = this.f10819c;
        if (iAMap != null) {
            iAMap.setVisibilityEx(i);
        }
    }
}
