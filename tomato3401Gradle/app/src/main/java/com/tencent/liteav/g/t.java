package com.tencent.liteav.g;

import android.media.MediaFormat;
import android.os.Build;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.ugc.TXRecordCommon;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoSourceListConfig.java */
/* loaded from: classes3.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private static t f1190a;
    private int d = 0;
    private int e = 0;
    private ArrayList<String> c = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<i> f1191b = new ArrayList<>();

    public static t a() {
        if (f1190a == null) {
            f1190a = new t();
        }
        return f1190a;
    }

    private t() {
    }

    public void a(List<String> list) {
        this.f1191b.clear();
        this.d = 0;
        this.c.clear();
        this.c.addAll(list);
    }

    public int b() {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.c.size()) {
                break;
            }
            String str = this.c.get(i);
            i iVar = new i();
            iVar.a(str);
            int b2 = iVar.b();
            this.f1191b.add(iVar);
            if (b2 != 0) {
                TXCLog.i("VideoSourceListConfig", "checkLegality source:" + str + " is illegal");
                i2 = b2;
                break;
            }
            i++;
            i2 = b2;
        }
        if (i2 != 0) {
            int size = this.f1191b.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.f1191b.get(i3).a();
            }
        }
        return i2;
    }

    public List<i> c() {
        return this.f1191b;
    }

    public i d() {
        TXCLog.i("VideoSourceListConfig", "getCurrentVideoExtractConfig mCurrentVideoIndex:" + this.d);
        return this.f1191b.get(this.d);
    }

    public i e() {
        TXCLog.i("VideoSourceListConfig", "getCurrentAudioExtractConfig mCurrentAudioIndex:" + this.e);
        return this.f1191b.get(this.e);
    }

    public boolean f() {
        this.d++;
        TXCLog.i("VideoSourceListConfig", "nextVideo mCurrentVideoIndex:" + this.d);
        if (this.d >= this.f1191b.size()) {
            TXCLog.i("VideoSourceListConfig", "nextVideo get fail");
            return false;
        }
        TXCLog.i("VideoSourceListConfig", "nextVideo get succ");
        return true;
    }

    public MediaFormat g() {
        int i;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 16) {
            i = 0;
            int i3 = 0;
            while (i2 < this.f1191b.size()) {
                MediaFormat f = this.f1191b.get(i2).f();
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
            return MediaFormat.createAudioFormat("audio/mp4a-latm", i2, i);
        }
        return null;
    }

    public boolean h() {
        if (Build.VERSION.SDK_INT < 16) {
            return true;
        }
        boolean z = true;
        for (int i = 0; i < this.f1191b.size(); i++) {
            i iVar = this.f1191b.get(i);
            MediaFormat e = iVar.e();
            int integer = e.getInteger("width");
            int integer2 = e.getInteger("height");
            int g = iVar.g();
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

    public boolean i() {
        this.e++;
        TXCLog.i("VideoSourceListConfig", "nextAudio mCurrentAudioIndex:" + this.e);
        if (this.e >= this.f1191b.size()) {
            TXCLog.i("VideoSourceListConfig", "nextAudio get fail");
            return false;
        }
        TXCLog.i("VideoSourceListConfig", "nextAudio get succ");
        return true;
    }

    public boolean j() {
        return this.d == this.f1191b.size() - 1;
    }

    public boolean k() {
        return this.e == this.f1191b.size() - 1;
    }

    public void l() {
        this.d = 0;
        this.e = 0;
    }

    public long m() {
        long j = 0;
        if (Build.VERSION.SDK_INT >= 16) {
            for (int i = 0; i < this.f1191b.size(); i++) {
                j += this.f1191b.get(i).e().getLong("durationUs");
            }
        }
        return j;
    }

    public long n() {
        if (Build.VERSION.SDK_INT < 16) {
            return 0L;
        }
        long j = 0;
        for (int i = 0; i < this.f1191b.size(); i++) {
            long j2 = this.f1191b.get(i).e().getLong("durationUs");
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
