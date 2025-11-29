package tencent.p201fm;

import android.content.res.ColorStateList;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p105cm.TianMeiFakeHandler;
import tencent.p127dc.RandomKeywords;
import tencent.p136dl.RiYeSearchRecommendAdapter;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p263hm.TianMeiFakeVideoAdapter;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p820zl.TianMeiFakeApi;

/* compiled from: TianMeiFakeSearchFragment.kt */
/* renamed from: tencent.fm.k */
/* loaded from: classes.dex */
public final class C2029k extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f9353n0 = 0;

    /* renamed from: j0 */
    public TianMeiFakeVideoAdapter f9356j0;

    /* renamed from: k0 */
    public int f9357k0;

    /* renamed from: m0 */
    public TextView f9359m0;

    /* renamed from: h0 */
    public Map<Integer, View> f9354h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final RiYeSearchRecommendAdapter f9355i0 = new RiYeSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);

    /* renamed from: l0 */
    public String f9358l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m8557e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.fm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2029k kVar = C2029k.this;
                int i = C2029k.f9353n0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((ConstraintLayout) m8557e1(R.id.search_container)).setBackgroundResource(R.color.you_shou_bg);
        ((RelativeLayout) m8557e1(R.id.xj_search_container)).setBackgroundResource(R.color.you_shou_bg);
        ((EditText) m8557e1(R.id.search_input)).setBackgroundResource(R.drawable.lsg_shape_search_video);
        ((EditText) m8557e1(R.id.search_input)).setCompoundDrawableTintList(ColorStateList.valueOf(m939Q().getColor(R.color.qiyou_indication_selected)));
        ((EditText) m8557e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.fm.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2029k kVar = C2029k.this;
                int i2 = C2029k.f9353n0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m8555g1();
                kVar.m8556f1();
                return true;
            }
        });
        ((EditText) m8557e1(R.id.search_input)).addTextChangedListener(new TianMeiFakeSearchFragment(this));
        int i = 3;
        ((RecyclerView) m8557e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        ((RecyclerView) m8557e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
        ((RecyclerView) m8557e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f9355i0);
        this.f9355i0.f8760i = new AbstractC2229c() { // from class: tencent.fm.b
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C2029k kVar = C2029k.this;
                int i3 = C2029k.f9353n0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    TianMeiFakeVideo tianMeiFakeVideo = obj2 instanceof TianMeiFakeVideo ? (TianMeiFakeVideo) obj2 : null;
                    if (tianMeiFakeVideo != null) {
                        VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(tianMeiFakeVideo.getId()), tianMeiFakeVideo.getTitle(), tianMeiFakeVideo.getImage(), tianMeiFakeVideo.getLink(), EnumC4689a.TianMeiFake.serviceName, ""), Boolean.FALSE, null);
                    }
                }
            }
        };
        TianMeiFakeVideoAdapter fVar = new TianMeiFakeVideoAdapter(this, R.layout.you_shou_video_item);
        this.f9356j0 = fVar;
        fVar.f8760i = new AbstractC2229c() { // from class: tencent.fm.c
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C2029k kVar = C2029k.this;
                int i3 = C2029k.f9353n0;
                C5964j.m2153e(kVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                TianMeiFakeVideo tianMeiFakeVideo = obj instanceof TianMeiFakeVideo ? (TianMeiFakeVideo) obj : null;
                if (tianMeiFakeVideo != null) {
                    VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(String.valueOf(tianMeiFakeVideo.getId()), tianMeiFakeVideo.getTitle(), tianMeiFakeVideo.getImage(), "", EnumC4689a.TianMeiFake.serviceName, ""), Boolean.FALSE, null);
                }
            }
        };
        if (!XJUtil.m3482D(m946M0())) {
            i = 2;
        }
        ((RecyclerView) m8557e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
        ((RecyclerView) m8557e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
        RecyclerView recyclerView = (RecyclerView) m8557e1(R.id.lt_rv_search_result);
        TianMeiFakeVideoAdapter fVar2 = this.f9356j0;
        if (fVar2 != null) {
            recyclerView.setAdapter(fVar2);
            TianMeiFakeVideoAdapter fVar3 = this.f9356j0;
            if (fVar3 != null) {
                View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m8557e1(R.id.lt_rv_search_result)), false);
                Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                this.f9359m0 = (TextView) inflate;
                fVar3.m8737p(inflate);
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
                View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m8557e1(R.id.lt_rv_search_tui_jian)), false);
                View findViewById = inflate2.findViewById(R.id.labelsView);
                C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                LabelsView labelsView = (LabelsView) findViewById;
                labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                textView.setCompoundDrawableTintList(ColorStateList.valueOf(textView.getResources().getColor(R.color.qiyou_indication_selected)));
                labelsView.m12040h(l, C2025f.f9349a);
                labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.fm.g
                    @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                    /* renamed from: a */
                    public final void mo514a(TextView textView2, Object obj, int i3) {
                        C2029k kVar = C2029k.this;
                        int i4 = C2029k.f9353n0;
                        C5964j.m2153e(kVar, "this$0");
                        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                        ((EditText) kVar.m8557e1(R.id.search_input)).setText((String) obj);
                        kVar.m8556f1();
                    }
                });
                RiYeSearchRecommendAdapter pVar = this.f9355i0;
                C5964j.m2154d(inflate2, "view");
                BaseQuickAdapter.m8736q(pVar, inflate2, 0, 0, 6, null);
                return;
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
        this.f9354h0.clear();
    }

    /* renamed from: e1 */
    public View m8557e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9354h0;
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
    public final void m8556f1() {
        String obj = ((EditText) m8557e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f9357k0 = 0;
        this.f9358l0 = obj;
        Objects.requireNonNull(TianMeiFakeApi.f27558a);
        TianMeiFakeApi iVar = TianMeiFakeApi.C7263a.f27560b;
        if (iVar != null) {
            this.f9357k0++;
            this.f9200e0.mo1729c(iVar.m78c(TianMeiFakeHandler.f6988a.m9342a(C4211b.m5263h(new Tuples("title", this.f9358l0)))).m3712c(C2024e.f9348a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.fm.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj2) {
                    C2029k kVar = C2029k.this;
                    List list = (List) obj2;
                    int i = C2029k.f9353n0;
                    C5964j.m2153e(kVar, "this$0");
                    TianMeiFakeVideoAdapter fVar = kVar.f9356j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        int i2 = kVar.f9357k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            TianMeiFakeVideoAdapter fVar2 = kVar.f9356j0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            TianMeiFakeVideoAdapter fVar3 = kVar.f9356j0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            TianMeiFakeVideoAdapter fVar4 = kVar.f9356j0;
                            if (fVar4 != null) {
                                fVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f9358l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f9358l0, 0, false, 6);
                            outline.m3620j0(kVar.f9358l0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f9359m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f9359m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.fm.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj2) {
                    C2029k kVar = C2029k.this;
                    Throwable th = (Throwable) obj2;
                    int i = C2029k.f9353n0;
                    C5964j.m2153e(kVar, "this$0");
                    TianMeiFakeVideoAdapter fVar = kVar.f9356j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        TianMeiFakeVideoAdapter fVar2 = kVar.f9356j0;
                        if (fVar2 != null) {
                            LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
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
        ((RecyclerView) m8557e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m8557e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: g1 */
    public final void m8555g1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m8557e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9354h0.clear();
    }
}
