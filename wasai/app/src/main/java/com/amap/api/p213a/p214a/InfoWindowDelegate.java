package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amap.api.maps.AMap;
import com.amap.api.maps.InfoWindowParams;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.Marker;

/* renamed from: com.amap.api.a.a.y */
/* loaded from: classes.dex */
public class InfoWindowDelegate {

    /* renamed from: c */
    Context f10927c;

    /* renamed from: e */
    private View f10929e;

    /* renamed from: f */
    private TextView f10930f;

    /* renamed from: g */
    private TextView f10931g;

    /* renamed from: i */
    private IInfoWindowAction f10933i;

    /* renamed from: j */
    private IInfoWindowAction f10934j;

    /* renamed from: a */
    AMap.InfoWindowAdapter f10925a = null;

    /* renamed from: b */
    AMap.CommonInfoWindowAdapter f10926b = null;

    /* renamed from: d */
    private boolean f10928d = true;

    /* renamed from: h */
    private Drawable f10932h = null;

    /* renamed from: k */
    private AMap.InfoWindowAdapter f10935k = new AMap.InfoWindowAdapter() { // from class: com.amap.api.a.a.y.1
        @Override // com.amap.api.maps.AMap.InfoWindowAdapter
        public View getInfoContents(Marker marker) {
            return null;
        }

        @Override // com.amap.api.maps.AMap.InfoWindowAdapter
        public View getInfoWindow(Marker marker) {
            try {
                if (InfoWindowDelegate.this.f10932h == null) {
                    InfoWindowDelegate.this.f10932h = NinePatchTool.m15493a(InfoWindowDelegate.this.f10927c, "infowindow_bg.9.png");
                }
                if (InfoWindowDelegate.this.f10929e == null) {
                    InfoWindowDelegate.this.f10929e = new LinearLayout(InfoWindowDelegate.this.f10927c);
                    InfoWindowDelegate.this.f10929e.setBackground(InfoWindowDelegate.this.f10932h);
                    InfoWindowDelegate.this.f10930f = new TextView(InfoWindowDelegate.this.f10927c);
                    InfoWindowDelegate.this.f10930f.setText(marker.getTitle());
                    InfoWindowDelegate.this.f10930f.setTextColor(-16777216);
                    InfoWindowDelegate.this.f10931g = new TextView(InfoWindowDelegate.this.f10927c);
                    InfoWindowDelegate.this.f10931g.setTextColor(-16777216);
                    InfoWindowDelegate.this.f10931g.setText(marker.getSnippet());
                    ((LinearLayout) InfoWindowDelegate.this.f10929e).setOrientation(1);
                    ((LinearLayout) InfoWindowDelegate.this.f10929e).addView(InfoWindowDelegate.this.f10930f);
                    ((LinearLayout) InfoWindowDelegate.this.f10929e).addView(InfoWindowDelegate.this.f10931g);
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "InfoWindowDelegate", "showInfoWindow decodeDrawableFromAsset");
                th.printStackTrace();
            }
            return InfoWindowDelegate.this.f10929e;
        }
    };

