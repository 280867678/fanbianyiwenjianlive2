package com.liulishuo.okdownload;

import android.annotation.SuppressLint;
import android.content.Context;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BreakpointStore;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p384d.CallbackDispatcher;
import com.liulishuo.okdownload.p380a.p384d.DownloadDispatcher;
import com.liulishuo.okdownload.p380a.p385e.DownloadStrategy;
import com.liulishuo.okdownload.p380a.p387g.DownloadOutputStream;
import com.liulishuo.okdownload.p380a.p387g.DownloadUriOutputStream;
import com.liulishuo.okdownload.p380a.p387g.ProcessFileStrategy;

/* renamed from: com.liulishuo.okdownload.e */
/* loaded from: classes.dex */
public class OkDownload {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    static volatile OkDownload f16959a;

    /* renamed from: b */
    DownloadMonitor f16960b;

    /* renamed from: c */
    private final DownloadDispatcher f16961c;

    /* renamed from: d */
    private final CallbackDispatcher f16962d;

    /* renamed from: e */
    private final BreakpointStore f16963e;

    /* renamed from: f */
    private final DownloadConnection.AbstractC3614b f16964f;

    /* renamed from: g */
    private final DownloadOutputStream.AbstractC3636a f16965g;

    /* renamed from: h */
    private final ProcessFileStrategy f16966h;

    /* renamed from: i */
    private final DownloadStrategy f16967i;

    /* renamed from: j */
    private final Context f16968j;

    OkDownload(Context context, DownloadDispatcher bVar, CallbackDispatcher aVar, DownloadStore eVar, DownloadConnection.AbstractC3614b bVar2, DownloadOutputStream.AbstractC3636a aVar2, ProcessFileStrategy eVar2, DownloadStrategy gVar) {
        this.f16968j = context;
        this.f16961c = bVar;
        this.f16962d = aVar;
        this.f16963e = eVar;
        this.f16964f = bVar2;
        this.f16965g = aVar2;
        this.f16966h = eVar2;
        this.f16967i = gVar;
        this.f16961c.m7228a(C3609c.m7271a(eVar));
    }

    /* renamed from: a */
    public DownloadDispatcher m7027a() {
        return this.f16961c;
    }

    /* renamed from: b */
    public CallbackDispatcher m7025b() {
        return this.f16962d;
    }

    /* renamed from: c */
    public BreakpointStore m7024c() {
        return this.f16963e;
    }

    /* renamed from: d */
    public DownloadConnection.AbstractC3614b m7023d() {
        return this.f16964f;
    }

    /* renamed from: e */
    public DownloadOutputStream.AbstractC3636a m7022e() {
        return this.f16965g;
    }

    /* renamed from: f */
    public ProcessFileStrategy m7021f() {
        return this.f16966h;
    }

    /* renamed from: g */
    public DownloadStrategy m7020g() {
        return this.f16967i;
    }

    /* renamed from: h */
    public Context m7019h() {
        return this.f16968j;
    }

    /* renamed from: a */
    public void m7026a(DownloadMonitor bVar) {
        this.f16960b = bVar;
    }

    /* renamed from: i */
    public DownloadMonitor m7018i() {
        return this.f16960b;
    }

    /* renamed from: j */
    public static OkDownload m7017j() {
        if (f16959a == null) {
            synchronized (OkDownload.class) {
                if (f16959a == null) {
                    if (OkDownloadProvider.f16694a != null) {
                        f16959a = new C3647a(OkDownloadProvider.f16694a).m7016a();
                    } else {
                        throw new IllegalStateException("context == null");
                    }
                }
            }
        }
        return f16959a;
    }

    /* compiled from: OkDownload.java */
    /* renamed from: com.liulishuo.okdownload.e$a */
    /* loaded from: classes.dex */
    public static class C3647a {

        /* renamed from: a */
        private DownloadDispatcher f16969a;

        /* renamed from: b */
        private CallbackDispatcher f16970b;

        /* renamed from: c */
        private DownloadStore f16971c;

        /* renamed from: d */
        private DownloadConnection.AbstractC3614b f16972d;

        /* renamed from: e */
        private ProcessFileStrategy f16973e;

        /* renamed from: f */
        private DownloadStrategy f16974f;

        /* renamed from: g */
        private DownloadOutputStream.AbstractC3636a f16975g;

        /* renamed from: h */
        private DownloadMonitor f16976h;

        /* renamed from: i */
        private final Context f16977i;

        public C3647a(Context context) {
            this.f16977i = context.getApplicationContext();
        }

        /* renamed from: a */
        public OkDownload m7016a() {
            if (this.f16969a == null) {
                this.f16969a = new DownloadDispatcher();
            }
            if (this.f16970b == null) {
                this.f16970b = new CallbackDispatcher();
            }
            if (this.f16971c == null) {
                this.f16971c = C3609c.m7276a(this.f16977i);
            }
            if (this.f16972d == null) {
                this.f16972d = C3609c.m7278a();
            }
            if (this.f16975g == null) {
                this.f16975g = new DownloadUriOutputStream.C3637a();
            }
            if (this.f16973e == null) {
                this.f16973e = new ProcessFileStrategy();
            }
            if (this.f16974f == null) {
                this.f16974f = new DownloadStrategy();
            }
            OkDownload eVar = new OkDownload(this.f16977i, this.f16969a, this.f16970b, this.f16971c, this.f16972d, this.f16975g, this.f16973e, this.f16974f);
            eVar.m7026a(this.f16976h);
            C3609c.m7258b("OkDownload", "downloadStore[" + this.f16971c + "] connectionFactory[" + this.f16972d);
            return eVar;
        }
    }
}
