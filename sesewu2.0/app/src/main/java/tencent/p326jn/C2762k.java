package tencent.p326jn;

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
import com.qq.ssw.v2.nidongde.xfb.api.model.XFBVideo;
import com.qq.ssw6.R;
import java.net.URLEncoder;
import java.util.ArrayList;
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
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p264hn.XFBApi;
import tencent.p343k9.C2879i;
import tencent.p357kn.XFBVideoAdapter;
import tencent.p362ks.Schedulers;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p533qd.AiQuSearchAdapter;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tencent.p782ye.XFBHandler;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: XFBSearchFragment.kt */
/* renamed from: tencent.jn.k */
/* loaded from: classes.dex */
public final class C2762k extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f11987n0 = 0;

    /* renamed from: j0 */
    public XFBVideoAdapter f11990j0;

    /* renamed from: k0 */
    public int f11991k0;

    /* renamed from: m0 */
    public TextView f11993m0;

    /* renamed from: h0 */
    public Map<Integer, View> f11988h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final AiQuSearchAdapter f11989i0 = new AiQuSearchAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);

    /* renamed from: l0 */
    public String f11992l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.wo_wo_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m7700e1(R.id.search_container).setBackgroundResource(R.color.wowo_toolbar);
        ((TextView) m7700e1(R.id.cancel_btn)).setVisibility(0);
        ((TextView) m7700e1(R.id.cancel_btn)).setTextColor(m939Q().getColor(R.color.white));
        ((TextView) m7700e1(R.id.cancel_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2762k kVar = C2762k.this;
                int i = C2762k.f11987n0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((EditText) m7700e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.jn.f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                C2762k kVar = C2762k.this;
                int i2 = C2762k.f11987n0;
                C5964j.m2153e(kVar, "this$0");
                if (i != 3) {
                    return false;
                }
                kVar.m7697h1();
                kVar.m7698g1();
                return true;
            }
        });
        ((EditText) m7700e1(R.id.search_input)).addTextChangedListener(new XFBSearchFragment(this));
        ((RecyclerView) m7700e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m7700e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m7700e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f11989i0);
        XFBVideoAdapter fVar = new XFBVideoAdapter(this, R.layout.wowo_video_item);
        this.f11990j0 = fVar;
        fVar.m8741i().m9960i(true);
        XFBVideoAdapter fVar2 = this.f11990j0;
        if (fVar2 != null) {
            LoadMoreModule i = fVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.jn.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C2762k kVar = C2762k.this;
                    int i2 = C2762k.f11987n0;
                    C5964j.m2153e(kVar, "this$0");
                    kVar.m7699f1();
                }
            };
            i.m9960i(true);
            XFBVideoAdapter fVar3 = this.f11990j0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.jn.i
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C2762k kVar = C2762k.this;
                        int i3 = C2762k.f11987n0;
                        C5964j.m2153e(kVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        XFBVideo xFBVideo = obj instanceof XFBVideo ? (XFBVideo) obj : null;
                        if (xFBVideo != null) {
                            VideoDetailsActivityV2.m11432D(kVar.m946M0(), new Video(xFBVideo.getId(), xFBVideo.getBiaoti(), xFBVideo.getTupian(), xFBVideo.getDizhi(), XFBHandler.f26482a.serviceName, xFBVideo.getLeixing()), Boolean.FALSE, null);
                        }
                    }
                };
                ((RecyclerView) m7700e1(R.id.lt_rv_search_result)).setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                ((RecyclerView) m7700e1(R.id.lt_rv_search_result)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(12.0f), true, (int) OkHttpUtils.m3777r(8.0f), 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7700e1(R.id.lt_rv_search_result);
                XFBVideoAdapter fVar4 = this.f11990j0;
                if (fVar4 != null) {
                    recyclerView.setAdapter(fVar4);
                    XFBVideoAdapter fVar5 = this.f11990j0;
                    if (fVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m7700e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f11993m0 = (TextView) inflate;
                        fVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m7700e1(R.id.lt_rv_search_tui_jian)), false);
                        ((TextView) inflate2.findViewById(R.id.hot_word_tips)).setTextColor(m939Q().getColor(R.color.black));
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.m12040h(C4211b.m5259l(l), C2754b.f11979a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.jn.g
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView, Object obj, int i3) {
                                C2762k kVar = C2762k.this;
                                int i4 = C2762k.f11987n0;
                                C5964j.m2153e(kVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) kVar.m7700e1(R.id.search_input)).setText((String) obj);
                                kVar.m7698g1();
                            }
                        });
                        AiQuSearchAdapter jVar = this.f11989i0;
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
        this.f11988h0.clear();
    }

    /* renamed from: e1 */
    public View m7700e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11988h0;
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
    public final void m7699f1() {
        String str;
        Objects.requireNonNull(XFBApi.f10377a);
        XFBApi aVar = XFBApi.C2328a.f10379b;
        if (aVar != null) {
            int i = this.f11991k0 + 1;
            this.f11991k0 = i;
            String encode = URLEncoder.encode(this.f11992l0);
            EnumC4689a aVar2 = XFBHandler.f26482a;
            if (aVar2 != null) {
                switch (aVar2.ordinal()) {
                    case 3:
                        str = XFBHandler.m542c("laoya", encode, i, 1);
                        break;
                    case 4:
                        str = XFBHandler.m542c("huajiao", encode, i, 1);
                        break;
                    case 5:
                        str = XFBHandler.m542c("sigua", encode, i, 1);
                        break;
                    case 6:
                        str = XFBHandler.m542c("jiali", encode, i, 1);
                        break;
                    case 7:
                        str = XFBHandler.m542c("qiukui", encode, i, 1);
                        break;
                    case 8:
                        str = XFBHandler.m542c("nangua", encode, i, 1);
                        break;
                    case 9:
                        str = XFBHandler.m542c("qiezi", encode, i, 1);
                        break;
                    default:
                        str = "";
                        break;
                }
            } else {
                C2879i a = C2879i.m7398a();
                a.m7397b("性福宝fetchSearchRequestUrl获取类型出错 category 为 page 为 " + i + "使用默认值丝瓜");
                str = XFBHandler.m542c("sigua", encode, i, 1);
            }
            CompositeDisposable aVar3 = this.f9200e0;
            C5964j.m2154d(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            Map<String, String> a2 = XFBHandler.m544a(str);
            C5964j.m2154d(a2, "fetchCommonRequestHeader(url)");
            aVar3.mo1729c(aVar.m8241b(str, a2).m3723h(C2753a.f11978a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.jn.d
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2762k kVar = C2762k.this;
                    List list = (List) obj;
                    int i2 = C2762k.f11987n0;
                    C5964j.m2153e(kVar, "this$0");
                    XFBVideoAdapter fVar = kVar.f11990j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        int i3 = kVar.f11991k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            XFBVideoAdapter fVar2 = kVar.f11990j0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            XFBVideoAdapter fVar3 = kVar.f11990j0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            XFBVideoAdapter fVar4 = kVar.f11990j0;
                            if (fVar4 != null) {
                                fVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), kVar.f11992l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, kVar.f11992l0, 0, false, 6);
                            outline.m3620j0(kVar.f11992l0, h, spannableStringBuilder, new ForegroundColorSpan(kVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = kVar.f11993m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (kVar.f11993m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.jn.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C2762k kVar = C2762k.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C2762k.f11987n0;
                    C5964j.m2153e(kVar, "this$0");
                    XFBVideoAdapter fVar = kVar.f11990j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        XFBVideoAdapter fVar2 = kVar.f11990j0;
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
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    /* renamed from: g1 */
    public final void m7698g1() {
        String obj = ((EditText) m7700e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f11991k0 = 0;
        this.f11992l0 = obj;
        m7699f1();
        ((RecyclerView) m7700e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m7700e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m7697h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m7700e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f11988h0.clear();
    }
}
