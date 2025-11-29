package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import java.io.File;
import java.util.List;

/* compiled from: AnchorAuthPresenter.java */
/* loaded from: classes2.dex */
public class h extends e.t.a.e.a<e.t.a.h.f.g.b> {

    /* compiled from: AnchorAuthPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {
        public a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.b) h.this.e()).onResultError(i2);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((e.t.a.h.f.g.b) h.this.e()).v();
        }
    }

    /* compiled from: AnchorAuthPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {
        public b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.b) h.this.e()).P();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((e.t.a.h.f.g.b) h.this.e()).x();
        }
    }

    /* compiled from: AnchorAuthPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<List<CountryCodeEntity>> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(List<CountryCodeEntity> list) {
            ((e.t.a.h.f.g.b) h.this.e()).m(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: AnchorAuthPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<UploadFileEntity> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12497a;

        public d(boolean z) {
            this.f12497a = z;
        }

        /* renamed from: a */
        public void onSuccess(UploadFileEntity uploadFileEntity) {
            ((e.t.a.h.f.g.b) h.this.e()).a(uploadFileEntity, this.f12497a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.b) h.this.e()).d(this.f12497a);
        }
    }

    public h(Context context, e.t.a.h.f.g.b bVar) {
        super(context, bVar);
    }

    public void i() {
        a(this.f11813a.getCountryCodeService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new c(), true));
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        a(this.f11813a.getSubmitAnchorAuthService(new RequestParams().getAnchorAuthParams(str, str2, str3, str4, str5, str6, str7)), new HttpRxObserver(c(), new a(), true));
    }

    public void a(String str, String str2) {
        a(this.f11813a.getPhoneCodeService(new RequestParams().getSendPhoneCodeParams(str, str2)), new HttpRxObserver(c(), new b(), true));
    }

    public void a(String str, boolean z) {
        a(this.f11813a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(c(), new d(z)));
    }
}
