package tencent.p539qj;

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
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMSearchRequestPageModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p162ef.FGSearchAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p415mj.NingMengApi;
import tencent.p446nj.NingMengHomeVideosAdapter;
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

/* compiled from: NingMengSearchFragment.kt */
/* renamed from: tencent.qj.m */
/* loaded from: classes.dex */
public final class C4660m extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f18212n0 = 0;

    /* renamed from: j0 */
    public NingMengHomeVideosAdapter f18215j0;

    /* renamed from: k0 */
    public int f18216k0;

    /* renamed from: m0 */
    public TextView f18218m0;

    /* renamed from: h0 */
    public Map<Integer, View> f18213h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final FGSearchAdapter f18214i0 = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f18217l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fg_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m4505e1(R.id.cancel_btn)).setTextColor(XJUtil.m3453y(R.color.white));
        ((TextView) m4505e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m4505e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.qj.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4660m mVar = C4660m.this;
                int i = C4660m.f18212n0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ((EditText) m4505e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.qj.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C4660m mVar = C4660m.this;
                int i2 = C4660m.f18212n0;
                C5964j.m2153e(mVar, "this$0");
                if (i != 3) {
                    return false;
                }
                mVar.m4502h1();
                mVar.m4503g1();
                return true;
            }
        });
        ((EditText) m4505e1(R.id.search_input)).addTextChangedListener(new NingMengSearchFragment(this));
        ((RecyclerView) m4505e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m4505e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
        ((RecyclerView) m4505e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f18214i0);
        NingMengHomeVideosAdapter rVar = new NingMengHomeVideosAdapter(this, R.layout.fg_home_video_item);
        this.f18215j0 = rVar;
        rVar.m8741i().m9960i(true);
        NingMengHomeVideosAdapter rVar2 = this.f18215j0;
        if (rVar2 != null) {
            LoadMoreModule i = rVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.qj.i
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C4660m mVar = C4660m.this;
                    int i2 = C4660m.f18212n0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m4504f1();
                }
            };
            i.m9960i(true);
            NingMengHomeVideosAdapter rVar3 = this.f18215j0;
            if (rVar3 != null) {
                rVar3.f8760i = new AbstractC2229c() { // from class: tencent.qj.h
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C4660m mVar = C4660m.this;
                        int i3 = C4660m.f18212n0;
                        C5964j.m2153e(mVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        NingMengVideo ningMengVideo = obj instanceof NingMengVideo ? (NingMengVideo) obj : null;
                        if (ningMengVideo != null) {
                            VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(ningMengVideo.getId(), ningMengVideo.getTitle(), ningMengVideo.getCover(), "", EnumC4689a.NingMeng.serviceName, ningMengVideo.getId()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m4505e1(R.id.lt_rv_search_result)).setLayoutManager(new LinearLayoutManager(m946M0()));
                ((RecyclerView) m4505e1(R.id.lt_rv_search_result)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
                RecyclerView recyclerView = (RecyclerView) m4505e1(R.id.lt_rv_search_result);
                NingMengHomeVideosAdapter rVar4 = this.f18215j0;
                if (rVar4 != null) {
                    recyclerView.setAdapter(rVar4);
                    NingMengHomeVideosAdapter rVar5 = this.f18215j0;
                    if (rVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m4505e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f18218m0 = (TextView) inflate;
                        rVar5.m8737p(inflate);
                        Objects.requireNonNull(NingMengApi.f13895a);
                        NingMengApi iVar = NingMengApi.C3268a.f13897b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            aVar.mo1729c(iVar.m7009j(new NMCommonRequestPageModel(1, 10)).m3712c(C4652d.f18204a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.qj.b
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C4660m mVar = C4660m.this;
                                    List list = (List) obj;
                                    int i2 = C4660m.f18212n0;
                                    C5964j.m2153e(mVar, "this$0");
                                    C5964j.m2154d(list, "words");
                                    View inflate2 = mVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) mVar.m4505e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
                                    labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
                                    labelsView.setLabelTextColor(mVar.m939Q().getColor(R.color.white));
                                    labelsView.m12040h(list, C4654f.f18206a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.qj.j
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i3) {
                                            C4660m mVar2 = C4660m.this;
                                            int i4 = C4660m.f18212n0;
                                            C5964j.m2153e(mVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord");
                                            ((EditText) mVar2.m4505e1(R.id.search_input)).setText(((YaBoHotWord) obj2).getTitle());
                                            mVar2.m4503g1();
                                        }
                                    });
                                    FGSearchAdapter lVar = mVar.f18214i0;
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
        this.f18213h0.clear();
    }

    /* renamed from: e1 */
    public View m4505e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f18213h0;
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
    public final void m4504f1() {
        Objects.requireNonNull(NingMengApi.f13895a);
        NingMengApi iVar = NingMengApi.C3268a.f13897b;
        if (iVar != null) {
            int i = this.f18216k0 + 1;
            this.f18216k0 = i;
            this.f9200e0.mo1729c(iVar.m7018a(new NMSearchRequestPageModel(i, 10, this.f18217l0)).m3712c(C4655g.f18207a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.qj.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4660m mVar = C4660m.this;
                    List list = (List) obj;
                    int i2 = C4660m.f18212n0;
                    C5964j.m2153e(mVar, "this$0");
                    NingMengHomeVideosAdapter rVar = mVar.f18215j0;
                    if (rVar != null) {
                        rVar.m8741i().m9963f();
                        int i3 = mVar.f18216k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            NingMengHomeVideosAdapter rVar2 = mVar.f18215j0;
                            if (rVar2 != null) {
                                LoadMoreModule.m9962g(rVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            NingMengHomeVideosAdapter rVar3 = mVar.f18215j0;
                            if (rVar3 != null) {
                                rVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            NingMengHomeVideosAdapter rVar4 = mVar.f18215j0;
                            if (rVar4 != null) {
                                rVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), mVar.f18217l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, mVar.f18217l0, 0, false, 6);
                            outline.m3620j0(mVar.f18217l0, h, spannableStringBuilder, new ForegroundColorSpan(mVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = mVar.f18218m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (mVar.f18218m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.qj.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4660m mVar = C4660m.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C4660m.f18212n0;
                    C5964j.m2153e(mVar, "this$0");
                    NingMengHomeVideosAdapter rVar = mVar.f18215j0;
                    if (rVar != null) {
                        rVar.m8741i().m9963f();
                        NingMengHomeVideosAdapter rVar2 = mVar.f18215j0;
                        if (rVar2 != null) {
                            LoadMoreModule.m9962g(rVar2.m8741i(), false, 1, null);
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
    public final void m4503g1() {
        String obj = ((EditText) m4505e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f18216k0 = 0;
        this.f18217l0 = obj;
        m4504f1();
        ((RecyclerView) m4505e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m4505e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m4502h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m4505e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f18213h0.clear();
    }
}
