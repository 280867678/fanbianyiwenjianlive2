package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.TileOverlayOptions;
import com.amap.api.maps.model.TileProvider;
import com.amap.api.p213a.p214a.AbstractAsyncTask;
import com.amap.api.p213a.p214a.AbstractImageWorker;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.amap.api.p213a.p214a.ImageCache;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.ITileOverlay;
import com.autonavi.p231ae.gmap.GLMapState;
import com.zhihu.matisse.filter.Filter;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.amap.api.a.a.cx */
/* loaded from: classes.dex */
public class TileOverlayDelegateImp implements ITileOverlayDelegate {

    /* renamed from: h */
    private static int f9167h;

    /* renamed from: a */
    GlShaderManager.C2017f f9168a;

    /* renamed from: b */
    private TileOverlayView f9169b;

    /* renamed from: c */
    private TileProvider f9170c;

    /* renamed from: d */
    private Float f9171d;

    /* renamed from: e */
    private boolean f9172e;

    /* renamed from: f */
    private boolean f9173f;

    /* renamed from: g */
    private IAMapDelegate f9174g;

    /* renamed from: i */
    private int f9175i;

    /* renamed from: j */
    private int f9176j;

    /* renamed from: k */
    private int f9177k;

    /* renamed from: l */
    private AbstractImageFetcher f9178l;

    /* renamed from: m */
    private List<C2010a> f9179m = new ArrayList();

    /* renamed from: n */
    private boolean f9180n = false;

    /* renamed from: o */
    private C2011b f9181o = null;

    /* renamed from: p */
    private String f9182p;

    /* renamed from: q */
    private FloatBuffer f9183q;

    /* renamed from: b */
    private static String m15696b(String str) {
        f9167h++;
        return str + f9167h;
    }

