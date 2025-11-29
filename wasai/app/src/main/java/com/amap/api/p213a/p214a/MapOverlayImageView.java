package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.util.Log;
import android.view.MotionEvent;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.Text;
import com.amap.api.maps.model.TextOptions;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.amap.api.p213a.p214a.RectPacker;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.IMarker;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import java.io.Serializable;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.amap.api.a.a.ls */
/* loaded from: classes.dex */
public final class MapOverlayImageView {

    /* renamed from: a */
    IAMapDelegate f10822a;

    /* renamed from: c */
    public GlShaderManager.C2015d f10824c;

    /* renamed from: k */
    private IPoint f10832k;

    /* renamed from: l */
    private BaseOverlayImp f10833l;

    /* renamed from: m */
    private IMarkerDelegate f10834m;

    /* renamed from: p */
    private FloatBuffer f10837p;

    /* renamed from: f */
    private List<IOverlayImageDelegate> f10827f = new ArrayList(500);

    /* renamed from: g */
    private List<OverlayTextureItem> f10828g = new ArrayList();

    /* renamed from: h */
    private List<IOverlayImageDelegate> f10829h = new ArrayList();

    /* renamed from: i */
    private C2212a f10830i = new C2212a();

    /* renamed from: j */
    private boolean f10831j = true;

    /* renamed from: s */
    private int[] f10840s = new int[1];

    /* renamed from: b */
    float[] f10823b = new float[180000];

    /* renamed from: d */
    int f10825d = 0;

    /* renamed from: e */
    int f10826e = 0;

    /* renamed from: t */
    private Runnable f10841t = new Runnable() { // from class: com.amap.api.a.a.ls.2
        @Override // java.lang.Runnable
        public void run() {
            synchronized (MapOverlayImageView.this.f10827f) {
                MapOverlayImageView.this.m13834k();
            }
        }
    };

    /* renamed from: n */
    private RectPacker f10835n = new RectPacker(512, 1024);

    /* renamed from: o */
    private NativeBufferAbstractPool f10836o = new NativeBufferAbstractPool();

    /* renamed from: q */
    private HandlerThread f10838q = new HandlerThread("AMapZindexSortThread");

    /* renamed from: r */
    private Handler f10839r = new Handler(this.f10838q.getLooper());

    public MapOverlayImageView(Context context, IAMapDelegate lmVar) {
        this.f10822a = lmVar;
        this.f10838q.start();
    }

    /* renamed from: a */
    public Marker m13852a(MarkerOptions markerOptions) throws RemoteException {
        Marker marker;
        if (markerOptions == null) {
            return null;
        }
        MarkerDelegateImp cpVar = new MarkerDelegateImp(markerOptions, this);
        synchronized (this.f10827f) {
            m13841d(cpVar);
            InfoCollectUtils.m15538a(this.f10827f.size());
            marker = new Marker(cpVar);
        }
        return marker;
    }

    /* renamed from: a */
    public ArrayList<Marker> m13849a(ArrayList<MarkerOptions> arrayList, boolean z) throws RemoteException {
        MarkerOptions markerOptions;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList<Marker> arrayList2 = new ArrayList<>();
        try {
            if (arrayList.size() != 1 || (markerOptions = arrayList.get(0)) == null) {
                final LatLngBounds.Builder builder = LatLngBounds.builder();
                for (int i = 0; i < arrayList.size(); i++) {
                    MarkerOptions markerOptions2 = arrayList.get(i);
                    if (arrayList.get(i) != null) {
                        arrayList2.add(m13852a(markerOptions2));
                        if (markerOptions2.getPosition() != null) {
                            builder.include(markerOptions2.getPosition());
                        }
                    }
                }
                if (z && arrayList2.size() > 0) {
                    this.f10822a.getMainHandler().postDelayed(new Runnable() { // from class: com.amap.api.a.a.ls.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                MapOverlayImageView.this.f10822a.mo13934a(CameraUpdateFactoryDelegate.m13824a(builder.build(), 50));
                            } catch (Throwable unused) {
                            }
                        }
                    }, 50L);
                }
            } else {
                arrayList2.add(m13852a(markerOptions));
                if (z && markerOptions.getPosition() != null) {
                    this.f10822a.mo13934a(CameraUpdateFactoryDelegate.m13825a(markerOptions.getPosition(), 18.0f));
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapDelegateImpGLSurfaceView", "addMarkers");
            th.printStackTrace();
            return arrayList2;
        }
    }

