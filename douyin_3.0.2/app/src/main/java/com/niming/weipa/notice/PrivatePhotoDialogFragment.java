package com.niming.weipa.notice;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.blankj.utilcode.util.SizeUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.utils.CommonExt;

/* loaded from: classes2.dex */
public class PrivatePhotoDialogFragment extends BaseDialogFragment {

    /* renamed from: e */
    public static final int f27096e = 1;

    /* renamed from: f */
    public static final int f27097f = 2;

    /* renamed from: g */
    public static final int f27098g = 3;

    /* renamed from: b */
    Unbinder f27099b;

    /* renamed from: c */
    public int f27100c;

    /* renamed from: d */
    public int f27101d;

    /* renamed from: h */
    AbstractC4854a f27102h;
    @BindView(R.id.ivHuangguan)
    ImageView ivHuangguan;
    @BindView(R.id.rl_top)
    View rl_top;
    @BindView(R.id.tvContent)
    TextView tvContent;
    @BindView(R.id.tvMakeSure)
    TextView tvMakeSure;

    /* renamed from: com.niming.weipa.notice.PrivatePhotoDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4854a {
        /* renamed from: a */
        void mo6356a();

        /* renamed from: a */
        void mo6355a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_private_photo;
    }

    /* renamed from: a */
    public static PrivatePhotoDialogFragment m8769a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("coins", i);
        PrivatePhotoDialogFragment privatePhotoDialogFragment = new PrivatePhotoDialogFragment();
        privatePhotoDialogFragment.setArguments(bundle);
        return privatePhotoDialogFragment;
    }

    /* renamed from: c */
    public void m8765c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f27100c = bundle.getInt("coins");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f27099b = ButterKnife.m30466a(this, view);
        int i = this.f27100c;
        if (i > 0) {
            this.ivHuangguan.setImageResource(R.drawable.icon_big_diamont);
            this.tvContent.setText("當前圖集需鑽石解鎖");
            TextView textView = this.tvMakeSure;
            textView.setText(this.f27100c + "钻石，解鎖看完整圖集");
            this.f27101d = 2;
        } else if (i == 0) {
            this.ivHuangguan.setImageResource(R.drawable.icon_huangguan);
            this.tvContent.setText("當前圖集為會員解鎖");
            this.tvMakeSure.setText("開通會員，觀看完整圖集");
            this.f27101d = 1;
        }
    }

    /* renamed from: i */
    private void m8764i() {
        m8766b(this.rl_top);
        this.tvContent.setText("鑽石不足，前去充值");
        this.tvMakeSure.setText("充值鑽石");
        this.ivHuangguan.setVisibility(8);
        this.f27101d = 3;
    }

    /* renamed from: b */
    private void m8766b(final View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.niming.weipa.notice.PrivatePhotoDialogFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT >= 16) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
                ViewGroup.LayoutParams layoutParams = PrivatePhotoDialogFragment.this.rl_top.getLayoutParams();
                layoutParams.height = SizeUtils.m26797a(185.0f);
                PrivatePhotoDialogFragment.this.rl_top.setLayoutParams(layoutParams);
            }
        });
    }

    @OnClick({R.id.ivCancel, R.id.tvMakeSure})
    public void onMyClick(View view) {
        int id = view.getId();
        if (id == R.id.ivCancel) {
            AbstractC4854a aVar = this.f27102h;
            if (aVar != null) {
                aVar.mo6356a();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.tvMakeSure) {
            if (this.f27101d != 2 || CommonExt.m6452b().getCoins() >= this.f27100c) {
                AbstractC4854a aVar2 = this.f27102h;
                if (aVar2 != null) {
                    aVar2.mo6355a(this.f27101d);
                    dismissAllowingStateLoss();
                    return;
                }
                return;
            }
            m8764i();
        }
    }

    /* renamed from: a */
    public void m8768a(BaseDialogFragment.AbstractC4743a aVar) {
        this.f26509a = aVar;
    }

    /* renamed from: a */
    public void m8767a(AbstractC4854a aVar) {
        this.f27102h = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.f27099b;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }
}
