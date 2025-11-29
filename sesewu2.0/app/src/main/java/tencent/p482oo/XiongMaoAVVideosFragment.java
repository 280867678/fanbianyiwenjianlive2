package tencent.p482oo;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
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
import tencent.p191fc.AbsNiDongDeSingleListFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Single;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.oo.i */
/* loaded from: classes.dex */
public final class XiongMaoAVVideosFragment extends AbsNiDongDeSingleListFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f16533o0 = 0;

    /* renamed from: l0 */
    public int f16535l0;

    /* renamed from: n0 */
    public XiongMaoAVVideosAdapter f16537n0;

    /* renamed from: k0 */
    public Map<Integer, View> f16534k0 = new LinkedHashMap();

    /* renamed from: m0 */
    public String f16536m0 = "";

    /* renamed from: p1 */
    public static final XiongMaoAVVideosFragment m5299p1(String str) {
        C5964j.m2153e(str, "path");
        XiongMaoAVVideosFragment iVar = new XiongMaoAVVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putString("LT_VIDEOS_PATH_KEY", str);
        iVar.m936R0(bundle);
        return iVar;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.common_fragment_video_list;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f16534k0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("LT_VIDEOS_PATH_KEY");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f16536m0 = string;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f16534k0;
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
        recyclerView.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m946M0());
        classicsHeader.m11345m(R.color.hg_bg);
        smartRefreshLayout.m11341A(classicsHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11331l();
        }
        this.f16535l0 = 0;
        m5300o1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        XiongMaoAVVideosAdapter hVar = this.f16537n0;
        if (hVar != null) {
            return hVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f16534k0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        XiongMaoAVVideosAdapter hVar = new XiongMaoAVVideosAdapter(this, R.layout.you_shou_video_item);
        this.f16537n0 = hVar;
        LoadMoreModule i = hVar.m8741i();
        i.f5110a = new OnLoadMoreListener() { // from class: tencent.oo.d
            @Override // tencent.p244h3.OnLoadMoreListener
            /* renamed from: a */
            public final void mo82a() {
                XiongMaoAVVideosFragment iVar = XiongMaoAVVideosFragment.this;
                int i2 = XiongMaoAVVideosFragment.f16533o0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m5300o1();
            }
        };
        i.m9960i(true);
        XiongMaoAVVideosAdapter hVar2 = this.f16537n0;
        if (hVar2 != null) {
            hVar2.f8760i = new AbstractC2229c() { // from class: tencent.oo.c
                @Override // tencent.p244h3.AbstractC2229c
                /* renamed from: a */
                public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                    XiongMaoAVVideosFragment iVar = XiongMaoAVVideosFragment.this;
                    int i3 = XiongMaoAVVideosFragment.f16533o0;
                    C5964j.m2153e(iVar, "this$0");
                    C5964j.m2153e(bVar, "adapter");
                    C5964j.m2153e(view, "view");
                    Object obj = bVar.f8752a.get(i2);
                    XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
                    if (xiongMaoVideo != null) {
                        String valueOf = String.valueOf(xiongMaoVideo.getId());
                        String title = xiongMaoVideo.getTitle();
                        String img = xiongMaoVideo.getImg();
                        C5964j.m2153e(img, "originalImgPath");
                        VideoDetailsActivityV2.m11432D(iVar.m946M0(), new Video(valueOf, title, C5964j.m2149i("XIONGMAO211120:", img), xiongMaoVideo.getUrl(), EnumC4689a.XiongMao.serviceName, String.valueOf(xiongMaoVideo.getId())), Boolean.FALSE, null);
                    }
                }
            };
        } else {
            C5964j.m2147k("adapter");
            throw null;
        }
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: n1 */
    public boolean mo81n1() {
        return true;
    }

    /* renamed from: o1 */
    public final void m5300o1() {
        Single kVar;
        XiongMaoApi.C2979a aVar = XiongMaoApi.f12943a;
        Objects.requireNonNull(aVar);
        if (XiongMaoApi.C2979a.f12945b != null) {
            boolean z = true;
            final int i = this.f16535l0 + 1;
            CompositeDisposable aVar2 = this.f9200e0;
            if (this.f16536m0.length() != 0) {
                z = false;
            }
            if (z) {
                Objects.requireNonNull(aVar);
                XiongMaoApi aVar3 = XiongMaoApi.C2979a.f12945b;
                C5964j.m2155c(aVar3);
                kVar = aVar3.m7327j(i).m3712c(C4198a.f16524a);
                C5964j.m2154d(kVar, "{\n            //排行榜\n    …a\n            }\n        }");
            } else {
                Objects.requireNonNull(aVar);
                XiongMaoApi aVar4 = XiongMaoApi.C2979a.f12945b;
                C5964j.m2155c(aVar4);
                kVar = aVar4.m7329h("", this.f16536m0, i).m3712c(C4203f.f16530a);
                C5964j.m2154d(kVar, "{\n            XiongMaoAp…a\n            }\n        }");
            }
            aVar2.mo1729c(kVar.m3712c(C4204g.f16531a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.oo.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiongMaoAVVideosFragment iVar = XiongMaoAVVideosFragment.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = XiongMaoAVVideosFragment.f16533o0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiongMaoAVVideosAdapter hVar = iVar.f16537n0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiongMaoAVVideosAdapter hVar2 = iVar.f16537n0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        if (i2 == 1) {
                            XiongMaoAVVideosAdapter hVar3 = iVar.f16537n0;
                            if (hVar3 != null) {
                                hVar3.m8735r(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        } else {
                            XiongMaoAVVideosAdapter hVar4 = iVar.f16537n0;
                            if (hVar4 != null) {
                                hVar4.m8747b(list);
                            } else {
                                C5964j.m2147k("adapter");
                                throw null;
                            }
                        }
                        iVar.f16535l0 = i2;
                        return;
                    }
                    C5964j.m2147k("adapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.oo.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    XiongMaoAVVideosFragment iVar = XiongMaoAVVideosFragment.this;
                    Throwable th = (Throwable) obj;
                    int i2 = XiongMaoAVVideosFragment.f16533o0;
                    C5964j.m2153e(iVar, "this$0");
                    ((SmartRefreshLayout) iVar.mo59e1(R.id.refreshLayout)).m11329q();
                    XiongMaoAVVideosAdapter hVar = iVar.f16537n0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        XiongMaoAVVideosAdapter hVar2 = iVar.f16537n0;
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
