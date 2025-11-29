package tencent.p162ef;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p035af.FGApi;
import tencent.p049at.C0969e;
import tencent.p066bf.FGHomeVideosAdapter;
import tencent.p127dc.C1533i;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p225gf.FGRequestBuilder;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: FGSearchFragment.kt */
/* renamed from: tencent.ef.n */
/* loaded from: classes.dex */
public final class C1747n extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f8481n0 = 0;

    /* renamed from: j0 */
    public FGHomeVideosAdapter f8484j0;

    /* renamed from: k0 */
    public int f8485k0;

    /* renamed from: m0 */
    public TextView f8487m0;

    /* renamed from: h0 */
    public Map<Integer, View> f8482h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final FGSearchAdapter f8483i0 = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f8486l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fg_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m8889e1(R.id.cancel_btn)).setTextColor(XJUtil.m3453y(R.color.white));
        ((TextView) m8889e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m8889e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ef.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1747n nVar = C1747n.this;
                int i = C1747n.f8481n0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        ((EditText) m8889e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ef.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C1747n nVar = C1747n.this;
                int i2 = C1747n.f8481n0;
                C5964j.m2153e(nVar, "this$0");
                if (i != 3) {
                    return false;
                }
                nVar.m8886h1();
                nVar.m8887g1();
                return true;
            }
        });
        ((EditText) m8889e1(R.id.search_input)).addTextChangedListener(new FGSearchFragment(this));
        ((RecyclerView) m8889e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m8889e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
        ((RecyclerView) m8889e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f8483i0);
        FGHomeVideosAdapter pVar = new FGHomeVideosAdapter(this, R.layout.fg_home_video_item);
        this.f8484j0 = pVar;
        pVar.m8741i().m9960i(true);
        FGHomeVideosAdapter pVar2 = this.f8484j0;
        if (pVar2 != null) {
            LoadMoreModule i = pVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ef.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1747n nVar = C1747n.this;
                    int i2 = C1747n.f8481n0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m8888f1();
                }
            };
            i.m9960i(true);
            FGHomeVideosAdapter pVar3 = this.f8484j0;
            if (pVar3 != null) {
                pVar3.f8760i = new AbstractC2229c() { // from class: tencent.ef.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C1747n nVar = C1747n.this;
                        int i3 = C1747n.f8481n0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        FGVideo fGVideo = obj instanceof FGVideo ? (FGVideo) obj : null;
                        if (fGVideo != null) {
                            VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(String.valueOf(fGVideo.getId()), fGVideo.getTitle(), fGVideo.getThumb_cover(), fGVideo.getSource_240(), EnumC4689a.FiftyGrey.serviceName, fGVideo.fetchKw()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m8889e1(R.id.lt_rv_search_result)).setLayoutManager(new LinearLayoutManager(m946M0()));
                ((RecyclerView) m8889e1(R.id.lt_rv_search_result)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
                RecyclerView recyclerView = (RecyclerView) m8889e1(R.id.lt_rv_search_result);
                FGHomeVideosAdapter pVar4 = this.f8484j0;
                if (pVar4 != null) {
                    recyclerView.setAdapter(pVar4);
                    FGHomeVideosAdapter pVar5 = this.f8484j0;
                    if (pVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m8889e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f8487m0 = (TextView) inflate;
                        pVar5.m8737p(inflate);
                        Objects.requireNonNull(FGApi.f5497a);
                        FGApi eVar = FGApi.C0889a.f5499b;
                        if (eVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(eVar);
                            aVar.mo1729c(eVar.m9883b(C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvSearch/singleStyle"), FGRequestBuilder.m8432a()).m3712c(C1745j.f8479a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ef.k
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C1747n nVar = C1747n.this;
                                    List list = (List) obj;
                                    int i2 = C1747n.f8481n0;
                                    C5964j.m2153e(nVar, "this$0");
                                    C5964j.m2154d(list, "words");
                                    View inflate2 = nVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) nVar.m8889e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
                                    labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
                                    labelsView.setLabelTextColor(nVar.m939Q().getColor(R.color.white));
                                    labelsView.m12040h(list, C1743h.f8477a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ef.i
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i3) {
                                            C1747n nVar2 = C1747n.this;
                                            int i4 = C1747n.f8481n0;
                                            C5964j.m2153e(nVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord");
                                            ((EditText) nVar2.m8889e1(R.id.search_input)).setText(((YaBoHotWord) obj2).getTitle());
                                            nVar2.m8887g1();
                                        }
                                    });
                                    FGSearchAdapter lVar = nVar.f8483i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(lVar, inflate2, 0, 0, 6, null);
                                }
                            }, C6840a.f25597d));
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
        this.f8482h0.clear();
    }

    /* renamed from: e1 */
    public View m8889e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8482h0;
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
    public final void m8888f1() {
        Objects.requireNonNull(FGApi.f5497a);
        FGApi eVar = FGApi.C0889a.f5499b;
        if (eVar != null) {
            this.f8485k0++;
            this.f9200e0.mo1729c(eVar.m9883b(C5964j.m2149i(C1533i.f7607p, "/api.php/api/MvSearch/video"), FGRequestBuilder.m8431b(this.f8485k0, this.f8486l0)).m3712c(C1737b.f8471a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ef.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1747n nVar = C1747n.this;
                    List list = (List) obj;
                    int i = C1747n.f8481n0;
                    C5964j.m2153e(nVar, "this$0");
                    FGHomeVideosAdapter pVar = nVar.f8484j0;
                    if (pVar != null) {
                        pVar.m8741i().m9963f();
                        int i2 = nVar.f8485k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            FGHomeVideosAdapter pVar2 = nVar.f8484j0;
                            if (pVar2 != null) {
                                LoadMoreModule.m9962g(pVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            FGHomeVideosAdapter pVar3 = nVar.f8484j0;
                            if (pVar3 != null) {
                                pVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            FGHomeVideosAdapter pVar4 = nVar.f8484j0;
                            if (pVar4 != null) {
                                pVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), nVar.f8486l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, nVar.f8486l0, 0, false, 6);
                            outline.m3620j0(nVar.f8486l0, h, spannableStringBuilder, new ForegroundColorSpan(nVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = nVar.f8487m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (nVar.f8487m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.ef.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1747n nVar = C1747n.this;
                    Throwable th = (Throwable) obj;
                    int i = C1747n.f8481n0;
                    C5964j.m2153e(nVar, "this$0");
                    FGHomeVideosAdapter pVar = nVar.f8484j0;
                    if (pVar != null) {
                        pVar.m8741i().m9963f();
                        FGHomeVideosAdapter pVar2 = nVar.f8484j0;
                        if (pVar2 != null) {
                            LoadMoreModule.m9962g(pVar2.m8741i(), false, 1, null);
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
    public final void m8887g1() {
        String obj = ((EditText) m8889e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f8485k0 = 0;
        this.f8486l0 = obj;
        m8888f1();
        ((RecyclerView) m8889e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m8889e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m8886h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m8889e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f8482h0.clear();
    }
}
