package tencent.p134dj;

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
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVIdeo;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p039aj.MiGuApi;
import tencent.p049at.C0969e;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.C1561w;
import tencent.p127dc.RandomKeywords;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p198fj.MiGuVideoListAdapter;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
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

/* compiled from: MiGuSearchFragment.kt */
/* renamed from: tencent.dj.l */
/* loaded from: classes.dex */
public final class C1618l extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f7963n0 = 0;

    /* renamed from: j0 */
    public MiGuVideoListAdapter f7966j0;

    /* renamed from: k0 */
    public int f7967k0;

    /* renamed from: m0 */
    public TextView f7969m0;

    /* renamed from: h0 */
    public Map<Integer, View> f7964h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final XJSearchAdapter f7965i0 = new XJSearchAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);

    /* renamed from: l0 */
    public String f7968l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.bl_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        TextView textView = (TextView) m9041e1(R.id.cancel_btn);
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: tencent.dj.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1618l lVar = C1618l.this;
                int i = C1618l.f7963n0;
                C5964j.m2153e(lVar, "this$0");
                lVar.m950K0().finish();
            }
        });
        ((EditText) m9041e1(R.id.search_input)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.dj.b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                C1618l lVar = C1618l.this;
                int i2 = C1618l.f7963n0;
                C5964j.m2153e(lVar, "this$0");
                if (i != 3) {
                    return false;
                }
                lVar.m9038h1();
                lVar.m9039g1();
                return true;
            }
        });
        ((EditText) m9041e1(R.id.search_input)).addTextChangedListener(new MiGuSearchFragment(this));
        int i = 3;
        ((RecyclerView) m9041e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), XJUtil.m3482D(m946M0()) ? 3 : 2));
        outline.m3626g0(10.0f, 0.0f, 10.0f, 0.0f, (RecyclerView) m9041e1(R.id.lt_rv_search_tui_jian));
        ((RecyclerView) m9041e1(R.id.lt_rv_search_tui_jian)).setAdapter(this.f7965i0);
        this.f7965i0.f8760i = C1614g.f7959a;
        MiGuVideoListAdapter fVar = new MiGuVideoListAdapter(this, R.layout.common_video_item);
        this.f7966j0 = fVar;
        fVar.m8741i().m9960i(true);
        MiGuVideoListAdapter fVar2 = this.f7966j0;
        if (fVar2 != null) {
            LoadMoreModule i2 = fVar2.m8741i();
            i2.f5110a = new OnLoadMoreListener() { // from class: tencent.dj.f
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C1618l lVar = C1618l.this;
                    int i3 = C1618l.f7963n0;
                    C5964j.m2153e(lVar, "this$0");
                    lVar.m9040f1();
                }
            };
            i2.m9960i(true);
            MiGuVideoListAdapter fVar3 = this.f7966j0;
            if (fVar3 != null) {
                fVar3.f8760i = new AbstractC2229c() { // from class: tencent.dj.e
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                        C1618l lVar = C1618l.this;
                        int i4 = C1618l.f7963n0;
                        C5964j.m2153e(lVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i3);
                        MiGuVIdeo miGuVideo = obj instanceof MiGuVIdeo ? (MiGuVIdeo) obj : null;
                        if (miGuVideo != null) {
                            VideoDetailsActivityV2.m11432D(lVar.m946M0(), new Video(miGuVideo.getId(), miGuVideo.getTitle(), "", "", EnumC4689a.MiGu.serviceName, miGuVideo.getId()), Boolean.FALSE, null);
                        }
                    }
                };
                if (!XJUtil.m3482D(m946M0())) {
                    i = 2;
                }
                ((RecyclerView) m9041e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i));
                int z = (int) OkHttpUtils.m3769z(4);
                ((RecyclerView) m9041e1(R.id.lt_rv_search_result)).addItemDecoration(new CommonVideoGridSpacingItemDecoration(z, true, z, z));
                RecyclerView recyclerView = (RecyclerView) m9041e1(R.id.lt_rv_search_result);
                MiGuVideoListAdapter fVar4 = this.f7966j0;
                if (fVar4 != null) {
                    recyclerView.setAdapter(fVar4);
                    MiGuVideoListAdapter fVar5 = this.f7966j0;
                    if (fVar5 != null) {
                        View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m9041e1(R.id.lt_rv_search_result)), false);
                        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        this.f7969m0 = (TextView) inflate;
                        fVar5.m8737p(inflate);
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
                        View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m9041e1(R.id.lt_rv_search_tui_jian)), false);
                        TextView textView2 = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                        ColorStateList valueOf = ColorStateList.valueOf(XJUtil.m3453y(R.color.bl_text_sel_color));
                        Objects.requireNonNull(textView2);
                        textView2.setCompoundDrawableTintList(valueOf);
                        View findViewById = inflate2.findViewById(R.id.labelsView);
                        C5964j.m2154d(findViewById, "view.findViewById(R.id.labelsView)");
                        LabelsView labelsView = (LabelsView) findViewById;
                        labelsView.setLabelBackgroundResource(R.drawable.xz_category_select_bg);
                        labelsView.setBackgroundResource(R.color.bl_bg);
                        labelsView.setLabelTextColor(m939Q().getColor(R.color.white));
                        labelsView.m12040h(l, C1611d.f7956a);
                        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.dj.a
                            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                            /* renamed from: a */
                            public final void mo514a(TextView textView3, Object obj, int i4) {
                                C1618l lVar = C1618l.this;
                                int i5 = C1618l.f7963n0;
                                C5964j.m2153e(lVar, "this$0");
                                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.String");
                                ((EditText) lVar.m9041e1(R.id.search_input)).setText((String) obj);
                                lVar.m9039g1();
                            }
                        });
                        XJSearchAdapter mVar = this.f7965i0;
                        C5964j.m2154d(inflate2, "view");
                        BaseQuickAdapter.m8736q(mVar, inflate2, 0, 0, 6, null);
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
        this.f7964h0.clear();
    }

    /* renamed from: e1 */
    public View m9041e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f7964h0;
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
    public final void m9040f1() {
        Objects.requireNonNull(MiGuApi.f5538a);
        MiGuApi iVar = MiGuApi.C0915a.f5540b;
        if (iVar != null) {
            int i = this.f7967k0 + 1;
            this.f7967k0 = i;
            CompositeDisposable aVar = this.f9200e0;
            String str = this.f7968l0;
            String str2 = C1561w.f7765b;
            C5964j.m2154d(str2, "VERSION");
            String q = LSJUtil.m6743q(C1561w.f7766c);
            C5964j.m2154d(q, "generateSign(AppConst.MiGuConfig.IEM)");
            aVar.mo1729c(iVar.m9869g("Video.getHvideoListByclass", str2, q, "android", i, str).m3712c(C1610c.f7955a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.dj.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1618l lVar = C1618l.this;
                    List list = (List) obj;
                    int i2 = C1618l.f7963n0;
                    C5964j.m2153e(lVar, "this$0");
                    MiGuVideoListAdapter fVar = lVar.f7966j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        int i3 = lVar.f7967k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            MiGuVideoListAdapter fVar2 = lVar.f7966j0;
                            if (fVar2 != null) {
                                LoadMoreModule.m9962g(fVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i3 != 1) {
                            MiGuVideoListAdapter fVar3 = lVar.f7966j0;
                            if (fVar3 != null) {
                                fVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            MiGuVideoListAdapter fVar4 = lVar.f7966j0;
                            if (fVar4 != null) {
                                fVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), lVar.f7968l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, lVar.f7968l0, 0, false, 6);
                            outline.m3620j0(lVar.f7968l0, h, spannableStringBuilder, new ForegroundColorSpan(lVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = lVar.f7969m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (lVar.f7969m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.dj.j
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C1618l lVar = C1618l.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C1618l.f7963n0;
                    C5964j.m2153e(lVar, "this$0");
                    MiGuVideoListAdapter fVar = lVar.f7966j0;
                    if (fVar != null) {
                        fVar.m8741i().m9963f();
                        MiGuVideoListAdapter fVar2 = lVar.f7966j0;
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
    }

    /* renamed from: g1 */
    public final void m9039g1() {
        String obj = ((EditText) m9041e1(R.id.search_input)).getText().toString();
        if (obj.length() < 2) {
            AnimatorSetCompat.m2317s0("单汉字不能搜索");
            return;
        }
        this.f7967k0 = 0;
        this.f7968l0 = obj;
        m9040f1();
        ((RecyclerView) m9041e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
        ((RecyclerView) m9041e1(R.id.lt_rv_search_result)).setVisibility(0);
    }

    /* renamed from: h1 */
    public final void m9038h1() {
        InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n((EditText) m9041e1(R.id.search_input), "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        View currentFocus = m950K0().getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus == null ? null : currentFocus.getWindowToken(), 2);
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f7964h0.clear();
    }
}
