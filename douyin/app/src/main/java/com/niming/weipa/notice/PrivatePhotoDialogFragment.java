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
import com.blankj.utilcode.util.z0;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PrivatePhotoDialogFragment extends BaseDialogFragment {
    public static final int u0 = 1;
    public static final int v0 = 2;
    public static final int w0 = 3;
    @BindView(R.id.ivHuangguan)
    ImageView ivHuangguan;
    Unbinder q0;
    public int r0;
    @BindView(R.id.rl_top)
    View rl_top;
    public int s0;
    b t0;
    @BindView(R.id.tvContent)
    TextView tvContent;
    @BindView(R.id.tvMakeSure)
    TextView tvMakeSure;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View o0;

        a(View view) {
            this.o0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.o0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.o0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewGroup.LayoutParams layoutParams = PrivatePhotoDialogFragment.this.rl_top.getLayoutParams();
            layoutParams.height = z0.a(185.0f);
            PrivatePhotoDialogFragment.this.rl_top.setLayoutParams(layoutParams);
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(int i);
    }

    public static PrivatePhotoDialogFragment a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("coins", i);
        PrivatePhotoDialogFragment privatePhotoDialogFragment = new PrivatePhotoDialogFragment();
        privatePhotoDialogFragment.setArguments(bundle);
        return privatePhotoDialogFragment;
    }

    private void b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view));
    }

    private void o() {
        b(this.rl_top);
        this.tvContent.setText("鑽石不足，前去充值");
        this.tvMakeSure.setText("充值鑽石");
        this.ivHuangguan.setVisibility(8);
        this.s0 = 3;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), PrivatePhotoDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_private_photo;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.q0;
        if (unbinder != null) {
            unbinder.unbind();
        }
    }

    @OnClick({R.id.ivCancel, R.id.tvMakeSure})
    public void onMyClick(View view) {
        int id = view.getId();
        if (id == R.id.ivCancel) {
            b bVar = this.t0;
            if (bVar != null) {
                bVar.a();
            }
            dismissAllowingStateLoss();
        } else if (id == R.id.tvMakeSure) {
            if (this.s0 != 2 || j.b().getCoins() >= this.r0) {
                b bVar2 = this.t0;
                if (bVar2 != null) {
                    bVar2.a(this.s0);
                    dismissAllowingStateLoss();
                    return;
                }
                return;
            }
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.r0 = bundle.getInt("coins");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = ButterKnife.a(this, view);
        int i = this.r0;
        if (i > 0) {
            this.ivHuangguan.setImageResource(R.drawable.icon_big_diamont);
            this.tvContent.setText("當前圖集需鑽石解鎖");
            TextView textView = this.tvMakeSure;
            textView.setText(this.r0 + "钻石，解鎖看完整圖集");
            this.s0 = 2;
        } else if (i == 0) {
            this.ivHuangguan.setImageResource(R.drawable.icon_huangguan);
            this.tvContent.setText("當前圖集為會員解鎖");
            this.tvMakeSure.setText("開通會員，觀看完整圖集");
            this.s0 = 1;
        }
    }

    public void a(BaseDialogFragment.a aVar) {
        this.o0 = aVar;
    }

    public void a(b bVar) {
        this.t0 = bVar;
    }
}
