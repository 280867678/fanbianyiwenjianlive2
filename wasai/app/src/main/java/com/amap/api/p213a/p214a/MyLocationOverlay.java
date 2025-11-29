package com.amap.api.p213a.p214a;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.Circle;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MyLocationStyle;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.p231ae.gmap.GLMapState;

/* renamed from: com.amap.api.a.a.cq */
/* loaded from: classes.dex */
public class MyLocationOverlay {

    /* renamed from: b */
    ValueAnimator f8951b;

    /* renamed from: e */
    private IAMapDelegate f8954e;

    /* renamed from: f */
    private Marker f8955f;

    /* renamed from: g */
    private Circle f8956g;

    /* renamed from: i */
    private LatLng f8958i;

    /* renamed from: j */
    private double f8959j;

    /* renamed from: k */
    private Context f8960k;

    /* renamed from: l */
    private SensorEventHelper f8961l;

    /* renamed from: h */
    private MyLocationStyle f8957h = new MyLocationStyle();

    /* renamed from: m */
    private int f8962m = 4;

    /* renamed from: n */
    private boolean f8963n = false;

    /* renamed from: o */
    private boolean f8964o = false;

    /* renamed from: p */
    private boolean f8965p = false;

    /* renamed from: q */
    private boolean f8966q = false;

    /* renamed from: r */
    private boolean f8967r = false;

    /* renamed from: s */
    private boolean f8968s = false;

    /* renamed from: a */
    C2006a f8950a = null;

