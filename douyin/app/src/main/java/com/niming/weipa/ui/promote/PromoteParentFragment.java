package com.niming.weipa.ui.promote;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import cn.bingoogolapple.qrcode.zxing.c;
import com.bumptech.glide.load.engine.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class PromoteParentFragment extends com.niming.weipa.base.a {
    @BindView(R.id.ivQRCode)
    ImageView ivQRCode;
    @BindView(R.id.tvQrInviteCode)
    TextView tvQrInviteCode;

    public static PromoteParentFragment t() {
        Bundle bundle = new Bundle();
        PromoteParentFragment promoteParentFragment = new PromoteParentFragment();
        promoteParentFragment.setArguments(bundle);
        return promoteParentFragment;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        TextView textView = this.tvQrInviteCode;
        textView.setText("我的邀请码:" + n().getCode());
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_promote_parent;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.a
    public void j() {
        super.j();
        new a(this.q0, this.ivQRCode).execute(m(), n().getAvatar());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* loaded from: classes2.dex */
    public class a extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private Context f9054a;

        /* renamed from: b  reason: collision with root package name */
        private ImageView f9055b;

        public a(Context context, ImageView imageView) {
            this.f9054a = context;
            this.f9055b = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            String str = "";
            Bitmap bitmap = null;
            try {
                str = strArr[0];
                bitmap = com.niming.framework.image.a.c(this.f9054a.getApplicationContext()).b().a(strArr[1]).b((int) R.drawable.icon_weipa).d().e(125, 125).get();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return c.a(str, 512, Color.argb(255, 55, 55, 67), Color.argb(0, 0, 0, 0), bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            com.niming.framework.image.a.c(this.f9054a).a(bitmap).a(j.f3829b).b(true).a(this.f9055b);
        }
    }
}
