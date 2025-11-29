package e.t.a.h.e;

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
import e.t.a.h.f.g.e1;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WeekStarRankingAnchorPresenter.java */
/* loaded from: classes2.dex */
public class m1 extends e.t.a.e.a<e1> {

    /* renamed from: e  reason: collision with root package name */
    public int f12539e = 5;

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<List<WeekStarAnchorEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12540b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ TextView f12541c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ TextView f12542d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ LinearLayout f12543e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ boolean f12544f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, boolean z, TextView textView, TextView textView2, LinearLayout linearLayout, boolean z2) {
            super(context);
            this.f12540b = z;
            this.f12541c = textView;
            this.f12542d = textView2;
            this.f12543e = linearLayout;
            this.f12544f = z2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onComplete() {
            super.onComplete();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            if (!m1.this.h()) {
                ((e1) m1.this.e()).a(this.f12544f);
                this.f12541c.setVisibility(4);
                this.f12542d.setVisibility(0);
                this.f12543e.setVisibility(4);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            m1.this.a(bVar);
            if (this.f12540b) {
                this.f12541c.setVisibility(0);
                this.f12542d.setVisibility(4);
                this.f12543e.setVisibility(4);
            }
        }

        public void accept(List<WeekStarAnchorEntity> list) {
            this.f12541c.setVisibility(4);
            this.f12542d.setVisibility(4);
            this.f12543e.setVisibility(0);
            if (!m1.this.h()) {
                ((e1) m1.this.e()).a(list, this.f12544f);
            }
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements h<List<WeekStarAnchorEntity>, p<List<WeekStarAnchorEntity>>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12546b;

        public b(boolean z) {
            this.f12546b = z;
        }

        /* renamed from: a */
        public p<List<WeekStarAnchorEntity>> apply(List<WeekStarAnchorEntity> list) throws Exception {
            return m.a(m1.this.a(this.f12546b, list));
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<WeekStarAnchorEntity>> {
        public c(m1 m1Var) {
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<WeekStarAnchorEntity> {
        public d(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(WeekStarAnchorEntity weekStarAnchorEntity) {
            ((e1) m1.this.e()).a(weekStarAnchorEntity);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            ((e1) m1.this.e()).U();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            m1.this.a(bVar);
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<WeekStarAnchorEntity> {
        public e(m1 m1Var) {
        }
    }

    /* compiled from: WeekStarRankingAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<List<WeekStarAnchorEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12549b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ TextView f12550c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ TextView f12551d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ LinearLayout f12552e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ boolean f12553f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, boolean z, TextView textView, TextView textView2, LinearLayout linearLayout, boolean z2) {
            super(context);
            this.f12549b = z;
            this.f12550c = textView;
            this.f12551d = textView2;
            this.f12552e = linearLayout;
            this.f12553f = z2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onComplete() {
            super.onComplete();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            if (!m1.this.h()) {
                ((e1) m1.this.e()).a(this.f12553f);
                this.f12550c.setVisibility(4);
                this.f12551d.setVisibility(0);
                this.f12552e.setVisibility(4);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            m1.this.a(bVar);
            if (this.f12549b) {
                this.f12550c.setVisibility(0);
                this.f12551d.setVisibility(4);
                this.f12552e.setVisibility(4);
            }
        }

        public void accept(List<WeekStarAnchorEntity> list) {
            this.f12550c.setVisibility(4);
            this.f12551d.setVisibility(4);
            this.f12552e.setVisibility(0);
            if (!m1.this.h()) {
                ((e1) m1.this.e()).a(list, this.f12553f);
            }
        }
    }

    public m1(Context context, e1 e1Var) {
        super(context, e1Var);
    }

    public void a(boolean z, boolean z2, String str, LinearLayout linearLayout, TextView textView, TextView textView2, boolean z3, boolean z4) {
        m<HttpResultModel<List<WeekStarAnchorEntity>>> mVar;
        if (z2) {
            mVar = this.f11813a.getStarGiftUserListService(new RequestParams().getStarGiftAnchorListParams(str));
        } else {
            mVar = this.f11813a.getStarGiftAnchorListService(new RequestParams().getStarGiftAnchorListParams(str));
        }
        mVar.c(new c(this)).a((h) new b(z)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(c(), z4, textView, textView2, linearLayout, z3));
    }

    public void a(boolean z, String str, String str2) {
        m<HttpResultModel<WeekStarAnchorEntity>> mVar;
        if (z) {
            mVar = this.f11813a.getStarGiftUserRankService(new RequestParams().getStarGiftUserRankParams(str));
        } else {
            mVar = this.f11813a.getStarGiftAnchorRankService(new RequestParams().getStarGiftAnchorRankParams(str, str2));
        }
        mVar.c(new e(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d(c()));
    }

    public void a(LinearLayout linearLayout, TextView textView, TextView textView2, boolean z, boolean z2) {
        m.a(a(this.f12539e)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new f(c(), z2, textView, textView2, linearLayout, z));
    }

    public final List<WeekStarAnchorEntity> a(int i2) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = c().getString(R$string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.name = c().getString(R$string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.userStarGiftNum = "0";
            weekStarAnchorEntity.anchorStarGiftNum = "0";
            weekStarAnchorEntity.giftNum = "0";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }

    public final List<WeekStarAnchorEntity> a(boolean z, List<WeekStarAnchorEntity> list) {
        if (list == null || list.isEmpty()) {
            return a(this.f12539e);
        }
        int size = list.size();
        int i2 = this.f12539e;
        if (size < i2) {
            list.addAll(a(i2 - list.size()));
            return list;
        }
        int size2 = list.size();
        int i3 = this.f12539e;
        return (size2 <= i3 || z) ? list : list.subList(0, i3);
    }
}
