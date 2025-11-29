package e.t.a.h.e;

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
import com.slzhibo.library.model.db.GiftBoxEntity;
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

/* compiled from: SLLivePresenter.java */
/* loaded from: classes2.dex */
public class c1 extends e.t.a.e.a<e.t.a.h.f.g.u0> {

    /* renamed from: e  reason: collision with root package name */
    public boolean f12346e = false;

    /* renamed from: f  reason: collision with root package name */
    public LoadingDialog f12347f = null;

    /* renamed from: g  reason: collision with root package name */
    public f.a.y.a f12348g;

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements f.a.a0.e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12349b;

        /* compiled from: SLLivePresenter.java */
        /* renamed from: e.t.a.h.e.c1$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0127a extends SimpleRxObserver<Object> {
            public C0127a(Context context, boolean z) {
                super(context, z);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<Object> {
            public b(a aVar) {
            }
        }

        public a(String str) {
            this.f12349b = str;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            c1.this.f12346e = true;
            c1.this.f11813a.getLiveEnterActionService(new RequestParams().getUserLiveActionParams(this.f12349b)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((f.a.r) new C0127a(c1.this.c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a0 extends SimpleRxObserver<List<TaskBoxEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12352b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(Context context, boolean z, boolean z2) {
            super(context, z);
            this.f12352b = z2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).y();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }

        public void accept(List<TaskBoxEntity> list) {
            if (list != null) {
                ((e.t.a.h.f.g.u0) c1.this.e()).c(list, this.f12352b);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a1 extends ServerResultFunction<CheckTicketEntity> {
        public a1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a2 extends ServerResultFunction<Object> {
        public a2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<AnchorEntity> {
        public b(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class b0 extends ServerResultFunction<List<TaskBoxEntity>> {
        public b0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class b1 extends SimpleRxObserver<List<ComponentsEntity>> {
        public b1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }

        public void accept(List<ComponentsEntity> list) {
            CacheUtils.saveLocalComponentsCache(list);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class b2 extends ServerResultFunction<Object> {
        public b2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<UserEntity> {
        public c(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(UserEntity userEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).c(userEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.u0) c1.this.e()).h(i2, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class c0 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TaskBoxEntity f12356b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(Context context, TaskBoxEntity taskBoxEntity) {
            super(context);
            this.f12356b = taskBoxEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (obj != null) {
                ((e.t.a.h.f.g.u0) c1.this.e()).b(this.f12356b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).B();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* renamed from: e.t.a.h.e.c1$c1  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0128c1 implements f.a.a0.h<List<GiftDownloadItemEntity>, f.a.p<List<GiftDownloadItemEntity>>> {
        public C0128c1(c1 c1Var) {
        }

        /* renamed from: a */
        public f.a.p<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            e.t.a.f.k.g().e(list);
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (!giftDownloadItemEntity.isLuckyGift()) {
                    arrayList.add(giftDownloadItemEntity);
                }
            }
            return f.a.m.a(arrayList);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class c2 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12358b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c2(c1 c1Var, Context context, boolean z, ResultCallBack resultCallBack) {
            super(context, z);
            this.f12358b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f12358b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<UserEntity> {
        public d(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class d0 extends ServerResultFunction<Object> {
        public d0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class d1 extends ServerResultFunction<List<ComponentsEntity>> {
        public d1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class d2 extends SimpleRxObserver<Object> {
        public d2(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<MyAccountEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12360b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12361c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, boolean z, boolean z2, ResultCallBack resultCallBack) {
            super(context, z);
            this.f12360b = z2;
            this.f12361c = resultCallBack;
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            if (this.f12360b) {
                c1.this.j();
            }
            ((e.t.a.h.f.g.u0) c1.this.e()).a(myAccountEntity);
            ResultCallBack resultCallBack = this.f12361c;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            if (this.f12360b) {
                c1.this.j();
            }
            ((e.t.a.h.f.g.u0) c1.this.e()).b();
            ResultCallBack resultCallBack = this.f12361c;
            if (resultCallBack != null) {
                resultCallBack.onError(0, "");
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
            if (this.f12360b) {
                c1.this.b(true);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class e0 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TaskBoxEntity f12363b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e0(Context context, boolean z, TaskBoxEntity taskBoxEntity) {
            super(context, z);
            this.f12363b = taskBoxEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (obj != null) {
                ((e.t.a.h.f.g.u0) c1.this.e()).c(this.f12363b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12363b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class e1 implements SLLiveSDK.OnCommonCallbackListener {

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends TypeToken<List<ComponentsEntity>> {
            public a(e1 e1Var) {
            }
        }

        public e1() {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataFail(Throwable th, int i2) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
        public void onDataSuccess(Context context, Object obj) {
            if (obj == null) {
                c1.this.s();
            } else if (obj instanceof String) {
                try {
                    List<ComponentsEntity> list = (List) GsonUtils.fromJson((String) obj, new a(this).getType());
                    if (list != null && !list.isEmpty()) {
                        boolean z = false;
                        for (ComponentsEntity componentsEntity : list) {
                            if (componentsEntity.isCacheLotteryComponents()) {
                                z = true;
                            }
                        }
                        if (!z) {
                            list.add(0, c1.this.m());
                        }
                        CacheUtils.saveLocalComponentsCache(list);
                        return;
                    }
                    c1.this.s();
                } catch (Exception unused) {
                    c1.this.s();
                }
            } else {
                c1.this.s();
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class e2 extends ServerResultFunction<Object> {
        public e2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<MyAccountEntity> {
        public f(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class f0 extends ServerResultFunction<Object> {
        public f0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class f1 extends SimpleRxObserver<PKRecordEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12366b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f12367c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f1(Context context, boolean z, boolean z2) {
            super(context);
            this.f12366b = z;
            this.f12367c = z2;
        }

        /* renamed from: a */
        public void accept(PKRecordEntity pKRecordEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12366b, this.f12367c, pKRecordEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class f2 extends ServerResultFunction<Object> {
        public f2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class g implements f.a.a0.e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12369b;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<OnLineUsersEntity> {
            public a(Context context, boolean z) {
                super(context, z);
            }

            /* renamed from: a */
            public void accept(OnLineUsersEntity onLineUsersEntity) {
                if (onLineUsersEntity != null) {
                    ((e.t.a.h.f.g.u0) c1.this.e()).a(onLineUsersEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<OnLineUsersEntity> {
            public b(g gVar) {
            }
        }

        public g(String str) {
            this.f12369b = str;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            c1.this.f11813a.getCurrentOnlineUserListService(new RequestParams().getCurrentOnlineUserList(this.f12369b)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class g0 extends ServerResultFunction<Object> {
        public g0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class g1 extends ServerResultFunction<PKRecordEntity> {
        public g1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class g2 extends ServerResultFunction<Object> {
        public g2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class h0 extends SimpleRxObserver<TrumpetStatusEntity> {
        public h0(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(TrumpetStatusEntity trumpetStatusEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(trumpetStatusEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).c();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class h1 implements f.a.a0.e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12379b;

        public h1(c1 c1Var, ResultCallBack resultCallBack) {
            this.f12379b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            ResultCallBack resultCallBack = this.f12379b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(null);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class h2 extends SimpleRxObserver<Object> {
        public h2(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class i extends ServerResultFunction<LiveInitInfoEntity> {
        public i(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class i0 extends ServerResultFunction<TrumpetStatusEntity> {
        public i0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class i1 extends SimpleRxObserver<Object> {
        public i1(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class i2 implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Map f12382a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12383b;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<HJProductEntity> {
            public a(Context context, boolean z) {
                super(context, z);
            }

            /* renamed from: a */
            public void accept(HJProductEntity hJProductEntity) {
                ResultCallBack resultCallBack = i2.this.f12383b;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(hJProductEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i2, String str) {
                super.onError(i2, str);
                ResultCallBack resultCallBack = i2.this.f12383b;
                if (resultCallBack != null) {
                    resultCallBack.onError(i2, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<HJProductEntity> {
            public b(i2 i2Var) {
            }
        }

        public i2(Map map, ResultCallBack resultCallBack) {
            this.f12382a = map;
            this.f12383b = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().productDetailWindowService(this.f12382a).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class j implements SLLiveSDK.OnAdvChannelCallbackListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12386a;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends TypeToken<List<BannerEntity>> {
            public a(j jVar) {
            }
        }

        public j(String str) {
            this.f12386a = str;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i2, String str) {
            c1.this.h(this.f12386a);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    c1.this.h(this.f12386a);
                    return;
                }
                List<BannerEntity> list = (List) GsonUtils.fromJson(str, new a(this).getType());
                if (list != null && !list.isEmpty()) {
                    ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12386a, list);
                    return;
                }
                c1.this.h(this.f12386a);
            } catch (Exception e2) {
                e2.printStackTrace();
                c1.this.h(this.f12386a);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class j0 implements ResultCallBack<Object> {
        public j0() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.u0) c1.this.e()).e(i2);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((e.t.a.h.f.g.u0) c1.this.e()).N();
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class j1 extends ServerResultFunction<Object> {
        public j1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class j2 extends ServerResultFunction<Object> {
        public j2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class k extends SimpleRxObserver<List<BannerEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12389b;

        public k(String str) {
            this.f12389b = str;
        }

        public void accept(List<BannerEntity> list) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12389b, list);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class k0 extends SimpleRxObserver<Object> {
        public k0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class k2 extends SimpleRxObserver<LYDevEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12394b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k2(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f12394b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(LYDevEntity lYDevEntity) {
            if (lYDevEntity != null) {
                ResultCallBack resultCallBack = this.f12394b;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(lYDevEntity);
                }
                ((e.t.a.h.f.g.u0) c1.this.e()).a(lYDevEntity.balance);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f12394b;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
            if (AppUtils.isBalanceNotEnoughToRecharge(c1.this.c(), i2)) {
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class l extends SimpleRxObserver<List<BannerEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12396b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context, boolean z, String str) {
            super(context, z);
            this.f12396b = str;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).d(this.f12396b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }

        public void accept(List<BannerEntity> list) {
            if (list != null) {
                CacheUtils.saveBannerListByCacheDisk(this.f12396b, list);
                ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12396b, list);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class l0 extends ServerResultFunction<Object> {
        public l0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class l1 extends ServerResultFunction<MyAccountEntity> {
        public l1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class l2 extends ServerResultFunction<LYDevEntity> {
        public l2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class m extends ServerResultFunction<List<BannerEntity>> {
        public m(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class m0 extends SimpleRxObserver<Object> {
        public m0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class m1 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12399b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m1(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f12399b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f12399b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f12399b;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class m2 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12401b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m2(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f12401b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f12401b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f12401b;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class n implements SLLiveSDK.OnAdvChannelCallbackListener {
        public n() {
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i2, String str) {
            c1.this.p();
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    c1.this.p();
                    return;
                }
                BannerEntity bannerEntity = (BannerEntity) GsonUtils.fromJson(str, (Class<Object>) BannerEntity.class);
                if (bannerEntity == null) {
                    c1.this.p();
                } else {
                    ((e.t.a.h.f.g.u0) c1.this.e()).a(bannerEntity);
                }
            } catch (Exception unused) {
                c1.this.p();
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class n0 extends ServerResultFunction<Object> {
        public n0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class n1 extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public n1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class n2 extends ServerResultFunction<Object> {
        public n2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class o extends SimpleRxObserver<BannerEntity> {
        public o() {
        }

        /* renamed from: a */
        public void accept(BannerEntity bannerEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(bannerEntity);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class o0 extends SimpleRxObserver<PropConfigEntity> {
        public o0(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(PropConfigEntity propConfigEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).b(propConfigEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class o1 extends ServerResultFunction<Object> {
        public o1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class o2 extends SimpleRxObserver<Object> {
        public o2(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class p extends SimpleRxObserver<BannerEntity> {
        public p(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(BannerEntity bannerEntity) {
            if (bannerEntity != null) {
                CacheUtils.saveLiveNoticeByCacheDisk(bannerEntity);
                ((e.t.a.h.f.g.u0) c1.this.e()).a(bannerEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class p0 extends ServerResultFunction<PropConfigEntity> {
        public p0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class p1 implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12408a;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<QMInteractTaskListEntity> {
            public a(Context context) {
                super(context);
            }

            /* renamed from: a */
            public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
                List<QMInteractTaskEntity> list;
                if (qMInteractTaskListEntity != null && (list = qMInteractTaskListEntity.intimateTaskList) != null && !list.isEmpty()) {
                    ((e.t.a.h.f.g.u0) c1.this.e()).i(list);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onError(Throwable th) {
                ((e.t.a.h.f.g.u0) c1.this.e()).u();
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<QMInteractTaskListEntity> {
            public b(p1 p1Var) {
            }
        }

        public p1(String str) {
            this.f12408a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().userShowTaskListService(new RequestParams().getLiveId(this.f12408a)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class p2 extends ServerResultFunction<Object> {
        public p2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class q extends ServerResultFunction<BannerEntity> {
        public q(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class q0 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ PropConfigEntity f12411b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q0(Context context, PropConfigEntity propConfigEntity) {
            super(context);
            this.f12411b = propConfigEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12411b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class q1 extends SimpleRxObserver<QMInteractTaskEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12413b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q1(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f12413b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
            if (qMInteractTaskEntity == null || TextUtils.isEmpty(qMInteractTaskEntity.taskId)) {
                onError(-1, "");
                return;
            }
            ResultCallBack resultCallBack = this.f12413b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(qMInteractTaskEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f12413b;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class q2 extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12415b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q2(Context context, boolean z, ResultCallBack resultCallBack) {
            super(context, z);
            this.f12415b = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ResultCallBack resultCallBack = this.f12415b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f12415b;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class r extends SimpleRxObserver<Object> {
        public r(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class r0 extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public r0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            if (list != null) {
                ((e.t.a.h.f.g.u0) c1.this.e()).d(list);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class r1 extends ServerResultFunction<QMInteractTaskEntity> {
        public r1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class r2 extends ServerResultFunction<Object> {
        public r2(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class s extends ServerResultFunction<Object> {
        public s(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class s0 extends ServerResultFunction<Object> {
        public s0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class s1 implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12419a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12420b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12421c;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<List<YYLinkApplyEntity>> {
            public a(Context context) {
                super(context);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i2, String str) {
                super.onError(i2, str);
                ResultCallBack resultCallBack = s1.this.f12421c;
                if (resultCallBack != null) {
                    resultCallBack.onError(i2, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }

            public void accept(List<YYLinkApplyEntity> list) {
                ResultCallBack resultCallBack;
                if (list != null && (resultCallBack = s1.this.f12421c) != null) {
                    resultCallBack.onSuccess(list);
                }
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<List<YYLinkApplyEntity>> {
            public b(s1 s1Var) {
            }
        }

        public s1(String str, String str2, ResultCallBack resultCallBack) {
            this.f12419a = str;
            this.f12420b = str2;
            this.f12421c = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().voiceRoomSeatListService(new RequestParams().getLiveIdCountParams(this.f12419a, this.f12420b)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class s2 extends SimpleRxObserver<AnchorEntity> {
        public s2(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(AnchorEntity anchorEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).d(anchorEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).n();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class t extends SimpleRxObserver<GuardItemEntity> {
        public t(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(GuardItemEntity guardItemEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(guardItemEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).G();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class t0 extends SimpleRxObserver<BoomStatusEntity> {
        public t0(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(BoomStatusEntity boomStatusEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(boomStatusEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            ((e.t.a.h.f.g.u0) c1.this.e()).z();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class t1 implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12427a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12428b;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<YYNoticeEntity> {
            public a(Context context) {
                super(context);
            }

            /* renamed from: a */
            public void accept(YYNoticeEntity yYNoticeEntity) {
                ResultCallBack resultCallBack = t1.this.f12428b;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(yYNoticeEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i2, String str) {
                super.onError(i2, str);
                ResultCallBack resultCallBack = t1.this.f12428b;
                if (resultCallBack != null) {
                    resultCallBack.onError(i2, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<YYNoticeEntity> {
            public b(t1 t1Var) {
            }
        }

        public t1(String str, ResultCallBack resultCallBack) {
            this.f12427a = str;
            this.f12428b = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().getUserLinkNoticeService(new RequestParams().getLiveId(this.f12427a)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class u extends ServerResultFunction<GuardItemEntity> {
        public u(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class u0 extends ServerResultFunction<BoomStatusEntity> {
        public u0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class u1 extends SimpleRxObserver<Object> {
        public u1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class v extends SimpleRxObserver<Object> {
        public v(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class v0 extends SimpleRxObserver<Object> {
        public v0(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class v1 extends ServerResultFunction<Object> {
        public v1(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class w extends SimpleRxObserver<WSAddressEntity> {
        public w(Context context, boolean z) {
            super(context, z);
        }

        /* renamed from: a */
        public void accept(WSAddressEntity wSAddressEntity) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a(wSAddressEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            ((e.t.a.h.f.g.u0) c1.this.e()).V();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class w0 extends ServerResultFunction<Object> {
        public w0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class w1 implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12435a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12436b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12437c;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<YYLinkApplyEntity> {
            public a(Context context) {
                super(context);
            }

            /* renamed from: a */
            public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                ResultCallBack resultCallBack = w1.this.f12437c;
                if (resultCallBack != null) {
                    resultCallBack.onSuccess(yYLinkApplyEntity);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i2, String str) {
                super.onError(i2, str);
                ResultCallBack resultCallBack = w1.this.f12437c;
                if (resultCallBack != null) {
                    resultCallBack.onError(i2, str);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<YYLinkApplyEntity> {
            public b(w1 w1Var) {
            }
        }

        public w1(String str, String str2, ResultCallBack resultCallBack) {
            this.f12435a = str;
            this.f12436b = str2;
            this.f12437c = resultCallBack;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(this.f12435a, this.f12436b)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c()));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class x extends ServerResultFunction<WSAddressEntity> {
        public x(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class x0 extends SimpleRxObserver<AnchorEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12440b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x0(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f12440b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(AnchorEntity anchorEntity) {
            ResultCallBack resultCallBack = this.f12440b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            ResultCallBack resultCallBack = this.f12440b;
            if (resultCallBack != null) {
                resultCallBack.onError(-1, th.getMessage());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class x1 extends SimpleRxObserver<Object> {
        public x1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class y implements f.a.a0.e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12443b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f12444c;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<LiveEntity> {
            public a(Context context, boolean z) {
                super(context, z);
            }

            /* renamed from: a */
            public void accept(LiveEntity liveEntity) {
                if (liveEntity != null) {
                    ((e.t.a.h.f.g.u0) c1.this.e()).a(NumberUtils.string2long(liveEntity.popularity));
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends HttpResultFunction<LiveEntity> {
            public b(y yVar) {
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class c extends ServerResultFunction<LiveEntity> {
            public c(y yVar) {
            }
        }

        public y(String str, String str2) {
            this.f12443b = str;
            this.f12444c = str2;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            e.t.a.g.f.b().a().getLivePopularityService(this.f12443b, UserInfoManager.getInstance().getAppId(), this.f12444c).c(new c(this)).d(new b(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class y0 extends ServerResultFunction<AnchorEntity> {
        public y0(c1 c1Var) {
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class y1 extends SimpleRxObserver<Object> {
        public y1(Context context, boolean z) {
            super(context, z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            ((e.t.a.h.f.g.u0) c1.this.e()).a();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class z implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12448a;

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<List<GiftBoxEntity>> {
            public a(Context context, boolean z) {
                super(context, z);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onError(Throwable th) {
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                c1.this.b(bVar);
            }

            public void accept(List<GiftBoxEntity> list) {
                if (list != null) {
                    ((e.t.a.h.f.g.u0) c1.this.e()).e(list);
                }
            }
        }

        /* compiled from: SLLivePresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<List<GiftBoxEntity>> {
            public b(z zVar) {
            }
        }

        public z(String str) {
            this.f12448a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ApiRetrofit.getInstance().getApiService().getGiftBoxListService(new RequestParams().getGiftBoxListParams(this.f12448a)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a(c1.this.c(), false));
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class z1 extends ServerResultFunction<Object> {
        public z1(c1 c1Var) {
        }
    }

    public c1(Context context, e.t.a.h.f.g.u0 u0Var) {
        super(context, u0Var);
        if (this.f12348g == null) {
            this.f12348g = new f.a.y.a();
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class h extends SimpleRxObserver<LiveInitInfoEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12372b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f12373c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f12374d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ boolean f12375e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ boolean f12376f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, boolean z, String str, String str2, boolean z2, boolean z3) {
            super(context);
            this.f12372b = z;
            this.f12373c = str;
            this.f12374d = str2;
            this.f12375e = z2;
            this.f12376f = z3;
        }

        /* renamed from: a */
        public void accept(LiveInitInfoEntity liveInitInfoEntity) {
            c1.this.j();
            ((e.t.a.h.f.g.u0) c1.this.e()).a(this.f12373c, this.f12374d, liveInitInfoEntity, this.f12375e, this.f12376f);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            c1.this.j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
            c1.this.b(this.f12372b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ((e.t.a.h.f.g.u0) c1.this.e()).a(i2, str);
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class k1 extends SimpleRxObserver<MyAccountEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f12392b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k1(Context context, ResultCallBack resultCallBack) {
            super(context);
            this.f12392b = resultCallBack;
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            c1.this.j();
            ResultCallBack resultCallBack = this.f12392b;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            c1.this.j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
            c1.this.b(true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f12392b;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
        }
    }

    /* compiled from: SLLivePresenter.java */
    /* loaded from: classes2.dex */
    public class z0 extends SimpleRxObserver<CheckTicketEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12451b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z0(Context context, boolean z) {
            super(context);
            this.f12451b = z;
        }

        /* renamed from: a */
        public void accept(CheckTicketEntity checkTicketEntity) {
            c1.this.j();
            ((e.t.a.h.f.g.u0) c1.this.e()).a(checkTicketEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            c1.this.j();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            c1.this.b(bVar);
            c1.this.b(this.f12451b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ((e.t.a.h.f.g.u0) c1.this.e()).e(i2, str);
        }
    }

    public void c(String str) {
        this.f11813a.getBoomStatusService(new RequestParams().getLiveId(str)).c(new u0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new t0(c(), false));
    }

    public void d(String str) {
        this.f11813a.broadcastClickCountUpdate(new RequestParams().getBroadcastClickParams(str)).c(new s(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new r(c(), false));
    }

    public void e(String str) {
        this.f11813a.getPropFragmentConfigService(new RequestParams().getLiveId(str)).c(new p0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new o0(c()));
    }

    public void f(String str) {
        this.f11813a.getMyGuardInfoService(new RequestParams().getPersonalGuardInfoParams(str)).c(new u(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new t(c(), false));
    }

    public void g(String str) {
        this.f11813a.getUserCardInfo(new RequestParams().getUserCardInfoParams(str)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new c(c(), false));
    }

    public final void h(String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            f.a.m.a(CacheUtils.getBannerListByCacheDisk(str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new k(str));
        } else {
            ApiRetrofit.getInstance().getApiService().getBannerListService(new RequestParams().getBannerListParams(str)).c(new m(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new l(c(), false, str));
        }
    }

    public void i() {
        f.a.y.a aVar = this.f12348g;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void j() {
        try {
            if (this.f12347f != null && this.f12347f.isShowing()) {
                this.f12347f.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public void k(String str) {
        if (!AppUtils.isVisitor()) {
            if (TextUtils.equals(ConstantUtils.ENTER_TYPE, str)) {
                this.f12346e = false;
                b(f.a.m.c(10L, TimeUnit.MINUTES, f.a.x.c.a.a()).b(new a(str)));
            } else if (this.f12346e) {
                this.f11813a.getLiveLeaveActionService(new RequestParams().getUserLiveActionParams(str)).c(new g0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((f.a.r) new v(c(), false));
            }
        }
    }

    public void l() {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            p();
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelLiveNoticeListener(c(), new n());
        }
    }

    public void m(String str) {
        this.f11813a.updateClickTrumpetCount(new RequestParams().getTrumpetSendUpdateTrumpetClickCountParams(str)).c(new l0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new k0(c(), false));
    }

    public void n() {
        this.f11813a.getTrumpetStatus(new RequestParams().getDefaultParams()).c(new i0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new h0(c(), false));
    }

    public void o() {
        a(false, (ResultCallBack<MyAccountEntity>) null);
    }

    public final void p() {
        if (CacheUtils.isLiveNoticeByCacheDisk()) {
            f.a.m.a(CacheUtils.getLiveNoticeByCacheDisk()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new o());
        } else {
            ApiRetrofit.getInstance().getApiService().getNoticeListService(new RequestParams().getDefaultParams()).c(new q(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new p(c(), false));
        }
    }

    public void q() {
        if (SLLiveSDK.getSingleton().isLiveGameChannel()) {
            ApiRetrofit.getInstance().getApiService().getGameComponentService(new RequestParams().getDefaultParams()).c(new d1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new b1(c(), false));
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            a((ComponentsEntity) null);
        }
    }

    public void r() {
        ApiRetrofit.getInstance().getApiService().getSendOfflinePrivateMessageService(new RequestParams().getDefaultParams()).c(new j1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new i1(c()));
    }

    public final void s() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m());
        CacheUtils.saveLocalComponentsCache(arrayList);
    }

    public final void b(boolean z2) {
        LoadingDialog loadingDialog;
        if (this.f12347f == null) {
            this.f12347f = new LoadingDialog(c(), false);
        }
        if (z2 && (loadingDialog = this.f12347f) != null && !loadingDialog.isShowing()) {
            this.f12347f.show();
        }
    }

    public void a(String str, int i3) {
        this.f11813a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i3)).c(new j2(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new y1(c(), false));
    }

    public void i(String str) {
        ApiRetrofit.getInstance().getApiService().thermometerBombService(new RequestParams().getThermometerBombParams(str)).c(new p2(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new o2(c(), false));
    }

    public void j(String str) {
        a(this.f11813a.sendTrumpet(new RequestParams().getTrumpetSendParams(str)), new HttpRxObserver(c(), new j0()));
    }

    public void l(String str) {
        this.f11813a.startLiveNoticeClickCountUpdateService(new RequestParams().getVipSeatListParams(str)).c(new n0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new m0(c(), false));
    }

    public void b(String str) {
        ApiRetrofit.getInstance().getApiService().getAnchorInfoService(new RequestParams().getAnchorInfoParams(str)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new s2(c(), false));
    }

    public void c(ResultCallBack<Object> resultCallBack) {
        a(5L, resultCallBack);
    }

    public void d(String str, ResultCallBack<QMInteractTaskEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userPendingTaskService(new RequestParams().getLiveId(str)).c(new r1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new q1(c(), resultCallBack));
    }

    public final ComponentsEntity m() {
        ComponentsEntity componentsEntity = new ComponentsEntity();
        componentsEntity.callType = 2;
        componentsEntity.gameId = "1";
        componentsEntity.name = c().getString(R$string.fq_lottery_menu);
        return componentsEntity;
    }

    public void c(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserRTCErrorService(new RequestParams().getLiveIdCountParams(str, str2)).c(new e2(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new d2(c(), false));
    }

    public void a(boolean z2, ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).c(new f(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new e(c(), false, z2, resultCallBack));
    }

    public void b(String str, String str2) {
        this.f11813a.getWebSocketAddressService(new RequestParams().getWebSocketAddressParams(str, str2)).c(new x(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new w(c(), false));
    }

    public void d(ResultCallBack<Object> resultCallBack) {
        a(5L, resultCallBack);
    }

    public void k() {
        this.f11813a.giftListV2(new RequestParams().getDefaultParams()).c(new n1(this)).a(new C0128c1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new r0(c(), false));
    }

    public void a(String str, long j3) {
        b(f.a.m.a(0L, j3, TimeUnit.SECONDS).a(f.a.f0.b.b()).b(f.a.f0.b.b()).b(new g(str)));
    }

    public void c(String str, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothCountdownService(new RequestParams().getLiveId(str)).c(new r2(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new q2(c(), false, resultCallBack));
    }

    public void b(TaskBoxEntity taskBoxEntity) {
        this.f11813a.getTaskBoxTake(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).c(new d0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new c0(c(), taskBoxEntity));
    }

    public void a(String str, String str2, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f11813a.getLiveInitInfoService(new RequestParams().getLiveInitInfoParams(str, str2, z4)).c(new i(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new h(c(), z2, str, str2, z3, z5));
    }

    public void b(String str, long j3) {
        this.f11813a.getWatchHistoryService(new RequestParams().getWatchHistoryParams(str, j3)).c(new w0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((f.a.r) new v0(c(), false));
    }

    public void a(String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            h(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(c(), str, new j(str));
        }
    }

    public void a(String str, String str2) {
        b(f.a.m.a(0L, 15L, TimeUnit.SECONDS).a(f.a.f0.b.b()).b(f.a.f0.b.b()).b(new y(str2, str)));
    }

    public void b(f.a.y.b bVar) {
        f.a.y.a aVar = this.f12348g;
        if (aVar != null) {
            aVar.b(bVar);
        }
    }

    public void b(ResultCallBack<Object> resultCallBack) {
        a(60L, resultCallBack);
    }

    public void b(String str, String str2, String str3, String str4, String str5, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().userCommitTaskListService(new RequestParams().getUserCommitIntimateParams(str, str2, str3, str4, str5)).c(new o1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new m1(c(), resultCallBack));
    }

    public void a(long j3, String str) {
        a(j3, new z(str));
    }

    public void a(boolean z2) {
        ApiRetrofit.getInstance().getApiService().getTaskBoxList(new RequestParams().getTaskBoxListParams()).c(new b0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a0(c(), false, z2));
    }

    public void b(long j3, String str) {
        a(j3, new p1(str));
    }

    public void b(long j3, String str, String str2, ResultCallBack<List<YYLinkApplyEntity>> resultCallBack) {
        a(j3, new s1(str, str2, resultCallBack));
    }

    public void b(long j3, String str, ResultCallBack<YYNoticeEntity> resultCallBack) {
        a(j3, new t1(str, resultCallBack));
    }

    public void a(TaskBoxEntity taskBoxEntity) {
        this.f11813a.changeTaskState(new RequestParams().getTaskChangeParams(taskBoxEntity.getId())).c(new f0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new e0(c(), false, taskBoxEntity));
    }

    public void b(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().voiceRoomLikeActionService(new RequestParams().getYYLinkActionMenuParams(str, str2, str3)).c(new v1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new u1(c(), false));
    }

    public void a(PropConfigEntity propConfigEntity, String str) {
        this.f11813a.getUsePropService(new RequestParams().getLiveId(str)).c(new s0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new q0(c(), propConfigEntity));
    }

    public void b(String str, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothTeaseService(new RequestParams().getLiveId(str)).c(new n2(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new m2(c(), resultCallBack));
    }

    public void a(String str, String str2, ResultCallBack<UserEntity> resultCallBack) {
        a(this.f11813a.getJudgeUserBanPostService(new RequestParams().getJudgeUserBanPostParams(str, str2)), new HttpRxObserver(c(), resultCallBack));
    }

    public void a(ResultCallBack<AnchorEntity> resultCallBack) {
        this.f11813a.getAnchorFrozenStatusService(new RequestParams().getDefaultParams()).c(new y0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new x0(c(), resultCallBack));
    }

    public void a(String str, boolean z2) {
        this.f11813a.getCheckTicketService(new RequestParams().getUserCheckTicketParams(str)).c(new a1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new z0(c(), z2));
    }

    public final void a(ComponentsEntity componentsEntity) {
        SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(c(), 274, new e1());
    }

    public void a(String str, boolean z2, boolean z3) {
        ApiRetrofit.getInstance().getApiService().getPKFPService(new RequestParams().getLiveId(str)).c(new g1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new f1(c(), z2, z3));
    }

    public void a(long j3, ResultCallBack<Object> resultCallBack) {
        if (j3 > 0) {
            b(f.a.m.e(j3, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new h1(this, resultCallBack)));
        } else if (resultCallBack != null) {
            resultCallBack.onSuccess(null);
        }
    }

    public void a(String str, ResultCallBack<MyAccountEntity> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getBuyLiveTicketService(new RequestParams().getLiveId(str)).c(new l1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new k1(c(), resultCallBack));
    }

    public void a(long j3, String str, String str2, ResultCallBack<YYLinkApplyEntity> resultCallBack) {
        a(j3, new w1(str, str2, resultCallBack));
    }

    public void a(String str, String str2, String str3) {
        ApiRetrofit.getInstance().getApiService().videoRoomUserConnectSuccessService(new RequestParams().getVideoLinkUserConnectSuccessParams(str, str2, str3)).c(new z1(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new x1(c(), false));
    }

    public void a(boolean z2, String str, String str2, ResultCallBack<Object> resultCallBack) {
        f.a.m mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(str, str2);
        if (z2) {
            mVar = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).c(new a2(this)).d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).c(new b2(this)).d(new HttpResultFunction());
        }
        mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new c2(this, c(), false, resultCallBack));
    }

    public void a(boolean z2, String str, String str2, int i3) {
        f.a.m mVar;
        String userId = UserInfoManager.getInstance().getUserId();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(str, str2, userId, i3);
        if (z2) {
            mVar = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).c(new f2(this)).d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).c(new g2(this)).d(new HttpResultFunction());
        }
        mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new h2(c(), false));
    }

    public void a(long j3, String str, ResultCallBack<HJProductEntity> resultCallBack) {
        a(j3, new i2(new RequestParams().getLiveId(str), resultCallBack));
    }

    public void a(String str, String str2, String str3, String str4, String str5, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().bluetoothSendService(new RequestParams().getBluetoothSendParams(str, str2, str3, str4, str5)).c(new l2(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new k2(c(), resultCallBack));
    }
}
