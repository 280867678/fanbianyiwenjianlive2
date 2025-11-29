package com.tencent.liteav.p376g;

import com.tencent.liteav.basic.log.TXCLog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.g.j */
/* loaded from: classes5.dex */
public class C12708j {

    /* renamed from: b */
    private int f44089b = 0;

    /* renamed from: c */
    private int f44090c = 0;

    /* renamed from: a */
    private List<C12707i> f44088a = new ArrayList();

    /* renamed from: a */
    public List<C12707i> m28682a() {
        TXCLog.m29915i("VideoExtractListConfig", "getAllVideoExtractConfig mVideoExtractConfigList:" + this.f44088a);
        return this.f44088a;
    }

    /* renamed from: b */
    public C12707i m28680b() {
        TXCLog.m29915i("VideoExtractListConfig", "getCurrentVideoExtractConfig mCurrentVideoIndex:" + this.f44089b);
        return this.f44088a.get(this.f44089b);
    }

    /* renamed from: c */
    public C12707i m28679c() {
        TXCLog.m29915i("VideoExtractListConfig", "getCurrentAudioExtractConfig mCurrentAudioIndex:" + this.f44090c);
        return this.f44088a.get(this.f44090c);
    }

    /* renamed from: d */
    public boolean m28678d() {
        this.f44089b++;
        TXCLog.m29915i("VideoExtractListConfig", "nextVideo mCurrentVideoIndex:" + this.f44089b);
        if (this.f44089b >= this.f44088a.size()) {
            TXCLog.m29915i("VideoExtractListConfig", "nextVideo get fail");
            return false;
        }
        TXCLog.m29915i("VideoExtractListConfig", "nextVideo get succ");
        return true;
    }

    /* renamed from: e */
    public boolean m28677e() {
        this.f44090c++;
        TXCLog.m29915i("VideoExtractListConfig", "nextAudio mCurrentAudioIndex:" + this.f44090c);
        if (this.f44090c >= this.f44088a.size()) {
            TXCLog.m29915i("VideoExtractListConfig", "nextAudio get fail");
            return false;
        }
        TXCLog.m29915i("VideoExtractListConfig", "nextAudio get succ");
        return true;
    }

    /* renamed from: f */
    public boolean m28676f() {
        return this.f44089b == this.f44088a.size() - 1;
    }

    /* renamed from: g */
    public boolean m28675g() {
        return this.f44090c == this.f44088a.size() - 1;
    }

    /* renamed from: h */
    public void m28674h() {
        this.f44089b = 0;
        this.f44090c = 0;
    }

    /* renamed from: a */
    public void m28681a(List<C12707i> list) {
        for (int i = 0; i < list.size(); i++) {
            C12707i iVar = new C12707i();
            iVar.f44077a = list.get(i).f44077a;
            iVar.m28703a(iVar.f44077a);
            iVar.m28702b();
            this.f44088a.add(iVar);
        }
    }
}