    public TileOverlayDelegateImp(TileOverlayOptions tileOverlayOptions, TileOverlayView hVar, boolean z) {
        ImageCache.C2049a aVar;
        this.f9173f = false;
        this.f9175i = 256;
        this.f9176j = 256;
        this.f9177k = -1;
        this.f9182p = null;
        this.f9183q = null;
        this.f9169b = hVar;
        this.f9170c = tileOverlayOptions.getTileProvider();
        this.f9175i = this.f9170c.getTileWidth();
        this.f9176j = this.f9170c.getTileHeight();
        this.f9183q = C2044en.m15400a(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f});
        this.f9171d = Float.valueOf(tileOverlayOptions.getZIndex());
        this.f9172e = tileOverlayOptions.isVisible();
        this.f9173f = z;
        if (this.f9173f) {
            this.f9182p = "TileOverlay0";
        } else {
            this.f9182p = getId();
        }
        this.f9174g = this.f9169b.m14803a();
        this.f9177k = Integer.parseInt(this.f9182p.substring(11));
        try {
            if (z) {
                aVar = new ImageCache.C2049a(this.f9169b.m14792e(), this.f9182p, hVar.m14803a().getMapConfig().getMapLanguage());
            } else {
                aVar = new ImageCache.C2049a(this.f9169b.m14792e(), this.f9182p);
            }
            aVar.m15309a(tileOverlayOptions.getMemoryCacheEnabled());
            if (this.f9173f) {
                aVar.f9476i = false;
            }
            aVar.m15307b(tileOverlayOptions.getDiskCacheEnabled());
            aVar.m15312a(tileOverlayOptions.getMemCacheSize());
            aVar.m15311a(tileOverlayOptions.getDiskCacheSize());
            String diskCacheDir = tileOverlayOptions.getDiskCacheDir();
            if (diskCacheDir != null && !"".equals(diskCacheDir)) {
                aVar.m15310a(diskCacheDir);
            }
            this.f9178l = new AbstractImageFetcher(this.f9169b.m14792e(), this.f9175i, this.f9176j);
            this.f9178l.m15373a(this.f9170c);
            this.f9178l.m15361a(aVar);
            this.f9178l.m15363a(new AbstractImageWorker.AbstractC2047c() { // from class: com.amap.api.a.a.cx.1
                @Override // com.amap.api.p213a.p214a.AbstractImageWorker.AbstractC2047c
                /* renamed from: a */
                public void mo15336a() {
                    TileOverlayDelegateImp.this.f9174g.mo13886q();
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void remove() {
        this.f9169b.m14796b(this);
        this.f9174g.setRunLowFrame(false);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void destroy(boolean z) {
        m15692d();
        synchronized (this.f9179m) {
            int size = this.f9179m.size();
            for (int i = 0; i < size; i++) {
                this.f9179m.get(i).m15688b();
            }
            this.f9179m.clear();
        }
        AbstractImageFetcher eoVar = this.f9178l;
        if (eoVar != null) {
            eoVar.m15349c(z);
            this.f9178l.m15358a(true);
            this.f9178l.m15373a((TileProvider) null);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void clearTileCache() {
        AbstractImageFetcher eoVar = this.f9178l;
        if (eoVar != null) {
            eoVar.m15345f();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public String getId() {
        if (this.f9182p == null) {
            this.f9182p = m15696b("TileOverlay");
        }
        return this.f9182p;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void setZIndex(float f) {
        this.f9171d = Float.valueOf(f);
        this.f9169b.m14793d();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public float getZIndex() {
        return this.f9171d.floatValue();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public void setVisible(boolean z) {
        this.f9172e = z;
        this.f9174g.setRunLowFrame(false);
        if (z) {
            mo15700a(true);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public boolean isVisible() {
        return this.f9172e;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public boolean equalsRemote(ITileOverlay iTileOverlay) {
        return equals(iTileOverlay) || iTileOverlay.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.ITileOverlay
    public int hashCodeRemote() {
        return super.hashCode();
    }

    /* renamed from: a */
    private boolean m15705a(C2010a aVar) {
        int i = this.f9175i;
        int i2 = this.f9176j;
        int i3 = aVar.f9189e.x;
        int i4 = 1 << (20 - aVar.f9187c);
        int i5 = i2 * i4;
        int i6 = aVar.f9189e.y + i5;
        MapConfig mapConfig = this.f9174g.getMapConfig();
        int i7 = (i4 * i) + i3;
        int i8 = i6 - i5;
        float[] fArr = {i3 - mapConfig.getSX(), i6 - mapConfig.getSY(), 0.0f, i7 - mapConfig.getSX(), i6 - mapConfig.getSY(), 0.0f, i7 - mapConfig.getSX(), i8 - mapConfig.getSY(), 0.0f, i3 - mapConfig.getSX(), i8 - mapConfig.getSY(), 0.0f};
        if (aVar.f9192h == null) {
            aVar.f9192h = C2044en.m15400a(fArr);
        } else {
            aVar.f9192h = C2044en.m15399a(fArr, aVar.f9192h);
        }
        return true;
    }

    @Override // com.amap.api.p213a.p214a.ITileOverlayDelegate
    /* renamed from: a */
    public void mo15707a() {
        List<C2010a> list = this.f9179m;
        if (list != null) {
            synchronized (list) {
                if (this.f9179m.size() != 0) {
                    int size = this.f9179m.size();
                    for (int i = 0; i < size; i++) {
                        C2010a aVar = this.f9179m.get(i);
                        if (!aVar.f9191g) {
                            IPoint iPoint = aVar.f9189e;
                            if (!(aVar.f9193i == null || aVar.f9193i.isRecycled() || iPoint == null)) {
                                aVar.f9190f = C2044en.m15432a(aVar.f9193i);
                                if (aVar.f9190f != 0) {
                                    aVar.f9191g = true;
                                }
                                aVar.f9193i = null;
                            }
                        }
                        if (aVar.f9191g) {
                            m15705a(aVar);
                            m15706a(aVar.f9190f, aVar.f9192h, this.f9183q);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static ArrayList<C2010a> m15698b(IAMapDelegate lmVar, int i, int i2, int i3, int i4, TileOverlayView hVar, AbstractImageFetcher eoVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        IPoint iPoint;
        GLMapState c = lmVar.mo13919c();
        Rect rect = lmVar.getMapConfig().getGeoRectangle().getRect();
        IPoint obtain = IPoint.obtain();
        IPoint obtain2 = IPoint.obtain();
        obtain.x = rect.left;
        obtain.y = rect.top;
        int min = Math.min((int) Filter.MAX, obtain.x);
        int max = Math.max(0, obtain.x);
        int min2 = Math.min((int) Filter.MAX, obtain.y);
        int max2 = Math.max(0, obtain.y);
        obtain.x = rect.right;
        obtain.y = rect.top;
        int min3 = Math.min(min, obtain.x);
        int max3 = Math.max(max, obtain.x);
        int min4 = Math.min(min2, obtain.y);
        int max4 = Math.max(max2, obtain.y);
        obtain.x = rect.left;
        obtain.y = rect.bottom;
        int min5 = Math.min(min3, obtain.x);
        int max5 = Math.max(max3, obtain.x);
        int min6 = Math.min(min4, obtain.y);
        int max6 = Math.max(max4, obtain.y);
        obtain.x = rect.right;
        obtain.y = rect.bottom;
        int min7 = Math.min(min5, obtain.x);
        int max7 = Math.max(max5, obtain.x);
        int min8 = Math.min(min6, obtain.y);
        int max8 = Math.max(max6, obtain.y);
        int i12 = 20 - i;
        int i13 = 1 << i12;
        int i14 = min7 - (i13 * i2);
        int i15 = min8 - (i13 * i3);
        c.getMapGeoCenter(obtain2);
        int i16 = (obtain2.x >> i12) / i2;
        int i17 = (obtain2.y >> i12) / i3;
        C2010a aVar = new C2010a(i16, i17, i, i4, lmVar, hVar, eoVar);
        aVar.f9189e = IPoint.obtain((i16 << i12) * i2, (i17 << i12) * i3);
        obtain.recycle();
        obtain2.recycle();
        ArrayList<C2010a> arrayList = new ArrayList<>();
        arrayList.add(aVar);
        int i18 = 1;
        while (true) {
            int i19 = i16 - i18;
            int i20 = i19;
            boolean z = false;
            while (true) {
                i5 = i16 + i18;
                if (i20 > i5) {
                    break;
                }
                int i21 = i17 + i18;
                int i22 = (i20 << i12) * i2;
                IPoint iPoint2 = new IPoint(i22, (i21 << i12) * i3);
                if (iPoint2.x >= max7 || iPoint2.x <= i14) {
                    i19 = i19;
                    i9 = i20;
                    i10 = i22;
                    i8 = i15;
                    i11 = max8;
                } else if (iPoint2.y < max8) {
                    if (iPoint2.y > i15) {
                        if (!z) {
                            z = true;
                        }
                        i16 = i16;
                        i19 = i19;
                        i11 = max8;
                        i9 = i20;
                        i10 = i22;
                        i8 = i15;
                        C2010a aVar2 = new C2010a(i20, i21, i, i4, lmVar, hVar, eoVar);
                        aVar2.f9189e = iPoint2;
                        arrayList.add(aVar2);
                    } else {
                        i16 = i16;
                        i19 = i19;
                        i9 = i20;
                        z = z;
                        i8 = i15;
                        i11 = max8;
                        i10 = i22;
                    }
                    int i23 = i17 - i18;
                    iPoint = new IPoint(i10, (i23 << i12) * i3);
                    if (iPoint.x < max7 || iPoint.x <= i14 || iPoint.y >= i11) {
                        z = z;
                        i15 = i8;
                    } else if (iPoint.y > i8) {
                        if (!z) {
                            z = true;
                        }
                        i15 = i8;
                        C2010a aVar3 = new C2010a(i9, i23, i, i4, lmVar, hVar, eoVar);
                        aVar3.f9189e = iPoint;
                        arrayList.add(aVar3);
                    } else {
                        z = z;
                        i15 = i8;
                    }
                    i20 = i9 + 1;
                    max8 = i11;
                } else {
                    i19 = i19;
                    i9 = i20;
                    i11 = max8;
                    i10 = i22;
                    i8 = i15;
                }
                i16 = i16;
                z = z;
                int i232 = i17 - i18;
                iPoint = new IPoint(i10, (i232 << i12) * i3);
                if (iPoint.x < max7) {
                }
                z = z;
                i15 = i8;
                i20 = i9 + 1;
                max8 = i11;
            }
            int i24 = (i17 + i18) - 1;
            while (i24 > i17 - i18) {
                int i25 = (i24 << i12) * i3;
                IPoint iPoint3 = new IPoint((i5 << i12) * i2, i25);
                if (iPoint3.x >= max7 || iPoint3.x <= i14 || iPoint3.y >= max8 || iPoint3.y <= i15) {
                    i18 = i18;
                    i6 = i24;
                    i7 = i25;
                    i5 = i5;
                    z = z;
                } else {
                    if (!z) {
                        z = true;
                    }
                    i18 = i18;
                    i7 = i25;
                    i6 = i24;
                    i5 = i5;
                    C2010a aVar4 = new C2010a(i5, i24, i, i4, lmVar, hVar, eoVar);
                    aVar4.f9189e = iPoint3;
                    arrayList.add(aVar4);
                }
                IPoint iPoint4 = new IPoint((i19 << i12) * i2, i7);
                if (iPoint4.x < max7 && iPoint4.x > i14 && iPoint4.y < max8 && iPoint4.y > i15) {
                    if (!z) {
                        z = true;
                    }
                    C2010a aVar5 = new C2010a(i19, i6, i, i4, lmVar, hVar, eoVar);
                    aVar5.f9189e = iPoint4;
                    arrayList.add(aVar5);
                }
                i24 = i6 - 1;
            }
            if (!z) {
                return arrayList;
            }
            i18++;
            max8 = max8;
            i15 = i15;
            i16 = i16;
        }
    }

    /* renamed from: b */
    public void m15699b() {
        List<C2010a> list = this.f9179m;
        if (list != null) {
            synchronized (list) {
                this.f9179m.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m15697b(IAMapDelegate lmVar, List<C2010a> list, int i, boolean z, List<C2010a> list2, boolean z2, TileOverlayView hVar, AbstractImageFetcher eoVar) {
        int size;
        if (list == null || list2 == null) {
            return false;
        }
        synchronized (list2) {
            Iterator<C2010a> it2 = list2.iterator();
            while (true) {
                boolean z3 = true;
                if (!it2.hasNext()) {
                    break;
                }
                C2010a next = it2.next();
                Iterator<C2010a> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z3 = false;
                        break;
                    }
                    C2010a next2 = it3.next();
                    if (next.equals(next2) && next.f9191g) {
                        next2.f9191g = next.f9191g;
                        next2.f9190f = next.f9190f;
                        break;
                    }
                }
                if (!z3) {
                    next.m15688b();
                }
            }
            list2.clear();
        }
        if (i > ((int) lmVar.getMaxZoomLevel()) || i < ((int) lmVar.getMinZoomLevel()) || (size = list.size()) <= 0) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            C2010a aVar = list.get(i2);
            if (aVar != null) {
                if (z2) {
                    if (hVar.m14803a().getMapConfig().getMapLanguage().equals("zh_cn")) {
                        if (MapsInitializer.isLoadWorldGridMap()) {
                            if (aVar.f9187c >= 7) {
                                if (RegionUtil.m15470a(aVar.f9185a, aVar.f9186b, aVar.f9187c)) {
                                }
                            }
                        }
                    } else if (!MapsInitializer.isLoadWorldGridMap() && aVar.f9187c >= 7 && !RegionUtil.m15470a(aVar.f9185a, aVar.f9186b, aVar.f9187c)) {
                    }
                }
                list2.add(aVar);
                if (!aVar.f9191g && eoVar != null) {
                    eoVar.m15357a(z, aVar);
                }
            }
        }
        return true;
    }

    @Override // com.amap.api.p213a.p214a.ITileOverlayDelegate
    /* renamed from: a */
    public void mo15700a(boolean z) {
        if (!this.f9180n) {
            m15692d();
            m15693c(z);
        }
    }

    /* renamed from: d */
    private void m15692d() {
        C2011b bVar = this.f9181o;
        if (bVar != null && bVar.m15597a() == AbstractAsyncTask.EnumC2031e.RUNNING) {
            this.f9181o.m15593a(true);
        }
    }

    /* renamed from: c */
    private void m15693c(boolean z) {
        this.f9181o = new C2011b(z, this.f9174g, this.f9175i, this.f9176j, this.f9177k, this.f9179m, this.f9173f, this.f9169b, this.f9178l);
        this.f9181o.m15585c((Object[]) new Void[0]);
    }

    /* renamed from: c */
    public void m15694c() {
        m15692d();
        synchronized (this.f9179m) {
            int size = this.f9179m.size();
            for (int i = 0; i < size; i++) {
                this.f9179m.get(i).m15688b();
            }
            this.f9179m.clear();
        }
    }

    @Override // com.amap.api.p213a.p214a.ITileOverlayDelegate
    /* renamed from: b */
    public void mo15695b(boolean z) {
        if (this.f9180n != z) {
            this.f9180n = z;
            AbstractImageFetcher eoVar = this.f9178l;
            if (eoVar != null) {
                eoVar.m15358a(z);
            }
        }
    }

    /* renamed from: a */
    public void m15701a(String str) {
        m15692d();
        m15699b();
        AbstractImageFetcher eoVar = this.f9178l;
        if (eoVar != null) {
            eoVar.m15358a(true);
            this.f9178l.m15359a(str);
            this.f9178l.m15358a(false);
        }
        m15693c(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TileOverlayDelegateImp.java */
    /* renamed from: com.amap.api.a.a.cx$b */
    /* loaded from: classes.dex */
    public static class C2011b extends AbstractAsyncTask<Void, Void, List<C2010a>> {

        /* renamed from: d */
        private int f9199d;

        /* renamed from: e */
        private boolean f9200e;

        /* renamed from: f */
        private int f9201f;

        /* renamed from: g */
        private int f9202g;

        /* renamed from: h */
        private int f9203h;

        /* renamed from: i */
        private WeakReference<IAMapDelegate> f9204i;

        /* renamed from: j */
        private List<C2010a> f9205j;

        /* renamed from: k */
        private boolean f9206k;

        /* renamed from: l */
        private WeakReference<TileOverlayView> f9207l;

        /* renamed from: m */
        private WeakReference<AbstractImageFetcher> f9208m;

        public C2011b(boolean z, IAMapDelegate lmVar, int i, int i2, int i3, List<C2010a> list, boolean z2, TileOverlayView hVar, AbstractImageFetcher eoVar) {
            this.f9201f = 256;
            this.f9202g = 256;
            this.f9203h = 0;
            this.f9200e = z;
            this.f9204i = new WeakReference<>(lmVar);
            this.f9201f = i;
            this.f9202g = i2;
            this.f9203h = i3;
            this.f9205j = list;
            this.f9206k = z2;
            this.f9207l = new WeakReference<>(hVar);
            this.f9208m = new WeakReference<>(eoVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public List<C2010a> mo15338a(Void... voidArr) {
            try {
                IAMapDelegate lmVar = this.f9204i.get();
                if (lmVar == null) {
                    return null;
                }
                int mapWidth = lmVar.getMapWidth();
                int mapHeight = lmVar.getMapHeight();
                this.f9199d = (int) lmVar.mo13905g();
                if (mapWidth > 0 && mapHeight > 0) {
                    return TileOverlayDelegateImp.m15698b(lmVar, this.f9199d, this.f9201f, this.f9202g, this.f9203h, this.f9207l.get(), this.f9208m.get());
                }
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15343a(List<C2010a> list) {
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        TileOverlayDelegateImp.m15697b(this.f9204i.get(), list, this.f9199d, this.f9200e, this.f9205j, this.f9206k, this.f9207l.get(), this.f9208m.get());
                        list.clear();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* compiled from: TileOverlayDelegateImp.java */
    /* renamed from: com.amap.api.a.a.cx$a */
    /* loaded from: classes.dex */
    public static class C2010a implements Cloneable {

        /* renamed from: a */
        public int f9185a;

        /* renamed from: b */
        public int f9186b;

        /* renamed from: c */
        public int f9187c;

        /* renamed from: d */
        public int f9188d;

        /* renamed from: e */
        public IPoint f9189e;

        /* renamed from: f */
        public int f9190f;

        /* renamed from: g */
        public boolean f9191g;

        /* renamed from: h */
        public FloatBuffer f9192h;

        /* renamed from: i */
        public Bitmap f9193i;

        /* renamed from: j */
        public AbstractImageWorker.C2045a f9194j;

        /* renamed from: k */
        public int f9195k;

        /* renamed from: l */
        private IAMapDelegate f9196l;

        /* renamed from: m */
        private TileOverlayView f9197m;

        /* renamed from: n */
        private AbstractImageFetcher f9198n;

        public C2010a(int i, int i2, int i3, int i4, IAMapDelegate lmVar, TileOverlayView hVar, AbstractImageFetcher eoVar) {
            this.f9190f = 0;
            this.f9191g = false;
            this.f9192h = null;
            this.f9193i = null;
            this.f9194j = null;
            this.f9195k = 0;
            this.f9185a = i;
            this.f9186b = i2;
            this.f9187c = i3;
            this.f9188d = i4;
            this.f9196l = lmVar;
            this.f9197m = hVar;
            this.f9198n = eoVar;
        }

        public C2010a(C2010a aVar) {
            this.f9190f = 0;
            this.f9191g = false;
            this.f9192h = null;
            this.f9193i = null;
            this.f9194j = null;
            this.f9195k = 0;
            this.f9185a = aVar.f9185a;
            this.f9186b = aVar.f9186b;
            this.f9187c = aVar.f9187c;
            this.f9188d = aVar.f9188d;
            this.f9189e = aVar.f9189e;
            this.f9192h = aVar.f9192h;
            this.f9195k = 0;
            this.f9197m = aVar.f9197m;
            this.f9196l = aVar.f9196l;
            this.f9198n = aVar.f9198n;
        }

        /* renamed from: a */
        public C2010a clone() {
            try {
                C2010a aVar = (C2010a) super.clone();
                aVar.f9185a = this.f9185a;
                aVar.f9186b = this.f9186b;
                aVar.f9187c = this.f9187c;
                aVar.f9188d = this.f9188d;
                aVar.f9189e = (IPoint) this.f9189e.clone();
                aVar.f9192h = this.f9192h.asReadOnlyBuffer();
                this.f9195k = 0;
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
            }
            return new C2010a(this);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2010a)) {
                return false;
            }
            C2010a aVar = (C2010a) obj;
            return this.f9185a == aVar.f9185a && this.f9186b == aVar.f9186b && this.f9187c == aVar.f9187c && this.f9188d == aVar.f9188d;
        }

        public int hashCode() {
            return (this.f9185a * 7) + (this.f9186b * 11) + (this.f9187c * 13) + this.f9188d;
        }

        public String toString() {
            return this.f9185a + "-" + this.f9186b + "-" + this.f9187c + "-" + this.f9188d;
        }

        /* renamed from: a */
        public synchronized void m15689a(Bitmap bitmap) {
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    this.f9194j = null;
                    this.f9193i = bitmap;
                    this.f9196l.setRunLowFrame(false);
                }
            }
            if (this.f9195k < 3) {
                this.f9195k++;
                if (this.f9198n != null) {
                    this.f9198n.m15357a(true, this);
                }
            }
        }

        /* renamed from: b */
        public void m15688b() {
            try {
                AbstractImageWorker.m15364a(this);
                if (this.f9191g) {
                    this.f9197m.m14802a(this.f9190f);
                }
                this.f9191g = false;
                this.f9190f = 0;
                if (this.f9193i != null && !this.f9193i.isRecycled()) {
                    this.f9193i.recycle();
                }
                this.f9193i = null;
                if (this.f9192h != null) {
                    this.f9192h.clear();
                }
                this.f9192h = null;
                this.f9194j = null;
                this.f9195k = 0;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    private void m15691e() {
        TileOverlayView hVar = this.f9169b;
        if (hVar != null && hVar.m14803a() != null) {
            this.f9168a = (GlShaderManager.C2017f) this.f9169b.m14803a().mo13884u(0);
        }
    }

    /* renamed from: a */
    private void m15706a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (floatBuffer != null && floatBuffer2 != null && i != 0) {
            GlShaderManager.C2017f fVar = this.f9168a;
            if (fVar == null || fVar.m15678c()) {
                m15691e();
            }
            this.f9168a.m15685a();
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            GLES20.glBlendColor(1.0f, 1.0f, 1.0f, 1.0f);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glEnableVertexAttribArray(this.f9168a.f9247b);
            GLES20.glVertexAttribPointer(this.f9168a.f9247b, 3, 5126, false, 12, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f9168a.f9248c);
            GLES20.glVertexAttribPointer(this.f9168a.f9248c, 2, 5126, false, 8, (Buffer) floatBuffer2);
            GLES20.glUniformMatrix4fv(this.f9168a.f9246a, 1, false, this.f9169b.m14790g(), 0);
            GLES20.glDrawArrays(6, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f9168a.f9247b);
            GLES20.glDisableVertexAttribArray(this.f9168a.f9248c);
            GLES20.glBindTexture(3553, 0);
            GLES20.glUseProgram(0);
            GLES20.glDisable(3042);
        }
    }
}
