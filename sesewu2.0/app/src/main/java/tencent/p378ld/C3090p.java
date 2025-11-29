package tencent.p378ld;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.analytics.Report;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuCategoryDetailRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p019a.LoadMoreModule;
import tencent.p127dc.RandomKeywords;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p244h3.AbstractC2229c;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p347kd.AiQuApi;
import tencent.p362ks.Schedulers;
import tencent.p409md.AiQuVideoAdapter;
import tencent.p453nq.RefreshLayout;
import tencent.p455ns.Unit;
import tencent.p523q3.Video;
import tencent.p542qm.EnumC4689a;
import tencent.p546qq.OnRefreshListener;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.AbstractC5675l;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p764xr.C6840a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: AiQuCategoryListFragment.kt */
/* renamed from: tencent.ld.p */
/* loaded from: classes.dex */
public final class C3090p extends BaseNiDongDeFragment {

    /* renamed from: q0 */
    public static final /* synthetic */ int f13282q0 = 0;

    /* renamed from: i0 */
    public AiQuVideoAdapter f13284i0;

    /* renamed from: j0 */
    public int f13285j0;

    /* renamed from: k0 */
    public boolean f13286k0;

    /* renamed from: h0 */
    public Map<Integer, View> f13283h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public final int f13287l0 = (int) OkHttpUtils.m3769z(16);

    /* renamed from: m0 */
    public final int f13288m0 = (int) OkHttpUtils.m3769z(4);

    /* renamed from: n0 */
    public String f13289n0 = "";

    /* renamed from: o0 */
    public String f13290o0 = "";