    /* renamed from: l */
    private AMap.CommonInfoWindowAdapter f10936l = new AMap.CommonInfoWindowAdapter() { // from class: com.amap.api.a.a.y.2
        @Override // com.amap.api.maps.AMap.CommonInfoWindowAdapter
        public InfoWindowParams getInfoWindowParams(BasePointOverlay basePointOverlay) {
            try {
                InfoWindowParams infoWindowParams = new InfoWindowParams();
                if (InfoWindowDelegate.this.f10932h == null) {
                    InfoWindowDelegate.this.f10932h = NinePatchTool.m15493a(InfoWindowDelegate.this.f10927c, "infowindow_bg.9.png");
                }
                InfoWindowDelegate.this.f10929e = new LinearLayout(InfoWindowDelegate.this.f10927c);
                InfoWindowDelegate.this.f10929e.setBackground(InfoWindowDelegate.this.f10932h);
                InfoWindowDelegate.this.f10930f = new TextView(InfoWindowDelegate.this.f10927c);
                InfoWindowDelegate.this.f10930f.setText("标题");
                InfoWindowDelegate.this.f10930f.setTextColor(-16777216);
                InfoWindowDelegate.this.f10931g = new TextView(InfoWindowDelegate.this.f10927c);
                InfoWindowDelegate.this.f10931g.setTextColor(-16777216);
                InfoWindowDelegate.this.f10931g.setText("内容");
                ((LinearLayout) InfoWindowDelegate.this.f10929e).setOrientation(1);
                ((LinearLayout) InfoWindowDelegate.this.f10929e).addView(InfoWindowDelegate.this.f10930f);
                ((LinearLayout) InfoWindowDelegate.this.f10929e).addView(InfoWindowDelegate.this.f10931g);
                infoWindowParams.setInfoWindowType(2);
                infoWindowParams.setInfoWindow(InfoWindowDelegate.this.f10929e);
                return infoWindowParams;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "InfoWindowDelegate", "showInfoWindow decodeDrawableFromAsset");
                th.printStackTrace();
                return null;
            }
        }
    };

    public InfoWindowDelegate(Context context) {
        this.f10927c = context;
    }

    /* renamed from: a */
    public void m13741a(IInfoWindowAction xVar) {
        synchronized (this) {
            this.f10933i = xVar;
            if (this.f10933i != null) {
                this.f10933i.mo13747a(this);
            }
        }
    }

    /* renamed from: b */
    public void m13730b(IInfoWindowAction xVar) {
        synchronized (this) {
            this.f10934j = xVar;
            if (this.f10934j != null) {
                this.f10934j.mo13747a(this);
            }
        }
    }

    /* renamed from: a */
    public synchronized boolean m13744a() {
        return this.f10928d;
    }

    /* renamed from: a */
    public void m13732a(String str, String str2) {
        TextView textView = this.f10930f;
        if (textView != null) {
            textView.requestLayout();
            this.f10930f.setText(str);
        }
        TextView textView2 = this.f10931g;
        if (textView2 != null) {
            textView2.requestLayout();
            this.f10931g.setText(str2);
        }
        View view = this.f10929e;
        if (view != null) {
            view.requestLayout();
        }
    }

    /* renamed from: a */
    public synchronized void m13735a(AMap.InfoWindowAdapter infoWindowAdapter) {
        this.f10925a = infoWindowAdapter;
        this.f10926b = null;
        if (this.f10925a == null) {
            this.f10925a = this.f10935k;
            this.f10928d = true;
        } else {
            this.f10928d = false;
        }
        if (this.f10934j != null) {
            this.f10934j.mo13745c_();
        }
        if (this.f10933i != null) {
            this.f10933i.mo13745c_();
        }
    }

    /* renamed from: a */
    public synchronized void m13736a(AMap.CommonInfoWindowAdapter commonInfoWindowAdapter) {
        this.f10926b = commonInfoWindowAdapter;
        this.f10925a = null;
        if (this.f10926b == null) {
            this.f10926b = this.f10936l;
            this.f10928d = true;
        } else {
            this.f10928d = false;
        }
        if (this.f10934j != null) {
            this.f10934j.mo13745c_();
        }
        if (this.f10933i != null) {
            this.f10933i.mo13745c_();
        }
    }

    /* renamed from: b */
    public void m13731b() {
        this.f10927c = null;
        this.f10929e = null;
        this.f10930f = null;
        this.f10931g = null;
        synchronized (this) {
            C2044en.m15427a(this.f10932h);
            this.f10932h = null;
            this.f10935k = null;
            this.f10925a = null;
        }
        this.f10926b = null;
        this.f10933i = null;
        this.f10934j = null;
    }

    /* renamed from: a */
    public View m13734a(BasePointOverlay basePointOverlay) {
        InfoWindowParams infoWindowParams;
        AMap.InfoWindowAdapter infoWindowAdapter = this.f10925a;
        if (infoWindowAdapter != null) {
            return infoWindowAdapter.getInfoWindow((Marker) basePointOverlay);
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f10926b;
        if (commonInfoWindowAdapter != null && (infoWindowParams = commonInfoWindowAdapter.getInfoWindowParams(basePointOverlay)) != null) {
            return infoWindowParams.getInfoWindow();
        }
        InfoWindowParams infoWindowParams2 = this.f10936l.getInfoWindowParams(basePointOverlay);
        if (infoWindowParams2 != null) {
            return infoWindowParams2.getInfoWindow();
        }
        return null;
    }

    /* renamed from: b */
    public View m13727b(BasePointOverlay basePointOverlay) {
        InfoWindowParams infoWindowParams;
        AMap.InfoWindowAdapter infoWindowAdapter = this.f10925a;
        if (infoWindowAdapter != null) {
            return infoWindowAdapter.getInfoContents((Marker) basePointOverlay);
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f10926b;
        if (commonInfoWindowAdapter != null && (infoWindowParams = commonInfoWindowAdapter.getInfoWindowParams(basePointOverlay)) != null) {
            return infoWindowParams.getInfoContents();
        }
        InfoWindowParams infoWindowParams2 = this.f10936l.getInfoWindowParams(basePointOverlay);
        if (infoWindowParams2 != null) {
            return infoWindowParams2.getInfoContents();
        }
        return null;
    }

    /* renamed from: a */
    public View m13733a(Marker marker) {
        AMap.InfoWindowAdapter infoWindowAdapter = this.f10925a;
        if (infoWindowAdapter == null || !(infoWindowAdapter instanceof AMap.MultiPositionInfoWindowAdapter)) {
            return null;
        }
        return ((AMap.MultiPositionInfoWindowAdapter) infoWindowAdapter).getInfoWindowClick(marker);
    }

    /* renamed from: b */
    public View m13726b(Marker marker) {
        AMap.InfoWindowAdapter infoWindowAdapter = this.f10925a;
        if (infoWindowAdapter == null || !(infoWindowAdapter instanceof AMap.MultiPositionInfoWindowAdapter)) {
            return null;
        }
        return ((AMap.MultiPositionInfoWindowAdapter) infoWindowAdapter).getOverturnInfoWindow(marker);
    }

    /* renamed from: c */
    public View m13722c(Marker marker) {
        AMap.InfoWindowAdapter infoWindowAdapter = this.f10925a;
        if (infoWindowAdapter == null || !(infoWindowAdapter instanceof AMap.MultiPositionInfoWindowAdapter)) {
            return null;
        }
        return ((AMap.MultiPositionInfoWindowAdapter) infoWindowAdapter).getOverturnInfoWindowClick(marker);
    }

    /* renamed from: c */
    public long m13723c(BasePointOverlay basePointOverlay) {
        InfoWindowParams infoWindowParams;
        AMap.InfoWindowAdapter infoWindowAdapter = this.f10925a;
        if (infoWindowAdapter != null && (infoWindowAdapter instanceof AMap.ImageInfoWindowAdapter)) {
            return ((AMap.ImageInfoWindowAdapter) infoWindowAdapter).getInfoWindowUpdateTime();
        }
        AMap.CommonInfoWindowAdapter commonInfoWindowAdapter = this.f10926b;
        if (commonInfoWindowAdapter == null || (infoWindowParams = commonInfoWindowAdapter.getInfoWindowParams(basePointOverlay)) == null) {
            return 0L;
        }
        return infoWindowParams.getInfoWindowUpdateTime();
    }

    /* renamed from: c */
    public void m13725c() {
        IInfoWindowAction d = m13721d();
        if (d != null) {
            d.mo13746b();
        }
    }

    /* renamed from: d */
    public synchronized IInfoWindowAction m13721d() {
        if (this.f10925a != null) {
            if (this.f10925a instanceof AMap.ImageInfoWindowAdapter) {
                return this.f10934j;
            } else if (this.f10925a instanceof AMap.MultiPositionInfoWindowAdapter) {
                return this.f10934j;
            }
        }
        if (this.f10926b == null || this.f10926b.getInfoWindowParams(null).getInfoWindowType() != 1) {
            return this.f10933i;
        }
        return this.f10934j;
    }

    /* renamed from: a */
    public boolean m13743a(MotionEvent motionEvent) {
        IInfoWindowAction d = m13721d();
        if (d != null) {
            return d.mo13749a(motionEvent);
        }
        return false;
    }

    /* renamed from: e */
    public void m13719e() {
        IInfoWindowAction d = m13721d();
        if (d != null) {
            d.mo13745c_();
        }
    }

    /* renamed from: a */
    public void m13742a(BaseOverlayImp klVar) throws RemoteException {
        IInfoWindowAction d = m13721d();
        if (d != null) {
            d.mo13748a(klVar);
        }
    }

    /* renamed from: f */
    public Drawable m13718f() {
        if (this.f10932h == null) {
            try {
                this.f10932h = NinePatchTool.m15493a(this.f10927c, "infowindow_bg.9.png");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.f10932h;
    }
}
