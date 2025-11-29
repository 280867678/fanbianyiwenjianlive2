package com.niming.weipa.p298ui.feedback;

import android.app.Activity;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import cc.shinichi.library.ImagePreview;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.p303a.FeedbackReplyAdapter;
import com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener;
import com.niming.weipa.utils.L;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* renamed from: com.niming.weipa.ui.feedback.FeedbackReplyActivity */
/* loaded from: classes2.dex */
public class FeedbackReplyActivity extends BaseActivity {

    /* renamed from: c */
    public static final int f29657c = 111;

    /* renamed from: d */
    public static final int f29658d = 222;
    @BindView(R.id.clBottomContainer)
    ConstraintLayout clBottomContainer;
    @BindView(R.id.et_content)
    EditText etContent;

    /* renamed from: g */
    private FeedbackReplyAdapter f29663g;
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

    /* renamed from: a */
    boolean f29659a = true;

    /* renamed from: b */
    boolean f29660b = false;

    /* renamed from: e */
    AbsHttpCallback f29661e = new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.14
        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(Result result) {
            List list;
            if (result.isOk()) {
                if (FeedbackReplyActivity.this.f29660b) {
                    list = JSONUtil.m12168b(result.getData(), FeedBackModel.DataBean.class);
                } else {
                    list = JSONUtil.m12168b(result.getDataStr("data"), FeedBackModel.DataBean.class);
                }
                if (list != null) {
                    FeedbackReplyActivity.this.refreshLayout.mo5864O(list.size() == 20);
                    if (FeedbackReplyActivity.this.currentPage == 1) {
                        FeedbackReplyActivity.this.f29663g.addAll(FeedbackReplyActivity.this.m10747a(list));
                        FeedbackReplyActivity.this.recyclerView.scrollToPosition(FeedbackReplyActivity.this.f29663g.getItemCount() - 1);
                        if (!FeedbackReplyActivity.this.f29660b && FeedbackReplyActivity.this.f29659a) {
                            FeedbackReplyActivity feedbackReplyActivity = FeedbackReplyActivity.this;
                            feedbackReplyActivity.f29659a = false;
                            feedbackReplyActivity.m10739e();
                        }
                    } else {
                        FeedbackReplyActivity.this.f29663g.getData().addAll(0, list);
                        FeedbackReplyActivity.this.f29663g.notifyItemRangeInserted(0, list.size());
                        if (ObjectUtils.m30709a((Collection) list)) {
                            FeedbackReplyActivity.m10734g(FeedbackReplyActivity.this);
                        }
                    }
                    FeedbackReplyActivity.this.setStatusComplete();
                } else {
                    return;
                }
            } else if (FeedbackReplyActivity.this.currentPage == 1) {
                FeedbackReplyActivity.this.setStatusNetworkError();
            } else {
                FeedbackReplyActivity.this.setStatusComplete();
            }
            if (FeedbackReplyActivity.this.refreshLayout != null) {
                FeedbackReplyActivity.this.refreshLayout.mo5826q();
                FeedbackReplyActivity.this.refreshLayout.mo5828p();
            }
        }
    };

    /* renamed from: f */
    int f29662f = 100;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_feedback_reply;
    }

    /* renamed from: c */
    static /* synthetic */ int m10742c(FeedbackReplyActivity feedbackReplyActivity) {
        int i = feedbackReplyActivity.currentPage;
        feedbackReplyActivity.currentPage = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m10734g(FeedbackReplyActivity feedbackReplyActivity) {
        int i = feedbackReplyActivity.currentPage;
        feedbackReplyActivity.currentPage = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m10755a(Activity activity) {
        activity.startActivityForResult(new Intent(activity, FeedbackReplyActivity.class), 111);
    }

    /* renamed from: a */
    public static void m10754a(Activity activity, boolean z) {
        Intent intent = new Intent(activity, FeedbackReplyActivity.class);
        intent.putExtra("isNotice", z);
        activity.startActivityForResult(intent, 111);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(f29658d);
        finish();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f29660b = getIntent().getBooleanExtra("isNotice", false);
        m10756a();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        linearLayoutManager.setStackFromEnd(!this.f29660b);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.f29663g = new FeedbackReplyAdapter(this.activity);
        this.f29663g.m10723a(new FeedbackChatItemListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.1
            @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener
            /* renamed from: a */
            public void mo10696a(View view, String str, int i) {
                if (TextUtils.isEmpty(str)) {
                    ToastUtils.m30055a("图片不存在呢");
                } else {
                    ImagePreview.m34297a().m34293a(FeedbackReplyActivity.this.activity).m34296a(0).m34287a(str).m34274d(true).m34285a(false).m34275d(CropImageView.f35066b).m34249x();
                }
            }
        });
        this.f29663g.m10725a(new FeedbackReplyAdapter.AbstractC5427a() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.7
            @Override // com.niming.weipa.p298ui.feedback.p303a.FeedbackReplyAdapter.AbstractC5427a
            /* renamed from: a */
            public void mo10721a(FeedbackReplyBotModel feedbackReplyBotModel) {
                FeedBackModel.DataBean dataBean = new FeedBackModel.DataBean();
                dataBean.setType(1);
                dataBean.setTime("");
                dataBean.setRid("");
                dataBean.setAvatar(FeedbackReplyActivity.this.getUserInfo2().getAvatar());
                dataBean.setContent(feedbackReplyBotModel.getTitle());
                FeedbackReplyActivity.this.f29663g.add(dataBean);
                FeedBackModel.DataBean dataBean2 = new FeedBackModel.DataBean();
                dataBean2.setType(1);
                dataBean2.setTime("");
                dataBean2.setRid("0");
                dataBean2.setAvatar("");
                dataBean2.setContent(feedbackReplyBotModel.getContent());
                FeedbackReplyActivity.this.f29663g.add(dataBean2);
                FeedbackReplyActivity.this.recyclerView.scrollToPosition(FeedbackReplyActivity.this.f29663g.getItemCount() - 1);
            }
        });
        this.recyclerView.setAdapter(this.f29663g);
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.8
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                FeedbackReplyActivity.m10742c(FeedbackReplyActivity.this);
                FeedbackReplyActivity.this.m10741d();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.9
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                FeedbackReplyActivity.this.currentPage = 1;
                FeedbackReplyActivity.this.m10741d();
            }
        });
        setStatusLoading(this.llContent);
        m10741d();
        this.etContent.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.10
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return textView.getId() == R.id.tv_send;
            }
        });
        this.etContent.setOnKeyListener(new View.OnKeyListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.11
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                return view.getId() == R.id.tv_send;
            }
        });
    }

    /* renamed from: a */
    private void m10756a() {
        if (this.f29660b) {
            this.clBottomContainer.setVisibility(8);
            this.titleView.setTitle("平台通知");
            this.titleView.getBackLayout().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FeedbackReplyActivity.this.onBackPressed();
                }
            });
            return;
        }
        this.clBottomContainer.setVisibility(0);
        this.titleView.setTitle("客服中心");
        this.titleView.getBackLayout().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FeedbackReplyActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        this.currentPage = 1;
        setStatusLoading(this.llContent);
        m10741d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        KeyboardUtils.m30787b(this.etContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<FeedBackModel.DataBean> m10747a(List<FeedBackModel.DataBean> list) {
        ArrayList arrayList = new ArrayList();
        for (FeedBackModel.DataBean dataBean : list) {
            if (this.f29660b) {
                dataBean.setType(4);
                dataBean.setRid("0");
            }
            if (!this.f29663g.getData().contains(dataBean)) {
                arrayList.add(dataBean);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private void m10746b() {
        HttpHelper2.m11293a().m11200h(this.currentPage, this.f29661e);
    }

    /* renamed from: c */
    private void m10743c() {
        HttpHelper2.m11293a().m11207g(this.currentPage, this.f29661e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m10741d() {
        if (this.f29660b) {
            m10746b();
        } else {
            m10743c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10739e() {
        HttpHelper2.m11293a().m11193i(new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.2
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                List<FeedbackReplyBotModel> b = JSONUtil.m12168b(result.getData(), FeedbackReplyBotModel.class);
                FeedBackModel.DataBean dataBean = new FeedBackModel.DataBean();
                dataBean.setType(3);
                dataBean.setBootModel(b);
                FeedbackReplyActivity.this.f29663g.add(dataBean);
                FeedbackReplyActivity.this.recyclerView.scrollToPosition(FeedbackReplyActivity.this.f29663g.getItemCount() - 1);
            }

            @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    private void m10748a(String str) {
        ImagePreview.m34297a().m34293a(this.activity).m34296a(0).m34287a(str).m34274d(true).m34285a(false).m34275d(CropImageView.f35066b).m34249x();
    }

    @OnClick({R.id.iv_photo, R.id.tv_send})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_photo) {
            m10737f();
        } else if (id == R.id.tv_send) {
            m10735g();
        }
    }

    /* renamed from: f */
    private void m10737f() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
        boxingConfig.m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
        Boxing.m31905a(boxingConfig).m31914a(this.activity, BoxingActivity.class).m31918a(this.activity, this.f29662f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == this.f29662f) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a)) {
                m10753a(a.get(0));
            }
        }
    }

    /* renamed from: a */
    private void m10753a(BaseMedia baseMedia) {
        showDialog("上传图片中");
        String str = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str);
        Luban.m480a(this).m462a(baseMedia.getPath()).m453b(100).m452b(str).m460a(new CompressionPredicate() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.4
            @Override // top.zibin.luban.CompressionPredicate
            /* renamed from: a */
            public boolean mo484a(String str2) {
                return !TextUtils.isEmpty(str2) && !str2.toLowerCase().endsWith(".gif");
            }
        }).m457a(new OnCompressListener() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.3
            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo441a() {
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo440a(File file) {
                HttpHelper2.m11293a().m11275a(file, "feedback", new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.3.1
                    @Override // com.niming.weipa.p296d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            FeedbackReplyActivity.this.m10744b(result.getResultStr("file_path"));
                            return;
                        }
                        ToastUtils.m30055a(result.getMessage());
                        FeedbackReplyActivity.this.dismissDialog();
                    }
                });
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo439a(Throwable th) {
                L.m6439a("niming", "===压缩失败" + th.getLocalizedMessage());
            }
        }).m466a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10744b(String str) {
        if (!TextUtils.isEmpty(str)) {
            showDialog("发送消息中");
            HttpHelper2.m11293a().m11182l(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.5
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FeedbackReplyActivity.this.f29663g.add((FeedBackModel.DataBean) JSONUtil.m12169a(result.getData(), FeedBackModel.DataBean.class));
                        FeedbackReplyActivity.this.recyclerView.scrollToPosition(FeedbackReplyActivity.this.f29663g.getItemCount() - 1);
                    }
                    FeedbackReplyActivity.this.dismissDialog();
                }
            });
        }
    }

    /* renamed from: g */
    private void m10735g() {
        String obj = this.etContent.getText().toString();
        KeyboardUtils.m30793a(this.etContent);
        if (!TextUtils.isEmpty(obj)) {
            HttpHelper2.m11293a().m11185k(obj, new AbsHttpCallback() { // from class: com.niming.weipa.ui.feedback.FeedbackReplyActivity.6
                @Override // com.niming.weipa.p296d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        FeedbackReplyActivity.this.f29663g.add((FeedBackModel.DataBean) JSONUtil.m12169a(result.getData(), FeedBackModel.DataBean.class));
                        FeedbackReplyActivity.this.recyclerView.scrollToPosition(FeedbackReplyActivity.this.f29663g.getItemCount() - 1);
                        FeedbackReplyActivity.this.etContent.setText("");
                    }
                }
            });
        }
    }
}
