package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.p213a.p214a.MapOverlayViewGroup;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amap.api.a.a.fd */
/* loaded from: classes.dex */
public class ZoomControllerView extends LinearLayout {

    /* renamed from: a */
    private Bitmap f9603a;

    /* renamed from: b */
    private Bitmap f9604b;

    /* renamed from: c */
    private Bitmap f9605c;

    /* renamed from: d */
    private Bitmap f9606d;

    /* renamed from: e */
    private Bitmap f9607e;

    /* renamed from: f */
    private Bitmap f9608f;

    /* renamed from: g */
    private Bitmap f9609g;

    /* renamed from: h */
    private Bitmap f9610h;

    /* renamed from: i */
    private Bitmap f9611i;

    /* renamed from: j */
    private Bitmap f9612j;

    /* renamed from: k */
    private Bitmap f9613k;

    /* renamed from: l */
    private Bitmap f9614l;

    /* renamed from: m */
    private ImageView f9615m;

    /* renamed from: n */
    private ImageView f9616n;

    /* renamed from: o */
    private IAMapDelegate f9617o;

    /* renamed from: a */
    public void m15185a() {
        try {
            removeAllViews();
            this.f9603a.recycle();
            this.f9604b.recycle();
            this.f9605c.recycle();
            this.f9606d.recycle();
            this.f9607e.recycle();
            this.f9608f.recycle();
            this.f9603a = null;
            this.f9604b = null;
            this.f9605c = null;
            this.f9606d = null;
            this.f9607e = null;
            this.f9608f = null;
            if (this.f9609g != null) {
                this.f9609g.recycle();
                this.f9609g = null;
            }
            if (this.f9610h != null) {
                this.f9610h.recycle();
                this.f9610h = null;
            }
            if (this.f9611i != null) {
                this.f9611i.recycle();
                this.f9611i = null;
            }
            if (this.f9612j != null) {
                this.f9612j.recycle();
                this.f9609g = null;
            }
            if (this.f9613k != null) {
                this.f9613k.recycle();
                this.f9613k = null;
            }
            if (this.f9614l != null) {
                this.f9614l.recycle();
                this.f9614l = null;
            }
            this.f9615m = null;
            this.f9616n = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ZoomControllerView", "destory");
            th.printStackTrace();
        }
    }

    public ZoomControllerView(Context context, IAMapDelegate lmVar) {
        super(context);
        this.f9617o = lmVar;
        try {
            this.f9609g = C2044en.m15433a(context, "zoomin_selected.png");
            this.f9603a = C2044en.m15431a(this.f9609g, ConfigableConst.f10685a);
            this.f9610h = C2044en.m15433a(context, "zoomin_unselected.png");
            this.f9604b = C2044en.m15431a(this.f9610h, ConfigableConst.f10685a);
            this.f9611i = C2044en.m15433a(context, "zoomout_selected.png");
            this.f9605c = C2044en.m15431a(this.f9611i, ConfigableConst.f10685a);
            this.f9612j = C2044en.m15433a(context, "zoomout_unselected.png");
            this.f9606d = C2044en.m15431a(this.f9612j, ConfigableConst.f10685a);
            this.f9613k = C2044en.m15433a(context, "zoomin_pressed.png");
            this.f9607e = C2044en.m15431a(this.f9613k, ConfigableConst.f10685a);
            this.f9614l = C2044en.m15433a(context, "zoomout_pressed.png");
            this.f9608f = C2044en.m15431a(this.f9614l, ConfigableConst.f10685a);
            this.f9615m = new ImageView(context);
            this.f9615m.setImageBitmap(this.f9603a);
            this.f9615m.setClickable(true);
            this.f9616n = new ImageView(context);
            this.f9616n.setImageBitmap(this.f9605c);
            this.f9616n.setClickable(true);
            this.f9615m.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.a.a.fd.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    try {
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (ZoomControllerView.this.f9617o.mo13905g() < ZoomControllerView.this.f9617o.getMaxZoomLevel() && ZoomControllerView.this.f9617o.isMaploaded()) {
                        if (motionEvent.getAction() == 0) {
                            ZoomControllerView.this.f9615m.setImageBitmap(ZoomControllerView.this.f9607e);
                        } else if (motionEvent.getAction() == 1) {
                            ZoomControllerView.this.f9615m.setImageBitmap(ZoomControllerView.this.f9603a);
                            try {
                                ZoomControllerView.this.f9617o.mo13922b(CameraUpdateFactoryDelegate.m13832a());
                            } catch (RemoteException e) {
                                SDKLogHandler.m14807c(e, "ZoomControllerView", "zoomin ontouch");
                                e.printStackTrace();
                            }
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.f9616n.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.a.a.fd.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    try {
                    } catch (Throwable th) {
                        SDKLogHandler.m14807c(th, "ZoomControllerView", "zoomout ontouch");
                        th.printStackTrace();
                    }
                    if (ZoomControllerView.this.f9617o.mo13905g() > ZoomControllerView.this.f9617o.getMinZoomLevel() && ZoomControllerView.this.f9617o.isMaploaded()) {
                        if (motionEvent.getAction() == 0) {
                            ZoomControllerView.this.f9616n.setImageBitmap(ZoomControllerView.this.f9608f);
                        } else if (motionEvent.getAction() == 1) {
                            ZoomControllerView.this.f9616n.setImageBitmap(ZoomControllerView.this.f9605c);
                            ZoomControllerView.this.f9617o.mo13922b(CameraUpdateFactoryDelegate.m13821b());
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.f9615m.setPadding(0, 0, 20, -2);
            this.f9616n.setPadding(0, 0, 20, 20);
            setOrientation(1);
            addView(this.f9615m);
            addView(this.f9616n);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ZoomControllerView", "create");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15184a(float f) {
        try {
            if (f < this.f9617o.getMaxZoomLevel() && f > this.f9617o.getMinZoomLevel()) {
                this.f9615m.setImageBitmap(this.f9603a);
                this.f9616n.setImageBitmap(this.f9605c);
            } else if (f == this.f9617o.getMinZoomLevel()) {
                this.f9616n.setImageBitmap(this.f9606d);
                this.f9615m.setImageBitmap(this.f9603a);
            } else if (f == this.f9617o.getMaxZoomLevel()) {
                this.f9615m.setImageBitmap(this.f9604b);
                this.f9616n.setImageBitmap(this.f9605c);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ZoomControllerView", "setZoomBitmap");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15183a(int i) {
        try {
            MapOverlayViewGroup.C2068a aVar = (MapOverlayViewGroup.C2068a) getLayoutParams();
            if (i == 1) {
                aVar.f9570d = 16;
            } else if (i == 2) {
                aVar.f9570d = 80;
            }
            setLayoutParams(aVar);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ZoomControllerView", "setZoomPosition");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15181a(boolean z) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
