package tencent.p660ug;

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
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1545o;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.VerticalLinearLayoutSpaceItemDecoration;
import tencent.p162ef.FGSearchAdapter;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p536qg.KuaiGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p753xg.KuaiGouVideosAdapter;

/* compiled from: KuaiGouSearchFragment.kt */
/* renamed from: tencent.ug.k */
/* loaded from: classes.dex */
public final class C5601k extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f21391n0 = 0;

    /* renamed from: j0 */
    public KuaiGouVideosAdapter f21394j0;

    /* renamed from: k0 */
    public int f21395k0;

    /* renamed from: m0 */
    public TextView f21397m0;

    /* renamed from: h0 */
    public Map<Integer, View> f21392h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final FGSearchAdapter f21393i0 = new FGSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f21396l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fg_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m3045e1(R.id.cancel_btn)).setTextColor(XJUtil.m3453y(R.color.white));
        ((TextView) m3045e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m3045e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ug.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5601k kVar = C5601k.this;
                int i = C5601k.f21391n0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m3045e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.ug.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C5601k kVar = C5601k.this;
                int i2 = C5601k.f21391n0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m3042h1();
                kVar.m3043g1();
                return true;
            }
        });
        ((EditText) m3045e1(R.id.search_input)).addTextChangedListener(new KuaiGouSearchFragment(this));
        ((RecyclerView) m3045e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new LinearLayoutManager(m946M0()));
        ((RecyclerView) m3045e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
        ((RecyclerView) m3045e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f21393i0);
        KuaiGouVideosAdapter gVar = new KuaiGouVideosAdapter(this, R.layout.fg_home_video_item);
        this.f21394j0 = gVar;
        gVar.m8741i().m9960i(true);
        KuaiGouVideosAdapter gVar2 = this.f21394j0;
        if (gVar2 != null) {
            LoadMoreModule i = gVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ug.g
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C5601k kVar = C5601k.this;
                    int i2 = C5601k.f21391n0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m3044f1();
                }
            };
            i.m9960i(true);
            KuaiGouVideosAdapter gVar3 = this.f21394j0;
            if (gVar3 != null) {
                gVar3.f8760i = new AbstractC2229c() { // from class: tencent.ug.h
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C5601k kVar = C5601k.this;
                        int i3 = C5601k.f21391n0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        KuaiGouVideo kuaiGouVideo = obj instanceof KuaiGouVideo ? (KuaiGouVideo) obj : null;
                        if (kuaiGouVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(kuaiGouVideo.getRtmp().hashCode()), kuaiGouVideo.getName(), kuaiGouVideo.getPicUrl(), kuaiGouVideo.getRtmp(), EnumC4689a.KuaiGou.serviceName, RandomKeywords.m9084c()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m3045e1(R.id.lt_rv_search_result)).setLayoutManager(new LinearLayoutManager(m946M0()));
                ((RecyclerView) m3045e1(R.id.lt_rv_search_result)).addItemDecoration(new VerticalLinearLayoutSpaceItemDecoration((int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8), (int) OkHttpUtils.m3769z(8)));
                RecyclerView recyclerView = (RecyclerView) m3045e1(R.id.lt_rv_search_result);
                KuaiGouVideosAdapter gVar4 = this.f21394j0;
                if (gVar4 != null) {
                    recyclerView.setAdapter(gVar4);
                    KuaiGouVideosAdapter gVar5 = this.f21394j0;
                    if (gVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m3045e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f21397m0 = (TextView) inflate;
                        gVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m3045e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.fg_style_content_bg);
                        labelsView.setBackgroundResource(R.color.fg_action_bar_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        labelsView.m12040h(l, C5593b.f21383a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ug.d
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C5601k kVar = C5601k.this;
                                int i4 = C5601k.f21391n0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m3045e1(R.id.search_input)).setText((String) obj);
                                kVar.m3043g1();
                            }
                        });
                        FGSearchAdapter lVar = this.f21393i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(lVar, inflate2, 0, 0, 6, null);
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
        this.f21392h0.clear();
    }

    /* renamed from: e1 */
    public View m3045e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f21392h0;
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
    public final void m3044f1() {
        Objects.requireNonNull(KuaiGouApi.f18161a);
        KuaiGouApi dVar = KuaiGouApi.C4622a.f18163b;
        if (dVar != null) {
            this.f21395k0++;
            String str = C1545o.f7665d;
            C5964j.m2154d(str, "SEARCH_API");
            String format = String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(this.f21395k0), this.f21396l0}, 2));
            C5964j.m2154d(format, "format(format, *args)");
            this.f9200e0.mo1729c(dVar.m4538a(format).m3712c(C5597f.f21387a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ug.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5601k kVar = C5601k.this;
                    List list = (List) obj;
                    int i = C5601k.f21391n0;
                    C5964j.m2153e(kVar, "this$0");
                    KuaiGouVideosAdapter gVar = kVar.f21394j0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        int i2 = kVar.f21395k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            KuaiGouVideosAdapter gVar2 = kVar.f21394j0;
                            if (gVar2 != null) {
                                LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            KuaiGouVideosAdapter gVar3 = kVar.f21394j0;
                            if (gVar3 != null) {
                                gVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            KuaiGouVideosAdapter gVar4 = kVar.f21394j0;
                            if (gVar4 != null) {
                                gVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f21396l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f21396l0, 0, false, 6);
                            outline.m3620j0(kVar.f21396l0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f21397m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f21397m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.ug.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5601k kVar = C5601k.this;
                    Throwable th = (Throwable) obj;
                    int i = C5601k.f21391n0;
                    C5964j.m2153e(kVar, "this$0");
                    KuaiGouVideosAdapter gVar = kVar.f21394j0;
                    if (gVar != null) {
                        gVar.m8741i().m9963f();
                        KuaiGouVideosAdapter gVar2 = kVar.f21394j0;
                        if (gVar2 != null) {
                            LoadMoreModule.m9962g(gVar2.m8741i(), false, 1, null);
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
    public final void m3043g1() {
        String obj = ((EditText) m3045e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f21395k0 = 0;
        this.f21396l0 = obj;
        m3044f1();
        ((RecyclerView) m3045e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m3045e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m3042h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m3045e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f21392h0.clear();
    }
}
