package com.niming.weipa.p298ui.setting;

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
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import cn.bingoogolapple.qrcode.zxing.QRCodeEncoder;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.XslPathUtils;
import com.wechat.gogogo_0423.R;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment */
/* loaded from: classes2.dex */
public class IDCardDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    Unbinder f32122a;

    /* renamed from: b */
    Bitmap f32123b;

    /* renamed from: d */
    AbstractC6374b f32124d;

    /* renamed from: e */
    private CharSequence f32125e;

    /* renamed from: f */
    private UserInfo2 f32126f;

    /* renamed from: g */
    private boolean f32127g = true;

    /* renamed from: h */
    private boolean f32128h = true;
    @BindView(R.id.ivAvatar)
    ImageView ivAvatar;
    @BindView(R.id.ivQRCode)
    ImageView ivQRCode;
    @BindView(R.id.rootContainer)
    LinearLayout rootContainer;
    @BindView(R.id.tvMyCode)
    TextView tvMyCode;
    @BindView(R.id.tvUserName)
    TextView tvUserName;
    @BindView(R.id.tvWebsiteAddress)
    TextView tvWebsiteAddress;

    /* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6374b {
        /* renamed from: a */
        void m7137a();

        /* renamed from: b */
        void m7136b();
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
        return R.layout.dialog_fragment_id_card;
    }

    /* renamed from: e */
    public static IDCardDialogFragment m7141e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        IDCardDialogFragment iDCardDialogFragment = new IDCardDialogFragment();
        iDCardDialogFragment.setArguments(bundle);
        return iDCardDialogFragment;
    }

    /* renamed from: a */
    public void m7146a(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f32127g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f32128h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f32125e = bundle.getCharSequence("message");
        this.f32127g = bundle.getBoolean("isCancelAble");
        this.f32128h = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32122a = ButterKnife.m34323a(this, view);
        m7140g();
        this.tvUserName.setText(this.f32126f.getNick());
        new AsyncTaskC6373a(getActivity(), this.ivQRCode).execute(this.f32126f.getAccount_qrcode_content(), this.f32126f.getAvatar());
        String share_url = ((AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_url();
        TextView textView = this.tvWebsiteAddress;
        textView.setText("官网:" + share_url.substring(0, share_url.indexOf("?")));
        this.tvMyCode.setText(CommonExt.m6550a().getCode());
    }

    /* renamed from: g */
    private void m7140g() {
        this.f32126f = CommonExt.m6550a();
    }

    /* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment$a */
    /* loaded from: classes2.dex */
    public class AsyncTaskC6373a extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: b */
        private Context f32133b;

        /* renamed from: c */
        private ImageView f32134c;

        public AsyncTaskC6373a(Context context, ImageView imageView) {
            this.f32133b = context;
            this.f32134c = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            String str = "";
            Bitmap bitmap = null;
            try {
                str = strArr[0];
                bitmap = GlideApp.m12024c(this.f32133b.getApplicationContext()).mo11787k().mo11890b(strArr[1]).mo11883c((int) R.drawable.icon_weipa).mo11836k().m28490b(125, 125).get();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return QRCodeEncoder.m33482a(str, 512, Color.argb(255, 0, 0, 0), Color.argb(0, 0, 0, 0), bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            IDCardDialogFragment.this.f32123b = bitmap;
            GlideApp.m12024c(this.f32133b).mo11813b(bitmap).mo11933a(DiskCacheStrategy.f13699b).mo11858d(true).m28499a(this.f32134c);
        }
    }

    /* renamed from: a */
    public void m7143a(BaseDialogFragment.AbstractC5141a aVar) {
        this.f28716c = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f32122a.unbind();
    }

    @OnClick({R.id.tv_save_id_card})
    public void onViewClicked() {
        m7145a(ImageUtils.m31500a(this.rootContainer));
    }

    /* renamed from: a */
    public void m7145a(final Bitmap bitmap) {
        PermissionUtils.m30623b(PermissionConstants.f12241i).m30641a(new PermissionUtils.AbstractC1921b() { // from class: com.niming.weipa.ui.setting.IDCardDialogFragment.2
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
            public void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
                aVar.mo30608a(true);
            }
        }).m30642a(new PermissionUtils.AbstractC1920a() { // from class: com.niming.weipa.ui.setting.IDCardDialogFragment.1
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
            public void onGranted(List<String> list) {
                String str = XslPathUtils.m6615a() + "/cardIdCode.png";
                ImageUtils.m31508a(bitmap, str, Bitmap.CompressFormat.PNG);
                IDCardDialogFragment.this.getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(FileUtils.m28845a(str))));
                ToastUtils.m30046b("保存路徑：" + str);
            }

            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
            public void onDenied(List<String> list, List<String> list2) {
                ToastUtils.m30055a("保存圖片權限被拒絕！");
            }
        }).m30615e();
    }

    /* renamed from: a */
    public Bitmap m7144a(NestedScrollView nestedScrollView, String str) {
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
        Drawable a = ContextCompat.m39737a(getActivity(), (int) R.drawable.bg_id_card);
        a.setBounds(0, 0, width, i);
        a.draw(canvas);
        nestedScrollView.draw(canvas);
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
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

    /* renamed from: a */
    public void m7142a(AbstractC6374b bVar) {
        this.f32124d = bVar;
    }
}
