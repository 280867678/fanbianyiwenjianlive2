package p477jc.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.view.View;

/* renamed from: jc.glide.request.transition.Transition */
/* loaded from: classes.dex */
public interface Transition<R> {

    /* renamed from: jc.glide.request.transition.Transition$ViewAdapter */
    /* loaded from: classes.dex */
    public interface ViewAdapter {
        @AbstractC0209ag
        Drawable getCurrentDrawable();

        View getView();

        void setDrawable(Drawable drawable);
    }

    boolean transition(R r, ViewAdapter viewAdapter);
}
