package e.t.a.h.e;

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
import e.t.a.h.f.g.o0;
import e.t.a.i.g0;
import e.t.a.i.k;
import f.a.m;
import f.a.r;
import java.io.File;
import java.io.IOException;

/* compiled from: ProductContentPresenter.java */
/* loaded from: classes2.dex */
public class v0 extends e.t.a.e.a<o0> {

    /* renamed from: e  reason: collision with root package name */
    public f.a.y.a f12620e;

    /* compiled from: ProductContentPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<HJProductKeyEntity> {
        public a(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(HJProductKeyEntity hJProductKeyEntity) {
            ((o0) v0.this.e()).a(hJProductKeyEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            ((o0) v0.this.e()).j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            v0.this.b(bVar);
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<HJProductKeyEntity> {
        public b(v0 v0Var) {
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements f.a.a0.e<HJProductContentEntity> {

        /* compiled from: ProductContentPresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<HJProductPreUploadEntity> {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ HJProductContentEntity f12623b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ File f12624c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, boolean z, HJProductContentEntity hJProductContentEntity, File file) {
                super(context, z);
                this.f12623b = hJProductContentEntity;
                this.f12624c = file;
            }

            /* renamed from: a */
            public void accept(HJProductPreUploadEntity hJProductPreUploadEntity) {
                HJProductContentEntity hJProductContentEntity = this.f12623b;
                hJProductContentEntity.objectKey = hJProductPreUploadEntity.objectKey;
                hJProductContentEntity.bucket = hJProductPreUploadEntity.bucket;
                hJProductContentEntity.uploadId = hJProductPreUploadEntity.uploadId;
                hJProductContentEntity.onLineStatus = hJProductPreUploadEntity.uploadStatus;
                ((o0) v0.this.e()).a(this.f12623b, this.f12624c);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i2, String str) {
                ((o0) v0.this.e()).b(this.f12623b);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                v0.this.b(bVar);
            }
        }

        /* compiled from: ProductContentPresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<HJProductPreUploadEntity> {
            public b(c cVar) {
            }
        }

        public c() {
        }

        /* renamed from: a */
        public void accept(HJProductContentEntity hJProductContentEntity) throws IOException {
            File a2 = g0.a(hJProductContentEntity.getUri());
            v0.this.f11813a.productPreUploadService(new RequestParams().getProductPreUploadParam(a2.getName(), k.c(a2))).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(v0.this.c(), false, hJProductContentEntity, a2));
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ HJProductContentEntity f12626b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, boolean z, HJProductContentEntity hJProductContentEntity) {
            super(context, z);
            this.f12626b = hJProductContentEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            HJProductContentEntity hJProductContentEntity = this.f12626b;
            hJProductContentEntity.isUploadComplete = true;
            hJProductContentEntity.uploadStatus = 9;
            ((o0) v0.this.e()).a(this.f12626b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            HJProductContentEntity hJProductContentEntity = this.f12626b;
            hJProductContentEntity.isUploadComplete = false;
            hJProductContentEntity.uploadStatus = 10;
            ((o0) v0.this.e()).c(this.f12626b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            v0.this.b(bVar);
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<Object> {
        public e(v0 v0Var) {
        }
    }

    /* compiled from: ProductContentPresenter.java */
    /* loaded from: classes2.dex */
    public class f implements ResultCallBack<HttpResultPageModel<HJProductContentEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12628a;

        public f(boolean z) {
            this.f12628a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((o0) v0.this.e()).c(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12628a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((o0) v0.this.e()).A();
        }
    }

    public v0(Context context, o0 o0Var) {
        super(context, o0Var);
        if (this.f12620e == null) {
            this.f12620e = new f.a.y.a();
        }
    }

    @SuppressLint({"CheckResult"})
    public void a(HJProductContentEntity hJProductContentEntity) {
        m.a(hJProductContentEntity).b(f.a.f0.b.b()).a(f.a.f0.b.b()).b(new c());
    }

    public void b(f.a.y.b bVar) {
        f.a.y.a aVar = this.f12620e;
        if (aVar != null) {
            aVar.b(bVar);
        }
    }

    public void i() {
        f.a.y.a aVar = this.f12620e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void j() {
        this.f11813a.productKeyService(new RequestParams().getDefaultParams()).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(c(), false));
    }

    public void b(HJProductContentEntity hJProductContentEntity) {
        this.f11813a.productUploadCompleteService(new RequestParams().getProductUploadCompleteParam(hJProductContentEntity.uploadId, String.valueOf(hJProductContentEntity.duration / 1000), String.valueOf(hJProductContentEntity.fileSize))).c(new e(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d(c(), false, hJProductContentEntity));
    }

    public void a(int i2, String str, boolean z) {
        a(this.f11813a.getOnLineProductListService(new RequestParams().getOnLineProductListParams(i2, str)), new HttpRxObserver(c(), new f(z)));
    }
}
