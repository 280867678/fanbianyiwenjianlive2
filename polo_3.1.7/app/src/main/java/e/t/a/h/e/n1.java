package e.t.a.h.e;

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
import e.t.a.g.j;
import e.t.a.h.f.g.f1;
import f.a.m;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WeekStarRankingPresenter.java */
/* loaded from: classes2.dex */
public class n1 extends e.t.a.e.a<f1> {

    /* compiled from: WeekStarRankingPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<List<WeekStarAnchorEntity>> {
        public a(n1 n1Var) {
        }
    }

    /* compiled from: WeekStarRankingPresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public b(n1 n1Var) {
        }
    }

    /* compiled from: WeekStarRankingPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements f.a.a0.b<List<GiftDownloadItemEntity>, List<WeekStarAnchorEntity>, List<WeekStarRankingEntity>> {
        public d() {
        }

        /* renamed from: a */
        public List<WeekStarRankingEntity> apply(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) throws Exception {
            return n1.this.a(list, list2);
        }
    }

    public n1(Context context, f1 f1Var) {
        super(context, f1Var);
    }

    public final List<MenuEntity> i() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {R$drawable.fq_ic_week_star_rank_anchor_reward_1, R$drawable.fq_ic_week_star_rank_anchor_reward_2, R$drawable.fq_ic_week_star_rank_anchor_reward_3, R$drawable.fq_ic_week_star_rank_anchor_reward_4};
        String[] stringArray = c().getResources().getStringArray(R$array.fq_week_star_anchor_reward);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            arrayList.add(new MenuEntity(stringArray[i2], iArr[i2]));
        }
        return arrayList;
    }

    public final List<MenuEntity> j() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {R$drawable.fq_ic_week_star_rank_user_reward_1, R$drawable.fq_ic_week_star_rank_user_reward_2, R$drawable.fq_ic_week_star_rank_user_reward_3};
        String[] stringArray = c().getResources().getStringArray(R$array.fq_week_star_user_reward);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            arrayList.add(new MenuEntity(stringArray[i2], iArr[i2]));
        }
        return arrayList;
    }

    /* compiled from: WeekStarRankingPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends j<List<WeekStarRankingEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12569a;

        public c(boolean z) {
            this.f12569a = z;
        }

        @Override // e.t.a.g.j
        public void a(f.a.y.b bVar) {
            super.a(bVar);
            n1.this.a(bVar);
        }

        @Override // e.t.a.g.j, com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!n1.this.h()) {
                ((f1) n1.this.e()).a(this.f12569a);
            }
        }

        /* renamed from: a */
        public void onSuccess(List<WeekStarRankingEntity> list) {
            if (!n1.this.h()) {
                ((f1) n1.this.e()).a(list, this.f12569a);
            }
        }
    }

    public void a(StateView stateView, boolean z, boolean z2) {
        m.b(this.f11813a.getStarGifListService(new RequestParams().getAppIdParams()).c(new b(this)).d(new HttpResultFunction()), this.f11813a.getLastStarGiftAnchorListService(new RequestParams().getAppIdParams()).c(new a(this)).d(new HttpResultFunction()), new d()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new HttpRxObserver(c(), new c(z2), stateView, z));
    }

    public final List<WeekStarRankingEntity> a(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) {
        ArrayList arrayList = new ArrayList();
        WeekStarRankingEntity weekStarRankingEntity = new WeekStarRankingEntity();
        weekStarRankingEntity.itemType = 1;
        weekStarRankingEntity.shineList = a(list2);
        arrayList.add(weekStarRankingEntity);
        WeekStarRankingEntity weekStarRankingEntity2 = new WeekStarRankingEntity();
        weekStarRankingEntity2.itemType = 2;
        weekStarRankingEntity2.giftLabelList = AppUtils.formatWeekStarGiftList(c(), list);
        arrayList.add(weekStarRankingEntity2);
        WeekStarRankingEntity weekStarRankingEntity3 = new WeekStarRankingEntity();
        weekStarRankingEntity3.itemType = 3;
        weekStarRankingEntity3.anchorRewardList = i();
        arrayList.add(weekStarRankingEntity3);
        WeekStarRankingEntity weekStarRankingEntity4 = new WeekStarRankingEntity();
        weekStarRankingEntity4.itemType = 4;
        weekStarRankingEntity4.userRewardList = j();
        arrayList.add(weekStarRankingEntity4);
        return arrayList;
    }

    public final List<WeekStarAnchorEntity> a(List<WeekStarAnchorEntity> list) {
        if (!(list == null || list.isEmpty())) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 5; i2++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = c().getString(R$string.fq_week_star_no_one_ranking);
            weekStarAnchorEntity.giftName = c().getString(R$string.fq_week_star_unspecified);
            weekStarAnchorEntity.avatar = "";
            weekStarAnchorEntity.imgurl = "";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }
}
