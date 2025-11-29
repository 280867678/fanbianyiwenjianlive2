package tencent.p040ak;

import android.content.res.ColorStateList;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaHotWord;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1514a0;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p574rn.XJSearchAdapter;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p694vj.PaPa51Api;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: PaPaSearchFragment.kt */
/* renamed from: tencent.ak.o */
/* loaded from: classes.dex */
public final class C0930o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f5556n0 = 0;

    /* renamed from: j0 */
    public PaPaSearchListAdapter f5559j0;

    /* renamed from: k0 */
    public int f5560k0;

    /* renamed from: m0 */
    public TextView f5562m0;

    /* renamed from: h0 */
    public Map<Integer, View> f5557h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XJSearchAdapter f5558i0 = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f5561l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.bl_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        TextView textView = (TextView) m9868e1(R.id.cancel_btn);
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: tencent.ak.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0930o oVar = C0930o.this;
                int i = C0930o.f5556n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((EditText) m9868e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ak.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                C0930o oVar = C0930o.this;
                int i2 = C0930o.f5556n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m9865h1();
                oVar.m9866g1();
                return true;
            }
        });
        ((EditText) m9868e1(R.id.search_input)).addTextChangedListener(new PaPaSearchFragment(this));
        int i = 3;
        ((RecyclerView) m9868e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m9868e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m9868e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f5558i0);
        this.f5558i0.f8760i = C0923g.f5549a;
        PaPaSearchListAdapter pVar = new PaPaSearchListAdapter(this, R.layout.bl_video_item);
        this.f5559j0 = pVar;
        pVar.m8741i().m9960i(true);
        PaPaSearchListAdapter pVar2 = this.f5559j0;
        if (pVar2 != null) {
            LoadMoreModule i2 = pVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.ak.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C0930o oVar = C0930o.this;
                    int i3 = C0930o.f5556n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m9867f1();
                }
            };
            i2.m9960i(true);
            PaPaSearchListAdapter pVar3 = this.f5559j0;
            if (pVar3 != null) {
                pVar3.f8760i = new AbstractC2229c() { // from class: tencent.ak.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C0930o oVar = C0930o.this;
                        int i4 = C0930o.f5556n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        PaPaVideo paPaVideo = obj instanceof PaPaVideo ? (PaPaVideo) obj : null;
                        if (paPaVideo != null) {
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(paPaVideo.getV_id()), paPaVideo.getV_title(), paPaVideo.getV_cover(), "", EnumC4689a.PaPa51.serviceName, ""), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m9868e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m9868e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m9868e1(R.id.lt_rv_search_result);
                PaPaSearchListAdapter pVar4 = this.f5559j0;
                if (pVar4 != null) {
                    recyclerView.setAdapter(pVar4);
                    PaPaSearchListAdapter pVar5 = this.f5559j0;
                    if (pVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9868e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f5562m0 = (TextView) inflate;
                        pVar5.m8737p(inflate);
                        Objects.requireNonNull(PaPa51Api.f22663a);
                        PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            String str = C1514a0.f7514d;
                            C5964j.m2154d(str, "CHANNEL_APK");
                            String str2 = C1514a0.f7515e;
                            C5964j.m2154d(str2, "PLATFORM");
                            String str3 = C1514a0.f7516f;
                            C5964j.m2154d(str3, "VERSION");
                            aVar.mo1729c(iVar.m2195d(str, str2, str3).m3712c(C0927k.f5553a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ak.e
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C0930o oVar = C0930o.this;
                                    Set set = (Set) obj;
                                    int i3 = C0930o.f5556n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(set, "it");
                                    List o = C4211b.m5256o(set);
                                    View inflate2 = oVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) oVar.m9868e1(R.id.lt_rv_search_tui_jian)), false);
                                    TextView textView2 = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                                    ColorStateList valueOf = ColorStateList.valueOf(XJUtil.m3453y(R.color.bl_text_sel_color));
                                    Objects.requireNonNull(textView2);
                                    textView2.setCompoundDrawableTintList(valueOf);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                                    labelsView.setBackgroundResource(R.color.bl_bg);
                                    labelsView.setLabelTextColor(oVar.m939Q().getColor(R.color.white));
                                    labelsView.m12040h(o, C0918b.f5544a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ak.i
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView3, Object obj2, int i4) {
                                            C0930o oVar2 = C0930o.this;
                                            int i5 = C0930o.f5556n0;
                                            C5964j.m2153e(oVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.papa51.api.model.PaPaHotWord");
                                            ((EditText) oVar2.m9868e1(R.id.search_input)).setText(((PaPaHotWord) obj2).getHs_name());
                                            oVar2.m9866g1();
                                        }
                                    });
                                    XJSearchAdapter mVar = oVar.f5558i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
                                }
                            }, C0922f.f5548a));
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
        this.f5557h0.clear();
    }

    /* renamed from: e1 */
    public View m9868e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5557h0;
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
    public final void m9867f1() {
        Objects.requireNonNull(PaPa51Api.f22663a);
        PaPa51Api iVar = PaPa51Api.C5905a.f22665b;
        if (iVar != null) {
            int i = this.f5560k0 + 1;
            this.f5560k0 = i;
            CompositeDisposable aVar = this.f9200e0;
            String str = this.f5561l0;
            aVar.mo1729c(LSJUtil.m6761E(iVar, null, 0, i, null, str, str, "", "", null, 267, null).m3712c(C0920d.f5546a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ak.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0930o oVar = C0930o.this;
                    List list = (List) obj;
                    int i2 = C0930o.f5556n0;
                    C5964j.m2153e(oVar, "this$0");
                    PaPaSearchListAdapter pVar = oVar.f5559j0;
                    if (pVar != null) {
                        pVar.m8741i().m9963f();
                        int i3 = oVar.f5560k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            PaPaSearchListAdapter pVar2 = oVar.f5559j0;
                            if (pVar2 != null) {
                                LoadMoreModule.m9962g(pVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            PaPaSearchListAdapter pVar3 = oVar.f5559j0;
                            if (pVar3 != null) {
                                pVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            PaPaSearchListAdapter pVar4 = oVar.f5559j0;
                            if (pVar4 != null) {
                                pVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f5561l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f5561l0, 0, false, 6);
                            outline.m3620j0(oVar.f5561l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f5562m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f5562m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.ak.m
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0930o oVar = C0930o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C0930o.f5556n0;
                    C5964j.m2153e(oVar, "this$0");
                    PaPaSearchListAdapter pVar = oVar.f5559j0;
                    if (pVar != null) {
                        pVar.m8741i().m9963f();
                        PaPaSearchListAdapter pVar2 = oVar.f5559j0;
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
    public final void m9866g1() {
        String obj = ((EditText) m9868e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f5560k0 = 0;
        this.f5561l0 = obj;
        m9867f1();
        ((RecyclerView) m9868e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9868e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9865h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9868e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f5557h0.clear();
    }
}
