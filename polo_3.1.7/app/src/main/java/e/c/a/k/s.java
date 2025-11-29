package e.c.a.k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory;
import com.bumptech.glide.request.transition.Transition;
import com.comod.baselib.BaseAppContext;
import e.n.a.e;
import me.pzyhe.gdlrup.R;

/* compiled from: ImgLoader.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    public static DrawableCrossFadeFactory f8594a = new DrawableCrossFadeFactory.Builder().setCrossFadeEnabled(true).build();

    /* compiled from: ImgLoader.java */
    /* loaded from: classes.dex */
    public static class a extends SimpleTarget<Drawable> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ b f8595b;

        public a(b bVar) {
            this.f8595b = bVar;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
            b bVar = this.f8595b;
            if (bVar != null) {
                bVar.a(drawable);
            }
        }
    }

    /* compiled from: ImgLoader.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(Drawable drawable);
    }

    public static void a(Context context, String str, ImageView imageView) {
        e.n.a.b.a(context).load(str).transition((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.withCrossFade(f8594a)).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }

    public static void b(Context context, String str, ImageView imageView, int i2) {
        e.n.a.b.a(context).load(str).error(i2).placeholder(i2).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }

    public static void c(Context context, String str, ImageView imageView) {
        e.n.a.b.a(context).load(str).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }

    public static void c(String str, ImageView imageView, int i2) {
        e.n.a.b.a(imageView.getContext()).load(str).error(i2).placeholder(i2).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }

    public static void a(Context context, String str, ImageView imageView, int i2) {
        e.n.a.b.a(context).load(str).error(i2).placeholder(i2).transition((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.withCrossFade(f8594a)).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }

    public static void b(String str, ImageView imageView, int i2) {
        e.n.a.b.a(imageView.getContext()).load(str).error(i2).placeholder(i2).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }

    public static void c(Context context, String str, ImageView imageView, int i2) {
        if (context != null) {
            try {
                e.n.a.b.a(context).load(str).error(i2).placeholder(i2).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(String str, ImageView imageView) {
        c(str, imageView, (int) R.drawable.fq_ic_placeholder_avatar);
    }

    public static void b(Context context, String str, ImageView imageView) {
        c(context, str, imageView, R.drawable.fq_ic_placeholder_avatar);
    }

    public static void a(String str, int i2, b bVar) {
        e.n.a.b.a(BaseAppContext.a()).load(str).error(i2).placeholder(i2).diskCacheStrategy(DiskCacheStrategy.ALL).into((e<Drawable>) new a(bVar));
    }

    public static void a(String str, ImageView imageView, int i2) {
        e.n.a.b.a(imageView.getContext()).load(str).transition((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.withCrossFade(f8594a)).placeholder(i2).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }
}
