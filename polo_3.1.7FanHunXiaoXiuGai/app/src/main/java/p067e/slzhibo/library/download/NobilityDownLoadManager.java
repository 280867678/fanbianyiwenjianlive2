package p067e.slzhibo.library.download;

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
import java.io.File;
import java.util.List;
import okhttp3.ResponseBody;
import p067e.slzhibo.library.utils.C6014k;
import p067e.slzhibo.library.utils.MD5Utils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.f.n */
/* loaded from: classes2.dex */
public class NobilityDownLoadManager {

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$a */
    /* loaded from: classes2.dex */
    public class C4820a extends SimpleRxObserver<List<NobilityDownLoadEntity>> {
        public C4820a() {
        }

        public void accept(List<NobilityDownLoadEntity> list) {
            if (!(list == null || list.isEmpty())) {
                for (NobilityDownLoadEntity nobilityDownLoadEntity : list) {
                    if (NobilityDownLoadManager.this.m4357d(nobilityDownLoadEntity.type) && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                        NobilityDownLoadManager nVar = NobilityDownLoadManager.this;
                        nVar.m4366a(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, nVar.m4372a(nobilityDownLoadEntity.type));
                    }
                }
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$b */
    /* loaded from: classes2.dex */
    public class C4821b extends HttpResultFunction<List<NobilityDownLoadEntity>> {
        public C4821b(NobilityDownLoadManager nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$c */
    /* loaded from: classes2.dex */
    public class C4822c extends ServerResultFunction<List<NobilityDownLoadEntity>> {
        public C4822c(NobilityDownLoadManager nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$d */
    /* loaded from: classes2.dex */
    public class C4823d extends SimpleRxObserver<NobilityDownLoadEntity> {

        /* renamed from: b */
        public final /* synthetic */ int f17633b;

        public C4823d(int i) {
            this.f17633b = i;
        }

        /* renamed from: a */
        public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
            if (nobilityDownLoadEntity != null && NobilityDownLoadManager.this.m4357d(nobilityDownLoadEntity.type) && nobilityDownLoadEntity.type == this.f17633b && !TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                NobilityDownLoadManager nVar = NobilityDownLoadManager.this;
                nVar.m4366a(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, nVar.m4372a(nobilityDownLoadEntity.type));
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$e */
    /* loaded from: classes2.dex */
    public class C4824e extends ServerResultFunction<List<NobilityDownLoadEntity>> {
        public C4824e(NobilityDownLoadManager nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$f */
    /* loaded from: classes2.dex */
    public class C4825f extends SimpleRxObserver<NobilityDownLoadEntity> {

        /* renamed from: b */
        public final /* synthetic */ Dialog f17635b;

        /* renamed from: c */
        public final /* synthetic */ ResultCallBack f17636c;

        /* renamed from: d */
        public final /* synthetic */ int f17637d;

        public C4825f(Dialog dialog, ResultCallBack resultCallBack, int i) {
            this.f17635b = dialog;
            this.f17636c = resultCallBack;
            this.f17637d = i;
        }

        /* renamed from: a */
        public void accept(NobilityDownLoadEntity nobilityDownLoadEntity) {
            if (nobilityDownLoadEntity != null) {
                if (!NobilityDownLoadManager.this.m4357d(nobilityDownLoadEntity.type)) {
                    ResultCallBack resultCallBack = this.f17636c;
                    if (resultCallBack != null) {
                        resultCallBack.onError(0, "");
                    }
                } else if (nobilityDownLoadEntity.type != this.f17637d || TextUtils.isEmpty(nobilityDownLoadEntity.animalUrl)) {
                    ResultCallBack resultCallBack2 = this.f17636c;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onError(0, "");
                    }
                } else {
                    NobilityDownLoadManager nVar = NobilityDownLoadManager.this;
                    nVar.m4365a(nobilityDownLoadEntity.animalUrl, GiftConfig.INSTANCE.nobilityAnimResRootPath, nVar.m4372a(nobilityDownLoadEntity.type), this.f17636c);
                }
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onComplete() {
            super.onComplete();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            ResultCallBack resultCallBack = this.f17636c;
            if (resultCallBack != null) {
                resultCallBack.onError(0, th.getMessage());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            Dialog dialog = this.f17635b;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$g */
    /* loaded from: classes2.dex */
    public class C4826g extends ServerResultFunction<List<NobilityDownLoadEntity>> {
        public C4826g(NobilityDownLoadManager nVar) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$h */
    /* loaded from: classes2.dex */
    public class C4827h extends SimpleRxObserver<File> {
        public C4827h(NobilityDownLoadManager nVar) {
        }

        /* renamed from: a */
        public void accept(File file) {
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$i */
    /* loaded from: classes2.dex */
    public class C4828i extends SimpleRxObserver<File> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f17639b;

        public C4828i(NobilityDownLoadManager nVar, ResultCallBack resultCallBack) {
            this.f17639b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(File file) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onComplete() {
            super.onComplete();
            ResultCallBack resultCallBack = this.f17639b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess("");
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            ResultCallBack resultCallBack = this.f17639b;
            if (resultCallBack != null) {
                resultCallBack.onError(0, th.getMessage());
            }
        }
    }

    /* compiled from: NobilityDownLoadManager.java */
    /* renamed from: e.t.a.f.n$j */
    /* loaded from: classes2.dex */
    public static class C4829j {

        /* renamed from: a */
        public static final NobilityDownLoadManager f17640a = new NobilityDownLoadManager(null);
    }

    public /* synthetic */ NobilityDownLoadManager(C4820a aVar) {
        this();
    }

    /* renamed from: b */
    public static NobilityDownLoadManager m4362b() {
        return C4829j.f17640a;
    }

    /* renamed from: c */
    public final String m4358c(int i) {
        return "nobilityName_" + i;
    }

    /* renamed from: d */
    public final boolean m4357d(int i) {
        if (i == 1 || i == 2) {
            return false;
        }
        return !C6014k.m1336j(m4361b(i));
    }

    /* renamed from: e */
    public void m4356e(final int i) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).m484c(new C4824e(this)).m522a(new Function() { // from class: e.t.a.f.b
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return NobilityDownLoadManager.this.m4370a(i, (List) obj);
                }
            }).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4823d(i));
        }
    }

    public NobilityDownLoadManager() {
    }

    /* renamed from: b */
    public /* synthetic */ ObservableSource m4360b(int i, List list) throws Exception {
        return Observable.m503a(m4363a(list, i));
    }

    /* renamed from: a */
    public void m4373a() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).m484c(new C4822c(this)).m479d(new C4821b(this)).m472g(new RetryWithDelayUtils(3, 5)).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4820a());
        }
    }

    /* renamed from: b */
    public String m4361b(int i) {
        return GiftConfig.INSTANCE.nobilityAnimResRootPath + m4372a(i);
    }

    /* renamed from: a */
    public /* synthetic */ ObservableSource m4370a(int i, List list) throws Exception {
        return Observable.m503a(m4363a(list, i));
    }

    /* renamed from: a */
    public void m4371a(final int i, Dialog dialog, ResultCallBack<String> resultCallBack) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getNobilitySourceListService(new RequestParams().getDefaultParams()).m484c(new C4826g(this)).m522a(new Function() { // from class: e.t.a.f.c
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return NobilityDownLoadManager.this.m4360b(i, (List) obj);
                }
            }).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C4825f(dialog, resultCallBack, i));
        }
    }

    /* renamed from: a */
    public final void m4366a(String str, final String str2, final String str3) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.m4414c().m4417a().downLoadFile(GlideUtils.formatDownUrl(str)).m484c(new Function() { // from class: e.t.a.f.e
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    File a;
                    a = C6014k.m1351a((ResponseBody) obj, str2, str3);
                    return a;
                }
            }).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4827h(this));
        }
    }

    /* renamed from: a */
    public final void m4365a(String str, final String str2, final String str3, ResultCallBack<String> resultCallBack) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.m4414c().m4417a().downLoadFile(GlideUtils.formatDownUrl(str)).m484c(new Function() { // from class: e.t.a.f.d
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    File a;
                    a = C6014k.m1351a((ResponseBody) obj, str2, str3);
                    return a;
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C4828i(this, resultCallBack));
        }
    }

    /* renamed from: a */
    public String m4372a(int i) {
        return MD5Utils.m1145a(m4358c(i)) + ".svga";
    }

    /* renamed from: a */
    public final NobilityDownLoadEntity m4363a(List<NobilityDownLoadEntity> list, int i) {
        NobilityDownLoadEntity nobilityDownLoadEntity = new NobilityDownLoadEntity();
        for (NobilityDownLoadEntity nobilityDownLoadEntity2 : list) {
            if (nobilityDownLoadEntity2.type == i) {
                return nobilityDownLoadEntity2;
            }
        }
        return nobilityDownLoadEntity;
    }
}
