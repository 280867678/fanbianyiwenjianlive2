package com.niming.weipa.ui.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.m0;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.utils.f0;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class IDCardDialogFragment extends BaseDialogFragment {
    @BindView(R.id.ivAvatar)
    ImageView ivAvatar;
    @BindView(R.id.ivQRCode)
    ImageView ivQRCode;
    Unbinder q0;
    private CharSequence r0;
    @BindView(R.id.rootContainer)
    LinearLayout rootContainer;
    private UserInfo2 s0;
    @BindView(R.id.tvMyCode)
    TextView tvMyCode;
    @BindView(R.id.tvUserName)
    TextView tvUserName;
    @BindView(R.id.tvWebsiteAddress)
    TextView tvWebsiteAddress;
    Bitmap v0;
    e w0;
    private boolean t0 = true;
    private boolean u0 = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements m0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f9152a;

        a(Bitmap bitmap) {
            this.f9152a = bitmap;
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onDenied(List<String> list, List<String> list2) {
            ToastUtils.d("保存圖片權限被拒絕！");
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onGranted(List<String> list) {
            String str = f0.a() + "/cardIdCode.png";
            ImageUtils.a(this.f9152a, str, Bitmap.CompressFormat.PNG);
            IDCardDialogFragment.this.getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(a0.h(str))));
            ToastUtils.c("保存路徑：" + str);
            IDCardDialogFragment.this.a("save_account", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements m0.d {
        b() {
        }

        @Override // com.blankj.utilcode.util.m0.d
        public void rationale(UtilsTransActivity utilsTransActivity, m0.d.a aVar) {
            aVar.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();

        void b();
    }

    private void o() {
        this.s0 = j.b();
    }

    public static IDCardDialogFragment p() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        IDCardDialogFragment iDCardDialogFragment = new IDCardDialogFragment();
        iDCardDialogFragment.setArguments(bundle);
        return iDCardDialogFragment;
    }

    public void c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), IDCardDialogFragment.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_id_card;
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
        return this.t0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.u0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.q0.unbind();
    }

    @OnClick({R.id.tv_save_id_card})
    public void onViewClicked() {
        a(ImageUtils.a(this.rootContainer));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.r0 = bundle.getCharSequence("message");
        this.t0 = bundle.getBoolean("isCancelAble");
        this.u0 = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(View view) {
        this.q0 = ButterKnife.a(this, view);
        o();
        this.tvUserName.setText(this.s0.getNick());
        new d(getActivity(), this.ivQRCode).execute(this.s0.getAccount_qrcode_content(), this.s0.getAvatar());
        String share_url = ((AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
        TextView textView = this.tvWebsiteAddress;
        textView.setText("官网:" + share_url.substring(0, share_url.indexOf("?")));
        this.tvMyCode.setText(j.b().getCode());
    }

    /* loaded from: classes2.dex */
    public class d extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private Context f9156a;

        /* renamed from: b  reason: collision with root package name */
        private ImageView f9157b;

        public d(Context context, ImageView imageView) {
            this.f9156a = context;
            this.f9157b = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            String str = "";
            Bitmap bitmap = null;
            try {
                str = strArr[0];
                bitmap = com.niming.framework.image.a.c(this.f9156a.getApplicationContext()).b().a(strArr[1]).b((int) R.drawable.icon_weipa).d().e(125, 125).get();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return cn.bingoogolapple.qrcode.zxing.c.a(str, 512, Color.argb(255, 0, 0, 0), Color.argb(0, 0, 0, 0), bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            IDCardDialogFragment.this.v0 = bitmap;
            com.niming.framework.image.a.c(this.f9156a).a(bitmap).a(com.bumptech.glide.load.engine.j.f3829b).b(true).a(this.f9157b);
        }
    }

    public void a(BaseDialogFragment.a aVar) {
        this.o0 = aVar;
    }

    public void a(Bitmap bitmap) {
        m0.c(PermissionConstants.i).a(new b()).a(new a(bitmap)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        com.niming.weipa.e.c.b().g(str, str2, new c());
    }

    public Bitmap a(NestedScrollView nestedScrollView, String str) {
        int i = 0;
        for (int i2 = 0; i2 < nestedScrollView.getChildCount(); i2++) {
            i += nestedScrollView.getChildAt(i2).getHeight();
        }
        int width = nestedScrollView.getWidth();
        if (i <= nestedScrollView.getHeight()) {
            i = nestedScrollView.getHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, i, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Drawable c2 = androidx.core.content.c.c(getActivity(), R.drawable.bg_id_card);
        c2.setBounds(0, 0, width, i);
        c2.draw(canvas);
        nestedScrollView.draw(canvas);
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fileOutputStream != null) {
            try {
                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        }
        return createBitmap;
    }

    public void a(e eVar) {
        this.w0 = eVar;
    }
}
