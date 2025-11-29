package tencent.p290ii;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.comic_reader.ComicReaderActivity;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuChapterPicRequest;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p143ds.SingleFromCallable;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p614t1.View$OnClickListenerC5388c;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.AccountRepo;
import tencent.p768y0.ActivityC6903p;

/* compiled from: ManManLuComicDetailChaptersFragment.kt */
/* renamed from: tencent.ii.l */
/* loaded from: classes.dex */
public final class C2451l extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f10901o0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f10902k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public int f10903l0 = EnumC4689a.ManManLu.type;

    /* renamed from: m0 */
    public List<ManManLuComic> f10904m0 = new ArrayList();

    /* renamed from: n0 */
    public final ManManLuDetailChaptersAdapter f10905n0 = new ManManLuDetailChaptersAdapter(this, R.layout.comic_chapter_item);

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10902k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f10903l0 = bundle.getInt("key_activity_param_1");
            Parcelable[] parcelableArray = bundle.getParcelableArray("key_activity_param_2");
            if (parcelableArray != null) {
                int i = 0;
                int length = parcelableArray.length;
                while (i < length) {
                    Parcelable parcelable = parcelableArray[i];
                    i++;
                    List<ManManLuComic> list = this.f10904m0;
                    Objects.requireNonNull(parcelable, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic");
                    list.add((ManManLuComic) parcelable);
                }
            }
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10902k0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: f1 */
    public void mo58f1(RecyclerView recyclerView) {
        C5964j.m2153e(recyclerView, "recyclerView");
        C5964j.m2153e(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.ii.e
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                C2451l lVar = C2451l.this;
                int i = C2451l.f10901o0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(fVar, "it");
                lVar.m8110o1();
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        m8110o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        return this.f10905n0;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f10902k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        this.f10905n0.f8760i = new AbstractC2229c() { // from class: tencent.ii.d
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                boolean z;
                C2451l lVar = C2451l.this;
                int i2 = C2451l.f10901o0;
                C5964j.m2153e(lVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                ManManLuComic manManLuComic = obj instanceof ManManLuComic ? (ManManLuComic) obj : null;
                if (manManLuComic != null) {
                    if (!AccountRepo.m1210d().m1205i()) {
                        z = false;
                        if (!lVar.m950K0().isFinishing()) {
                            Context M0 = lVar.m946M0();
                            C5964j.m2154d(M0, "requireContext()");
                            AwesomeOneBtnDialog hVar = new AwesomeOneBtnDialog(M0);
                            String str = AbstractApplicationC3661k.f15443b[0];
                            C5964j.m2154d(str, "IMovieAppliction.tips[0]");
                            hVar.m3420f(str);
                            hVar.m3421e(AbstractApplicationC3661k.f15443b[0] + '\n' + ((Object) AbstractApplicationC3661k.f15443b[2]));
                            String str2 = AbstractApplicationC3661k.f15443b[3];
                            C5964j.m2154d(str2, "IMovieAppliction.tips[3]");
                            hVar.m3418h(str2);
                            hVar.f20447f.setOnClickListener(new View$OnClickListenerC5388c(new ManManLuComicDetailChaptersFragment(lVar), hVar));
                            hVar.m3419g();
                        }
                    } else {
                        z = true;
                    }
                    if (z) {
                        ActivityC6903p K0 = lVar.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        int i3 = lVar.f10903l0;
                        String packParams = new ManManLuChapterPicRequest(String.valueOf(manManLuComic.getId()), String.valueOf(manManLuComic.getPages()), String.valueOf(manManLuComic.getChapter())).packParams();
                        C5964j.m2153e(K0, "activity");
                        C5964j.m2153e(packParams, "param");
                        Intent intent = new Intent(K0, ComicReaderActivity.class);
                        intent.putExtra("key_activity_param_1", i3);
                        intent.putExtra("key_activity_param_2", packParams);
                        lVar.m926W0(intent);
                    }
                }
            }
        };
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m8110o1() {
        Objects.requireNonNull(ManManLuApi.f9900a);
        if (ManManLuApi.C2165a.f9902b != null) {
            this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.ii.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C2451l lVar = C2451l.this;
                    int i = C2451l.f10901o0;
                    C5964j.m2153e(lVar, "this$0");
                    return lVar.f10904m0;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ii.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2451l lVar = C2451l.this;
                    List list = (List) obj;
                    int i = C2451l.f10901o0;
                    C5964j.m2153e(lVar, "this$0");
                    C5964j.m2154d(list, "it");
                    if (!list.isEmpty()) {
                        lVar.f10905n0.m8735r(list);
                    }
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                }
            }, new AbstractC5960c() { // from class: tencent.ii.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2451l lVar = C2451l.this;
                    Throwable th = (Throwable) obj;
                    int i = C2451l.f10901o0;
                    C5964j.m2153e(lVar, "this$0");
                    ((SmartRefreshLayout) lVar.mo59e1(R.id.refreshLayout)).m11329q();
                    AnimatorSetCompat.m2317s0("无更多更数据");
                }
            }));
        }
    }
}
