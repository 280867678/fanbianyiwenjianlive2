package com.niming.weipa.p274ui.promote;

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
import com.lili.dwalulu.R;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.base.AbstractC4808a;
import java.util.concurrent.ExecutionException;

/* renamed from: com.niming.weipa.ui.promote.PromoteParentFragment */
/* loaded from: classes2.dex */
public class PromoteParentFragment extends AbstractC4808a {
    @BindView(R.id.ivQRCode)
    ImageView ivQRCode;
    @BindView(R.id.tvQrInviteCode)
    TextView tvQrInviteCode;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_promote_parent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    public static PromoteParentFragment m7132s() {
        Bundle bundle = new Bundle();
        PromoteParentFragment promoteParentFragment = new PromoteParentFragment();
        promoteParentFragment.setArguments(bundle);
        return promoteParentFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        new AsyncTaskC5288a(this.f26512c, this.ivQRCode).execute(m9137k(), m9134n().getAvatar());
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        TextView textView = this.tvQrInviteCode;
        textView.setText("我的邀请码:" + m9134n().getCode());
    }

    /* renamed from: com.niming.weipa.ui.promote.PromoteParentFragment$a */
    /* loaded from: classes2.dex */
    public class AsyncTaskC5288a extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: b */
        private Context f28485b;

        /* renamed from: c */
        private ImageView f28486c;

        public AsyncTaskC5288a(Context context, ImageView imageView) {
            this.f28485b = context;
            this.f28486c = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            String str = "";
            Bitmap bitmap = null;
            try {
                str = strArr[0];
                bitmap = GlideApp.m9644c(this.f28485b.getApplicationContext()).mo9407k().mo9510b(strArr[1]).mo9503c((int) R.drawable.icon_weipa).mo9456k().m25357b(125, 125).get();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return QRCodeEncoder.m29625a(str, 512, Color.argb(255, 55, 55, 67), Color.argb(0, 0, 0, 0), bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            GlideApp.m9644c(this.f28485b).mo9433b(bitmap).mo9553a(DiskCacheStrategy.f11955b).mo9478d(true).m25366a(this.f28486c);
        }
    }
}
