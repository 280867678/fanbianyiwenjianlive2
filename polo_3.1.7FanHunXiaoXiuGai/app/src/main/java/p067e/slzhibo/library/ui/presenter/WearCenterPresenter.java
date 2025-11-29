package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.http.ResultCallBackImpl;
import p067e.slzhibo.library.ui.view.iview.IWearCenterView;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function5;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.l1 */
/* loaded from: classes2.dex */
public class WearCenterPresenter extends BasePresenter<IWearCenterView> {

    /* renamed from: e */
    public int f18318e = 30;

    /* renamed from: f */
    public int f18319f = 1;

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$a */
    /* loaded from: classes2.dex */
    public class C5387a implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18320a;

        /* renamed from: b */
        public final /* synthetic */ boolean f18321b;

        /* renamed from: c */
        public final /* synthetic */ MedalEntity f18322c;

        /* renamed from: d */
        public final /* synthetic */ int f18323d;

        public C5387a(String str, boolean z, MedalEntity medalEntity, int i) {
            this.f18320a = str;
            this.f18321b = z;
            this.f18322c = medalEntity;
            this.f18323d = i;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3149b(this.f18321b);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3151a(this.f18320a, this.f18321b, this.f18322c, this.f18323d);
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$b */
    /* loaded from: classes2.dex */
    public class C5388b implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18325a;

        public C5388b(String str) {
            this.f18325a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3153Q();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3148c(this.f18325a);
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$c */
    /* loaded from: classes2.dex */
    public class C5389c extends ServerResultFunction<ChatPreviewEntity> {
        public C5389c(WearCenterPresenter l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$d */
    /* loaded from: classes2.dex */
    public class C5390d extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public C5390d(WearCenterPresenter l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$e */
    /* loaded from: classes2.dex */
    public class C5391e extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public C5391e(WearCenterPresenter l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$f */
    /* loaded from: classes2.dex */
    public class C5392f extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public C5392f(WearCenterPresenter l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$g */
    /* loaded from: classes2.dex */
    public class C5393g extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public C5393g(WearCenterPresenter l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$i */
    /* loaded from: classes2.dex */
    public class C5395i implements Function5<ChatPreviewEntity, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, Map<String, Object>> {
        public C5395i(WearCenterPresenter l1Var) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Map<String, Object> mo715a(ChatPreviewEntity chatPreviewEntity, HttpResultPageModel<MedalEntity> httpResultPageModel, HttpResultPageModel<MedalEntity> httpResultPageModel2, HttpResultPageModel<MedalEntity> httpResultPageModel3, HttpResultPageModel<MedalEntity> httpResultPageModel4) throws Exception {
            HashMap hashMap = new HashMap();
            hashMap.put("1", chatPreviewEntity);
            List<MedalEntity> list = null;
            hashMap.put("2", httpResultPageModel == null ? null : httpResultPageModel.dataList);
            hashMap.put("3", httpResultPageModel2 == null ? null : httpResultPageModel2.dataList);
            hashMap.put("4", httpResultPageModel3 == null ? null : httpResultPageModel3.dataList);
            if (httpResultPageModel4 != null) {
                list = httpResultPageModel4.dataList;
            }
            hashMap.put("5", list);
            return hashMap;
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$j */
    /* loaded from: classes2.dex */
    public class C5396j implements ResultCallBack<ChatPreviewEntity> {
        public C5396j() {
        }

        /* renamed from: a */
        public void onSuccess(ChatPreviewEntity chatPreviewEntity) {
            ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3152a(chatPreviewEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public WearCenterPresenter(Context context, IWearCenterView d1Var) {
        super(context, d1Var);
    }

    /* compiled from: WearCenterPresenter.java */
    /* renamed from: e.t.a.h.e.l1$h */
    /* loaded from: classes2.dex */
    public class C5394h extends ResultCallBackImpl<Map<String, Object>> {
        public C5394h() {
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl
        /* renamed from: a */
        public void mo3534a(Disposable bVar) {
            super.mo3534a(bVar);
            WearCenterPresenter.this.m4434a(bVar);
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!WearCenterPresenter.this.m4427h()) {
                ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3147s();
            }
        }

        /* renamed from: a */
        public void onSuccess(Map<String, Object> map) {
            if (!WearCenterPresenter.this.m4427h()) {
                ((IWearCenterView) WearCenterPresenter.this.m4430e()).mo3150a(map);
            }
        }
    }

    /* renamed from: a */
    public void m3835a(StateView stateView) {
        Observable.m509a(this.f17605a.getChatPreviewService(new RequestParams().getDefaultParams()).m484c(new C5389c(this)).m479d(new HttpResultFunction()), this.f17605a.getBadgeListForUsedService(new RequestParams().getPageListParams(this.f18319f, this.f18318e)).m484c(new C5390d(this)).m479d(new HttpResultFunction()), this.f17605a.getBadgeListForOwnService(new RequestParams().getPageListParams(this.f18319f, this.f18318e)).m484c(new C5391e(this)).m479d(new HttpResultFunction()), this.f17605a.getPrefixListForUsedService(new RequestParams().getPageListParams(this.f18319f, this.f18318e)).m484c(new C5392f(this)).m479d(new HttpResultFunction()), this.f17605a.getPrefixForOwnService(new RequestParams().getPageListParams(this.f18319f, this.f18318e)).m484c(new C5393g(this)).m479d(new HttpResultFunction()), new C5395i(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new HttpRxObserver(m4432c(), (ResultCallBack) new C5394h(), stateView, true));
    }

    /* renamed from: i */
    public void m3824i() {
        m4435a(this.f17605a.getChatPreviewService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5396j()));
    }

    /* renamed from: a */
    public void m3832a(String str, boolean z, MedalEntity medalEntity, int i) {
        m4435a(this.f17605a.equipWearCenterService(new RequestParams().getMarkIdParams(medalEntity.markId)), new HttpRxObserver(m4432c(), new C5387a(str, z, medalEntity, i)));
    }

    /* renamed from: a */
    public void m3833a(String str, String str2) {
        m4435a(this.f17605a.cancelWearCenterService(new RequestParams().getMarkIdParams(str2)), new HttpRxObserver(m4432c(), new C5388b(str)));
    }
}
