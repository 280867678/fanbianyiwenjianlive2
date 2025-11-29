package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IWeekStarRankingAnchorView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.m1 */
/* loaded from: classes2.dex */
public class WeekStarRankingAnchorPresenter extends BasePresenter<IWeekStarRankingAnchorView> {

    /* renamed from: e */
    public int f18331e = 5;

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.m1$a */
    /* loaded from: classes2.dex */
    public class C5398a extends SimpleRxObserver<List<WeekStarAnchorEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18332b;

        /* renamed from: c */
        public final /* synthetic */ TextView f18333c;

        /* renamed from: d */
        public final /* synthetic */ TextView f18334d;

        /* renamed from: e */
        public final /* synthetic */ LinearLayout f18335e;

        /* renamed from: f */
        public final /* synthetic */ boolean f18336f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5398a(Context context, boolean z, TextView textView, TextView textView2, LinearLayout linearLayout, boolean z2) {
            super(context);
            this.f18332b = z;
            this.f18333c = textView;
            this.f18334d = textView2;
            this.f18335e = linearLayout;
            this.f18336f = z2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onComplete() {
            super.onComplete();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            if (!WeekStarRankingAnchorPresenter.this.m4427h()) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.m4430e()).mo3135a(this.f18336f);
                this.f18333c.setVisibility(4);
                this.f18334d.setVisibility(0);
                this.f18335e.setVisibility(4);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            WeekStarRankingAnchorPresenter.this.m4434a(bVar);
            if (this.f18332b) {
                this.f18333c.setVisibility(0);
                this.f18334d.setVisibility(4);
                this.f18335e.setVisibility(4);
            }
        }

        public void accept(List<WeekStarAnchorEntity> list) {
            this.f18333c.setVisibility(4);
            this.f18334d.setVisibility(4);
            this.f18335e.setVisibility(0);
            if (!WeekStarRankingAnchorPresenter.this.m4427h()) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.m4430e()).mo3136a(list, this.f18336f);
            }
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.m1$b */
    /* loaded from: classes2.dex */
    public class C5399b implements Function<List<WeekStarAnchorEntity>, ObservableSource<List<WeekStarAnchorEntity>>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18338b;

        public C5399b(boolean z) {
            this.f18338b = z;
        }

        /* renamed from: a */
        public ObservableSource<List<WeekStarAnchorEntity>> apply(List<WeekStarAnchorEntity> list) throws Exception {
            return Observable.m503a(WeekStarRankingAnchorPresenter.this.m3809a(this.f18338b, list));
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.m1$c */
    /* loaded from: classes2.dex */
    public class C5400c extends ServerResultFunction<List<WeekStarAnchorEntity>> {
        public C5400c(WeekStarRankingAnchorPresenter m1Var) {
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.m1$d */
    /* loaded from: classes2.dex */
    public class C5401d extends SimpleRxObserver<WeekStarAnchorEntity> {
        public C5401d(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(WeekStarAnchorEntity weekStarAnchorEntity) {
            ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.m4430e()).mo3137a(weekStarAnchorEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.m4430e()).mo3138U();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            WeekStarRankingAnchorPresenter.this.m4434a(bVar);
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.m1$e */
    /* loaded from: classes2.dex */
    public class C5402e extends ServerResultFunction<WeekStarAnchorEntity> {
        public C5402e(WeekStarRankingAnchorPresenter m1Var) {
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.m1$f */
    /* loaded from: classes2.dex */
    public class C5403f extends SimpleRxObserver<List<WeekStarAnchorEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18341b;

        /* renamed from: c */
        public final /* synthetic */ TextView f18342c;

        /* renamed from: d */
        public final /* synthetic */ TextView f18343d;

        /* renamed from: e */
        public final /* synthetic */ LinearLayout f18344e;

        /* renamed from: f */
        public final /* synthetic */ boolean f18345f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5403f(Context context, boolean z, TextView textView, TextView textView2, LinearLayout linearLayout, boolean z2) {
            super(context);
            this.f18341b = z;
            this.f18342c = textView;
            this.f18343d = textView2;
            this.f18344e = linearLayout;
            this.f18345f = z2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onComplete() {
            super.onComplete();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            if (!WeekStarRankingAnchorPresenter.this.m4427h()) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.m4430e()).mo3135a(this.f18345f);
                this.f18342c.setVisibility(4);
                this.f18343d.setVisibility(0);
                this.f18344e.setVisibility(4);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            WeekStarRankingAnchorPresenter.this.m4434a(bVar);
            if (this.f18341b) {
                this.f18342c.setVisibility(0);
                this.f18343d.setVisibility(4);
                this.f18344e.setVisibility(4);
            }
        }

        public void accept(List<WeekStarAnchorEntity> list) {
            this.f18342c.setVisibility(4);
            this.f18343d.setVisibility(4);
            this.f18344e.setVisibility(0);
            if (!WeekStarRankingAnchorPresenter.this.m4427h()) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.m4430e()).mo3136a(list, this.f18345f);
            }
        }
    }

    public WeekStarRankingAnchorPresenter(Context context, IWeekStarRankingAnchorView e1Var) {
        super(context, e1Var);
    }

    /* renamed from: a */
    public void m3808a(boolean z, boolean z2, String str, LinearLayout linearLayout, TextView textView, TextView textView2, boolean z3, boolean z4) {
        Observable<HttpResultModel<List<WeekStarAnchorEntity>>> mVar;
        if (z2) {
            mVar = this.f17605a.getStarGiftUserListService(new RequestParams().getStarGiftAnchorListParams(str));
        } else {
            mVar = this.f17605a.getStarGiftAnchorListService(new RequestParams().getStarGiftAnchorListParams(str));
        }
        mVar.m484c(new C5400c(this)).m522a((Function) new C5399b(z)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5398a(m4432c(), z4, textView, textView2, linearLayout, z3));
    }

    /* renamed from: a */
    public void m3810a(boolean z, String str, String str2) {
        Observable<HttpResultModel<WeekStarAnchorEntity>> mVar;
        if (z) {
            mVar = this.f17605a.getStarGiftUserRankService(new RequestParams().getStarGiftUserRankParams(str));
        } else {
            mVar = this.f17605a.getStarGiftAnchorRankService(new RequestParams().getStarGiftAnchorRankParams(str, str2));
        }
        mVar.m484c(new C5402e(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5401d(m4432c()));
    }

    /* renamed from: a */
    public void m3813a(LinearLayout linearLayout, TextView textView, TextView textView2, boolean z, boolean z2) {
        Observable.m503a(m3814a(this.f18331e)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5403f(m4432c(), z2, textView, textView2, linearLayout, z));
    }

    /* renamed from: a */
    public final List<WeekStarAnchorEntity> m3814a(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = m4432c().getString(R$string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.name = m4432c().getString(R$string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.userStarGiftNum = "0";
            weekStarAnchorEntity.anchorStarGiftNum = "0";
            weekStarAnchorEntity.giftNum = "0";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final List<WeekStarAnchorEntity> m3809a(boolean z, List<WeekStarAnchorEntity> list) {
        if (list == null || list.isEmpty()) {
            return m3814a(this.f18331e);
        }
        int size = list.size();
        int i = this.f18331e;
        if (size < i) {
            list.addAll(m3814a(i - list.size()));
            return list;
        }
        int size2 = list.size();
        int i2 = this.f18331e;
        return (size2 <= i2 || z) ? list : list.subList(0, i2);
    }
}
