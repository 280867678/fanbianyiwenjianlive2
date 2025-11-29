package com.tencent.liteav.p376g;

import android.media.MediaFormat;
import android.os.Build;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.ugc.TXRecordCommon;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.g.t */
/* loaded from: classes5.dex */
public class C12750t {

    /* renamed from: a */
    private static C12750t f44262a;

    /* renamed from: d */
    private int f44265d = 0;

    /* renamed from: e */
    private int f44266e = 0;

    /* renamed from: c */
    private ArrayList<String> f44264c = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C12707i> f44263b = new ArrayList<>();

    /* renamed from: a */
    public static C12750t m28482a() {
        if (f44262a == null) {
            f44262a = new C12750t();
        }
        return f44262a;
    }

    private C12750t() {
    }

    /* renamed from: a */
    public void m28481a(List<String> list) {
        this.f44263b.clear();
        this.f44265d = 0;
        this.f44264c.clear();
        this.f44264c.addAll(list);
    }

    /* renamed from: b */
    public int m28480b() {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.f44264c.size()) {
                break;
            }
            String str = this.f44264c.get(i);
            C12707i iVar = new C12707i();
            iVar.m28703a(str);
            int b = iVar.m28702b();
            this.f44263b.add(iVar);
            if (b != 0) {
                TXCLog.m29915i("VideoSourceListConfig", "checkLegality source:" + str + " is illegal");
                i2 = b;
                break;
            }
            i++;
            i2 = b;
        }
        if (i2 != 0) {
            int size = this.f44263b.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.f44263b.get(i3).m28705a();
            }
        }
        return i2;
    }

    /* renamed from: c */
    public List<C12707i> m28479c() {
        return this.f44263b;
    }

    /* renamed from: d */
    public C12707i m28478d() {
        TXCLog.m29915i("VideoSourceListConfig", "getCurrentVideoExtractConfig mCurrentVideoIndex:" + this.f44265d);
        return this.f44263b.get(this.f44265d);
    }

    /* renamed from: e */
    public C12707i m28477e() {
        TXCLog.m29915i("VideoSourceListConfig", "getCurrentAudioExtractConfig mCurrentAudioIndex:" + this.f44266e);
        return this.f44263b.get(this.f44266e);
    }

    /* renamed from: f */
    public boolean m28476f() {
        this.f44265d++;
        TXCLog.m29915i("VideoSourceListConfig", "nextVideo mCurrentVideoIndex:" + this.f44265d);
        if (this.f44265d >= this.f44263b.size()) {
            TXCLog.m29915i("VideoSourceListConfig", "nextVideo get fail");
            return false;
        }
        TXCLog.m29915i("VideoSourceListConfig", "nextVideo get succ");
        return true;
    }

    /* renamed from: g */
    public MediaFormat m28475g() {
        int i;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 16) {
            i = 0;
            int i3 = 0;
            while (i2 < this.f44263b.size()) {
                MediaFormat f = this.f44263b.get(i2).m28697f();
                if (f != null) {
                    int integer = f.getInteger("sample-rate");
                    int integer2 = f.getInteger("channel-count");
                    if (integer > i3) {
                        i3 = integer;
                    }
                    if (integer2 > i) {
                        i = integer2;
                    }
                }
                i2++;
            }
            i2 = i3;
        } else {
            i = 0;
        }
        if (i == 0) {
            i = 2;
        }
        if (i2 == 0) {
            i2 = TXRecordCommon.AUDIO_SAMPLERATE_48000;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return MediaFormat.createAudioFormat(C6828n.f22589r, i2, i);
        }
        return null;
    }

    /* renamed from: h */
    public boolean m28474h() {
        if (Build.VERSION.SDK_INT < 16) {
            return true;
        }
        boolean z = true;
        for (int i = 0; i < this.f44263b.size(); i++) {
            C12707i iVar = this.f44263b.get(i);
            MediaFormat e = iVar.m28698e();
            int integer = e.getInteger("width");
            int integer2 = e.getInteger("height");
            int g = iVar.m28696g();
            if (g == 0 || g == 180) {
                if (integer2 <= integer) {
                }
                z = false;
            } else {
                if (integer <= integer2) {
                }
                z = false;
            }
        }
        return z;
    }

    /* renamed from: i */
    public boolean m28473i() {
        this.f44266e++;
        TXCLog.m29915i("VideoSourceListConfig", "nextAudio mCurrentAudioIndex:" + this.f44266e);
        if (this.f44266e >= this.f44263b.size()) {
            TXCLog.m29915i("VideoSourceListConfig", "nextAudio get fail");
            return false;
        }
        TXCLog.m29915i("VideoSourceListConfig", "nextAudio get succ");
        return true;
    }

    /* renamed from: j */
    public boolean m28472j() {
        return this.f44265d == this.f44263b.size() - 1;
    }

    /* renamed from: k */
    public boolean m28471k() {
        return this.f44266e == this.f44263b.size() - 1;
    }

    /* renamed from: l */
    public void m28470l() {
        this.f44265d = 0;
        this.f44266e = 0;
    }

    /* renamed from: m */
    public long m28469m() {
        long j = 0;
        if (Build.VERSION.SDK_INT >= 16) {
            for (int i = 0; i < this.f44263b.size(); i++) {
                j += this.f44263b.get(i).m28698e().getLong("durationUs");
            }
        }
        return j;
    }

    /* renamed from: n */
    public long m28468n() {
        if (Build.VERSION.SDK_INT < 16) {
            return 0L;
        }
        long j = 0;
        for (int i = 0; i < this.f44263b.size(); i++) {
            long j2 = this.f44263b.get(i).m28698e().getLong("durationUs");
            if (j == 0) {
                j = j2;
            }
            if (j > j2) {
                j = j2;
            }
        }
        return j;
    }
}
