package com.tencent.liteav.network;

import android.os.Bundle;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.liteav.basic.p365g.C12455b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;

/* renamed from: com.tencent.liteav.network.d */
/* loaded from: classes5.dex */
public class C12866d implements AbstractC12874h {

    /* renamed from: f */
    private AbstractC12867a f44823f;

    /* renamed from: a */
    private AbstractC12874h f44818a = null;

    /* renamed from: b */
    private C12868b f44819b = null;

    /* renamed from: c */
    private long f44820c = 0;

    /* renamed from: d */
    private long f44821d = 0;

    /* renamed from: e */
    private C12868b f44822e = null;

    /* renamed from: g */
    private long f44824g = 0;

    /* renamed from: h */
    private long f44825h = 0;

    /* renamed from: com.tencent.liteav.network.d$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12867a {
        void onSwitchFinish(TXIStreamDownloader tXIStreamDownloader, boolean z);
    }

    /* renamed from: a */
    public void m28151a(AbstractC12874h hVar) {
        this.f44818a = hVar;
    }

    public C12866d(AbstractC12867a aVar) {
        this.f44823f = aVar;
    }

    /* renamed from: a */
    public void m28156a() {
        C12868b bVar = this.f44819b;
        if (bVar != null) {
            bVar.m28143b(0L);
        }
        C12868b bVar2 = this.f44822e;
        if (bVar2 != null) {
            bVar2.m28143b(0L);
        }
    }

    /* renamed from: a */
    public void m28154a(TXIStreamDownloader tXIStreamDownloader, TXIStreamDownloader tXIStreamDownloader2, long j, long j2, String str) {
        this.f44820c = j;
        this.f44821d = j2;
        this.f44819b = new C12868b(tXIStreamDownloader, this);
        this.f44819b.m28144a(this);
        Vector<C12869e> vector = new Vector<>();
        vector.add(new C12869e(str, false));
        tXIStreamDownloader2.setOriginUrl(str);
        tXIStreamDownloader2.startDownload(vector, false, false, tXIStreamDownloader.mEnableMessage);
        this.f44822e = new C12868b(tXIStreamDownloader2, this);
        this.f44822e.m28147a(this.f44820c);
    }

    /* renamed from: b */
    void m28150b() {
        this.f44819b.m28144a((AbstractC12874h) null);
        this.f44822e.m28144a(this);
        this.f44819b = this.f44822e;
        this.f44822e = null;
        StringBuilder sb = new StringBuilder();
        sb.append(" stream_switch end at ");
        sb.append(this.f44820c);
        sb.append(" stop ts ");
        sb.append(this.f44825h);
        sb.append(" start ts ");
        sb.append(this.f44824g);
        sb.append(" diff ts ");
        long j = this.f44825h;
        long j2 = this.f44824g;
        sb.append(j > j2 ? j - j2 : j2 - j);
        TXCLog.m29913w("TXCMultiStreamDownloader", sb.toString());
    }

    /* renamed from: a */
    void m28153a(TXIStreamDownloader tXIStreamDownloader, boolean z) {
        AbstractC12867a aVar = this.f44823f;
        if (aVar != null) {
            aVar.onSwitchFinish(tXIStreamDownloader, z);
        }
    }

    /* renamed from: a */
    long m28155a(long j) {
        C12868b bVar = this.f44819b;
        if (bVar != null) {
            bVar.m28143b(this.f44820c);
        }
        TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch delay stop begin from " + this.f44820c);
        return this.f44820c;
    }

    /* renamed from: b */
    void m28149b(long j) {
        this.f44824g = j;
    }

    /* renamed from: c */
    void m28148c(long j) {
        this.f44825h = j;
    }

    @Override // com.tencent.liteav.network.AbstractC12874h
    public void onPullAudio(C12454a aVar) {
        AbstractC12874h hVar = this.f44818a;
        if (hVar != null) {
            hVar.onPullAudio(aVar);
        }
    }

