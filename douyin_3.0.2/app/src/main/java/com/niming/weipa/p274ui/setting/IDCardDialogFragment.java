package com.niming.weipa.p274ui.setting;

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
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.XslPathUtils;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment */
/* loaded from: classes2.dex */
public class IDCardDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f28701b;

    /* renamed from: c */
    Bitmap f28702c;

    /* renamed from: d */
    AbstractC5374b f28703d;

    /* renamed from: e */
    private CharSequence f28704e;

    /* renamed from: f */
    private UserInfo2 f28705f;

    /* renamed from: g */
    private boolean f28706g = true;

    /* renamed from: h */
    private boolean f28707h = true;
    @BindView(R.id.ivAvatar)
    ImageView ivAvatar;
    @BindView(R.id.ivQRCode)
    ImageView ivQRCode;
    @BindView(R.id.rootContainer)
    LinearLayout rootContainer;
    @BindView(R.id.tvUserName)
    TextView tvUserName;
    @BindView(R.id.tvWebsiteAddress)
    TextView tvWebsiteAddress;

    /* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5374b {
        /* renamed from: a */
        void m6835a();

        /* renamed from: b */
        void m6834b();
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
        return R.layout.dialog_fragment_id_card;
    }

    /* renamed from: i */
    public static IDCardDialogFragment m6839i() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCancelAble", true);
        bundle.putBoolean("isCancelAbleOutSide", true);
        IDCardDialogFragment iDCardDialogFragment = new IDCardDialogFragment();
        iDCardDialogFragment.setArguments(bundle);
        return iDCardDialogFragment;
    }

    /* renamed from: c */
    public void m6840c(Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f28706g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f28707h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f28704e = bundle.getCharSequence("message");
        this.f28706g = bundle.getBoolean("isCancelAble");
        this.f28707h = bundle.getBoolean("isCancelAbleOutSide");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f28701b = ButterKnife.m30466a(this, view);
        m6838j();
        ImageLoaderUtils.m9144e(getActivity(), this.f28705f.getAvatar(), this.ivAvatar);
        this.tvUserName.setText(this.f28705f.getNick());
        new AsyncTaskC5373a(getActivity(), this.ivQRCode).execute(this.f28705f.getAccount_qrcode_content(), this.f28705f.getAvatar());
        TextView textView = this.tvWebsiteAddress;
        textView.setText("官網地址:" + CommonExt.m6448c());
    }

    /* renamed from: j */
    private void m6838j() {
        this.f28705f = CommonExt.m6452b();
    }

    /* renamed from: com.niming.weipa.ui.setting.IDCardDialogFragment$a */
    /* loaded from: classes2.dex */
    public class AsyncTaskC5373a extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: b */
        private Context f28712b;

        /* renamed from: c */
        private ImageView f28713c;

        public AsyncTaskC5373a(Context context, ImageView imageView) {
            this.f28712b = context;
            this.f28713c = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            String str = "";
            Bitmap bitmap = null;
            try {
                str = strArr[0];
                bitmap = GlideApp.m9644c(this.f28712b.getApplicationContext()).mo9407k().mo9510b(strArr[1]).mo9503c((int) R.drawable.icon_weipa).mo9456k().m25357b(125, 125).get();
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return QRCodeEncoder.m29625a(str, 512, Color.argb(255, 0, 0, 0), Color.argb(0, 0, 0, 0), bitmap);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            IDCardDialogFragment.this.f28702c = bitmap;
            GlideApp.m9644c(this.f28712b).mo9433b(bitmap).mo9553a(DiskCacheStrategy.f11955b).mo9478d(true).m25366a(this.f28713c);
        }
    }

    /* renamed from: a */
    public void m6842a(BaseDialogFragment.AbstractC4743a aVar) {
        this.f26509a = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f28701b.unbind();
    }

    @OnClick({R.id.tv_save_id_card})
    public void onViewClicked() {
        m6844a(ImageUtils.m27263a(this.rootContainer));
    }

    /* renamed from: a */
    public void m6844a(final Bitmap bitmap) {
        PermissionUtils.m27554b("android.permission-group.STORAGE").m27568a(new PermissionUtils.AbstractC1657b() { // from class: com.niming.weipa.ui.setting.IDCardDialogFragment.2
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1657b
            public void rationale(PermissionUtils.AbstractC1657b.AbstractC1658a aVar) {
                aVar.mo27536a(true);
            }
        }).m27569a(new PermissionUtils.AbstractC1656a() { // from class: com.niming.weipa.ui.setting.IDCardDialogFragment.1
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
            public void onGranted(List<String> list) {
                String str = XslPathUtils.m6493a() + "/cardIdCode.png";
                ImageUtils.m27269a(bitmap, str, Bitmap.CompressFormat.PNG);
                IDCardDialogFragment.this.getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(FileUtils.m25827a(str))));
                ToastUtils.m26589b("保存路徑：" + str);
            }

            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
            public void onDenied(List<String> list, List<String> list2) {
                ToastUtils.m26597a("保存圖片權限被拒絕！");
            }
        }).m27544e();
    }

    /* renamed from: a */
    public Bitmap m6843a(NestedScrollView nestedScrollView, String str) {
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
        Drawable a = ContextCompat.m35941a(getActivity(), (int) R.drawable.bg_id_card);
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
    public void m6841a(AbstractC5374b bVar) {
        this.f28703d = bVar;
    }
}
