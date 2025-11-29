package p067e.p103c.p104a.p108f;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.blmvl.blvl.bean.AppUser;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p062d.p063a.p064a.p065a.BGAQRCodeUtil;
import p062d.p063a.p064a.p066b.QRCodeEncoder;
import p067e.p103c.p104a.p108f.VideoShareDialog;
import p067e.p103c.p104a.p113k.BitmapUtils;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p260n.p261a.GlideApp;

/* renamed from: e.c.a.f.r0 */
/* loaded from: classes.dex */
public class VideoShareDialog extends AbsDialog implements View.OnClickListener {

    /* renamed from: b */
    public String f12870b;

    /* renamed from: c */
    public String f12871c;

    /* renamed from: d */
    public TextView f12872d;

    /* renamed from: e */
    public RoundedImageView f12873e;

    /* renamed from: f */
    public ImageView f12874f;

    /* renamed from: g */
    public TextView f12875g;

    /* renamed from: h */
    public TextView f12876h;

    /* renamed from: i */
    public TextView f12877i;

    /* renamed from: j */
    public String f12878j;

    /* renamed from: k */
    public int f12879k;

    /* renamed from: l */
    public int f12880l;

    /* renamed from: m */
    public View f12881m;

    /* renamed from: n */
    public ImageView f12882n;

    /* compiled from: VideoShareDialog.java */
    /* renamed from: e.c.a.f.r0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4163b {
    }

    public VideoShareDialog(@NonNull Context context, String str, String str2) {
        this(context, R.style.CustomDialogWithBg);
        this.f12870b = str;
        this.f12871c = str2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 17;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_video_share;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return -2;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return DpUtil.m9101a(getContext(), MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
    }

    /* renamed from: h */
    public final void m9828h() {
        try {
            this.f12878j = AppUser.getInstance().getUser().getShare_url();
            String aff_code = AppUser.getInstance().getUser().getAff_code();
            if (this.f12879k == 0) {
                this.f12879k = ScreenUtil.m9202b(getContext());
                this.f12880l = ScreenUtil.m9203a(getContext());
            }
            if (this.f12881m == null) {
                this.f12881m = LayoutInflater.from(getContext()).inflate(R.layout.view_share_video_bitmap, (ViewGroup) null, false);
                this.f12882n = (ImageView) this.f12881m.findViewById(R.id.img_thumb);
            }
            ((TextView) this.f12881m.findViewById(R.id.tv_share_code)).setText(String.format("邀請碼：%s", aff_code));
            ((TextView) this.f12881m.findViewById(R.id.tv_share_url)).setText(this.f12878j);
            TextView textView = (TextView) this.f12881m.findViewById(R.id.tv_title);
            if (!TextUtils.isEmpty(this.f12870b)) {
                textView.setText(this.f12870b);
            }
            m9827i();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public final void m9827i() {
        try {
            m9833a(this.f12881m, this.f12879k, this.f12880l);
            GlideApp.m4954a(getContext()).asDrawable().load(this.f12871c).diskCacheStrategy(DiskCacheStrategy.ALL).listener((RequestListener<Drawable>) new C4162a()).into(this.f12882n);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_save_pic) {
            dismiss();
            m9828h();
            LogUtil.m9410a("BL_DIALOG_VIDEO_SHARE_SAVE_QRCODE");
        } else if (view.getId() == R.id.btn_copy_url) {
            try {
                ((ClipboardManager) getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("boluo_share", AppUser.getInstance().getUser().getShare_text()));
                dismiss();
                ToastUtil.m9102c(getContext(), CustomWordUtil.m9463a((int) R.string.copy_success));
                LogUtil.m9410a("BL_DIALOG_VIDEO_SHARE_COPY");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setOnclickListener(AbstractC4163b bVar) {
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        if (window != null) {
            this.f12872d = (TextView) window.findViewById(R.id.tv_title);
            this.f12873e = (RoundedImageView) window.findViewById(R.id.img_cover);
            this.f12874f = (ImageView) window.findViewById(R.id.img_qrcode);
            this.f12875g = (TextView) window.findViewById(R.id.tv_share_url);
            this.f12876h = (TextView) window.findViewById(R.id.btn_save_pic);
            this.f12877i = (TextView) window.findViewById(R.id.btn_copy_url);
            this.f12876h.setOnClickListener(this);
            this.f12877i.setOnClickListener(this);
            if (!TextUtils.isEmpty(this.f12870b)) {
                this.f12872d.setText(this.f12870b);
            }
            ImgLoader.m9425b(getContext(), this.f12871c, this.f12873e, R.drawable.bg_cover_default_horizontal);
            String share_url = AppUser.getInstance().getUser().getShare_url();
            this.f12874f.setImageBitmap(QRCodeEncoder.m11023a(share_url, BGAQRCodeUtil.m11049a(getContext(), 100.0f), -16777216, BitmapFactory.decodeResource(getContext().getResources(), R.mipmap.ic_launcher)));
            if (!TextUtils.isEmpty(share_url)) {
                this.f12875g.setText(share_url);
            }
        }
        LogUtil.m9410a("BL_DIALOG_VIDEO_SHARE");
    }

    /* renamed from: a */
    public final void m9833a(View view, int i, int i2) {
        try {
            view.layout(0, 0, i, i2);
            view.measure(View.MeasureSpec.makeMeasureSpec(i, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(10000, Integer.MIN_VALUE));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public VideoShareDialog(@NonNull Context context, int i) {
        super(context, i);
        this.f12879k = 0;
        this.f12880l = 0;
    }

    /* compiled from: VideoShareDialog.java */
    /* renamed from: e.c.a.f.r0$a */
    /* loaded from: classes.dex */
    public class C4162a implements RequestListener<Drawable> {
        public C4162a() {
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            ((ImageView) VideoShareDialog.this.f12881m.findViewById(R.id.image_qrcode)).setImageBitmap(QRCodeEncoder.m11023a(VideoShareDialog.this.f12878j, BGAQRCodeUtil.m11049a(VideoShareDialog.this.getContext(), 100.0f), -16777216, BitmapFactory.decodeResource(VideoShareDialog.this.getContext().getResources(), R.mipmap.ic_launcher)));
            new Handler().post(new Runnable() { // from class: e.c.a.f.v
                @Override // java.lang.Runnable
                public final void run() {
                    VideoShareDialog.C4162a.this.m9826a();
                }
            });
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }

        /* renamed from: a */
        public /* synthetic */ void m9826a() {
            VideoShareDialog r0Var = VideoShareDialog.this;
            r0Var.m9830b(r0Var.f12881m);
        }
    }

    /* renamed from: a */
    public final Bitmap m9834a(View view) {
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-1);
            view.layout(0, 0, width, height);
            view.draw(canvas);
            return createBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final void m9830b(View view) {
        try {
            Bitmap a = m9834a(view);
            if (BitmapUtils.m9499a(a, "boluo_" + System.currentTimeMillis() + ".png", getContext())) {
                ToastUtil.m9102c(getContext(), CustomWordUtil.m9463a((int) R.string.save_success));
            }
            view.destroyDrawingCache();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
