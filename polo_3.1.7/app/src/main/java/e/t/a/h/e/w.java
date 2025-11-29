package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.f.g.p;
import java.io.File;
import java.util.List;

/* compiled from: HJProductAddPresenter.java */
/* loaded from: classes2.dex */
public class w extends e.t.a.e.a<p> {

    /* compiled from: HJProductAddPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {
        public a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((p) w.this.e()).T();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((p) w.this.e()).H();
        }
    }

    /* compiled from: HJProductAddPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {
        public b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((p) w.this.e()).T();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((p) w.this.e()).H();
        }
    }

    /* compiled from: HJProductAddPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<HJProductEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(HJProductEntity hJProductEntity) {
            ((p) w.this.e()).d(hJProductEntity != null ? NumberUtils.string2int(hJProductEntity.productItemCount) : 0);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: HJProductAddPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<UploadFileEntity> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(UploadFileEntity uploadFileEntity) {
            ((p) w.this.e()).a(uploadFileEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((p) w.this.e()).o();
        }
    }

    public w(Context context, p pVar) {
        super(context, pVar);
    }

    public void a(HJProductEntity hJProductEntity, List<String> list) {
        a(this.f11813a.productAddService(new RequestParams().getAddProductParams(hJProductEntity, list)), new HttpRxObserver(c(), new a(), true));
    }

    public void b(String str) {
        a(this.f11813a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(c(), new d(), true));
    }

    public void a(HJProductEntity hJProductEntity, List<String> list, List<String> list2) {
        a(this.f11813a.productEditService(new RequestParams().getEditProductParams(hJProductEntity, list, list2)), new HttpRxObserver(c(), new b(), true));
    }

    public void a(String str) {
        a(this.f11813a.getProductItemCountService(new RequestParams().getProductIdParams(str)), new HttpRxObserver(c(), new c()));
    }
}
