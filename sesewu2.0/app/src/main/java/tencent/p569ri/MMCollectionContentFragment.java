package tencent.p569ri;

import android.content.res.ColorStateList;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideo;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiHomeRequest;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.header.MaterialHeader;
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
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p538qi.MMApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.ri.k */
/* loaded from: classes.dex */
public final class MMCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f19943q0 = 0;

    /* renamed from: m0 */
    public CollectionContentAdapter f19945m0;

    /* renamed from: n0 */
    public String f19946n0;

    /* renamed from: o0 */
    public int f19947o0;

    /* renamed from: l0 */
    public Map<Integer, View> f19944l0 = new LinkedHashMap();

    /* renamed from: p0 */
    public String f19948p0 = "";

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f19944l0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_mm_collection_id");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…g(KEY_MM_COLLECTION_ID)!!");
        this.f19946n0 = string;
        String string2 = m948L0().getString("key_toolbar_title");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getString(KEY_TOOLBAR_TITLE)!!");
        this.f19948p0 = string2;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: e1 */
    public View mo59e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f19944l0;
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
    /* renamed from: g1 */
    public void mo57g1(SmartRefreshLayout smartRefreshLayout) {
        C5964j.m2153e(smartRefreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m946M0());
        materialHeader.m11342j(R.color.mm_primary_color);
        smartRefreshLayout.m11341A(materialHeader);
        smartRefreshLayout.setBackgroundColor(m939Q().getColor(R.color.mm_default_bg_color));
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: h1 */
    public RecyclerView.AbstractC0169o mo56h1() {
        return new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 4 : 3);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: i1 */
    public void mo55i1(boolean z) {
        if (z) {
            ((SmartRefreshLayout) mo59e1(R.id.refreshLayout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 2.0f, true);
        }
        this.f19947o0 = 0;
        m3750p1();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: j1 */
    public Object mo54j1() {
        CollectionContentAdapter iVar = this.f19945m0;
        if (iVar != null) {
            return iVar;
        }
        C5964j.m2147k("adapter");
        throw null;
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: k1 */
    public RecyclerView.AbstractC0168n mo53k1() {
        return new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(15.0f), false, 0, 0, 14);
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListWithToolBarFragment, tencent.p191fc.AbsNiDongDeSingleListFragment, tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f19944l0.clear();
    }

    @Override // tencent.p191fc.AbsNiDongDeSingleListFragment
    /* renamed from: l1 */
    public void mo52l1() {
        CollectionContentAdapter iVar = new CollectionContentAdapter(this, R.layout.mm_index_item);
        this.f19945m0 = iVar;
        if (iVar != null) {
            iVar.m8741i().m9960i(true);
            CollectionContentAdapter iVar2 = this.f19945m0;
            if (iVar2 != null) {
                LoadMoreModule i = iVar2.m8741i();
                i.f5110a = new OnLoadMoreListener() { // from class: tencent.ri.d
                    @Override // tencent.p244h3.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo82a() {
                        MMCollectionContentFragment kVar = MMCollectionContentFragment.this;
                        int i2 = MMCollectionContentFragment.f19943q0;
                        C5964j.m2153e(kVar, "this$0");
                        kVar.m3750p1();
                    }
                };
                i.m9960i(true);
                CollectionContentAdapter iVar3 = this.f19945m0;
                if (iVar3 != null) {
                    iVar3.f8760i = new AbstractC2229c() { // from class: tencent.ri.a
                        @Override // tencent.p244h3.AbstractC2229c
                        /* renamed from: a */
                        public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                            MMCollectionContentFragment kVar = MMCollectionContentFragment.this;
                            int i3 = MMCollectionContentFragment.f19943q0;
                            C5964j.m2153e(kVar, "this$0");
                            C5964j.m2153e(bVar, "adapter");
                            C5964j.m2153e(view, "view");
                            Object obj = bVar.f8752a.get(i2);
                            MMVideo mMVideo = obj instanceof MMVideo ? (MMVideo) obj : null;
                            if (mMVideo != null) {
                                EnumC4689a aVar = EnumC4689a.MaoMiShiPin;
                                VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(mMVideo.getId()), mMVideo.getName(), mMVideo.getImage(), "", aVar.serviceName, ""), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, mMVideo.getName(), mMVideo.getImage(), String.valueOf(mMVideo.getId()), "", kVar.f19948p0));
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
        mo59e1(R.id.app_bar).setBackgroundColor(m939Q().getColor(R.color.white));
        ((TextView) mo59e1(R.id.nav_title)).setText(this.f19948p0);
        ((TextView) mo59e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.black));
        ((ImageView) mo59e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.black)));
        ((ImageView) mo59e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ri.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MMCollectionContentFragment kVar = MMCollectionContentFragment.this;
                int i = MMCollectionContentFragment.f19943q0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
    }

    /* renamed from: p1 */
    public final void m3750p1() {
        MMApi.C4647a aVar = MMApi.f18193a;
        Objects.requireNonNull(aVar);
        if (MMApi.C4647a.f18195b != null) {
            final int i = this.f19947o0 + 1;
            String str = this.f19946n0;
            if (str != null) {
                MaoMiHomeRequest maoMiHomeRequest = new MaoMiHomeRequest(str, i);
                CompositeDisposable aVar2 = this.f9200e0;
                Objects.requireNonNull(aVar);
                MMApi eVar = MMApi.C4647a.f18195b;
                C5964j.m2155c(eVar);
                String s = OkHttpUtils.m3776s(this.f9202g0.m5363h(maoMiHomeRequest));
                C5964j.m2154d(s, "encrypt(gson.toJson(request))");
                aVar2.mo1729c(eVar.m4509e(s).m3723h(C5174e.f19936a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ri.f
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        MMCollectionContentFragment kVar = MMCollectionContentFragment.this;
                        int i2 = i;
                        List list = (List) obj;
                        int i3 = MMCollectionContentFragment.f19943q0;
                        C5964j.m2153e(kVar, "this$0");
                        ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11329q();
                        CollectionContentAdapter iVar = kVar.f19945m0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            C5964j.m2154d(list, "it");
                            if (i2 == 1) {
                                CollectionContentAdapter iVar2 = kVar.f19945m0;
                                if (iVar2 != null) {
                                    iVar2.m8735r(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            } else {
                                CollectionContentAdapter iVar3 = kVar.f19945m0;
                                if (iVar3 != null) {
                                    iVar3.m8747b(list);
                                } else {
                                    C5964j.m2147k("adapter");
                                    throw null;
                                }
                            }
                            kVar.f19947o0 = i2;
                            return;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, new AbstractC5960c() { // from class: tencent.ri.c
                    @Override // tencent.p702vr.AbstractC5960c
                    public final void accept(Object obj) {
                        MMCollectionContentFragment kVar = MMCollectionContentFragment.this;
                        Throwable th = (Throwable) obj;
                        int i2 = MMCollectionContentFragment.f19943q0;
                        C5964j.m2153e(kVar, "this$0");
                        ((SmartRefreshLayout) kVar.mo59e1(R.id.refreshLayout)).m11329q();
                        CollectionContentAdapter iVar = kVar.f19945m0;
                        if (iVar != null) {
                            iVar.m8741i().m9963f();
                            CollectionContentAdapter iVar2 = kVar.f19945m0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                                Log.e("MMCollectionCF", "", th);
                                AnimatorSetCompat.m2317s0("无更多更数据");
                                return;
                            }
                            C5964j.m2147k("adapter");
                            throw null;
                        }
                        C5964j.m2147k("adapter");
                        throw null;
                    }
                }, C6840a.f25595b, C6840a.f25596c));
                return;
            }
            C5964j.m2147k("collectionId");
            throw null;
        }
    }
}
