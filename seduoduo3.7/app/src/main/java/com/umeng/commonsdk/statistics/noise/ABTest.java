package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.OnImprintChangedListener;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public class ABTest implements OnImprintChangedListener {

    /* renamed from: a */
    public static ABTest f34873a;

    /* renamed from: b */
    public boolean f34874b = false;

    /* renamed from: c */
    public int f34875c = -1;

    /* renamed from: d */
    public int f34876d = -1;

    /* renamed from: e */
    public int f34877e = -1;

    /* renamed from: f */
    public float f34878f = 0.0f;

    /* renamed from: g */
    public float f34879g = 0.0f;

    /* renamed from: h */
    public String f34880h = null;

    /* renamed from: i */
    public Context f34881i;

    public ABTest(Context context, String str, int i) {
        this.f34881i = null;
        this.f34881i = context;
        m6487a(str, i);
    }

    /* renamed from: a */
    public static synchronized ABTest m6489a(Context context) {
        ABTest aBTest;
        synchronized (ABTest.class) {
            if (f34873a == null) {
                f34873a = new ABTest(context, UMEnvelopeBuild.m7100a(context, "client_test", (String) null), Integer.valueOf(UMEnvelopeBuild.m7100a(context, "test_report_interval", "0")).intValue());
            }
            aBTest = f34873a;
        }
        return aBTest;
    }

    /* renamed from: b */
    public final float m6484b(String str, int i) {
        int i2 = i * 2;
        if (str == null) {
            return 0.0f;
        }
        return Integer.valueOf(str.substring(i2, i2 + 5), 16).intValue() / 1048576.0f;
    }

    /* renamed from: c */
    public int m6483c() {
        return this.f34875c;
    }

    /* renamed from: d */
    public boolean m6482d() {
        return this.f34874b;
    }

    public String toString() {
        return " p13:" + this.f34878f + " p07:" + this.f34879g + " policy:" + this.f34875c + " interval:" + this.f34876d;
    }

    /* renamed from: b */
    public final void m6485b(String str) {
        float[] fArr;
        if (str != null) {
            String[] split = str.split("\\|");
            float f = 0.0f;
            if (this.f34878f > (split[2].equals("SIG13") ? Float.valueOf(split[3]).floatValue() : 0.0f)) {
                this.f34874b = false;
                return;
            }
            int[] iArr = null;
            if (split[0].equals("SIG7")) {
                String[] split2 = split[1].split(",");
                fArr = new float[split2.length];
                for (int i = 0; i < split2.length; i++) {
                    fArr[i] = Float.valueOf(split2[i]).floatValue();
                }
            } else {
                fArr = null;
            }
            if (split[4].equals("RPT")) {
                this.f34880h = "RPT";
                String[] split3 = split[5].split(",");
                iArr = new int[split3.length];
                for (int i2 = 0; i2 < split3.length; i2++) {
                    iArr[i2] = Integer.valueOf(split3[i2]).intValue();
                }
            } else if (split[4].equals("DOM")) {
                this.f34874b = true;
                this.f34880h = "DOM";
                try {
                    String[] split4 = split[5].split(",");
                    iArr = new int[split4.length];
                    for (int i3 = 0; i3 < split4.length; i3++) {
                        iArr[i3] = Integer.valueOf(split4[i3]).intValue();
                    }
                } catch (Exception unused) {
                }
            }
            int i4 = 0;
            while (true) {
                if (i4 >= fArr.length) {
                    i4 = -1;
                    break;
                }
                f += fArr[i4];
                if (this.f34879g < f) {
                    break;
                }
                i4++;
            }
            if (i4 != -1) {
                this.f34874b = true;
                this.f34877e = i4 + 1;
                if (iArr != null) {
                    this.f34875c = iArr[i4];
                    return;
                }
                return;
            }
            this.f34874b = false;
        }
    }

    /* renamed from: a */
    public void m6487a(String str, int i) {
        this.f34876d = i;
        String b = Envelope.m6581b(this.f34881i);
        if (TextUtils.isEmpty(b) || TextUtils.isEmpty(str)) {
            this.f34874b = false;
            return;
        }
        try {
            this.f34878f = m6484b(b, 12);
            this.f34879g = m6484b(b, 6);
            if (str.startsWith("SIG7")) {
                m6485b(str);
            } else if (str.startsWith("FIXED")) {
                m6488a(str);
            }
        } catch (Exception e) {
            this.f34874b = false;
            MLog.m6630a("v:" + str, e);
        }
    }

    /* renamed from: a */
    public final void m6488a(String str) {
        if (str != null) {
            String[] split = str.split("\\|");
            float f = 0.0f;
            if (split[2].equals("SIG13")) {
                f = Float.valueOf(split[3]).floatValue();
            }
            if (this.f34878f > f) {
                this.f34874b = false;
                return;
            }
            int intValue = split[0].equals("FIXED") ? Integer.valueOf(split[1]).intValue() : -1;
            int[] iArr = null;
            if (split[4].equals("RPT")) {
                this.f34880h = "RPT";
                String[] split2 = split[5].split(",");
                iArr = new int[split2.length];
                for (int i = 0; i < split2.length; i++) {
                    iArr[i] = Integer.valueOf(split2[i]).intValue();
                }
            } else if (split[4].equals("DOM")) {
                this.f34880h = "DOM";
                this.f34874b = true;
                try {
                    String[] split3 = split[5].split(",");
                    iArr = new int[split3.length];
                    for (int i2 = 0; i2 < split3.length; i2++) {
                        iArr[i2] = Integer.valueOf(split3[i2]).intValue();
                    }
                } catch (Exception unused) {
                }
            }
            if (intValue != -1) {
                this.f34874b = true;
                this.f34877e = intValue;
                if (iArr != null) {
                    this.f34875c = iArr[intValue - 1];
                    return;
                }
                return;
            }
            this.f34874b = false;
        }
    }

    /* renamed from: b */
    public String m6486b() {
        return this.f34880h;
    }

    /* renamed from: a */
    public String m6490a() {
        return !this.f34874b ? IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR : String.valueOf(this.f34877e);
    }

    @Override // com.umeng.commonsdk.statistics.internal.OnImprintChangedListener
    /* renamed from: a */
    public void mo6477a(ImprintHandler.C5065a aVar) {
        m6487a(aVar.m6557a("client_test", null), Integer.valueOf(aVar.m6557a("test_report_interval", "0")).intValue());
    }
}
