package com.tencent.liteav.network;

import android.content.Context;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.datareport.TXCDRExtInfo;
import com.tencent.liteav.basic.datareport.a;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.b;
import java.util.regex.Pattern;

/* compiled from: UploadQualityReport.java */
/* loaded from: classes3.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private Context f1372a;

    /* renamed from: b  reason: collision with root package name */
    private String f1373b;
    private String c;
    private String e;
    private long f;
    private long g;
    private String h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private boolean w = true;
    private String d = "Android";

    public n(Context context) {
        this.f1372a = context.getApplicationContext();
        this.f1373b = b.a(this.f1372a);
        m.a().a(this.f1372a);
        a();
    }

    public void a() {
        this.c = "";
        this.f = 0L;
        this.g = -1L;
        this.h = "";
        this.i = -1L;
        this.j = -1L;
        this.k = -1L;
        this.l = -1L;
        this.e = "";
        this.m = 0L;
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.t = 0L;
        this.u = 0L;
        this.v = 0L;
        this.w = true;
    }

    private void e() {
        long j = this.p;
        long j2 = this.q;
        a();
        this.n = j;
        this.o = j2;
    }

    public void b() {
        this.f = System.currentTimeMillis();
        this.c = m.a().b();
    }

    public void c() {
        f();
        e();
    }

    public void a(boolean z) {
        this.l = z ? 2L : 1L;
        if (z) {
            this.w = false;
        }
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(boolean z, String str) {
        this.h = str;
        if (z) {
            this.g = 1L;
        } else if (str != null) {
            int indexOf = str.indexOf(":");
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
            if (str != null) {
                for (String str2 : str.split("[.]")) {
                    if (!c(str2)) {
                        this.g = 3L;
                        return;
                    }
                }
                this.g = 2L;
            }
        }
    }

    public void a(long j, long j2, long j3) {
        this.i = j;
        this.j = j2;
        this.k = j3;
    }

    public void d() {
        this.m++;
    }

    public void a(long j, long j2) {
        this.p = j;
        this.q = j2;
    }

    public void b(long j, long j2) {
        this.v++;
        this.r += j;
        this.s += j2;
        if (j > this.t) {
            this.t = j;
        }
        if (j2 > this.u) {
            this.u = j2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f() {
        long j;
        long j2;
        float f;
        long j3;
        float f2;
        float f3;
        if (this.f != 0 && !b(this.f1373b) && !b(this.e)) {
            String streamIDByStreamUrl = TXCCommonUtil.getStreamIDByStreamUrl(this.e);
            long currentTimeMillis = System.currentTimeMillis() - this.f;
            long j4 = this.p;
            long j5 = this.n;
            long j6 = j4 > j5 ? j4 - j5 : 0L;
            long j7 = this.q;
            long j8 = this.o;
            long j9 = j7 > j8 ? j7 - j8 : 0L;
            long j10 = this.v;
            if (j10 > 0) {
                j = this.r / j10;
                j2 = this.s / j10;
            } else {
                j2 = 0;
                j = 0;
            }
            String txCreateToken = TXCDRApi.txCreateToken();
            TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
            tXCDRExtInfo.report_common = false;
            tXCDRExtInfo.report_status = false;
            tXCDRExtInfo.url = this.e;
            TXCDRApi.InitEvent(this.f1372a, txCreateToken, a.T, a.al, tXCDRExtInfo);
            TXCDRApi.txSetEventValue(txCreateToken, a.T, "str_user_id", this.f1373b);
            TXCDRApi.txSetEventValue(txCreateToken, a.T, "str_stream_id", streamIDByStreamUrl);
            TXCDRApi.txSetEventValue(txCreateToken, a.T, "str_access_id", this.c);
            TXCDRApi.txSetEventValue(txCreateToken, a.T, "str_platform", this.d);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_server_type", this.g);
            TXCDRApi.txSetEventValue(txCreateToken, a.T, "str_server_addr", this.h);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_dns_timecost", this.i);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_connect_timecost", this.j);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_handshake_timecost", this.k);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_push_type", this.l);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_totaltime", currentTimeMillis);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_block_count", this.m);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_video_drop", j6);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_audio_drop", j9);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_video_que_avg", j);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_audio_que_avg", j2);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_video_que_max", this.t);
            TXCDRApi.txSetEventIntValue(txCreateToken, a.T, "u32_audio_que_max", this.u);
            TXCDRApi.nativeReportEvent(txCreateToken, a.T);
            if (currentTimeMillis > 0) {
                long j11 = this.m;
                if (j11 != 0) {
                    f = (((float) j11) * 60000.0f) / ((float) currentTimeMillis);
                    j3 = this.v;
                    if (j3 <= 0) {
                        long j12 = this.r;
                        float f4 = j12 == 0 ? 0.0f : ((float) j12) / ((float) j3);
                        long j13 = this.s;
                        if (j13 == 0) {
                            f3 = f4;
                        } else {
                            f2 = ((float) j13) / ((float) this.v);
                            f3 = f4;
                            if (!this.w && !b(this.c) && this.k != -1) {
                                m.a().a(this.c, this.g, currentTimeMillis, this.k, f, f3, f2);
                                return;
                            }
                            return;
                        }
                    } else {
                        f3 = 0.0f;
                    }
                    f2 = 0.0f;
                    if (!this.w) {
                        return;
                    }
                    return;
                }
            }
            f = 0.0f;
            j3 = this.v;
            if (j3 <= 0) {
            }
            f2 = 0.0f;
            if (!this.w) {
            }
        }
    }

    private boolean b(String str) {
        return str == null || str.length() == 0;
    }

    private boolean c(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }
}
