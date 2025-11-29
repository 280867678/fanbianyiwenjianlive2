package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applandeo.materialcalendarview.C3277q;
import com.applandeo.materialcalendarview.CalendarView;
import com.applandeo.materialcalendarview.exceptions.OutOfDateRangeException;
import com.applandeo.materialcalendarview.p096b.AbstractC3253i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.DayRecommendBean;
import com.one.cucumber.entity.HasRecommend;
import com.one.cucumber.entity.RecommendBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.DayRecommendFragment;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.utils.ConstantUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.DayRecommendFragment */
/* loaded from: classes4.dex */
public class DayRecommendFragment extends BaseFragment {

    /* renamed from: a */
    private RelativeLayout f32322a;

    /* renamed from: b */
    private Calendar f32323b;

    /* renamed from: c */
    private TextView f32324c;

    /* renamed from: d */
    private PopupWindow f32325d;

    /* renamed from: e */
    private ArrayList<DayRecommendBean> f32326e;

    /* renamed from: f */
    private BaseQuickAdapter<DayRecommendBean, BaseViewHolder> f32327f;

    /* renamed from: g */
    private RecyclerView f32328g;

    /* renamed from: h */
    private SmartRefreshLayout f32329h;

    /* renamed from: i */
    private Gloading.Holder f32330i;

    /* renamed from: j */
    private boolean f32331j;

