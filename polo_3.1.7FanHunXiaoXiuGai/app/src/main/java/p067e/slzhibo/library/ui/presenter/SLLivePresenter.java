package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LYDevEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.p017db.GiftBoxEntity;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.download.GiftDownLoadManager;
import p067e.slzhibo.library.http.CacheApiRetrofit;
import p067e.slzhibo.library.ui.view.iview.ISLLiveView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.c1 */
/* loaded from: classes2.dex */
public class SLLivePresenter extends BasePresenter<ISLLiveView> {

    /* renamed from: e */
    public boolean f18138e = false;

    /* renamed from: f */
    public LoadingDialog f18139f = null;

    /* renamed from: g */
    public CompositeDisposable f18140g;

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$a */
    /* loaded from: classes2.dex */
    public class C5219a implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ String f18141b;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$a$a */
        /* loaded from: classes2.dex */
        public class C5220a extends SimpleRxObserver<Object> {
            public C5220a(Context context, boolean z) {
                super(context, z);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$a$b */
        /* loaded from: classes2.dex */
        public class C5221b extends ServerResultFunction<Object> {
            public C5221b(C5219a aVar) {
            }
        }

        public C5219a(String str) {
            this.f18141b = str;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            SLLivePresenter.this.f18138e = true;
            SLLivePresenter.this.f17605a.getLiveEnterActionService(new RequestParams().getUserLiveActionParams(this.f18141b)).m484c(new C5221b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C5220a(SLLivePresenter.this.m4432c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$a0 */
    /* loaded from: classes2.dex */
    public class C5222a0 extends SimpleRxObserver<List<TaskBoxEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18144b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5222a0(Context context, boolean z, boolean z2) {
            super(context, z);
            this.f18144b = z2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2988y();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }

        public void accept(List<TaskBoxEntity> list) {
            if (list != null) {
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2999c(list, this.f18144b);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$a1 */
    /* loaded from: classes2.dex */
    public class C5223a1 extends ServerResultFunction<CheckTicketEntity> {
        public C5223a1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$a2 */
    /* loaded from: classes2.dex */
    public class C5224a2 extends ServerResultFunction<Object> {
        public C5224a2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$b */
    /* loaded from: classes2.dex */
    public class C5225b extends ServerResultFunction<AnchorEntity> {
        public C5225b(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$b0 */
    /* loaded from: classes2.dex */
    public class C5226b0 extends ServerResultFunction<List<TaskBoxEntity>> {
        public C5226b0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$b1 */
    /* loaded from: classes2.dex */
    public class C5227b1 extends SimpleRxObserver<List<ComponentsEntity>> {
        public C5227b1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }

        public void accept(List<ComponentsEntity> list) {
            CacheUtils.saveLocalComponentsCache(list);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$b2 */
    /* loaded from: classes2.dex */
    public class C5228b2 extends ServerResultFunction<Object> {
        public C5228b2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$c */
    /* loaded from: classes2.dex */
    public class C5229c extends SimpleRxObserver<UserEntity> {
        public C5229c(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(UserEntity userEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3000c(userEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2992h(i, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$c0 */
    /* loaded from: classes2.dex */
    public class C5230c0 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ TaskBoxEntity f18148b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5230c0(Context context, TaskBoxEntity taskBoxEntity) {
            super(context);
            this.f18148b = taskBoxEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (obj != null) {
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3003b(this.f18148b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3025B();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$c1 */
    /* loaded from: classes2.dex */
    public class C5231c1 implements Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>> {
        public C5231c1(SLLivePresenter c1Var) {
        }

        /* renamed from: a */
        public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            GiftDownLoadManager.m4388g().m4390e(list);
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (!giftDownloadItemEntity.isLuckyGift()) {
                    arrayList.add(giftDownloadItemEntity);
                }
            }
            return Observable.m503a(arrayList);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$c2 */
    /* loaded from: classes2.dex */
    public class C5232c2 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18150b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5232c2(SLLivePresenter c1Var, Context context, boolean z, ResultCallBack resultCallBack) {
            super(context, z);
            this.f18150b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f18150b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$d */
    /* loaded from: classes2.dex */
    public class C5233d extends ServerResultFunction<UserEntity> {
        public C5233d(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$d0 */
    /* loaded from: classes2.dex */
    public class C5234d0 extends ServerResultFunction<Object> {
        public C5234d0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$d1 */
    /* loaded from: classes2.dex */
    public class C5235d1 extends ServerResultFunction<List<ComponentsEntity>> {
        public C5235d1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$d2 */
    /* loaded from: classes2.dex */
    public class C5236d2 extends SimpleRxObserver<Object> {
        public C5236d2(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$e */
    /* loaded from: classes2.dex */
    public class C5237e extends SimpleRxObserver<MyAccountEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18152b;

        /* renamed from: c */
        public final /* synthetic */ ResultCallBack f18153c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5237e(Context context, boolean z, boolean z2, ResultCallBack resultCallBack) {
            super(context, z);
            this.f18152b = z2;
            this.f18153c = resultCallBack;
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            if (this.f18152b) {
                SLLivePresenter.this.m4045j();
            }
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3014a(myAccountEntity);
            ResultCallBack resultCallBack = this.f18153c;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.f18152b) {
                SLLivePresenter.this.m4045j();
            }
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3005b();
            ResultCallBack resultCallBack = this.f18153c;
            if (resultCallBack != null) {
                resultCallBack.onError(0, "");
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
            if (this.f18152b) {
                SLLivePresenter.this.m4073b(true);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$e0 */
    /* loaded from: classes2.dex */
    public class C5238e0 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ TaskBoxEntity f18155b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5238e0(Context context, boolean z, TaskBoxEntity taskBoxEntity) {
            super(context, z);
            this.f18155b = taskBoxEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (obj != null) {
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3001c(this.f18155b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3011a(this.f18155b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$e1 */
    /* loaded from: classes2.dex */
    public class C5239e1 implements SLLiveSDK.OnCommonCallbackListener {

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$e1$a */
        /* loaded from: classes2.dex */
        public class C5240a extends TypeToken<List<ComponentsEntity>> {
            public C5240a(C5239e1 e1Var) {
            }
        }

        public C5239e1() {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataFail(Throwable th, int i) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataSuccess(Context context, Object obj) {
            if (obj == null) {
                SLLivePresenter.this.m4023s();
            } else if (obj instanceof String) {
                try {
                    List<ComponentsEntity> list = (List) GsonUtils.fromJson((String) obj, new C5240a(this).getType());
                    if (list != null && !list.isEmpty()) {
                        boolean z = false;
                        for (ComponentsEntity componentsEntity : list) {
                            if (componentsEntity.isCacheLotteryComponents()) {
                                z = true;
                            }
                        }
                        if (!z) {
                            list.add(0, SLLivePresenter.this.m4036m());
                        }
                        CacheUtils.saveLocalComponentsCache(list);
                        return;
                    }
                    SLLivePresenter.this.m4023s();
                } catch (Exception unused) {
                    SLLivePresenter.this.m4023s();
                }
            } else {
                SLLivePresenter.this.m4023s();
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$e2 */
    /* loaded from: classes2.dex */
    public class C5241e2 extends ServerResultFunction<Object> {
        public C5241e2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$f */
    /* loaded from: classes2.dex */
    public class C5242f extends ServerResultFunction<MyAccountEntity> {
        public C5242f(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$f0 */
    /* loaded from: classes2.dex */
    public class C5243f0 extends ServerResultFunction<Object> {
        public C5243f0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$f1 */
    /* loaded from: classes2.dex */
    public class C5244f1 extends SimpleRxObserver<PKRecordEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18158b;

        /* renamed from: c */
        public final /* synthetic */ boolean f18159c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5244f1(Context context, boolean z, boolean z2) {
            super(context);
            this.f18158b = z;
            this.f18159c = z2;
        }

        /* renamed from: a */
        public void accept(PKRecordEntity pKRecordEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3006a(this.f18158b, this.f18159c, pKRecordEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$f2 */
    /* loaded from: classes2.dex */
    public class C5245f2 extends ServerResultFunction<Object> {
        public C5245f2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$g */
    /* loaded from: classes2.dex */
    public class C5246g implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ String f18161b;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$g$a */
        /* loaded from: classes2.dex */
        public class C5247a extends SimpleRxObserver<OnLineUsersEntity> {
            public C5247a(Context context, boolean z) {
                super(context, z);
            }

            /* renamed from: a */
            public void accept(OnLineUsersEntity onLineUsersEntity) {
                if (onLineUsersEntity != null) {
                    ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3013a(onLineUsersEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$g$b */
        /* loaded from: classes2.dex */
        public class C5248b extends ServerResultFunction<OnLineUsersEntity> {
            public C5248b(C5246g gVar) {
            }
        }

        public C5246g(String str) {
            this.f18161b = str;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            SLLivePresenter.this.f17605a.getCurrentOnlineUserListService(new RequestParams().getCurrentOnlineUserList(this.f18161b)).m484c(new C5248b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5247a(SLLivePresenter.this.m4432c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$g0 */
    /* loaded from: classes2.dex */
    public class C5249g0 extends ServerResultFunction<Object> {
        public C5249g0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$g1 */
    /* loaded from: classes2.dex */
    public class C5250g1 extends ServerResultFunction<PKRecordEntity> {
        public C5250g1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$g2 */
    /* loaded from: classes2.dex */
    public class C5251g2 extends ServerResultFunction<Object> {
        public C5251g2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$h0 */
    /* loaded from: classes2.dex */
    public class C5253h0 extends SimpleRxObserver<TrumpetStatusEntity> {
        public C5253h0(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(TrumpetStatusEntity trumpetStatusEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3010a(trumpetStatusEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3002c();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$h1 */
    /* loaded from: classes2.dex */
    public class C5254h1 implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18171b;

        public C5254h1(SLLivePresenter c1Var, ResultCallBack resultCallBack) {
            this.f18171b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            ResultCallBack resultCallBack = this.f18171b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(null);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$h2 */
    /* loaded from: classes2.dex */
    public class C5255h2 extends SimpleRxObserver<Object> {
        public C5255h2(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$i */
    /* loaded from: classes2.dex */
    public class C5256i extends ServerResultFunction<LiveInitInfoEntity> {
        public C5256i(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$i0 */
    /* loaded from: classes2.dex */
    public class C5257i0 extends ServerResultFunction<TrumpetStatusEntity> {
        public C5257i0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$i1 */
    /* loaded from: classes2.dex */
    public class C5258i1 extends SimpleRxObserver<Object> {
        public C5258i1(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$i2 */
    /* loaded from: classes2.dex */
    public class C5259i2 implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ Map f18174a;

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18175b;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$i2$a */
        /* loaded from: classes2.dex */
        public class C5260a extends SimpleRxObserver<HJProductEntity> {
            public C5260a(Context context, boolean z) {
                super(context, z);
            }

            /* renamed from: a */
            public void accept(HJProductEntity hJProductEntity) {
                ResultCallBack resultCallBack = C5259i2.this.f18175b;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(hJProductEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = C5259i2.this.f18175b;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$i2$b */
        /* loaded from: classes2.dex */
        public class C5261b extends ServerResultFunction<HJProductEntity> {
            public C5261b(C5259i2 i2Var) {
            }
        }

        public C5259i2(Map map, ResultCallBack resultCallBack) {
            this.f18174a = map;
            this.f18175b = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().productDetailWindowService(this.f18174a).m484c(new C5261b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5260a(SLLivePresenter.this.m4432c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$j */
    /* loaded from: classes2.dex */
    public class C5262j implements SLLiveSDK.OnAdvChannelCallbackListener {

        /* renamed from: a */
        public final /* synthetic */ String f18178a;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$j$a */
        /* loaded from: classes2.dex */
        public class C5263a extends TypeToken<List<BannerEntity>> {
            public C5263a(C5262j jVar) {
            }
        }

        public C5262j(String str) {
            this.f18178a = str;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i, String str) {
            SLLivePresenter.this.m4050h(this.f18178a);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    SLLivePresenter.this.m4050h(this.f18178a);
                    return;
                }
                List<BannerEntity> list = (List) GsonUtils.fromJson(str, new C5263a(this).getType());
                if (list != null && !list.isEmpty()) {
                    ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3007a(this.f18178a, list);
                    return;
                }
                SLLivePresenter.this.m4050h(this.f18178a);
            } catch (Exception e) {
                e.printStackTrace();
                SLLivePresenter.this.m4050h(this.f18178a);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$j0 */
    /* loaded from: classes2.dex */
    public class C5264j0 implements ResultCallBack<Object> {
        public C5264j0() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2995e(i);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3023N();
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$j1 */
    /* loaded from: classes2.dex */
    public class C5265j1 extends ServerResultFunction<Object> {
        public C5265j1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$j2 */
    /* loaded from: classes2.dex */
    public class C5266j2 extends ServerResultFunction<Object> {
        public C5266j2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$k */
    /* loaded from: classes2.dex */
    public class C5267k extends SimpleRxObserver<List<BannerEntity>> {

        /* renamed from: b */
        public final /* synthetic */ String f18181b;

        public C5267k(String str) {
            this.f18181b = str;
        }

        public void accept(List<BannerEntity> list) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3007a(this.f18181b, list);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$k0 */
    /* loaded from: classes2.dex */
    public class C5268k0 extends SimpleRxObserver<Object> {
        public C5268k0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$k2 */
    /* loaded from: classes2.dex */
    public class C5270k2 extends SimpleRxObserver<LYDevEntity> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18186b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5270k2(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f18186b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(LYDevEntity lYDevEntity) {
            if (lYDevEntity != null) {
                ResultCallBack resultCallBack = this.f18186b;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(lYDevEntity);
                }
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3014a(lYDevEntity.balance);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f18186b;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
            if (AppUtils.isBalanceNotEnoughToRecharge(SLLivePresenter.this.m4432c(), i)) {
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$l */
    /* loaded from: classes2.dex */
    public class C5271l extends SimpleRxObserver<List<BannerEntity>> {

        /* renamed from: b */
        public final /* synthetic */ String f18188b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5271l(Context context, boolean z, String str) {
            super(context, z);
            this.f18188b = str;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2997d(this.f18188b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }

        public void accept(List<BannerEntity> list) {
            if (list != null) {
                CacheUtils.saveBannerListByCacheDisk(this.f18188b, list);
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3007a(this.f18188b, list);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$l0 */
    /* loaded from: classes2.dex */
    public class C5272l0 extends ServerResultFunction<Object> {
        public C5272l0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$l1 */
    /* loaded from: classes2.dex */
    public class C5273l1 extends ServerResultFunction<MyAccountEntity> {
        public C5273l1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$l2 */
    /* loaded from: classes2.dex */
    public class C5274l2 extends ServerResultFunction<LYDevEntity> {
        public C5274l2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$m */
    /* loaded from: classes2.dex */
    public class C5275m extends ServerResultFunction<List<BannerEntity>> {
        public C5275m(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$m0 */
    /* loaded from: classes2.dex */
    public class C5276m0 extends SimpleRxObserver<Object> {
        public C5276m0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$m1 */
    /* loaded from: classes2.dex */
    public class C5277m1 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18191b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5277m1(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f18191b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f18191b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f18191b;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$m2 */
    /* loaded from: classes2.dex */
    public class C5278m2 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18193b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5278m2(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f18193b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f18193b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f18193b;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$n */
    /* loaded from: classes2.dex */
    public class C5279n implements SLLiveSDK.OnAdvChannelCallbackListener {
        public C5279n() {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i, String str) {
            SLLivePresenter.this.m4029p();
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    SLLivePresenter.this.m4029p();
                    return;
                }
                BannerEntity bannerEntity = (BannerEntity) GsonUtils.fromJson(str, (Class<Object>) BannerEntity.class);
                if (bannerEntity == null) {
                    SLLivePresenter.this.m4029p();
                } else {
                    ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3018a(bannerEntity);
                }
            } catch (Exception unused) {
                SLLivePresenter.this.m4029p();
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$n0 */
    /* loaded from: classes2.dex */
    public class C5280n0 extends ServerResultFunction<Object> {
        public C5280n0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$n1 */
    /* loaded from: classes2.dex */
    public class C5281n1 extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public C5281n1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$n2 */
    /* loaded from: classes2.dex */
    public class C5282n2 extends ServerResultFunction<Object> {
        public C5282n2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$o */
    /* loaded from: classes2.dex */
    public class C5283o extends SimpleRxObserver<BannerEntity> {
        public C5283o() {
        }

        /* renamed from: a */
        public void accept(BannerEntity bannerEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3018a(bannerEntity);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$o0 */
    /* loaded from: classes2.dex */
    public class C5284o0 extends SimpleRxObserver<PropConfigEntity> {
        public C5284o0(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(PropConfigEntity propConfigEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3004b(propConfigEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$o1 */
    /* loaded from: classes2.dex */
    public class C5285o1 extends ServerResultFunction<Object> {
        public C5285o1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$o2 */
    /* loaded from: classes2.dex */
    public class C5286o2 extends SimpleRxObserver<Object> {
        public C5286o2(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$p */
    /* loaded from: classes2.dex */
    public class C5287p extends SimpleRxObserver<BannerEntity> {
        public C5287p(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(BannerEntity bannerEntity) {
            if (bannerEntity != null) {
                CacheUtils.saveLiveNoticeByCacheDisk(bannerEntity);
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3018a(bannerEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$p0 */
    /* loaded from: classes2.dex */
    public class C5288p0 extends ServerResultFunction<PropConfigEntity> {
        public C5288p0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$p1 */
    /* loaded from: classes2.dex */
    public class C5289p1 implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18200a;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$p1$a */
        /* loaded from: classes2.dex */
        public class C5290a extends SimpleRxObserver<QMInteractTaskListEntity> {
            public C5290a(Context context) {
                super(context);
            }

            /* renamed from: a */
            public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
                List<QMInteractTaskEntity> list;
                if (qMInteractTaskListEntity != null && (list = qMInteractTaskListEntity.intimateTaskList) != null && !list.isEmpty()) {
                    ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2991i(list);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onError(Throwable th) {
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2989u();
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$p1$b */
        /* loaded from: classes2.dex */
        public class C5291b extends ServerResultFunction<QMInteractTaskListEntity> {
            public C5291b(C5289p1 p1Var) {
            }
        }

        public C5289p1(String str) {
            this.f18200a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().userShowTaskListService(new RequestParams().getLiveId(this.f18200a)).m484c(new C5291b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5290a(SLLivePresenter.this.m4432c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$p2 */
    /* loaded from: classes2.dex */
    public class C5292p2 extends ServerResultFunction<Object> {
        public C5292p2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$q */
    /* loaded from: classes2.dex */
    public class C5293q extends ServerResultFunction<BannerEntity> {
        public C5293q(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$q0 */
    /* loaded from: classes2.dex */
    public class C5294q0 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ PropConfigEntity f18203b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5294q0(Context context, PropConfigEntity propConfigEntity) {
            super(context);
            this.f18203b = propConfigEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3012a(this.f18203b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$q1 */
    /* loaded from: classes2.dex */
    public class C5295q1 extends SimpleRxObserver<QMInteractTaskEntity> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18205b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5295q1(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f18205b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
            if (qMInteractTaskEntity == null || TextUtils.isEmpty(qMInteractTaskEntity.taskId)) {
                onError(-1, "");
                return;
            }
            ResultCallBack resultCallBack = this.f18205b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(qMInteractTaskEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f18205b;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$q2 */
    /* loaded from: classes2.dex */
    public class C5296q2 extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18207b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5296q2(Context context, boolean z, ResultCallBack resultCallBack) {
            super(context, z);
            this.f18207b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f18207b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f18207b;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$r */
    /* loaded from: classes2.dex */
    public class C5297r extends SimpleRxObserver<Object> {
        public C5297r(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$r0 */
    /* loaded from: classes2.dex */
    public class C5298r0 extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public C5298r0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            if (list != null) {
                ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2996d(list);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$r1 */
    /* loaded from: classes2.dex */
    public class C5299r1 extends ServerResultFunction<QMInteractTaskEntity> {
        public C5299r1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$r2 */
    /* loaded from: classes2.dex */
    public class C5300r2 extends ServerResultFunction<Object> {
        public C5300r2(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$s */
    /* loaded from: classes2.dex */
    public class C5301s extends ServerResultFunction<Object> {
        public C5301s(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$s0 */
    /* loaded from: classes2.dex */
    public class C5302s0 extends ServerResultFunction<Object> {
        public C5302s0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$s1 */
    /* loaded from: classes2.dex */
    public class C5303s1 implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18211a;

        /* renamed from: b */
        public final /* synthetic */ String f18212b;

        /* renamed from: c */
        public final /* synthetic */ ResultCallBack f18213c;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$s1$a */
        /* loaded from: classes2.dex */
        public class C5304a extends SimpleRxObserver<List<YYLinkApplyEntity>> {
            public C5304a(Context context) {
                super(context);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = C5303s1.this.f18213c;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }

            public void accept(List<YYLinkApplyEntity> list) {
                ResultCallBack resultCallBack;
                if (list != null && (resultCallBack = C5303s1.this.f18213c) != null) {
                    resultCallBack.onSuccess(list);
                }
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$s1$b */
        /* loaded from: classes2.dex */
        public class C5305b extends ServerResultFunction<List<YYLinkApplyEntity>> {
            public C5305b(C5303s1 s1Var) {
            }
        }

        public C5303s1(String str, String str2, ResultCallBack resultCallBack) {
            this.f18211a = str;
            this.f18212b = str2;
            this.f18213c = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().voiceRoomSeatListService(new RequestParams().getLiveIdCountParams(this.f18211a, this.f18212b)).m484c(new C5305b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5304a(SLLivePresenter.this.m4432c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$s2 */
    /* loaded from: classes2.dex */
    public class C5306s2 extends SimpleRxObserver<AnchorEntity> {
        public C5306s2(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(AnchorEntity anchorEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2998d(anchorEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2990n();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$t */
    /* loaded from: classes2.dex */
    public class C5307t extends SimpleRxObserver<GuardItemEntity> {
        public C5307t(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(GuardItemEntity guardItemEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3015a(guardItemEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3024G();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$t0 */
    /* loaded from: classes2.dex */
    public class C5308t0 extends SimpleRxObserver<BoomStatusEntity> {
        public C5308t0(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(BoomStatusEntity boomStatusEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3017a(boomStatusEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2987z();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$t1 */
    /* loaded from: classes2.dex */
    public class C5309t1 implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18219a;

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18220b;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$t1$a */
        /* loaded from: classes2.dex */
        public class C5310a extends SimpleRxObserver<YYNoticeEntity> {
            public C5310a(Context context) {
                super(context);
            }

            /* renamed from: a */
            public void accept(YYNoticeEntity yYNoticeEntity) {
                ResultCallBack resultCallBack = C5309t1.this.f18220b;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(yYNoticeEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = C5309t1.this.f18220b;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$t1$b */
        /* loaded from: classes2.dex */
        public class C5311b extends ServerResultFunction<YYNoticeEntity> {
            public C5311b(C5309t1 t1Var) {
            }
        }

        public C5309t1(String str, ResultCallBack resultCallBack) {
            this.f18219a = str;
            this.f18220b = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().getUserLinkNoticeService(new RequestParams().getLiveId(this.f18219a)).m484c(new C5311b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5310a(SLLivePresenter.this.m4432c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$u */
    /* loaded from: classes2.dex */
    public class C5312u extends ServerResultFunction<GuardItemEntity> {
        public C5312u(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$u0 */
    /* loaded from: classes2.dex */
    public class C5313u0 extends ServerResultFunction<BoomStatusEntity> {
        public C5313u0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$u1 */
    /* loaded from: classes2.dex */
    public class C5314u1 extends SimpleRxObserver<Object> {
        public C5314u1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$v */
    /* loaded from: classes2.dex */
    public class C5315v extends SimpleRxObserver<Object> {
        public C5315v(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$v0 */
    /* loaded from: classes2.dex */
    public class C5316v0 extends SimpleRxObserver<Object> {
        public C5316v0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$v1 */
    /* loaded from: classes2.dex */
    public class C5317v1 extends ServerResultFunction<Object> {
        public C5317v1(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$w */
    /* loaded from: classes2.dex */
    public class C5318w extends SimpleRxObserver<WSAddressEntity> {
        public C5318w(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(WSAddressEntity wSAddressEntity) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3009a(wSAddressEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3022V();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$w0 */
    /* loaded from: classes2.dex */
    public class C5319w0 extends ServerResultFunction<Object> {
        public C5319w0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$w1 */
    /* loaded from: classes2.dex */
    public class C5320w1 implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18227a;

        /* renamed from: b */
        public final /* synthetic */ String f18228b;

        /* renamed from: c */
        public final /* synthetic */ ResultCallBack f18229c;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$w1$a */
        /* loaded from: classes2.dex */
        public class C5321a extends SimpleRxObserver<YYLinkApplyEntity> {
            public C5321a(Context context) {
                super(context);
            }

            /* renamed from: a */
            public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                ResultCallBack resultCallBack = C5320w1.this.f18229c;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(yYLinkApplyEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
                ResultCallBack resultCallBack = C5320w1.this.f18229c;
                if (resultCallBack != null) {
                    resultCallBack.onError(i, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$w1$b */
        /* loaded from: classes2.dex */
        public class C5322b extends ServerResultFunction<YYLinkApplyEntity> {
            public C5322b(C5320w1 w1Var) {
            }
        }

        public C5320w1(String str, String str2, ResultCallBack resultCallBack) {
            this.f18227a = str;
            this.f18228b = str2;
            this.f18229c = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(this.f18227a, this.f18228b)).m484c(new C5322b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5321a(SLLivePresenter.this.m4432c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$x */
    /* loaded from: classes2.dex */
    public class C5323x extends ServerResultFunction<WSAddressEntity> {
        public C5323x(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$x0 */
    /* loaded from: classes2.dex */
    public class C5324x0 extends SimpleRxObserver<AnchorEntity> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18232b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5324x0(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f18232b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(AnchorEntity anchorEntity) {
            ResultCallBack resultCallBack = this.f18232b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            ResultCallBack resultCallBack = this.f18232b;
            if (resultCallBack != null) {
                resultCallBack.onError(-1, th.getMessage());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$x1 */
    /* loaded from: classes2.dex */
    public class C5325x1 extends SimpleRxObserver<Object> {
        public C5325x1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$y */
    /* loaded from: classes2.dex */
    public class C5326y implements Consumer<Long> {

        /* renamed from: b */
        public final /* synthetic */ String f18235b;

        /* renamed from: c */
        public final /* synthetic */ String f18236c;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$y$a */
        /* loaded from: classes2.dex */
        public class C5327a extends SimpleRxObserver<LiveEntity> {
            public C5327a(Context context, boolean z) {
                super(context, z);
            }

            /* renamed from: a */
            public void accept(LiveEntity liveEntity) {
                if (liveEntity != null) {
                    ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3019a(NumberUtils.string2long(liveEntity.popularity));
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$y$b */
        /* loaded from: classes2.dex */
        public class C5328b extends HttpResultFunction<LiveEntity> {
            public C5328b(C5326y yVar) {
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$y$c */
        /* loaded from: classes2.dex */
        public class C5329c extends ServerResultFunction<LiveEntity> {
            public C5329c(C5326y yVar) {
            }
        }

        public C5326y(String str, String str2) {
            this.f18235b = str;
            this.f18236c = str2;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            CacheApiRetrofit.m4336b().m4338a().getLivePopularityService(this.f18235b, UserInfoManager.getInstance().getAppId(), this.f18236c).m484c(new C5329c(this)).m479d(new C5328b(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5327a(SLLivePresenter.this.m4432c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$y0 */
    /* loaded from: classes2.dex */
    public class C5330y0 extends ServerResultFunction<AnchorEntity> {
        public C5330y0(SLLivePresenter c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$y1 */
    /* loaded from: classes2.dex */
    public class C5331y1 extends SimpleRxObserver<Object> {
        public C5331y1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3021a();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$z */
    /* loaded from: classes2.dex */
    public class C5332z implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18240a;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$z$a */
        /* loaded from: classes2.dex */
        public class C5333a extends SimpleRxObserver<List<GiftBoxEntity>> {
            public C5333a(Context context, boolean z) {
                super(context, z);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                super.onSubscribe(bVar);
                SLLivePresenter.this.m4080b(bVar);
            }

            public void accept(List<GiftBoxEntity> list) {
                if (list != null) {
                    ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2993e(list);
                }
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$z$b */
        /* loaded from: classes2.dex */
        public class C5334b extends ServerResultFunction<List<GiftBoxEntity>> {
            public C5334b(C5332z zVar) {
            }
        }

        public C5332z(String str) {
            this.f18240a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().getGiftBoxListService(new RequestParams().getGiftBoxListParams(this.f18240a)).m484c(new C5334b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5333a(SLLivePresenter.this.m4432c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$z1 */
    /* loaded from: classes2.dex */
    public class C5336z1 extends ServerResultFunction<Object> {
        public C5336z1(SLLivePresenter c1Var) {
        }
    }

    public SLLivePresenter(Context context, ISLLiveView u0Var) {
        super(context, u0Var);
        if (this.f18140g == null) {
            this.f18140g = new CompositeDisposable();
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$h */
    /* loaded from: classes2.dex */
    public class C5252h extends SimpleRxObserver<LiveInitInfoEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18164b;

        /* renamed from: c */
        public final /* synthetic */ String f18165c;

        /* renamed from: d */
        public final /* synthetic */ String f18166d;

        /* renamed from: e */
        public final /* synthetic */ boolean f18167e;

        /* renamed from: f */
        public final /* synthetic */ boolean f18168f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5252h(Context context, boolean z, String str, String str2, boolean z2, boolean z3) {
            super(context);
            this.f18164b = z;
            this.f18165c = str;
            this.f18166d = str2;
            this.f18167e = z2;
            this.f18168f = z3;
        }

        /* renamed from: a */
        public void accept(LiveInitInfoEntity liveInitInfoEntity) {
            SLLivePresenter.this.m4045j();
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3008a(this.f18165c, this.f18166d, liveInitInfoEntity, this.f18167e, this.f18168f);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            SLLivePresenter.this.m4045j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
            SLLivePresenter.this.m4073b(this.f18164b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3020a(i, str);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$k1 */
    /* loaded from: classes2.dex */
    public class C5269k1 extends SimpleRxObserver<MyAccountEntity> {

        /* renamed from: b */
        public final /* synthetic */ ResultCallBack f18184b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5269k1(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f18184b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            SLLivePresenter.this.m4045j();
            ResultCallBack resultCallBack = this.f18184b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            SLLivePresenter.this.m4045j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
            SLLivePresenter.this.m4073b(true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ResultCallBack resultCallBack = this.f18184b;
            if (resultCallBack != null) {
                resultCallBack.onError(i, str);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$z0 */
    /* loaded from: classes2.dex */
    public class C5335z0 extends SimpleRxObserver<CheckTicketEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18243b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5335z0(Context context, boolean z) {
            super(context);
            this.f18243b = z;
        }

        /* renamed from: a */
        public void accept(CheckTicketEntity checkTicketEntity) {
            SLLivePresenter.this.m4045j();
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo3016a(checkTicketEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            SLLivePresenter.this.m4045j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            SLLivePresenter.this.m4080b(bVar);
            SLLivePresenter.this.m4073b(this.f18243b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            ((ISLLiveView) SLLivePresenter.this.m4430e()).mo2994e(i, str);
        }
    }

    /* renamed from: c */
    public void m4069c(String str) {
        this.f17605a.getBoomStatusService(new RequestParams().getLiveId(str)).m484c(new C5313u0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5308t0(m4432c(), false));
    }

    /* renamed from: d */
    public void m4063d(String str) {
        this.f17605a.broadcastClickCountUpdate(new RequestParams().getBroadcastClickParams(str)).m484c(new C5301s(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5297r(m4432c(), false));
    }

    /* renamed from: e */
    public void m4059e(String str) {
        this.f17605a.getPropFragmentConfigService(new RequestParams().getLiveId(str)).m484c(new C5288p0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5284o0(m4432c()));
    }

    /* renamed from: f */
    public void m4056f(String str) {
        this.f17605a.getMyGuardInfoService(new RequestParams().getPersonalGuardInfoParams(str)).m484c(new C5312u(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5307t(m4432c(), false));
    }

    /* renamed from: g */
    public void m4053g(String str) {
        this.f17605a.getUserCardInfo(new RequestParams().getUserCardInfoParams(str)).m484c(new C5233d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5229c(m4432c(), false));
    }

    /* renamed from: h */
    public final void m4050h(String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            Observable.m503a(CacheUtils.getBannerListByCacheDisk(str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5267k(str));
        } else {
            ApiRetrofit.getInstance().getApiService().getBannerListService(new RequestParams().getBannerListParams(str)).m484c(new C5275m(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5271l(m4432c(), false, str));
        }
    }

    /* renamed from: i */
    public void m4048i() {
        CompositeDisposable aVar = this.f18140g;
        if (aVar != null) {
            aVar.m449a();
        }
    }

    /* renamed from: j */
    public final void m4045j() {
        try {
            if (this.f18139f != null && this.f18139f.isShowing()) {
                this.f18139f.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public void m4040k(String str) {
        if (!AppUtils.isVisitor()) {
            if (TextUtils.equals(ConstantUtils.ENTER_TYPE, str)) {
                this.f18138e = false;
                m4080b(Observable.m485c(10L, TimeUnit.MINUTES, AndroidSchedulers.m453a()).m494b(new C5219a(str)));
            } else if (this.f18138e) {
                this.f17605a.getLiveLeaveActionService(new RequestParams().getUserLiveActionParams(str)).m484c(new C5249g0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C5315v(m4432c(), false));
            }
        }
    }

    /* renamed from: l */
    public void m4039l() {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            m4029p();
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelLiveNoticeListener(m4432c(), new C5279n());
        }
    }

    /* renamed from: m */
    public void m4034m(String str) {
        this.f17605a.updateClickTrumpetCount(new RequestParams().getTrumpetSendUpdateTrumpetClickCountParams(str)).m484c(new C5272l0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5268k0(m4432c(), false));
    }

    /* renamed from: n */
    public void m4033n() {
        this.f17605a.getTrumpetStatus(new RequestParams().getDefaultParams()).m484c(new C5257i0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5253h0(m4432c(), false));
    }

    /* renamed from: o */
    public void m4031o() {
        m4091a(false, (ResultCallBack<MyAccountEntity>) null);
    }

    /* renamed from: p */
    public final void m4029p() {
        if (CacheUtils.isLiveNoticeByCacheDisk()) {
            Observable.m503a(CacheUtils.getLiveNoticeByCacheDisk()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5283o());
        } else {
            ApiRetrofit.getInstance().getApiService().getNoticeListService(new RequestParams().getDefaultParams()).m484c(new C5293q(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5287p(m4432c(), false));
        }
    }

    /* renamed from: q */
    public void m4027q() {
        if (SLLiveSDK.getSingleton().isLiveGameChannel()) {
            ApiRetrofit.getInstance().getApiService().getGameComponentService(new RequestParams().getDefaultParams()).m484c(new C5235d1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5227b1(m4432c(), false));
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            m4109a((ComponentsEntity) null);
        }
    }

    /* renamed from: r */
    public void m4025r() {
        ApiRetrofit.getInstance().getApiService().getSendOfflinePrivateMessageService(new RequestParams().getDefaultParams()).m484c(new C5265j1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5258i1(m4432c()));
    }

    /* renamed from: s */
    public final void m4023s() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m4036m());
        CacheUtils.saveLocalComponentsCache(arrayList);
    }

    /* renamed from: b */
    public final void m4073b(boolean z) {
        LoadingDialog loadingDialog;
        if (this.f18139f == null) {
            this.f18139f = new LoadingDialog(m4432c(), false);
        }
        if (z && (loadingDialog = this.f18139f) != null && !loadingDialog.isShowing()) {
            this.f18139f.show();
        }
    }

    /* renamed from: a */
    public void m4102a(String str, int i) {
        this.f17605a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)).m484c(new C5266j2(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5331y1(m4432c(), false));
    }

    /* renamed from: i */
    public void m4046i(String str) {
        ApiRetrofit.getInstance().getApiService().thermometerBombService(new RequestParams().getThermometerBombParams(str)).m484c(new C5292p2(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5286o2(m4432c(), false));
    }

    /* renamed from: j */
    public void m4043j(String str) {
        m4435a(this.f17605a.sendTrumpet(new RequestParams().getTrumpetSendParams(str)), new HttpRxObserver(m4432c(), new C5264j0()));
    }

    /* renamed from: l */
    public void m4037l(String str) {
        this.f17605a.startLiveNoticeClickCountUpdateService(new RequestParams().getVipSeatListParams(str)).m484c(new C5280n0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5276m0(m4432c(), false));
    }

    /* renamed from: b */
    public void m4079b(String str) {
        ApiRetrofit.getInstance().getApiService().getAnchorInfoService(new RequestParams().getAnchorInfoParams(str)).m484c(new C5225b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5306s2(m4432c(), false));
    }

    /* renamed from: c */
    public void m4071c(ResultCallBack<Object> resultCallBack) {
        m4114a(5L, resultCallBack);
    }

    /* renamed from: d */
    public void m4062d(String str, ResultCallBack<QMInteractTaskEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userPendingTaskService(new RequestParams().getLiveId(str)).m484c(new C5299r1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5295q1(m4432c(), resultCallBack));
    }

    /* renamed from: m */
    public final ComponentsEntity m4036m() {
        ComponentsEntity componentsEntity = new ComponentsEntity();
        componentsEntity.callType = 2;
        componentsEntity.gameId = "1";
        componentsEntity.name = m4432c().getString(R$string.fq_lottery_menu);
        return componentsEntity;
    }

    /* renamed from: c */
    public void m4067c(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserRTCErrorService(new RequestParams().getLiveIdCountParams(str, str2)).m484c(new C5241e2(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5236d2(m4432c(), false));
    }

    /* renamed from: a */
    public void m4091a(boolean z, ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).m484c(new C5242f(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5237e(m4432c(), false, z, resultCallBack));
    }

    /* renamed from: b */
    public void m4076b(String str, String str2) {
        this.f17605a.getWebSocketAddressService(new RequestParams().getWebSocketAddressParams(str, str2)).m484c(new C5323x(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5318w(m4432c(), false));
    }

    /* renamed from: d */
    public void m4065d(ResultCallBack<Object> resultCallBack) {
        m4114a(5L, resultCallBack);
    }

    /* renamed from: k */
    public void m4042k() {
        this.f17605a.giftListV2(new RequestParams().getDefaultParams()).m484c(new C5281n1(this)).m522a(new C5231c1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5298r0(m4432c(), false));
    }

    /* renamed from: a */
    public void m4101a(String str, long j) {
        m4080b(Observable.m530a(0L, j, TimeUnit.SECONDS).m507a(Schedulers.m549b()).m489b(Schedulers.m549b()).m494b(new C5246g(str)));
    }

    /* renamed from: c */
    public void m4068c(String str, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothCountdownService(new RequestParams().getLiveId(str)).m484c(new C5300r2(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5296q2(m4432c(), false, resultCallBack));
    }

    /* renamed from: b */
    public void m4083b(TaskBoxEntity taskBoxEntity) {
        this.f17605a.getTaskBoxTake(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).m484c(new C5234d0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5230c0(m4432c(), taskBoxEntity));
    }

    /* renamed from: a */
    public void m4095a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f17605a.getLiveInitInfoService(new RequestParams().getLiveInitInfoParams(str, str2, z3)).m484c(new C5256i(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5252h(m4432c(), z, str, str2, z2, z4));
    }

    /* renamed from: b */
    public void m4078b(String str, long j) {
        this.f17605a.getWatchHistoryService(new RequestParams().getWatchHistoryParams(str, j)).m484c(new C5319w0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C5316v0(m4432c(), false));
    }

    /* renamed from: a */
    public void m4103a(String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            m4050h(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(m4432c(), str, new C5262j(str));
        }
    }

    /* renamed from: a */
    public void m4099a(String str, String str2) {
        m4080b(Observable.m530a(0L, 15L, TimeUnit.SECONDS).m507a(Schedulers.m549b()).m489b(Schedulers.m549b()).m494b(new C5326y(str2, str)));
    }

    /* renamed from: b */
    public void m4080b(Disposable bVar) {
        CompositeDisposable aVar = this.f18140g;
        if (aVar != null) {
            aVar.mo446b(bVar);
        }
    }

    /* renamed from: b */
    public void m4084b(ResultCallBack<Object> resultCallBack) {
        m4114a(60L, resultCallBack);
    }

    /* renamed from: b */
    public void m4074b(String str, String str2, String str3, String str4, String str5, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userCommitTaskListService(new RequestParams().getUserCommitIntimateParams(str, str2, str3, str4, str5)).m484c(new C5285o1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5277m1(m4432c(), resultCallBack));
    }

    /* renamed from: a */
    public void m4113a(long j, String str) {
        m4114a(j, new C5332z(str));
    }

    /* renamed from: a */
    public void m4092a(boolean z) {
        ApiRetrofit.getInstance().getApiService().getTaskBoxList(new RequestParams().getTaskBoxListParams()).m484c(new C5226b0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5222a0(m4432c(), false, z));
    }

    /* renamed from: b */
    public void m4087b(long j, String str) {
        m4114a(j, new C5289p1(str));
    }

    /* renamed from: b */
    public void m4085b(long j, String str, String str2, ResultCallBack<List<YYLinkApplyEntity>> resultCallBack) {
        m4114a(j, new C5303s1(str, str2, resultCallBack));
    }

    /* renamed from: b */
    public void m4086b(long j, String str, ResultCallBack<YYNoticeEntity> resultCallBack) {
        m4114a(j, new C5309t1(str, resultCallBack));
    }

    /* renamed from: a */
    public void m4107a(TaskBoxEntity taskBoxEntity) {
        this.f17605a.changeTaskState(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).m484c(new C5243f0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5238e0(m4432c(), false, taskBoxEntity));
    }

    /* renamed from: b */
    public void m4075b(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().voiceRoomLikeActionService(new RequestParams().getYYLinkActionMenuParams(str, str2, str3)).m484c(new C5317v1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5314u1(m4432c(), false));
    }

    /* renamed from: a */
    public void m4108a(PropConfigEntity propConfigEntity, String str) {
        this.f17605a.getUsePropService(new RequestParams().getLiveId(str)).m484c(new C5302s0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5294q0(m4432c(), propConfigEntity));
    }

    /* renamed from: b */
    public void m4077b(String str, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothTeaseService(new RequestParams().getLiveId(str)).m484c(new C5282n2(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5278m2(m4432c(), resultCallBack));
    }

    /* renamed from: a */
    public void m4098a(String str, String str2, ResultCallBack<UserEntity> resultCallBack) {
        m4435a(this.f17605a.getJudgeUserBanPostService(new RequestParams().getJudgeUserBanPostParams(str, str2)), new HttpRxObserver(m4432c(), resultCallBack));
    }

    /* renamed from: a */
    public void m4110a(ResultCallBack<AnchorEntity> resultCallBack) {
        this.f17605a.getAnchorFrozenStatusService(new RequestParams().getDefaultParams()).m484c(new C5330y0(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5324x0(m4432c(), resultCallBack));
    }

    /* renamed from: a */
    public void m4094a(String str, boolean z) {
        this.f17605a.getCheckTicketService(new RequestParams().getUserCheckTicketParams(str)).m484c(new C5223a1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5335z0(m4432c(), z));
    }

    /* renamed from: a */
    public final void m4109a(ComponentsEntity componentsEntity) {
        SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(m4432c(), 274, new C5239e1());
    }

    /* renamed from: a */
    public void m4093a(String str, boolean z, boolean z2) {
        ApiRetrofit.getInstance().getApiService().getPKFPService(new RequestParams().getLiveId(str)).m484c(new C5250g1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5244f1(m4432c(), z, z2));
    }

    /* renamed from: a */
    public void m4114a(long j, ResultCallBack<Object> resultCallBack) {
        if (j > 0) {
            m4080b(Observable.m477e(j, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C5254h1(this, resultCallBack)));
        } else if (resultCallBack != null) {
            resultCallBack.onSuccess(null);
        }
    }

    /* renamed from: a */
    public void m4100a(String str, ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getBuyLiveTicketService(new RequestParams().getLiveId(str)).m484c(new C5273l1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5269k1(m4432c(), resultCallBack));
    }

    /* renamed from: a */
    public void m4111a(long j, String str, String str2, ResultCallBack<YYLinkApplyEntity> resultCallBack) {
        m4114a(j, new C5320w1(str, str2, resultCallBack));
    }

    /* renamed from: a */
    public void m4097a(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserConnectSuccessService(new RequestParams().getVideoLinkUserConnectSuccessParams(str, str2, str3)).m484c(new C5336z1(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5325x1(m4432c(), false));
    }

    /* renamed from: a */
    public void m4089a(boolean z, String str, String str2, ResultCallBack<Object> resultCallBack) {
        Observable mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(str, str2);
        if (z) {
            mVar = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).m484c(new C5224a2(this)).m479d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).m484c(new C5228b2(this)).m479d(new HttpResultFunction());
        }
        mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5232c2(this, m4432c(), false, resultCallBack));
    }

    /* renamed from: a */
    public void m4090a(boolean z, String str, String str2, int i) {
        Observable mVar;
        String userId = UserInfoManager.getInstance().getUserId();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(str, str2, userId, i);
        if (z) {
            mVar = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).m484c(new C5245f2(this)).m479d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).m484c(new C5251g2(this)).m479d(new HttpResultFunction());
        }
        mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5255h2(m4432c(), false));
    }

    /* renamed from: a */
    public void m4112a(long j, String str, ResultCallBack<HJProductEntity> resultCallBack) {
        m4114a(j, new C5259i2(new RequestParams().getLiveId(str), resultCallBack));
    }

    /* renamed from: a */
    public void m4096a(String str, String str2, String str3, String str4, String str5, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothSendService(new RequestParams().getBluetoothSendParams(str, str2, str3, str4, str5)).m484c(new C5274l2(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5270k2(m4432c(), resultCallBack));
    }
}
