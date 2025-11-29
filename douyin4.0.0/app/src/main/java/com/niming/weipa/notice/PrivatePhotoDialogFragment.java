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
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class PrivatePhotoDialogFragment extends BaseDialogFragment {

    /* renamed from: e */
    public static final int f29388e = 1;

    /* renamed from: f */
    public static final int f29389f = 2;

    /* renamed from: g */
    public static final int f29390g = 3;

    /* renamed from: a */
    Unbinder f29391a;

    /* renamed from: b */
    public int f29392b;

    /* renamed from: d */
    public int f29393d;

    /* renamed from: h */
    AbstractC5273a f29394h;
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
    public interface AbstractC5273a {
        /* renamed from: a */
        void mo6389a();

        /* renamed from: a */
        void mo6388a(int i);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_private_photo;
    }

    /* renamed from: a */
    public static PrivatePhotoDialogFragment m11087a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("coins", i);
        PrivatePhotoDialogFragment privatePhotoDialogFragment = new PrivatePhotoDialogFragment();
        privatePhotoDialogFragment.setArguments(bundle);
        return privatePhotoDialogFragment;
    }

    /* renamed from: a */
    public void m11086a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f29392b = bundle.getInt("coins");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f29391a = ButterKnife.m34323a(this, view);
        int i = this.f29392b;
        if (i > 0) {
            this.ivHuangguan.setImageResource(R.drawable.icon_big_diamont);
            this.tvContent.setText("當前圖集需鑽石解鎖");
            TextView textView = this.tvMakeSure;
            textView.setText(this.f29392b + "钻石，解鎖看完整圖集");
            this.f29393d = 2;
        } else if (i == 0) {
            this.ivHuangguan.setImageResource(R.drawable.icon_huangguan);
            this.tvContent.setText("當前圖集為會員解鎖");
            this.tvMakeSure.setText("開通會員，觀看完整圖集");
            this.f29393d = 1;
        }
    }

    /* renamed from: e */
    private void m11082e() {
        m11083b(this.rl_top);
        this.tvContent.setText("鑽石不足，前去充值");
        this.tvMakeSure.setText("充值鑽石");
        this.ivHuangguan.setVisibility(8);
        this.f29393d = 3;
    }

    /* renamed from: b */
    private void m11083b(final View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.niming.weipa.notice.PrivatePhotoDialogFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT >= 16) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
                ViewGroup.LayoutParams layoutParams = PrivatePhotoDialogFragment.this.rl_top.getLayoutParams();
                layoutParams.height = SizeUtils.m30309a(185.0f);
                PrivatePhotoDialogFragment.this.rl_top.setLayoutParams(layoutParams);
            }
        });
    }

    @OnClick({R.id.ivCancel, R.id.tvMakeSure})
    public void onMyClick(View view) {
        int id = view.getId();
        if (id == R.id.ivCancel) {
            AbstractC5273a aVar = this.f29394h;
            if (aVar != null) {
                aVar.mo6389a();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.tvMakeSure) {
            if (this.f29393d != 2 || CommonExt.m6550a().getCoins() >= this.f29392b) {
                AbstractC5273a aVar2 = this.f29394h;
                if (aVar2 != null) {
                    aVar2.mo6388a(this.f29393d);
                    dismissAllowingStateLoss();
                    return;
                }
                return;
            }
            m11082e();
        }
    }

    /* renamed from: a */
    public void m11085a(BaseDialogFragment.AbstractC5141a aVar) {
        this.f28716c = aVar;
    }

    /* renamed from: a */
    public void m11084a(AbstractC5273a aVar) {
        this.f29394h = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.f29391a;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }
}