    /* renamed from: k */
    private List<Calendar> f32332k;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_day_recommend;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32322a = (RelativeLayout) findViewById(C8607R.C8610id.rl_top);
        this.f32324c = (TextView) findViewById(C8607R.C8610id.iv_date);
        this.f32328g = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f32329h = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_date, C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_back) {
            getActivity().finish();
        } else if (view.getId() == C8607R.C8610id.iv_date) {
            m39558c();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f32323b = m39561b();
        this.f32326e = new ArrayList<>();
        this.f32332k = new ArrayList();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f32330i = Gloading.getDefault().wrap(this.f32329h).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$DayRecommendFragment$NKalteYNjKYN38tZBS1sbdkkl8g
            @Override // java.lang.Runnable
            public final void run() {
                DayRecommendFragment.this.m39554f();
            }
        });
        this.f32329h.mo33368b(false);
        this.f32329h.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$DayRecommendFragment$UGmuPjYXvNv4tJXPsFHuFBe9qAA
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                DayRecommendFragment.this.m39564a(jVar);
            }
        });
        m39556d();
        m39569a();
        TextView textView = this.f32324c;
        textView.setText(this.f32323b.get(5) + "");
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m39554f() {
        if (this.f32331j) {
            m39558c();
        } else {
            m39569a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39564a(AbstractC11536j jVar) {
        this.f32329h.mo33366c();
    }

    /* renamed from: a */
    private Calendar m39563a(String str) throws ParseException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new SimpleDateFormat("yyyy-MM-dd").parse(str));
        return calendar;
    }

    /* renamed from: b */
    private Calendar m39561b() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(System.currentTimeMillis()));
        return calendar;
    }

    /* renamed from: c */
    private void m39558c() {
        PopupWindow popupWindow = this.f32325d;
        if (popupWindow == null || !popupWindow.isShowing()) {
            C8932e.m41311a(C9025c.C9064d.f29912a, C9025c.C9064d.f29913b, C9025c.C9064d.f29914c);
            this.f32324c.setBackgroundResource(C8607R.C8609drawable.date_select);
            View inflate = LayoutInflater.from(getActivity()).inflate(C8607R.C8611layout.pop_day_recommend, (ViewGroup) null);
            CalendarView calendarView = (CalendarView) inflate.findViewById(C8607R.C8610id.calendarView2);
            calendarView.setDisabledDays(this.f32332k);
            try {
                calendarView.setMinimumDate(m39563a("2020-1-1"));
            } catch (ParseException e) {
                e.printStackTrace();
            }
            calendarView.setMaximumDate(m39561b());
            try {
                calendarView.setDate(this.f32323b);
            } catch (OutOfDateRangeException e2) {
                e2.printStackTrace();
            }
            calendarView.setOnDayClickListener(new AbstractC3253i() { // from class: com.one.cucumber.ui.main.-$$Lambda$DayRecommendFragment$sderOhQUzUVjMltsPxcqVCmjqpk
                @Override // com.applandeo.materialcalendarview.p096b.AbstractC3253i
                public final void onDayClick(C3277q qVar) {
                    DayRecommendFragment.this.m39567a(qVar);
                }
            });
            this.f32325d = new PopupWindow(inflate, -1, -2, true);
            this.f32325d.showAsDropDown(this.f32322a);
            this.f32325d.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$DayRecommendFragment$TrhmatKHXUodv7qdY7NDmVyF7pg
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    DayRecommendFragment.this.m39555e();
                }
            });
            return;
        }
        this.f32325d.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39567a(C3277q qVar) {
        if (qVar.m61106c()) {
            this.f32323b = qVar.m61107b();
            m39569a();
        } else {
            C10650ay.m36467a(getString(C8607R.string.txt_today_empty));
        }
        this.f32325d.dismiss();
        TextView textView = this.f32324c;
        textView.setText(this.f32323b.get(5) + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m39555e() {
        this.f32324c.setBackgroundResource(C8607R.C8609drawable.date);
    }

    /* renamed from: d */
    private void m39556d() {
        this.f32326e.clear();
        this.f32330i.showLoadSuccess();
        this.f32328g.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f32327f = new C96651(C8607R.C8611layout.item_today_recommend, this.f32326e);
        this.f32328g.setAdapter(this.f32327f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.main.DayRecommendFragment$1 */
    /* loaded from: classes4.dex */
    public class C96651 extends BaseQuickAdapter<DayRecommendBean, BaseViewHolder> {
        C96651(int i, List list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, final DayRecommendBean dayRecommendBean) {
            baseViewHolder.setGone(C8607R.C8610id.iv_vip, dayRecommendBean.getVipFlag() == 1);
            baseViewHolder.setText(C8607R.C8610id.tv_title, dayRecommendBean.getRecommendDesc());
            int i = C8607R.C8610id.tv_num;
            baseViewHolder.setText(i, "NO." + (baseViewHolder.getAdapterPosition() + 1));
            baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_num, DayRecommendFragment.m39568a(baseViewHolder.getLayoutPosition()));
            List<DayRecommendBean.RelTagNameBean> relTagName = dayRecommendBean.getRelTagName();
            if (relTagName != null && relTagName.size() > 0) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < relTagName.size(); i2++) {
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE + relTagName.get(i2).getName() + ConstantUtils.PLACEHOLDER_STR_ONE);
                }
                int i3 = C8607R.C8610id.tv_tag;
                baseViewHolder.setText(i3, DayRecommendFragment.this.getString(C8607R.string.label) + sb.toString());
                baseViewHolder.setGone(C8607R.C8610id.tv_tag, true);
            }
            ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
            if (dayRecommendBean.getAllCovers() != null) {
                C8930b.m41335b(imageView, dayRecommendBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$DayRecommendFragment$1$vE3iBrZUDiWXkQBUWsNgfH3b1KA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DayRecommendFragment.C96651.this.m39552a(dayRecommendBean, view);
                    }
                });
                String format = new SimpleDateFormat("yyyy-MM-dd").format(DayRecommendFragment.this.f32323b.getTime());
                C8932e.m41311a(C9025c.C9064d.f29912a, C9025c.C9064d.f29915d, format, dayRecommendBean.getId() + C10724x.m35987d(dayRecommendBean.getMovName()));
            }
            baseViewHolder.setRating(C8607R.C8610id.rating_bar_movie, dayRecommendBean.getStoryNum() / 2.0f);
            baseViewHolder.setRating(C8607R.C8610id.rating_bar_face, dayRecommendBean.getFaceNum() / 2.0f);
            baseViewHolder.setRating(C8607R.C8610id.rating_bar_action, dayRecommendBean.getActionNum() / 2.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m39552a(DayRecommendBean dayRecommendBean, View view) {
            VideoPlayActivity.m37181a(this.mContext, dayRecommendBean.getMovId(), dayRecommendBean.getMovName(), dayRecommendBean.getAddress());
        }
    }

    /* renamed from: a */
    public static int m39568a(int i) {
        if (i == 0) {
            return C8607R.C8609drawable.ranked_no1_label;
        }
        if (i == 1) {
            return C8607R.C8609drawable.ranked_no2_label;
        }
        if (i == 2) {
            return C8607R.C8609drawable.ranked_no3_label;
        }
        return C8607R.C8609drawable.ranked_default_label;
    }

    /* renamed from: a */
    public void m39569a() {
        this.f32330i.showLoading();
        String format = new SimpleDateFormat("yyyy-MM-dd").format(this.f32323b.getTime());
        HashMap hashMap = new HashMap();
        hashMap.put("recommDate", format);
        C9314l.m40425a(this.mContext, C8915i.f29244cG, new TypeToken<HttpResult<ArrayList<RecommendBean>>>() { // from class: com.one.cucumber.ui.main.DayRecommendFragment.3
        }.getType(), (Map<String, Object>) hashMap, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<RecommendBean>>() { // from class: com.one.cucumber.ui.main.DayRecommendFragment.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<RecommendBean>> httpResult) {
                m39551c(httpResult);
            }

            /* renamed from: c */
            private void m39551c(HttpResult<ArrayList<RecommendBean>> httpResult) {
                DayRecommendFragment.this.f32329h.mo33355f();
                DayRecommendFragment.this.m39562a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                DayRecommendFragment.this.f32330i.showNetError();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<RecommendBean>> httpResult) {
                m39551c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                DayRecommendFragment.this.f32330i.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39562a(ArrayList<RecommendBean> arrayList) {
        if (arrayList == null || arrayList.size() == 0 || arrayList.get(0).getMovData() == null || arrayList.get(0).getMovData().size() == 0) {
            this.f32330i.showEmpty(C8607R.C8609drawable.interaction_page_history_empty_img, C8607R.string.txt_today_recommend_empty, C8607R.string.txt_today_recommend_choose_date);
            this.f32331j = true;
            return;
        }
        this.f32331j = false;
        this.f32330i.showLoadSuccess();
        this.f32326e = arrayList.get(0).getMovData();
        this.f32327f.setNewData(this.f32326e);
        m39559b(arrayList.get(0).getRecommData());
    }

    /* renamed from: b */
    private void m39559b(ArrayList<HasRecommend> arrayList) {
        if (!(arrayList == null || arrayList.size() == 0)) {
            for (int i = 0; i < arrayList.size(); i++) {
                HasRecommend hasRecommend = arrayList.get(i);
                if (hasRecommend.getHasRecomm() == 0) {
                    try {
                        this.f32332k.add(m39563a(hasRecommend.getDate()));
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
