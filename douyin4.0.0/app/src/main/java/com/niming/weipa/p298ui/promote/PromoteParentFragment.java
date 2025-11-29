package com.niming.weipa.p298ui.promote;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import cn.bingoogolapple.qrcode.zxing.QRCodeEncoder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.base.AbstractC5212a;
import com.wechat.gogogo_0423.R;
import java.util.concurrent.ExecutionException;

/* renamed from: com.niming.weipa.ui.promote.PromoteParentFragment */
/* loaded from: classes2.dex */
public class PromoteParentFragment extends AbstractC5212a {
    @BindView(R.id.ivQRCode)
    ImageView ivQRCode;
    @BindView(R.id.tvQrInviteCode)
    TextView tvQrInviteCode;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_promote_parent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: r */
    public static PromoteParentFragment m7809r() {
        Bundle bundle = new Bundle();
        PromoteParentFragment promoteParentFragment = new PromoteParentFragment();
        promoteParentFragment.setArguments(bundle);
        return promoteParentFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
        new AsyncTaskC6170a(this.f28719c, this.ivQRCode).execute(m11489k(), m11487m().getAvatar());
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        TextView textView = this.tvQrInviteCode;
        textView.setText("我的邀请码:" + m11487m().getCode());
    }

    /* renamed from: com.niming.weipa.ui.promote.PromoteParentFragment$a */
    /* loaded from: classes2.dex */
    public class AsyncTaskC6170a extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: b */
        private Context f31665b;

        /* renamed from: c */
        private ImageView f31666c;

        public AsyncTaskC6170a(Context context, ImageView imageView) {
            this.f31665b = context;
            this.f31666c = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            String str = "";
            Bitmap bitmap = null;
            try {
                str = strArr[0];
                bitmap = GlideApp.m12024c(this.f31665b.getApplicationContext()).mo11787k().mo11890b(strArr[1]).mo11883c((int) R.drawable.icon_weipa).mo11836k().m28490b(125, 125).get();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return QRCodeEncoder.m33482a(str, 512, Color.argb(255, 55, 55, 67), Color.argb(0, 0, 0, 0), bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            GlideApp.m12024c(this.f31665b).mo11813b(bitmap).mo11933a(DiskCacheStrategy.f13699b).mo11858d(true).m28499a(this.f31666c);
        }
    }
}
