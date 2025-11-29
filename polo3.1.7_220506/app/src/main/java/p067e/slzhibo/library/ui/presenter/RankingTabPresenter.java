package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IRankingTabView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.h.e.z0 */
/* loaded from: classes2.dex */
public class RankingTabPresenter extends BasePresenter<IRankingTabView> {

    /* compiled from: RankingTabPresenter.java */
    /* renamed from: e.t.a.h.e.z0$a */
    /* loaded from: classes2.dex */
    public class C5484a implements ResultCallBack<List<LabelEntity>> {
        public C5484a() {
        }

        /* renamed from: a */
        public void onSuccess(List<LabelEntity> list) {
            if (!RankingTabPresenter.this.m4427h()) {
                ((IRankingTabView) RankingTabPresenter.this.m4430e()).mo3051a(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!RankingTabPresenter.this.m4427h()) {
                ((IRankingTabView) RankingTabPresenter.this.m4430e()).mo3050d();
            }
        }
    }

    /* compiled from: RankingTabPresenter.java */
    /* renamed from: e.t.a.h.e.z0$b */
    /* loaded from: classes2.dex */
    public class C5485b implements Function<List<String>, ObservableSource<List<LabelEntity>>> {
        public C5485b() {
        }

        /* renamed from: a */
        public ObservableSource<List<LabelEntity>> apply(List<String> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            boolean a = RankingTabPresenter.this.m3528a(list);
            for (String str : list) {
                char c = 65535;
                int hashCode = str.hashCode();
                if (hashCode != 99228) {
                    if (hashCode != 3645428) {
                        if (hashCode == 104080000 && str.equals("month")) {
                            c = 2;
                        }
                    } else if (str.equals(ConstantUtils.TOP_WEEK)) {
                        c = 1;
                    }
                } else if (str.equals(ConstantUtils.TOP_DAY)) {
                    c = 0;
                }
                if (c == 0) {
                    arrayList.add(new LabelEntity(ConstantUtils.TOP_DAY, RankingTabPresenter.this.m4432c().getString(R$string.fq_top_day), a));
                } else if (c == 1) {
                    arrayList.add(new LabelEntity(ConstantUtils.TOP_WEEK, RankingTabPresenter.this.m4432c().getString(R$string.fq_top_week), a));
                } else if (c == 2) {
                    arrayList.add(new LabelEntity("month", RankingTabPresenter.this.m4432c().getString(R$string.fq_top_month), a));
                }
            }
            return Observable.m503a(arrayList);
        }
    }

    /* compiled from: RankingTabPresenter.java */
    /* renamed from: e.t.a.h.e.z0$c */
    /* loaded from: classes2.dex */
    public class C5486c extends ServerResultFunction<List<String>> {
        public C5486c(RankingTabPresenter z0Var) {
        }
    }

    public RankingTabPresenter(Context context, IRankingTabView q0Var) {
        super(context, q0Var);
    }

    /* renamed from: a */
    public void m3531a(StateView stateView) {
        this.f17605a.getIndexRankConfigService(new RequestParams().getDefaultParams()).m484c(new C5486c(this)).m522a(new C5485b()).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new HttpRxObserver(m4432c(), (ResultCallBack) new C5484a(), stateView, true));
    }

    /* renamed from: a */
    public final boolean m3528a(List<String> list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (TextUtils.equals(str, "all")) {
                    z = true;
                }
            }
        }
        return z;
    }
}