    /* renamed from: p0 */
    public final Map<String, String> f13291p0 = new LinkedHashMap();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_ai_qu_category_list;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        AiQuVideoAdapter iVar = new AiQuVideoAdapter(this, R.layout.ai_qu_video_item);
        this.f13284i0 = iVar;
        iVar.m8741i().m9960i(true);
        AiQuVideoAdapter iVar2 = this.f13284i0;
        if (iVar2 != null) {
            LoadMoreModule i = iVar2.m8741i();
            i.f5110a = new OnLoadMoreListener() { // from class: tencent.ld.e
                @Override // tencent.p244h3.OnLoadMoreListener
                /* renamed from: a */
                public final void mo82a() {
                    C3090p pVar = C3090p.this;
                    int i2 = C3090p.f13282q0;
                    C5964j.m2153e(pVar, "this$0");
                    pVar.m7179g1();
                }
            };
            i.m9960i(true);
            AiQuVideoAdapter iVar3 = this.f13284i0;
            if (iVar3 != null) {
                iVar3.f8760i = new AbstractC2229c() { // from class: tencent.ld.c
                    @Override // tencent.p244h3.AbstractC2229c
                    /* renamed from: a */
                    public final void mo60a(BaseQuickAdapter bVar, View view, int i2) {
                        C3090p pVar = C3090p.this;
                        int i3 = C3090p.f13282q0;
                        C5964j.m2153e(pVar, "this$0");
                        C5964j.m2153e(bVar, "adapter");
                        C5964j.m2153e(view, "view");
                        Object obj = bVar.f8752a.get(i2);
                        AiQuVideoModel aiQuVideoModel = obj instanceof AiQuVideoModel ? (AiQuVideoModel) obj : null;
                        if (aiQuVideoModel != null) {
                            EnumC4689a aVar = EnumC4689a.AI_QU_SHI_PIN;
                            VideoDetailsActivityV2.m11432D(pVar.m946M0(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), aVar.serviceName, RandomKeywords.m9085b()), Boolean.FALSE, new Report.VideoTrackingModel(aVar.type, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), pVar.f13291p0.get(pVar.f13289n0)));
                        }
                    }
                };
                ((RecyclerView) m7181e1(R.id.rv_content)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
                ((RecyclerView) m7181e1(R.id.rv_content)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3777r(10.0f), false, 0, 0, 8));
                RecyclerView recyclerView = (RecyclerView) m7181e1(R.id.rv_content);
                AiQuVideoAdapter iVar4 = this.f13284i0;
                if (iVar4 != null) {
                    recyclerView.setAdapter(iVar4);
                    ((SmartRefreshLayout) m7181e1(R.id.swipe_refresh_layout)).f3321l0 = new OnRefreshListener() { // from class: tencent.ld.i
                        @Override // tencent.p546qq.OnRefreshListener
                        /* renamed from: a */
                        public final void mo50a(RefreshLayout fVar) {
                            C3090p pVar = C3090p.this;
                            int i2 = C3090p.f13282q0;
                            C5964j.m2153e(pVar, "this$0");
                            C5964j.m2153e(fVar, "it");
                            pVar.m7178h1();
                        }
                    };
                    ((SmartRefreshLayout) m7181e1(R.id.swipe_refresh_layout)).m11332k(1500, IjkMediaCodecInfo.RANK_SECURE, 1.0f, true);
                    Objects.requireNonNull(AiQuApi.f12791a);
                    AiQuApi eVar = AiQuApi.C2892a.f12793b;
                    if (eVar != null) {
                        this.f9200e0.mo1729c(eVar.m7371d().m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ld.d
                            @Override // tencent.p702vr.AbstractC5960c
                            public final void accept(Object obj) {
                                C3090p pVar = C3090p.this;
                                int i2 = C3090p.f13282q0;
                                C5964j.m2153e(pVar, "this$0");
                                List list = (List) ((AiQuResponse) obj).getData();
                                if (!pVar.f13286k0) {
                                    pVar.f13291p0.clear();
                                    RadioGroup radioGroup = (RadioGroup) pVar.m7181e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup, "first_categories");
                                    ((RadioGroup) pVar.m7181e1(R.id.first_categories)).check(pVar.m7180f1(radioGroup, "综合", "", new AiQuCategoryListFragment(pVar)));
                                    RadioGroup radioGroup2 = (RadioGroup) pVar.m7181e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup2, "first_categories");
                                    pVar.m7180f1(radioGroup2, "最多播放", "play", new C3085k(pVar));
                                    RadioGroup radioGroup3 = (RadioGroup) pVar.m7181e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup3, "first_categories");
                                    pVar.m7180f1(radioGroup3, "最近更新", "time", new C3086l(pVar));
                                    RadioGroup radioGroup4 = (RadioGroup) pVar.m7181e1(R.id.first_categories);
                                    C5964j.m2154d(radioGroup4, "first_categories");
                                    pVar.m7180f1(radioGroup4, "最多喜欢", "like", new C3087m(pVar));
                                    pVar.f13291p0.put("0", "全部");
                                    RadioGroup radioGroup5 = (RadioGroup) pVar.m7181e1(R.id.second_categories);
                                    C5964j.m2154d(radioGroup5, "second_categories");
                                    ((RadioGroup) pVar.m7181e1(R.id.second_categories)).check(pVar.m7180f1(radioGroup5, "全部", "", new C3088n(pVar)));
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : list) {
                                        if (true ^ C5964j.m2157a(((AiQuCategoryModel) obj2).getName(), "全部")) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        AiQuCategoryModel aiQuCategoryModel = (AiQuCategoryModel) it.next();
                                        RadioGroup radioGroup6 = (RadioGroup) pVar.m7181e1(R.id.second_categories);
                                        C5964j.m2154d(radioGroup6, "second_categories");
                                        pVar.m7180f1(radioGroup6, aiQuCategoryModel.getName(), String.valueOf(aiQuCategoryModel.getId()), new C3089o(pVar));
                                        pVar.f13291p0.put(String.valueOf(aiQuCategoryModel.getId()), aiQuCategoryModel.getName());
                                    }
                                    pVar.f13286k0 = true;
                                }
                            }
                        }, C3082g.f13278a, C6840a.f25595b, C6840a.f25596c));
                    }
                    m7178h1();
                    return;
                }
                C5964j.m2147k("categoryAdapter");
                throw null;
            }
            C5964j.m2147k("categoryAdapter");
            throw null;
        }
        C5964j.m2147k("categoryAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13283h0.clear();
    }

    /* renamed from: e1 */
    public View m7181e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13283h0;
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
    public final int m7180f1(RadioGroup radioGroup, String str, final String str2, final AbstractC5675l<? super String, Unit> lVar) {
        RadioButton radioButton = new RadioButton(m946M0());
        radioButton.setBackgroundResource(R.drawable.ai_qu_category_selector);
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setId(View.generateViewId());
        radioButton.setText(str);
        radioButton.setTextSize(14.0f);
        radioButton.setTextColor(m939Q().getColor(R.color.white));
        radioButton.setLayoutParams(new RadioGroup.LayoutParams(-2, -2));
        int i = this.f13287l0;
        int i2 = this.f13288m0;
        radioButton.setPadding(i, i2, i, i2);
        radioButton.setOnClickListener(new View.OnClickListener() { // from class: tencent.ld.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5675l lVar2 = AbstractC5675l.this;
                String str3 = str2;
                int i3 = C3090p.f13282q0;
                outline.m3598u0(lVar2, "$onRBClick", str3, "$actionId", str3);
            }
        });
        radioGroup.addView(radioButton);
        return radioButton.getId();
    }

    /* renamed from: g1 */
    public final void m7179g1() {
        Objects.requireNonNull(AiQuApi.f12791a);
        AiQuApi eVar = AiQuApi.C2892a.f12793b;
        if (eVar != null) {
            final int i = this.f13285j0 + 1;
            this.f9200e0.mo1729c(eVar.m7368g(new AiQuCategoryDetailRequest(this.f13290o0, this.f13289n0, i, 0, 8, null)).m3723h(C3081f.f13277a).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ld.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3090p pVar = C3090p.this;
                    int i2 = i;
                    List list = (List) obj;
                    int i3 = C3090p.f13282q0;
                    C5964j.m2153e(pVar, "this$0");
                    ((SmartRefreshLayout) pVar.m7181e1(R.id.swipe_refresh_layout)).m11329q();
                    AiQuVideoAdapter iVar = pVar.f13284i0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        C5964j.m2154d(list, "it");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (true) {
                            boolean z = true;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((AiQuVideoModel) next).getVideo_url() == null) {
                                z = false;
                            }
                            if (z) {
                                arrayList.add(next);
                            }
                        }
                        if (i2 == 1) {
                            AiQuVideoAdapter iVar2 = pVar.f13284i0;
                            if (iVar2 != null) {
                                iVar2.m8735r(arrayList);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        } else {
                            AiQuVideoAdapter iVar3 = pVar.f13284i0;
                            if (iVar3 != null) {
                                iVar3.m8747b(arrayList);
                            } else {
                                C5964j.m2147k("categoryAdapter");
                                throw null;
                            }
                        }
                        pVar.f13285j0 = i2;
                        return;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }, new AbstractC5960c() { // from class: tencent.ld.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3090p pVar = C3090p.this;
                    Throwable th = (Throwable) obj;
                    int i2 = C3090p.f13282q0;
                    C5964j.m2153e(pVar, "this$0");
                    ((SmartRefreshLayout) pVar.m7181e1(R.id.swipe_refresh_layout)).m11329q();
                    AiQuVideoAdapter iVar = pVar.f13284i0;
                    if (iVar != null) {
                        iVar.m8741i().m9963f();
                        AiQuVideoAdapter iVar2 = pVar.f13284i0;
                        if (iVar2 != null) {
                            LoadMoreModule.m9962g(iVar2.m8741i(), false, 1, null);
                            AnimatorSetCompat.m2317s0("无更多更数据");
                            return;
                        }
                        C5964j.m2147k("categoryAdapter");
                        throw null;
                    }
                    C5964j.m2147k("categoryAdapter");
                    throw null;
                }
            }, C6840a.f25595b, C6840a.f25596c));
        }
    }

    /* renamed from: h1 */
    public final void m7178h1() {
        this.f13285j0 = 0;
        m7179g1();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f13283h0.clear();
    }
}
