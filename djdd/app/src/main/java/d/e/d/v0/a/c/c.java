package d.e.d.v0.a.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.util.Linkify;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import e.a.a.c.b;

/* compiled from: ViewHolder.java */
/* loaded from: classes.dex */
public class c extends RecyclerView.d0 {
    private SparseArray<View> I = new SparseArray<>();
    private View J;
    private Context K;

    public c(Context context, View view) {
        super(view);
        this.K = context;
        this.J = view;
    }

    public static c a(Context context, View view) {
        return new c(context, view);
    }

    public View C() {
        return this.J;
    }

    public c b(int i2, int i3) {
        c(i2).setBackgroundColor(i3);
        return this;
    }

    public <T extends View> T c(int i2) {
        T t = (T) this.I.get(i2);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.J.findViewById(i2);
        this.I.put(i2, t2);
        return t2;
    }

    public c d(int i2, int i3) {
        ((ImageView) c(i2)).setImageResource(i3);
        return this;
    }

    public c e(int i2, int i3) {
        ((ProgressBar) c(i2)).setMax(i3);
        return this;
    }

    public c f(int i2, int i3) {
        ((ProgressBar) c(i2)).setProgress(i3);
        return this;
    }

    public c g(int i2, int i3) {
        ((TextView) c(i2)).setTextColor(i3);
        return this;
    }

    public c h(int i2, int i3) {
        ((TextView) c(i2)).setTextColor(this.K.getResources().getColor(i3));
        return this;
    }

    public static c a(Context context, ViewGroup viewGroup, int i2) {
        return new c(context, LayoutInflater.from(context).inflate(i2, viewGroup, false));
    }

    public c b(int i2, float f2) {
        ((RatingBar) c(i2)).setRating(f2);
        return this;
    }

    public c d(int i2) {
        Linkify.addLinks((TextView) c(i2), 15);
        return this;
    }

    public c a(int i2, String str) {
        ((TextView) c(i2)).setText(str);
        return this;
    }

    public c c(int i2, int i3) {
        c(i2).setBackgroundResource(i3);
        return this;
    }

    public c b(int i2, boolean z) {
        ((Checkable) c(i2)).setChecked(z);
        return this;
    }

    public c a(int i2, Bitmap bitmap) {
        ((ImageView) c(i2)).setImageBitmap(bitmap);
        return this;
    }

    public c c(int i2, boolean z) {
        c(i2).setVisibility(z ? 0 : 8);
        return this;
    }

    public c a(int i2, Drawable drawable) {
        ((ImageView) c(i2)).setImageDrawable(drawable);
        return this;
    }

    @SuppressLint({"NewApi"})
    public c a(int i2, float f2) {
        if (Build.VERSION.SDK_INT >= 11) {
            c(i2).setAlpha(f2);
        } else {
            AlphaAnimation alphaAnimation = new AlphaAnimation(f2, f2);
            alphaAnimation.setDuration(0L);
            alphaAnimation.setFillAfter(true);
            c(i2).startAnimation(alphaAnimation);
        }
        return this;
    }

    public c a(Typeface typeface, int... iArr) {
        for (int i2 : iArr) {
            TextView textView = (TextView) c(i2);
            textView.setTypeface(typeface);
            textView.setPaintFlags(textView.getPaintFlags() | b.FILTER_TYPE_DUPLICATE_MERGE);
        }
        return this;
    }

    public c a(int i2, int i3, int i4) {
        ProgressBar progressBar = (ProgressBar) c(i2);
        progressBar.setMax(i4);
        progressBar.setProgress(i3);
        return this;
    }

    public c a(int i2, float f2, int i3) {
        RatingBar ratingBar = (RatingBar) c(i2);
        ratingBar.setMax(i3);
        ratingBar.setRating(f2);
        return this;
    }

    public c a(int i2, Object obj) {
        c(i2).setTag(obj);
        return this;
    }

    public c a(int i2, int i3, Object obj) {
        c(i2).setTag(i3, obj);
        return this;
    }

    public c a(int i2, View.OnClickListener onClickListener) {
        c(i2).setOnClickListener(onClickListener);
        return this;
    }

    public c a(int i2, View.OnTouchListener onTouchListener) {
        c(i2).setOnTouchListener(onTouchListener);
        return this;
    }

    public c a(int i2, View.OnLongClickListener onLongClickListener) {
        c(i2).setOnLongClickListener(onLongClickListener);
        return this;
    }
}
