package tencent.p447nk;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p261hk.QiYouApi;
import tencent.p362ks.Schedulers;
import tencent.p416mk.QiYouHandler;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.nk.i */
/* loaded from: classes.dex */
public final class QiYouVideosFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f14923q0 = 0;

    /* renamed from: m0 */
    public int f14925m0;

    /* renamed from: o0 */
    public QiYouVideosAdapter f14927o0;

    /* renamed from: p0 */
    public int f14928p0;

    /* renamed from: l0 */
    public Map<Integer, View> f14924l0 = new LinkedHashMap();

    /* renamed from: n0 */
    public String f14926n0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((LinearLayout) mo59e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14924l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f14925m0 = bundle.getInt("key_activity_param_1", 0);
            String string = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f14926n0 = string;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14924l0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.qiyou_bg);
        classicsHeader.m11347k(R.color.white);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.nk.e
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                QiYouVideosFragment iVar = QiYouVideosFragment.this;
                int i = QiYouVideosFragment.f14923q0;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(fVar, "it");
                iVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f14928p0 = 0;
        m6723p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        QiYouVideosAdapter hVar = this.f14927o0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14924l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        QiYouVideosAdapter hVar = new QiYouVideosAdapter(this, R.layout.qi_you_index_video_item);
        this.f14927o0 = hVar;
        if (hVar != null) {
            hVar.m8741i().m9960i(true);
            QiYouVideosAdapter hVar2 = this.f14927o0;
            if (hVar2 != null) {
                LoadMoreModule i = hVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.nk.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        QiYouVideosFragment iVar = QiYouVideosFragment.this;
                        int i2 = QiYouVideosFragment.f14923q0;
                        C5964j.m2153e(iVar, "this$0");
                        iVar.m6723p1();
                    }
                };
                i.m9960i(true);
                QiYouVideosAdapter hVar3 = this.f14927o0;
                if (hVar3 != null) {
                    hVar3.f8760i = new AbstractC2229c() { // from class: tencent.nk.b
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            QiYouVideosFragment iVar = QiYouVideosFragment.this;
                            int i3 = QiYouVideosFragment.f14923q0;
                            C5964j.m2153e(iVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            QiYouVideo qiYouVideo = obj instanceof QiYouVideo ? (QiYouVideo) obj : null;
                            if (qiYouVideo != null) {
                                VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), "", EnumC4689a.QiYou.serviceName, String.valueOf(qiYouVideo.getId())), Boolean.FALSE, null);
                            }
                        }
                    };
                } else {
                    C5964j.m2147k("adapter");
                    throw null;
                }
            } else {
                C5964j.m2147k("adapter");
                throw null;
            }
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: o1 */
    public void mo92o1() {
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.nk.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QiYouVideosFragment iVar = QiYouVideosFragment.this;
                int i = QiYouVideosFragment.f14923q0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f14926n0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
    }

    /* renamed from: p1 */
    public final void m6723p1() {
        QiYouApi.C2318a aVar = QiYouApi.f10354a;
        Objects.requireNonNull(aVar);
        if (QiYouApi.C2318a.f10356b != null) {
            final int i = this.f14928p0 + 1;
            QiYouRequest b = QiYouHandler.f13900a.m7007b(String.valueOf(this.f14925m0), String.valueOf(i));
            CompositeDisposable aVar2 = this.f9200e0;
            Objects.requireNonNull(aVar);
            QiYouApi aVar3 = QiYouApi.C2318a.f10356b;
            C5964j.m2155c(aVar3);
            aVar2.mo1729c(aVar3.m8246a(b.getTimestamp(), b.getData(), b.getSign()).m3712c(C3502a.f14914a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.nk.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiYouVideosFragment iVar = QiYouVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = QiYouVideosFragment.f14923q0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    QiYouVideosAdapter hVar = iVar.f14927o0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            QiYouVideosAdapter hVar2 = iVar.f14927o0;
                            if (hVar2 != null) {
                                hVar2.m8741i().m9963f();
                                QiYouVideosAdapter hVar3 = iVar.f14927o0;
                                if (hVar3 != null) {
                                    LoadMoreModule.m9962g(hVar3.m8741i(), false, 1, null);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            if (i2 == 1) {
                                QiYouVideosAdapter hVar4 = iVar.f14927o0;
                                if (hVar4 != null) {
                                    hVar4.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                QiYouVideosAdapter hVar5 = iVar.f14927o0;
                                if (hVar5 != null) {
                                    hVar5.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            iVar.f14928p0 = i2;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.nk.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    QiYouVideosFragment iVar = QiYouVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = QiYouVideosFragment.f14923q0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    QiYouVideosAdapter hVar = iVar.f14927o0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        QiYouVideosAdapter hVar2 = iVar.f14927o0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }));
        }
    }
}
