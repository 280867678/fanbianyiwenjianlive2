package tencent.p761xo;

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
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p127dc.C1566y0;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p699vo.YaBoVideosAdapter;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p730wo.YaBoApi;
import tencent.p730wo.YaBoYuLeConfig;
import tencent.p764xr.C6840a;

/* renamed from: tencent.xo.n */
/* loaded from: classes.dex */
public final class YaBoSearchFragment extends BaseNiDongDeFragment {

    /* renamed from: p0 */
    public static final /* synthetic */ int f25563p0 = 0;

    /* renamed from: j0 */
    public YaBoVideosAdapter f25566j0;

    /* renamed from: k0 */
    public int f25567k0;

    /* renamed from: m0 */
    public TextView f25569m0;

    /* renamed from: h0 */
    public Map<Integer, View> f25564h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final YaBoSearchAdapter f25565i0 = new YaBoSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f25568l0 = "";

    /* renamed from: n0 */
    public String f25570n0 = "1";

    /* renamed from: o0 */
    public EnumC4689a f25571o0 = EnumC4689a.Huang_Gua_Shi_Pin;

    /* compiled from: YaBoSearchFragment.kt */
    /* renamed from: tencent.xo.n$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C6836a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25572a;

        static {
            EnumC4689a.values();
            int[] iArr = new int[79];
            EnumC4689a aVar = EnumC4689a.Huang_Gua_Shi_Pin;
            iArr[13] = 1;
            f25572a = iArr;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.ya_bo_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m1220e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m1220e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.xo.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YaBoSearchFragment nVar = YaBoSearchFragment.this;
                int i = YaBoSearchFragment.f25563p0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        ((EditText) m1220e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.xo.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                YaBoSearchFragment nVar = YaBoSearchFragment.this;
                int i2 = YaBoSearchFragment.f25563p0;
                C5964j.m2153e(nVar, "this$0");
                if (i != 3) {
                    return false;
                }
                nVar.m1217h1();
                nVar.m1218g1();
                return true;
            }
        });
        ((EditText) m1220e1(R.id.search_input)).addTextChangedListener(new C6837o(this));
        ((RecyclerView) m1220e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m1220e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m1220e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f25565i0);
        this.f25565i0.f8760i = new AbstractC2229c() { // from class: tencent.xo.l
            @Override // tencent.p244h3.AbstractC2229c
            /* renamed from: a */
            public final void mo60a(BaseQuickAdapter bVar, View view, int i) {
                YaBoSearchFragment nVar = YaBoSearchFragment.this;
                int i2 = YaBoSearchFragment.f25563p0;
                C5964j.m2153e(nVar, "this$0");
                C5964j.m2153e(bVar, "adapter");
                C5964j.m2153e(view, "view");
                Object obj = bVar.f8752a.get(i);
                CommonIndexSectionModel aVar = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
                if (aVar != null && !aVar.f9905a) {
                    Object obj2 = aVar.f9906b;
                    XJVideoModel xJVideoModel = obj2 instanceof XJVideoModel ? (XJVideoModel) obj2 : null;
                    if (xJVideoModel != null) {
                        VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(XJUtil.m3475c(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", EnumC4689a.XiangJiaoV2.serviceName, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m9085b()), Boolean.FALSE, null);
                    }
                }
            }
        };
        YaBoVideosAdapter lVar = new YaBoVideosAdapter(this, R.layout.yabo_video_item);
        this.f25566j0 = lVar;
        lVar.m8741i().m9960i(true);
        YaBoVideosAdapter lVar2 = this.f25566j0;
        if (lVar2 != null) {
            LoadMoreModule i = lVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.xo.b
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    YaBoSearchFragment nVar = YaBoSearchFragment.this;
                    int i2 = YaBoSearchFragment.f25563p0;
                    C5964j.m2153e(nVar, "this$0");
                    nVar.m1219f1();
                }
            };
            i.m9960i(true);
            YaBoVideosAdapter lVar3 = this.f25566j0;
            if (lVar3 != null) {
                lVar3.f8760i = new AbstractC2229c() { // from class: tencent.xo.f
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        String str;
                        YaBoSearchFragment nVar = YaBoSearchFragment.this;
                        int i3 = YaBoSearchFragment.f25563p0;
                        C5964j.m2153e(nVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        YaBoVideo yaBoVideo = obj instanceof YaBoVideo ? (YaBoVideo) obj : null;
                        if (yaBoVideo != null) {
                            if (yaBoVideo.getTag().length() > 0) {
                                Object[] array = C0969e.m9836p(yaBoVideo.getTag(), new String[]{","}, false, 0, 6).toArray(new String[0]);
                                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                                String[] strArr = (String[]) array;
                                if (true ^ (strArr.length == 0)) {
                                    str = strArr[0];
                                    VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), yaBoVideo.getUrl(), nVar.f25571o0.serviceName, str), Boolean.FALSE, null);
                                }
                            }
                            str = "";
                            VideoDetailsActivityV2.m11432D(nVar.m946M0(), new Video(String.valueOf(yaBoVideo.getId()), yaBoVideo.getTitle(), yaBoVideo.fetchYaBoImg(), yaBoVideo.getUrl(), nVar.f25571o0.serviceName, str), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m1220e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m1220e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m1220e1(R.id.lt_rv_search_result);
                YaBoVideosAdapter lVar4 = this.f25566j0;
                if (lVar4 != null) {
                    recyclerView.setAdapter(lVar4);
                    YaBoVideosAdapter lVar5 = this.f25566j0;
                    if (lVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m1220e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f25569m0 = (TextView) inflate;
                        lVar5.m8737p(inflate);
                        Objects.requireNonNull(YaBoApi.f23882a);
                        YaBoApi iVar = YaBoApi.C6277a.f23884b;
                        if (iVar != null) {
                            CompositeDisposable aVar = this.f9200e0;
                            C5964j.m2155c(iVar);
                            TreeMap<String, String> treeMap = YaBoYuLeConfig.f23888b;
                            C5964j.m2154d(treeMap, "commonHeaders");
                            aVar.mo1729c(iVar.m1751f(treeMap).m3712c(C6830g.f25557a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.xo.c
                                @Override // tencent.p702vr.AbstractC5960c
                                public final void accept(Object obj) {
                                    final YaBoSearchFragment nVar = YaBoSearchFragment.this;
                                    List list = (List) obj;
                                    int i2 = YaBoSearchFragment.f25563p0;
                                    C5964j.m2153e(nVar, "this$0");
                                    C5964j.m2154d(list, "words");
                                    View inflate2 = nVar.m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) nVar.m1220e1(R.id.lt_rv_search_tui_jian)), false);
                                    ((TextView) inflate2.findViewById(R.id.hot_word_tips)).setTextColor(nVar.m939Q().getColor(R.color.black));
                                    View findViewById = inflate2.findViewById(R.id.labelsView);
                                    C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                                    LabelsView labelsView = (LabelsView) findViewById;
                                    labelsView.m12040h(list, C6824a.f25551a);
                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.xo.e
                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                        /* renamed from: a */
                                        public final void mo514a(TextView textView, Object obj2, int i3) {
                                            YaBoSearchFragment nVar2 = YaBoSearchFragment.this;
                                            int i4 = YaBoSearchFragment.f25563p0;
                                            C5964j.m2153e(nVar2, "this$0");
                                            Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord");
                                            ((EditText) nVar2.m1220e1(R.id.search_input)).setText(((YaBoHotWord) obj2).getTitle());
                                            nVar2.m1218g1();
                                        }
                                    });
                                    YaBoSearchAdapter mVar = nVar.f25565i0;
                                    C5964j.m2154d(inflate2, "view");
                                    BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
                                }
                            }, C6840a.f25597d));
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
        this.f25564h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String str;
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            EnumC4689a b = EnumC4689a.m4489b(bundle.getInt("key_activity_param_platform"));
            C5964j.m2154d(b, "of(platformId)");
            this.f25571o0 = b;
        }
        if (C6836a.f25572a[this.f25571o0.ordinal()] == 1) {
            str = "9";
            YaBoYuLeConfig.f23887a = str;
            C5964j.m2154d(str, "{\n                YaBoYu…nfig.siteID\n            }");
        } else {
            str = "8";
            YaBoYuLeConfig.f23887a = str;
            C5964j.m2154d(str, "{\n                YaBoYu…nfig.siteID\n            }");
        }
        this.f25570n0 = str;
    }

    /* renamed from: e1 */
    public View m1220e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f25564h0;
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
    public final void m1219f1() {
        Objects.requireNonNull(YaBoApi.f23882a);
        YaBoApi iVar = YaBoApi.C6277a.f23884b;
        if (iVar != null) {
            this.f25567k0++;
            CompositeDisposable aVar = this.f9200e0;
            TreeMap<String, String> treeMap = YaBoYuLeConfig.f23888b;
            C5964j.m2154d(treeMap, "commonHeaders");
            String str = this.f25568l0;
            String valueOf = String.valueOf(this.f25567k0);
            String str2 = C1566y0.f7796g;
            C5964j.m2154d(str2, "JWT_TOKEN");
            aVar.mo1729c(iVar.m1755b(treeMap, str, valueOf, str2, this.f25570n0).m3712c(C6831h.f25558a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.xo.k
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoSearchFragment nVar = YaBoSearchFragment.this;
                    List list = (List) obj;
                    int i = YaBoSearchFragment.f25563p0;
                    C5964j.m2153e(nVar, "this$0");
                    YaBoVideosAdapter lVar = nVar.f25566j0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        int i2 = nVar.f25567k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            YaBoVideosAdapter lVar2 = nVar.f25566j0;
                            if (lVar2 != null) {
                                LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            YaBoVideosAdapter lVar3 = nVar.f25566j0;
                            if (lVar3 != null) {
                                lVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            YaBoVideosAdapter lVar4 = nVar.f25566j0;
                            if (lVar4 != null) {
                                lVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), nVar.f25568l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, nVar.f25568l0, 0, false, 6);
                            outline.m3620j0(nVar.f25568l0, h, spannableStringBuilder, new ForegroundColorSpan(nVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = nVar.f25569m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (nVar.f25569m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.xo.i
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    YaBoSearchFragment nVar = YaBoSearchFragment.this;
                    Throwable th = (Throwable) obj;
                    int i = YaBoSearchFragment.f25563p0;
                    C5964j.m2153e(nVar, "this$0");
                    YaBoVideosAdapter lVar = nVar.f25566j0;
                    if (lVar != null) {
                        lVar.m8741i().m9963f();
                        YaBoVideosAdapter lVar2 = nVar.f25566j0;
                        if (lVar2 != null) {
                            LoadMoreModule.m9962g(lVar2.m8741i(), false, 1, null);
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
    public final void m1218g1() {
        String obj = ((EditText) m1220e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f25567k0 = 0;
        this.f25568l0 = obj;
        m1219f1();
        ((RecyclerView) m1220e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m1220e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m1217h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m1220e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f25564h0.clear();
    }
}
