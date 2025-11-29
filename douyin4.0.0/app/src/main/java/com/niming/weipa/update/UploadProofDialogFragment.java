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
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import cc.shinichi.library.ImagePreview;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.OkGo;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes2.dex */
public class UploadProofDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    public static final int f32518a = 42;

    /* renamed from: b */
    public static final int f32519b = 12;

    /* renamed from: d */
    Unbinder f32520d;

    /* renamed from: e */
    int f32521e;
    @BindView(R.id.flProofContainerAdd)
    FrameLayout flProofContainerAdd;
    @BindView(R.id.flProofContainerOne)
    FrameLayout flProofContainerOne;
    @BindView(R.id.flProofContainerTwo)
    FrameLayout flProofContainerTwo;

    /* renamed from: g */
    AbstractC6522b f32523g;

    /* renamed from: h */
    private List<BaseMedia> f32524h;

    /* renamed from: i */
    private BaseMedia f32525i;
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

    /* renamed from: j */
    private BaseMedia f32526j;

    /* renamed from: k */
    private LogVipOrderModel.DataBean f32527k;

    /* renamed from: m */
    private LoadingDialogFragment f32529m;
    @BindView(R.id.tvUploadProof)
    TextView tvUploadProof;

    /* renamed from: l */
    private String f32528l = "";
    @SuppressLint({"HandlerLeak"})

    /* renamed from: f */
    Handler f32522f = new Handler() { // from class: com.niming.weipa.update.UploadProofDialogFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    UploadProofDialogFragment.this.f32521e++;
                    if (UploadProofDialogFragment.this.f32521e == 2) {
                        UploadProofDialogFragment.this.m6710n();
                        return;
                    }
                    return;
                case 2:
                    L.m6439a("ttttt", IjkMediaPlayer.AbstractC7649e.f37799n);
                    UploadProofDialogFragment.this.m6720a(false);
                    return;
                default:
                    return;
            }
        }
    };

    /* renamed from: com.niming.weipa.update.UploadProofDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6522b {
        /* renamed from: a */
        void mo6703a();

        /* renamed from: b */
        void mo6702b();

        /* renamed from: c */
        void mo6701c();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_upload_proof;
    }

    /* renamed from: a */
    public static UploadProofDialogFragment m6725a(LogVipOrderModel.DataBean dataBean) {
        Bundle bundle = new Bundle();
        UploadProofDialogFragment uploadProofDialogFragment = new UploadProofDialogFragment();
        bundle.putSerializable("dataBean", dataBean);
        uploadProofDialogFragment.setArguments(bundle);
        return uploadProofDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return super.mo6186a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return super.mo6180b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32520d = ButterKnife.m34323a(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f32527k = (LogVipOrderModel.DataBean) getArguments().getSerializable("dataBean");
        EventUtils.m12182a(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC6522b bVar = this.f32523g;
        if (bVar != null) {
            bVar.mo6702b();
        }
        super.onDestroy();
        OkGo.m12789a().m12782a(this);
        EventUtils.m12181b(this);
    }

    /* renamed from: a */
    private void m6726a(BaseMedia baseMedia) {
        this.flProofContainerOne.setVisibility(0);
        this.f32525i = baseMedia;
        ImageLoaderUtils.m11500d(getActivity(), baseMedia.getPath(), this.ivProofOne, 10);
        m6713h();
    }

    /* renamed from: e */
    private void m6715e() {
        if (this.f32525i != null) {
            this.f32525i = null;
            this.flProofContainerOne.setVisibility(8);
            m6713h();
        }
    }

    /* renamed from: b */
    private void m6719b(BaseMedia baseMedia) {
        this.flProofContainerTwo.setVisibility(0);
        this.f32526j = baseMedia;
        ImageLoaderUtils.m11500d(getActivity(), baseMedia.getPath(), this.ivProofTwo, 10);
        m6713h();
    }

    /* renamed from: g */
    private void m6714g() {
        if (this.f32526j != null) {
            this.f32526j = null;
            this.flProofContainerTwo.setVisibility(8);
            m6713h();
        }
    }

    /* renamed from: h */
    private void m6713h() {
        if (this.f32525i == null || this.f32526j == null) {
            this.flProofContainerAdd.setVisibility(0);
        } else {
            this.flProofContainerAdd.setVisibility(8);
        }
    }

    @Subscribe
    /* renamed from: a */
    public void m6724a(C6521a aVar) {
        if (aVar != null) {
            int i = aVar.f32535a;
            if (i == 12) {
                aVar.f32536b.getParcelableArrayListExtra(Boxing.f11935a);
            } else if (i == 42) {
                this.f32524h = Boxing.m31910a(aVar.m6705b());
                List<BaseMedia> list = this.f32524h;
                if (list != null) {
                    if (list.size() == 1) {
                        if (this.f32525i == null) {
                            m6726a(this.f32524h.get(0));
                        } else {
                            m6719b(this.f32524h.get(0));
                        }
                    } else if (this.f32524h.size() == 2) {
                        m6726a(this.f32524h.get(0));
                        m6719b(this.f32524h.get(1));
                    }
                }
            }
        }
    }

    /* renamed from: com.niming.weipa.update.UploadProofDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C6521a {

        /* renamed from: a */
        private int f32535a;

        /* renamed from: b */
        private Intent f32536b;

        public C6521a(int i, Intent intent) {
            this.f32535a = i;
            this.f32536b = intent;
        }

        /* renamed from: a */
        public int m6709a() {
            return this.f32535a;
        }

        /* renamed from: a */
        public void m6708a(int i) {
            this.f32535a = i;
        }

        /* renamed from: b */
        public Intent m6705b() {
            return this.f32536b;
        }

        /* renamed from: a */
        public void m6707a(Intent intent) {
            this.f32536b = intent;
        }
    }

    /* renamed from: a */
    public void m6727a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* renamed from: a */
    public void m6720a(boolean z) {
        if (z) {
            this.f32529m.m11559a(getActivity(), "正在上傳憑證");
            return;
        }
        this.f32529m.dismissAllowingStateLoss();
        dismissAllowingStateLoss();
        this.tvUploadProof.setEnabled(true);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        AbstractC6522b bVar = this.f32523g;
        if (bVar != null) {
            bVar.mo6703a();
        }
        super.show(gVar, str);
    }

    /* renamed from: a */
    public void m6723a(AbstractC6522b bVar) {
        this.f32523g = bVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f32520d.unbind();
    }

    /* renamed from: c */
    private void m6717c(BaseMedia baseMedia) {
        ImagePreview.m34297a().m34293a(getActivity()).m34296a(0).m34287a(baseMedia.getPath()).m34274d(true).m34285a(false).m34275d(CropImageView.f35066b).m34249x();
    }

    @OnClick({R.id.ivDemo, R.id.tvUploadProof, R.id.ivProofOne, R.id.ivProofTwo, R.id.iv_notice_close, R.id.flProofContainerAdd, R.id.ivDeleteProofOne, R.id.ivDeleteProofTwo})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.flProofContainerAdd /* 2131296594 */:
                if (m6712l() != 0) {
                    BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
                    boxingConfig.m31833e(m6712l()).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
                    Boxing.m31905a(boxingConfig).m31914a(getActivity(), BoxingActivity.class).m31918a(getActivity(), 42);
                    return;
                }
                return;
            case R.id.ivDeleteProofOne /* 2131296713 */:
                m6715e();
                return;
            case R.id.ivDeleteProofTwo /* 2131296714 */:
                m6714g();
                return;
            case R.id.ivDemo /* 2131296715 */:
            default:
                return;
            case R.id.ivProofOne /* 2131296748 */:
                BaseMedia baseMedia = this.f32525i;
                if (baseMedia != null) {
                    m6717c(baseMedia);
                    return;
                }
                return;
            case R.id.ivProofTwo /* 2131296749 */:
                BaseMedia baseMedia2 = this.f32526j;
                if (baseMedia2 != null) {
                    m6717c(baseMedia2);
                    return;
                }
                return;
            case R.id.iv_notice_close /* 2131296795 */:
                dismissAllowingStateLoss();
                return;
            case R.id.tvUploadProof /* 2131297414 */:
                m6711m();
                return;
        }
    }

    /* renamed from: l */
    private int m6712l() {
        int i = this.f32525i == null ? 1 : 0;
        return this.f32526j == null ? i + 1 : i;
    }

    /* renamed from: m */
    private void m6711m() {
        this.f32529m = new LoadingDialogFragment.C5202a().m11549a(true).m11553a();
        m6720a(true);
        m6716d(this.f32525i);
        m6716d(this.f32526j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m6710n() {
        if (TextUtils.isEmpty(this.f32528l)) {
            ToastUtils.m30055a("未選取憑證");
            return;
        }
        HttpHelper2 a = HttpHelper2.m11293a();
        String order_sn = this.f32527k.getOrder_sn();
        String str = this.f32528l;
        a.m11233c(order_sn, str.substring(0, str.length() - 1), new AbsHttpCallback() { // from class: com.niming.weipa.update.UploadProofDialogFragment.2
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                L.m6439a("ttttt", "result = " + result.getData());
                UploadProofDialogFragment.this.m6720a(false);
                if (UploadProofDialogFragment.this.f32523g != null) {
                    UploadProofDialogFragment.this.f32523g.mo6701c();
                }
            }
        });
    }

    /* renamed from: d */
    private void m6716d(BaseMedia baseMedia) {
        if (baseMedia == null) {
            this.f32522f.sendEmptyMessage(1);
            return;
        }
        String str = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str);
        Luban.m480a(getActivity()).m462a(baseMedia.getPath()).m453b(100).m452b(str).m460a(new CompressionPredicate() { // from class: com.niming.weipa.update.UploadProofDialogFragment.4
            @Override // top.zibin.luban.CompressionPredicate
            /* renamed from: a */
            public boolean mo484a(String str2) {
                return !TextUtils.isEmpty(str2) && !str2.toLowerCase().endsWith(".gif");
            }
        }).m457a(new OnCompressListener() { // from class: com.niming.weipa.update.UploadProofDialogFragment.3
            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo441a() {
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo440a(File file) {
                HttpHelper2.m11293a().m11275a(file, "order", new AbsHttpCallback() { // from class: com.niming.weipa.update.UploadProofDialogFragment.3.1
                    @Override // com.niming.weipa.p296d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            String resultStr = result.getResultStr("file_path");
                            UploadProofDialogFragment uploadProofDialogFragment = UploadProofDialogFragment.this;
                            uploadProofDialogFragment.f32528l = UploadProofDialogFragment.this.f32528l + resultStr + ",";
                            UploadProofDialogFragment.this.f32522f.sendEmptyMessage(1);
                            return;
                        }
                        ToastUtils.m30055a(result.getMessage());
                        UploadProofDialogFragment.this.f32522f.sendEmptyMessage(2);
                    }
                });
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo439a(Throwable th) {
                L.m6439a("niming", "===压缩失败" + th.getLocalizedMessage());
                UploadProofDialogFragment.this.f32522f.sendEmptyMessage(2);
            }
        }).m466a();
    }
}
