package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.f.g.z0;
import java.io.File;

/* compiled from: SubmitAppealPresenter.java */
/* loaded from: classes2.dex */
public class h1 extends e.t.a.e.a<z0> {

    /* compiled from: SubmitAppealPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {
        public a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((z0) h1.this.e()).g(i2, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((z0) h1.this.e()).t();
        }
    }

    /* compiled from: SubmitAppealPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<UploadFileEntity> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12501a;

        public b(int i2) {
            this.f12501a = i2;
        }

        /* renamed from: a */
        public void onSuccess(UploadFileEntity uploadFileEntity) {
            ((z0) h1.this.e()).a(uploadFileEntity, this.f12501a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((z0) h1.this.e()).J();
        }
    }

    public h1(Context context, z0 z0Var) {
        super(context, z0Var);
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        a(this.f11813a.submitAppealService(new RequestParams().getSubmitAppealParams(str, str2, str3, str4, str5, str6)), new HttpRxObserver(c(), new a(), z));
    }

    public void a(String str, int i2) {
        a(this.f11813a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(c(), new b(i2)));
    }
}
