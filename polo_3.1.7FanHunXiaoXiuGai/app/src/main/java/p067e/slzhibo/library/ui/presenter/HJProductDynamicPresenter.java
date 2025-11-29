package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.NumberUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.http.ResultCallBackImpl;
import p067e.slzhibo.library.ui.view.iview.IHJProductDynamicView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.z */
/* loaded from: classes2.dex */
public class HJProductDynamicPresenter extends BasePresenter<IHJProductDynamicView> {

    /* compiled from: HJProductDynamicPresenter.java */
    /* renamed from: e.t.a.h.e.z$b */
    /* loaded from: classes2.dex */
    public class C5482b implements Function<HttpResultPageModel<HJProductEntity>, ObservableSource<List<HJProductSectionEntity>>> {

        /* renamed from: b */
        public final /* synthetic */ List f18459b;

        public C5482b(List list) {
            this.f18459b = list;
        }

        /* renamed from: a */
        public ObservableSource<List<HJProductSectionEntity>> apply(HttpResultPageModel<HJProductEntity> httpResultPageModel) throws Exception {
            boolean z = httpResultPageModel != null && httpResultPageModel.isMorePage();
            ArrayList arrayList = new ArrayList();
            List<HJProductEntity> a = HJProductDynamicPresenter.this.m3538a(this.f18459b, httpResultPageModel.dataList);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (HJProductEntity hJProductEntity : a) {
                String sectionHeaderText = hJProductEntity.getSectionHeaderText();
                if (linkedHashMap.containsKey(sectionHeaderText)) {
                    List list = (List) linkedHashMap.get(sectionHeaderText);
                    if (!list.contains(hJProductEntity)) {
                        list.add(hJProductEntity);
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(hJProductEntity);
                    linkedHashMap.put(sectionHeaderText, arrayList2);
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                List<HJProductEntity> list2 = (List) entry.getValue();
                arrayList.add(new HJProductSectionEntity(true, (String) entry.getKey(), z, NumberUtils.string2long(((HJProductEntity) list2.get(0)).createTime, 0L) * 1000));
                for (HJProductEntity hJProductEntity2 : list2) {
                    arrayList.add(new HJProductSectionEntity(hJProductEntity2));
                }
            }
            return Observable.m503a(arrayList);
        }
    }

    /* compiled from: HJProductDynamicPresenter.java */
    /* renamed from: e.t.a.h.e.z$c */
    /* loaded from: classes2.dex */
    public class C5483c extends ServerResultFunction<HttpResultPageModel<HJProductEntity>> {
        public C5483c(HJProductDynamicPresenter zVar) {
        }
    }

    public HJProductDynamicPresenter(Context context, IHJProductDynamicView sVar) {
        super(context, sVar);
    }

    /* compiled from: HJProductDynamicPresenter.java */
    /* renamed from: e.t.a.h.e.z$a */
    /* loaded from: classes2.dex */
    public class C5481a extends ResultCallBackImpl<List<HJProductSectionEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18457a;

        public C5481a(boolean z) {
            this.f18457a = z;
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl
        /* renamed from: a */
        public void mo3534a(Disposable bVar) {
            super.mo3534a(bVar);
            if (this.f18457a) {
                HJProductDynamicPresenter.this.m4434a(bVar);
            }
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HJProductDynamicPresenter.this.m4427h()) {
                ((IHJProductDynamicView) HJProductDynamicPresenter.this.m4430e()).mo3037a(this.f18457a);
            }
        }

        /* renamed from: a */
        public void onSuccess(List<HJProductSectionEntity> list) {
            if (!HJProductDynamicPresenter.this.m4427h()) {
                ((IHJProductDynamicView) HJProductDynamicPresenter.this.m4430e()).mo3038a(list, list.get(0).isMorePage, this.f18457a);
            }
        }
    }

    /* renamed from: a */
    public void m3541a(StateView stateView, boolean z, int i, boolean z2, List<HJProductSectionEntity> list) {
        ApiRetrofit.getInstance().getApiService().productSubscribeListService(new RequestParams().getPageListParams(i)).m484c(new C5483c(this)).m522a(new C5482b(list)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new HttpRxObserver(m4432c(), new C5481a(z2), stateView, z));
    }

    /* renamed from: a */
    public final List<HJProductEntity> m3538a(List<HJProductSectionEntity> list, List<HJProductEntity> list2) {
        T t;
        ArrayList arrayList = new ArrayList();
        for (HJProductSectionEntity hJProductSectionEntity : list) {
            if (!hJProductSectionEntity.isHeader && (t = hJProductSectionEntity.f9733t) != 0) {
                arrayList.add(t);
            }
        }
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }
}
