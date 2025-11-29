package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.http.ResultCallBackImpl;
import p067e.slzhibo.library.ui.view.iview.IWeekStarRankingView;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.n1 */
/* loaded from: classes2.dex */
public class WeekStarRankingPresenter extends BasePresenter<IWeekStarRankingView> {

    /* compiled from: WeekStarRankingPresenter.java */
    /* renamed from: e.t.a.h.e.n1$a */
    /* loaded from: classes2.dex */
    public class C5415a extends ServerResultFunction<List<WeekStarAnchorEntity>> {
        public C5415a(WeekStarRankingPresenter n1Var) {
        }
    }

    /* compiled from: WeekStarRankingPresenter.java */
    /* renamed from: e.t.a.h.e.n1$b */
    /* loaded from: classes2.dex */
    public class C5416b extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public C5416b(WeekStarRankingPresenter n1Var) {
        }
    }

    /* compiled from: WeekStarRankingPresenter.java */
    /* renamed from: e.t.a.h.e.n1$d */
    /* loaded from: classes2.dex */
    public class C5418d implements BiFunction<List<GiftDownloadItemEntity>, List<WeekStarAnchorEntity>, List<WeekStarRankingEntity>> {
        public C5418d() {
        }

        /* renamed from: a */
        public List<WeekStarRankingEntity> apply(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) throws Exception {
            return WeekStarRankingPresenter.this.m3749a(list, list2);
        }
    }

    public WeekStarRankingPresenter(Context context, IWeekStarRankingView f1Var) {
        super(context, f1Var);
    }

    /* renamed from: i */
    public final List<MenuEntity> m3745i() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {R$drawable.fq_ic_week_star_rank_anchor_reward_1, R$drawable.fq_ic_week_star_rank_anchor_reward_2, R$drawable.fq_ic_week_star_rank_anchor_reward_3, R$drawable.fq_ic_week_star_rank_anchor_reward_4};
        String[] stringArray = m4432c().getResources().getStringArray(R$array.fq_week_star_anchor_reward);
        for (int i = 0; i < iArr.length; i++) {
            arrayList.add(new MenuEntity(stringArray[i], iArr[i]));
        }
        return arrayList;
    }

    /* renamed from: j */
    public final List<MenuEntity> m3744j() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {R$drawable.fq_ic_week_star_rank_user_reward_1, R$drawable.fq_ic_week_star_rank_user_reward_2, R$drawable.fq_ic_week_star_rank_user_reward_3};
        String[] stringArray = m4432c().getResources().getStringArray(R$array.fq_week_star_user_reward);
        for (int i = 0; i < iArr.length; i++) {
            arrayList.add(new MenuEntity(stringArray[i], iArr[i]));
        }
        return arrayList;
    }

    /* compiled from: WeekStarRankingPresenter.java */
    /* renamed from: e.t.a.h.e.n1$c */
    /* loaded from: classes2.dex */
    public class C5417c extends ResultCallBackImpl<List<WeekStarRankingEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18361a;

        public C5417c(boolean z) {
            this.f18361a = z;
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl
        /* renamed from: a */
        public void mo3534a(Disposable bVar) {
            super.mo3534a(bVar);
            WeekStarRankingPresenter.this.m4434a(bVar);
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!WeekStarRankingPresenter.this.m4427h()) {
                ((IWeekStarRankingView) WeekStarRankingPresenter.this.m4430e()).mo3129a(this.f18361a);
            }
        }

        /* renamed from: a */
        public void onSuccess(List<WeekStarRankingEntity> list) {
            if (!WeekStarRankingPresenter.this.m4427h()) {
                ((IWeekStarRankingView) WeekStarRankingPresenter.this.m4430e()).mo3130a(list, this.f18361a);
            }
        }
    }

    /* renamed from: a */
    public void m3753a(StateView stateView, boolean z, boolean z2) {
        Observable.m490b(this.f17605a.getStarGifListService(new RequestParams().getAppIdParams()).m484c(new C5416b(this)).m479d(new HttpResultFunction()), this.f17605a.getLastStarGiftAnchorListService(new RequestParams().getAppIdParams()).m484c(new C5415a(this)).m479d(new HttpResultFunction()), new C5418d()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new HttpRxObserver(m4432c(), new C5417c(z2), stateView, z));
    }

    /* renamed from: a */
    public final List<WeekStarRankingEntity> m3749a(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) {
        ArrayList arrayList = new ArrayList();
        WeekStarRankingEntity weekStarRankingEntity = new WeekStarRankingEntity();
        weekStarRankingEntity.itemType = 1;
        weekStarRankingEntity.shineList = m3750a(list2);
        arrayList.add(weekStarRankingEntity);
        WeekStarRankingEntity weekStarRankingEntity2 = new WeekStarRankingEntity();
        weekStarRankingEntity2.itemType = 2;
        weekStarRankingEntity2.giftLabelList = AppUtils.formatWeekStarGiftList(m4432c(), list);
        arrayList.add(weekStarRankingEntity2);
        WeekStarRankingEntity weekStarRankingEntity3 = new WeekStarRankingEntity();
        weekStarRankingEntity3.itemType = 3;
        weekStarRankingEntity3.anchorRewardList = m3745i();
        arrayList.add(weekStarRankingEntity3);
        WeekStarRankingEntity weekStarRankingEntity4 = new WeekStarRankingEntity();
        weekStarRankingEntity4.itemType = 4;
        weekStarRankingEntity4.userRewardList = m3744j();
        arrayList.add(weekStarRankingEntity4);
        return arrayList;
    }

    /* renamed from: a */
    public final List<WeekStarAnchorEntity> m3750a(List<WeekStarAnchorEntity> list) {
        if (!(list == null || list.isEmpty())) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = m4432c().getString(R$string.fq_week_star_no_one_ranking);
            weekStarAnchorEntity.giftName = m4432c().getString(R$string.fq_week_star_unspecified);
            weekStarAnchorEntity.avatar = "";
            weekStarAnchorEntity.imgurl = "";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }
}
