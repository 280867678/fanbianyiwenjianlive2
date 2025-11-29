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
import com.bilibili.boxing_impl.p130ui.BoxingActivity;
import com.blankj.utilcode.util.C1681ah;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.OkGo;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.widget.dialog.LoadingDialogFragment;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.L;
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

    /* renamed from: b */
    public static final int f29031b = 42;

    /* renamed from: c */
    public static final int f29032c = 12;

    /* renamed from: d */
    Unbinder f29033d;

    /* renamed from: e */
    int f29034e;
    @BindView(R.id.flProofContainerAdd)
    FrameLayout flProofContainerAdd;
    @BindView(R.id.flProofContainerOne)
    FrameLayout flProofContainerOne;
    @BindView(R.id.flProofContainerTwo)
    FrameLayout flProofContainerTwo;

    /* renamed from: g */
    AbstractC5485b f29036g;

    /* renamed from: h */
    private List<BaseMedia> f29037h;

    /* renamed from: i */
    private BaseMedia f29038i;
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
    private BaseMedia f29039j;

    /* renamed from: k */
    private LogVipOrderModel.DataBean f29040k;

    /* renamed from: m */
    private LoadingDialogFragment f29042m;
    @BindView(R.id.tvUploadProof)
    TextView tvUploadProof;

    /* renamed from: l */
    private String f29041l = "";
    @SuppressLint({"HandlerLeak"})

    /* renamed from: f */
    Handler f29035f = new Handler() { // from class: com.niming.weipa.update.UploadProofDialogFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    UploadProofDialogFragment.this.f29034e++;
                    if (UploadProofDialogFragment.this.f29034e == 2) {
                        UploadProofDialogFragment.this.m6535n();
                        return;
                    }
                    return;
                case 2:
                    L.m6387a("ttttt", IjkMediaPlayer.AbstractC6581e.f34281n);
                    UploadProofDialogFragment.this.m6546a(false);
                    return;
                default:
                    return;
            }
        }
    };

    /* renamed from: com.niming.weipa.update.UploadProofDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5485b {
        /* renamed from: a */
        void mo6528a();

        /* renamed from: b */
        void mo6527b();

        /* renamed from: c */
        void mo6526c();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.3f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_upload_proof;
    }

    /* renamed from: a */
    public static UploadProofDialogFragment m6551a(LogVipOrderModel.DataBean dataBean) {
        Bundle bundle = new Bundle();
        UploadProofDialogFragment uploadProofDialogFragment = new UploadProofDialogFragment();
        bundle.putSerializable("dataBean", dataBean);
        uploadProofDialogFragment.setArguments(bundle);
        return uploadProofDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return super.mo6232a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return super.mo6223g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f29033d = ButterKnife.m30466a(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f29040k = (LogVipOrderModel.DataBean) getArguments().getSerializable("dataBean");
        EventUtils.m9792a(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC5485b bVar = this.f29036g;
        if (bVar != null) {
            bVar.mo6527b();
        }
        super.onDestroy();
        OkGo.m10376a().m10369a(this);
        EventUtils.m9791b(this);
    }

    /* renamed from: a */
    private void m6552a(BaseMedia baseMedia) {
        this.flProofContainerOne.setVisibility(0);
        this.f29038i = baseMedia;
        ImageLoaderUtils.m9147c(getActivity(), baseMedia.m27944d(), this.ivProofOne, 10);
        m6538k();
    }

    /* renamed from: i */
    private void m6540i() {
        if (this.f29038i != null) {
            this.f29038i = null;
            this.flProofContainerOne.setVisibility(8);
            m6538k();
        }
    }

    /* renamed from: b */
    private void m6545b(BaseMedia baseMedia) {
        this.flProofContainerTwo.setVisibility(0);
        this.f29039j = baseMedia;
        ImageLoaderUtils.m9147c(getActivity(), baseMedia.m27944d(), this.ivProofTwo, 10);
        m6538k();
    }

    /* renamed from: j */
    private void m6539j() {
        if (this.f29039j != null) {
            this.f29039j = null;
            this.flProofContainerTwo.setVisibility(8);
            m6538k();
        }
    }

    /* renamed from: k */
    private void m6538k() {
        if (this.f29038i == null || this.f29039j == null) {
            this.flProofContainerAdd.setVisibility(0);
        } else {
            this.flProofContainerAdd.setVisibility(8);
        }
    }

    @Subscribe
    /* renamed from: a */
    public void m6550a(C5484a aVar) {
        if (aVar != null) {
            int i = aVar.f29048a;
            if (i == 12) {
                aVar.f29049b.getParcelableArrayListExtra(Boxing.f10405a);
            } else if (i == 42) {
                this.f29037h = Boxing.m28060a(aVar.m6530b());
                List<BaseMedia> list = this.f29037h;
                if (list != null) {
                    if (list.size() == 1) {
                        if (this.f29038i == null) {
                            m6552a(this.f29037h.get(0));
                        } else {
                            m6545b(this.f29037h.get(0));
                        }
                    } else if (this.f29037h.size() == 2) {
                        m6552a(this.f29037h.get(0));
                        m6545b(this.f29037h.get(1));
                    }
                }
            }
        }
    }

    /* renamed from: com.niming.weipa.update.UploadProofDialogFragment$a */
    /* loaded from: classes2.dex */
    public static class C5484a {

        /* renamed from: a */
        private int f29048a;

        /* renamed from: b */
        private Intent f29049b;

        public C5484a(int i, Intent intent) {
            this.f29048a = i;
            this.f29049b = intent;
        }

        /* renamed from: a */
        public int m6534a() {
            return this.f29048a;
        }

        /* renamed from: a */
        public void m6533a(int i) {
            this.f29048a = i;
        }

        /* renamed from: b */
        public Intent m6530b() {
            return this.f29049b;
        }

        /* renamed from: a */
        public void m6532a(Intent intent) {
            this.f29049b = intent;
        }
    }

    /* renamed from: c */
    public void m6543c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* renamed from: a */
    public void m6546a(boolean z) {
        if (z) {
            this.f29042m.m9205a(getActivity(), "正在上傳憑證");
            return;
        }
        this.f29042m.dismissAllowingStateLoss();
        dismissAllowingStateLoss();
        this.tvUploadProof.setEnabled(true);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        AbstractC5485b bVar = this.f29036g;
        if (bVar != null) {
            bVar.mo6528a();
        }
        super.show(gVar, str);
    }

    /* renamed from: a */
    public void m6549a(AbstractC5485b bVar) {
        this.f29036g = bVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f29033d.unbind();
    }

    /* renamed from: c */
    private void m6542c(BaseMedia baseMedia) {
        ImagePreview.m30440a().m30436a(getActivity()).m30439a(0).m30430a(baseMedia.m27944d()).m30417d(true).m30428a(false).m30418d(CropImageView.f31440b).m30392x();
    }

    @OnClick({R.id.ivDemo, R.id.tvUploadProof, R.id.ivProofOne, R.id.ivProofTwo, R.id.iv_notice_close, R.id.flProofContainerAdd, R.id.ivDeleteProofOne, R.id.ivDeleteProofTwo})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.flProofContainerAdd /* 2131296548 */:
                if (m6537l() != 0) {
                    BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
                    boxingConfig.m27986d(m6537l()).m27984e(R.drawable.icon_img_placeholder).m27978h(R.drawable.icon_img_placeholder);
                    Boxing.m28055a(boxingConfig).m28064a(getActivity(), BoxingActivity.class).m28068a(getActivity(), 42);
                    return;
                }
                return;
            case R.id.ivDeleteProofOne /* 2131296626 */:
                m6540i();
                return;
            case R.id.ivDeleteProofTwo /* 2131296627 */:
                m6539j();
                return;
            case R.id.ivDemo /* 2131296628 */:
            default:
                return;
            case R.id.ivProofOne /* 2131296640 */:
                BaseMedia baseMedia = this.f29038i;
                if (baseMedia != null) {
                    m6542c(baseMedia);
                    return;
                }
                return;
            case R.id.ivProofTwo /* 2131296641 */:
                BaseMedia baseMedia2 = this.f29039j;
                if (baseMedia2 != null) {
                    m6542c(baseMedia2);
                    return;
                }
                return;
            case R.id.iv_notice_close /* 2131296679 */:
                dismissAllowingStateLoss();
                return;
            case R.id.tvUploadProof /* 2131297129 */:
                m6536m();
                return;
        }
    }

    /* renamed from: l */
    private int m6537l() {
        int i = this.f29038i == null ? 1 : 0;
        return this.f29039j == null ? i + 1 : i;
    }

    /* renamed from: m */
    private void m6536m() {
        this.f29042m = new LoadingDialogFragment.C4797a().m9194a(true).m9198a();
        m6546a(true);
        m6541d(this.f29038i);
        m6541d(this.f29039j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m6535n() {
        if (TextUtils.isEmpty(this.f29041l)) {
            ToastUtils.m26597a("未選取憑證");
            return;
        }
        HttpHelper2 a = HttpHelper2.m8877a();
        String order_sn = this.f29040k.getOrder_sn();
        String str = this.f29041l;
        a.m8844c(order_sn, str.substring(0, str.length() - 1), new AbsHttpCallback() { // from class: com.niming.weipa.update.UploadProofDialogFragment.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                L.m6387a("ttttt", "result = " + result.getData());
                UploadProofDialogFragment.this.m6546a(false);
                if (UploadProofDialogFragment.this.f29036g != null) {
                    UploadProofDialogFragment.this.f29036g.mo6526c();
                }
            }
        });
    }

    /* renamed from: d */
    private void m6541d(BaseMedia baseMedia) {
        if (baseMedia == null) {
            this.f29035f.sendEmptyMessage(1);
            return;
        }
        String str = C1681ah.m27033w() + File.separator + "compress";
        FileUtils.m25797e(str);
        Luban.m480a(getActivity()).m462a(baseMedia.m27944d()).m453b(100).m452b(str).m460a(new CompressionPredicate() { // from class: com.niming.weipa.update.UploadProofDialogFragment.4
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
                HttpHelper2.m8877a().m8870a(file, "order", new AbsHttpCallback() { // from class: com.niming.weipa.update.UploadProofDialogFragment.3.1
                    @Override // com.niming.weipa.p272d.AbsHttpCallback
                    protected void onSuccess(Result result) {
                        if (result.isOk()) {
                            String resultStr = result.getResultStr("file_path");
                            UploadProofDialogFragment uploadProofDialogFragment = UploadProofDialogFragment.this;
                            uploadProofDialogFragment.f29041l = UploadProofDialogFragment.this.f29041l + resultStr + ",";
                            UploadProofDialogFragment.this.f29035f.sendEmptyMessage(1);
                            return;
                        }
                        ToastUtils.m26597a(result.getMessage());
                        UploadProofDialogFragment.this.f29035f.sendEmptyMessage(2);
                    }
                });
            }

            @Override // top.zibin.luban.OnCompressListener
            /* renamed from: a */
            public void mo439a(Throwable th) {
                L.m6387a("niming", "===压缩失败" + th.getLocalizedMessage());
                UploadProofDialogFragment.this.f29035f.sendEmptyMessage(2);
            }
        }).m466a();
    }
}
