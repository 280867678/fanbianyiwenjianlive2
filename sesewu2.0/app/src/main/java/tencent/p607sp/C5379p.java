package tencent.p607sp;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDSearchRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDHotWord;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p483op.ZYDApi;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p638tp.ZYDVideosAdapter;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: ZYDSearchFragment.kt */
/* renamed from: tencent.sp.p */
/* loaded from: classes.dex */
public final class C5379p extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f20394n0 = 0;

    /* renamed from: j0 */
    public ZYDVideosAdapter f20397j0;

    /* renamed from: k0 */
    public int f20398k0;

    /* renamed from: m0 */
    public TextView f20400m0;

    /* renamed from: h0 */
    public Map<Integer, View> f20395h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final ZYDSearchAdapter f20396i0 = new ZYDSearchAdapter(this, R.layout.zyd_search_item_header, R.layout.lt_gc_video_item);

    /* renamed from: l0 */
    public String f20399l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.zyd_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m3449e1(R.id.zyd_search_container).setBackgroundResource(R.color.hg_bg);
        ((ConstraintLayout) m3449e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m3449e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m3449e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m3449e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.sp.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5379p pVar = C5379p.this;
                int i = C5379p.f20394n0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m950K0().finish();
            }
        });
        ((EditText) m3449e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.sp.k
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C5379p pVar = C5379p.this;
                int i2 = C5379p.f20394n0;
                C5964j.m2153e(pVar, "this$0");
                if (i != 3) {
                    return false;
                }
                pVar.m3446h1();
                pVar.m3447g1();
                return true;
            }
        });
        ((EditText) m3449e1(R.id.search_input)).addTextChangedListener(new ZYDSearchFragment(this));
        int i = 3;
        ((RecyclerView) m3449e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m3449e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m3449e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f20396i0);
        this.f20396i0.f8760i = new AbstractC2229c() { // from class: tencent.sp.h
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C5379p pVar = C5379p.this;
                int i3 = C5379p.f20394n0;
                C5964j.m2153e(pVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    ZYDVideo zYDVideo = obj2 instanceof ZYDVideo ? (ZYDVideo) obj2 : null;
                    if (zYDVideo != null) {
                        VideoDetailsActivityV2.m11432D(pVar.m946M0(), new Video(String.valueOf(zYDVideo.getId()), zYDVideo.getTitle(), zYDVideo.getThumb(), "", EnumC4689a.ZYD.serviceName, String.valueOf(zYDVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        ZYDVideosAdapter iVar = new ZYDVideosAdapter(this, R.layout.lt_gc_video_item);
        this.f20397j0 = iVar;
        iVar.m8741i().m9960i(true);
        ZYDVideosAdapter iVar2 = this.f20397j0;
        if (iVar2 != null) {
            LoadMoreModule i2 = iVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.sp.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5379p pVar = C5379p.this;
                    int i3 = C5379p.f20394n0;
                    C5964j.m2153e(pVar, "this$0");
                    pVar.m3448f1();
                }
            };
            i2.m9960i(true);
            ZYDVideosAdapter iVar3 = this.f20397j0;
            if (iVar3 != null) {
                iVar3.f8760i = new AbstractC2229c() { // from class: tencent.sp.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C5379p pVar = C5379p.this;
                        int i4 = C5379p.f20394n0;
                        C5964j.m2153e(pVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        ZYDVideo zYDVideo = obj instanceof ZYDVideo ? (ZYDVideo) obj : null;
                        if (zYDVideo != null) {
                            VideoDetailsActivityV2.m11432D(pVar.m946M0(), new Video(String.valueOf(zYDVideo.getId()), zYDVideo.getTitle(), zYDVideo.getThumb(), "", EnumC4689a.ZYD.serviceName, String.valueOf(zYDVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m3449e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m3449e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m3449e1(R.id.lt_rv_search_result);
                ZYDVideosAdapter iVar4 = this.f20397j0;
                if (iVar4 != null) {
                    recyclerView.setAdapter(iVar4);
                    ZYDVideosAdapter iVar5 = this.f20397j0;
                    if (iVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m3449e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f20400m0 = (TextView) inflate;
                        iVar5.m8737p(inflate);
                        Objects.requireNonNull(ZYDApi.f16538a);
                        ZYDApi aVar = ZYDApi.C4205a.f16540b;
                        if (aVar != null) {
                            CompositeDisposable aVar2 = this.f9200e0;
                            C5964j.m2155c(aVar);
                            aVar2.mo1729c(aVar.m5298a().m3712c(C5377l.f20391a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sp.a
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C5379p pVar = C5379p.this;
                                    ZYDSearchHotResponse zYDSearchHotResponse = (ZYDSearchHotResponse) obj;
                                    int i3 = C5379p.f20394n0;
                                    C5964j.m2153e(pVar, "this$0");
                                    C5964j.m2154d(zYDSearchHotResponse, "it");
                                    List<ZYDVideo> videoList = zYDSearchHotResponse.getVideoList();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList, videoList);
                                    while (c0.hasNext()) {
                                        arrayList.add(new CommonIndexSectionModel(false, (ZYDVideo) c0.next()));
                                    }
                                    pVar.f20396i0.m8735r(arrayList);
                                    View inflate2 = pVar.m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) pVar.m3449e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(zYDSearchHotResponse.getHot(), C5375j.f20389a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.sp.d
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i4) {
                                            C5379p pVar2 = C5379p.this;
                                            int i5 = C5379p.f20394n0;
                                            C5964j.m2153e(pVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDHotWord");
                                            ((EditText) pVar2.m3449e1(R.id.search_input)).setText(((ZYDHotWord) obj2).getName());
                                            pVar2.m3447g1();
                                        }
                                    });
                                    ZYDSearchAdapter nVar = pVar.f20396i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(nVar, inflate2, 0, 0, 6, null);
                                }
                            }, C5374i.f20388a));
                            return;
                        }
                        return;
                    }
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
                C5964j.m2147k("searchResultAdapter");
                throw null;
            }
            C5964j.m2147k("searchResultAdapter");
            throw null;
        }
        C5964j.m2147k("searchResultAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20395h0.clear();
    }

    /* renamed from: e1 */
    public View m3449e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20395h0;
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

    /* renamed from: f1 */
    public final void m3448f1() {
        Objects.requireNonNull(ZYDApi.f16538a);
        ZYDApi aVar = ZYDApi.C4205a.f16540b;
        if (aVar != null) {
            int i = this.f20398k0 + 1;
            this.f20398k0 = i;
            this.f9200e0.mo1729c(aVar.m5296c(new ZYDSearchRequest(this.f20399l0, String.valueOf(i), null, 4, null)).m3712c(C5371f.f20385a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.sp.m
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5379p pVar = C5379p.this;
                    List list = (List) obj;
                    int i2 = C5379p.f20394n0;
                    C5964j.m2153e(pVar, "this$0");
                    ZYDVideosAdapter iVar = pVar.f20397j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        int i3 = pVar.f20398k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            ZYDVideosAdapter iVar2 = pVar.f20397j0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            ZYDVideosAdapter iVar3 = pVar.f20397j0;
                            if (iVar3 != null) {
                                iVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            ZYDVideosAdapter iVar4 = pVar.f20397j0;
                            if (iVar4 != null) {
                                iVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), pVar.f20399l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, pVar.f20399l0, 0, false, 6);
                            outline.m3620j0(pVar.f20399l0, h, spannableStringBuilder, new ForegroundColorSpan(pVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = pVar.f20400m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (pVar.f20400m0 == null) {
                                    C5964j.m2147k("emptyViewContentUI");
                                    throw null;
                                }
                                return;
                            }
                            C5964j.m2147k("emptyViewContentUI");
                            throw null;
                        }
                    } else {
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                }
            }, new AbstractC5960c() { // from class: tencent.sp.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5379p pVar = C5379p.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C5379p.f20394n0;
                    C5964j.m2153e(pVar, "this$0");
                    ZYDVideosAdapter iVar = pVar.f20397j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        ZYDVideosAdapter iVar2 = pVar.f20397j0;
                        if (iVar2 != null) {
                            LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            }));
        }
    }

    /* renamed from: g1 */
    public final void m3447g1() {
        String obj = ((EditText) m3449e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f20398k0 = 0;
        this.f20399l0 = obj;
        m3448f1();
        ((RecyclerView) m3449e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m3449e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m3446h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m3449e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20395h0.clear();
    }
}
