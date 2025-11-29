package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import java.io.File;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ISubmitAppealView;

/* renamed from: e.t.a.h.e.h1 */
/* loaded from: classes2.dex */
public class SubmitAppealPresenter extends BasePresenter<ISubmitAppealView> {

    /* compiled from: SubmitAppealPresenter.java */
    /* renamed from: e.t.a.h.e.h1$a */
    /* loaded from: classes2.dex */
    public class C5366a implements ResultCallBack<Object> {
        public C5366a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISubmitAppealView) SubmitAppealPresenter.this.m4430e()).mo2958g(i, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((ISubmitAppealView) SubmitAppealPresenter.this.m4430e()).mo2957t();
        }
    }

    /* compiled from: SubmitAppealPresenter.java */
    /* renamed from: e.t.a.h.e.h1$b */
    /* loaded from: classes2.dex */
    public class C5367b implements ResultCallBack<UploadFileEntity> {

        /* renamed from: a */
        public final /* synthetic */ int f18293a;

        public C5367b(int i) {
            this.f18293a = i;
        }

        /* renamed from: a */
        public void onSuccess(UploadFileEntity uploadFileEntity) {
            ((ISubmitAppealView) SubmitAppealPresenter.this.m4430e()).mo2959a(uploadFileEntity, this.f18293a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISubmitAppealView) SubmitAppealPresenter.this.m4430e()).mo2960J();
        }
    }

    public SubmitAppealPresenter(Context context, ISubmitAppealView z0Var) {
        super(context, z0Var);
    }

    /* renamed from: a */
    public void m3899a(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        m4435a(this.f17605a.submitAppealService(new RequestParams().getSubmitAppealParams(str, str2, str3, str4, str5, str6)), new HttpRxObserver(m4432c(), new C5366a(), z));
    }

    /* renamed from: a */
    public void m3900a(String str, int i) {
        m4435a(this.f17605a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(str))), new HttpRxObserver(m4432c(), new C5367b(i)));
    }
}
