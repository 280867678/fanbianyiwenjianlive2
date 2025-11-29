package tencent.p451no;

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
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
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
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p482oo.XiongMaoAVVideosAdapter;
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

/* compiled from: XiongMaoAVSearchFragment.kt */
/* renamed from: tencent.no.o */
/* loaded from: classes.dex */
public final class C3548o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f14994n0 = 0;

    /* renamed from: j0 */
    public XiongMaoAVVideosAdapter f14997j0;

    /* renamed from: k0 */
    public int f14998k0;

    /* renamed from: m0 */
    public TextView f15000m0;

    /* renamed from: h0 */
    public Map<Integer, View> f14995h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XiongMaoAVSearchRecommendAdapter f14996i0 = new XiongMaoAVSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);

    /* renamed from: l0 */
    public String f14999l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ConstraintLayout) m6716e1(R.id.search_container)).setBackgroundResource(R.color.hg_bg);
        ((TextView) m6716e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m6716e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.hg_text_normal_color));
        ((TextView) m6716e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.no.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3548o oVar = C3548o.this;
                int i = C3548o.f14994n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((EditText) m6716e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.no.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C3548o oVar = C3548o.this;
                int i2 = C3548o.f14994n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m6713h1();
                oVar.m6714g1();
                return true;
            }
        });
        ((EditText) m6716e1(R.id.search_input)).addTextChangedListener(new XiongMaoAVSearchFragment(this));
        int i = 3;
        ((RecyclerView) m6716e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        ((RecyclerView) m6716e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
        ((RecyclerView) m6716e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f14996i0);
        this.f14996i0.f8760i = new AbstractC2229c() { // from class: tencent.no.b
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C3548o oVar = C3548o.this;
                int i3 = C3548o.f14994n0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    XiongMaoVideo xiongMaoVideo = obj2 instanceof XiongMaoVideo ? (XiongMaoVideo) obj2 : null;
                    if (xiongMaoVideo != null) {
                        String valueOf = String.valueOf(xiongMaoVideo.getId());
                        String title = xiongMaoVideo.getTitle();
                        String img = xiongMaoVideo.getImg();
                        C5964j.m2153e(img, "originalImgPath");
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(valueOf, title, C5964j.m2149i("XIONGMAO211120:", img), xiongMaoVideo.getUrl(), EnumC4689a.XiongMao.serviceName, String.valueOf(xiongMaoVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        XiongMaoAVVideosAdapter hVar = new XiongMaoAVVideosAdapter(this, R.layout.you_shou_video_item);
        this.f14997j0 = hVar;
        hVar.m8741i().m9960i(true);
        XiongMaoAVVideosAdapter hVar2 = this.f14997j0;
        if (hVar2 != null) {
            LoadMoreModule i2 = hVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.no.l
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3548o oVar = C3548o.this;
                    int i3 = C3548o.f14994n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m6715f1();
                }
            };
            i2.m9960i(true);
            XiongMaoAVVideosAdapter hVar3 = this.f14997j0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.no.g
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C3548o oVar = C3548o.this;
                        int i4 = C3548o.f14994n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        XiongMaoVideo xiongMaoVideo = obj instanceof XiongMaoVideo ? (XiongMaoVideo) obj : null;
                        if (xiongMaoVideo != null) {
                            String valueOf = String.valueOf(xiongMaoVideo.getId());
                            String title = xiongMaoVideo.getTitle();
                            String img = xiongMaoVideo.getImg();
                            C5964j.m2153e(img, "originalImgPath");
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(valueOf, title, C5964j.m2149i("XIONGMAO211120:", img), xiongMaoVideo.getUrl(), EnumC4689a.XiongMao.serviceName, String.valueOf(xiongMaoVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m6716e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m6716e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
                RecyclerView recyclerView = (RecyclerView) m6716e1(R.id.lt_rv_search_result);
                XiongMaoAVVideosAdapter hVar4 = this.f14997j0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    XiongMaoAVVideosAdapter hVar5 = this.f14997j0;
                    if (hVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m6716e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f15000m0 = (TextView) inflate;
                        hVar5.m8737p(inflate);
                        Objects.requireNonNull(XiongMaoApi.f12943a);
                        XiongMaoApi aVar = XiongMaoApi.C2979a.f12945b;
                        if (aVar != null) {
                            CompositeDisposable aVar2 = this.f9200e0;
                            C5964j.m2155c(aVar);
                            aVar2.mo1729c(XJUtil.m3462p(aVar, 0, 1, null).m3712c(C3542h.f14988a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.no.k
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C3548o oVar = C3548o.this;
                                    XiongMaoHotWordsResponse xiongMaoHotWordsResponse = (XiongMaoHotWordsResponse) obj;
                                    int i3 = C3548o.f14994n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    List<XiongMaoHotWord> words = xiongMaoHotWordsResponse.getWords();
                                    View inflate2 = oVar.m955I().inflate(R.layout.hg_search_key_word_view, (ViewGroup) ((RecyclerView) oVar.m6716e1(R.id.lt_rv_search_tui_jian)), false);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(words, C3535a.f14981a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.no.f
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i4) {
                                            C3548o oVar2 = C3548o.this;
                                            int i5 = C3548o.f14994n0;
                                            C5964j.m2153e(oVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord");
                                            ((EditText) oVar2.m6716e1(R.id.search_input)).setText(((XiongMaoHotWord) obj2).getContent());
                                            oVar2.m6714g1();
                                        }
                                    });
                                    XiongMaoAVSearchRecommendAdapter pVar = oVar.f14996i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(pVar, inflate2, 0, 0, 6, null);
                                    List<XiongMaoVideo> video = xiongMaoHotWordsResponse.getVideo();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList, video);
                                    while (c0.hasNext()) {
                                        arrayList.add(new CommonIndexSectionModel(false, (XiongMaoVideo) c0.next()));
                                    }
                                    oVar.f14996i0.m8735r(arrayList);
                                }
                            }, C3537c.f14983a));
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
        this.f14995h0.clear();
    }

    /* renamed from: e1 */
    public View m6716e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14995h0;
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
    public final void m6715f1() {
        Objects.requireNonNull(XiongMaoApi.f12943a);
        XiongMaoApi aVar = XiongMaoApi.C2979a.f12945b;
        if (aVar != null) {
            int i = this.f14998k0 + 1;
            this.f14998k0 = i;
            this.f9200e0.mo1729c(aVar.m7328i(i, 2, this.f14999l0).m3712c(C3544j.f14990a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.no.m
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3548o oVar = C3548o.this;
                    List list = (List) obj;
                    int i2 = C3548o.f14994n0;
                    C5964j.m2153e(oVar, "this$0");
                    XiongMaoAVVideosAdapter hVar = oVar.f14997j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        int i3 = oVar.f14998k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiongMaoAVVideosAdapter hVar2 = oVar.f14997j0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            XiongMaoAVVideosAdapter hVar3 = oVar.f14997j0;
                            if (hVar3 != null) {
                                hVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            XiongMaoAVVideosAdapter hVar4 = oVar.f14997j0;
                            if (hVar4 != null) {
                                hVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f14999l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f14999l0, 0, false, 6);
                            outline.m3620j0(oVar.f14999l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f15000m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f15000m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.no.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3548o oVar = C3548o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3548o.f14994n0;
                    C5964j.m2153e(oVar, "this$0");
                    XiongMaoAVVideosAdapter hVar = oVar.f14997j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        XiongMaoAVVideosAdapter hVar2 = oVar.f14997j0;
                        if (hVar2 != null) {
                            LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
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
    public final void m6714g1() {
        String obj = ((EditText) m6716e1(R.id.search_input)).getText().toString();
        if (obj.length() == 0) {
            AnimatorSetCompat.m2317s0("请输入搜索内容");
            return;
        }
        this.f14998k0 = 0;
        this.f14999l0 = obj;
        m6715f1();
        ((RecyclerView) m6716e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m6716e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m6713h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m6716e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f14995h0.clear();
    }
}