    /* renamed from: a */
    public Text m13851a(TextOptions textOptions) throws RemoteException {
        Text text;
        if (textOptions == null) {
            return null;
        }
        synchronized (this.f10827f) {
            TextDelegateImp cwVar = new TextDelegateImp(textOptions, this);
            m13841d(cwVar);
            text = new Text(cwVar);
        }
        return text;
    }

    /* renamed from: d */
    private void m13841d(IOverlayImageDelegate cjVar) {
        try {
            this.f10827f.add(cjVar);
            m13838g();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapOverlayImageView", "addMarker");
        }
    }

    /* renamed from: a */
    public boolean m13856a(IOverlayImageDelegate cjVar) {
        boolean remove;
        synchronized (this.f10827f) {
            if (this.f10834m != null && this.f10834m.getId().equals(cjVar.getId())) {
                this.f10834m = null;
            }
            m13846b(cjVar);
            remove = this.f10827f.remove(cjVar);
        }
        return remove;
    }

    /* renamed from: a */
    public void m13857a(IMarkerDelegate cgVar) {
        try {
            if (this.f10834m != null) {
                if (cgVar == null || !cgVar.getId().equals(this.f10834m.getId())) {
                    this.f10834m.mo15717b(false);
                } else {
                    return;
                }
            }
            if (this.f10827f.contains(cgVar)) {
                if (cgVar != null) {
                    cgVar.mo15717b(true);
                }
                this.f10834m = cgVar;
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapOverlayImageView", "set2Top");
        }
    }

    /* renamed from: a */
    public void m13863a() {
        this.f10834m = null;
    }

    /* renamed from: a */
    public void m13854a(BaseOverlayImp klVar) {
        if (this.f10832k == null) {
            this.f10832k = IPoint.obtain();
        }
        Rect l = klVar.mo13866l();
        this.f10832k = IPoint.obtain(l.left + (l.width() / 2), l.top);
        this.f10833l = klVar;
        try {
            this.f10822a.mo13940a(this.f10833l);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapOverlayImageView", "showInfoWindow");
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m13846b(IOverlayImageDelegate cjVar) {
        try {
            if (cjVar.isInfoWindowShown()) {
                this.f10822a.mo13900i();
                this.f10833l = null;
            } else if (this.f10833l != null && this.f10833l.getId().equals(cjVar.getId())) {
                this.f10833l = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m13834k() {
        try {
            Collections.sort(this.f10827f, this.f10830i);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapOverlayImageView", "changeOverlayIndex");
        }
    }

    /* renamed from: b */
    public void m13848b() {
        try {
            if (this.f10822a != null) {
                float mapPerPixelUnitLength = this.f10822a.getMapConfig().getMapPerPixelUnitLength();
                synchronized (this.f10827f) {
                    m13836i();
                    if (this.f10827f.size() != 0) {
                        this.f10829h.clear();
                        int size = this.f10827f.size();
                        for (int i = 0; i < size; i++) {
                            IOverlayImageDelegate cjVar = this.f10827f.get(i);
                            if (cjVar.isVisible() && !cjVar.mo15714e()) {
                                this.f10831j = cjVar.mo15725a();
                                if (cjVar.mo15709k() || cjVar.isInfoWindowShown()) {
                                    try {
                                        this.f10829h.add(cjVar);
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                }
                            }
                        }
                        if (this.f10834m != null && this.f10834m.isVisible()) {
                            this.f10829h.add(this.f10834m);
                        }
                        if (this.f10829h.size() > 0) {
                            int size2 = this.f10829h.size();
                            int i2 = 0;
                            int i3 = 0;
                            int i4 = 0;
                            int i5 = 0;
                            for (int i6 = 0; i6 < size2; i6++) {
                                IOverlayImageDelegate cjVar2 = this.f10829h.get(i6);
                                synchronized (cjVar2) {
                                    cjVar2.mo15723a(this.f10822a);
                                    if (i6 == 0) {
                                        i3 = cjVar2.mo15715d();
                                    } else {
                                        int d = cjVar2.mo15715d();
                                        if (d != i3) {
                                            m13861a(i3, i2, i4, i5);
                                            i3 = d;
                                            i2 = 0;
                                            i4 = 0;
                                            i5 = 0;
                                        }
                                    }
                                    cjVar2.mo15722a(this.f10822a, this.f10823b, i5, mapPerPixelUnitLength);
                                    int d2 = cjVar2.mo15715d();
                                    if (d2 != i3) {
                                        m13861a(i3, i2, i4, i5);
                                        i4 = i5;
                                        i3 = d2;
                                        i2 = 0;
                                        i5 = 0;
                                    }
                                    i5 += 36;
                                    i2++;
                                    if (i2 == 5000) {
                                        m13861a(i3, i2, i4, i5);
                                        i2 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                }
                            }
                            if (i2 > 0) {
                                m13861a(i3, i2, i4, i5);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m13861a(int i, int i2, int i3, int i4) {
        if (i2 != 0 && i != 0) {
            this.f10837p = this.f10836o.m15495c(i2 * 36);
            this.f10837p.put(this.f10823b, i3, i4);
            this.f10837p.flip();
            m13862a(i2);
            m13860a(i, i4, i2, this.f10837p, this.f10822a.getMapConfig());
            this.f10836o.m15498a();
        }
    }

    /* renamed from: a */
    private void m13862a(int i) {
        if (i > 5000) {
            i = GLMapStaticValue.TMC_REFRESH_TIMELIMIT;
        }
        if (this.f10825d == 0) {
            int[] iArr = new int[2];
            GLES20.glGenBuffers(2, iArr, 0);
            this.f10825d = iArr[0];
            this.f10826e = iArr[1];
            ShortBuffer b = this.f10836o.m15496b(30000);
            short[] sArr = new short[30000];
            for (int i2 = 0; i2 < 5000; i2++) {
                int i3 = i2 * 6;
                int i4 = i2 * 4;
                short s = (short) (i4 + 0);
                sArr[i3 + 0] = s;
                sArr[i3 + 1] = (short) (i4 + 1);
                short s2 = (short) (i4 + 2);
                sArr[i3 + 2] = s2;
                sArr[i3 + 3] = s;
                sArr[i3 + 4] = s2;
                sArr[i3 + 5] = (short) (i4 + 3);
            }
            b.put(sArr);
            b.flip();
            GLES20.glBindBuffer(34963, this.f10826e);
            GLES20.glBufferData(34963, 60000, b, 35044);
        }
        GLES20.glBindBuffer(34962, this.f10825d);
        GLES20.glBufferData(34962, i * 36 * 4, this.f10837p, 35044);
    }

    /* renamed from: l */
    private void m13833l() {
        IAMapDelegate lmVar;
        if (this.f10824c == null && (lmVar = this.f10822a) != null) {
            this.f10824c = (GlShaderManager.C2015d) lmVar.mo13884u(1);
        }
    }

    /* renamed from: a */
    private void m13860a(int i, int i2, int i3, FloatBuffer floatBuffer, MapConfig mapConfig) {
        if (i != 0 && floatBuffer != null && i3 != 0) {
            GlShaderManager.C2015d dVar = this.f10824c;
            if (dVar == null || dVar.m15678c()) {
                m13833l();
            }
            this.f10824c.m15685a();
            GLES20.glUniform1f(this.f10824c.f9242h, mapConfig.getSR());
            GLES20.glEnableVertexAttribArray(this.f10824c.f9239b);
            GLES20.glBindBuffer(34962, this.f10825d);
            GLES20.glVertexAttribPointer(this.f10824c.f9239b, 4, 5126, false, 36, 0);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glEnableVertexAttribArray(this.f10824c.f9240c);
            GLES20.glBindBuffer(34962, this.f10825d);
            GLES20.glVertexAttribPointer(this.f10824c.f9240c, 2, 5126, false, 36, 16);
            GLES20.glEnableVertexAttribArray(this.f10824c.f9241g);
            GLES20.glBindBuffer(34962, this.f10825d);
            GLES20.glVertexAttribPointer(this.f10824c.f9241g, 3, 5126, false, 36, 24);
            GLES20.glUniformMatrix4fv(this.f10824c.f9238a, 1, false, m13844c(), 0);
            GLES20.glBindBuffer(34963, this.f10826e);
            GLES20.glDrawElements(4, i3 * 6, 5123, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glBindBuffer(34963, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glDisableVertexAttribArray(this.f10824c.f9239b);
            GLES20.glDisableVertexAttribArray(this.f10824c.f9240c);
            GLES20.glDisable(3042);
            GLES20.glUseProgram(0);
        }
    }

    /* renamed from: a */
    public synchronized boolean m13859a(Bitmap bitmap, OverlayTextureItem dVar) {
        RectPacker.C2054c a = this.f10835n.m15304a(bitmap.getWidth() + 1, bitmap.getHeight() + 1, dVar.m15652j());
        if (a == null) {
            return false;
        }
        dVar.m15662b(a.f9490a / this.f10835n.m15305a());
        dVar.m15665a(a.f9491b / this.f10835n.m15302b());
        dVar.m15660c(((a.f9490a + a.f9492c) - 1) / this.f10835n.m15305a());
        dVar.m15658d(((a.f9491b + a.f9493d) - 1) / this.f10835n.m15302b());
        return true;
    }

    /* renamed from: c */
    public float[] m13844c() {
        IAMapDelegate lmVar = this.f10822a;
        if (lmVar != null) {
            return lmVar.mo13881w();
        }
        return new float[16];
    }

    /* renamed from: d */
    public IAMapDelegate m13842d() {
        return this.f10822a;
    }

    /* renamed from: e */
    public BaseOverlayImp m13840e() {
        return this.f10833l;
    }

    /* renamed from: a */
    public BaseOverlayImp m13858a(MotionEvent motionEvent) {
        synchronized (this.f10827f) {
            for (int size = this.f10827f.size() - 1; size >= 0; size--) {
                IOverlayImageDelegate cjVar = this.f10827f.get(size);
                if ((cjVar instanceof MarkerDelegateImp) && C2044en.m15428a(cjVar.mo15708l(), (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    this.f10833l = (MarkerDelegateImp) cjVar;
                    return this.f10833l;
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public boolean m13847b(MotionEvent motionEvent) throws RemoteException {
        boolean z;
        Rect l;
        boolean a;
        synchronized (this.f10827f) {
            z = false;
            int size = this.f10827f.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                IOverlayImageDelegate cjVar = this.f10827f.get(size);
                if ((cjVar instanceof MarkerDelegateImp) && cjVar.isVisible() && ((MarkerDelegateImp) cjVar).isClickable() && (a = C2044en.m15428a((l = cjVar.mo15708l()), (int) motionEvent.getX(), (int) motionEvent.getY()))) {
                    this.f10832k = IPoint.obtain(l.left + (l.width() / 2), l.top);
                    this.f10833l = (MarkerDelegateImp) cjVar;
                    z = a;
                    break;
                }
                size--;
            }
        }
        return z;
    }

    /* renamed from: f */
    public List<Marker> m13839f() {
        ArrayList arrayList;
        synchronized (this.f10827f) {
            arrayList = new ArrayList();
            for (IOverlayImageDelegate cjVar : this.f10827f) {
                if ((cjVar instanceof MarkerDelegateImp) && cjVar.mo15709k()) {
                    arrayList.add(new Marker((IMarker) cjVar));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public void m13838g() {
        Handler handler = this.f10839r;
        if (handler != null) {
            handler.removeCallbacks(this.f10841t);
            this.f10839r.postDelayed(this.f10841t, 10L);
        }
    }

    /* renamed from: c */
    public boolean m13843c(IOverlayImageDelegate cjVar) {
        boolean contains;
        synchronized (this.f10827f) {
            contains = this.f10827f.contains(cjVar);
        }
        return contains;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public int m13837h() {
        int size;
        synchronized (this.f10827f) {
            size = this.f10827f.size();
        }
        return size;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[Catch: all -> 0x0065, TRY_ENTER, TryCatch #1 {Throwable -> 0x0010, blocks: (B:4:0x0003, B:11:0x0013, B:12:0x001c, B:13:0x001d, B:15:0x0024, B:16:0x002a, B:18:0x0032, B:21:0x0046, B:22:0x0049, B:24:0x0050, B:26:0x005b, B:28:0x005f, B:29:0x0063), top: B:33:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13850a(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x0012
            java.lang.String r1 = r7.trim()     // Catch: Throwable -> 0x0010
            int r1 = r1.length()     // Catch: Throwable -> 0x0010
            if (r1 != 0) goto L_0x000e
            goto L_0x0012
        L_0x000e:
            r1 = 0
            goto L_0x0013
        L_0x0010:
            r7 = move-exception
            goto L_0x0068
        L_0x0012:
            r1 = 1
        L_0x0013:
            r2 = 0
            r6.f10833l = r2     // Catch: Throwable -> 0x0010
            r6.f10832k = r2     // Catch: Throwable -> 0x0010
            r6.f10834m = r2     // Catch: Throwable -> 0x0010
            java.util.List<com.amap.api.a.a.cj> r3 = r6.f10827f     // Catch: Throwable -> 0x0010
            monitor-enter(r3)     // Catch: Throwable -> 0x0010
            java.util.List<com.amap.api.a.a.cj> r4 = r6.f10829h     // Catch: all -> 0x0065
            r4.clear()     // Catch: all -> 0x0065
            if (r1 == 0) goto L_0x002a
            java.util.List<com.amap.api.a.a.cj> r7 = r6.f10827f     // Catch: all -> 0x0065
            r7.clear()     // Catch: all -> 0x0065
            goto L_0x0063
        L_0x002a:
            java.util.List<com.amap.api.a.a.cj> r1 = r6.f10827f     // Catch: all -> 0x0065
            int r1 = r1.size()     // Catch: all -> 0x0065
        L_0x0030:
            if (r0 >= r1) goto L_0x0049
            java.util.List<com.amap.api.a.a.cj> r4 = r6.f10827f     // Catch: all -> 0x0065
            java.lang.Object r4 = r4.get(r0)     // Catch: all -> 0x0065
            com.amap.api.a.a.cj r4 = (com.amap.api.p213a.p214a.IOverlayImageDelegate) r4     // Catch: all -> 0x0065
            java.lang.String r5 = r4.getId()     // Catch: all -> 0x0065
            boolean r5 = r7.equals(r5)     // Catch: all -> 0x0065
            if (r5 == 0) goto L_0x0046
            r2 = r4
            goto L_0x0049
        L_0x0046:
            int r0 = r0 + 1
            goto L_0x0030
        L_0x0049:
            java.util.List<com.amap.api.a.a.cj> r7 = r6.f10827f     // Catch: all -> 0x0065
            r7.clear()     // Catch: all -> 0x0065
            if (r2 == 0) goto L_0x0063
            java.util.List<com.amap.api.a.a.cj> r7 = r6.f10827f     // Catch: all -> 0x0065
            r7.add(r2)     // Catch: all -> 0x0065
            boolean r7 = r2.mo15714e()     // Catch: all -> 0x0065
            if (r7 == 0) goto L_0x0063
            boolean r7 = r2 instanceof com.amap.api.p213a.p214a.IMarkerDelegate     // Catch: all -> 0x0065
            if (r7 == 0) goto L_0x0063
            com.amap.api.a.a.cg r2 = (com.amap.api.p213a.p214a.IMarkerDelegate) r2     // Catch: all -> 0x0065
            r6.f10834m = r2     // Catch: all -> 0x0065
        L_0x0063:
            monitor-exit(r3)     // Catch: all -> 0x0065
            goto L_0x0072
        L_0x0065:
            r7 = move-exception
            monitor-exit(r3)     // Catch: all -> 0x0065
            throw r7     // Catch: Throwable -> 0x0010
        L_0x0068:
            java.lang.String r0 = "MapOverlayImageView"
            java.lang.String r1 = "clear"
            com.amap.api.p213a.p214a.SDKLogHandler.m14807c(r7, r0, r1)
            r7.printStackTrace()
        L_0x0072:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.MapOverlayImageView.m13850a(java.lang.String):void");
    }

    /* renamed from: a */
    public void m13855a(OverlayTextureItem dVar) {
        synchronized (this.f10828g) {
            if (dVar != null) {
                this.f10828g.add(dVar);
            }
        }
    }

    /* renamed from: i */
    public void m13836i() {
        synchronized (this.f10828g) {
            int e = this.f10822a.mo13910e();
            for (int i = 0; i < this.f10828g.size(); i++) {
                OverlayTextureItem dVar = this.f10828g.get(i);
                if (dVar != null) {
                    dVar.m15654h();
                    if (dVar.m15653i() <= 0) {
                        if (dVar.m15656f() == e) {
                            this.f10835n.m15303a(dVar.m15652j());
                        } else {
                            this.f10840s[0] = dVar.m15656f();
                            GLES20.glDeleteTextures(1, this.f10840s, 0);
                        }
                        if (this.f10822a != null) {
                            this.f10822a.mo13916c(dVar.m15652j());
                        }
                    }
                }
            }
            this.f10828g.clear();
        }
    }

    /* renamed from: j */
    public void m13835j() {
        try {
            for (IOverlayImageDelegate cjVar : this.f10827f) {
                if (cjVar != null) {
                    cjVar.destroy(false);
                }
            }
            m13850a((String) null);
            if (this.f10838q != null) {
                this.f10838q.quit();
            }
            this.f10839r = null;
            this.f10822a = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MapOverlayImageView", "destroy");
            th.printStackTrace();
            Log.d("amapApi", "MapOverlayImageView clear erro" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MapOverlayImageView.java */
    /* renamed from: com.amap.api.a.a.ls$a */
    /* loaded from: classes.dex */
    public static class C2212a implements Serializable, Comparator<Object> {
        C2212a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            IOverlayImageDelegate cjVar = (IOverlayImageDelegate) obj;
            IOverlayImageDelegate cjVar2 = (IOverlayImageDelegate) obj2;
            if (cjVar == null || cjVar2 == null) {
                return 0;
            }
            try {
                return Float.compare(cjVar.getZIndex(), cjVar2.getZIndex());
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "MapOverlayImageView", "compare");
                th.printStackTrace();
                return 0;
            }
        }
    }
}
