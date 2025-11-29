package com.tencent.liteav.network;

import android.os.Bundle;
import com.tencent.liteav.basic.log.TXCLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;

/* compiled from: TXCMultiStreamDownloader.java */
/* loaded from: classes3.dex */
public class d implements h {
    private a f;

    /* renamed from: a  reason: collision with root package name */
    private h f1336a = null;

    /* renamed from: b  reason: collision with root package name */
    private b f1337b = null;
    private long c = 0;
    private long d = 0;
    private b e = null;
    private long g = 0;
    private long h = 0;

    /* compiled from: TXCMultiStreamDownloader.java */
    /* loaded from: classes3.dex */
    public interface a {
        void onSwitchFinish(TXIStreamDownloader tXIStreamDownloader, boolean z);
    }

    public void a(h hVar) {
        this.f1336a = hVar;
    }

    public d(a aVar) {
        this.f = aVar;
    }

    public void a() {
        b bVar = this.f1337b;
        if (bVar != null) {
            bVar.b(0L);
        }
        b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.b(0L);
        }
    }

    public void a(TXIStreamDownloader tXIStreamDownloader, TXIStreamDownloader tXIStreamDownloader2, long j, long j2, String str) {
        this.c = j;
        this.d = j2;
        this.f1337b = new b(tXIStreamDownloader, this);
        this.f1337b.a(this);
        Vector<e> vector = new Vector<>();
        vector.add(new e(str, false));
        tXIStreamDownloader2.setOriginUrl(str);
        tXIStreamDownloader2.startDownload(vector, false, false, tXIStreamDownloader.mEnableMessage);
        this.e = new b(tXIStreamDownloader2, this);
        this.e.a(this.c);
    }

    void b() {
        this.f1337b.a((h) null);
        this.e.a(this);
        this.f1337b = this.e;
        this.e = null;
        StringBuilder sb = new StringBuilder();
        sb.append(" stream_switch end at ");
        sb.append(this.c);
        sb.append(" stop ts ");
        sb.append(this.h);
        sb.append(" start ts ");
        sb.append(this.g);
        sb.append(" diff ts ");
        long j = this.h;
        long j2 = this.g;
        sb.append(j > j2 ? j - j2 : j2 - j);
        TXCLog.w("TXCMultiStreamDownloader", sb.toString());
    }

    void a(TXIStreamDownloader tXIStreamDownloader, boolean z) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.onSwitchFinish(tXIStreamDownloader, z);
        }
    }

    long a(long j) {
        b bVar = this.f1337b;
        if (bVar != null) {
            bVar.b(this.c);
        }
        TXCLog.w("TXCMultiStreamDownloader", " stream_switch delay stop begin from " + this.c);
        return this.c;
    }

    void b(long j) {
        this.g = j;
    }

    void c(long j) {
        this.h = j;
    }

    @Override // com.tencent.liteav.network.h
    public void onPullAudio(com.tencent.liteav.basic.g.a aVar) {
        h hVar = this.f1336a;
        if (hVar != null) {
            hVar.onPullAudio(aVar);
        }
    }

    @Override // com.tencent.liteav.network.h
    public void onPullNAL(com.tencent.liteav.basic.g.b bVar) {
        long j = bVar.pts;
        this.c = j;
        if (bVar.nalType == 0) {
            this.d = j;
        }
        h hVar = this.f1336a;
        if (hVar != null) {
            hVar.onPullNAL(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCMultiStreamDownloader.java */
    /* loaded from: classes3.dex */
    public static class b implements com.tencent.liteav.basic.d.a, h {

        /* renamed from: a  reason: collision with root package name */
        private final int f1338a = 2;

        /* renamed from: b  reason: collision with root package name */
        private long f1339b = 0;
        private long c = 0;
        private int d = 0;
        private boolean e = false;
        private long f = 0;
        private long g = 0;
        private long h = 0;
        private ArrayList<com.tencent.liteav.basic.g.b> i = new ArrayList<>();
        private ArrayList<com.tencent.liteav.basic.g.a> j = new ArrayList<>();
        private TXIStreamDownloader k;
        private WeakReference<d> l;
        private h m;

        public b(TXIStreamDownloader tXIStreamDownloader, d dVar) {
            this.k = null;
            this.l = new WeakReference<>(dVar);
            this.k = tXIStreamDownloader;
            this.k.setListener(this);
        }

        public void a(long j) {
            this.d = 0;
            this.f1339b = j;
            this.k.setListener(this);
            this.k.setNotifyListener(this);
        }

        public void b(long j) {
            this.f1339b = 0L;
            this.f = j;
            this.h = 0L;
            this.g = 0L;
            TXIStreamDownloader tXIStreamDownloader = this.k;
            if (tXIStreamDownloader != null && this.f == 0) {
                tXIStreamDownloader.stopDownload();
                this.k = null;
            }
        }

        public void a(h hVar) {
            this.m = hVar;
        }

        @Override // com.tencent.liteav.network.h
        public void onPullAudio(com.tencent.liteav.basic.g.a aVar) {
            if (this.f1339b > 0) {
                a(aVar);
            } else if (this.f > 0) {
                b(aVar);
            } else {
                h hVar = this.m;
                if (hVar != null) {
                    hVar.onPullAudio(aVar);
                }
            }
        }

        @Override // com.tencent.liteav.network.h
        public void onPullNAL(com.tencent.liteav.basic.g.b bVar) {
            if (bVar != null) {
                if (this.f1339b > 0) {
                    a(bVar);
                } else if (this.f > 0) {
                    b(bVar);
                } else {
                    h hVar = this.m;
                    if (hVar != null) {
                        hVar.onPullNAL(bVar);
                    }
                }
            }
        }

        private void a(com.tencent.liteav.basic.g.a aVar) {
            if (aVar != null) {
                long j = aVar.timestamp;
                long j2 = this.c;
                if (j >= j2 && j >= this.f1339b) {
                    h hVar = this.m;
                    if (hVar == null || j2 <= 0 || j < j2) {
                        this.j.add(aVar);
                    } else {
                        hVar.onPullAudio(aVar);
                    }
                }
            }
        }

        private void b(com.tencent.liteav.basic.g.a aVar) {
            if (this.h <= 0) {
                long j = this.g;
                if (j > 0 && aVar != null) {
                    long j2 = aVar.timestamp;
                    if (j2 >= j) {
                        this.h = j2;
                        return;
                    }
                }
                h hVar = this.m;
                if (hVar != null) {
                    hVar.onPullAudio(aVar);
                }
            }
        }

        private void a(com.tencent.liteav.basic.g.b bVar) {
            d dVar = this.l.get();
            if (bVar.nalType == 0 && !this.e) {
                this.d++;
                if (dVar != null && (dVar.d <= bVar.pts || this.d == 2)) {
                    this.f1339b = dVar.a(bVar.pts);
                    this.e = true;
                }
                if (dVar != null) {
                    TXCLog.w("TXCMultiStreamDownloader", " stream_switch pre start begin gop " + this.d + " last iframe ts " + dVar.d + " pts " + bVar.pts + " from " + this.f1339b + " type " + bVar.nalType);
                }
            }
            if (this.e) {
                if (dVar != null) {
                    dVar.b(bVar.pts);
                }
                long j = bVar.pts;
                if (j >= this.f1339b) {
                    if (bVar.nalType == 0 && this.c == 0) {
                        this.c = j;
                        TXCLog.w("TXCMultiStreamDownloader", " stream_switch pre start end " + bVar.pts + " from " + this.f1339b + " type " + bVar.nalType);
                    }
                    if (this.c <= 0) {
                        return;
                    }
                    if (this.m != null) {
                        if (!this.j.isEmpty()) {
                            Iterator<com.tencent.liteav.basic.g.a> it2 = this.j.iterator();
                            while (it2.hasNext()) {
                                com.tencent.liteav.basic.g.a next = it2.next();
                                if (next.timestamp >= this.c) {
                                    TXCLog.i("TXCMultiStreamDownloader", " stream_switch pre start cache audio pts " + next.timestamp + " from " + this.c);
                                    this.m.onPullAudio(next);
                                }
                            }
                            TXCLog.w("TXCMultiStreamDownloader", " stream_switch pre start end audio cache  " + this.j.size());
                            this.j.clear();
                        }
                        if (!this.i.isEmpty()) {
                            TXCLog.w("TXCMultiStreamDownloader", " stream_switch pre start end video cache  " + this.i.size());
                            Iterator<com.tencent.liteav.basic.g.b> it3 = this.i.iterator();
                            while (it3.hasNext()) {
                                this.m.onPullNAL(it3.next());
                            }
                            this.i.clear();
                        }
                        this.m.onPullNAL(bVar);
                        this.m = null;
                        if (dVar != null) {
                            dVar.a(this.k, true);
                        }
                        this.k.setNotifyListener(null);
                        return;
                    }
                    TXCLog.i("TXCMultiStreamDownloader", " stream_switch pre start cache video pts " + bVar.pts + " from " + this.c + " type " + bVar.nalType);
                    this.i.add(bVar);
                }
            }
        }

        private void b(com.tencent.liteav.basic.g.b bVar) {
            d dVar = this.l.get();
            if (dVar != null) {
                dVar.c(bVar.pts);
            }
            long j = bVar.pts;
            if (j >= this.f) {
                if (bVar.nalType == 0) {
                    this.g = j;
                }
                if (this.g <= 0) {
                    h hVar = this.m;
                    if (hVar != null) {
                        hVar.onPullNAL(bVar);
                    }
                } else if (this.h > 0) {
                    TXCLog.w("TXCMultiStreamDownloader", " stream_switch delay stop end video pts " + this.g + " audio ts " + this.h + " from " + this.f);
                    if (dVar != null) {
                        dVar.b();
                    }
                    this.m = null;
                    this.k.setListener(null);
                    this.k.stopDownload();
                } else {
                    TXCLog.w("TXCMultiStreamDownloader", " stream_switch delay stop video end wait audio end video pts " + bVar.pts + " from " + this.f + " type " + bVar.nalType);
                }
            } else {
                h hVar2 = this.m;
                if (hVar2 != null) {
                    hVar2.onPullNAL(bVar);
                }
            }
        }

        @Override // com.tencent.liteav.basic.d.a
        public void onNotifyEvent(int i, Bundle bundle) {
            if (i == 12012 || i == 12011) {
                d dVar = this.l.get();
                if (dVar != null) {
                    dVar.a(this.k, false);
                }
                this.k.setNotifyListener(null);
            }
        }
    }
}
