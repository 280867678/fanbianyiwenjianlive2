package e.t.a.h.e;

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
import e.t.a.h.f.g.d1;
import f.a.m;
import f.a.r;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: WearCenterPresenter.java */
/* loaded from: classes2.dex */
public class l1 extends e.t.a.e.a<d1> {

    /* renamed from: e  reason: collision with root package name */
    public int f12526e = 30;

    /* renamed from: f  reason: collision with root package name */
    public int f12527f = 1;

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12528a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12529b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ MedalEntity f12530c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f12531d;

        public a(String str, boolean z, MedalEntity medalEntity, int i2) {
            this.f12528a = str;
            this.f12529b = z;
            this.f12530c = medalEntity;
            this.f12531d = i2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((d1) l1.this.e()).b(this.f12529b);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((d1) l1.this.e()).a(this.f12528a, this.f12529b, this.f12530c, this.f12531d);
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12533a;

        public b(String str) {
            this.f12533a = str;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((d1) l1.this.e()).Q();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((d1) l1.this.e()).c(this.f12533a);
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<ChatPreviewEntity> {
        public c(l1 l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public d(l1 l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public e(l1 l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public f(l1 l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class g extends ServerResultFunction<HttpResultPageModel<MedalEntity>> {
        public g(l1 l1Var) {
        }
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class i implements f.a.a0.g<ChatPreviewEntity, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, HttpResultPageModel<MedalEntity>, Map<String, Object>> {
        public i(l1 l1Var) {
        }

        public Map<String, Object> a(ChatPreviewEntity chatPreviewEntity, HttpResultPageModel<MedalEntity> httpResultPageModel, HttpResultPageModel<MedalEntity> httpResultPageModel2, HttpResultPageModel<MedalEntity> httpResultPageModel3, HttpResultPageModel<MedalEntity> httpResultPageModel4) throws Exception {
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
    /* loaded from: classes2.dex */
    public class j implements ResultCallBack<ChatPreviewEntity> {
        public j() {
        }

        /* renamed from: a */
        public void onSuccess(ChatPreviewEntity chatPreviewEntity) {
            ((d1) l1.this.e()).a(chatPreviewEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public l1(Context context, d1 d1Var) {
        super(context, d1Var);
    }

    /* compiled from: WearCenterPresenter.java */
    /* loaded from: classes2.dex */
    public class h extends e.t.a.g.j<Map<String, Object>> {
        public h() {
        }

        @Override // e.t.a.g.j
        public void a(f.a.y.b bVar) {
            super.a(bVar);
            l1.this.a(bVar);
        }

        @Override // e.t.a.g.j, com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!l1.this.h()) {
                ((d1) l1.this.e()).s();
            }
        }

        /* renamed from: a */
        public void onSuccess(Map<String, Object> map) {
            if (!l1.this.h()) {
                ((d1) l1.this.e()).a(map);
            }
        }
    }

    public void a(StateView stateView) {
        m.a(this.f11813a.getChatPreviewService(new RequestParams().getDefaultParams()).c(new c(this)).d(new HttpResultFunction()), this.f11813a.getBadgeListForUsedService(new RequestParams().getPageListParams(this.f12527f, this.f12526e)).c(new d(this)).d(new HttpResultFunction()), this.f11813a.getBadgeListForOwnService(new RequestParams().getPageListParams(this.f12527f, this.f12526e)).c(new e(this)).d(new HttpResultFunction()), this.f11813a.getPrefixListForUsedService(new RequestParams().getPageListParams(this.f12527f, this.f12526e)).c(new f(this)).d(new HttpResultFunction()), this.f11813a.getPrefixForOwnService(new RequestParams().getPageListParams(this.f12527f, this.f12526e)).c(new g(this)).d(new HttpResultFunction()), new i(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new HttpRxObserver(c(), (ResultCallBack) new h(), stateView, true));
    }

    public void i() {
        a(this.f11813a.getChatPreviewService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new j()));
    }

    public void a(String str, boolean z, MedalEntity medalEntity, int i2) {
        a(this.f11813a.equipWearCenterService(new RequestParams().getMarkIdParams(medalEntity.markId)), new HttpRxObserver(c(), new a(str, z, medalEntity, i2)));
    }

    public void a(String str, String str2) {
        a(this.f11813a.cancelWearCenterService(new RequestParams().getMarkIdParams(str2)), new HttpRxObserver(c(), new b(str)));
    }
}
