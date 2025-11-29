package e.t.a.f;

import android.app.Dialog;
import android.text.TextUtils;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.NobilityDownLoadEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.k;
import e.t.a.i.q;
import f.a.m;
import f.a.p;
import f.a.r;
import java.io.File;
import java.util.List;
import okhttp3.ResponseBody;

/* compiled from: NobilityDownLoadManager.java */
/* loaded from: classes2.dex */
public class n {

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<List<NobilityDownLoadEntity>> {
        public a() {
        }

        public void accept(List<NobilityDownLoadEntity> list) {
            if (!(list == null || list.isEmpty())) {
                for (NobilityDownLoadEntity nobilityDownLoadEntity : list) {
                    if (n.this.d(nobilityDownLoadEntity.type) && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                        n nVar = n.this;
                        nVar.a(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, nVar.a(nobilityDownLoadEntity.type));
                    }
                }
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class b extends HttpResultFunction<List<NobilityDownLoadEntity>> {
        public b(n nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<NobilityDownLoadEntity>> {
        public c(n nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<NobilityDownLoadEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f11841b;

        public d(int i2) {
            this.f11841b = i2;
        }

        /* renamed from: a */
        public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
            if (nobilityDownLoadEntity != null && n.this.d(nobilityDownLoadEntity.type) && nobilityDownLoadEntity.type == this.f11841b && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                n nVar = n.this;
                nVar.a(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, nVar.a(nobilityDownLoadEntity.type));
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<List<NobilityDownLoadEntity>> {
        public e(n nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<NobilityDownLoadEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Dialog f11843b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f11844c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f11845d;

        public f(Dialog dialog, ResultCallBack resultCallBack, int i2) {
            this.f11843b = dialog;
            this.f11844c = resultCallBack;
            this.f11845d = i2;
        }

        /* renamed from: a */
        public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
            if (nobilityDownLoadEntity != null) {
                if (!n.this.d(nobilityDownLoadEntity.type)) {
                    ResultCallBack resultCallBack = this.f11844c;
                    if (resultCallBack != null) {
                        resultCallBack.onError(0, "");
                    }
                } else if (nobilityDownLoadEntity.type != this.f11845d || TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                    ResultCallBack resultCallBack2 = this.f11844c;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onError(0, "");
                    }
                } else {
                    n nVar = n.this;
                    nVar.a(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, nVar.a(nobilityDownLoadEntity.type), this.f11844c);
                }
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onComplete() {
            super.onComplete();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            ResultCallBack resultCallBack = this.f11844c;
            if (resultCallBack != null) {
                resultCallBack.onError(0, th.getMessage());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            Dialog dialog = this.f11843b;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class g extends ServerResultFunction<List<NobilityDownLoadEntity>> {
        public g(n nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class h extends SimpleRxObserver<File> {
        public h(n nVar) {
        }

        /* renamed from: a */
        public void accept(File file) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class i extends SimpleRxObserver<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f11847b;

        public i(n nVar, ResultCallBack resultCallBack) {
            this.f11847b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(File file) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onComplete() {
            super.onComplete();
            ResultCallBack resultCallBack = this.f11847b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess("");
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            ResultCallBack resultCallBack = this.f11847b;
            if (resultCallBack != null) {
                resultCallBack.onError(0, th.getMessage());
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* loaded from: classes2.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public static final n f11848a = new n(null);
    }

    public /* synthetic */ n(a aVar) {
        this();
    }

    public static n b() {
        return j.f11848a;
    }

    public final String c(int i2) {
        return "nobilityName_" + i2;
    }

    public final boolean d(int i2) {
        if (i2 == 1 || i2 == 2) {
            return false;
        }
        return !k.j(b(i2));
    }

    public void e(final int i2) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).c(new e(this)).a(new f.a.a0.h() { // from class: e.t.a.f.b
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return n.this.a(i2, (List) obj);
                }
            }).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new d(i2));
        }
    }

    public n() {
    }

    public /* synthetic */ p b(int i2, List list) throws Exception {
        return m.a(a(list, i2));
    }

    public void a() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).c(new c(this)).d(new b(this)).g(new RetryWithDelayUtils(3, 5)).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new a());
        }
    }

    public String b(int i2) {
        return GiftConfig.INSTANCE.nobilityAnimResRootPath + a(i2);
    }

    public /* synthetic */ p a(int i2, List list) throws Exception {
        return m.a(a(list, i2));
    }

    public void a(final int i2, Dialog dialog, ResultCallBack<String> resultCallBack) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).c(new g(this)).a(new f.a.a0.h() { // from class: e.t.a.f.c
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return n.this.b(i2, (List) obj);
                }
            }).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new f(dialog, resultCallBack, i2));
        }
    }

    public final void a(String str, final String str2, final String str3) {
        if (AppUtils.isDownloadService()) {
            e.t.a.f.i.c().a().downLoadFile(GlideUtils.formatDownUrl(str)).c(new f.a.a0.h() { // from class: e.t.a.f.e
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    File a2;
                    a2 = k.a((ResponseBody) obj, str2, str3);
                    return a2;
                }
            }).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new h(this));
        }
    }

    public final void a(String str, final String str2, final String str3, ResultCallBack<String> resultCallBack) {
        if (AppUtils.isDownloadService()) {
            e.t.a.f.i.c().a().downLoadFile(GlideUtils.formatDownUrl(str)).c(new f.a.a0.h() { // from class: e.t.a.f.d
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    File a2;
                    a2 = k.a((ResponseBody) obj, str2, str3);
                    return a2;
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new i(this, resultCallBack));
        }
    }

    public String a(int i2) {
        return q.a(c(i2)) + ".svga";
    }

    public final NobilityDownLoadEntity a(List<NobilityDownLoadEntity> list, int i2) {
        NobilityDownLoadEntity nobilityDownLoadEntity = new NobilityDownLoadEntity();
        for (NobilityDownLoadEntity nobilityDownLoadEntity2 : list) {
            if (nobilityDownLoadEntity2.type == i2) {
                return nobilityDownLoadEntity2;
            }
        }
        return nobilityDownLoadEntity;
    }
}
