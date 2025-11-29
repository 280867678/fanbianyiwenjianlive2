package tencent.p753xg;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideo;
import com.qq.ssw.v2.nidongde.kuai_gou.search.KuaiGouSearchActivity;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p362ks.Schedulers;
import tencent.p453nq.RefreshLayout;
import tencent.p523q3.Video;
import tencent.p536qg.KuaiGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.xg.h */
/* loaded from: classes.dex */
public final class KuaiGouVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f25435n0 = 0;

    /* renamed from: k0 */
    public Map<Integer, View> f25436k0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f25437l0 = "";

    /* renamed from: m0 */
    public KuaiGouVideosAdapter f25438m0;

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_fg_videos_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f25436k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("FG_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(FG_VIDEOS_PATH_KEY)!!");
        this.f25437l0 = string;
        String string2 = m948L0().getString("FG_VIDEOS_CATEGORY_TITLE_KEY");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…EOS_CATEGORY_TITLE_KEY)!!");
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25436k0;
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
        recyclerView.setBackgroundResource(R.color.fg_action_bar_bg);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.fg_action_bar_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.f3321l0 = new OnRefreshListener() { // from class: tencent.xg.a
            @Override // tencent.p546qq.OnRefreshListener
            /* renamed from: a */
            public final void mo50a(RefreshLayout fVar) {
                KuaiGouVideosFragment hVar = KuaiGouVideosFragment.this;
                int i = KuaiGouVideosFragment.f25435n0;
                C5964j.m2153e(hVar, "this$0");
                C5964j.m2153e(fVar, "it");
                hVar.mo55i1(false);
            }
        };
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new LinearLayoutManager(m946M0());
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        Objects.requireNonNull(KuaiGouApi.f18161a);
        KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
        if (dVar != null) {
            CompositeDisposable aVar = this.f9200e0;
            C5964j.m2155c(dVar);
            aVar.mo1729c(dVar.m4536c(this.f25437l0).m3712c(C6775f.f25433a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.xg.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KuaiGouVideosFragment hVar = KuaiGouVideosFragment.this;
                    List list = (List) obj;
                    int i = KuaiGouVideosFragment.f25435n0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KuaiGouVideosAdapter gVar = hVar.f25438m0;
                    if (gVar != null) {
                        LoadMoreModule.m9962g(gVar.m8741i(), false, 1, null);
                        C5964j.m2154d(list, "it");
                        KuaiGouVideosAdapter gVar2 = hVar.f25438m0;
                        if (gVar2 != null) {
                            gVar2.m8735r(list);
                        } else {
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.xg.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    KuaiGouVideosFragment hVar = KuaiGouVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = KuaiGouVideosFragment.f25435n0;
                    C5964j.m2153e(hVar, "this$0");
                    ((SmartRefreshLayout) hVar.mo59e1(R.id.refreshLayout)).m11329q();
                    KuaiGouVideosAdapter gVar = hVar.f25438m0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        KuaiGouVideosAdapter gVar2 = hVar.f25438m0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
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

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        KuaiGouVideosAdapter gVar = this.f25438m0;
        if (gVar != null) {
            return gVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f25436k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        KuaiGouVideosAdapter gVar = new KuaiGouVideosAdapter(this, R.layout.fg_home_video_item);
        this.f25438m0 = gVar;
        gVar.m8741i().m9960i(false);
        KuaiGouVideosAdapter gVar2 = this.f25438m0;
        if (gVar2 != null) {
            gVar2.f8760i = new AbstractC2229c() { // from class: tencent.xg.c
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                    KuaiGouVideosFragment hVar = KuaiGouVideosFragment.this;
                    int i2 = KuaiGouVideosFragment.f25435n0;
                    C5964j.m2153e(hVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i);
                    KuaiGouVideo kuaiGouVideo = obj instanceof KuaiGouVideo ? (KuaiGouVideo) obj : null;
                    if (kuaiGouVideo != null) {
                        VideoDetailsActivityV2.m11432D(hVar.m946M0(), new Video(String.valueOf(kuaiGouVideo.getRtmp().hashCode()), kuaiGouVideo.getName(), kuaiGouVideo.getPicUrl(), kuaiGouVideo.getRtmp(), EnumC4689a.KuaiGou.serviceName, RandomKeywords.m9084c()), Boolean.FALSE, null);
                    }
                }
            };
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: m1 */
    public void mo1237m1() {
        KuaiGouVideosAdapter gVar = this.f25438m0;
        if (gVar != null) {
            View inflate = m955I().inflate(R.layout.lt_search_input_layout, (ViewGroup) ((RecyclerView) mo59e1(R.id.rv_content)), false);
            EditText editText = (EditText) inflate.findViewById(R.id.search_input);
            Context context = editText.getContext();
            Object obj = ContextCompat.f8603a;
            editText.setBackground(context.getDrawable(R.drawable.nana_shape_search_video));
            editText.setHintTextColor(XJUtil.m3453y(R.color.nana_normal_text_color));
            ImageView imageView = (ImageView) inflate.findViewById(R.id.search_left_icon);
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
            View findViewById = inflate.findViewById(R.id.lt_search_cover_view);
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.xg.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KuaiGouVideosFragment hVar = KuaiGouVideosFragment.this;
                    int i = KuaiGouVideosFragment.f25435n0;
                    C5964j.m2153e(hVar, "this$0");
                    ActivityC6903p K0 = hVar.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    hVar.m926W0(new Intent(K0, KuaiGouSearchActivity.class));
                }
            });
            C5964j.m2154d(inflate, "searchView");
            BaseQuickAdapter.m8736q(gVar, inflate, 0, 0, 6, null);
            return;
        }
        C5964j.m2147k("adapter");
        throw null;
    }
}
