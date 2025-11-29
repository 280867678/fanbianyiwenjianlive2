package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.location.Location;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.IMarkerAction;
import com.autonavi.amap.mapcore.message.AbstractGestureMapMessage;
import com.autonavi.p231ae.gmap.GLMapEngine;
import com.autonavi.p231ae.gmap.GLMapState;
import com.autonavi.p231ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.p231ae.gmap.listener.AMapWidgetListener;

/* renamed from: com.amap.api.a.a.lm */
/* loaded from: classes.dex */
public interface IAMapDelegate extends IAMap {
    /* renamed from: a */
    float mo13952a(int i);

    /* renamed from: a */
    int mo13936a(EAMapPlatformGestureInfo eAMapPlatformGestureInfo);

    /* renamed from: a */
    int mo13933a(IMarkerAction iMarkerAction, Rect rect);

    /* renamed from: a */
    OverlayTextureItem mo13939a(BitmapDescriptor bitmapDescriptor);

    /* renamed from: a */
    OverlayTextureItem mo13938a(BitmapDescriptor bitmapDescriptor, boolean z);

    /* renamed from: a */
    LatLngBounds mo13937a(LatLng latLng, float f, float f2, float f3);

    /* renamed from: a */
    GLMapEngine mo13956a();

    /* renamed from: a */
    void mo13955a(double d, double d2, FPoint fPoint);

    /* renamed from: a */
    void mo13954a(double d, double d2, IPoint iPoint);

    /* renamed from: a */
    void mo13953a(float f, float f2, IPoint iPoint);

    /* renamed from: a */
    void mo13951a(int i, float f);

    /* renamed from: a */
    void mo13950a(int i, int i2);

    /* renamed from: a */
    void mo13949a(int i, int i2, PointF pointF);

    /* renamed from: a */
    void mo13948a(int i, int i2, DPoint dPoint);

    /* renamed from: a */
    void mo13947a(int i, int i2, FPoint fPoint);

    /* renamed from: a */
    void mo13946a(int i, int i2, IPoint iPoint);

    /* renamed from: a */
    void mo13945a(int i, MotionEvent motionEvent);

    /* renamed from: a */
    void mo13944a(int i, IPoint iPoint);

    /* renamed from: a */
    void mo13943a(int i, AbstractGestureMapMessage abstractGestureMapMessage);

    /* renamed from: a */
    void mo13942a(Location location) throws RemoteException;

    /* renamed from: a */
    void mo13941a(OverlayTextureItem dVar);

    /* renamed from: a */
    void mo13940a(BaseOverlayImp klVar) throws RemoteException;

    /* renamed from: a */
    void mo13935a(AMapWidgetListener aMapWidgetListener);

    /* renamed from: a */
    void mo13934a(AbstractCameraUpdateMessage abstractCameraUpdateMessage) throws RemoteException;

    /* renamed from: a */
    void mo13931a(String str, boolean z, int i);

    /* renamed from: a */
    void mo13930a(boolean z);

    /* renamed from: a */
    void mo13929a(boolean z, boolean z2);

    /* renamed from: a */
    void mo13928a(boolean z, byte[] bArr);

    /* renamed from: a */
    boolean mo13932a(String str) throws RemoteException;

    /* renamed from: b */
    void mo13927b();

    /* renamed from: b */
    void mo13926b(double d, double d2, IPoint iPoint);

    /* renamed from: b */
    void mo13925b(int i, int i2);

    /* renamed from: b */
    void mo13924b(int i, int i2, DPoint dPoint);

    /* renamed from: b */
    void mo13922b(AbstractCameraUpdateMessage abstractCameraUpdateMessage) throws RemoteException;

    /* renamed from: b */
    void mo13920b(boolean z);

    /* renamed from: b */
    boolean mo13923b(int i, MotionEvent motionEvent);

    /* renamed from: b */
    boolean mo13921b(String str);

    /* renamed from: c */
    GLMapState mo13919c();

    /* renamed from: c */
    void mo13918c(int i);

    /* renamed from: c */
    void mo13916c(String str);

    /* renamed from: c */
    void mo13915c(boolean z);

    /* renamed from: c */
    boolean mo13917c(int i, MotionEvent motionEvent);

    /* renamed from: d */
    int mo13914d();

    /* renamed from: d */
    String mo13912d(String str);

    /* renamed from: d */
    void mo13911d(boolean z);

    /* renamed from: d */
    boolean mo13913d(int i);

    /* renamed from: e */
    int mo13910e();

    /* renamed from: e */
    void mo13908e(boolean z);

    /* renamed from: e */
    boolean mo13909e(int i);

    /* renamed from: f */
    int mo13906f(int i);

    /* renamed from: f */
    void mo13907f();

    /* renamed from: g */
    float mo13905g();

    /* renamed from: g */
    void mo13904g(int i);

    /* renamed from: h */
    float mo13902h(int i);

    /* renamed from: h */
    IUiSettingsDelegate mo13903h();

    /* renamed from: h */
    void mo13901h(boolean z);

    /* renamed from: i */
    void mo13900i();

    /* renamed from: i */
    void mo13899i(int i);

    /* renamed from: i */
    void mo13898i(boolean z);

    /* renamed from: j */
    void mo13897j();

    /* renamed from: j */
    void mo13896j(int i);

    /* renamed from: k */
    void mo13894k(int i);

    /* renamed from: k */
    boolean mo13895k();

    /* renamed from: l */
    float mo13892l(int i);

    /* renamed from: l */
    Point mo13893l();

    /* renamed from: m */
    View mo13891m();

    /* renamed from: n */
    float mo13889n(int i);

    /* renamed from: n */
    boolean mo13890n();

    /* renamed from: o */
    float mo13887o(int i);

    /* renamed from: o */
    int mo13888o();

    /* renamed from: q */
    void mo13886q();

    /* renamed from: t */
    float mo13885t();

    /* renamed from: u */
    GlShader mo13884u(int i);

    /* renamed from: v */
    float mo13882v(int i);

    /* renamed from: v */
    Context mo13883v();

    /* renamed from: w */
    float[] mo13881w();

    /* renamed from: x */
    GlShaderManager mo13880x();

    /* renamed from: y */
    void mo13879y();
}
