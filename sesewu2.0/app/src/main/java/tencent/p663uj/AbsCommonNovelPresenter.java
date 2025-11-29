package tencent.p663uj;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import tencent.p143ds.SingleFromCallable;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p507pi.ManManLuHandler;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p632tj.INovelReaderPresenter;
import tencent.p632tj.INovelReaderUI;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.uj.g */
/* loaded from: classes.dex */
public abstract class AbsCommonNovelPresenter implements INovelReaderPresenter {

    /* renamed from: a */
    public String f21496a = "";

    /* renamed from: b */
    public String f21497b = "";

    /* renamed from: c */
    public String f21498c = "";

    /* renamed from: d */
    public CompositeDisposable f21499d;

    /* renamed from: e */
    public INovelReaderUI f21500e;

    @Override // tencent.p632tj.INovelReaderPresenter
    /* renamed from: a */
    public void mo3017a() {
        final String str = this.f21496a;
        CompositeDisposable aVar = this.f21499d;
        if (aVar != null) {
            aVar.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.uj.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AbsCommonNovelPresenter gVar = AbsCommonNovelPresenter.this;
                    C5964j.m2153e(gVar, "this$0");
                    return Boolean.valueOf(new File(gVar.f21498c).exists());
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.uj.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    final AbsCommonNovelPresenter gVar = AbsCommonNovelPresenter.this;
                    final String str2 = str;
                    Boolean bool = (Boolean) obj;
                    C5964j.m2153e(gVar, "this$0");
                    C5964j.m2153e(str2, "$url");
                    C5964j.m2154d(bool, "it");
                    if (bool.booleanValue()) {
                        INovelReaderUI cVar = gVar.f21500e;
                        if (cVar != null) {
                            cVar.mo3298j(gVar.f21498c);
                            return;
                        }
                        return;
                    }
                    final String str3 = gVar.f21498c;
                    CompositeDisposable aVar2 = gVar.f21499d;
                    if (aVar2 != null) {
                        aVar2.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.uj.b
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x010f -> B:60:0x0129). Please submit an issue!!! */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                FileOutputStream fileOutputStream;
                                Throwable th;
                                Exception e;
                                AbsCommonNovelPresenter gVar2 = AbsCommonNovelPresenter.this;
                                String str4 = str2;
                                String str5 = str3;
                                C5964j.m2153e(gVar2, "this$0");
                                C5964j.m2153e(str4, "$url");
                                C5964j.m2153e(str5, "$novelSavePath");
                                C5964j.m2153e(str4, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                                C5964j.m2153e(str5, "novelSavePath");
                                HttpUrl j = HttpUrl.m7584j(str4);
                                Request.C2780a aVar3 = new Request.C2780a();
                                aVar3.m7656g(j);
                                String f = j.m7588f();
                                C5964j.m2154d(f, "httpUrl.encodedPath()");
                                ManManLuHandler aVar4 = ManManLuHandler.f17258a;
                                String substring = f.substring(1);
                                C5964j.m2154d(substring, "this as java.lang.String).substring(startIndex)");
                                Map<String, String> c = ManManLuHandler.m4902c(substring);
                                aVar3.f12106c.m7594e("user-agent");
                                for (Map.Entry entry : ((LinkedHashMap) c).entrySet()) {
                                    aVar3.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
                                }
                                if (OkHttpUtils.f19853a == null) {
                                    OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                    bVar.m7673c(5000L, timeUnit);
                                    bVar.m7672d(5000L, timeUnit);
                                    bVar.m7670f(5000L, timeUnit);
                                    bVar.m7671e(OkHttpUtils.m3800B());
                                    OkHttpUtils.f19853a = new OkHttpClient(bVar);
                                }
                                OkHttpClient a0Var = OkHttpUtils.f19853a;
                                C5964j.m2154d(a0Var, "getOkHttpClient()");
                                C2793i0 b = ((RealCall) a0Var.mo7644a(aVar3.m7662a())).m7667b();
                                if (b.f12173c == 200) {
                                    AbstractC2797k0 k0Var = b.f12177g;
                                    C5964j.m2155c(k0Var);
                                    InputStream q = k0Var.m7632q();
                                    FileOutputStream fileOutputStream2 = null;
                                    try {
                                        try {
                                            try {
                                                File file = new File(str5);
                                                if (!file.getParentFile().exists()) {
                                                    file.getParentFile().mkdirs();
                                                }
                                                fileOutputStream = new FileOutputStream(str5);
                                            } catch (Exception e2) {
                                                e = e2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileOutputStream = fileOutputStream2;
                                        }
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int read = q.read(bArr);
                                            if (read != -1) {
                                                fileOutputStream.write(bArr, 0, read);
                                            } else {
                                                try {
                                                    break;
                                                } catch (IOException e4) {
                                                    e4.printStackTrace();
                                                }
                                            }
                                        }
                                        q.close();
                                        fileOutputStream.close();
                                    } catch (Exception e5) {
                                        e = e5;
                                        fileOutputStream2 = fileOutputStream;
                                        e.printStackTrace();
                                        if (q != null) {
                                            try {
                                                q.close();
                                            } catch (IOException e6) {
                                                e6.printStackTrace();
                                            }
                                        }
                                        if (fileOutputStream2 != null) {
                                            fileOutputStream2.close();
                                        }
                                        return Unit.f15028a;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (q != null) {
                                            try {
                                                q.close();
                                            } catch (IOException e7) {
                                                e7.printStackTrace();
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e8) {
                                                e8.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                return Unit.f15028a;
                            }
                        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.uj.c
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj2) {
                                AbsCommonNovelPresenter gVar2 = AbsCommonNovelPresenter.this;
                                String str4 = str3;
                                Unit mVar = (Unit) obj2;
                                C5964j.m2153e(gVar2, "this$0");
                                C5964j.m2153e(str4, "$novelSavePath");
                                INovelReaderUI cVar2 = gVar2.f21500e;
                                if (cVar2 != null) {
                                    cVar2.mo3298j(str4);
                                }
                            }
                        }, new AbstractC5960c() { // from class: tencent.uj.d
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj2) {
                                AbsCommonNovelPresenter gVar2 = AbsCommonNovelPresenter.this;
                                Throwable th = (Throwable) obj2;
                                C5964j.m2153e(gVar2, "this$0");
                                INovelReaderUI cVar2 = gVar2.f21500e;
                                if (cVar2 != null) {
                                    cVar2.mo3300d();
                                }
                            }
                        }));
                    } else {
                        C5964j.m2147k("disposables");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.uj.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    AbsCommonNovelPresenter gVar = AbsCommonNovelPresenter.this;
                    Throwable th = (Throwable) obj;
                    C5964j.m2153e(gVar, "this$0");
                    INovelReaderUI cVar = gVar.f21500e;
                    if (cVar != null) {
                        cVar.mo3300d();
                    }
                }
            }));
        } else {
            C5964j.m2147k("disposables");
            throw null;
        }
    }

    @Override // tencent.p632tj.INovelReaderPresenter
    /* renamed from: b */
    public void mo3016b() {
    }

    @Override // tencent.p632tj.INovelReaderPresenter
    /* renamed from: c */
    public void mo3015c(String str, CompositeDisposable aVar, INovelReaderUI cVar) {
        C5964j.m2153e(str, "param");
        C5964j.m2153e(aVar, "disposables");
        C5964j.m2153e(cVar, "ui");
        this.f21496a = str;
        this.f21497b = String.valueOf(str.hashCode());
        this.f21498c = C5964j.m2149i(AbstractApplicationC3661k.f15444c.getExternalCacheDir() + "/novel/", this.f21497b);
        this.f21499d = aVar;
        this.f21500e = cVar;
    }
}
