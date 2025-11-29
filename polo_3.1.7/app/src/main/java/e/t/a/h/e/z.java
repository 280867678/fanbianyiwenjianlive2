package e.t.a.h.e;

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
import e.t.a.g.j;
import e.t.a.h.f.g.s;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: HJProductDynamicPresenter.java */
/* loaded from: classes2.dex */
public class z extends e.t.a.e.a<s> {

    /* compiled from: HJProductDynamicPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements h<HttpResultPageModel<HJProductEntity>, p<List<HJProductSectionEntity>>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f12667b;

        public b(List list) {
            this.f12667b = list;
        }

        /* renamed from: a */
        public p<List<HJProductSectionEntity>> apply(HttpResultPageModel<HJProductEntity> httpResultPageModel) throws Exception {
            boolean z = httpResultPageModel != null && httpResultPageModel.isMorePage();
            ArrayList arrayList = new ArrayList();
            List<HJProductEntity> a2 = z.this.a(this.f12667b, httpResultPageModel.dataList);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (HJProductEntity hJProductEntity : a2) {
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
            return m.a(arrayList);
        }
    }

    /* compiled from: HJProductDynamicPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<HttpResultPageModel<HJProductEntity>> {
        public c(z zVar) {
        }
    }

    public z(Context context, s sVar) {
        super(context, sVar);
    }

    /* compiled from: HJProductDynamicPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends j<List<HJProductSectionEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12665a;

        public a(boolean z) {
            this.f12665a = z;
        }

        @Override // e.t.a.g.j
        public void a(f.a.y.b bVar) {
            super.a(bVar);
            if (this.f12665a) {
                z.this.a(bVar);
            }
        }

        @Override // e.t.a.g.j, com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!z.this.h()) {
                ((s) z.this.e()).a(this.f12665a);
            }
        }

        /* renamed from: a */
        public void onSuccess(List<HJProductSectionEntity> list) {
            if (!z.this.h()) {
                ((s) z.this.e()).a(list, list.get(0).isMorePage, this.f12665a);
            }
        }
    }

    public void a(StateView stateView, boolean z, int i2, boolean z2, List<HJProductSectionEntity> list) {
        ApiRetrofit.getInstance().getApiService().productSubscribeListService(new RequestParams().getPageListParams(i2)).c(new c(this)).a(new b(list)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new HttpRxObserver(c(), new a(z2), stateView, z));
    }

    public final List<HJProductEntity> a(List<HJProductSectionEntity> list, List<HJProductEntity> list2) {
        T t;
        ArrayList arrayList = new ArrayList();
        for (HJProductSectionEntity hJProductSectionEntity : list) {
            if (!hJProductSectionEntity.isHeader && (t = hJProductSectionEntity.t) != 0) {
                arrayList.add(t);
            }
        }
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }
}
