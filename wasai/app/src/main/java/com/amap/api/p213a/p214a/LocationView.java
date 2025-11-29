package com.amap.api.p213a.p214a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps.model.LatLng;

/* renamed from: com.amap.api.a.a.ez */
/* loaded from: classes.dex */
public class LocationView extends LinearLayout {

    /* renamed from: a */
    Bitmap f9534a;

    /* renamed from: b */
    Bitmap f9535b;

    /* renamed from: c */
    Bitmap f9536c;

    /* renamed from: d */
    Bitmap f9537d;

    /* renamed from: e */
    Bitmap f9538e;

    /* renamed from: f */
    Bitmap f9539f;

    /* renamed from: g */
    ImageView f9540g;

    /* renamed from: h */
    IAMapDelegate f9541h;

    /* renamed from: i */
    boolean f9542i = false;

    /* renamed from: a */
    public void m15253a() {
        try {
            removeAllViews();
            if (this.f9534a != null) {
                this.f9534a.recycle();
            }
            if (this.f9535b != null) {
                this.f9535b.recycle();
            }
            if (this.f9535b != null) {
                this.f9536c.recycle();
            }
            this.f9534a = null;
            this.f9535b = null;
            this.f9536c = null;
            if (this.f9537d != null) {
                this.f9537d.recycle();
                this.f9537d = null;
            }
            if (this.f9538e != null) {
                this.f9538e.recycle();
                this.f9538e = null;
            }
            if (this.f9539f != null) {
                this.f9539f.recycle();
                this.f9539f = null;
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "LocationView", "destroy");
            th.printStackTrace();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public LocationView(Context context, IAMapDelegate lmVar) {
        super(context);
        this.f9541h = lmVar;
        try {
            this.f9537d = C2044en.m15433a(context, "location_selected.png");
            this.f9534a = C2044en.m15431a(this.f9537d, ConfigableConst.f10685a);
            this.f9538e = C2044en.m15433a(context, "location_pressed.png");
            this.f9535b = C2044en.m15431a(this.f9538e, ConfigableConst.f10685a);
            this.f9539f = C2044en.m15433a(context, "location_unselected.png");
            this.f9536c = C2044en.m15431a(this.f9539f, ConfigableConst.f10685a);
            this.f9540g = new ImageView(context);
            this.f9540g.setImageBitmap(this.f9534a);
            this.f9540g.setClickable(true);
            this.f9540g.setPadding(0, 20, 20, 0);
            this.f9540g.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.a.a.ez.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!LocationView.this.f9542i) {
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        LocationView.this.f9540g.setImageBitmap(LocationView.this.f9535b);
                    } else if (motionEvent.getAction() == 1) {
                        try {
                            LocationView.this.f9540g.setImageBitmap(LocationView.this.f9534a);
                            LocationView.this.f9541h.setMyLocationEnabled(true);
                            Location myLocation = LocationView.this.f9541h.getMyLocation();
                            if (myLocation == null) {
                                return false;
                            }
                            LatLng latLng = new LatLng(myLocation.getLatitude(), myLocation.getLongitude());
                            LocationView.this.f9541h.mo13942a(myLocation);
                            LocationView.this.f9541h.mo13934a(CameraUpdateFactoryDelegate.m13825a(latLng, LocationView.this.f9541h.mo13905g()));
                        } catch (Throwable th) {
                            SDKLogHandler.m14807c(th, "LocationView", "onTouch");
                            th.printStackTrace();
                        }
                    }
                    return false;
                }
            });
            addView(this.f9540g);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "LocationView", "create");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15252a(boolean z) {
        this.f9542i = z;
        try {
            if (z) {
                this.f9540g.setImageBitmap(this.f9534a);
            } else {
                this.f9540g.setImageBitmap(this.f9536c);
            }
            this.f9540g.invalidate();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "LocationView", "showSelect");
            th.printStackTrace();
        }
    }
}
