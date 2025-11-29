package com.amap.api.p213a.p214a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amap.api.a.a.i */
/* loaded from: classes.dex */
public class UiSettingsDelegateImp implements IUiSettingsDelegate {

    /* renamed from: b */
    private IAMapDelegate f10139b;

    /* renamed from: c */
    private boolean f10140c = true;

    /* renamed from: d */
    private boolean f10141d = true;

    /* renamed from: e */
    private boolean f10142e = true;

    /* renamed from: f */
    private boolean f10143f = false;

    /* renamed from: g */
    private boolean f10144g = true;

    /* renamed from: h */
    private boolean f10145h = true;

    /* renamed from: i */
    private boolean f10146i = true;

    /* renamed from: j */
    private boolean f10147j = false;

    /* renamed from: k */
    private boolean f10148k = true;

    /* renamed from: l */
    private int f10149l = 0;

    /* renamed from: m */
    private int f10150m = 1;

    /* renamed from: n */
    private boolean f10151n = true;

    /* renamed from: o */
    private boolean f10152o = false;

    /* renamed from: p */
    private boolean f10153p = false;

    /* renamed from: a */
    final Handler f10138a = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.a.a.i.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null && UiSettingsDelegateImp.this.f10139b != null) {
                try {
                    switch (message.what) {
                        case 0:
                            UiSettingsDelegateImp.this.f10139b.mo13930a(UiSettingsDelegateImp.this.f10145h);
                            break;
                        case 1:
                            UiSettingsDelegateImp.this.f10139b.mo13908e(UiSettingsDelegateImp.this.f10147j);
                            break;
                        case 2:
                            UiSettingsDelegateImp.this.f10139b.mo13911d(UiSettingsDelegateImp.this.f10146i);
                            break;
                        case 3:
                            UiSettingsDelegateImp.this.f10139b.mo13915c(UiSettingsDelegateImp.this.f10143f);
                            break;
                        case 4:
                            UiSettingsDelegateImp.this.f10139b.mo13920b(UiSettingsDelegateImp.this.f10151n);
                            break;
                        case 5:
                            UiSettingsDelegateImp.this.f10139b.mo13901h(UiSettingsDelegateImp.this.f10148k);
                            break;
                        case 6:
                            UiSettingsDelegateImp.this.f10139b.mo13879y();
                            break;
                    }
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "UiSettingsDelegateImp", "handleMessage");
                }
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public UiSettingsDelegateImp(IAMapDelegate lmVar) {
        this.f10139b = lmVar;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isIndoorSwitchEnabled() throws RemoteException {
        return this.f10151n;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setIndoorSwitchEnabled(boolean z) throws RemoteException {
        this.f10151n = z;
        this.f10138a.obtainMessage(4).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setScaleControlsEnabled(boolean z) throws RemoteException {
        this.f10147j = z;
        this.f10138a.obtainMessage(1).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomControlsEnabled(boolean z) throws RemoteException {
        this.f10145h = z;
        this.f10138a.obtainMessage(0).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setCompassEnabled(boolean z) throws RemoteException {
        this.f10146i = z;
        this.f10138a.obtainMessage(2).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setMyLocationButtonEnabled(boolean z) throws RemoteException {
        this.f10143f = z;
        this.f10138a.obtainMessage(3).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setScrollGesturesEnabled(boolean z) throws RemoteException {
        this.f10141d = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomGesturesEnabled(boolean z) throws RemoteException {
        this.f10144g = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setTiltGesturesEnabled(boolean z) throws RemoteException {
        this.f10142e = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setRotateGesturesEnabled(boolean z) throws RemoteException {
        this.f10140c = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setAllGesturesEnabled(boolean z) throws RemoteException {
        setRotateGesturesEnabled(z);
        setTiltGesturesEnabled(z);
        setZoomGesturesEnabled(z);
        setScrollGesturesEnabled(z);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoPosition(int i) throws RemoteException {
        this.f10149l = i;
        this.f10139b.mo13899i(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomPosition(int i) throws RemoteException {
        this.f10150m = i;
        this.f10139b.mo13904g(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isScaleControlsEnabled() throws RemoteException {
        return this.f10147j;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isZoomControlsEnabled() throws RemoteException {
        return this.f10145h;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isCompassEnabled() throws RemoteException {
        return this.f10146i;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isMyLocationButtonEnabled() throws RemoteException {
        return this.f10143f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isScrollGesturesEnabled() throws RemoteException {
        return this.f10141d;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isZoomGesturesEnabled() throws RemoteException {
        return this.f10144g;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isTiltGesturesEnabled() throws RemoteException {
        return this.f10142e;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isRotateGesturesEnabled() throws RemoteException {
        return this.f10140c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public int getLogoPosition() throws RemoteException {
        return this.f10149l;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public int getZoomPosition() throws RemoteException {
        return this.f10150m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setZoomInByScreenCenter(boolean z) {
        this.f10152o = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isZoomInByScreenCenter() {
        return this.f10152o;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoBottomMargin(int i) {
        this.f10139b.mo13896j(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoLeftMargin(int i) {
        this.f10139b.mo13894k(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public float getLogoMarginRate(int i) {
        return this.f10139b.mo13892l(i);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoMarginRate(int i, float f) {
        this.f10139b.mo13951a(i, f);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setGestureScaleByMapCenter(boolean z) throws RemoteException {
        this.f10153p = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isGestureScaleByMapCenter() throws RemoteException {
        return this.f10153p;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void setLogoEnable(boolean z) {
        this.f10148k = z;
        this.f10138a.obtainMessage(5).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public void requestRefreshLogo() {
        this.f10138a.obtainMessage(6).sendToTarget();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IUiSettings
    public boolean isLogoEnable() {
        return this.f10148k;
    }
}
