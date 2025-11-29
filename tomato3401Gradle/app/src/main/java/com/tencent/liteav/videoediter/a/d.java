package com.tencent.liteav.videoediter.a;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TXMultiMediaExtractor.java */
/* loaded from: classes3.dex */
public class d extends b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1507a = "com.tencent.liteav.videoediter.a.d";
    private long d = 0;
    private long e = 0;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<String> f1508b = new ArrayList<>();
    private int c = -1;

    public synchronized void a(List<String> list) {
        if (list != null) {
            if (list.size() > 0) {
                this.f1508b.addAll(list);
            }
        }
    }

    @Override // com.tencent.liteav.videoediter.a.b
    public synchronized void a(long j) {
        if (j <= 0) {
            g();
            return;
        }
        g();
        if (this.f1508b.size() > 0) {
            b bVar = new b();
            int i = 0;
            while (i < this.f1508b.size()) {
                try {
                    bVar.a(this.f1508b.get(i));
                } catch (IOException e) {
                    e.printStackTrace();
                    String str = f1507a;
                    TXCLog.e(str, "setDataSource IOException: " + e);
                }
                if (bVar.c() + 0 > j) {
                    break;
                }
                i++;
            }
            bVar.e();
            if (i < this.f1508b.size()) {
                this.c = i;
                this.d = 0L;
                try {
                    super.a(this.f1508b.get(this.c));
                } catch (IOException e2) {
                    e2.printStackTrace();
                    String str2 = f1507a;
                    TXCLog.e(str2, "setDataSource IOException: " + e2);
                }
                super.a(j - this.d);
                this.e = super.d();
            }
        }
    }

    @TargetApi(16)
    public int f() {
        if (this.f1508b.size() <= 0) {
            return -1;
        }
        b bVar = new b();
        Iterator<String> it2 = this.f1508b.iterator();
        MediaFormat mediaFormat = null;
        MediaFormat mediaFormat2 = null;
        while (it2.hasNext()) {
            try {
                bVar.a(it2.next());
                MediaFormat a2 = bVar.a();
                MediaFormat b2 = bVar.b();
                if (mediaFormat == null && mediaFormat2 == null) {
                    mediaFormat = a2;
                    mediaFormat2 = b2;
                } else if (mediaFormat != null && a2 == null) {
                    return -2;
                } else {
                    if (mediaFormat == null && a2 != null) {
                        return -2;
                    }
                    if (mediaFormat2 != null && b2 == null) {
                        return -2;
                    }
                    if (mediaFormat2 == null && b2 != null) {
                        return -2;
                    }
                    if (mediaFormat != null && a2 != null) {
                        try {
                            if (Math.abs(mediaFormat.getInteger("frame-rate") - a2.getInteger("frame-rate")) > 3) {
                                return -4;
                            }
                            if (mediaFormat.getInteger("width") != a2.getInteger("width")) {
                                return -5;
                            }
                            if (mediaFormat.getInteger("height") != a2.getInteger("height")) {
                                return -6;
                            }
                        } catch (NullPointerException unused) {
                            return -3;
                        }
                    } else if (!(mediaFormat2 == null || b2 == null)) {
                        if (mediaFormat2.getInteger("sample-rate") != b2.getInteger("sample-rate")) {
                            return -7;
                        }
                        if (mediaFormat2.getInteger("channel-count") != b2.getInteger("channel-count")) {
                            return -8;
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                TXCLog.e(f1507a, "setDataSource IOException: " + e);
            }
        }
        bVar.e();
        return 0;
    }

    @Override // com.tencent.liteav.videoediter.a.b
    public synchronized long c() {
        long j;
        j = 0;
        if (this.f1508b.size() > 0) {
            b bVar = new b();
            for (int i = 0; i < this.f1508b.size(); i++) {
                try {
                    bVar.a(this.f1508b.get(i));
                    j += bVar.c();
                } catch (IOException e) {
                    e.printStackTrace();
                    String str = f1507a;
                    TXCLog.e(str, "setDataSource IOException: " + e);
                }
            }
            bVar.e();
        }
        return j;
    }

    @Override // com.tencent.liteav.videoediter.a.b
    public synchronized int a(e eVar) {
        int a2;
        a2 = super.a(eVar);
        while (a2 < 0 && this.c < this.f1508b.size() - 1) {
            this.d = this.e + 1000;
            this.c++;
            try {
                a(this.f1508b.get(this.c));
                a2 = super.a(eVar);
            } catch (IOException e) {
                TXCLog.e(f1507a, "setDataSource IOException: " + e);
                e.printStackTrace();
            }
        }
        if (a2 >= 0) {
            long e2 = eVar.e() + this.d;
            eVar.a(e2);
            if (this.e < e2) {
                this.e = e2;
            }
        } else {
            TXCLog.d(f1507a, "readSampleData length = " + a2);
        }
        return a2;
    }

    private synchronized void g() {
        super.e();
        this.c = -1;
        this.d = 0L;
        this.e = 0L;
    }

    @Override // com.tencent.liteav.videoediter.a.b
    public synchronized void e() {
        super.e();
        this.f1508b.clear();
        this.c = -1;
        this.d = 0L;
        this.e = 0L;
    }
}
