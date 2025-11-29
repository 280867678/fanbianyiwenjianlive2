package tencent.p065be;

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
import com.qq.ssw.v2.nidongde.bale.api.model.BLHotWord;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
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
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p750xd.BLApi;
import tencent.p764xr.C6840a;

/* compiled from: BLSearchFragment.kt */
/* renamed from: tencent.be.n */
/* loaded from: classes.dex */
public final class C1069n extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f6027n0 = 0;

    /* renamed from: j0 */
    public BLSearchListAdapter f6030j0;

    /* renamed from: k0 */
    public int f6031k0;

    /* renamed from: m0 */
    public TextView f6033m0;

    /* renamed from: h0 */
    public Map<Integer, View> f6028h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XJSearchAdapter f6029i0 = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f6032l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.bl_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        TextView textView = (TextView) m9672e1(R.id.cancel_btn);
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: tencent.be.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1069n nVar = C1069n.this;
                int i = C1069n.f6027n0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        ((EditText) m9672e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.be.k
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                C1069n nVar = C1069n.this;
                int i2 = C1069n.f6027n0;
                C5964j.m2153e(nVar, "this$0");
                if (i != 3) {
                    return false;
                }
                nVar.m9669h1();
                nVar.m9670g1();
                return true;
            }
        });
        ((EditText) m9672e1(R.id.search_input)).addTextChangedListener(new BLSearchFragment(this));
        int i = 3;
        ((RecyclerView) m9672e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m9672e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m9672e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f6029i0);
        this.f6029i0.f8760i = C1059c.f6017a;
        BLSearchListAdapter oVar = new BLSearchListAdapter(this, R.layout.bl_video_item);
        this.f6030j0 = oVar;
        oVar.m8741i().m9960i(true);
        BLSearchListAdapter oVar2 = this.f6030j0;
        if (oVar2 != null) {
            LoadMoreModule i2 = oVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.be.i
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1069n nVar = C1069n.this;
                    int i3 = C1069n.f6027n0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m9671f1();
                }
            };
            i2.m9960i(true);
            BLSearchListAdapter oVar3 = this.f6030j0;
            if (oVar3 != null) {
                oVar3.f8760i = new AbstractC2229c() { // from class: tencent.be.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C1069n nVar = C1069n.this;
                        int i4 = C1069n.f6027n0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        BLVideo bLVideo = obj instanceof BLVideo ? (BLVideo) obj : null;
                        if (bLVideo != null) {
                            VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", EnumC4689a.Bala.serviceName, ""), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m9672e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m9672e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m9672e1(R.id.lt_rv_search_result);
                BLSearchListAdapter oVar4 = this.f6030j0;
                if (oVar4 != null) {
                    recyclerView.setAdapter(oVar4);
                    BLSearchListAdapter oVar5 = this.f6030j0;
                    if (oVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9672e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f6033m0 = (TextView) inflate;
                        oVar5.m8737p(inflate);
                        Objects.requireNonNull(BLApi.f25411a);
                        BLApi iVar = BLApi.C6762a.f25413b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            aVar.mo1729c(iVar.m1244c().m3723h(C1064h.f6022a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.be.d
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C1069n nVar = C1069n.this;
                                    Set set = (Set) obj;
                                    int i3 = C1069n.f6027n0;
                                    C5964j.m2153e(nVar, "this$0");
                                    C5964j.m2154d(set, "it");
                                    List o = C4211b.m5256o(set);
                                    View inflate2 = nVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) nVar.m9672e1(R.id.lt_rv_search_tui_jian)), false);
                                    TextView textView2 = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                                    ColorStateList valueOf = ColorStateList.valueOf(XJUtil.m3453y(R.color.bl_text_sel_color));
                                    Objects.requireNonNull(textView2);
                                    textView2.setCompoundDrawableTintList(valueOf);
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                                    labelsView.setBackgroundResource(R.color.bl_bg);
                                    labelsView.setLabelTextColor(nVar.m939Q().getColor(R.color.white));
                                    labelsView.m12040h(o, C1058b.f6016a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.be.g
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView3, Object obj2, int i4) {
                                            C1069n nVar2 = C1069n.this;
                                            int i5 = C1069n.f6027n0;
                                            C5964j.m2153e(nVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.bale.api.model.BLHotWord");
                                            ((EditText) nVar2.m9672e1(R.id.search_input)).setText(((BLHotWord) obj2).getTitle());
                                            nVar2.m9670g1();
                                        }
                                    });
                                    XJSearchAdapter mVar = nVar.f6029i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
                                }
                            }, C6840a.f25597d, C6840a.f25595b, C6840a.f25596c));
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
        this.f6028h0.clear();
    }

    /* renamed from: e1 */
    public View m9672e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6028h0;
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
    public final void m9671f1() {
        Objects.requireNonNull(BLApi.f25411a);
        BLApi iVar = BLApi.C6762a.f25413b;
        if (iVar != null) {
            int i = this.f6031k0 + 1;
            this.f6031k0 = i;
            this.f9200e0.mo1729c(iVar.m1246a(this.f6032l0, i).m3723h(C1057a.f6015a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.be.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1069n nVar = C1069n.this;
                    List list = (List) obj;
                    int i2 = C1069n.f6027n0;
                    C5964j.m2153e(nVar, "this$0");
                    BLSearchListAdapter oVar = nVar.f6030j0;
                    if (oVar != null) {
                        oVar.m8741i().m9963f();
                        int i3 = nVar.f6031k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            BLSearchListAdapter oVar2 = nVar.f6030j0;
                            if (oVar2 != null) {
                                LoadMoreModule.m9962g(oVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            BLSearchListAdapter oVar3 = nVar.f6030j0;
                            if (oVar3 != null) {
                                oVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            BLSearchListAdapter oVar4 = nVar.f6030j0;
                            if (oVar4 != null) {
                                oVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), nVar.f6032l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, nVar.f6032l0, 0, false, 6);
                            outline.m3620j0(nVar.f6032l0, h, spannableStringBuilder, new ForegroundColorSpan(nVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = nVar.f6033m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (nVar.f6033m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.be.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1069n nVar = C1069n.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C1069n.f6027n0;
                    C5964j.m2153e(nVar, "this$0");
                    BLSearchListAdapter oVar = nVar.f6030j0;
                    if (oVar != null) {
                        oVar.m8741i().m9963f();
                        BLSearchListAdapter oVar2 = nVar.f6030j0;
                        if (oVar2 != null) {
                            LoadMoreModule.m9962g(oVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("searchResultAdapter");
                        throw null;
                    }
                    C5964j.m2147k("searchResultAdapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    /* renamed from: g1 */
    public final void m9670g1() {
        String obj = ((EditText) m9672e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f6031k0 = 0;
        this.f6032l0 = obj;
        m9671f1();
        ((RecyclerView) m9672e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9672e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9669h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9672e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6028h0.clear();
    }
}
