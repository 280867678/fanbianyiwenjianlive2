package tencent.p230gk;

import android.os.Bundle;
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
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p071bk.QiuKuiApi;
import tencent.p127dc.RandomKeywords;
import tencent.p135dk.QiuKuiVideoAdapter;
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
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;

/* compiled from: QiuKuiSearchFragment.kt */
/* renamed from: tencent.gk.m */
/* loaded from: classes.dex */
public final class C2178m extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f9918o0 = 0;

    /* renamed from: j0 */
    public QiuKuiVideoAdapter f9921j0;

    /* renamed from: k0 */
    public int f9922k0;

    /* renamed from: m0 */
    public TextView f9924m0;

    /* renamed from: n0 */
    public EnumC4689a f9925n0;

    /* renamed from: h0 */
    public Map<Integer, View> f9919h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuSearchAdapter f9920i0 = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f9923l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.qk_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m8404e1(R.id.search_container).setBackgroundResource(R.color.qk_bg);
        ((TextView) m8404e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m8404e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.aq_navigator_text_color));
        ((TextView) m8404e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.gk.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2178m mVar = C2178m.this;
                int i = C2178m.f9918o0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ((EditText) m8404e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.gk.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2178m mVar = C2178m.this;
                int i2 = C2178m.f9918o0;
                C5964j.m2153e(mVar, "this$0");
                if (i != 3) {
                    return false;
                }
                mVar.m8401h1();
                mVar.m8402g1();
                return true;
            }
        });
        ((EditText) m8404e1(R.id.search_input)).addTextChangedListener(new QiuKuiSearchFragment(this));
        ((RecyclerView) m8404e1(R.id.lt_rv_search_tui_jian)).setBackgroundResource(R.color.qk_bg);
        ((RecyclerView) m8404e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m8404e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m8404e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f9920i0);
        QiuKuiVideoAdapter hVar = new QiuKuiVideoAdapter(this, R.layout.ai_qu_video_item);
        this.f9921j0 = hVar;
        hVar.m8741i().m9960i(true);
        QiuKuiVideoAdapter hVar2 = this.f9921j0;
        if (hVar2 != null) {
            LoadMoreModule i = hVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.gk.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2178m mVar = C2178m.this;
                    int i2 = C2178m.f9918o0;
                    C5964j.m2153e(mVar, "this$0");
                    mVar.m8403f1();
                }
            };
            i.m9960i(true);
            QiuKuiVideoAdapter hVar3 = this.f9921j0;
            if (hVar3 != null) {
                hVar3.f8760i = new AbstractC2229c() { // from class: tencent.gk.h
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C2178m mVar = C2178m.this;
                        int i3 = C2178m.f9918o0;
                        C5964j.m2153e(mVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        QiuKuiVideo qiuKuiVideo = obj instanceof QiuKuiVideo ? (QiuKuiVideo) obj : null;
                        if (qiuKuiVideo != null) {
                            String b = RandomKeywords.m9085b();
                            String valueOf = String.valueOf(qiuKuiVideo.getId());
                            String title = qiuKuiVideo.getTitle();
                            String img = qiuKuiVideo.getImg();
                            EnumC4689a aVar = mVar.f9925n0;
                            if (aVar != null) {
                                VideoDetailsActivityV2.m11432D(mVar.m946M0(), new Video(valueOf, title, img, "", aVar.serviceName, b), Boolean.FALSE, null);
                            } else {
                                C5964j.m2147k("currentPlatform");
                                throw null;
                            }
                        }
                    }
                };
                ((RecyclerView) m8404e1(R.id.lt_rv_search_result)).setBackgroundResource(R.color.qk_bg);
                ((RecyclerView) m8404e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m8404e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m8404e1(R.id.lt_rv_search_result);
                QiuKuiVideoAdapter hVar4 = this.f9921j0;
                if (hVar4 != null) {
                    recyclerView.setAdapter(hVar4);
                    QiuKuiVideoAdapter hVar5 = this.f9921j0;
                    if (hVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m8404e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f9924m0 = (TextView) inflate;
                        hVar5.m8737p(inflate);
                        Objects.requireNonNull(QiuKuiApi.f6088a);
                        QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
                        if (iVar != null) {
                            this.f9200e0.mo1729c(iVar.m9662c().m3723h(C2167a.f9907a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.gk.j
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final C2178m mVar = C2178m.this;
                                    List list = (List) obj;
                                    int i2 = C2178m.f9918o0;
                                    C5964j.m2153e(mVar, "this$0");
                                    C5964j.m2154d(list, "it");
                                    View inflate2 = mVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) mVar.m8404e1(R.id.lt_rv_search_tui_jian)), false);
                                    ((TextView) inflate2.findViewById(R.id.hot_word_tips)).setTextColor(mVar.m939Q().getColor(R.color.aq_navigator_text_color));
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(C4211b.m5259l(list), C2175i.f9915a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.gk.c
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i3) {
                                            C2178m mVar2 = C2178m.this;
                                            int i4 = C2178m.f9918o0;
                                            C5964j.m2153e(mVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                            ((EditText) mVar2.m8404e1(R.id.search_input)).setText((String) obj2);
                                            mVar2.m8402g1();
                                        }
                                    });
                                    AiQuSearchAdapter jVar = mVar.f9920i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(jVar, inflate2, 0, 0, 6, null);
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
        this.f9919h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            EnumC4689a b = EnumC4689a.m4489b(bundle.getInt("key_activity_param_platform", EnumC4689a.CM.type));
            C5964j.m2154d(b, "of(getInt(AppConst.KEY_A…TFORM, Platform.CM.type))");
            this.f9925n0 = b;
        }
    }

    /* renamed from: e1 */
    public View m8404e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f9919h0;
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
    public final void m8403f1() {
        Objects.requireNonNull(QiuKuiApi.f6088a);
        QiuKuiApi iVar = QiuKuiApi.C1104a.f6090b;
        if (iVar != null) {
            int i = this.f9922k0 + 1;
            this.f9922k0 = i;
            this.f9200e0.mo1729c(iVar.m9660e(i, this.f9923l0).m3723h(C2173g.f9913a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.gk.e
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2178m mVar = C2178m.this;
                    List list = (List) obj;
                    int i2 = C2178m.f9918o0;
                    C5964j.m2153e(mVar, "this$0");
                    QiuKuiVideoAdapter hVar = mVar.f9921j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        int i3 = mVar.f9922k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            QiuKuiVideoAdapter hVar2 = mVar.f9921j0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            QiuKuiVideoAdapter hVar3 = mVar.f9921j0;
                            if (hVar3 != null) {
                                hVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            QiuKuiVideoAdapter hVar4 = mVar.f9921j0;
                            if (hVar4 != null) {
                                hVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), mVar.f9923l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, mVar.f9923l0, 0, false, 6);
                            outline.m3620j0(mVar.f9923l0, h, spannableStringBuilder, new ForegroundColorSpan(mVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = mVar.f9924m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (mVar.f9924m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.gk.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2178m mVar = C2178m.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C2178m.f9918o0;
                    C5964j.m2153e(mVar, "this$0");
                    QiuKuiVideoAdapter hVar = mVar.f9921j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        QiuKuiVideoAdapter hVar2 = mVar.f9921j0;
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
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    /* renamed from: g1 */
    public final void m8402g1() {
        String obj = ((EditText) m8404e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f9922k0 = 0;
        this.f9923l0 = obj;
        m8403f1();
        ((RecyclerView) m8404e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m8404e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m8401h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m8404e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f9919h0.clear();
    }
}
