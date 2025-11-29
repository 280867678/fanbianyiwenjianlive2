package e.c.a.f;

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
import android.support.v4.media.session.MediaSessionCompat;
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
import e.c.a.f.r0;
import e.c.a.k.g;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.e0;
import e.f.a.d.m0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoShareDialog.java */
/* loaded from: classes.dex */
public class r0 extends e.f.a.a.a implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public String f8435b;

    /* renamed from: c  reason: collision with root package name */
    public String f8436c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8437d;

    /* renamed from: e  reason: collision with root package name */
    public RoundedImageView f8438e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f8439f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f8440g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8441h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8442i;
    public String j;
    public int k;
    public int l;
    public View m;
    public ImageView n;

    /* compiled from: VideoShareDialog.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    public r0(@NonNull Context context, String str, String str2) {
        this(context, R.style.CustomDialogWithBg);
        this.f8435b = str;
        this.f8436c = str2;
    }

    @Override // e.f.a.a.a
    public int c() {
        return 17;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_video_share;
    }

    @Override // e.f.a.a.a
    public int e() {
        return -2;
    }

    @Override // e.f.a.a.a
    public int f() {
        return n.a(getContext(), MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
    }

    public final void h() {
        try {
            this.j = AppUser.getInstance().getUser().getShare_url();
            String aff_code = AppUser.getInstance().getUser().getAff_code();
            if (this.k == 0) {
                this.k = e0.b(getContext());
                this.l = e0.a(getContext());
            }
            if (this.m == null) {
                this.m = LayoutInflater.from(getContext()).inflate(R.layout.view_share_video_bitmap, (ViewGroup) null, false);
                this.n = (ImageView) this.m.findViewById(R.id.img_thumb);
            }
            ((TextView) this.m.findViewById(R.id.tv_share_code)).setText(String.format("邀請碼：%s", aff_code));
            ((TextView) this.m.findViewById(R.id.tv_share_url)).setText(this.j);
            TextView textView = (TextView) this.m.findViewById(R.id.tv_title);
            if (!TextUtils.isEmpty(this.f8435b)) {
                textView.setText(this.f8435b);
            }
            i();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void i() {
        try {
            a(this.m, this.k, this.l);
            e.n.a.b.a(getContext()).asDrawable().load(this.f8436c).diskCacheStrategy(DiskCacheStrategy.ALL).listener((RequestListener<Drawable>) new a()).into(this.n);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_save_pic) {
            dismiss();
            h();
            v.a("BL_DIALOG_VIDEO_SHARE_SAVE_QRCODE");
        } else if (view.getId() == R.id.btn_copy_url) {
            try {
                ((ClipboardManager) getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("boluo_share", AppUser.getInstance().getUser().getShare_text()));
                dismiss();
                m0.c(getContext(), e.c.a.k.n.a((int) R.string.copy_success));
                v.a("BL_DIALOG_VIDEO_SHARE_COPY");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void setOnclickListener(b bVar) {
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        if (window != null) {
            this.f8437d = (TextView) window.findViewById(R.id.tv_title);
            this.f8438e = (RoundedImageView) window.findViewById(R.id.img_cover);
            this.f8439f = (ImageView) window.findViewById(R.id.img_qrcode);
            this.f8440g = (TextView) window.findViewById(R.id.tv_share_url);
            this.f8441h = (TextView) window.findViewById(R.id.btn_save_pic);
            this.f8442i = (TextView) window.findViewById(R.id.btn_copy_url);
            this.f8441h.setOnClickListener(this);
            this.f8442i.setOnClickListener(this);
            if (!TextUtils.isEmpty(this.f8435b)) {
                this.f8437d.setText(this.f8435b);
            }
            s.b(getContext(), this.f8436c, this.f8438e, R.drawable.bg_cover_default_horizontal);
            String share_url = AppUser.getInstance().getUser().getShare_url();
            this.f8439f.setImageBitmap(d.a.a.b.b.a(share_url, d.a.a.a.a.a(getContext(), 100.0f), -16777216, BitmapFactory.decodeResource(getContext().getResources(), R.mipmap.ic_launcher)));
            if (!TextUtils.isEmpty(share_url)) {
                this.f8440g.setText(share_url);
            }
        }
        v.a("BL_DIALOG_VIDEO_SHARE");
    }

    public final void a(View view, int i2, int i3) {
        try {
            view.layout(0, 0, i2, i3);
            view.measure(View.MeasureSpec.makeMeasureSpec(i2, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(10000, Integer.MIN_VALUE));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public r0(@NonNull Context context, int i2) {
        super(context, i2);
        this.k = 0;
        this.l = 0;
    }

    /* compiled from: VideoShareDialog.java */
    /* loaded from: classes.dex */
    public class a implements RequestListener<Drawable> {
        public a() {
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            ((ImageView) r0.this.m.findViewById(R.id.image_qrcode)).setImageBitmap(d.a.a.b.b.a(r0.this.j, d.a.a.a.a.a(r0.this.getContext(), 100.0f), -16777216, BitmapFactory.decodeResource(r0.this.getContext().getResources(), R.mipmap.ic_launcher)));
            new Handler().post(new Runnable() { // from class: e.c.a.f.v
                @Override // java.lang.Runnable
                public final void run() {
                    r0.a.this.a();
                }
            });
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            return false;
        }

        public /* synthetic */ void a() {
            r0 r0Var = r0.this;
            r0Var.b(r0Var.m);
        }
    }

    public final Bitmap a(View view) {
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

    public final void b(View view) {
        try {
            Bitmap a2 = a(view);
            if (g.a(a2, "boluo_" + System.currentTimeMillis() + ".png", getContext())) {
                m0.c(getContext(), e.c.a.k.n.a((int) R.string.save_success));
            }
            view.destroyDrawingCache();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
