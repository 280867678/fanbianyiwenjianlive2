package com.niming.weipa.update;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import cc.shinichi.library.ImagePreview;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.l0;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.utils.u;
import com.wechat.zeroone_twenty_five_0125.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public class UploadProofDialogFragment extends BaseDialogFragment {
    public static final int A0 = 42;
    public static final int B0 = 12;
    @BindView(R.id.flProofContainerAdd)
    FrameLayout flProofContainerAdd;
    @BindView(R.id.flProofContainerOne)
    FrameLayout flProofContainerOne;
    @BindView(R.id.flProofContainerTwo)
    FrameLayout flProofContainerTwo;
    @BindView(R.id.ivDeleteProofOne)
    ImageView ivDeleteProofOne;
    @BindView(R.id.ivDeleteProofTwo)
    ImageView ivDeleteProofTwo;
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    @BindView(R.id.ivProofOne)
    ImageView ivProofOne;
    @BindView(R.id.ivProofTwo)
    ImageView ivProofTwo;
    Unbinder q0;
    private List<BaseMedia> r0;
    private BaseMedia s0;
    private BaseMedia t0;
    @BindView(R.id.tvUploadProof)
    TextView tvUploadProof;
    private LogVipOrderModel.DataBean u0;
    int w0;
    private LoadingDialogFragment x0;
    f z0;
    private String v0 = "";
    @SuppressLint({"HandlerLeak"})
    Handler y0 = new a();

    /* loaded from: classes2.dex */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                UploadProofDialogFragment uploadProofDialogFragment = UploadProofDialogFragment.this;
                uploadProofDialogFragment.w0++;
                if (uploadProofDialogFragment.w0 == 2) {
                    uploadProofDialogFragment.s();
                }
            } else if (i == 2) {
                u.a("ttttt", IjkMediaPlayer.f.m);
                UploadProofDialogFragment.this.c(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            u.a("ttttt", "result = " + result.getData());
            UploadProofDialogFragment.this.c(false);
            f fVar = UploadProofDialogFragment.this.z0;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements top.zibin.luban.c {
        d() {
        }

        @Override // top.zibin.luban.c
        public boolean a(String str) {
            return !TextUtils.isEmpty(str) && !str.toLowerCase().endsWith(".gif");
        }
    }

    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private int f9269a;

        /* renamed from: b  reason: collision with root package name */
        private Intent f9270b;

        public e(int i, Intent intent) {
            this.f9269a = i;
            this.f9270b = intent;
        }

        public int a() {
            return this.f9269a;
        }

        public Intent b() {
            return this.f9270b;
        }

        public void a(int i) {
            this.f9269a = i;
        }

        public void a(Intent intent) {
            this.f9270b = intent;
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a();

        void b();

        void dismiss();
    }

    private void d(BaseMedia baseMedia) {
        ImagePreview.x().a(getActivity()).e(0).b(baseMedia.getPath()).b(true).d(false).g(CropImageView.U0).w();
    }

    private int o() {
        int i = this.s0 == null ? 1 : 0;
        return this.t0 == null ? i + 1 : i;
    }

    private void p() {
        if (this.s0 != null) {
            this.s0 = null;
            this.flProofContainerOne.setVisibility(8);
            t();
        }
    }

    private void q() {
        if (this.t0 != null) {
            this.t0 = null;
            this.flProofContainerTwo.setVisibility(8);
            t();
        }
    }

    private void r() {
        this.x0 = new LoadingDialogFragment.a().a(true).a();
        c(true);
        c(this.s0);
        c(this.t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (TextUtils.isEmpty(this.v0)) {
            ToastUtils.d("未選取憑證");
            return;
        }
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        String order_sn = this.u0.getOrder_sn();
        String str = this.v0;
        b2.f(order_sn, str.substring(0, str.length() - 1), new b());
    }

    private void t() {
        if (this.s0 == null || this.t0 == null) {
            this.flProofContainerAdd.setVisibility(0);
        } else {
            this.flProofContainerAdd.setVisibility(8);
        }
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), UploadProofDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_upload_proof;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return super.l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return super.n();
    }

    @Override // androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.u0 = (LogVipOrderModel.DataBean) getArguments().getSerializable("dataBean");
        com.niming.framework.b.d.a(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        f fVar = this.z0;
        if (fVar != null) {
            fVar.dismiss();
        }
        super.onDestroy();
        c.f.a.b.k().a(this);
        com.niming.framework.b.d.c(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.q0.unbind();
    }

    @OnClick({R.id.ivDemo, R.id.tvUploadProof, R.id.ivProofOne, R.id.ivProofTwo, R.id.iv_notice_close, R.id.flProofContainerAdd, R.id.ivDeleteProofOne, R.id.ivDeleteProofTwo})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.flProofContainerAdd /* 2131296595 */:
                if (o() != 0) {
                    BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
                    boxingConfig.d(o()).f(R.drawable.icon_img_placeholder).c(R.drawable.icon_img_placeholder);
                    com.bilibili.boxing.b.a(boxingConfig).a(getActivity(), BoxingActivity.class).a(getActivity(), 42);
                    return;
                }
                return;
            case R.id.ivDeleteProofOne /* 2131296715 */:
                p();
                return;
            case R.id.ivDeleteProofTwo /* 2131296716 */:
                q();
                return;
            case R.id.ivDemo /* 2131296717 */:
            default:
                return;
            case R.id.ivProofOne /* 2131296752 */:
                BaseMedia baseMedia = this.s0;
                if (baseMedia != null) {
                    d(baseMedia);
                    return;
                }
                return;
            case R.id.ivProofTwo /* 2131296753 */:
                BaseMedia baseMedia2 = this.t0;
                if (baseMedia2 != null) {
                    d(baseMedia2);
                    return;
                }
                return;
            case R.id.iv_notice_close /* 2131296800 */:
                dismissAllowingStateLoss();
                return;
            case R.id.tvUploadProof /* 2131297423 */:
                r();
                return;
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.v4.app.BaseDialogFragment, androidx.fragment.app.b
    public void show(g gVar, String str) {
        f fVar = this.z0;
        if (fVar != null) {
            fVar.b();
        }
        super.show(gVar, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements top.zibin.luban.g {

        /* loaded from: classes2.dex */
        class a extends com.niming.weipa.e.a {
            a() {
            }

            @Override // com.niming.weipa.e.a
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    String resultStr = result.getResultStr("file_path");
                    UploadProofDialogFragment uploadProofDialogFragment = UploadProofDialogFragment.this;
                    uploadProofDialogFragment.v0 = UploadProofDialogFragment.this.v0 + resultStr + ",";
                    UploadProofDialogFragment.this.y0.sendEmptyMessage(1);
                    return;
                }
                ToastUtils.d(result.getMessage());
                UploadProofDialogFragment.this.y0.sendEmptyMessage(2);
            }
        }

        c() {
        }

        @Override // top.zibin.luban.g
        public void a(File file) {
            com.niming.weipa.e.c.b().a(file, "order", (com.niming.weipa.e.a) new a());
        }

        @Override // top.zibin.luban.g
        public void onStart() {
        }

        @Override // top.zibin.luban.g
        public void a(Throwable th) {
            u.a("niming", "===压缩失败" + th.getLocalizedMessage());
            UploadProofDialogFragment.this.y0.sendEmptyMessage(2);
        }
    }

    private void b(BaseMedia baseMedia) {
        this.flProofContainerTwo.setVisibility(0);
        this.t0 = baseMedia;
        com.niming.weipa.c.a.a(getActivity(), baseMedia.getPath(), this.ivProofTwo, 10);
        t();
    }

    public static UploadProofDialogFragment a(LogVipOrderModel.DataBean dataBean) {
        Bundle bundle = new Bundle();
        UploadProofDialogFragment uploadProofDialogFragment = new UploadProofDialogFragment();
        bundle.putSerializable("dataBean", dataBean);
        uploadProofDialogFragment.setArguments(bundle);
        return uploadProofDialogFragment;
    }

    public void c(boolean z) {
        if (z) {
            this.x0.a(getActivity(), "正在上傳憑證");
            return;
        }
        this.x0.dismissAllowingStateLoss();
        dismissAllowingStateLoss();
        this.tvUploadProof.setEnabled(true);
    }

    private void c(BaseMedia baseMedia) {
        if (baseMedia == null) {
            this.y0.sendEmptyMessage(1);
            return;
        }
        String str = l0.g() + File.separator + "compress";
        a0.b(str);
        top.zibin.luban.f.d(getActivity()).b(baseMedia.getPath()).a(100).c(str).a(new d()).a(new c()).b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = ButterKnife.a(this, view);
    }

    private void a(BaseMedia baseMedia) {
        this.flProofContainerOne.setVisibility(0);
        this.s0 = baseMedia;
        com.niming.weipa.c.a.a(getActivity(), baseMedia.getPath(), this.ivProofOne, 10);
        t();
    }

    @Subscribe
    public void a(e eVar) {
        if (eVar != null) {
            int i = eVar.f9269a;
            if (i == 12) {
                eVar.f9270b.getParcelableArrayListExtra(com.bilibili.boxing.b.f3345b);
            } else if (i == 42) {
                this.r0 = com.bilibili.boxing.b.a(eVar.b());
                List<BaseMedia> list = this.r0;
                if (list != null) {
                    if (list.size() == 1) {
                        if (this.s0 == null) {
                            a(this.r0.get(0));
                        } else {
                            b(this.r0.get(0));
                        }
                    } else if (this.r0.size() == 2) {
                        a(this.r0.get(0));
                        b(this.r0.get(1));
                    }
                }
            }
        }
    }

    public void a(f fVar) {
        this.z0 = fVar;
    }
}
