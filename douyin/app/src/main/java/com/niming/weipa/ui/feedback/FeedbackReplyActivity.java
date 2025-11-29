package com.niming.weipa.ui.feedback;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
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
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.l0;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.niming.weipa.ui.feedback.a.c;
import com.niming.weipa.utils.u;
import com.wechat.zeroone_twenty_five_0125.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class FeedbackReplyActivity extends BaseActivity {
    public static final String v0 = "normal";
    public static final String w0 = "game";
    public static final String x0 = "notice";
    public static final int y0 = 111;
    public static final int z0 = 222;
    @BindView(R.id.clBottomContainer)
    ConstraintLayout clBottomContainer;
    @BindView(R.id.et_content)
    EditText etContent;
    @BindView(R.id.iv_photo)
    ImageView ivPhoto;
    @BindView(R.id.ll_content)
    LinearLayout llContent;
    private com.niming.weipa.ui.feedback.a.c p0;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tv_send)
    TextView tvSend;
    boolean o0 = true;
    com.niming.weipa.e.a q0 = new f();
    com.niming.weipa.e.a r0 = new g();
    private String s0 = v0;
    com.niming.weipa.e.a t0 = new h();
    int u0 = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackReplyActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackReplyActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            List<FeedbackReplyBotModel> a2 = com.niming.framework.b.g.a(result.getData(), FeedbackReplyBotModel.class);
            FeedBackModel.DataBean dataBean = new FeedBackModel.DataBean();
            dataBean.setType(3);
            dataBean.setBootModel(a2);
            FeedbackReplyActivity.this.p0.add(dataBean);
            FeedbackReplyActivity feedbackReplyActivity = FeedbackReplyActivity.this;
            feedbackReplyActivity.recyclerView.scrollToPosition(feedbackReplyActivity.p0.getItemCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements top.zibin.luban.g {

        /* loaded from: classes2.dex */
        class a extends com.niming.weipa.e.a {
            a() {
            }

            @Override // com.niming.weipa.e.a
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    FeedbackReplyActivity.this.c(result.getResultStr("file_path"));
                    return;
                }
                ToastUtils.d(result.getMessage());
                FeedbackReplyActivity.this.dismissDialog();
            }
        }

        d() {
        }

        @Override // top.zibin.luban.g
        public void a(File file) {
            com.niming.weipa.e.c.b().a(file, "feedback", (com.niming.weipa.e.a) new a());
        }

        @Override // top.zibin.luban.g
        public void onStart() {
        }

        @Override // top.zibin.luban.g
        public void a(Throwable th) {
            u.a("niming", "===压缩失败" + th.getLocalizedMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements top.zibin.luban.c {
        e() {
        }

        @Override // top.zibin.luban.c
        public boolean a(String str) {
            return !TextUtils.isEmpty(str) && !str.toLowerCase().endsWith(".gif");
        }
    }

    /* loaded from: classes2.dex */
    class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                FeedbackReplyActivity.this.p0.add((FeedBackModel.DataBean) com.niming.framework.b.g.b(result.getData(), FeedBackModel.DataBean.class));
                FeedbackReplyActivity feedbackReplyActivity = FeedbackReplyActivity.this;
                feedbackReplyActivity.recyclerView.scrollToPosition(feedbackReplyActivity.p0.getItemCount() - 1);
            }
            FeedbackReplyActivity.this.dismissDialog();
        }
    }

    /* loaded from: classes2.dex */
    class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                FeedbackReplyActivity.this.p0.add((FeedBackModel.DataBean) com.niming.framework.b.g.b(result.getData(), FeedBackModel.DataBean.class));
                FeedbackReplyActivity feedbackReplyActivity = FeedbackReplyActivity.this;
                feedbackReplyActivity.recyclerView.scrollToPosition(feedbackReplyActivity.p0.getItemCount() - 1);
                FeedbackReplyActivity.this.etContent.setText("");
            }
        }
    }

    /* loaded from: classes2.dex */
    class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = FeedbackReplyActivity.this.s0.equals(FeedbackReplyActivity.x0) ? com.niming.framework.b.g.a(result.getData(), FeedBackModel.DataBean.class) : com.niming.framework.b.g.a(result.getDataStr("data"), FeedBackModel.DataBean.class);
                if (a2 != null) {
                    FeedbackReplyActivity.this.refreshLayout.h(a2.size() == 20);
                    if (((BaseActivity) FeedbackReplyActivity.this).currentPage == 1) {
                        FeedbackReplyActivity.this.p0.addAll(FeedbackReplyActivity.this.c(a2));
                        FeedbackReplyActivity feedbackReplyActivity = FeedbackReplyActivity.this;
                        feedbackReplyActivity.recyclerView.scrollToPosition(feedbackReplyActivity.p0.getItemCount() - 1);
                        if (FeedbackReplyActivity.this.s0.equals(FeedbackReplyActivity.v0)) {
                            FeedbackReplyActivity feedbackReplyActivity2 = FeedbackReplyActivity.this;
                            if (feedbackReplyActivity2.o0) {
                                feedbackReplyActivity2.o0 = false;
                                feedbackReplyActivity2.c();
                            }
                        }
                    } else {
                        FeedbackReplyActivity.this.p0.getData().addAll(0, a2);
                        FeedbackReplyActivity.this.p0.notifyItemRangeInserted(0, a2.size());
                        if (k0.a((Collection) a2)) {
                            FeedbackReplyActivity.e(FeedbackReplyActivity.this);
                        }
                    }
                    FeedbackReplyActivity.this.setStatusComplete();
                } else {
                    return;
                }
            } else if (((BaseActivity) FeedbackReplyActivity.this).currentPage == 1) {
                FeedbackReplyActivity.this.setStatusNetworkError();
            } else {
                FeedbackReplyActivity.this.setStatusComplete();
            }
            XRefreshLayout xRefreshLayout = FeedbackReplyActivity.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                FeedbackReplyActivity.this.refreshLayout.b();
            }
        }
    }

    /* loaded from: classes2.dex */
    class i implements com.niming.weipa.ui.feedback.widget.a {
        i() {
        }

        @Override // com.niming.weipa.ui.feedback.widget.a
        public void a(View view, String str, int i) {
            if (TextUtils.isEmpty(str)) {
                ToastUtils.d("图片不存在呢");
            } else {
                ImagePreview.x().a(((com.niming.framework.base.BaseActivity) FeedbackReplyActivity.this).activity).e(0).b(str).b(true).d(false).g(CropImageView.U0).w();
            }
        }
    }

    /* loaded from: classes2.dex */
    class j implements c.d {
        j() {
        }

        @Override // com.niming.weipa.ui.feedback.a.c.d
        public void a(FeedbackReplyBotModel feedbackReplyBotModel) {
            FeedBackModel.DataBean dataBean = new FeedBackModel.DataBean();
            dataBean.setType(1);
            dataBean.setTime("");
            dataBean.setRid("");
            dataBean.setAvatar(FeedbackReplyActivity.this.getUserInfo2().getAvatar());
            dataBean.setContent(feedbackReplyBotModel.getTitle());
            FeedbackReplyActivity.this.p0.add(dataBean);
            FeedBackModel.DataBean dataBean2 = new FeedBackModel.DataBean();
            dataBean2.setType(1);
            dataBean2.setTime("");
            dataBean2.setRid("0");
            dataBean2.setAvatar("");
            dataBean2.setContent(feedbackReplyBotModel.getContent());
            FeedbackReplyActivity.this.p0.add(dataBean2);
            FeedbackReplyActivity feedbackReplyActivity = FeedbackReplyActivity.this;
            feedbackReplyActivity.recyclerView.scrollToPosition(feedbackReplyActivity.p0.getItemCount() - 1);
        }
    }

    /* loaded from: classes2.dex */
    class k implements com.scwang.smartrefresh.layout.c.d {
        k() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NonNull com.scwang.smartrefresh.layout.b.j jVar) {
            FeedbackReplyActivity.h(FeedbackReplyActivity.this);
            FeedbackReplyActivity.this.h();
        }
    }

    /* loaded from: classes2.dex */
    class l implements com.scwang.smartrefresh.layout.c.b {
        l() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(@NonNull com.scwang.smartrefresh.layout.b.j jVar) {
            ((BaseActivity) FeedbackReplyActivity.this).currentPage = 1;
            FeedbackReplyActivity.this.h();
        }
    }

    /* loaded from: classes2.dex */
    class m implements TextView.OnEditorActionListener {
        m() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return textView.getId() == R.id.tv_send;
        }
    }

    /* loaded from: classes2.dex */
    class n implements View.OnKeyListener {
        n() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            return view.getId() == R.id.tv_send;
        }
    }

    static /* synthetic */ int e(FeedbackReplyActivity feedbackReplyActivity) {
        int i2 = ((BaseActivity) feedbackReplyActivity).currentPage;
        ((BaseActivity) feedbackReplyActivity).currentPage = i2 - 1;
        return i2;
    }

    static /* synthetic */ int h(FeedbackReplyActivity feedbackReplyActivity) {
        int i2 = ((BaseActivity) feedbackReplyActivity).currentPage;
        ((BaseActivity) feedbackReplyActivity).currentPage = i2 + 1;
        return i2;
    }

    private void j() {
        com.niming.weipa.e.c.b().o(((BaseActivity) this).currentPage, this.t0);
    }

    private void k() {
        String obj = this.etContent.getText().toString();
        KeyboardUtils.b(this.etContent);
        if (!TextUtils.isEmpty(obj)) {
            if (this.s0.equals(w0)) {
                com.niming.weipa.e.c.b().f(obj, this.r0);
            } else if (this.s0.equals(v0)) {
                com.niming.weipa.e.c.b().d(obj, this.r0);
            }
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int[] iArr = {0, 0};
        this.tvSend.getLocationInWindow(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int height = this.tvSend.getHeight() + i3;
        int width = this.tvSend.getWidth() + i2;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (x <= i2 || x >= width || y <= i3 || y >= height) {
            a(motionEvent);
            return false;
        } else if (getWindow().superDispatchTouchEvent(motionEvent)) {
            return true;
        } else {
            return onTouchEvent(motionEvent);
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_feedback_reply;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.s0 = getIntent().getStringExtra("feedbackType");
        i();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        if (this.s0 != x0) {
            linearLayoutManager.setStackFromEnd(true);
        }
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.p0 = new com.niming.weipa.ui.feedback.a.c(this.activity);
        this.p0.a(new i());
        this.p0.a(new j());
        this.recyclerView.setAdapter(this.p0);
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.d) new k());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new l());
        setStatusLoading(this.llContent);
        h();
        this.etContent.setOnEditorActionListener(new m());
        this.etContent.setOnKeyListener(new n());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == this.u0) {
            ArrayList<BaseMedia> a2 = com.bilibili.boxing.b.a(intent);
            if (!k0.a((Collection) a2)) {
                a(a2.get(0));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(z0);
        finish();
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(View view) {
        ((BaseActivity) this).currentPage = 1;
        setStatusLoading(this.llContent);
        h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        KeyboardUtils.a(this.etContent);
    }

    @OnClick({R.id.iv_photo, R.id.tv_send})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_photo) {
            b();
        } else if (id == R.id.tv_send) {
            k();
        }
    }

    private void b(String str) {
        ImagePreview.x().a(this.activity).e(0).b(str).b(true).d(false).g(CropImageView.U0).w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<FeedBackModel.DataBean> c(List<FeedBackModel.DataBean> list) {
        ArrayList arrayList = new ArrayList();
        for (FeedBackModel.DataBean dataBean : list) {
            if (this.s0.equals(x0)) {
                dataBean.setType(4);
                dataBean.setRid("0");
            }
            if (!this.p0.getData().contains(dataBean)) {
                arrayList.add(dataBean);
            }
        }
        return arrayList;
    }

    private void d() {
        com.niming.weipa.e.c.b().a(((BaseActivity) this).currentPage, this.t0);
    }

    private void g() {
        com.niming.weipa.e.c.b().b(((BaseActivity) this).currentPage, this.t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        char c2;
        String str = this.s0;
        int hashCode = str.hashCode();
        if (hashCode == -1039745817) {
            if (str.equals(v0)) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode != -1039690024) {
            if (hashCode == 3165170 && str.equals(w0)) {
                c2 = 2;
            }
            c2 = 65535;
        } else {
            if (str.equals(x0)) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            j();
        } else if (c2 == 1) {
            g();
        } else if (c2 == 2) {
            d();
        }
    }

    private void i() {
        if (this.s0.equals(x0)) {
            this.titleView.setTitle("平台通知");
            this.titleView.getBackLayout().setOnClickListener(new a());
            return;
        }
        AuthLoginDeviceModel.ConfigBean.SysBean sys = ((AuthLoginDeviceModel) com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys();
        if (this.s0.equals(w0)) {
            this.clBottomContainer.setVisibility(0);
        } else if (sys.getIs_open_reply() == 1) {
            this.clBottomContainer.setVisibility(0);
        } else {
            this.refreshLayout.s(false);
            this.clBottomContainer.setVisibility(8);
        }
        this.titleView.setTitle("客服中心");
        this.titleView.getBackLayout().setOnClickListener(new b());
    }

    public static void a(Activity activity) {
        Intent intent = new Intent(activity, FeedbackReplyActivity.class);
        intent.putExtra("feedbackType", v0);
        activity.startActivityForResult(intent, 111);
    }

    public static void a(Activity activity, String str) {
        Intent intent = new Intent(activity, FeedbackReplyActivity.class);
        intent.putExtra("feedbackType", str);
        activity.startActivityForResult(intent, 111);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.niming.weipa.e.c.b().a(new c());
    }

    private void b() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.SINGLE_IMG);
        boxingConfig.f(R.drawable.icon_img_placeholder).c(R.drawable.icon_img_placeholder);
        com.bilibili.boxing.b.a(boxingConfig).a(this.activity, BoxingActivity.class).a(this.activity, this.u0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            showDialog("发送消息中");
            if (this.s0.equals(w0)) {
                com.niming.weipa.e.c.b().e(str, this.q0);
            } else if (this.s0.equals(v0)) {
                com.niming.weipa.e.c.b().c(str, this.q0);
            }
        }
    }

    private void a(BaseMedia baseMedia) {
        showDialog("上传图片中");
        String str = l0.g() + File.separator + "compress";
        a0.b(str);
        top.zibin.luban.f.d(this).b(baseMedia.getPath()).a(100).c(str).a(new e()).a(new d()).b();
    }

    private boolean a(MotionEvent motionEvent) {
        InputMethodManager inputMethodManager;
        if (motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (a(currentFocus, motionEvent) && (inputMethodManager = (InputMethodManager) getSystemService("input_method")) != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
            return super.dispatchTouchEvent(motionEvent);
        } else if (getWindow().superDispatchTouchEvent(motionEvent)) {
            return true;
        } else {
            return onTouchEvent(motionEvent);
        }
    }

    public boolean a(View view, MotionEvent motionEvent) {
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int height = view.getHeight() + i3;
        int width = view.getWidth() + i2;
        if (motionEvent.getX() > i2 && motionEvent.getX() < width && motionEvent.getY() > i3 && motionEvent.getY() < height) {
            return false;
        }
        view.setFocusable(false);
        view.setFocusableInTouchMode(true);
        return true;
    }
}
