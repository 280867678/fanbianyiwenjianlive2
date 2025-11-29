package com.tencent.liteav.videoediter.p386a;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.tencent.liteav.videoediter.a.d */
/* loaded from: classes5.dex */
public class C12997d extends C12992b {

    /* renamed from: a */
    private static final String f45472a = "com.tencent.liteav.videoediter.a.d";

    /* renamed from: d */
    private long f45475d = 0;

    /* renamed from: e */
    private long f45476e = 0;

    /* renamed from: b */
    private ArrayList<String> f45473b = new ArrayList<>();

    /* renamed from: c */
    private int f45474c = -1;

    /* renamed from: a */
    public synchronized void m27560a(List<String> list) {
        if (list != null) {
            if (list.size() > 0) {
                this.f45473b.addAll(list);
            }
        }
    }

    @Override // com.tencent.liteav.videoediter.p386a.C12992b
    /* renamed from: a */
    public synchronized void mo27562a(long j) {
        if (j <= 0) {
            m27556g();
            return;
        }
        m27556g();
        if (this.f45473b.size() > 0) {
            C12992b bVar = new C12992b();
            int i = 0;
            while (i < this.f45473b.size()) {
                try {
                    bVar.m27572a(this.f45473b.get(i));
                } catch (IOException e) {
                    e.printStackTrace();
                    String str = f45472a;
                    TXCLog.m29916e(str, "setDataSource IOException: " + e);
                }
                if (bVar.mo27559c() + 0 > j) {
                    break;
                }
                i++;
            }
            bVar.mo27558e();
            if (i < this.f45473b.size()) {
                this.f45474c = i;
                this.f45475d = 0L;
                try {
                    super.m27572a(this.f45473b.get(this.f45474c));
                } catch (IOException e2) {
                    e2.printStackTrace();
                    String str2 = f45472a;
                    TXCLog.m29916e(str2, "setDataSource IOException: " + e2);
                }
                super.mo27562a(j - this.f45475d);
                this.f45476e = super.m27570d();
            }
        }
    }

    @TargetApi(16)
    /* renamed from: f */
    public int m27557f() {
        if (this.f45473b.size() <= 0) {
            return -1;
        }
        C12992b bVar = new C12992b();
        Iterator<String> it2 = this.f45473b.iterator();
        MediaFormat mediaFormat = null;
        MediaFormat mediaFormat2 = null;
        while (it2.hasNext()) {
            try {
                bVar.m27572a(it2.next());
                MediaFormat a = bVar.m27573a();
                MediaFormat b = bVar.m27571b();
                if (mediaFormat == null && mediaFormat2 == null) {
                    mediaFormat = a;
                    mediaFormat2 = b;
                } else if (mediaFormat != null && a == null) {
                    return -2;
                } else {
                    if (mediaFormat == null && a != null) {
                        return -2;
                    }
                    if (mediaFormat2 != null && b == null) {
                        return -2;
                    }
                    if (mediaFormat2 == null && b != null) {
                        return -2;
                    }
                    if (mediaFormat != null && a != null) {
                        try {
                            if (Math.abs(mediaFormat.getInteger("frame-rate") - a.getInteger("frame-rate")) > 3) {
                                return -4;
                            }
                            if (mediaFormat.getInteger("width") != a.getInteger("width")) {
                                return -5;
                            }
                            if (mediaFormat.getInteger("height") != a.getInteger("height")) {
                                return -6;
                            }
                        } catch (NullPointerException unused) {
                            return -3;
                        }
                    } else if (!(mediaFormat2 == null || b == null)) {
                        if (mediaFormat2.getInteger("sample-rate") != b.getInteger("sample-rate")) {
                            return -7;
                        }
                        if (mediaFormat2.getInteger("channel-count") != b.getInteger("channel-count")) {
                            return -8;
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                TXCLog.m29916e(f45472a, "setDataSource IOException: " + e);
            }
        }
        bVar.mo27558e();
        return 0;
    }

    @Override // com.tencent.liteav.videoediter.p386a.C12992b
    /* renamed from: c */
    public synchronized long mo27559c() {
        long j;
        j = 0;
        if (this.f45473b.size() > 0) {
            C12992b bVar = new C12992b();
            for (int i = 0; i < this.f45473b.size(); i++) {
                try {
                    bVar.m27572a(this.f45473b.get(i));
                    j += bVar.mo27559c();
                } catch (IOException e) {
                    e.printStackTrace();
                    String str = f45472a;
                    TXCLog.m29916e(str, "setDataSource IOException: " + e);
                }
            }
            bVar.mo27558e();
        }
        return j;
    }

    @Override // com.tencent.liteav.videoediter.p386a.C12992b
    /* renamed from: a */
    public synchronized int mo27561a(C12586e eVar) {
        int a;
        a = super.mo27561a(eVar);
        while (a < 0 && this.f45474c < this.f45473b.size() - 1) {
            this.f45475d = this.f45476e + 1000;
            this.f45474c++;
            try {
                m27572a(this.f45473b.get(this.f45474c));
                a = super.mo27561a(eVar);
            } catch (IOException e) {
                TXCLog.m29916e(f45472a, "setDataSource IOException: " + e);
                e.printStackTrace();
            }
        }
        if (a >= 0) {
            long e2 = eVar.m29331e() + this.f45475d;
            eVar.m29345a(e2);
            if (this.f45476e < e2) {
                this.f45476e = e2;
            }
        } else {
            TXCLog.m29917d(f45472a, "readSampleData length = " + a);
        }
        return a;
    }

    /* renamed from: g */
    private synchronized void m27556g() {
        super.mo27558e();
        this.f45474c = -1;
        this.f45475d = 0L;
        this.f45476e = 0L;
    }

    @Override // com.tencent.liteav.videoediter.p386a.C12992b
    /* renamed from: e */
    public synchronized void mo27558e() {
        super.mo27558e();
        this.f45473b.clear();
        this.f45474c = -1;
        this.f45475d = 0L;
        this.f45476e = 0L;
    }
}
