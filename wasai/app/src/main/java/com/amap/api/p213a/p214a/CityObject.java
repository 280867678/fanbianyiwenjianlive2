package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.p213a.p214a.FileCopy;
import com.amap.api.p213a.p214a.IDownloadListener;
import java.io.File;

/* renamed from: com.amap.api.a.a.ag */
/* loaded from: classes.dex */
public class CityObject extends OfflineMapCity implements TaskItem, IDownloadItem {

    /* renamed from: o */
    public static final Parcelable.Creator<CityObject> f8611o = new Parcelable.Creator<CityObject>() { // from class: com.amap.api.a.a.ag.2
        /* renamed from: a */
        public CityObject createFromParcel(Parcel parcel) {
            return new CityObject(parcel);
        }

        /* renamed from: a */
        public CityObject[] newArray(int i) {
            return new CityObject[i];
        }
    };

    /* renamed from: a */
    public final AbstractCityStateImp f8612a;

    /* renamed from: b */
    public final AbstractCityStateImp f8613b;

    /* renamed from: c */
    public final AbstractCityStateImp f8614c;

    /* renamed from: d */
    public final AbstractCityStateImp f8615d;

    /* renamed from: e */
    public final AbstractCityStateImp f8616e;

    /* renamed from: f */
    public final AbstractCityStateImp f8617f;

    /* renamed from: g */
    public final AbstractCityStateImp f8618g;

    /* renamed from: h */
    public final AbstractCityStateImp f8619h;

    /* renamed from: i */
    public final AbstractCityStateImp f8620i;

    /* renamed from: j */
    public final AbstractCityStateImp f8621j;

    /* renamed from: k */
    public final AbstractCityStateImp f8622k;

    /* renamed from: l */
    AbstractCityStateImp f8623l;

    /* renamed from: m */
    Context f8624m;

    /* renamed from: n */
    boolean f8625n;

    /* renamed from: p */
    private String f8626p;

    /* renamed from: q */
    private String f8627q;

    /* renamed from: r */
    private long f8628r;

