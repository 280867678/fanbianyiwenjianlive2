package p067e.slzhibo.library.ui.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.model.HJProductPreUploadEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.io.File;
import java.io.IOException;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IProductContentView;
import p067e.slzhibo.library.utils.C6014k;
import p067e.slzhibo.library.utils.UriUtils;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.v0 */
/* loaded from: classes2.dex */
public class ProductContentPresenter extends BasePresenter<IProductContentView> {

    /* renamed from: e */
    public CompositeDisposable f18412e;

    /* compiled from: ProductContentPresenter.java */
    /* renamed from: e.t.a.h.e.v0$a */
    /* loaded from: classes2.dex */
    public class C5453a extends SimpleRxObserver<HJProductKeyEntity> {
        public C5453a(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(HJProductKeyEntity hJProductKeyEntity) {
            ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3070a(hJProductKeyEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3066j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            ProductContentPresenter.this.m3624b(bVar);
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* renamed from: e.t.a.h.e.v0$b */
    /* loaded from: classes2.dex */
    public class C5454b extends ServerResultFunction<HJProductKeyEntity> {
        public C5454b(ProductContentPresenter v0Var) {
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* renamed from: e.t.a.h.e.v0$c */
    /* loaded from: classes2.dex */
    public class C5455c implements Consumer<HJProductContentEntity> {

        /* compiled from: ProductContentPresenter.java */
        /* renamed from: e.t.a.h.e.v0$c$a */
        /* loaded from: classes2.dex */
        public class C5456a extends SimpleRxObserver<HJProductPreUploadEntity> {

            /* renamed from: b */
            public final /* synthetic */ HJProductContentEntity f18415b;

            /* renamed from: c */
            public final /* synthetic */ File f18416c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C5456a(Context context, boolean z, HJProductContentEntity hJProductContentEntity, File file) {
                super(context, z);
                this.f18415b = hJProductContentEntity;
                this.f18416c = file;
            }

            /* renamed from: a */
            public void accept(HJProductPreUploadEntity hJProductPreUploadEntity) {
                HJProductContentEntity hJProductContentEntity = this.f18415b;
                hJProductContentEntity.objectKey = hJProductPreUploadEntity.objectKey;
                hJProductContentEntity.bucket = hJProductPreUploadEntity.bucket;
                hJProductContentEntity.uploadId = hJProductPreUploadEntity.uploadId;
                hJProductContentEntity.onLineStatus = hJProductPreUploadEntity.uploadStatus;
                ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3071a(this.f18415b, this.f18416c);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3069b(this.f18415b);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                ProductContentPresenter.this.m3624b(bVar);
            }
        }

        /* compiled from: ProductContentPresenter.java */
        /* renamed from: e.t.a.h.e.v0$c$b */
        /* loaded from: classes2.dex */
        public class C5457b extends ServerResultFunction<HJProductPreUploadEntity> {
            public C5457b(C5455c cVar) {
            }
        }

        public C5455c() {
        }

        /* renamed from: a */
        public void accept(HJProductContentEntity hJProductContentEntity) throws IOException {
            File a = UriUtils.m1579a(hJProductContentEntity.getUri());
            ProductContentPresenter.this.f17605a.productPreUploadService(new RequestParams().getProductPreUploadParam(a.getName(), C6014k.m1346c(a))).m484c(new C5457b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5456a(ProductContentPresenter.this.m4432c(), false, hJProductContentEntity, a));
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* renamed from: e.t.a.h.e.v0$d */
    /* loaded from: classes2.dex */
    public class C5458d extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ HJProductContentEntity f18418b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5458d(Context context, boolean z, HJProductContentEntity hJProductContentEntity) {
            super(context, z);
            this.f18418b = hJProductContentEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            HJProductContentEntity hJProductContentEntity = this.f18418b;
            hJProductContentEntity.isUploadComplete = true;
            hJProductContentEntity.uploadStatus = 9;
            ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3072a(this.f18418b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            HJProductContentEntity hJProductContentEntity = this.f18418b;
            hJProductContentEntity.isUploadComplete = false;
            hJProductContentEntity.uploadStatus = 10;
            ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3068c(this.f18418b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            ProductContentPresenter.this.m3624b(bVar);
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* renamed from: e.t.a.h.e.v0$e */
    /* loaded from: classes2.dex */
    public class C5459e extends ServerResultFunction<Object> {
        public C5459e(ProductContentPresenter v0Var) {
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* renamed from: e.t.a.h.e.v0$f */
    /* loaded from: classes2.dex */
    public class C5460f implements ResultCallBack<HttpResultPageModel<HJProductContentEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18420a;

        public C5460f(boolean z) {
            this.f18420a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3067c(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18420a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IProductContentView) ProductContentPresenter.this.m4430e()).mo3073A();
        }
    }

    public ProductContentPresenter(Context context, IProductContentView o0Var) {
        super(context, o0Var);
        if (this.f18412e == null) {
            this.f18412e = new CompositeDisposable();
        }
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public void m3628a(HJProductContentEntity hJProductContentEntity) {
        Observable.m503a(hJProductContentEntity).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).m494b(new C5455c());
    }

    /* renamed from: b */
    public void m3624b(Disposable bVar) {
        CompositeDisposable aVar = this.f18412e;
        if (aVar != null) {
            aVar.mo446b(bVar);
        }
    }

    /* renamed from: i */
    public void m3617i() {
        CompositeDisposable aVar = this.f18412e;
        if (aVar != null) {
            aVar.m449a();
        }
    }

    /* renamed from: j */
    public void m3615j() {
        this.f17605a.productKeyService(new RequestParams().getDefaultParams()).m484c(new C5454b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5453a(m4432c(), false));
    }

    /* renamed from: b */
    public void m3626b(HJProductContentEntity hJProductContentEntity) {
        this.f17605a.productUploadCompleteService(new RequestParams().getProductUploadCompleteParam(hJProductContentEntity.uploadId, String.valueOf(hJProductContentEntity.duration / 1000), String.valueOf(hJProductContentEntity.fileSize))).m484c(new C5459e(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5458d(m4432c(), false, hJProductContentEntity));
    }

    /* renamed from: a */
    public void m3629a(int i, String str, boolean z) {
        m4435a(this.f17605a.getOnLineProductListService(new RequestParams().getOnLineProductListParams(i, str)), new HttpRxObserver(m4432c(), new C5460f(z)));
    }
}
