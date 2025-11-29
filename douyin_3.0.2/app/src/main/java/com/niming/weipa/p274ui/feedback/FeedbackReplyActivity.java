package com.niming.weipa.p274ui.feedback;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import cc.shinichi.library.ImagePreview;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p130ui.BoxingActivity;
import com.blankj.utilcode.util.C1681ah;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.model.Feedback;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.feedback.p277a.FeedbackReplyAdapter;
import com.niming.weipa.p274ui.feedback.widget.FeedbackChatItemListener;
import com.niming.weipa.utils.L;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* renamed from: com.niming.weipa.ui.feedback.FeedbackReplyActivity */
/* loaded from: classes2.dex */
public class FeedbackReplyActivity extends BaseActivity {

    /* renamed from: a */
    int f27290a = 0;

    /* renamed from: b */
    int f27291b = 100;

    /* renamed from: c */
    private FeedbackReplyAdapter f27292c;
    @BindView(R.id.et_content)
    EditText etContent;
    @BindView(R.id.iv_photo)
    ImageView ivPhoto;
    @BindView(R.id.ll_content)
    LinearLayout llContent;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_send)
    TextView tvSend;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_feedback_reply;
    }

    /* renamed from: b */
    static /* synthetic */ int m8577b(FeedbackReplyActivity feedbackReplyActivity) {
        int i = feedbackReplyActivity.currentPage;
        feedbackReplyActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: f */
    static /* synthetic */ int m8571f(FeedbackReplyActivity feedbackReplyActivity) {
        int i = feedbackReplyActivity.currentPage;
        feedbackReplyActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m8584a(Context context, Feedback feedback) {
        Intent intent = new Intent(context, FeedbackReplyActivity.class);
        intent.putExtra("feedback", feedback);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m8585a(Context context) {
        context.startActivity(new Intent(context, FeedbackReplyActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "客服回復");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        linearLayoutManager.mo33076a(true);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.f27292c = new FeedbackReplyAdapter(this.activity);
        this.f27292c.m8558a(new FeedbackChatItemListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.1
            @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackChatItemListener
            /* renamed from: a */
            public void mo8546a(View view, String str, int i) {
                ImagePreview.m30440a().m30436a(FeedbackReplyActivity.this.activity).m30439a(0).m30430a(str).m30417d(true).m30428a(false).m30418d(CropImageView.f31440b).m30392x();
            }
        });
        this.recyclerView.setAdapter(this.f27292c);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                FeedbackReplyActivity.m8577b(FeedbackReplyActivity.this);
                FeedbackReplyActivity.this.m8586a();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.4
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                FeedbackReplyActivity.this.currentPage = 1;
                FeedbackReplyActivity.this.m8586a();
            }
        });
        setStatusLoading(this.llContent);
        m8586a();
        this.etContent.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.5
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return textView.getId() == R.id.tv_send;
            }
        });
        this.etContent.setOnKeyListener(new View.OnKeyListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.6
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                return view.getId() == R.id.tv_send;
            }
        });
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        this.currentPage = 1;
        setStatusLoading(this.llContent);
        m8586a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        KeyboardUtils.m27121b(this.etContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8586a() {
        HttpHelper2.m8877a().m8850c(this.currentPage, new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.7
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getDataStr("data"), FeedBackModel.DataBean.class);
                    if (FeedbackReplyActivity.this.currentPage == 1) {
                        Collections.reverse(b);
                        FeedbackReplyActivity.this.f27292c.replaceAll(b);
                        FeedbackReplyActivity.this.recyclerView.m32926e(FeedbackReplyActivity.this.f27292c.getCount());
                    } else {
                        Collections.reverse(b);
                        FeedbackReplyActivity.this.f27292c.getData().addAll(0, b);
                        FeedbackReplyActivity.this.f27292c.notifyItemRangeInserted(0, b.size());
                        if (ObjectUtils.m27083a((Collection) b)) {
                            FeedbackReplyActivity.m8571f(FeedbackReplyActivity.this);
                        }
                    }
                    FeedbackReplyActivity.this.setStatusComplete();
                } else if (FeedbackReplyActivity.this.currentPage == 1) {
                    FeedbackReplyActivity.this.setStatusNetworkError();
                } else {
                    FeedbackReplyActivity.this.setStatusComplete();
                }
                if (FeedbackReplyActivity.this.refreshLayout != null) {
                    FeedbackReplyActivity.this.refreshLayout.mo5905q();
                    FeedbackReplyActivity.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    /* renamed from: a */
    private void m8579a(String str) {
        ImagePreview.m30440a().m30436a(this.activity).m30439a(0).m30430a(str).m30417d(true).m30428a(false).m30418d(CropImageView.f31440b).m30392x();
    }

    @OnClick({R.id.iv_photo, R.id.tv_send})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_photo) {
            m8578b();
        } else if (id == R.id.tv_send) {
            m8575c();
        }
    }

    /* renamed from: b */
    private void m8578b() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
        boxingConfig.m27984e(R.drawable.icon_img_placeholder).m27978h(R.drawable.icon_img_placeholder);
        Boxing.m28055a(boxingConfig).m28064a(this.activity, BoxingActivity.class).m28068a(this.activity, this.f27291b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == this.f27291b) {
            ArrayList<BaseMedia> a = Boxing.m28060a(intent);
            if (!ObjectUtils.m27083a((Collection) a)) {
                m8583a(a.get(0));
            }
        }
    }

    /* renamed from: a */
    private void m8583a(BaseMedia baseMedia) {
        showDialog("上传图片中");
        String str = C1681ah.m27033w() + File.separator + "compress";
        FileUtils.m25797e(str);
        Luban.m480a(this).m462a(baseMedia.m27944d()).m453b(100).m452b(str).m460a(new CompressionPredicate() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.9
            @Override // top.zibin.luban.CompressionPredicate
            /* renamed from: a */
            public boolean mo484a(String str2) {
                return !TextUtils.isEmpty(str2) && !str2.toLowerCase().endsWith(".gif");
            }
        }).m457a(new OnCompressListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.8
            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo441a() {
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo440a(File file) {
                HttpHelper2.m8877a().m8870a(file, "feedback", new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.8.1
                    @Override // com.niming.weipa.p272d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            FeedbackReplyActivity.this.m8576b(result.getResultStr("file_path"));
                            return;
                        }
                        ToastUtils.m26597a(result.getMessage());
                        FeedbackReplyActivity.this.dismissDialog();
                    }
                });
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo439a(Throwable th) {
                L.m6387a("niming", "===压缩失败" + th.getLocalizedMessage());
            }
        }).m466a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8576b(String str) {
        if (!TextUtils.isEmpty(str)) {
            showDialog("发送消息中");
            HttpHelper2.m8877a().m8821i(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.10
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FeedbackReplyActivity.this.f27292c.add((FeedBackModel.DataBean) JSONUtil.m9779a(result.getData(), FeedBackModel.DataBean.class));
                        FeedbackReplyActivity.this.recyclerView.m32926e(FeedbackReplyActivity.this.f27292c.getItemCount() - 1);
                    }
                    FeedbackReplyActivity.this.dismissDialog();
                }
            });
        }
    }

    /* renamed from: c */
    private void m8575c() {
        String obj = this.etContent.getText().toString();
        KeyboardUtils.m27126a(this.etContent);
        if (!TextUtils.isEmpty(obj)) {
            HttpHelper2.m8877a().m8824h(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.2
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FeedbackReplyActivity.this.f27292c.add((FeedBackModel.DataBean) JSONUtil.m9779a(result.getData(), FeedBackModel.DataBean.class));
                        FeedbackReplyActivity.this.recyclerView.m32926e(FeedbackReplyActivity.this.f27292c.getItemCount() - 1);
                        FeedbackReplyActivity.this.etContent.setText("");
                    }
                }
            });
        }
    }
}
