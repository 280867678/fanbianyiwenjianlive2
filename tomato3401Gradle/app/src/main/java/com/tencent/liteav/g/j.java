package com.tencent.liteav.g;

import com.tencent.liteav.basic.log.TXCLog;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoExtractListConfig.java */
/* loaded from: classes3.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    private int f1133b = 0;
    private int c = 0;

    /* renamed from: a  reason: collision with root package name */
    private List<i> f1132a = new ArrayList();

    public List<i> a() {
        TXCLog.i("VideoExtractListConfig", "getAllVideoExtractConfig mVideoExtractConfigList:" + this.f1132a);
        return this.f1132a;
    }

    public i b() {
        TXCLog.i("VideoExtractListConfig", "getCurrentVideoExtractConfig mCurrentVideoIndex:" + this.f1133b);
        return this.f1132a.get(this.f1133b);
    }

    public i c() {
        TXCLog.i("VideoExtractListConfig", "getCurrentAudioExtractConfig mCurrentAudioIndex:" + this.c);
        return this.f1132a.get(this.c);
    }

    public boolean d() {
        this.f1133b++;
        TXCLog.i("VideoExtractListConfig", "nextVideo mCurrentVideoIndex:" + this.f1133b);
        if (this.f1133b >= this.f1132a.size()) {
            TXCLog.i("VideoExtractListConfig", "nextVideo get fail");
            return false;
        }
        TXCLog.i("VideoExtractListConfig", "nextVideo get succ");
        return true;
    }

    public boolean e() {
        this.c++;
        TXCLog.i("VideoExtractListConfig", "nextAudio mCurrentAudioIndex:" + this.c);
        if (this.c >= this.f1132a.size()) {
            TXCLog.i("VideoExtractListConfig", "nextAudio get fail");
            return false;
        }
        TXCLog.i("VideoExtractListConfig", "nextAudio get succ");
        return true;
    }

    public boolean f() {
        return this.f1133b == this.f1132a.size() - 1;
    }

    public boolean g() {
        return this.c == this.f1132a.size() - 1;
    }

    public void h() {
        this.f1133b = 0;
        this.c = 0;
    }

    public void a(List<i> list) {
        for (int i = 0; i < list.size(); i++) {
            i iVar = new i();
            iVar.f1130a = list.get(i).f1130a;
            iVar.a(iVar.f1130a);
            iVar.b();
            this.f1132a.add(iVar);
        }
    }
}
