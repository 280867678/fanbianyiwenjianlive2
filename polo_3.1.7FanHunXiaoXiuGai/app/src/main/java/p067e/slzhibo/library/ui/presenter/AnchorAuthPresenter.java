package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import java.io.File;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAnchorAuthView;

/* renamed from: e.t.a.h.e.h */
/* loaded from: classes2.dex */
public class AnchorAuthPresenter extends BasePresenter<IAnchorAuthView> {

    /* compiled from: AnchorAuthPresenter.java */
    /* renamed from: e.t.a.h.e.h$a */
    /* loaded from: classes2.dex */
    public class C5361a implements ResultCallBack<Object> {
        public C5361a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).onResultError(i);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).mo3167v();
        }
    }

    /* compiled from: AnchorAuthPresenter.java */
    /* renamed from: e.t.a.h.e.h$b */
    /* loaded from: classes2.dex */
    public class C5362b implements ResultCallBack<Object> {
        public C5362b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).mo3171P();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).mo3166x();
        }
    }

    /* compiled from: AnchorAuthPresenter.java */
    /* renamed from: e.t.a.h.e.h$c */
    /* loaded from: classes2.dex */
    public class C5363c implements ResultCallBack<List<CountryCodeEntity>> {
        public C5363c() {
        }

        /* renamed from: a */
        public void onSuccess(List<CountryCodeEntity> list) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).mo3168m(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: AnchorAuthPresenter.java */
    /* renamed from: e.t.a.h.e.h$d */
    /* loaded from: classes2.dex */
    public class C5364d implements ResultCallBack<UploadFileEntity> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18289a;

        public C5364d(boolean z) {
            this.f18289a = z;
        }

        /* renamed from: a */
        public void onSuccess(UploadFileEntity uploadFileEntity) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).mo3170a(uploadFileEntity, this.f18289a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAnchorAuthView) AnchorAuthPresenter.this.m4430e()).mo3169d(this.f18289a);
        }
    }

    public AnchorAuthPresenter(Context context, IAnchorAuthView bVar) {
        super(context, bVar);
    }

    /* renamed from: i */
    public void m3907i() {
        m4435a(this.f17605a.getCountryCodeService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5363c(), true));
    }

    /* renamed from: a */
    public void m3915a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        m4435a(this.f17605a.getSubmitAnchorAuthService(new RequestParams().getAnchorAuthParams(str, str2, str3, str4, str5, str6, str7)), new HttpRxObserver(m4432c(), new C5361a(), true));
    }

    /* renamed from: a */
    public void m3916a(String str, String str2) {
        m4435a(this.f17605a.getPhoneCodeService(new RequestParams().getSendPhoneCodeParams(str, str2)), new HttpRxObserver(m4432c(), new C5362b(), true));
    }

    /* renamed from: a */
    public void m3914a(String str, boolean z) {
        m4435a(this.f17605a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(m4432c(), new C5364d(z)));
    }
}
