package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.p416ut.device.AidConstants;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.BrowedBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p432g.RefreshHandler;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.ViewHolder;
import com.zhihu.matisse.internal.loader.AlbumLoader;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* loaded from: classes2.dex */
public class MyVisitorActivity extends BaseActivity {
    private AbsRecycleAdapter adapter;
    private PageRequester<BrowedBean> pageRequester;
    @BindView
    SmartRefreshLayout refreshLayout;

    public static void start(Context context, int i) {
        Intent intent = new Intent(context, MyVisitorActivity.class);
        intent.putExtra(AlbumLoader.COLUMN_COUNT, i);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_visitor);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.my_visitor);
        initRecycleView();
        this.pageRequester = new PageRequester<BrowedBean>() { // from class: com.wasai.apk.activity.MyVisitorActivity.1
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<BrowedBean> list, boolean z) {
                if (list.size() == 10) {
                    list.remove(list.size() - 1);
                }
                list.add(0, new BrowedBean());
                MyVisitorActivity.this.adapter.m3499a(list, z);
            }
        };
        this.pageRequester.m4016b(ChatApi.f21927cq);
        this.pageRequester.m4024a(new PageRequester.C6006a() { // from class: com.wasai.apk.activity.MyVisitorActivity.2
            @Override // com.wasai.apk.p432g.PageRequester.C6006a, com.wasai.apk.p432g.PageRequester.AbstractC6007b
            /* renamed from: a */
            public void mo4009a() {
                if (MyVisitorActivity.this.refreshLayout != null) {
                    MyVisitorActivity.this.refreshLayout.mo6523o();
                }
            }
        });
        this.refreshLayout.m6564a((OnRefreshListener) new RefreshHandler(this.pageRequester) { // from class: com.wasai.apk.activity.MyVisitorActivity.3
        });
        this.pageRequester.m4030a();
        this.refreshLayout.mo6527i(false);
    }

    private void initRecycleView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        recyclerView.getItemAnimator().m22758a(0L);
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        gridLayoutManager.m22807a(new GridLayoutManager.AbstractC0635c() { // from class: com.wasai.apk.activity.MyVisitorActivity.4
            @Override // android.support.p036v7.widget.GridLayoutManager.AbstractC0635c
            /* renamed from: a */
            public int mo4150a(int i) {
                if (i == 0) {
                    return gridLayoutManager.m22800b();
                }
                return 1;
            }
        });
        recyclerView.setLayoutManager(gridLayoutManager);
        AbsRecycleAdapter aVar = new AbsRecycleAdapter(new AbsRecycleAdapter.C6129a(R.layout.item_visitor, BrowedBean.class)) { // from class: com.wasai.apk.activity.MyVisitorActivity.5

            /* renamed from: a */
            int f20755a = Color.parseColor("#F5D037");

            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3501a(ViewHolder hVar, Object obj) {
                BrowedBean browedBean = (BrowedBean) obj;
                TextView textView = (TextView) hVar.m3470a(R.id.text_tv);
                textView.setTextColor(MyVisitorActivity.this.getResources().getColor(R.color.gray_868686));
                if (hVar.m3471a() == 0) {
                    textView.setTextColor(MyVisitorActivity.this.getResources().getColor(R.color.black));
                    String str = MyVisitorActivity.this.getIntent().getIntExtra(AlbumLoader.COLUMN_COUNT, 0) + "";
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(MyVisitorActivity.this.getString(R.string.visitor_count), str));
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f20755a), 0, str.length(), 17);
                    textView.setText(spannableStringBuilder);
                    ImageLoadHelper.m4391b(MyVisitorActivity.this, AppManager.m4489h().m4491f().headUrl, (ImageView) hVar.m3470a(R.id.head_iv), 200, 200);
                    return;
                }
                textView.setText(TimeUtil.m3824c(browedBean.t_create_time * 1000));
                Glide.m11477a((FragmentActivity) MyVisitorActivity.this.mContext).m11132a(browedBean.t_handImg).m11406a((int) R.drawable.default_head_img).m11385c(200, 200).m11158a((TransitionOptions) DrawableTransitionOptions.m10574a((int) AidConstants.EVENT_REQUEST_STARTED)).m11391a(new CenterCrop(), new BlurTransformation(25, 2), new GlideCircleTransform(MyVisitorActivity.this.mContext)).m11167a((ImageView) hVar.m3470a(R.id.head_iv));
            }
        };
        this.adapter = aVar;
        recyclerView.setAdapter(aVar);
    }

    @OnClick
    public void onClick(View view) {
        VipCenterActivity.start(this, true);
        finish();
    }
}