    @Override // com.tencent.liteav.network.AbstractC12874h
    public void onPullNAL(C12455b bVar) {
        this.f44820c = bVar.pts;
        if (bVar.nalType == 0) {
            this.f44821d = bVar.pts;
        }
        AbstractC12874h hVar = this.f44818a;
        if (hVar != null) {
            hVar.onPullNAL(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.network.d$b */
    /* loaded from: classes5.dex */
    public static class C12868b implements AbstractC12414a, AbstractC12874h {

        /* renamed from: a */
        private final int f44826a = 2;

        /* renamed from: b */
        private long f44827b = 0;

        /* renamed from: c */
        private long f44828c = 0;

        /* renamed from: d */
        private int f44829d = 0;

        /* renamed from: e */
        private boolean f44830e = false;

        /* renamed from: f */
        private long f44831f = 0;

        /* renamed from: g */
        private long f44832g = 0;

        /* renamed from: h */
        private long f44833h = 0;

        /* renamed from: i */
        private ArrayList<C12455b> f44834i = new ArrayList<>();

        /* renamed from: j */
        private ArrayList<C12454a> f44835j = new ArrayList<>();

        /* renamed from: k */
        private TXIStreamDownloader f44836k;

        /* renamed from: l */
        private WeakReference<C12866d> f44837l;

        /* renamed from: m */
        private AbstractC12874h f44838m;

        public C12868b(TXIStreamDownloader tXIStreamDownloader, C12866d dVar) {
            this.f44836k = null;
            this.f44837l = new WeakReference<>(dVar);
            this.f44836k = tXIStreamDownloader;
            this.f44836k.setListener(this);
        }

        /* renamed from: a */
        public void m28147a(long j) {
            this.f44829d = 0;
            this.f44827b = j;
            this.f44836k.setListener(this);
            this.f44836k.setNotifyListener(this);
        }

        /* renamed from: b */
        public void m28143b(long j) {
            this.f44827b = 0L;
            this.f44831f = j;
            this.f44833h = 0L;
            this.f44832g = 0L;
            TXIStreamDownloader tXIStreamDownloader = this.f44836k;
            if (tXIStreamDownloader != null && this.f44831f == 0) {
                tXIStreamDownloader.stopDownload();
                this.f44836k = null;
            }
        }

        /* renamed from: a */
        public void m28144a(AbstractC12874h hVar) {
            this.f44838m = hVar;
        }

        @Override // com.tencent.liteav.network.AbstractC12874h
        public void onPullAudio(C12454a aVar) {
            if (this.f44827b > 0) {
                m28146a(aVar);
            } else if (this.f44831f > 0) {
                m28142b(aVar);
            } else {
                AbstractC12874h hVar = this.f44838m;
                if (hVar != null) {
                    hVar.onPullAudio(aVar);
                }
            }
        }

        @Override // com.tencent.liteav.network.AbstractC12874h
        public void onPullNAL(C12455b bVar) {
            if (bVar != null) {
                if (this.f44827b > 0) {
                    m28145a(bVar);
                } else if (this.f44831f > 0) {
                    m28141b(bVar);
                } else {
                    AbstractC12874h hVar = this.f44838m;
                    if (hVar != null) {
                        hVar.onPullNAL(bVar);
                    }
                }
            }
        }

        /* renamed from: a */
        private void m28146a(C12454a aVar) {
            if (aVar == null || aVar.timestamp < this.f44828c || aVar.timestamp < this.f44827b) {
                return;
            }
            if (this.f44838m == null || this.f44828c <= 0 || aVar.timestamp < this.f44828c) {
                this.f44835j.add(aVar);
            } else {
                this.f44838m.onPullAudio(aVar);
            }
        }

        /* renamed from: b */
        private void m28142b(C12454a aVar) {
            if (this.f44833h <= 0) {
                if (this.f44832g <= 0 || aVar == null || aVar.timestamp < this.f44832g) {
                    AbstractC12874h hVar = this.f44838m;
                    if (hVar != null) {
                        hVar.onPullAudio(aVar);
                        return;
                    }
                    return;
                }
                this.f44833h = aVar.timestamp;
            }
        }

        /* renamed from: a */
        private void m28145a(C12455b bVar) {
            C12866d dVar = this.f44837l.get();
            if (bVar.nalType == 0 && !this.f44830e) {
                this.f44829d++;
                if (dVar != null && (dVar.f44821d <= bVar.pts || this.f44829d == 2)) {
                    this.f44827b = dVar.m28155a(bVar.pts);
                    this.f44830e = true;
                }
                if (dVar != null) {
                    TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch pre start begin gop " + this.f44829d + " last iframe ts " + dVar.f44821d + " pts " + bVar.pts + " from " + this.f44827b + " type " + bVar.nalType);
                }
            }
            if (this.f44830e) {
                if (dVar != null) {
                    dVar.m28149b(bVar.pts);
                }
                if (bVar.pts >= this.f44827b) {
                    if (bVar.nalType == 0 && this.f44828c == 0) {
                        this.f44828c = bVar.pts;
                        TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch pre start end " + bVar.pts + " from " + this.f44827b + " type " + bVar.nalType);
                    }
                    if (this.f44828c <= 0) {
                        return;
                    }
                    if (this.f44838m != null) {
                        if (!this.f44835j.isEmpty()) {
                            Iterator<C12454a> it2 = this.f44835j.iterator();
                            while (it2.hasNext()) {
                                C12454a next = it2.next();
                                if (next.timestamp >= this.f44828c) {
                                    TXCLog.m29915i("TXCMultiStreamDownloader", " stream_switch pre start cache audio pts " + next.timestamp + " from " + this.f44828c);
                                    this.f44838m.onPullAudio(next);
                                }
                            }
                            TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch pre start end audio cache  " + this.f44835j.size());
                            this.f44835j.clear();
                        }
                        if (!this.f44834i.isEmpty()) {
                            TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch pre start end video cache  " + this.f44834i.size());
                            Iterator<C12455b> it3 = this.f44834i.iterator();
                            while (it3.hasNext()) {
                                this.f44838m.onPullNAL(it3.next());
                            }
                            this.f44834i.clear();
                        }
                        this.f44838m.onPullNAL(bVar);
                        this.f44838m = null;
                        if (dVar != null) {
                            dVar.m28153a(this.f44836k, true);
                        }
                        this.f44836k.setNotifyListener(null);
                        return;
                    }
                    TXCLog.m29915i("TXCMultiStreamDownloader", " stream_switch pre start cache video pts " + bVar.pts + " from " + this.f44828c + " type " + bVar.nalType);
                    this.f44834i.add(bVar);
                }
            }
        }

        /* renamed from: b */
        private void m28141b(C12455b bVar) {
            C12866d dVar = this.f44837l.get();
            if (dVar != null) {
                dVar.m28148c(bVar.pts);
            }
            if (bVar.pts >= this.f44831f) {
                if (bVar.nalType == 0) {
                    this.f44832g = bVar.pts;
                }
                if (this.f44832g <= 0) {
                    AbstractC12874h hVar = this.f44838m;
                    if (hVar != null) {
                        hVar.onPullNAL(bVar);
                    }
                } else if (this.f44833h > 0) {
                    TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch delay stop end video pts " + this.f44832g + " audio ts " + this.f44833h + " from " + this.f44831f);
                    if (dVar != null) {
                        dVar.m28150b();
                    }
                    this.f44838m = null;
                    this.f44836k.setListener(null);
                    this.f44836k.stopDownload();
                } else {
                    TXCLog.m29913w("TXCMultiStreamDownloader", " stream_switch delay stop video end wait audio end video pts " + bVar.pts + " from " + this.f44831f + " type " + bVar.nalType);
                }
            } else {
                AbstractC12874h hVar2 = this.f44838m;
                if (hVar2 != null) {
                    hVar2.onPullNAL(bVar);
                }
            }
        }

        @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
        public void onNotifyEvent(int i, Bundle bundle) {
            if (i == 12012 || i == 12011) {
                C12866d dVar = this.f44837l.get();
                if (dVar != null) {
                    dVar.m28153a(this.f44836k, false);
                }
                this.f44836k.setNotifyListener(null);
            }
        }
    }
}
