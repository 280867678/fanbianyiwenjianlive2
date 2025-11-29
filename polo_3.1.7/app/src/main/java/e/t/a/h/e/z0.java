package e.t.a.h.e;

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
import e.t.a.h.f.g.q0;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RankingTabPresenter.java */
/* loaded from: classes2.dex */
public class z0 extends e.t.a.e.a<q0> {

    /* compiled from: RankingTabPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<LabelEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(List<LabelEntity> list) {
            if (!z0.this.h()) {
                ((q0) z0.this.e()).a(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!z0.this.h()) {
                ((q0) z0.this.e()).d();
            }
        }
    }

    /* compiled from: RankingTabPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements h<List<String>, p<List<LabelEntity>>> {
        public b() {
        }

        /* renamed from: a */
        public p<List<LabelEntity>> apply(List<String> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            boolean a2 = z0.this.a(list);
            for (String str : list) {
                char c2 = 65535;
                int hashCode = str.hashCode();
                if (hashCode != 99228) {
                    if (hashCode != 3645428) {
                        if (hashCode == 104080000 && str.equals("month")) {
                            c2 = 2;
                        }
                    } else if (str.equals(ConstantUtils.TOP_WEEK)) {
                        c2 = 1;
                    }
                } else if (str.equals(ConstantUtils.TOP_DAY)) {
                    c2 = 0;
                }
                if (c2 == 0) {
                    arrayList.add(new LabelEntity(ConstantUtils.TOP_DAY, z0.this.c().getString(R$string.fq_top_day), a2));
                } else if (c2 == 1) {
                    arrayList.add(new LabelEntity(ConstantUtils.TOP_WEEK, z0.this.c().getString(R$string.fq_top_week), a2));
                } else if (c2 == 2) {
                    arrayList.add(new LabelEntity("month", z0.this.c().getString(R$string.fq_top_month), a2));
                }
            }
            return m.a(arrayList);
        }
    }

    /* compiled from: RankingTabPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<String>> {
        public c(z0 z0Var) {
        }
    }

    public z0(Context context, q0 q0Var) {
        super(context, q0Var);
    }

    public void a(StateView stateView) {
        this.f11813a.getIndexRankConfigService(new RequestParams().getDefaultParams()).c(new c(this)).a(new b()).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new HttpRxObserver(c(), (ResultCallBack) new a(), stateView, true));
    }

    public final boolean a(List<String> list) {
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
