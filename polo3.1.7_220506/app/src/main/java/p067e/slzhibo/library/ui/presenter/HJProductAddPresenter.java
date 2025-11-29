package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.io.File;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHJProductAddView;

/* renamed from: e.t.a.h.e.w */
/* loaded from: classes2.dex */
public class HJProductAddPresenter extends BasePresenter<IHJProductAddView> {

    /* compiled from: HJProductAddPresenter.java */
    /* renamed from: e.t.a.h.e.w$a */
    /* loaded from: classes2.dex */
    public class C5461a implements ResultCallBack<Object> {
        public C5461a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3064T();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3065H();
        }
    }

    /* compiled from: HJProductAddPresenter.java */
    /* renamed from: e.t.a.h.e.w$b */
    /* loaded from: classes2.dex */
    public class C5462b implements ResultCallBack<Object> {
        public C5462b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3064T();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3065H();
        }
    }

    /* compiled from: HJProductAddPresenter.java */
    /* renamed from: e.t.a.h.e.w$c */
    /* loaded from: classes2.dex */
    public class C5463c implements ResultCallBack<HJProductEntity> {
        public C5463c() {
        }

        /* renamed from: a */
        public void onSuccess(HJProductEntity hJProductEntity) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3062d(hJProductEntity != null ? NumberUtils.string2int(hJProductEntity.productItemCount) : 0);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: HJProductAddPresenter.java */
    /* renamed from: e.t.a.h.e.w$d */
    /* loaded from: classes2.dex */
    public class C5464d implements ResultCallBack<UploadFileEntity> {
        public C5464d() {
        }

        /* renamed from: a */
        public void onSuccess(UploadFileEntity uploadFileEntity) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3063a(uploadFileEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductAddView) HJProductAddPresenter.this.m4430e()).mo3061o();
        }
    }

    public HJProductAddPresenter(Context context, IHJProductAddView pVar) {
        super(context, pVar);
    }

    /* renamed from: a */
    public void m3609a(HJProductEntity hJProductEntity, List<String> list) {
        m4435a(this.f17605a.productAddService(new RequestParams().getAddProductParams(hJProductEntity, list)), new HttpRxObserver(m4432c(), new C5461a(), true));
    }

    /* renamed from: b */
    public void m3604b(String str) {
        m4435a(this.f17605a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(m4432c(), new C5464d(), true));
    }

    /* renamed from: a */
    public void m3608a(HJProductEntity hJProductEntity, List<String> list, List<String> list2) {
        m4435a(this.f17605a.productEditService(new RequestParams().getEditProductParams(hJProductEntity, list, list2)), new HttpRxObserver(m4432c(), new C5462b(), true));
    }

    /* renamed from: a */
    public void m3606a(String str) {
        m4435a(this.f17605a.getProductItemCountService(new RequestParams().getProductIdParams(str)), new HttpRxObserver(m4432c(), new C5463c()));
    }
}