    /* renamed from: c */
    Animator.AnimatorListener f8952c = new Animator.AnimatorListener() { // from class: com.amap.api.a.a.cq.1
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MyLocationOverlay.this.m15845i();
        }
    };

    /* renamed from: d */
    ValueAnimator.AnimatorUpdateListener f8953d = new ValueAnimator.AnimatorUpdateListener() { // from class: com.amap.api.a.a.cq.2
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                if (MyLocationOverlay.this.f8956g != null) {
                    LatLng latLng = (LatLng) valueAnimator.getAnimatedValue();
                    MyLocationOverlay.this.f8956g.setCenter(latLng);
                    MyLocationOverlay.this.f8955f.setPosition(latLng);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    public MyLocationOverlay(IAMapDelegate lmVar, Context context) {
        this.f8960k = context.getApplicationContext();
        this.f8954e = lmVar;
        this.f8961l = new SensorEventHelper(this.f8960k, lmVar);
        m15863a(4, true);
    }

    /* renamed from: a */
    public void m15859a(MyLocationStyle myLocationStyle) {
        try {
            this.f8957h = myLocationStyle;
            m15858a(this.f8957h.isMyLocationShowing());
            if (!this.f8957h.isMyLocationShowing()) {
                this.f8961l.m15047a(false);
                this.f8962m = this.f8957h.getMyLocationType();
                return;
            }
            m15844j();
            if (this.f8955f != null || this.f8956g != null) {
                this.f8961l.m15048a(this.f8955f);
                m15864a(this.f8957h.getMyLocationType());
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MyLocationOverlay", "setMyLocationStyle");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public MyLocationStyle m15866a() {
        return this.f8957h;
    }

    /* renamed from: a */
    public void m15864a(int i) {
        m15863a(i, false);
    }

    /* renamed from: a */
    private void m15863a(int i, boolean z) {
        this.f8962m = i;
        this.f8963n = false;
        this.f8965p = false;
        this.f8964o = false;
        this.f8967r = false;
        this.f8968s = false;
        switch (this.f8962m) {
            case 1:
                this.f8964o = true;
                this.f8965p = true;
                this.f8966q = true;
                break;
            case 2:
                this.f8964o = true;
                this.f8966q = true;
                break;
            case 3:
                this.f8964o = true;
                this.f8968s = true;
                break;
            case 4:
                this.f8964o = true;
                this.f8967r = true;
                break;
            case 5:
                this.f8967r = true;
                break;
            case 7:
                this.f8968s = true;
                break;
        }
        if (this.f8967r || this.f8968s) {
            if (this.f8968s) {
                this.f8961l.m15047a(true);
                if (!z) {
                    try {
                        this.f8954e.mo13934a(CameraUpdateFactoryDelegate.m13831a(17.0f));
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                m15856b(45.0f);
            } else {
                this.f8961l.m15047a(false);
            }
            this.f8961l.m15050a();
            Marker marker = this.f8955f;
            if (marker != null) {
                marker.setFlat(true);
                return;
            }
            return;
        }
        Marker marker2 = this.f8955f;
        if (marker2 != null) {
            marker2.setFlat(false);
        }
        m15846h();
        m15847g();
        m15848f();
    }

    /* renamed from: f */
    private void m15848f() {
        this.f8961l.m15046b();
    }

    /* renamed from: g */
    private void m15847g() {
        m15856b(0.0f);
    }

    /* renamed from: h */
    private void m15846h() {
        m15853c(0.0f);
    }

    /* renamed from: b */
    private void m15856b(float f) {
        IAMapDelegate lmVar = this.f8954e;
        if (lmVar != null) {
            try {
                lmVar.mo13934a(CameraUpdateFactoryDelegate.m13817c(f));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    private void m15853c(float f) {
        IAMapDelegate lmVar = this.f8954e;
        if (lmVar != null) {
            try {
                lmVar.mo13934a(CameraUpdateFactoryDelegate.m13816d(f));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m15862a(Location location) {
        if (location != null) {
            m15858a(this.f8957h.isMyLocationShowing());
            if (this.f8957h.isMyLocationShowing()) {
                this.f8958i = new LatLng(location.getLatitude(), location.getLongitude());
                this.f8959j = location.getAccuracy();
                if (this.f8955f == null && this.f8956g == null) {
                    m15844j();
                }
                Circle circle = this.f8956g;
                if (circle != null) {
                    try {
                        if (this.f8959j != -1.0d) {
                            circle.setRadius(this.f8959j);
                        }
                    } catch (Throwable th) {
                        SDKLogHandler.m14807c(th, "MyLocationOverlay", "setCentAndRadius");
                        th.printStackTrace();
                    }
                }
                m15850d(location.getBearing());
                if (!this.f8958i.equals(this.f8955f.getPosition())) {
                    m15860a(this.f8958i);
                } else {
                    m15845i();
                }
            }
        }
    }

    /* renamed from: d */
    private void m15850d(float f) {
        if (this.f8966q) {
            float f2 = f % 360.0f;
            if (f2 > 180.0f) {
                f2 -= 360.0f;
            } else if (f2 < -180.0f) {
                f2 += 360.0f;
            }
            Marker marker = this.f8955f;
            if (marker != null) {
                marker.setRotateAngle(-f2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m15845i() {
        if (this.f8958i == null || !this.f8964o) {
            return;
        }
        if (!this.f8965p || !this.f8963n) {
            this.f8963n = true;
            try {
                IPoint obtain = IPoint.obtain();
                GLMapState.lonlat2Geo(this.f8958i.longitude, this.f8958i.latitude, obtain);
                this.f8954e.mo13922b(CameraUpdateFactoryDelegate.m13828a(obtain));
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MyLocationOverlay", "moveMapToLocation");
                th.printStackTrace();
            }
        }
    }

    /* renamed from: j */
    private void m15844j() {
        MyLocationStyle myLocationStyle = this.f8957h;
        if (myLocationStyle == null) {
            this.f8957h = new MyLocationStyle();
            this.f8957h.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
            m15842l();
            return;
        }
        if (myLocationStyle.getMyLocationIcon() == null || this.f8957h.getMyLocationIcon().getBitmap() == null) {
            this.f8957h.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
        }
        m15842l();
    }

    /* renamed from: b */
    public void m15857b() throws RemoteException {
        m15843k();
        if (this.f8961l != null) {
            m15848f();
            this.f8961l = null;
        }
    }

    /* renamed from: k */
    private void m15843k() {
        Circle circle = this.f8956g;
        if (circle != null) {
            try {
                this.f8954e.mo13932a(circle.getId());
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MyLocationOverlay", "locationIconRemove");
                th.printStackTrace();
            }
            this.f8956g = null;
        }
        Marker marker = this.f8955f;
        if (marker != null) {
            marker.remove();
            this.f8955f = null;
            this.f8961l.m15048a((Marker) null);
        }
    }

    /* renamed from: a */
    public void m15858a(boolean z) {
        Circle circle = this.f8956g;
        if (!(circle == null || circle.isVisible() == z)) {
            this.f8956g.setVisible(z);
        }
        Marker marker = this.f8955f;
        if (marker != null && marker.isVisible() != z) {
            this.f8955f.setVisible(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011b A[Catch: Throwable -> 0x0132, TryCatch #0 {Throwable -> 0x0132, blocks: (B:2:0x0000, B:4:0x0004, B:5:0x0017, B:7:0x001c, B:9:0x002c, B:10:0x0037, B:12:0x0045, B:13:0x0050, B:15:0x005e, B:16:0x0069, B:18:0x006d, B:19:0x0074, B:20:0x0080, B:22:0x0085, B:23:0x0096, B:25:0x009a, B:27:0x00aa, B:29:0x00ba, B:30:0x00cb, B:32:0x00d3, B:35:0x00e0, B:37:0x00e8, B:39:0x0100, B:40:0x010c, B:41:0x0117, B:43:0x011b, B:44:0x0127), top: B:48:0x0000 }] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m15842l() {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.MyLocationOverlay.m15842l():void");
    }

    /* renamed from: a */
    public void m15865a(float f) {
        Marker marker = this.f8955f;
        if (marker != null) {
            marker.setRotateAngle(f);
        }
    }

    /* renamed from: c */
    public String m15854c() {
        Marker marker = this.f8955f;
        if (marker != null) {
            return marker.getId();
        }
        return null;
    }

    /* renamed from: d */
    public String m15851d() throws RemoteException {
        Circle circle = this.f8956g;
        if (circle != null) {
            return circle.getId();
        }
        return null;
    }

    /* renamed from: e */
    public void m15849e() {
        this.f8956g = null;
        this.f8955f = null;
    }

    /* renamed from: a */
    private void m15860a(LatLng latLng) {
        LatLng position = this.f8955f.getPosition();
        if (position == null) {
            position = new LatLng(0.0d, 0.0d);
        }
        if (this.f8950a == null) {
            this.f8950a = new C2006a();
        }
        ValueAnimator valueAnimator = this.f8951b;
        if (valueAnimator == null) {
            this.f8951b = ValueAnimator.ofObject(new C2006a(), position, latLng);
            this.f8951b.addListener(this.f8952c);
            this.f8951b.addUpdateListener(this.f8953d);
        } else {
            valueAnimator.setObjectValues(position, latLng);
            this.f8951b.setEvaluator(this.f8950a);
        }
        if (position.latitude == 0.0d && position.longitude == 0.0d) {
            this.f8951b.setDuration(1L);
        } else {
            this.f8951b.setDuration(1000L);
        }
        this.f8951b.start();
    }

    /* compiled from: MyLocationOverlay.java */
    /* renamed from: com.amap.api.a.a.cq$a */
    /* loaded from: classes.dex */
    public static class C2006a implements TypeEvaluator {
        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d = f;
            return new LatLng(latLng.latitude + ((latLng2.latitude - latLng.latitude) * d), latLng.longitude + (d * (latLng2.longitude - latLng.longitude)));
        }
    }
}
