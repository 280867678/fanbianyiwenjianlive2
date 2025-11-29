package tencent.p790ym;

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
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoSheQuSearchRequest;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1546o0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p533qd.AiQuSearchAdapter;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p666um.WoWoApi;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p697vm.WoWoVideoAdapter;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: WoWoSearchFragment.kt */
/* renamed from: tencent.ym.k */
/* loaded from: classes.dex */
public final class C7067k extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f26615n0 = 0;

    /* renamed from: j0 */
    public WoWoVideoAdapter f26618j0;

    /* renamed from: k0 */
    public int f26619k0;

    /* renamed from: m0 */
    public TextView f26621m0;

    /* renamed from: h0 */
    public Map<Integer, View> f26616h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuSearchAdapter f26617i0 = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);

    /* renamed from: l0 */
    public String f26620l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.wo_wo_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m512e1(R.id.search_container).setBackgroundResource(R.color.wowo_toolbar);
        ((TextView) m512e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m512e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.white));
        ((TextView) m512e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ym.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7067k kVar = C7067k.this;
                int i = C7067k.f26615n0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m512e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ym.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C7067k kVar = C7067k.this;
                int i2 = C7067k.f26615n0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m509h1();
                kVar.m510g1();
                return true;
            }
        });
        ((EditText) m512e1(R.id.search_input)).addTextChangedListener(new WoWoSearchFragment(this));
        ((RecyclerView) m512e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m512e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m512e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f26617i0);
        WoWoVideoAdapter nVar = new WoWoVideoAdapter(this, R.layout.wowo_video_item);
        this.f26618j0 = nVar;
        nVar.m8741i().m9960i(true);
        WoWoVideoAdapter nVar2 = this.f26618j0;
        if (nVar2 != null) {
            LoadMoreModule i = nVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ym.h
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C7067k kVar = C7067k.this;
                    int i2 = C7067k.f26615n0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m511f1();
                }
            };
            i.m9960i(true);
            WoWoVideoAdapter nVar3 = this.f26618j0;
            if (nVar3 != null) {
                nVar3.f8760i = new AbstractC2229c() { // from class: tencent.ym.g
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C7067k kVar = C7067k.this;
                        int i3 = C7067k.f26615n0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        WoWoVideo woWoVideo = obj instanceof WoWoVideo ? (WoWoVideo) obj : null;
                        if (woWoVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(woWoVideo.getId()), woWoVideo.getVideoName(), woWoVideo.getVideoCover(), "", EnumC4689a.WO_WO_SHE_QU.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m512e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m512e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m512e1(R.id.lt_rv_search_result);
                WoWoVideoAdapter nVar4 = this.f26618j0;
                if (nVar4 != null) {
                    recyclerView.setAdapter(nVar4);
                    WoWoVideoAdapter nVar5 = this.f26618j0;
                    if (nVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m512e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f26621m0 = (TextView) inflate;
                        nVar5.m8737p(inflate);
                        String[] strArr = RandomKeywords.f7567b;
                        C5964j.m2154d(strArr, "keywords");
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        int i2 = 0;
                        while (i2 < length) {
                            String str = strArr[i2];
                            i2++;
                            arrayList.add(RandomKeywords.m9086a(str));
                        }
                        List l = C4211b.m5259l(arrayList);
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m512e1(R.id.lt_rv_search_tui_jian)), false);
                        TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        textView.setTextColor(textView.getResources().getColor(R.color.black));
                        ColorStateList.valueOf(XJUtil.m3453y(R.color.wowo_toolbar));
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.wowo_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.wowo_label_text_color));
                        labelsView.m12040h(C4211b.m5259l(l), C7066i.f26614a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ym.f
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView2, Object obj, int i3) {
                                C7067k kVar = C7067k.this;
                                int i4 = C7067k.f26615n0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m512e1(R.id.search_input)).setText((String) obj);
                                kVar.m510g1();
                            }
                        });
                        AiQuSearchAdapter jVar = this.f26617i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(jVar, inflate2, 0, 0, 6, null);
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
        this.f26616h0.clear();
    }

    /* renamed from: e1 */
    public View m512e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26616h0;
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
    public final void m511f1() {
        Objects.requireNonNull(WoWoApi.f21528a);
        WoWoApi iVar = WoWoApi.C5640a.f21530b;
        if (iVar != null) {
            int i = this.f26619k0 + 1;
            this.f26619k0 = i;
            WoWoSheQuSearchRequest woWoSheQuSearchRequest = new WoWoSheQuSearchRequest(String.valueOf(i), this.f26620l0);
            CompositeDisposable aVar = this.f9200e0;
            String str = C1546o0.f7673c;
            C5964j.m2154d(str, "TOKEN");
            aVar.mo1729c(iVar.m3010c(str, woWoSheQuSearchRequest).m3723h(C7062e.f26610a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ym.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C7067k kVar = C7067k.this;
                    List list = (List) obj;
                    int i2 = C7067k.f26615n0;
                    C5964j.m2153e(kVar, "this$0");
                    WoWoVideoAdapter nVar = kVar.f26618j0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        int i3 = kVar.f26619k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            WoWoVideoAdapter nVar2 = kVar.f26618j0;
                            if (nVar2 != null) {
                                LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            WoWoVideoAdapter nVar3 = kVar.f26618j0;
                            if (nVar3 != null) {
                                nVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            WoWoVideoAdapter nVar4 = kVar.f26618j0;
                            if (nVar4 != null) {
                                nVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f26620l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f26620l0, 0, false, 6);
                            outline.m3620j0(kVar.f26620l0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f26621m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f26621m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.ym.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C7067k kVar = C7067k.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C7067k.f26615n0;
                    C5964j.m2153e(kVar, "this$0");
                    WoWoVideoAdapter nVar = kVar.f26618j0;
                    if (nVar != null) {
                        nVar.m8741i().m9963f();
                        WoWoVideoAdapter nVar2 = kVar.f26618j0;
                        if (nVar2 != null) {
                            LoadMoreModule.m9962g(nVar2.m8741i(), false, 1, null);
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
    public final void m510g1() {
        String obj = ((EditText) m512e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f26619k0 = 0;
        this.f26620l0 = obj;
        m511f1();
        ((RecyclerView) m512e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m512e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m509h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m512e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f26616h0.clear();
    }
}
