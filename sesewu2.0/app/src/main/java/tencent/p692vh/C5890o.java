package tencent.p692vh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.IBinder;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTCommonVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p049at.C0969e;
import tencent.p095cc.CommonVideoGridSpacingItemDecoration;
import tencent.p127dc.RandomKeywords;
import tencent.p179f0.ContextCompat;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p486os.C4211b;
import tencent.p523q3.Video;
import tencent.p537qh.LTApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p754xh.LTVideosAdapter;
import tencent.p764xr.C6840a;

/* compiled from: LTSearchFragment.kt */
/* renamed from: tencent.vh.o */
/* loaded from: classes.dex */
public final class C5890o extends BaseNiDongDeFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f22633q0 = 0;

    /* renamed from: i0 */
    public LTSearchAdapter f22635i0;

    /* renamed from: j0 */
    public LTVideosAdapter f22636j0;

    /* renamed from: k0 */
    public int f22637k0;

    /* renamed from: m0 */
    public TextView f22639m0;

    /* renamed from: n0 */
    public int f22640n0;

    /* renamed from: o0 */
    public TextView f22641o0;

    /* renamed from: p0 */
    public EditText f22642p0;

    /* renamed from: h0 */
    public Map<Integer, View> f22634h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f22638l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.lt_search_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        if (LSJUtil.m6763C()) {
            ((ConstraintLayout) m2204e1(R.id.lt_search_root_container)).setBackgroundResource(R.color.nana_common_bg);
        }
        View e1 = m2204e1(R.id.lt_search_container);
        View findViewById = e1.findViewById(R.id.cancel_btn);
        C5964j.m2154d(findViewById, "searchContainer.findViewById(R.id.cancel_btn)");
        this.f22641o0 = (TextView) findViewById;
        View findViewById2 = e1.findViewById(R.id.search_input);
        C5964j.m2154d(findViewById2, "searchContainer.findViewById(R.id.search_input)");
        this.f22642p0 = (EditText) findViewById2;
        if (LSJUtil.m6763C()) {
            e1.setBackgroundResource(R.color.nana_action_bar_bg);
            EditText editText = (EditText) e1.findViewById(R.id.search_input);
            Context context = editText.getContext();
            Object obj = ContextCompat.f8603a;
            editText.setBackground(context.getDrawable(R.drawable.nana_shape_search_video));
            editText.setHintTextColor(XJUtil.m3453y(R.color.nana_normal_text_color));
            ImageView imageView = (ImageView) e1.findViewById(R.id.search_left_icon);
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
            TextView textView = this.f22641o0;
            if (textView != null) {
                textView.setTextColor(XJUtil.m3453y(R.color.white));
                EditText editText2 = this.f22642p0;
                if (editText2 != null) {
                    editText2.setHintTextColor(XJUtil.m3453y(R.color.white));
                    EditText editText3 = this.f22642p0;
                    if (editText3 != null) {
                        editText3.setTextColor(XJUtil.m3453y(R.color.white));
                    } else {
                        C5964j.m2147k("search_input");
                        throw null;
                    }
                } else {
                    C5964j.m2147k("search_input");
                    throw null;
                }
            } else {
                C5964j.m2147k("cancel_btn");
                throw null;
            }
        }
        TextView textView2 = this.f22641o0;
        if (textView2 != null) {
            textView2.setVisibility(0);
            TextView textView3 = this.f22641o0;
            if (textView3 != null) {
                textView3.setOnClickListener(new View.OnClickListener() { // from class: tencent.vh.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5890o oVar = C5890o.this;
                        int i = C5890o.f22633q0;
                        C5964j.m2153e(oVar, "this$0");
                        oVar.m950K0().finish();
                    }
                });
                EditText editText4 = this.f22642p0;
                if (editText4 != null) {
                    editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tencent.vh.j
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView4, int i, KeyEvent keyEvent) {
                            C5890o oVar = C5890o.this;
                            int i2 = C5890o.f22633q0;
                            C5964j.m2153e(oVar, "this$0");
                            if (i != 3) {
                                return false;
                            }
                            oVar.m2201h1();
                            oVar.m2202g1();
                            return true;
                        }
                    });
                    EditText editText5 = this.f22642p0;
                    if (editText5 != null) {
                        editText5.addTextChangedListener(new LTSearchFragment(this));
                        boolean z = LSJUtil.m6737w() || LSJUtil.m6735y();
                        int i = R.layout.lt_gc_video_item;
                        this.f22635i0 = new LTSearchAdapter(this, z, R.layout.xj_index_item_header, R.layout.lt_gc_video_item);
                        int i2 = 2;
                        ((RecyclerView) m2204e1(R.id.lt_rv_search_tui_jian)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                        outline.m3626g0(4.0f, 0.0f, 4.0f, 0.0f, (RecyclerView) m2204e1(R.id.lt_rv_search_tui_jian));
                        RecyclerView recyclerView = (RecyclerView) m2204e1(R.id.lt_rv_search_tui_jian);
                        LTSearchAdapter mVar = this.f22635i0;
                        if (mVar != null) {
                            recyclerView.setAdapter(mVar);
                            LTSearchAdapter mVar2 = this.f22635i0;
                            if (mVar2 != null) {
                                mVar2.f8760i = new AbstractC2229c() { // from class: tencent.vh.b
                                    @Override // tencent.p244h3.AbstractC2229c
                                    /* renamed from: a */
                                    public final void mo60a(BaseQuickAdapter bVar, View view, int i3) {
                                        C5890o oVar = C5890o.this;
                                        int i4 = C5890o.f22633q0;
                                        C5964j.m2153e(oVar, "this$0");
                                        C5964j.m2153e(bVar, "adapter");
                                        C5964j.m2153e(view, "view");
                                        Object obj2 = bVar.f8752a.get(i3);
                                        CommonIndexSectionModel aVar = obj2 instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj2 : null;
                                        if (aVar != null && !aVar.f9905a) {
                                            Object obj3 = aVar.f9906b;
                                            LTVideoModel lTVideoModel = obj3 instanceof LTVideoModel ? (LTVideoModel) obj3 : null;
                                            if (lTVideoModel != null) {
                                                VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getCover(), "", EnumC4689a.LuTubeAv.serviceName, ""), Boolean.FALSE, null);
                                            }
                                        }
                                    }
                                };
                                LutubeHandler bVar = LutubeHandler.f23749a;
                                if (LutubeHandler.f23750b == EnumC4689a.LuTubeAv) {
                                    i = R.layout.lt_av_video_item;
                                }
                                LTVideosAdapter hVar = new LTVideosAdapter(this, LSJUtil.m6737w() || LSJUtil.m6735y(), i);
                                this.f22636j0 = hVar;
                                hVar.m8741i().m9960i(true);
                                LTVideosAdapter hVar2 = this.f22636j0;
                                if (hVar2 != null) {
                                    LoadMoreModule i3 = hVar2.m8741i();
                                    i3.f5110a = new OnLoadMoreListener() { // from class: tencent.vh.k
                                        @Override // tencent.p244h3.OnLoadMoreListener
                                        /* renamed from: a */
                                        public final void mo82a() {
                                            C5890o oVar = C5890o.this;
                                            int i4 = C5890o.f22633q0;
                                            C5964j.m2153e(oVar, "this$0");
                                            oVar.m2203f1();
                                        }
                                    };
                                    i3.m9960i(true);
                                    LTVideosAdapter hVar3 = this.f22636j0;
                                    if (hVar3 != null) {
                                        hVar3.f8760i = new AbstractC2229c() { // from class: tencent.vh.i
                                            @Override // tencent.p244h3.AbstractC2229c
                                            /* renamed from: a */
                                            public final void mo60a(BaseQuickAdapter bVar2, View view, int i4) {
                                                C5890o oVar = C5890o.this;
                                                int i5 = C5890o.f22633q0;
                                                C5964j.m2153e(oVar, "this$0");
                                                C5964j.m2153e(bVar2, "adapter");
                                                C5964j.m2153e(view, "view");
                                                Object obj2 = bVar2.f8752a.get(i4);
                                                LTVideoModel lTVideoModel = obj2 instanceof LTVideoModel ? (LTVideoModel) obj2 : null;
                                                if (lTVideoModel != null) {
                                                    VideoDetailsActivityV2.m11432D(oVar.m946M0(), new Video(lTVideoModel.getVideo_id(), lTVideoModel.getVideo_title(), lTVideoModel.getCover(), "", EnumC4689a.LuTubeAv.serviceName, ""), Boolean.FALSE, null);
                                                }
                                            }
                                        };
                                        if (XJUtil.m3482D(m946M0())) {
                                            i2 = 3;
                                        }
                                        ((RecyclerView) m2204e1(R.id.lt_rv_search_result)).setLayoutManager(new GridLayoutManager(m946M0(), i2));
                                        int z2 = (int) OkHttpUtils.m3769z(4);
                                        ((RecyclerView) m2204e1(R.id.lt_rv_search_result)).addItemDecoration(new CommonVideoGridSpacingItemDecoration(z2, true, z2, z2));
                                        RecyclerView recyclerView2 = (RecyclerView) m2204e1(R.id.lt_rv_search_result);
                                        LTVideosAdapter hVar4 = this.f22636j0;
                                        if (hVar4 != null) {
                                            recyclerView2.setAdapter(hVar4);
                                            LTVideosAdapter hVar5 = this.f22636j0;
                                            if (hVar5 != null) {
                                                View inflate = m955I().inflate(R.layout.xj_search_empty_view, (ViewGroup) ((RecyclerView) m2204e1(R.id.lt_rv_search_result)), false);
                                                Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.TextView");
                                                this.f22639m0 = (TextView) inflate;
                                                hVar5.m8737p(inflate);
                                                if (LSJUtil.m6737w()) {
                                                    String[] strArr = RandomKeywords.f7567b;
                                                    C5964j.m2154d(strArr, "keywords");
                                                    ArrayList arrayList = new ArrayList(strArr.length);
                                                    int length = strArr.length;
                                                    int i4 = 0;
                                                    while (i4 < length) {
                                                        String str = strArr[i4];
                                                        i4++;
                                                        arrayList.add(RandomKeywords.m9086a(str));
                                                    }
                                                    List l = C4211b.m5259l(arrayList);
                                                    View inflate2 = m955I().inflate(R.layout.xj_search_key_word_view, (ViewGroup) ((RecyclerView) m2204e1(R.id.lt_rv_search_tui_jian)), false);
                                                    TextView textView4 = (TextView) inflate2.findViewById(R.id.hot_word_tips);
                                                    textView4.setTextColor(textView4.getResources().getColor(R.color.black));
                                                    ColorStateList.valueOf(XJUtil.m3453y(R.color.wowo_toolbar));
                                                    View findViewById3 = inflate2.findViewById(R.id.labelsView);
                                                    C5964j.m2154d(findViewById3, "view.findViewById(R.id.labelsView)");
                                                    LabelsView labelsView = (LabelsView) findViewById3;
                                                    labelsView.setLabelBackgroundResource(R.drawable.wowo_category_select_bg);
                                                    labelsView.setLabelTextColor(m939Q().getColor(R.color.wowo_label_text_color));
                                                    labelsView.m12040h(C4211b.m5259l(l), C5889l.f22630a);
                                                    labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.vh.c
                                                        @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                                                        /* renamed from: a */
                                                        public final void mo514a(TextView textView5, Object obj2, int i5) {
                                                            C5890o oVar = C5890o.this;
                                                            int i6 = C5890o.f22633q0;
                                                            C5964j.m2153e(oVar, "this$0");
                                                            EditText editText6 = oVar.f22642p0;
                                                            if (editText6 != null) {
                                                                Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                                                editText6.setText((String) obj2);
                                                                oVar.m2202g1();
                                                                return;
                                                            }
                                                            C5964j.m2147k("search_input");
                                                            throw null;
                                                        }
                                                    });
                                                    LTSearchAdapter mVar3 = this.f22635i0;
                                                    if (mVar3 != null) {
                                                        C5964j.m2154d(inflate2, "view");
                                                        BaseQuickAdapter.m8736q(mVar3, inflate2, 0, 0, 6, null);
                                                        return;
                                                    }
                                                    C5964j.m2147k("searchTuiJianAdapter");
                                                    throw null;
                                                }
                                                Objects.requireNonNull(LTApi.f18183a);
                                                if (LTApi.C4641a.f18185b != null && !LSJUtil.m6737w()) {
                                                    Map<String, String> i5 = LutubeHandler.m1777i(bVar, outline.m3661E("v1/videos/", bVar.m1775k() ? "long" : "short", "/top"), "-1", null, null, 12);
                                                    i5.remove("page");
                                                    i5.remove("order");
                                                    i5.remove("video_type");
                                                    String j = bVar.m1776j(i5);
                                                    CompositeDisposable aVar = this.f9200e0;
                                                    LTApi rVar = LTApi.C4641a.f18185b;
                                                    C5964j.m2155c(rVar);
                                                    aVar.mo1729c(rVar.m4519o(bVar.m1779g(), j).m3723h(C5885h.f22626a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.vh.e
                                                        @Override // tencent.p702vr.AbstractC5960c
                                                        public final void accept(Object obj2) {
                                                            C5890o oVar = C5890o.this;
                                                            List list = (List) obj2;
                                                            int i6 = C5890o.f22633q0;
                                                            C5964j.m2153e(oVar, "this$0");
                                                            C5964j.m2154d(list, "it");
                                                            if (!list.isEmpty()) {
                                                                ArrayList arrayList2 = new ArrayList();
                                                                Iterator c0 = outline.m3634c0(true, "热门推荐", arrayList2, list);
                                                                while (c0.hasNext()) {
                                                                    arrayList2.add(new CommonIndexSectionModel(false, (LTVideoModel) c0.next()));
                                                                }
                                                                LTSearchAdapter mVar4 = oVar.f22635i0;
                                                                if (mVar4 != null) {
                                                                    mVar4.m8735r(arrayList2);
                                                                } else {
                                                                    C5964j.m2147k("searchTuiJianAdapter");
                                                                    throw null;
                                                                }
                                                            }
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
                            C5964j.m2147k("searchTuiJianAdapter");
                            throw null;
                        }
                        C5964j.m2147k("searchTuiJianAdapter");
                        throw null;
                    }
                    C5964j.m2147k("search_input");
                    throw null;
                }
                C5964j.m2147k("search_input");
                throw null;
            }
            C5964j.m2147k("cancel_btn");
            throw null;
        }
        C5964j.m2147k("cancel_btn");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f22634h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f22640n0 = m948L0().getInt("key_activity_param_platform");
    }

    /* renamed from: e1 */
    public View m2204e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f22634h0;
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
    public final void m2203f1() {
        String str;
        Observable<LTResponse<LTCommonVideosResponse>> gVar;
        LTApi.C4641a aVar = LTApi.f18183a;
        Objects.requireNonNull(aVar);
        if (LTApi.C4641a.f18185b != null) {
            this.f22637k0++;
            CompositeDisposable aVar2 = this.f9200e0;
            if (LSJUtil.m6737w()) {
                str = LutubeHandler.f23749a.m1782d(this.f22638l0, this.f22637k0);
            } else {
                str = LutubeHandler.f23749a.m1781e(this.f22638l0, this.f22637k0);
            }
            if (LSJUtil.m6737w()) {
                String str2 = this.f22640n0 == EnumC4689a.FuLaoWuMa_GuoNei.type ? "uncensored" : "censored";
                Objects.requireNonNull(aVar);
                LTApi rVar = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar);
                gVar = rVar.m4515s(str2, this.f22638l0, str);
            } else {
                Objects.requireNonNull(aVar);
                LTApi rVar2 = LTApi.C4641a.f18185b;
                C5964j.m2155c(rVar2);
                gVar = rVar2.m4529e(LutubeHandler.f23749a.m1779g(), str);
            }
            aVar2.mo1729c(gVar.m3723h(C5881d.f22622a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.vh.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5890o oVar = C5890o.this;
                    List list = (List) obj;
                    int i = C5890o.f22633q0;
                    C5964j.m2153e(oVar, "this$0");
                    LTVideosAdapter hVar = oVar.f22636j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        int i2 = oVar.f22637k0;
                        C5964j.m2154d(list, "it");
                        if (list.isEmpty()) {
                            LTVideosAdapter hVar2 = oVar.f22636j0;
                            if (hVar2 != null) {
                                LoadMoreModule.m9962g(hVar2.m8741i(), false, 1, null);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        }
                        if (i2 != 1) {
                            LTVideosAdapter hVar3 = oVar.f22636j0;
                            if (hVar3 != null) {
                                hVar3.m8747b(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else if (!list.isEmpty()) {
                            LTVideosAdapter hVar4 = oVar.f22636j0;
                            if (hVar4 != null) {
                                hVar4.m8735r(list);
                            } else {
                                C5964j.m2147k("searchResultAdapter");
                                throw null;
                            }
                        } else {
                            String M = outline.m3653M(outline.m3646T("没有找到与"), oVar.f22638l0, "相关内容");
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M);
                            int h = C0969e.m9844h(M, oVar.f22638l0, 0, false, 6);
                            outline.m3620j0(oVar.f22638l0, h, spannableStringBuilder, new ForegroundColorSpan(oVar.m939Q().getColor(R.color.xj_category_selected)), h, 33);
                            TextView textView = oVar.f22639m0;
                            if (textView != null) {
                                textView.setText(spannableStringBuilder);
                                if (oVar.f22639m0 == null) {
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
            }, new AbstractC5960c() { // from class: tencent.vh.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C5890o oVar = C5890o.this;
                    Throwable th = (Throwable) obj;
                    int i = C5890o.f22633q0;
                    C5964j.m2153e(oVar, "this$0");
                    LTVideosAdapter hVar = oVar.f22636j0;
                    if (hVar != null) {
                        hVar.m8741i().m9963f();
                        LTVideosAdapter hVar2 = oVar.f22636j0;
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
    public final void m2202g1() {
        EditText editText = this.f22642p0;
        if (editText != null) {
            String obj = editText.getText().toString();
            if (obj.length() < 2) {
                AnimatorSetCompat.m2317s0("单汉字不能搜索");
                return;
            }
            this.f22637k0 = 0;
            this.f22638l0 = obj;
            m2203f1();
            ((RecyclerView) m2204e1(R.id.lt_rv_search_tui_jian)).setVisibility(4);
            ((RecyclerView) m2204e1(R.id.lt_rv_search_result)).setVisibility(0);
            return;
        }
        C5964j.m2147k("search_input");
        throw null;
    }

    /* renamed from: h1 */
    public final void m2201h1() {
        EditText editText = this.f22642p0;
        IBinder iBinder = null;
        if (editText != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) outline.m3613n(editText, "input_method", "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            View currentFocus = m950K0().getCurrentFocus();
            if (currentFocus != null) {
                iBinder = currentFocus.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(iBinder, 2);
            return;
        }
        C5964j.m2147k("search_input");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f22634h0.clear();
    }
}
