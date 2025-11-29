package tencent.p385lk;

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
import com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p261hk.QiYouApi;
import tencent.p362ks.Schedulers;
import tencent.p416mk.QiYouHandler;
import tencent.p447nk.QiYouVideosAdapter;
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

/* compiled from: QiYouSearchFragment.kt */
/* renamed from: tencent.lk.o */
/* loaded from: classes.dex */
public final class C3151o extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f13475n0 = 0;

    /* renamed from: j0 */
    public QiYouVideosAdapter f13478j0;

    /* renamed from: k0 */
    public int f13479k0;

    /* renamed from: m0 */
    public TextView f13481m0;

    /* renamed from: h0 */
    public Map<Integer, View> f13476h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final QiYouSearchRecommendAdapter f13477i0 = new QiYouSearchRecommendAdapter(this, R.layout.hg_index_item_header, R.layout.qi_you_index_video_item);

    /* renamed from: l0 */
    public String f13480l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.xj_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Button) m7141e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lk.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3151o oVar = C3151o.this;
                int i = C3151o.f13475n0;
                C5964j.m2153e(oVar, "this$0");
                oVar.m950K0().finish();
            }
        });
        ((ConstraintLayout) m7141e1(R.id.search_container)).setBackgroundResource(R.color.qiyou_bg);
        ((RelativeLayout) m7141e1(R.id.xj_search_container)).setBackgroundResource(R.color.qiyou_bg);
        ((EditText) m7141e1(R.id.search_input)).setBackgroundResource(R.drawable.lsg_shape_search_video);
        ((EditText) m7141e1(R.id.search_input)).setCompoundDrawableTintList(ColorStateList.valueOf(m939Q().getColor(R.color.qiyou_indication_selected)));
        ((EditText) m7141e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.lk.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C3151o oVar = C3151o.this;
                int i2 = C3151o.f13475n0;
                C5964j.m2153e(oVar, "this$0");
                if (i != 3) {
                    return false;
                }
                oVar.m7138h1();
                oVar.m7139g1();
                return true;
            }
        });
        ((EditText) m7141e1(R.id.search_input)).addTextChangedListener(new QiYouSearchFragment(this));
        int i = 3;
        ((RecyclerView) m7141e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m7141e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m7141e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f13477i0);
        this.f13477i0.f8760i = new AbstractC2229c() { // from class: tencent.lk.i
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                C3151o oVar = C3151o.this;
                int i3 = C3151o.f13475n0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i2);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    QiYouVideo qiYouVideo = obj2 instanceof QiYouVideo ? (QiYouVideo) obj2 : null;
                    if (qiYouVideo != null) {
                        VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), "", EnumC4689a.QiYou.serviceName, String.valueOf(qiYouVideo.getId())), Boolean.FALSE, null);
                    }
                }
            }
        };
        QiYouVideosAdapter hVar = new QiYouVideosAdapter(this, R.layout.qi_you_index_video_item);
        this.f13478j0 = hVar;
        hVar.m8741i().m9960i(true);
        QiYouVideosAdapter hVar2 = this.f13478j0;
        if (hVar2 != null) {
            LoadMoreModule i2 = hVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.lk.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3151o oVar = C3151o.this;
                    int i3 = C3151o.f13475n0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.m7140f1();
                }
            };
            i2.m9960i(true);
            QiYouVideosAdapter hVar3 = this.f13478j0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.lk.l
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C3151o oVar = C3151o.this;
                        int i4 = C3151o.f13475n0;
                        C5964j.m2153e(oVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        QiYouVideo qiYouVideo = obj instanceof QiYouVideo ? (QiYouVideo) obj : null;
                        if (qiYouVideo != null) {
                            VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), "", EnumC4689a.QiYou.serviceName, String.valueOf(qiYouVideo.getId())), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m7141e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                ((RecyclerView) m7141e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7141e1(R.id.lt_rv_search_result);
                QiYouVideosAdapter hVar4 = this.f13478j0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    QiYouVideosAdapter hVar5 = this.f13478j0;
                    if (hVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7141e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f13481m0 = (TextView) inflate;
                        hVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m7141e1(R.id.lt_rv_search_tui_jian)), false);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        TextView textView = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        textView.setCompoundDrawableTintList(ColorStateList.valueOf(textView.getResources().getColor(R.color.qiyou_indication_selected)));
                        labelsView.m12040h(l, C3142e.f13466a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.lk.a
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView2, Object obj, int i4) {
                                C3151o oVar = C3151o.this;
                                int i5 = C3151o.f13475n0;
                                C5964j.m2153e(oVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) oVar.m7141e1(R.id.search_input)).setText((String) obj);
                                oVar.m7139g1();
                            }
                        });
                        QiYouSearchRecommendAdapter pVar = this.f13477i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(pVar, inflate2, 0, 0, 6, null);
                        Objects.requireNonNull(QiYouApi.f10354a);
                        if (QiYouApi.C2318a.f10356b != null) {
                            QiYouHandler aVar = QiYouHandler.f13900a;
                            JSONObject c = QiYouHandler.m7006c(aVar, "search", "hotList", null, 4);
                            c.put("page", "1");
                            String jSONObject = c.toString();
                            C5964j.m2154d(jSONObject, "jsonObject.toString()");
                            QiYouRequest qiYouRequest = new QiYouRequest(aVar.m7005d(jSONObject));
                            CompositeDisposable aVar2 = this.f9200e0;
                            QiYouApi aVar3 = QiYouApi.C2318a.f10356b;
                            C5964j.m2155c(aVar3);
                            aVar2.mo1729c(aVar3.m8246a(qiYouRequest.getTimestamp(), qiYouRequest.getData(), qiYouRequest.getSign()).m3712c(C3148k.f13472a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lk.f
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    C3151o oVar = C3151o.this;
                                    List list = (List) obj;
                                    int i4 = C3151o.f13475n0;
                                    C5964j.m2153e(oVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    if (!list.isEmpty()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList2, list);
                                        while (c0.hasNext()) {
                                            arrayList2.add(new CommonIndexSectionModel(false, (QiYouVideo) c0.next()));
                                        }
                                        oVar.f13477i0.m8735r(arrayList2);
                                    }
                                }
                            }, C3150m.f13474a));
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
        this.f13476h0.clear();
    }

    /* renamed from: e1 */
    public View m7141e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13476h0;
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
    public final void m7140f1() {
        Objects.requireNonNull(QiYouApi.f10354a);
        QiYouApi aVar = QiYouApi.C2318a.f10356b;
        if (aVar != null) {
            int i = this.f13479k0 + 1;
            this.f13479k0 = i;
            QiYouHandler aVar2 = QiYouHandler.f13900a;
            String str = this.f13480l0;
            C5964j.m2153e(str, "keywords");
            JSONObject c = QiYouHandler.m7006c(aVar2, "search", "index", null, 4);
            c.put("page", String.valueOf(i));
            c.put("keywords", str);
            String jSONObject = c.toString();
            C5964j.m2154d(jSONObject, "jsonObject.toString()");
            QiYouRequest qiYouRequest = new QiYouRequest(aVar2.m7005d(jSONObject));
            this.f9200e0.mo1729c(aVar.m8246a(qiYouRequest.getTimestamp(), qiYouRequest.getData(), qiYouRequest.getSign()).m3712c(C3144g.f13468a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lk.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3151o oVar = C3151o.this;
                    List list = (List) obj;
                    int i2 = C3151o.f13475n0;
                    C5964j.m2153e(oVar, "this$0");
                    QiYouVideosAdapter hVar = oVar.f13478j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        int i3 = oVar.f13479k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            QiYouVideosAdapter hVar2 = oVar.f13478j0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            QiYouVideosAdapter hVar3 = oVar.f13478j0;
                            if (hVar3 != null) {
                                hVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            QiYouVideosAdapter hVar4 = oVar.f13478j0;
                            if (hVar4 != null) {
                                hVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f13480l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f13480l0, 0, false, 6);
                            outline.m3620j0(oVar.f13480l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f13481m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f13481m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.lk.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3151o oVar = C3151o.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3151o.f13475n0;
                    C5964j.m2153e(oVar, "this$0");
                    QiYouVideosAdapter hVar = oVar.f13478j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        QiYouVideosAdapter hVar2 = oVar.f13478j0;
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
    public final void m7139g1() {
        String obj = ((EditText) m7141e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f13479k0 = 0;
        this.f13480l0 = obj;
        m7140f1();
        ((RecyclerView) m7141e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7141e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m7138h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7141e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13476h0.clear();
    }
}
