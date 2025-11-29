package tencent.p327jo;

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
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1558u0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p203fo.XiaoZhuApi;
import tencent.p234go.XiaoZhuGroupListAdapter;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: XiaoZhuSearchFragment.kt */
/* renamed from: tencent.jo.l */
/* loaded from: classes.dex */
public final class C2772l extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f12003n0 = 0;

    /* renamed from: j0 */
    public XiaoZhuGroupListAdapter f12006j0;

    /* renamed from: k0 */
    public int f12007k0;

    /* renamed from: m0 */
    public TextView f12009m0;

    /* renamed from: h0 */
    public Map<Integer, View> f12004h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XiaoZhuSearchAdapter f12005i0 = new XiaoZhuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f12008l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ai_qu_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m7696e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m7696e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.white));
        ((TextView) m7696e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jo.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2772l lVar = C2772l.this;
                int i = C2772l.f12003n0;
                C5964j.m2153e(lVar, "this$0");
                lVar.m950K0().finish();
            }
        });
        ((EditText) m7696e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.jo.f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2772l lVar = C2772l.this;
                int i2 = C2772l.f12003n0;
                C5964j.m2153e(lVar, "this$0");
                if (i != 3) {
                    return false;
                }
                lVar.m7693h1();
                lVar.m7694g1();
                return true;
            }
        });
        ((EditText) m7696e1(R.id.search_input)).addTextChangedListener(new XiaoZhuSearchFragment(this));
        ((RecyclerView) m7696e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m7696e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m7696e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f12005i0);
        XiaoZhuGroupListAdapter jVar = new XiaoZhuGroupListAdapter(this, R.layout.xz_video_item);
        this.f12006j0 = jVar;
        jVar.m8741i().m9960i(true);
        XiaoZhuGroupListAdapter jVar2 = this.f12006j0;
        if (jVar2 != null) {
            LoadMoreModule i = jVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.jo.c
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2772l lVar = C2772l.this;
                    int i2 = C2772l.f12003n0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m7695f1();
                }
            };
            i.m9960i(true);
            XiaoZhuGroupListAdapter jVar3 = this.f12006j0;
            if (jVar3 != null) {
                jVar3.f8760i = new AbstractC2229c() { // from class: tencent.jo.b
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C2772l lVar = C2772l.this;
                        int i3 = C2772l.f12003n0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XiaoZhuVideo xiaoZhuVideo = obj instanceof XiaoZhuVideo ? (XiaoZhuVideo) obj : null;
                        if (xiaoZhuVideo != null) {
                            EnumC4689a aVar = EnumC4689a.XIAO_ZHU_SHI_PIN;
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(String.valueOf(xiaoZhuVideo.getId()), xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath()), aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, xiaoZhuVideo.getTitle(), xiaoZhuVideo.getImgUrl_4_3(), String.valueOf(xiaoZhuVideo.getId()), C5964j.m2149i(C1558u0.f7741c, xiaoZhuVideo.getUploadedPath()), ""));
                        }
                    }
                };
                ((RecyclerView) m7696e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m7696e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7696e1(R.id.lt_rv_search_result);
                XiaoZhuGroupListAdapter jVar4 = this.f12006j0;
                if (jVar4 != null) {
                    recyclerView.setAdapter(jVar4);
                    XiaoZhuGroupListAdapter jVar5 = this.f12006j0;
                    if (jVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7696e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f12009m0 = (TextView) inflate;
                        jVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m7696e1(R.id.lt_rv_search_tui_jian)), false);
                        ((TextView) inflate2.findViewById(R.id.hot_word_tips)).setTextColor(m939Q().getColor(R.color.white));
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        labelsView.m12040h(C4211b.m5259l(l), C2769g.f12000a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.jo.h
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C2772l lVar = C2772l.this;
                                int i4 = C2772l.f12003n0;
                                C5964j.m2153e(lVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) lVar.m7696e1(R.id.search_input)).setText((String) obj);
                                lVar.m7694g1();
                            }
                        });
                        XiaoZhuSearchAdapter jVar6 = this.f12005i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(jVar6, inflate2, 0, 0, 6, null);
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
        this.f12004h0.clear();
    }

    /* renamed from: e1 */
    public View m7696e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12004h0;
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
    public final void m7695f1() {
        Objects.requireNonNull(XiaoZhuApi.f9366a);
        XiaoZhuApi eVar = XiaoZhuApi.C2034a.f9368b;
        if (eVar != null) {
            int i = this.f12007k0 + 1;
            this.f12007k0 = i;
            this.f9200e0.mo1729c(eVar.m8541f((i - 1) * 10, (i * 10) - 1, "valid", this.f12008l0).m3723h(C2767e.f11998a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.jo.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2772l lVar = C2772l.this;
                    List list = (List) obj;
                    int i2 = C2772l.f12003n0;
                    C5964j.m2153e(lVar, "this$0");
                    XiaoZhuGroupListAdapter jVar = lVar.f12006j0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        int i3 = lVar.f12007k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XiaoZhuGroupListAdapter jVar2 = lVar.f12006j0;
                            if (jVar2 != null) {
                                LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (i3 != 1) {
                            XiaoZhuGroupListAdapter jVar3 = lVar.f12006j0;
                            if (jVar3 != null) {
                                jVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            XiaoZhuGroupListAdapter jVar4 = lVar.f12006j0;
                            if (jVar4 != null) {
                                jVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), lVar.f12008l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, lVar.f12008l0, 0, false, 6);
                            outline.m3620j0(lVar.f12008l0, h, spannableStringBuilder, new ForegroundColorSpan(lVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = lVar.f12009m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (lVar.f12009m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.jo.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2772l lVar = C2772l.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C2772l.f12003n0;
                    C5964j.m2153e(lVar, "this$0");
                    XiaoZhuGroupListAdapter jVar = lVar.f12006j0;
                    if (jVar != null) {
                        jVar.m8741i().m9963f();
                        XiaoZhuGroupListAdapter jVar2 = lVar.f12006j0;
                        if (jVar2 != null) {
                            LoadMoreModule.m9962g(jVar2.m8741i(), false, 1, null);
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
    public final void m7694g1() {
        String obj = ((EditText) m7696e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f12007k0 = 0;
        this.f12008l0 = obj;
        m7695f1();
        ((RecyclerView) m7696e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7696e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m7693h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7696e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f12004h0.clear();
    }
}
