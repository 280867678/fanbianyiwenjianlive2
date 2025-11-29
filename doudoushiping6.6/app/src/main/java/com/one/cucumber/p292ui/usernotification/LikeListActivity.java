package com.one.cucumber.p292ui.usernotification;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.notification.UpBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.GridItemDecoration;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.usernotification.LikeListActivity */
/* loaded from: classes4.dex */
public class LikeListActivity extends BackBaseActivity {

    /* renamed from: d */
    private SmartRefreshLayout f34274d;

    /* renamed from: e */
    private RecyclerView f34275e;

    /* renamed from: g */
    private int f34277g;

    /* renamed from: i */
    private Gloading.Holder f34279i;

    /* renamed from: j */
    private BaseQuickAdapter<UpBean, BaseViewHolder> f34280j;

    /* renamed from: k */
    private ArrayList<UpBean> f34281k;

    /* renamed from: f */
    private int f34276f = 1;

    /* renamed from: h */
    private int f34278h = 10;

    /* renamed from: a */
    public static void m37890a(Context context) {
        if (C10537c.m36867b(context)) {
            context.startActivity(new Intent(context, LikeListActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f34279i = Gloading.inject(this.f34274d).withRetry(new Runnable() { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.1
            @Override // java.lang.Runnable
            public void run() {
                C10680c.m36261w();
                LikeListActivity.this.m37883c();
            }
        });
        this.f34279i.showLoading();
        this.f34274d.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.2
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        LikeListActivity.this.m37881d();
                    }
                }, 500L);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        LikeListActivity.this.m37883c();
                    }
                }, 500L);
            }
        });
        m37879e();
        m37883c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37883c() {
        this.f34276f = 1;
        m37877f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m37881d() {
        this.f34276f++;
        m37877f();
    }

    /* renamed from: e */
    private void m37879e() {
        this.f34281k = new ArrayList<>();
        this.f34275e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f34280j = new BaseQuickAdapter<UpBean, BaseViewHolder>(C8607R.C8611layout.item_like, this.f34281k) { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, final UpBean upBean) {
                ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_hiv_headead);
                C8930b.m41342a(imageView, upBean.getIcon());
                C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), upBean.getAllCovers().getHorizontal_small());
                baseViewHolder.setText(C8607R.C8610id.tv_name, upBean.getAliasName());
                baseViewHolder.setText(C8607R.C8610id.tv_time, LikeListActivity.this.getString(C8607R.string.txt_notification_likes, new Object[]{upBean.getCreateTime()}));
                baseViewHolder.setVisible(C8607R.C8610id.tv_author, upBean.isHasAuthor());
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.3.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8932e.m41311a("通知", C9025c.C9102z.C9113k.f30179k, C9025c.C9102z.C9113k.f30179k);
                        UserSpaceActivity.m38661a(LikeListActivity.this, upBean.getInviteCode(), C9025c.C9052b.C9055c.f29874d);
                    }
                });
            }
        };
        this.f34280j.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.usernotification.-$$Lambda$LikeListActivity$XuwRbU36rkMfWWvzh8cz5EziL20
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LikeListActivity.this.m37889a(baseQuickAdapter, view, i);
            }
        });
        this.f34275e.setAdapter(this.f34280j);
        this.f34275e.addItemDecoration(new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dimen_10).m35329c(C8607R.dimen.dp_0).m35333a(C8607R.color.line).m35332a(true).m35335a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37889a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C8932e.m41311a("通知", "粉丝列表进入个人主页", "粉丝列表进入个人主页");
        UpBean upBean = this.f34281k.get(i);
        int type = upBean.getType();
        if (type == 1) {
            VideoPlayActivity.m37181a(this.mContext, upBean.getMovId(), upBean.getAliasName(), upBean.getAddress());
        } else if (type == 2) {
            ArrayList arrayList = new ArrayList();
            MyVideoBean myVideoBean = new MyVideoBean();
            myVideoBean.setUploadIcon(upBean.getIcon());
            myVideoBean.setUploadInviteCode(upBean.getInviteCode());
            myVideoBean.setUploadName(upBean.getAliasName());
            myVideoBean.setState(0);
            myVideoBean.setAddress(upBean.getAddress());
            myVideoBean.setMovName(upBean.getMovName());
            myVideoBean.setCover(upBean.getAllCovers().getVertical_large());
            myVideoBean.setFavorCnt(0);
            myVideoBean.setHasFavor(false);
            myVideoBean.setCommentCnt(0);
            myVideoBean.setMovDesc(upBean.getMovDesc());
            myVideoBean.setMovId(upBean.getMovId());
            myVideoBean.setTag(upBean.getTag());
            arrayList.add(myVideoBean);
            ShortVideoSecondLevelActivity.m37396a(this.mContext, upBean.getInviteCode(), arrayList, 0, false, 1, myVideoBean);
        } else if (type == 3) {
            SquareDetailActivity.m38010a(this.mContext, upBean.getMovId());
        }
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.favor;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_fans_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34274d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f34275e = (RecyclerView) findViewById(C8607R.C8610id.recyclerview);
    }

    /* renamed from: f */
    private void m37877f() {
        C8940b.m41304b(C8915i.f29330dn, UpBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f34276f)).m41250a(RequestParams.PAGE_SIZE, Integer.valueOf(this.f34278h)).m41253a(new RequestCallback<UpBean>() { // from class: com.one.cucumber.ui.usernotification.LikeListActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UpBean> baseModel2, boolean z) {
                LikeListActivity.this.f34277g = baseModel2.pageCount;
                LikeListActivity.this.f34274d.mo33363d();
                LikeListActivity.this.f34274d.mo33366c();
                if (LikeListActivity.this.f34276f == LikeListActivity.this.f34277g) {
                    LikeListActivity.this.f34274d.mo33355f();
                    LikeListActivity.this.f34274d.mo33328t(true);
                }
                LikeListActivity.this.m37885a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<UpBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                LikeListActivity.this.f34279i.showLoadFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m37885a(ArrayList<UpBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            if (this.f34276f == 1) {
                this.f34280j.getData().clear();
            }
            this.f34280j.addData(arrayList);
            this.f34279i.showLoadSuccess();
        } else if (this.f34276f == 1) {
            this.f34279i.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.txt_no_like);
            this.f34274d.mo33328t(false);
            this.f34274d.mo33368b(false);
        }
    }
}
