package com.zhihu.matisse.p457ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.p455a.C17387a;
import com.zhihu.matisse.internal.p455a.C17392f;
import com.zhihu.matisse.internal.p455a.C17393g;
import com.zhihu.matisse.internal.p455a.C17396h;
import com.zhihu.matisse.internal.p456ui.widget.CropImageView;
import java.io.File;

/* renamed from: com.zhihu.matisse.ui.ImageCropActivity */
/* loaded from: classes5.dex */
public class ImageCropActivity extends AppCompatActivity implements View.OnClickListener, CropImageView.AbstractC17421b {

    /* renamed from: a */
    File f55453a;

    /* renamed from: b */
    private CropImageView f55454b;

    /* renamed from: c */
    private Bitmap f55455c;

    /* renamed from: d */
    private boolean f55456d;

    /* renamed from: e */
    private int f55457e;

    /* renamed from: f */
    private int f55458f;

    /* renamed from: g */
    private C17402c f55459g;

    /* renamed from: h */
    private String f55460h;

    @Override // com.zhihu.matisse.internal.p456ui.widget.CropImageView.AbstractC17421b
    /* renamed from: b */
    public void mo18297b(File file) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f55459g = C17402c.m18420a();
        setTheme(this.f55459g.f55256d);
        super.onCreate(bundle);
        setContentView(C17369R.C17373layout.activity_image_crop);
        if (C17392f.m18474b()) {
            getWindow().addFlags(67108864);
        }
        if (this.f55459g.m18417d()) {
            setRequestedOrientation(this.f55459g.f55257e);
        }
        this.f55460h = getIntent().getStringExtra("extra_result_selection_path");
        this.f55459g = C17402c.m18420a();
        ((TextView) findViewById(C17369R.C17372id.button_preview)).setOnClickListener(new View.OnClickListener() { // from class: com.zhihu.matisse.ui.ImageCropActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ImageCropActivity.this.setResult(0);
                ImageCropActivity.this.finish();
            }
        });
        TextView textView = (TextView) findViewById(C17369R.C17372id.button_apply);
        textView.setText("完成");
        textView.setOnClickListener(this);
        this.f55454b = (CropImageView) findViewById(C17369R.C17372id.cv_crop_image);
        this.f55454b.setOnBitmapSaveCompleteListener(this);
        this.f55457e = this.f55459g.f55274v;
        this.f55458f = this.f55459g.f55275w;
        this.f55456d = this.f55459g.f55273u;
        int a = (this.f55459g.f55276x <= 0 || this.f55459g.f55276x >= C17396h.m18442a(this) - ((int) C17393g.m18468a((Context) this, 50.0f))) ? C17396h.m18442a(this) - ((int) C17393g.m18468a((Context) this, 50.0f)) : this.f55459g.f55276x;
        int b = (this.f55459g.f55277y <= 0 || this.f55459g.f55277y >= C17396h.m18440b(this) - ((int) C17393g.m18468a((Context) this, 400.0f))) ? C17396h.m18440b(this) - ((int) C17393g.m18468a((Context) this, 400.0f)) : this.f55459g.f55277y;
        this.f55454b.setFocusStyle(this.f55459g.f55278z);
        this.f55454b.setFocusWidth(a);
        this.f55454b.setFocusHeight(b);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.f55460h, options);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        options.inSampleSize = m18299a(options, displayMetrics.widthPixels, displayMetrics.heightPixels);
        options.inJustDecodeBounds = false;
        this.f55455c = BitmapFactory.decodeFile(this.f55460h, options);
        CropImageView cropImageView = this.f55454b;
        cropImageView.setImageBitmap(cropImageView.m18332a(this.f55455c, C17387a.m18500a(this.f55460h)));
    }

    /* renamed from: a */
    public int m18299a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        if (i4 <= i2 && i3 <= i) {
            return 1;
        }
        if (i3 > i4) {
            return i3 / i;
        }
        return i4 / i2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C17369R.C17372id.button_back) {
            setResult(0);
            finish();
        } else if (id == C17369R.C17372id.button_apply) {
            this.f55454b.m18327a(m18300a(this), this.f55457e, this.f55458f, this.f55456d);
        }
    }

    /* renamed from: a */
    public File m18300a(Context context) {
        if (this.f55453a == null) {
            this.f55453a = new File(context.getCacheDir() + "/ImagePicker/cropTemp/");
        }
        return this.f55453a;
    }

    @Override // com.zhihu.matisse.internal.p456ui.widget.CropImageView.AbstractC17421b
    /* renamed from: a */
    public void mo18298a(File file) {
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", file.getAbsolutePath());
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f55454b.setOnBitmapSaveCompleteListener(null);
        Bitmap bitmap = this.f55455c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f55455c.recycle();
            this.f55455c = null;
        }
    }
}
