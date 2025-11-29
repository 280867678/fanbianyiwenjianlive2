package tencent.p390lp;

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
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p266hp.YouShouApi;
import tencent.p362ks.Schedulers;
import tencent.p421mp.YouShouGenerateRequestTokenUtil;
import tencent.p452np.YouShouVideoAdapter;
import tencent.p486os.C4211b;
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

/* compiled from: YouShouSearchFragment.kt */
/* renamed from: tencent.lp.o */
/* loaded from: classes.dex */
public final class C3195o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f13549n0 = 0;

    /* renamed from: j0 */
    public YouShouVideoAdapter f13552j0;

    /* renamed from: k0 */
    public int f13553k0;

    /* renamed from: m0 */
    public TextView f13555m0;

    /* renamed from: h0 */
    public Map<Integer, View> f13550h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final YouShouSearchRecommendAdapter f13551i0 = new YouShouSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.you_shou_video_item);

    /* renamed from: l0 */
    public String f13554l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m7123e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lp.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3195o oVar = C3195o.this;
                int i = C3195o.f13549n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((ConstraintLayout) m7123e1(R.id.search_container)).setBackgroundResource(R.color.you_shou_bg);
        ((RelativeLayout) m7123e1(R.id.xj_search_container)).setBackgroundResource(R.color.you_shou_bg);
        ((EditText) m7123e1(R.id.search_input)).setBackgroundResource(R.drawable.lsg_shape_search_video);
        ((EditText) m7123e1(R.id.search_input)).setCompoundDrawableTintList(ColorStateList.valueOf(m939Q().getColor(R.color.qiyou_indication_selected)));
        ((EditText) m7123e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.lp.i
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C3195o oVar = C3195o.this;
                int i2 = C3195o.f13549n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m7120h1();
                oVar.m7121g1();
                return true;
            }
        });
        ((EditText) m7123e1(R.id.search_input)).addTextChangedListener(new YouShouSearchFragment(this));
        int i = 3;
        ((RecyclerView) m7123e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        ((RecyclerView) m7123e1(R.id.lt_rv_search_tui_jian)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
        ((RecyclerView) m7123e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f13551i0);
        this.f13551i0.f8760i = new AbstractC2229c() { // from class: tencent.lp.f
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C3195o oVar = C3195o.this;
                int i3 = C3195o.f13549n0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    YouShouVideo youShouVideo = obj2 instanceof YouShouVideo ? (YouShouVideo) obj2 : null;
                    if (youShouVideo != null) {
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(youShouVideo.getVid(), youShouVideo.getName(), youShouVideo.getPic(), "", EnumC4689a.YouShou.serviceName, youShouVideo.getVid()), Boolean.FALSE, null);
                    }
                }
            }
        };
        YouShouVideoAdapter iVar = new YouShouVideoAdapter(this, R.layout.you_shou_video_item);
        this.f13552j0 = iVar;
        iVar.m8741i().m9960i(true);
        YouShouVideoAdapter iVar2 = this.f13552j0;
        if (iVar2 != null) {
            LoadMoreModule i2 = iVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.lp.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3195o oVar = C3195o.this;
                    int i3 = C3195o.f13549n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m7122f1();
                }
            };
            i2.m9960i(true);
            YouShouVideoAdapter iVar3 = this.f13552j0;
            if (iVar3 != null) {
                iVar3.f8760i = new AbstractC2229c() { // from class: tencent.lp.m
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C3195o oVar = C3195o.this;
                        int i4 = C3195o.f13549n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        YouShouVideo youShouVideo = obj instanceof YouShouVideo ? (YouShouVideo) obj : null;
                        if (youShouVideo != null) {
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(youShouVideo.getVid(), youShouVideo.getName(), youShouVideo.getPic(), "", EnumC4689a.YouShou.serviceName, youShouVideo.getVid()), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m7123e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m7123e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(4.0f), false, 0, (int) OkHttpUtils.m3777r(8.0f), 6));
                RecyclerView recyclerView = (RecyclerView) m7123e1(R.id.lt_rv_search_result);
                YouShouVideoAdapter iVar4 = this.f13552j0;
                if (iVar4 != null) {
                    recyclerView.setAdapter(iVar4);
                    YouShouVideoAdapter iVar5 = this.f13552j0;
                    if (iVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7123e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f13555m0 = (TextView) inflate;
                        iVar5.m8737p(inflate);
                        String[] strArr = RandomKeywords.f7567b;
                        C5964j.m2154d(strArr, "keywords");
                        ArrayList arrayList = new ArrayList(strArr.length);
                        int length = strArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            String str = strArr[i3];
                            i3++;
                            arrayList.add(RandomKeywords.m9086a(str));
                        }
                        List l = C4211b.m5259l(arrayList);
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m7123e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        textView.setCompoundDrawableTintList(ColorStateList.valueOf(textView.getResources().getColor(R.color.qiyou_indication_selected)));
                        labelsView.m12040h(l, C3192k.f13546a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.lp.d
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView2, Object obj, int i4) {
                                C3195o oVar = C3195o.this;
                                int i5 = C3195o.f13549n0;
                                C5964j.m2153e(oVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) oVar.m7123e1(R.id.search_input)).setText((String) obj);
                                oVar.m7121g1();
                            }
                        });
                        YouShouSearchRecommendAdapter pVar = this.f13551i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(pVar, inflate2, 0, 0, 6, null);
                        Objects.requireNonNull(YouShouApi.f10406a);
                        YouShouApi eVar = YouShouApi.C2342a.f10408b;
                        if (eVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(eVar);
                            String a = YouShouGenerateRequestTokenUtil.m6996a();
                            C5964j.m2154d(a, "generateRequestToken()");
                            aVar.mo1729c(eVar.m8239a(a, "").m3712c(C3188g.f13542a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lp.a
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    C3195o oVar = C3195o.this;
                                    List list = (List) obj;
                                    int i4 = C3195o.f13549n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    if (!list.isEmpty()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList2, list);
                                        while (c0.hasNext()) {
                                            arrayList2.add(new CommonIndexSectionModel(false, (YouShouVideo) c0.next()));
                                        }
                                        oVar.f13551i0.m8735r(arrayList2);
                                    }
                                }
                            }, C3189h.f13543a));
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
        this.f13550h0.clear();
    }

    /* renamed from: e1 */
    public View m7123e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13550h0;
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
    public final void m7122f1() {
        Objects.requireNonNull(YouShouApi.f10406a);
        YouShouApi eVar = YouShouApi.C2342a.f10408b;
        if (eVar != null) {
            int i = this.f13553k0 + 1;
            this.f13553k0 = i;
            this.f9200e0.mo1729c(XJUtil.m3479G(eVar, null, i, 0, this.f13554l0, 5, null).m3712c(C3191j.f13545a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lp.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3195o oVar = C3195o.this;
                    List list = (List) obj;
                    int i2 = C3195o.f13549n0;
                    C5964j.m2153e(oVar, "this$0");
                    YouShouVideoAdapter iVar = oVar.f13552j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        int i3 = oVar.f13553k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            YouShouVideoAdapter iVar2 = oVar.f13552j0;
                            if (iVar2 != null) {
                                LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            YouShouVideoAdapter iVar3 = oVar.f13552j0;
                            if (iVar3 != null) {
                                iVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            YouShouVideoAdapter iVar4 = oVar.f13552j0;
                            if (iVar4 != null) {
                                iVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f13554l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f13554l0, 0, false, 6);
                            outline.m3620j0(oVar.f13554l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f13555m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f13555m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.lp.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3195o oVar = C3195o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3195o.f13549n0;
                    C5964j.m2153e(oVar, "this$0");
                    YouShouVideoAdapter iVar = oVar.f13552j0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        YouShouVideoAdapter iVar2 = oVar.f13552j0;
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
    public final void m7121g1() {
        String obj = ((EditText) m7123e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f13553k0 = 0;
        this.f13554l0 = obj;
        m7122f1();
        ((RecyclerView) m7123e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7123e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m7120h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7123e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13550h0.clear();
    }
}