    @Override // com.amap.api.maps.offlinemap.OfflineMapCity, com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public void m16178a(String str) {
        this.f8627q = str;
    }

    /* renamed from: a */
    public String m16184a() {
        return this.f8627q;
    }

    @Override // com.amap.api.p213a.p214a.TaskItem
    /* renamed from: b */
    public String mo16073b() {
        return getUrl();
    }

    public CityObject(Context context, OfflineMapCity offlineMapCity) {
        this(context, offlineMapCity.getState());
        setCity(offlineMapCity.getCity());
        setUrl(offlineMapCity.getUrl());
        setState(offlineMapCity.getState());
        setCompleteCode(offlineMapCity.getcompleteCode());
        setAdcode(offlineMapCity.getAdcode());
        setVersion(offlineMapCity.getVersion());
        setSize(offlineMapCity.getSize());
        setCode(offlineMapCity.getCode());
        setJianpin(offlineMapCity.getJianpin());
        setPinyin(offlineMapCity.getPinyin());
        m16165t();
    }

    public CityObject(Context context, int i) {
        this.f8612a = new DefaultStateAbstract(6, this);
        this.f8613b = new WaitingStateAbstractAbstract(2, this);
        this.f8614c = new LoadingStateAbstractAbstract(0, this);
        this.f8615d = new PauseStateAbstractAbstract(3, this);
        this.f8616e = new UnzipStateAbstract(1, this);
        this.f8617f = new CompleteStateAbstractAbstract(4, this);
        this.f8618g = new NewVersionStateAbstractAbstract(7, this);
        this.f8619h = new ErrorStateAbstractAbstract(-1, this);
        this.f8620i = new ErrorStateAbstractAbstract(101, this);
        this.f8621j = new ErrorStateAbstractAbstract(102, this);
        this.f8622k = new ErrorStateAbstractAbstract(103, this);
        this.f8626p = null;
        this.f8627q = "";
        this.f8625n = false;
        this.f8628r = 0L;
        this.f8624m = context;
        m16183a(i);
    }

    /* renamed from: a */
    public void m16183a(int i) {
        switch (i) {
            case -1:
                this.f8623l = this.f8619h;
                break;
            case 0:
                this.f8623l = this.f8614c;
                break;
            case 1:
                this.f8623l = this.f8616e;
                break;
            case 2:
                this.f8623l = this.f8613b;
                break;
            case 3:
                this.f8623l = this.f8615d;
                break;
            case 4:
                this.f8623l = this.f8617f;
                break;
            default:
                switch (i) {
                    case 6:
                        this.f8623l = this.f8612a;
                        break;
                    case 7:
                        this.f8623l = this.f8618g;
                        break;
                    default:
                        switch (i) {
                            case 101:
                                this.f8623l = this.f8620i;
                                break;
                            case 102:
                                this.f8623l = this.f8621j;
                                break;
                            case 103:
                                this.f8623l = this.f8622k;
                                break;
                            default:
                                if (i < 0) {
                                    this.f8623l = this.f8619h;
                                    break;
                                }
                                break;
                        }
                }
        }
        setState(i);
    }

    /* renamed from: a */
    public void m16180a(AbstractCityStateImp blVar) {
        this.f8623l = blVar;
        setState(blVar.m15944b());
    }

    /* renamed from: c */
    public AbstractCityStateImp m16176c() {
        return this.f8623l;
    }

    /* renamed from: d */
    public void m16175d() {
        OfflineDownloadManager a = OfflineDownloadManager.m16157a(this.f8624m);
        if (a != null) {
            a.m16141c(this);
        }
    }

    /* renamed from: e */
    public void m16174e() {
        OfflineDownloadManager a = OfflineDownloadManager.m16157a(this.f8624m);
        if (a != null) {
            a.m16133e(this);
            m16175d();
        }
    }

    /* renamed from: f */
    public void m16173f() {
        Utility.m15975a("CityOperation current State==>" + m16176c().m15944b());
        if (this.f8623l.equals(this.f8615d)) {
            this.f8623l.mo15941d();
        } else if (this.f8623l.equals(this.f8614c)) {
            this.f8623l.mo15937e();
        } else if (this.f8623l.equals(this.f8618g) || this.f8623l.equals(this.f8619h)) {
            m16168k();
            this.f8625n = true;
        } else if (this.f8623l.equals(this.f8621j) || this.f8623l.equals(this.f8620i) || this.f8623l.m15945a(this.f8622k)) {
            this.f8623l.mo15938c();
        } else {
            m16176c().mo15936h();
        }
    }

    /* renamed from: g */
    public void m16172g() {
        this.f8623l.mo15937e();
    }

    /* renamed from: h */
    public void m16171h() {
        this.f8623l.mo15939a(this.f8622k.m15944b());
    }

    /* renamed from: i */
    public void m16170i() {
        this.f8623l.mo15946a();
        if (this.f8625n) {
            this.f8623l.mo15936h();
        }
        this.f8625n = false;
    }

    /* renamed from: j */
    public void m16169j() {
        this.f8623l.equals(this.f8617f);
        this.f8623l.mo15942f();
    }

    /* renamed from: k */
    public void m16168k() {
        OfflineDownloadManager a = OfflineDownloadManager.m16157a(this.f8624m);
        if (a != null) {
            a.m16156a(this);
        }
    }

    /* renamed from: l */
    public void m16167l() {
        OfflineDownloadManager a = OfflineDownloadManager.m16157a(this.f8624m);
        if (a != null) {
            a.m16145b(this);
        }
    }

    /* renamed from: m */
    public void m16166m() {
        OfflineDownloadManager a = OfflineDownloadManager.m16157a(this.f8624m);
        if (a != null) {
            a.m16137d(this);
        }
    }

    @Override // com.amap.api.p213a.p214a.IDownloadListener
    /* renamed from: n */
    public void mo15949n() {
        this.f8628r = 0L;
        if (!this.f8623l.equals(this.f8613b)) {
            Utility.m15975a("state must be waiting when download onStart");
        }
        this.f8623l.mo15938c();
    }

    @Override // com.amap.api.p213a.p214a.IDownloadListener
    /* renamed from: a */
    public void mo15951a(long j, long j2) {
        int i = (int) ((j2 * 100) / j);
        if (i != getcompleteCode()) {
            setCompleteCode(i);
            m16175d();
        }
    }

    @Override // com.amap.api.p213a.p214a.IDownloadListener
    /* renamed from: o */
    public void mo15948o() {
        if (!this.f8623l.equals(this.f8614c)) {
            Utility.m15975a("state must be Loading when download onFinish");
        }
        this.f8623l.mo15940g();
    }

    @Override // com.amap.api.p213a.p214a.IDownloadListener
    /* renamed from: a */
    public void mo15950a(IDownloadListener.EnumC2001a aVar) {
        int i;
        switch (aVar) {
            case amap_exception:
                i = this.f8621j.m15944b();
                break;
            case file_io_exception:
                i = this.f8622k.m15944b();
                break;
            case network_exception:
                i = this.f8620i.m15944b();
                break;
            default:
                i = 6;
                break;
        }
        if (this.f8623l.equals(this.f8614c) || this.f8623l.equals(this.f8613b)) {
            this.f8623l.mo15939a(i);
        }
    }

    @Override // com.amap.api.p213a.p214a.IDownloadListener
    /* renamed from: p */
    public void mo15947p() {
        m16174e();
    }

    @Override // com.amap.api.p213a.p214a.IUnZipListener
    /* renamed from: q */
    public void mo16020q() {
        this.f8628r = 0L;
        setCompleteCode(0);
        this.f8623l.equals(this.f8616e);
        this.f8623l.mo15938c();
    }

    @Override // com.amap.api.p213a.p214a.IUnZipListener
    /* renamed from: r */
    public void mo16019r() {
        this.f8623l.equals(this.f8616e);
        this.f8623l.mo15939a(this.f8619h.m15944b());
    }

    @Override // com.amap.api.p213a.p214a.IUnZipListener
    /* renamed from: a */
    public void mo16022a(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f8628r > 500) {
            int i = (int) j;
            if (i > getcompleteCode()) {
                setCompleteCode(i);
                m16175d();
            }
            this.f8628r = currentTimeMillis;
        }
    }

    @Override // com.amap.api.p213a.p214a.IUnZipListener
    /* renamed from: b */
    public void mo16021b(String str) {
        this.f8623l.equals(this.f8616e);
        this.f8627q = str;
        String u = m16164u();
        String v = m16163v();
        if (TextUtils.isEmpty(u) || TextUtils.isEmpty(v)) {
            mo16019r();
            return;
        }
        File file = new File(v + "/");
        File file2 = new File(C2044en.m15434a(this.f8624m) + File.separator + "map/");
        File file3 = new File(C2044en.m15434a(this.f8624m));
        if (!file3.exists() && !file3.mkdir()) {
            return;
        }
        if (file2.exists() || file2.mkdir()) {
            m16179a(file, file2, u);
        }
    }

    @Override // com.amap.api.p213a.p214a.IUnZipListener
    /* renamed from: s */
    public void mo16018s() {
        m16174e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public void m16165t() {
        String str = OfflineDownloadManager.f8633a;
        String c = Utility.m15965c(getUrl());
        if (c != null) {
            this.f8626p = str + c + ".zip.tmp";
            return;
        }
        this.f8626p = str + getPinyin() + ".zip.tmp";
    }

    /* renamed from: u */
    public String m16164u() {
        if (TextUtils.isEmpty(this.f8626p)) {
            return null;
        }
        String str = this.f8626p;
        return str.substring(0, str.lastIndexOf("."));
    }

    /* renamed from: v */
    public String m16163v() {
        if (TextUtils.isEmpty(this.f8626p)) {
            return null;
        }
        String u = m16164u();
        return u.substring(0, u.lastIndexOf(46));
    }

    /* renamed from: a */
    private void m16179a(final File file, File file2, final String str) {
        new FileCopy().m16027a(file, file2, -1L, Utility.m15976a(file), new FileCopy.AbstractC1994a() { // from class: com.amap.api.a.a.ag.1
            @Override // com.amap.api.p213a.p214a.FileCopy.AbstractC1994a
            /* renamed from: a */
            public void mo16026a(String str2, String str3) {
            }

            @Override // com.amap.api.p213a.p214a.FileCopy.AbstractC1994a
            /* renamed from: a */
            public void mo16025a(String str2, String str3, float f) {
                int i = (int) ((f * 0.39d) + 60.0d);
                if (i - CityObject.this.getcompleteCode() > 0 && System.currentTimeMillis() - CityObject.this.f8628r > 1000) {
                    CityObject.this.setCompleteCode(i);
                    CityObject.this.f8628r = System.currentTimeMillis();
                }
            }

            @Override // com.amap.api.p213a.p214a.FileCopy.AbstractC1994a
            /* renamed from: b */
            public void mo16023b(String str2, String str3) {
                try {
                    if (new File(str).delete()) {
                        Utility.m15970b(file);
                        CityObject.this.setCompleteCode(100);
                        CityObject.this.f8623l.mo15940g();
                    }
                } catch (Exception unused) {
                    CityObject.this.f8623l.mo15939a(CityObject.this.f8622k.m15944b());
                }
            }

            @Override // com.amap.api.p213a.p214a.FileCopy.AbstractC1994a
            /* renamed from: a */
            public void mo16024a(String str2, String str3, int i) {
                CityObject.this.f8623l.mo15939a(CityObject.this.f8622k.m15944b());
            }
        });
    }

    /* renamed from: w */
    public boolean m16162w() {
        return ((double) Utility.m15978a()) < (((double) getSize()) * 2.5d) - ((double) (((long) getcompleteCode()) * getSize())) ? false : false;
    }

    /* renamed from: x */
    public UpdateItem m16161x() {
        setState(this.f8623l.m15944b());
        UpdateItem arVar = new UpdateItem(this, this.f8624m);
        arVar.m16063a(m16184a());
        Utility.m15975a("vMapFileNames: " + m16184a());
        return arVar;
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapCity, com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f8627q);
    }

    public CityObject(Parcel parcel) {
        super(parcel);
        this.f8612a = new DefaultStateAbstract(6, this);
        this.f8613b = new WaitingStateAbstractAbstract(2, this);
        this.f8614c = new LoadingStateAbstractAbstract(0, this);
        this.f8615d = new PauseStateAbstractAbstract(3, this);
        this.f8616e = new UnzipStateAbstract(1, this);
        this.f8617f = new CompleteStateAbstractAbstract(4, this);
        this.f8618g = new NewVersionStateAbstractAbstract(7, this);
        this.f8619h = new ErrorStateAbstractAbstract(-1, this);
        this.f8620i = new ErrorStateAbstractAbstract(101, this);
        this.f8621j = new ErrorStateAbstractAbstract(102, this);
        this.f8622k = new ErrorStateAbstractAbstract(103, this);
        this.f8626p = null;
        this.f8627q = "";
        this.f8625n = false;
        this.f8628r = 0L;
        this.f8627q = parcel.readString();
    }

    @Override // com.amap.api.p213a.p214a.IDownloadItem
    /* renamed from: y */
    public boolean mo15953y() {
        return m16162w();
    }

    @Override // com.amap.api.p213a.p214a.IDownloadItem
    /* renamed from: z */
    public String mo15952z() {
        StringBuffer stringBuffer = new StringBuffer();
        String c = Utility.m15965c(getUrl());
        if (c != null) {
            stringBuffer.append(c);
        } else {
            stringBuffer.append(getPinyin());
        }
        stringBuffer.append(".zip");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.p213a.p214a.IDownloadItem
    /* renamed from: A */
    public String mo15954A() {
        return getAdcode();
    }

    @Override // com.amap.api.p213a.p214a.IUnzipItem
    /* renamed from: B */
    public String mo16015B() {
        return m16164u();
    }

    @Override // com.amap.api.p213a.p214a.IUnzipItem
    /* renamed from: C */
    public String mo16014C() {
        return m16163v();
    }

    /* renamed from: b */
    public AbstractCityStateImp m16177b(int i) {
        switch (i) {
            case 101:
                return this.f8620i;
            case 102:
                return this.f8621j;
            case 103:
                return this.f8622k;
            default:
                return this.f8619h;
        }
    }
}
